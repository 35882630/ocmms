package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.ProjectTask;
import com.ocmms.cmms.repository.ProjectTaskRepository;
import com.ocmms.cmms.service.ProjectTaskService;
import com.ocmms.cmms.service.dto.ProjectTaskDTO;
import com.ocmms.cmms.service.mapper.ProjectTaskMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ProjectTask}.
 */
@Service
@Transactional
public class ProjectTaskServiceImpl implements ProjectTaskService {

    private static final Logger LOG = LoggerFactory.getLogger(ProjectTaskServiceImpl.class);

    private final ProjectTaskRepository projectTaskRepository;

    private final ProjectTaskMapper projectTaskMapper;

    public ProjectTaskServiceImpl(ProjectTaskRepository projectTaskRepository, ProjectTaskMapper projectTaskMapper) {
        this.projectTaskRepository = projectTaskRepository;
        this.projectTaskMapper = projectTaskMapper;
    }

    @Override
    public ProjectTaskDTO save(ProjectTaskDTO projectTaskDTO) {
        LOG.debug("Request to save ProjectTask : {}", projectTaskDTO);
        ProjectTask projectTask = projectTaskMapper.toEntity(projectTaskDTO);
        projectTask = projectTaskRepository.save(projectTask);
        return projectTaskMapper.toDto(projectTask);
    }

    @Override
    public ProjectTaskDTO update(ProjectTaskDTO projectTaskDTO) {
        LOG.debug("Request to update ProjectTask : {}", projectTaskDTO);
        ProjectTask projectTask = projectTaskMapper.toEntity(projectTaskDTO);
        projectTask.setIsPersisted();
        projectTask = projectTaskRepository.save(projectTask);
        return projectTaskMapper.toDto(projectTask);
    }

    @Override
    public Optional<ProjectTaskDTO> partialUpdate(ProjectTaskDTO projectTaskDTO) {
        LOG.debug("Request to partially update ProjectTask : {}", projectTaskDTO);

        return projectTaskRepository
            .findById(projectTaskDTO.getId())
            .map(existingProjectTask -> {
                projectTaskMapper.partialUpdate(existingProjectTask, projectTaskDTO);

                return existingProjectTask;
            })
            .map(projectTaskRepository::save)
            .map(projectTaskMapper::toDto);
    }

    public Page<ProjectTaskDTO> findAllWithEagerRelationships(Pageable pageable) {
        return projectTaskRepository.findAllWithEagerRelationships(pageable).map(projectTaskMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProjectTaskDTO> findOne(Long id) {
        LOG.debug("Request to get ProjectTask : {}", id);
        return projectTaskRepository.findOneWithEagerRelationships(id).map(projectTaskMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ProjectTask : {}", id);
        projectTaskRepository.deleteById(id);
    }
}
