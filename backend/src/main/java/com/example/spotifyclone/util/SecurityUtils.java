package com.example.spotifyclone.util;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.authentication.AnonymousAuthenticationToken;

/**
 * Small helper to read the currently logged-in user's email.
 *
 * Controllers/services should call this instead of re-writing the same code.
 */
public class SecurityUtils {

    private SecurityUtils() {
        // utility class
    }

    public static String getCurrentUserEmail() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || auth.getName() == null) {
            return null;
        }
        // When request is not logged-in, Spring Security often sets an "anonymous" authentication.
        if (auth instanceof AnonymousAuthenticationToken) {
            return null;
        }
        if ("anonymousUser".equalsIgnoreCase(auth.getName())) {
            return null;
        }
        // In our project, auth.getName() is the email.
        return auth.getName();
    }
}

