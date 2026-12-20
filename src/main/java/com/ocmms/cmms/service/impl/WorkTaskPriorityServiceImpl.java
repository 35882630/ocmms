package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.WorkTaskPriority;
import com.ocmms.cmms.repository.WorkTaskPriorityRepository;
import com.ocmms.cmms.service.WorkTaskPriorityService;
import com.ocmms.cmms.service.dto.WorkTaskPriorityDTO;
import com.ocmms.cmms.service.mapper.WorkTaskPriorityMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.WorkTaskPriority}.
 */
@Service
@Transactional
public class WorkTaskPriorityServiceImpl implements WorkTaskPriorityService {

    private static final Logger LOG = LoggerFactory.getLogger(WorkTaskPriorityServiceImpl.class);

    private final WorkTaskPriorityRepository workTaskPriorityRepository;

    private final WorkTaskPriorityMapper workTaskPriorityMapper;

    public WorkTaskPriorityServiceImpl(
        WorkTaskPriorityRepository workTaskPriorityRepository,
        WorkTaskPriorityMapper workTaskPriorityMapper
    ) {
        this.workTaskPriorityRepository = workTaskPriorityRepository;
        this.workTaskPriorityMapper = workTaskPriorityMapper;
    }

    @Override
    public WorkTaskPriorityDTO save(WorkTaskPriorityDTO workTaskPriorityDTO) {
        LOG.debug("Request to save WorkTaskPriority : {}", workTaskPriorityDTO);
        WorkTaskPriority workTaskPriority = workTaskPriorityMapper.toEntity(workTaskPriorityDTO);
        workTaskPriority = workTaskPriorityRepository.save(workTaskPriority);
        return workTaskPriorityMapper.toDto(workTaskPriority);
    }

    @Override
    public WorkTaskPriorityDTO update(WorkTaskPriorityDTO workTaskPriorityDTO) {
        LOG.debug("Request to update WorkTaskPriority : {}", workTaskPriorityDTO);
        WorkTaskPriority workTaskPriority = workTaskPriorityMapper.toEntity(workTaskPriorityDTO);
        workTaskPriority.setIsPersisted();
        workTaskPriority = workTaskPriorityRepository.save(workTaskPriority);
        return workTaskPriorityMapper.toDto(workTaskPriority);
    }

    @Override
    public Optional<WorkTaskPriorityDTO> partialUpdate(WorkTaskPriorityDTO workTaskPriorityDTO) {
        LOG.debug("Request to partially update WorkTaskPriority : {}", workTaskPriorityDTO);

        return workTaskPriorityRepository
            .findById(workTaskPriorityDTO.getId())
            .map(existingWorkTaskPriority -> {
                workTaskPriorityMapper.partialUpdate(existingWorkTaskPriority, workTaskPriorityDTO);

                return existingWorkTaskPriority;
            })
            .map(workTaskPriorityRepository::save)
            .map(workTaskPriorityMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<WorkTaskPriorityDTO> findOne(Long id) {
        LOG.debug("Request to get WorkTaskPriority : {}", id);
        return workTaskPriorityRepository.findById(id).map(workTaskPriorityMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete WorkTaskPriority : {}", id);
        workTaskPriorityRepository.deleteById(id);
    }
}
