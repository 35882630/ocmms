package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.ProjectExecutionRecord;
import com.ocmms.cmms.repository.ProjectExecutionRecordRepository;
import com.ocmms.cmms.service.ProjectExecutionRecordService;
import com.ocmms.cmms.service.dto.ProjectExecutionRecordDTO;
import com.ocmms.cmms.service.mapper.ProjectExecutionRecordMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ProjectExecutionRecord}.
 */
@Service
@Transactional
public class ProjectExecutionRecordServiceImpl implements ProjectExecutionRecordService {

    private static final Logger LOG = LoggerFactory.getLogger(ProjectExecutionRecordServiceImpl.class);

    private final ProjectExecutionRecordRepository projectExecutionRecordRepository;

    private final ProjectExecutionRecordMapper projectExecutionRecordMapper;

    public ProjectExecutionRecordServiceImpl(
        ProjectExecutionRecordRepository projectExecutionRecordRepository,
        ProjectExecutionRecordMapper projectExecutionRecordMapper
    ) {
        this.projectExecutionRecordRepository = projectExecutionRecordRepository;
        this.projectExecutionRecordMapper = projectExecutionRecordMapper;
    }

    @Override
    public ProjectExecutionRecordDTO save(ProjectExecutionRecordDTO projectExecutionRecordDTO) {
        LOG.debug("Request to save ProjectExecutionRecord : {}", projectExecutionRecordDTO);
        ProjectExecutionRecord projectExecutionRecord = projectExecutionRecordMapper.toEntity(projectExecutionRecordDTO);
        projectExecutionRecord = projectExecutionRecordRepository.save(projectExecutionRecord);
        return projectExecutionRecordMapper.toDto(projectExecutionRecord);
    }

    @Override
    public ProjectExecutionRecordDTO update(ProjectExecutionRecordDTO projectExecutionRecordDTO) {
        LOG.debug("Request to update ProjectExecutionRecord : {}", projectExecutionRecordDTO);
        ProjectExecutionRecord projectExecutionRecord = projectExecutionRecordMapper.toEntity(projectExecutionRecordDTO);
        projectExecutionRecord.setIsPersisted();
        projectExecutionRecord = projectExecutionRecordRepository.save(projectExecutionRecord);
        return projectExecutionRecordMapper.toDto(projectExecutionRecord);
    }

    @Override
    public Optional<ProjectExecutionRecordDTO> partialUpdate(ProjectExecutionRecordDTO projectExecutionRecordDTO) {
        LOG.debug("Request to partially update ProjectExecutionRecord : {}", projectExecutionRecordDTO);

        return projectExecutionRecordRepository
            .findById(projectExecutionRecordDTO.getId())
            .map(existingProjectExecutionRecord -> {
                projectExecutionRecordMapper.partialUpdate(existingProjectExecutionRecord, projectExecutionRecordDTO);

                return existingProjectExecutionRecord;
            })
            .map(projectExecutionRecordRepository::save)
            .map(projectExecutionRecordMapper::toDto);
    }

    public Page<ProjectExecutionRecordDTO> findAllWithEagerRelationships(Pageable pageable) {
        return projectExecutionRecordRepository.findAllWithEagerRelationships(pageable).map(projectExecutionRecordMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProjectExecutionRecordDTO> findOne(Long id) {
        LOG.debug("Request to get ProjectExecutionRecord : {}", id);
        return projectExecutionRecordRepository.findOneWithEagerRelationships(id).map(projectExecutionRecordMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ProjectExecutionRecord : {}", id);
        projectExecutionRecordRepository.deleteById(id);
    }
}
