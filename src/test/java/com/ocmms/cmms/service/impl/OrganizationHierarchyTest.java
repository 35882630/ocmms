package com.ocmms.cmms.service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.repository.OrganizationRepository;
import com.ocmms.cmms.service.OrganizationHierarchyException;
import com.ocmms.cmms.service.dto.OrganizationDTO;
import com.ocmms.cmms.service.mapper.OrganizationMapper;
import com.ocmms.cmms.service.mapper.OrganizationMapperImpl;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class OrganizationHierarchyTest {

    private final OrganizationRepository repository = mock(OrganizationRepository.class);
    private final OrganizationMapper mapper = new OrganizationMapperImpl();
    private OrganizationServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new OrganizationServiceImpl(repository, mapper);
    }

    @Test
    void rejectsRootWithParent() {
        OrganizationDTO dto = new OrganizationDTO();
        dto.setRoot(true);
        OrganizationDTO parent = new OrganizationDTO();
        parent.setId(2L);
        dto.setParentOrganization(parent);

        assertThatThrownBy(() -> service.save(dto))
            .isInstanceOf(OrganizationHierarchyException.class)
            .hasMessageContaining("root");
        verify(repository, never()).save(any());
    }

    @Test
    void rejectsIndirectCycle() {
        Organization current = new Organization().id(1L);
        Organization parent = new Organization().id(2L);
        Organization grandparent = new Organization().id(3L);
        parent.setParentOrganization(grandparent);
        grandparent.setParentOrganization(current);
        when(repository.findForHierarchyUpdate(1L)).thenReturn(Optional.of(current));
        when(repository.findForHierarchyUpdate(2L)).thenReturn(Optional.of(parent));
        when(repository.findForHierarchyUpdate(3L)).thenReturn(Optional.of(grandparent));

        OrganizationDTO dto = new OrganizationDTO();
        dto.setId(1L);
        OrganizationDTO parentDto = new OrganizationDTO();
        parentDto.setId(2L);
        dto.setParentOrganization(parentDto);

        assertThatThrownBy(() -> service.update(dto))
            .isInstanceOf(OrganizationHierarchyException.class)
            .hasMessageContaining("cycle");
        verify(repository, never()).save(any());
    }

    @Test
    void partialUpdateChecksExistingParentWhenMarkingRoot() {
        Organization current = new Organization().id(1L);
        current.setParentOrganization(new Organization().id(2L));
        when(repository.findForHierarchyUpdate(1L)).thenReturn(Optional.of(current));
        OrganizationDTO patch = new OrganizationDTO();
        patch.setId(1L);
        patch.setRoot(true);

        assertThatThrownBy(() -> service.partialUpdate(patch))
            .isInstanceOf(OrganizationHierarchyException.class)
            .hasMessageContaining("root");
        verify(repository, never()).save(any());
    }

    @Test
    void mapsChildrenAsSummariesWithoutRecursion() {
        Organization parent = new Organization().id(1L).code("PARENT");
        Organization child = new Organization().id(2L).code("CHILD");
        child.setParentOrganization(parent);
        parent.getChildOrganizations().add(child);

        OrganizationDTO dto = mapper.toDto(parent);
        assertThat(dto.getChildOrganizations()).hasSize(1);
        OrganizationDTO childSummary = dto.getChildOrganizations().iterator().next();
        assertThat(childSummary.getCode()).isEqualTo("CHILD");
        assertThat(childSummary.getParentOrganization()).isNull();
        assertThat(mapper.toEntity(dto).getChildOrganizations()).isEmpty();
    }

    @Test
    void changingParentDoesNotModifyPreviousParent() {
        Organization oldParent = new Organization().id(1L).code("OLD");
        Organization child = new Organization().id(2L);
        child.setParentOrganization(oldParent);
        OrganizationDTO parentDto = new OrganizationDTO();
        parentDto.setId(3L);
        parentDto.setCode("IGNORED");
        OrganizationDTO patch = new OrganizationDTO();
        patch.setParentOrganization(parentDto);

        mapper.partialUpdate(child, patch);

        assertThat(oldParent.getId()).isEqualTo(1L);
        assertThat(oldParent.getCode()).isEqualTo("OLD");
        assertThat(child.getParentOrganization().getId()).isEqualTo(3L);
        assertThat(child.getParentOrganization().getCode()).isNull();
    }

    @Test
    void fullUpdatePreservesExistingChildrenAndClearsParent() {
        Organization parent = new Organization().id(1L);
        Organization child = new Organization().id(2L);
        parent.getChildOrganizations().add(child);
        parent.setParentOrganization(new Organization().id(3L));
        OrganizationDTO update = new OrganizationDTO();
        update.setCode("UPDATED");

        mapper.updateEntity(update, parent);

        assertThat(parent.getId()).isEqualTo(1L);
        assertThat(parent.getChildOrganizations()).containsExactly(child);
        assertThat(parent.getParentOrganization()).isNull();
    }
}
