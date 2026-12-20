package com.ocmms.cmms.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Set;
import org.junit.jupiter.api.Test;

class EntityMenuAuthorityMatcherTest {

    @Test
    void shouldAllowUnrestrictedMenuLevels() {
        assertThat(EntityMenuAuthorityMatcher.isAllowed("", Set.of())).isTrue();
        assertThat(EntityMenuAuthorityMatcher.isAllowed(null, Set.of())).isTrue();
    }

    @Test
    void shouldAllowWhenAnyRequiredAuthorityMatches() {
        assertThat(EntityMenuAuthorityMatcher.isAllowed("ROLE_ADMIN, ROLE_USER", Set.of("ROLE_USER"))).isTrue();
        assertThat(EntityMenuAuthorityMatcher.isAllowed("ROLE_ADMIN,ROLE_EDITOR", Set.of("ROLE_USER"))).isFalse();
    }

    @Test
    void shouldNormalizeWhitespaceAndDuplicateAuthorities() {
        assertThat(EntityMenuAuthorityMatcher.normalize(" ROLE_ADMIN, ROLE_USER ROLE_ADMIN ")).isEqualTo("ROLE_ADMIN,ROLE_USER");
    }
}
