package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.repository.OrganizationRepository;
import com.ocmms.cmms.service.OrganizationService;
import com.ocmms.cmms.service.dto.OrganizationDTO;
import com.ocmms.cmms.service.mapper.OrganizationMapper;
import com.ocmms.cmms.web.rest.errors.BadRequestAlertException;
import java.util.Optional;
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
        Organization organization = organizationRepository
            .findForHierarchyUpdate(organizationDTO.getId())
            .orElseGet(() -> organizationMapper.toEntity(organizationDTO));
        organizationMapper.updateEntity(organizationDTO, organization);
        if (organizationDTO.getParentOrganization() != null) {
            Organization parent = organizationRepository
                .findForHierarchyUpdate(organizationDTO.getParentOrganization().getId())
                .orElseGet(() -> organizationMapper.toEntity(organizationDTO.getParentOrganization()));
            validateNoCycle(organization.getId(), parent);
            organization.setParentOrganization(parent);
        } else {
            organization.setParentOrganization(null);
        }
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
                if (Boolean.TRUE.equals(organizationDTO.getRoot()) && existingOrganization.getParentOrganization() != null) {
                    throw new BadRequestAlertException("A root organization cannot have a parent", "organization", "root");
                }
                validateHierarchy(organizationDTO);
                organizationMapper.partialUpdate(existingOrganization, organizationDTO);
                if (organizationDTO.getParentOrganization() != null) {
                    Organization parent = organizationRepository
                        .findForHierarchyUpdate(organizationDTO.getParentOrganization().getId())
                        .orElseGet(() -> organizationMapper.toEntity(organizationDTO.getParentOrganization()));
                    validateNoCycle(existingOrganization.getId(), parent);
                    existingOrganization.setParentOrganization(parent);
                }

                return existingOrganization;
            })
            .map(organizationRepository::save)
            .map(organizationMapper::toDto);
    }

    private void validateHierarchy(OrganizationDTO organizationDTO) {
        if (Boolean.TRUE.equals(organizationDTO.getRoot()) && organizationDTO.getParentOrganization() != null) {
            throw new BadRequestAlertException("A root organization cannot have a parent", "organization", "root");
        }
    }

    private void validateNoCycle(Long organizationId, Organization parent) {
        Organization current = parent;
        while (current != null) {
            if (organizationId != null && organizationId.equals(current.getId())) {
                throw new BadRequestAlertException("The parent relationship would create a cycle", "organization", "cycle");
            }
            current = current.getParentOrganization();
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
