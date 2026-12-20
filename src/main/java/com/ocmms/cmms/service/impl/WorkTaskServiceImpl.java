package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.WorkTask;
import com.ocmms.cmms.repository.WorkTaskRepository;
import com.ocmms.cmms.service.WorkTaskService;
import com.ocmms.cmms.service.dto.WorkTaskDTO;
import com.ocmms.cmms.service.mapper.WorkTaskMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.WorkTask}.
 */
@Service
@Transactional
public class WorkTaskServiceImpl implements WorkTaskService {

    private static final Logger LOG = LoggerFactory.getLogger(WorkTaskServiceImpl.class);

    private final WorkTaskRepository workTaskRepository;

    private final WorkTaskMapper workTaskMapper;

    public WorkTaskServiceImpl(WorkTaskRepository workTaskRepository, WorkTaskMapper workTaskMapper) {
        this.workTaskRepository = workTaskRepository;
        this.workTaskMapper = workTaskMapper;
    }

    @Override
    public WorkTaskDTO save(WorkTaskDTO workTaskDTO) {
        LOG.debug("Request to save WorkTask : {}", workTaskDTO);
        WorkTask workTask = workTaskMapper.toEntity(workTaskDTO);
        workTask = workTaskRepository.save(workTask);
        return workTaskMapper.toDto(workTask);
    }

    @Override
    public WorkTaskDTO update(WorkTaskDTO workTaskDTO) {
        LOG.debug("Request to update WorkTask : {}", workTaskDTO);
        WorkTask workTask = workTaskMapper.toEntity(workTaskDTO);
        workTask.setIsPersisted();
        workTask = workTaskRepository.save(workTask);
        return workTaskMapper.toDto(workTask);
    }

    @Override
    public Optional<WorkTaskDTO> partialUpdate(WorkTaskDTO workTaskDTO) {
        LOG.debug("Request to partially update WorkTask : {}", workTaskDTO);

        return workTaskRepository
            .findById(workTaskDTO.getId())
            .map(existingWorkTask -> {
                workTaskMapper.partialUpdate(existingWorkTask, workTaskDTO);

                return existingWorkTask;
            })
            .map(workTaskRepository::save)
            .map(workTaskMapper::toDto);
    }

    public Page<WorkTaskDTO> findAllWithEagerRelationships(Pageable pageable) {
        return workTaskRepository.findAllWithEagerRelationships(pageable).map(workTaskMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<WorkTaskDTO> findOne(Long id) {
        LOG.debug("Request to get WorkTask : {}", id);
        return workTaskRepository.findOneWithEagerRelationships(id).map(workTaskMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete WorkTask : {}", id);
        workTaskRepository.deleteById(id);
    }
}
