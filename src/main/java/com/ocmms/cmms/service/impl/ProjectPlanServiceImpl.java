package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.ProjectPlan;
import com.ocmms.cmms.repository.ProjectPlanRepository;
import com.ocmms.cmms.service.ProjectPlanService;
import com.ocmms.cmms.service.dto.ProjectPlanDTO;
import com.ocmms.cmms.service.mapper.ProjectPlanMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ProjectPlan}.
 */
@Service
@Transactional
public class ProjectPlanServiceImpl implements ProjectPlanService {

    private static final Logger LOG = LoggerFactory.getLogger(ProjectPlanServiceImpl.class);

    private final ProjectPlanRepository projectPlanRepository;

    private final ProjectPlanMapper projectPlanMapper;

    public ProjectPlanServiceImpl(ProjectPlanRepository projectPlanRepository, ProjectPlanMapper projectPlanMapper) {
        this.projectPlanRepository = projectPlanRepository;
        this.projectPlanMapper = projectPlanMapper;
    }

    @Override
    public ProjectPlanDTO save(ProjectPlanDTO projectPlanDTO) {
        LOG.debug("Request to save ProjectPlan : {}", projectPlanDTO);
        ProjectPlan projectPlan = projectPlanMapper.toEntity(projectPlanDTO);
        projectPlan = projectPlanRepository.save(projectPlan);
        return projectPlanMapper.toDto(projectPlan);
    }

    @Override
    public ProjectPlanDTO update(ProjectPlanDTO projectPlanDTO) {
        LOG.debug("Request to update ProjectPlan : {}", projectPlanDTO);
        ProjectPlan projectPlan = projectPlanMapper.toEntity(projectPlanDTO);
        projectPlan.setIsPersisted();
        projectPlan = projectPlanRepository.save(projectPlan);
        return projectPlanMapper.toDto(projectPlan);
    }

    @Override
    public Optional<ProjectPlanDTO> partialUpdate(ProjectPlanDTO projectPlanDTO) {
        LOG.debug("Request to partially update ProjectPlan : {}", projectPlanDTO);

        return projectPlanRepository
            .findById(projectPlanDTO.getId())
            .map(existingProjectPlan -> {
                projectPlanMapper.partialUpdate(existingProjectPlan, projectPlanDTO);

                return existingProjectPlan;
            })
            .map(projectPlanRepository::save)
            .map(projectPlanMapper::toDto);
    }

    public Page<ProjectPlanDTO> findAllWithEagerRelationships(Pageable pageable) {
        return projectPlanRepository.findAllWithEagerRelationships(pageable).map(projectPlanMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProjectPlanDTO> findOne(Long id) {
        LOG.debug("Request to get ProjectPlan : {}", id);
        return projectPlanRepository.findOneWithEagerRelationships(id).map(projectPlanMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ProjectPlan : {}", id);
        projectPlanRepository.deleteById(id);
    }
}
