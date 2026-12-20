package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.ProjectCostRecord;
import com.ocmms.cmms.repository.ProjectCostRecordRepository;
import com.ocmms.cmms.service.ProjectCostRecordService;
import com.ocmms.cmms.service.dto.ProjectCostRecordDTO;
import com.ocmms.cmms.service.mapper.ProjectCostRecordMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ProjectCostRecord}.
 */
@Service
@Transactional
public class ProjectCostRecordServiceImpl implements ProjectCostRecordService {

    private static final Logger LOG = LoggerFactory.getLogger(ProjectCostRecordServiceImpl.class);

    private final ProjectCostRecordRepository projectCostRecordRepository;

    private final ProjectCostRecordMapper projectCostRecordMapper;

    public ProjectCostRecordServiceImpl(
        ProjectCostRecordRepository projectCostRecordRepository,
        ProjectCostRecordMapper projectCostRecordMapper
    ) {
        this.projectCostRecordRepository = projectCostRecordRepository;
        this.projectCostRecordMapper = projectCostRecordMapper;
    }

    @Override
    public ProjectCostRecordDTO save(ProjectCostRecordDTO projectCostRecordDTO) {
        LOG.debug("Request to save ProjectCostRecord : {}", projectCostRecordDTO);
        ProjectCostRecord projectCostRecord = projectCostRecordMapper.toEntity(projectCostRecordDTO);
        projectCostRecord = projectCostRecordRepository.save(projectCostRecord);
        return projectCostRecordMapper.toDto(projectCostRecord);
    }

    @Override
    public ProjectCostRecordDTO update(ProjectCostRecordDTO projectCostRecordDTO) {
        LOG.debug("Request to update ProjectCostRecord : {}", projectCostRecordDTO);
        ProjectCostRecord projectCostRecord = projectCostRecordMapper.toEntity(projectCostRecordDTO);
        projectCostRecord.setIsPersisted();
        projectCostRecord = projectCostRecordRepository.save(projectCostRecord);
        return projectCostRecordMapper.toDto(projectCostRecord);
    }

    @Override
    public Optional<ProjectCostRecordDTO> partialUpdate(ProjectCostRecordDTO projectCostRecordDTO) {
        LOG.debug("Request to partially update ProjectCostRecord : {}", projectCostRecordDTO);

        return projectCostRecordRepository
            .findById(projectCostRecordDTO.getId())
            .map(existingProjectCostRecord -> {
                projectCostRecordMapper.partialUpdate(existingProjectCostRecord, projectCostRecordDTO);

                return existingProjectCostRecord;
            })
            .map(projectCostRecordRepository::save)
            .map(projectCostRecordMapper::toDto);
    }

    public Page<ProjectCostRecordDTO> findAllWithEagerRelationships(Pageable pageable) {
        return projectCostRecordRepository.findAllWithEagerRelationships(pageable).map(projectCostRecordMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProjectCostRecordDTO> findOne(Long id) {
        LOG.debug("Request to get ProjectCostRecord : {}", id);
        return projectCostRecordRepository.findOneWithEagerRelationships(id).map(projectCostRecordMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ProjectCostRecord : {}", id);
        projectCostRecordRepository.deleteById(id);
    }
}
