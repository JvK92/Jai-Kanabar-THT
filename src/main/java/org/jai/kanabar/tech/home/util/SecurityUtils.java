package org.jai.kanabar.tech.home.util;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public class SecurityUtils {

    // Private constructor to prevent instantiation
    private SecurityUtils() {}

    /**
     * Retrieves the current User ID from the Security Context.
     * Throws IllegalStateException if no user is authenticated.
     */
    public static String getCurrentUserId() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || auth.getPrincipal() == null) {
            throw new IllegalStateException("Security Context has no Authentication. Is this endpoint public?");
        }

        if (!(auth.getPrincipal() instanceof String)) {
            throw new IllegalStateException("Principal is not a String (User ID). Found: " + auth.getPrincipal().getClass());
        }

        return (String) auth.getPrincipal();
    }
}