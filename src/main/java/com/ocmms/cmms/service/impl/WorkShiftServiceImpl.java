package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.WorkShift;
import com.ocmms.cmms.repository.WorkShiftRepository;
import com.ocmms.cmms.service.WorkShiftService;
import com.ocmms.cmms.service.dto.WorkShiftDTO;
import com.ocmms.cmms.service.mapper.WorkShiftMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.WorkShift}.
 */
@Service
@Transactional
public class WorkShiftServiceImpl implements WorkShiftService {

    private static final Logger LOG = LoggerFactory.getLogger(WorkShiftServiceImpl.class);

    private final WorkShiftRepository workShiftRepository;

    private final WorkShiftMapper workShiftMapper;

    public WorkShiftServiceImpl(WorkShiftRepository workShiftRepository, WorkShiftMapper workShiftMapper) {
        this.workShiftRepository = workShiftRepository;
        this.workShiftMapper = workShiftMapper;
    }

    @Override
    public WorkShiftDTO save(WorkShiftDTO workShiftDTO) {
        LOG.debug("Request to save WorkShift : {}", workShiftDTO);
        WorkShift workShift = workShiftMapper.toEntity(workShiftDTO);
        workShift = workShiftRepository.save(workShift);
        return workShiftMapper.toDto(workShift);
    }

    @Override
    public WorkShiftDTO update(WorkShiftDTO workShiftDTO) {
        LOG.debug("Request to update WorkShift : {}", workShiftDTO);
        WorkShift workShift = workShiftMapper.toEntity(workShiftDTO);
        workShift.setIsPersisted();
        workShift = workShiftRepository.save(workShift);
        return workShiftMapper.toDto(workShift);
    }

    @Override
    public Optional<WorkShiftDTO> partialUpdate(WorkShiftDTO workShiftDTO) {
        LOG.debug("Request to partially update WorkShift : {}", workShiftDTO);

        return workShiftRepository
            .findById(workShiftDTO.getId())
            .map(existingWorkShift -> {
                workShiftMapper.partialUpdate(existingWorkShift, workShiftDTO);

                return existingWorkShift;
            })
            .map(workShiftRepository::save)
            .map(workShiftMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<WorkShiftDTO> findOne(Long id) {
        LOG.debug("Request to get WorkShift : {}", id);
        return workShiftRepository.findById(id).map(workShiftMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete WorkShift : {}", id);
        workShiftRepository.deleteById(id);
    }
}
