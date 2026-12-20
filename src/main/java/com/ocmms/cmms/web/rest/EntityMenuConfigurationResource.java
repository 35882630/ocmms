package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.service.EntityMenuConfigurationService;
import com.ocmms.cmms.service.dto.EntityMenuConfigurationDTO;
import com.ocmms.cmms.service.dto.EntityMenuConfigurationDTO.Entry;
import com.ocmms.cmms.service.dto.EntityMenuConfigurationDTO.Group;
import com.ocmms.cmms.service.dto.EntityMenuConfigurationDTO.Subgroup;
import jakarta.validation.Valid;
import java.net.URI;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EntityMenuConfigurationResource {

    private final EntityMenuConfigurationService entityMenuConfigurationService;

    public EntityMenuConfigurationResource(EntityMenuConfigurationService entityMenuConfigurationService) {
        this.entityMenuConfigurationService = entityMenuConfigurationService;
    }

    @GetMapping("/api/entity-menu/config")
    public ResponseEntity<EntityMenuConfigurationDTO> getVisibleConfiguration() {
        return ResponseEntity.ok(entityMenuConfigurationService.getVisibleConfiguration());
    }

    @GetMapping("/api/admin/entity-menu/config")
    public ResponseEntity<EntityMenuConfigurationDTO> getAdminConfiguration() {
        return ResponseEntity.ok(entityMenuConfigurationService.getAdminConfiguration());
    }

    @PostMapping("/api/admin/entity-menu/groups")
    public ResponseEntity<Group> createGroup(@Valid @RequestBody Group request) {
        Group created = entityMenuConfigurationService.createGroup(request);
        return ResponseEntity.created(URI.create("/api/admin/entity-menu/groups/" + created.id())).body(created);
    }

    @PutMapping("/api/admin/entity-menu/groups/{id}")
    public ResponseEntity<Group> updateGroup(@PathVariable Long id, @Valid @RequestBody Group request) {
        return ResponseEntity.ok(entityMenuConfigurationService.updateGroup(id, request));
    }

    @DeleteMapping("/api/admin/entity-menu/groups/{id}")
    public ResponseEntity<Void> deleteGroup(@PathVariable Long id) {
        entityMenuConfigurationService.deleteGroup(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/api/admin/entity-menu/subgroups")
    public ResponseEntity<Subgroup> createSubgroup(@Valid @RequestBody Subgroup request) {
        Subgroup created = entityMenuConfigurationService.createSubgroup(request);
        return ResponseEntity.created(URI.create("/api/admin/entity-menu/subgroups/" + created.id())).body(created);
    }

    @PutMapping("/api/admin/entity-menu/subgroups/{id}")
    public ResponseEntity<Subgroup> updateSubgroup(@PathVariable Long id, @Valid @RequestBody Subgroup request) {
        return ResponseEntity.ok(entityMenuConfigurationService.updateSubgroup(id, request));
    }

    @DeleteMapping("/api/admin/entity-menu/subgroups/{id}")
    public ResponseEntity<Void> deleteSubgroup(@PathVariable Long id) {
        entityMenuConfigurationService.deleteSubgroup(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/api/admin/entity-menu/entries")
    public ResponseEntity<Entry> createEntry(@Valid @RequestBody Entry request) {
        Entry created = entityMenuConfigurationService.createEntry(request);
        return ResponseEntity.created(URI.create("/api/admin/entity-menu/entries/" + created.id())).body(created);
    }

    @PutMapping("/api/admin/entity-menu/entries/{id}")
    public ResponseEntity<Entry> updateEntry(@PathVariable Long id, @Valid @RequestBody Entry request) {
        return ResponseEntity.ok(entityMenuConfigurationService.updateEntry(id, request));
    }

    @DeleteMapping("/api/admin/entity-menu/entries/{id}")
    public ResponseEntity<Void> deleteEntry(@PathVariable Long id) {
        entityMenuConfigurationService.deleteEntry(id);
        return ResponseEntity.noContent().build();
    }
}
