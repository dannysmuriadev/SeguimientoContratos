package co.com.interkont.wsmiobra.config;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureException;
import io.jsonwebtoken.UnsupportedJwtException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Value("${security.jwt.header:Authorization}")
    private String jwtHeaderName;

    @Autowired
    private JwtRequestClaimsReader jwtRequestClaimsReader;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        String headerValue = request.getHeader(jwtHeaderName);
        if (headerValue == null || headerValue.trim().isEmpty()) {
            chain.doFilter(request, response);
            return;
        }

        String token = jwtRequestClaimsReader.extractRawToken(headerValue);
        if (token == null || token.trim().isEmpty()) {
            chain.doFilter(request, response);
            return;
        }

        String username;
        Collection<GrantedAuthority> authorities;
        try {
            Claims claims = Jwts.parser()
                    .setSigningKey(Constantes.SUPER_SECRET_KEY)
                    .parseClaimsJws(token)
                    .getBody();

            username = extractUsername(claims);
            authorities = extractAuthorities(claims);
        } catch (ExpiredJwtException ex) {
            SecurityContextHolder.clearContext();
            writeUnauthorized(response, "Token JWT expirado.");
            return;
        } catch (SignatureException ex) {
            SecurityContextHolder.clearContext();
            writeUnauthorized(response, "Firma JWT inválida.");
            return;
        } catch (MalformedJwtException | UnsupportedJwtException | IllegalArgumentException ex) {
            SecurityContextHolder.clearContext();
            writeUnauthorized(response, "Token JWT mal formado.");
            return;
        } catch (RuntimeException ex) {
            SecurityContextHolder.clearContext();
            writeUnauthorized(response, "Token JWT inválido.");
            return;
        }

        if (username != null && !username.trim().isEmpty()
                && SecurityContextHolder.getContext().getAuthentication() == null) {
            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                    username,
                    null,
                    authorities);
            authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            SecurityContextHolder.getContext().setAuthentication(authentication);
        }
        chain.doFilter(request, response);
    }

    private Collection<GrantedAuthority> extractAuthorities(Claims claims) {
        Collection<GrantedAuthority> authorities = new ArrayList<GrantedAuthority>();
        Object rolesClaim = claims.get("roles");
        if (!(rolesClaim instanceof Collection<?>)) {
            return authorities;
        }
        Collection<?> roles = (Collection<?>) rolesClaim;
        for (Object role : roles) {
            if (role == null) {
                continue;
            }
            String roleText = String.valueOf(role).trim();
            if (!roleText.isEmpty()) {
                authorities.add(new SimpleGrantedAuthority(roleText));
            }
        }
        return authorities;
    }

    private String extractUsername(Claims claims) {
        if (claims == null) {
            return null;
        }
        String usernameClaim = claims.get("username", String.class);
        if (usernameClaim != null && !usernameClaim.trim().isEmpty()) {
            return usernameClaim.trim();
        }
        String userNameClaim = claims.get("user_name", String.class);
        if (userNameClaim != null && !userNameClaim.trim().isEmpty()) {
            return userNameClaim.trim();
        }
        String subject = claims.getSubject();
        return subject == null ? null : subject.trim();
    }

    private void writeUnauthorized(HttpServletResponse response, String message) throws IOException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.getWriter()
                .write("{\"status\":false,\"statusText\":\"Error\",\"message\":\"" + message + "\"}");
    }

}
