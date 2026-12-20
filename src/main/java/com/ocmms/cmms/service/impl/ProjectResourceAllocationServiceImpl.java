package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.ProjectResourceAllocation;
import com.ocmms.cmms.repository.ProjectResourceAllocationRepository;
import com.ocmms.cmms.service.ProjectResourceAllocationService;
import com.ocmms.cmms.service.dto.ProjectResourceAllocationDTO;
import com.ocmms.cmms.service.mapper.ProjectResourceAllocationMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ProjectResourceAllocation}.
 */
@Service
@Transactional
public class ProjectResourceAllocationServiceImpl implements ProjectResourceAllocationService {

    private static final Logger LOG = LoggerFactory.getLogger(ProjectResourceAllocationServiceImpl.class);

    private final ProjectResourceAllocationRepository projectResourceAllocationRepository;

    private final ProjectResourceAllocationMapper projectResourceAllocationMapper;

    public ProjectResourceAllocationServiceImpl(
        ProjectResourceAllocationRepository projectResourceAllocationRepository,
        ProjectResourceAllocationMapper projectResourceAllocationMapper
    ) {
        this.projectResourceAllocationRepository = projectResourceAllocationRepository;
        this.projectResourceAllocationMapper = projectResourceAllocationMapper;
    }

    @Override
    public ProjectResourceAllocationDTO save(ProjectResourceAllocationDTO projectResourceAllocationDTO) {
        LOG.debug("Request to save ProjectResourceAllocation : {}", projectResourceAllocationDTO);
        ProjectResourceAllocation projectResourceAllocation = projectResourceAllocationMapper.toEntity(projectResourceAllocationDTO);
        projectResourceAllocation = projectResourceAllocationRepository.save(projectResourceAllocation);
        return projectResourceAllocationMapper.toDto(projectResourceAllocation);
    }

    @Override
    public ProjectResourceAllocationDTO update(ProjectResourceAllocationDTO projectResourceAllocationDTO) {
        LOG.debug("Request to update ProjectResourceAllocation : {}", projectResourceAllocationDTO);
        ProjectResourceAllocation projectResourceAllocation = projectResourceAllocationMapper.toEntity(projectResourceAllocationDTO);
        projectResourceAllocation.setIsPersisted();
        projectResourceAllocation = projectResourceAllocationRepository.save(projectResourceAllocation);
        return projectResourceAllocationMapper.toDto(projectResourceAllocation);
    }

    @Override
    public Optional<ProjectResourceAllocationDTO> partialUpdate(ProjectResourceAllocationDTO projectResourceAllocationDTO) {
        LOG.debug("Request to partially update ProjectResourceAllocation : {}", projectResourceAllocationDTO);

        return projectResourceAllocationRepository
            .findById(projectResourceAllocationDTO.getId())
            .map(existingProjectResourceAllocation -> {
                projectResourceAllocationMapper.partialUpdate(existingProjectResourceAllocation, projectResourceAllocationDTO);

                return existingProjectResourceAllocation;
            })
            .map(projectResourceAllocationRepository::save)
            .map(projectResourceAllocationMapper::toDto);
    }

    public Page<ProjectResourceAllocationDTO> findAllWithEagerRelationships(Pageable pageable) {
        return projectResourceAllocationRepository.findAllWithEagerRelationships(pageable).map(projectResourceAllocationMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProjectResourceAllocationDTO> findOne(Long id) {
        LOG.debug("Request to get ProjectResourceAllocation : {}", id);
        return projectResourceAllocationRepository.findOneWithEagerRelationships(id).map(projectResourceAllocationMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ProjectResourceAllocation : {}", id);
        projectResourceAllocationRepository.deleteById(id);
    }
}
