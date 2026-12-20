package com.ocmms.cmms.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.ocmms.cmms.domain.EntityMenu;
import com.ocmms.cmms.domain.EntityMenuGroup;
import com.ocmms.cmms.domain.EntityMenuSubgroup;
import com.ocmms.cmms.repository.EntityMenuGroupRepository;
import com.ocmms.cmms.repository.EntityMenuRepository;
import com.ocmms.cmms.repository.EntityMenuSubgroupRepository;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Sort;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;

@ExtendWith(MockitoExtension.class)
class EntityMenuConfigurationServiceTest {

    @Mock
    private EntityMenuGroupRepository groupRepository;

    @Mock
    private EntityMenuSubgroupRepository subgroupRepository;

    @Mock
    private EntityMenuRepository entryRepository;

    private EntityMenuConfigurationService service;

    @BeforeEach
    void setUp() {
        service = new EntityMenuConfigurationService(groupRepository, subgroupRepository, entryRepository);
        SecurityContextHolder.setContext(SecurityContextHolder.createEmptyContext());
        SecurityContextHolder.getContext().setAuthentication(
            new UsernamePasswordAuthenticationToken("user", "", List.of(new SimpleGrantedAuthority("ROLE_USER")))
        );
    }

    @AfterEach
    void clearSecurityContext() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void shouldRequirePermissionsAtEveryLevelAndHideEmptyParents() {
        EntityMenuGroup visibleGroup = group(1L, "visible", "");
        EntityMenuGroup restrictedGroup = group(2L, "restricted", "ROLE_ADMIN");
        EntityMenuGroup inactiveGroup = group(3L, "inactive", "");
        inactiveGroup.setActive(false);

        EntityMenuSubgroup visibleSubgroup = subgroup(11L, "visible-subgroup", visibleGroup, "");
        EntityMenuSubgroup restrictedSubgroup = subgroup(12L, "restricted-subgroup", visibleGroup, "ROLE_ADMIN");
        EntityMenuSubgroup subgroupOfRestrictedGroup = subgroup(21L, "restricted-parent", restrictedGroup, "");
        EntityMenuSubgroup subgroupOfInactiveGroup = subgroup(31L, "inactive-parent", inactiveGroup, "");

        EntityMenu visibleEntry = entry(101L, "/visible", visibleSubgroup, "");
        EntityMenu entryRequiringUserRole = entry(102L, "/role-user", visibleSubgroup, "ROLE_USER");
        EntityMenu restrictedEntry = entry(103L, "/restricted", restrictedSubgroup, "");
        EntityMenu entryOfRestrictedGroup = entry(201L, "/restricted-parent", subgroupOfRestrictedGroup, "");
        EntityMenu entryOfInactiveGroup = entry(301L, "/inactive-parent", subgroupOfInactiveGroup, "");

        when(groupRepository.findAll(any(Sort.class))).thenReturn(List.of(visibleGroup, restrictedGroup, inactiveGroup));
        when(subgroupRepository.findAll(any(Sort.class))).thenReturn(
            List.of(visibleSubgroup, restrictedSubgroup, subgroupOfRestrictedGroup, subgroupOfInactiveGroup)
        );
        when(entryRepository.findAll(any(Sort.class))).thenReturn(
            List.of(visibleEntry, entryRequiringUserRole, restrictedEntry, entryOfRestrictedGroup, entryOfInactiveGroup)
        );

        var result = service.getVisibleConfiguration();

        assertThat(result.groups()).extracting("code").containsExactly("visible");
        assertThat(result.subgroups()).extracting("code").containsExactly("visible-subgroup");
        assertThat(result.entries()).extracting("path").containsExactly("/visible", "/role-user");
    }

    private static EntityMenuGroup group(Long id, String code, String authorities) {
        EntityMenuGroup group = new EntityMenuGroup();
        group.setId(id);
        group.setCode(code);
        group.setLabelKey(code);
        group.setAuthorities(authorities);
        group.setActive(true);
        return group;
    }

    private static EntityMenuSubgroup subgroup(Long id, String code, EntityMenuGroup group, String authorities) {
        EntityMenuSubgroup subgroup = new EntityMenuSubgroup();
        subgroup.setId(id);
        subgroup.setCode(code);
        subgroup.setGroup(group);
        subgroup.setLabelKey(code);
        subgroup.setAuthorities(authorities);
        subgroup.setActive(true);
        return subgroup;
    }

    private static EntityMenu entry(Long id, String path, EntityMenuSubgroup subgroup, String authorities) {
        EntityMenu entry = new EntityMenu();
        entry.setId(id);
        entry.setPath(path);
        entry.setSubgroup(subgroup);
        entry.setLabelKey(path);
        entry.setAuthorities(authorities);
        entry.setActive(true);
        return entry;
    }
}
