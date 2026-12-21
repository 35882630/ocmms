package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.repository.OrganizationRepository;
import com.ocmms.cmms.service.OrganizationHierarchyException;
import com.ocmms.cmms.service.OrganizationService;
import com.ocmms.cmms.service.dto.OrganizationDTO;
import com.ocmms.cmms.service.mapper.OrganizationMapper;
import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.Organization}.
 */
@Service
@Transactional
public class OrganizationServiceImpl implements OrganizationService {

    private static final String ENTITY_NAME = "organization";
    private static final Logger LOG = LoggerFactory.getLogger(OrganizationServiceImpl.class);

    private final OrganizationRepository organizationRepository;

    private final OrganizationMapper organizationMapper;

    public OrganizationServiceImpl(OrganizationRepository organizationRepository, OrganizationMapper organizationMapper) {
        this.organizationRepository = organizationRepository;
        this.organizationMapper = organizationMapper;
    }

    @Override
    public OrganizationDTO save(OrganizationDTO organizationDTO) {
        LOG.debug("Request to save Organization : {}", organizationDTO);
        validateHierarchy(organizationDTO);
        Organization organization = organizationMapper.toEntity(organizationDTO);
        organization = organizationRepository.save(organization);
        return organizationMapper.toDto(organization);
    }

    @Override
    public OrganizationDTO update(OrganizationDTO organizationDTO) {
        LOG.debug("Request to update Organization : {}", organizationDTO);
        validateHierarchy(organizationDTO);
        Organization organization = organizationMapper.toEntity(organizationDTO);
        organization.setIsPersisted();
        organization = organizationRepository.save(organization);
        return organizationMapper.toDto(organization);
    }

    @Override
    public Optional<OrganizationDTO> partialUpdate(OrganizationDTO organizationDTO) {
        LOG.debug("Request to partially update Organization : {}", organizationDTO);

        return organizationRepository
            .findForHierarchyUpdate(organizationDTO.getId())
            .map(existingOrganization -> {
                OrganizationDTO hierarchy = new OrganizationDTO();
                hierarchy.setId(organizationDTO.getId());
                hierarchy.setRoot(organizationDTO.getRoot() == null ? existingOrganization.getRoot() : organizationDTO.getRoot());
                if (organizationDTO.getParentOrganization() != null) {
                    hierarchy.setParentOrganization(organizationDTO.getParentOrganization());
                } else if (existingOrganization.getParentOrganization() != null) {
                    OrganizationDTO currentParent = new OrganizationDTO();
                    currentParent.setId(existingOrganization.getParentOrganization().getId());
                    hierarchy.setParentOrganization(currentParent);
                }
                validateHierarchy(hierarchy);
                organizationMapper.partialUpdate(existingOrganization, organizationDTO);

                return existingOrganization;
            })
            .map(organizationRepository::save)
            .map(organizationMapper::toDto);
    }

    private void validateHierarchy(OrganizationDTO organizationDTO) {
        if (Boolean.TRUE.equals(organizationDTO.getRoot()) && organizationDTO.getParentOrganization() != null) {
            throw new OrganizationHierarchyException("A root organization cannot have a parent", "rootorganizationhasparent");
        }

        Long organizationId = organizationDTO.getId();
        OrganizationDTO parent = organizationDTO.getParentOrganization();
        if (organizationId == null || parent == null || parent.getId() == null) {
            return;
        }

        Set<Long> visited = new HashSet<>();
        Long parentId = parent.getId();
        while (parentId != null) {
            if (Objects.equals(organizationId, parentId) || !visited.add(parentId)) {
                throw new OrganizationHierarchyException("Organization hierarchy cannot contain a cycle", "organizationcycle");
            }

            Optional<Organization> ancestor = organizationRepository.findForHierarchyUpdate(parentId);
            if (ancestor.isEmpty() || ancestor.get().getParentOrganization() == null) {
                return;
            }
            parentId = ancestor.get().getParentOrganization().getId();
        }
    }

    public Page<OrganizationDTO> findAllWithEagerRelationships(Pageable pageable) {
        return organizationRepository.findAllWithEagerRelationships(pageable).map(organizationMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<OrganizationDTO> findOne(Long id) {
        LOG.debug("Request to get Organization : {}", id);
        return organizationRepository.findOneWithEagerRelationships(id).map(organizationMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Organization : {}", id);
        organizationRepository.deleteById(id);
    }
}
