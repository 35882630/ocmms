package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.ProjectSummary;
import com.ocmms.cmms.repository.ProjectSummaryRepository;
import com.ocmms.cmms.service.ProjectSummaryService;
import com.ocmms.cmms.service.dto.ProjectSummaryDTO;
import com.ocmms.cmms.service.mapper.ProjectSummaryMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ProjectSummary}.
 */
@Service
@Transactional
public class ProjectSummaryServiceImpl implements ProjectSummaryService {

    private static final Logger LOG = LoggerFactory.getLogger(ProjectSummaryServiceImpl.class);

    private final ProjectSummaryRepository projectSummaryRepository;

    private final ProjectSummaryMapper projectSummaryMapper;

    public ProjectSummaryServiceImpl(ProjectSummaryRepository projectSummaryRepository, ProjectSummaryMapper projectSummaryMapper) {
        this.projectSummaryRepository = projectSummaryRepository;
        this.projectSummaryMapper = projectSummaryMapper;
    }

    @Override
    public ProjectSummaryDTO save(ProjectSummaryDTO projectSummaryDTO) {
        LOG.debug("Request to save ProjectSummary : {}", projectSummaryDTO);
        ProjectSummary projectSummary = projectSummaryMapper.toEntity(projectSummaryDTO);
        projectSummary = projectSummaryRepository.save(projectSummary);
        return projectSummaryMapper.toDto(projectSummary);
    }

    @Override
    public ProjectSummaryDTO update(ProjectSummaryDTO projectSummaryDTO) {
        LOG.debug("Request to update ProjectSummary : {}", projectSummaryDTO);
        ProjectSummary projectSummary = projectSummaryMapper.toEntity(projectSummaryDTO);
        projectSummary.setIsPersisted();
        projectSummary = projectSummaryRepository.save(projectSummary);
        return projectSummaryMapper.toDto(projectSummary);
    }

    @Override
    public Optional<ProjectSummaryDTO> partialUpdate(ProjectSummaryDTO projectSummaryDTO) {
        LOG.debug("Request to partially update ProjectSummary : {}", projectSummaryDTO);

        return projectSummaryRepository
            .findById(projectSummaryDTO.getId())
            .map(existingProjectSummary -> {
                projectSummaryMapper.partialUpdate(existingProjectSummary, projectSummaryDTO);

                return existingProjectSummary;
            })
            .map(projectSummaryRepository::save)
            .map(projectSummaryMapper::toDto);
    }

    public Page<ProjectSummaryDTO> findAllWithEagerRelationships(Pageable pageable) {
        return projectSummaryRepository.findAllWithEagerRelationships(pageable).map(projectSummaryMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProjectSummaryDTO> findOne(Long id) {
        LOG.debug("Request to get ProjectSummary : {}", id);
        return projectSummaryRepository.findOneWithEagerRelationships(id).map(projectSummaryMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ProjectSummary : {}", id);
        projectSummaryRepository.deleteById(id);
    }
}
