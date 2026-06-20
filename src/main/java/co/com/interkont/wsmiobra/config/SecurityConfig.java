package co.com.interkont.wsmiobra.config;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    private static final Map<String, List<String>> ENDPOINT_GROUPS = Map.of(
            "permanentes", Arrays.asList(
                    "/swagger-ui.html",
                    "/swagger-ui/**",
                    "/v2/api-docs",
                    "/swagger-resources/**",
                    "/webjars/**",
                    "/actuator/health"),
            "temporales", Arrays.asList(
                    "/api/v1/contratos/**",
                    "/api/v1/contracts/**",
                    "/api/v1/payment-tracking/document-reports/**"),
            "obligatorias", Arrays.asList());

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Value("${security.cors.allowed-origins:}")
    private String allowedOrigins;

    @Value("${security.cors.allowed-methods:GET,POST,PUT,DELETE,OPTIONS}")
    private String allowedMethods;

    @Value("${security.cors.allowed-headers:Authorization,Content-Type}")
    private String allowedHeaders;

    @Value("${security.cors.exposed-headers:Authorization}")
    private String exposedHeaders;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable()
            .cors().configurationSource(corsConfigurationSource()).and()
            .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS).and()
            .authorizeHttpRequests(auth -> auth
                .antMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                .antMatchers(toArray(mergePublicEndpoints())).permitAll()
                .antMatchers(toArray(ENDPOINT_GROUPS.get("obligatorias"))).authenticated()
                .anyRequest().authenticated()
            )
            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        List<String> configuredOrigins = splitCsv(allowedOrigins);
        if (configuredOrigins.isEmpty() || configuredOrigins.contains("*")) {
            config.setAllowedOriginPatterns(Arrays.asList("*"));
        } else {
            config.setAllowedOrigins(configuredOrigins);
        }
        config.setAllowedMethods(splitCsv(allowedMethods));
        config.setAllowedHeaders(splitCsv(allowedHeaders));
        config.setExposedHeaders(splitCsv(exposedHeaders));
        config.setAllowCredentials(Boolean.FALSE);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }

    private List<String> splitCsv(String csv) {
        if (csv == null || csv.trim().isEmpty()) {
            return new ArrayList<String>();
        }
        List<String> out = new ArrayList<String>();
        for (String value : Arrays.asList(csv.split(","))) {
            String item = value == null ? "" : value.trim();
            if (!item.isEmpty()) {
                out.add(item);
            }
        }
        return out;
    }

    private List<String> mergePublicEndpoints() {
        List<String> merged = new ArrayList<String>();
        merged.addAll(ENDPOINT_GROUPS.get("permanentes"));
        merged.addAll(ENDPOINT_GROUPS.get("temporales"));
        return merged;
    }

    private String[] toArray(List<String> values) {
        return values.toArray(new String[0]);
    }

}
