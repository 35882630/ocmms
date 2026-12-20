package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.EntityMenu;
import com.ocmms.cmms.domain.EntityMenuGroup;
import com.ocmms.cmms.domain.EntityMenuSubgroup;
import com.ocmms.cmms.repository.EntityMenuGroupRepository;
import com.ocmms.cmms.repository.EntityMenuRepository;
import com.ocmms.cmms.repository.EntityMenuSubgroupRepository;
import com.ocmms.cmms.service.dto.EntityMenuConfigurationDTO;
import com.ocmms.cmms.service.dto.EntityMenuConfigurationDTO.Entry;
import com.ocmms.cmms.service.dto.EntityMenuConfigurationDTO.Group;
import com.ocmms.cmms.service.dto.EntityMenuConfigurationDTO.Subgroup;
import com.ocmms.cmms.web.rest.errors.BadRequestAlertException;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class EntityMenuConfigurationService {

    private static final String GROUP_ENTITY = "entityMenuGroup";
    private static final String SUBGROUP_ENTITY = "entityMenuSubgroup";
    private static final String ENTRY_ENTITY = "entityMenu";

    private static final Sort MENU_ORDER = Sort.by(Sort.Order.asc("displayOrder"), Sort.Order.asc("id"));

    private final EntityMenuGroupRepository groupRepository;
    private final EntityMenuSubgroupRepository subgroupRepository;
    private final EntityMenuRepository entryRepository;

    public EntityMenuConfigurationService(
        EntityMenuGroupRepository groupRepository,
        EntityMenuSubgroupRepository subgroupRepository,
        EntityMenuRepository entryRepository
    ) {
        this.groupRepository = groupRepository;
        this.subgroupRepository = subgroupRepository;
        this.entryRepository = entryRepository;
    }

    @Transactional(readOnly = true)
    public EntityMenuConfigurationDTO getVisibleConfiguration() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Set<String> userAuthorities =
            authentication == null
                ? Set.of()
                : authentication
                      .getAuthorities()
                      .stream()
                      .map(authority -> authority.getAuthority())
                      .collect(Collectors.toSet());
        return getConfiguration(userAuthorities, true);
    }

    @Transactional(readOnly = true)
    public EntityMenuConfigurationDTO getAdminConfiguration() {
        return getConfiguration(Set.of(), false);
    }

    private EntityMenuConfigurationDTO getConfiguration(Set<String> userAuthorities, boolean filterPermissions) {
        List<EntityMenuGroup> groups = groupRepository.findAll(MENU_ORDER);
        List<EntityMenuSubgroup> subgroups = subgroupRepository.findAll(MENU_ORDER);
        List<EntityMenu> entries = entryRepository.findAll(MENU_ORDER);

        Set<Long> allowedGroupIds = groups
            .stream()
            .filter(group -> isVisible(group.isActive(), group.getAuthorities(), userAuthorities, filterPermissions))
            .map(EntityMenuGroup::getId)
            .collect(Collectors.toSet());

        Set<Long> allowedSubgroupIds = subgroups
            .stream()
            .filter(
                subgroup ->
                    allowedGroupIds.contains(subgroup.getGroup().getId()) &&
                    isVisible(subgroup.isActive(), subgroup.getAuthorities(), userAuthorities, filterPermissions)
            )
            .map(EntityMenuSubgroup::getId)
            .collect(Collectors.toSet());

        List<Entry> visibleEntries = entries
            .stream()
            .filter(
                entry ->
                    allowedSubgroupIds.contains(entry.getSubgroup().getId()) &&
                    isVisible(entry.isActive(), entry.getAuthorities(), userAuthorities, filterPermissions)
            )
            .map(this::toEntry)
            .toList();

        Set<Long> subgroupsWithEntries = visibleEntries.stream().map(Entry::subgroupId).collect(Collectors.toSet());
        Set<Long> groupsWithEntries = subgroups
            .stream()
            .filter(subgroup -> subgroupsWithEntries.contains(subgroup.getId()))
            .map(subgroup -> subgroup.getGroup().getId())
            .collect(Collectors.toSet());

        List<Subgroup> visibleSubgroups = subgroups
            .stream()
            .filter(subgroup -> allowedSubgroupIds.contains(subgroup.getId()) && subgroupsWithEntries.contains(subgroup.getId()))
            .map(this::toSubgroup)
            .toList();

        List<Group> visibleGroups = groups
            .stream()
            .filter(group -> allowedGroupIds.contains(group.getId()) && groupsWithEntries.contains(group.getId()))
            .map(this::toGroup)
            .toList();

        if (!filterPermissions) {
            visibleGroups = groups.stream().map(this::toGroup).toList();
            visibleSubgroups = subgroups.stream().map(this::toSubgroup).toList();
            visibleEntries = entries.stream().map(this::toEntry).toList();
        }

        return new EntityMenuConfigurationDTO(visibleGroups, visibleSubgroups, visibleEntries);
    }

    private static boolean isVisible(boolean active, String requiredAuthorities, Set<String> userAuthorities, boolean filterPermissions) {
        return active && (!filterPermissions || EntityMenuAuthorityMatcher.isAllowed(requiredAuthorities, userAuthorities));
    }

    public Group createGroup(Group request) {
        if (request.id() != null) {
            throw invalidId(GROUP_ENTITY);
        }
        if (groupRepository.existsByCode(request.code().trim())) {
            throw duplicateCode(GROUP_ENTITY);
        }
        EntityMenuGroup group = new EntityMenuGroup();
        apply(group, request);
        return toGroup(groupRepository.save(group));
    }

    public Group updateGroup(Long id, Group request) {
        if (!Objects.equals(id, request.id())) {
            throw invalidId(GROUP_ENTITY);
        }
        EntityMenuGroup group = findGroup(id);
        if (groupRepository.existsByCodeAndIdNot(request.code().trim(), id)) {
            throw duplicateCode(GROUP_ENTITY);
        }
        apply(group, request);
        return toGroup(groupRepository.save(group));
    }

    public void deleteGroup(Long id) {
        if (subgroupRepository.existsByGroup_Id(id)) {
            throw conflict("A group with subgroups cannot be deleted.");
        }
        groupRepository.delete(findGroup(id));
    }

    public Subgroup createSubgroup(Subgroup request) {
        if (request.id() != null) {
            throw invalidId(SUBGROUP_ENTITY);
        }
        if (subgroupRepository.existsByCode(request.code().trim())) {
            throw duplicateCode(SUBGROUP_ENTITY);
        }
        EntityMenuSubgroup subgroup = new EntityMenuSubgroup();
        apply(subgroup, request);
        return toSubgroup(subgroupRepository.save(subgroup));
    }

    public Subgroup updateSubgroup(Long id, Subgroup request) {
        if (!Objects.equals(id, request.id())) {
            throw invalidId(SUBGROUP_ENTITY);
        }
        EntityMenuSubgroup subgroup = findSubgroup(id);
        if (subgroupRepository.existsByCodeAndIdNot(request.code().trim(), id)) {
            throw duplicateCode(SUBGROUP_ENTITY);
        }
        apply(subgroup, request);
        return toSubgroup(subgroupRepository.save(subgroup));
    }

    public void deleteSubgroup(Long id) {
        if (entryRepository.existsBySubgroup_Id(id)) {
            throw conflict("A subgroup with menu entries cannot be deleted.");
        }
        subgroupRepository.delete(findSubgroup(id));
    }

    public Entry createEntry(Entry request) {
        if (request.id() != null) {
            throw invalidId(ENTRY_ENTITY);
        }
        if (entryRepository.existsByPath(request.path().trim())) {
            throw duplicatePath();
        }
        EntityMenu entry = new EntityMenu();
        apply(entry, request);
        return toEntry(entryRepository.save(entry));
    }

    public Entry updateEntry(Long id, Entry request) {
        if (!Objects.equals(id, request.id())) {
            throw invalidId(ENTRY_ENTITY);
        }
        EntityMenu entry = findEntry(id);
        if (entryRepository.existsByPathAndIdNot(request.path().trim(), id)) {
            throw duplicatePath();
        }
        apply(entry, request);
        return toEntry(entryRepository.save(entry));
    }

    public void deleteEntry(Long id) {
        entryRepository.delete(findEntry(id));
    }

    private void apply(EntityMenuGroup group, Group request) {
        group.setCode(request.code().trim());
        group.setLabelKey(request.labelKey().trim());
        group.setAuthorities(EntityMenuAuthorityMatcher.normalize(request.authorities()));
        group.setDisplayOrder(request.displayOrder());
        group.setActive(request.active());
    }

    private void apply(EntityMenuSubgroup subgroup, Subgroup request) {
        subgroup.setCode(request.code().trim());
        subgroup.setLabelKey(request.labelKey().trim());
        subgroup.setAuthorities(EntityMenuAuthorityMatcher.normalize(request.authorities()));
        subgroup.setDisplayOrder(request.displayOrder());
        subgroup.setActive(request.active());
        subgroup.setGroup(findGroup(request.groupId()));
    }

    private void apply(EntityMenu entry, Entry request) {
        entry.setPath(request.path().trim());
        entry.setLabelKey(request.labelKey().trim());
        entry.setAuthorities(EntityMenuAuthorityMatcher.normalize(request.authorities()));
        entry.setDisplayOrder(request.displayOrder());
        entry.setNewWindow(request.newWindow());
        entry.setActive(request.active());
        entry.setSubgroup(findSubgroup(request.subgroupId()));
    }

    private EntityMenuGroup findGroup(Long id) {
        return groupRepository
            .findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Entity menu group not found."));
    }

    private EntityMenuSubgroup findSubgroup(Long id) {
        return subgroupRepository
            .findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Entity menu subgroup not found."));
    }

    private EntityMenu findEntry(Long id) {
        return entryRepository
            .findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Entity menu entry not found."));
    }

    private Group toGroup(EntityMenuGroup group) {
        return new Group(
            group.getId(),
            group.getCode(),
            group.getLabelKey(),
            group.getAuthorities(),
            group.getDisplayOrder(),
            group.isActive()
        );
    }

    private Subgroup toSubgroup(EntityMenuSubgroup subgroup) {
        return new Subgroup(
            subgroup.getId(),
            subgroup.getCode(),
            subgroup.getGroup().getId(),
            subgroup.getGroup().getCode(),
            subgroup.getLabelKey(),
            subgroup.getAuthorities(),
            subgroup.getDisplayOrder(),
            subgroup.isActive()
        );
    }

    private Entry toEntry(EntityMenu entry) {
        EntityMenuSubgroup subgroup = entry.getSubgroup();
        return new Entry(
            entry.getId(),
            entry.getPath(),
            entry.getLabelKey(),
            subgroup.getId(),
            subgroup.getCode(),
            subgroup.getGroup().getCode(),
            entry.getAuthorities(),
            entry.getDisplayOrder(),
            entry.isNewWindow(),
            entry.isActive()
        );
    }

    private static BadRequestAlertException invalidId(String entityName) {
        return new BadRequestAlertException("Invalid entity ID.", entityName, "idinvalid");
    }

    private static BadRequestAlertException duplicateCode(String entityName) {
        return new BadRequestAlertException("The code is already in use.", entityName, "codeexists");
    }

    private static BadRequestAlertException duplicatePath() {
        return new BadRequestAlertException("The path is already in use.", ENTRY_ENTITY, "pathexists");
    }

    private static ResponseStatusException conflict(String message) {
        return new ResponseStatusException(HttpStatus.CONFLICT, message);
    }
}
