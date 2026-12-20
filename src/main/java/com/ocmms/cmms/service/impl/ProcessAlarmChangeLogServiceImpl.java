package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.ProcessAlarmChangeLog;
import com.ocmms.cmms.repository.ProcessAlarmChangeLogRepository;
import com.ocmms.cmms.service.ProcessAlarmChangeLogService;
import com.ocmms.cmms.service.dto.ProcessAlarmChangeLogDTO;
import com.ocmms.cmms.service.mapper.ProcessAlarmChangeLogMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ProcessAlarmChangeLog}.
 */
@Service
@Transactional
public class ProcessAlarmChangeLogServiceImpl implements ProcessAlarmChangeLogService {

    private static final Logger LOG = LoggerFactory.getLogger(ProcessAlarmChangeLogServiceImpl.class);

    private final ProcessAlarmChangeLogRepository processAlarmChangeLogRepository;

    private final ProcessAlarmChangeLogMapper processAlarmChangeLogMapper;

    public ProcessAlarmChangeLogServiceImpl(
        ProcessAlarmChangeLogRepository processAlarmChangeLogRepository,
        ProcessAlarmChangeLogMapper processAlarmChangeLogMapper
    ) {
        this.processAlarmChangeLogRepository = processAlarmChangeLogRepository;
        this.processAlarmChangeLogMapper = processAlarmChangeLogMapper;
    }

    @Override
    public ProcessAlarmChangeLogDTO save(ProcessAlarmChangeLogDTO processAlarmChangeLogDTO) {
        LOG.debug("Request to save ProcessAlarmChangeLog : {}", processAlarmChangeLogDTO);
        ProcessAlarmChangeLog processAlarmChangeLog = processAlarmChangeLogMapper.toEntity(processAlarmChangeLogDTO);
        processAlarmChangeLog = processAlarmChangeLogRepository.save(processAlarmChangeLog);
        return processAlarmChangeLogMapper.toDto(processAlarmChangeLog);
    }

    @Override
    public ProcessAlarmChangeLogDTO update(ProcessAlarmChangeLogDTO processAlarmChangeLogDTO) {
        LOG.debug("Request to update ProcessAlarmChangeLog : {}", processAlarmChangeLogDTO);
        ProcessAlarmChangeLog processAlarmChangeLog = processAlarmChangeLogMapper.toEntity(processAlarmChangeLogDTO);
        processAlarmChangeLog.setIsPersisted();
        processAlarmChangeLog = processAlarmChangeLogRepository.save(processAlarmChangeLog);
        return processAlarmChangeLogMapper.toDto(processAlarmChangeLog);
    }

    @Override
    public Optional<ProcessAlarmChangeLogDTO> partialUpdate(ProcessAlarmChangeLogDTO processAlarmChangeLogDTO) {
        LOG.debug("Request to partially update ProcessAlarmChangeLog : {}", processAlarmChangeLogDTO);

        return processAlarmChangeLogRepository
            .findById(processAlarmChangeLogDTO.getId())
            .map(existingProcessAlarmChangeLog -> {
                processAlarmChangeLogMapper.partialUpdate(existingProcessAlarmChangeLog, processAlarmChangeLogDTO);

                return existingProcessAlarmChangeLog;
            })
            .map(processAlarmChangeLogRepository::save)
            .map(processAlarmChangeLogMapper::toDto);
    }

    public Page<ProcessAlarmChangeLogDTO> findAllWithEagerRelationships(Pageable pageable) {
        return processAlarmChangeLogRepository.findAllWithEagerRelationships(pageable).map(processAlarmChangeLogMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProcessAlarmChangeLogDTO> findOne(Long id) {
        LOG.debug("Request to get ProcessAlarmChangeLog : {}", id);
        return processAlarmChangeLogRepository.findOneWithEagerRelationships(id).map(processAlarmChangeLogMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ProcessAlarmChangeLog : {}", id);
        processAlarmChangeLogRepository.deleteById(id);
    }
}
