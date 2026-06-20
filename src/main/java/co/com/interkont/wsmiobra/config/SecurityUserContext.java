package co.com.interkont.wsmiobra.config;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public final class SecurityUserContext {

    private static final String FALLBACK_SYSTEM = "system";

    private SecurityUserContext() {
    }

    public static String getCurrentUsernameOrSystem() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) {
            return FALLBACK_SYSTEM;
        }
        String username = authentication.getName();
        if (username == null || username.trim().isEmpty()) {
            return FALLBACK_SYSTEM;
        }
        return username.trim();
    }
}
