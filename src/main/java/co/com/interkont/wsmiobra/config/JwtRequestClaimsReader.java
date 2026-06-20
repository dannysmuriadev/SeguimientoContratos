package co.com.interkont.wsmiobra.config;

import java.util.Optional;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;

/**
 * Resolves the raw JWT from the HTTP Authorization header (same rules as {@link JwtAuthenticationFilter})
 * and parses claims for use in controllers and business code. Does not issue tokens.
 */
@Component
public class JwtRequestClaimsReader {

    @Value("${security.jwt.header:Authorization}")
    private String jwtHeaderName;

    @Value("${security.jwt.prefix:Ikont}")
    private String jwtPrefix;

    public Optional<Claims> readClaims(HttpServletRequest request) {
        if (request == null) {
            return Optional.empty();
        }
        String headerValue = request.getHeader(jwtHeaderName);
        if (headerValue == null || headerValue.trim().isEmpty()) {
            return Optional.empty();
        }
        String token = extractRawToken(headerValue);
        if (token == null || token.trim().isEmpty()) {
            return Optional.empty();
        }
        try {
            Claims claims = Jwts.parser()
                    .setSigningKey(Constantes.SUPER_SECRET_KEY)
                    .parseClaimsJws(token)
                    .getBody();
            return Optional.of(claims);
        } catch (RuntimeException ex) {
            return Optional.empty();
        }
    }

    /**
     * Third-party id from JWT claim {@code terceroId} (also accepts {@code tercero_id}).
     */
    public Optional<Integer> readTerceroId(HttpServletRequest request) {
        return readClaims(request).map(this::extractTerceroIdFromClaims).filter(id -> id != null);
    }

    private Integer extractTerceroIdFromClaims(Claims claims) {
        if (claims == null) {
            return null;
        }
        Object v = claims.get("terceroId");
        if (v == null) {
            v = claims.get("terceroId");
        }
        if (v instanceof Integer) {
            return (Integer) v;
        }
        System.out.println(v);
        if (v instanceof Number) {
            return ((Number) v).intValue();
        }
        if (v instanceof String) {
            String s = ((String) v).trim();
            if (s.isEmpty()) {
                return null;
            }
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException ex) {
                return null;
            }
        }
        return null;
    }

    /**
     * Same token extraction as {@link JwtAuthenticationFilter}.
     */
    public String extractRawToken(String headerValue) {
        if (headerValue == null || headerValue.trim().isEmpty()) {
            return null;
        }
        String raw = headerValue.trim();
        String bearerPrefix = defaultPrefix(jwtPrefix);
        if (raw.regionMatches(true, 0, bearerPrefix, 0, bearerPrefix.length())) {
            return raw.substring(bearerPrefix.length()).trim();
        }
        if (raw.regionMatches(true, 0, Constantes.TOKEN_BEARER_PREFIX, 0, Constantes.TOKEN_BEARER_PREFIX.length())) {
            return raw.substring(Constantes.TOKEN_BEARER_PREFIX.length()).trim();
        }
        String legacyCandidate = extractFromIkonPrefix(raw);
        if (legacyCandidate != null && !legacyCandidate.trim().isEmpty()) {
            return legacyCandidate;
        }
        return null;
    }

    private String defaultPrefix(String configuredPrefix) {
        String prefix = configuredPrefix == null ? "Ikont" : configuredPrefix.trim();
        if (prefix.isEmpty()) {
            prefix = "Ikont";
        }
        if (!prefix.endsWith(" ")) {
            prefix = prefix + " ";
        }
        return prefix;
    }

    private String extractFromIkonPrefix(String rawHeader) {
        if (rawHeader == null || rawHeader.trim().isEmpty()) {
            return null;
        }
        String normalized = rawHeader.trim();
        int idx = indexOfIgnoreCase(normalized, "ikon");
        if (idx < 0) {
            return null;
        }
        String segment = normalized.substring(idx).trim();
        if (segment.length() >= 5 && segment.regionMatches(true, 0, "ikont", 0, 5)) {
            segment = segment.substring(5).trim();
        } else if (segment.length() >= 4 && segment.regionMatches(true, 0, "ikon", 0, 4)) {
            segment = segment.substring(4).trim();
        }
        while (!segment.isEmpty()) {
            char first = segment.charAt(0);
            if (Character.isLetterOrDigit(first)) {
                break;
            }
            segment = segment.substring(1).trim();
        }
        return segment.isEmpty() ? null : segment;
    }

    private int indexOfIgnoreCase(String source, String search) {
        String src = source == null ? "" : source.toLowerCase();
        String needle = search == null ? "" : search.toLowerCase();
        return src.indexOf(needle);
    }
}
