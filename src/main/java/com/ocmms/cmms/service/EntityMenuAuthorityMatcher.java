package com.ocmms.cmms.service;

import java.util.Arrays;
import java.util.Set;

public final class EntityMenuAuthorityMatcher {

    private EntityMenuAuthorityMatcher() {}

    public static boolean isAllowed(String requiredAuthorities, Set<String> userAuthorities) {
        if (requiredAuthorities == null || requiredAuthorities.isBlank()) {
            return true;
        }

        return Arrays.stream(requiredAuthorities.split("[,\\s]+"))
            .filter(authority -> !authority.isBlank())
            .anyMatch(userAuthorities::contains);
    }

    public static String normalize(String authorities) {
        if (authorities == null || authorities.isBlank()) {
            return "";
        }

        return Arrays.stream(authorities.split("[,\\s]+"))
            .filter(authority -> !authority.isBlank())
            .distinct()
            .reduce((left, right) -> left + "," + right)
            .orElse("");
    }
}
