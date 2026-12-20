package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.AlarmPriority;
import com.ocmms.cmms.repository.AlarmPriorityRepository;
import com.ocmms.cmms.service.AlarmPriorityService;
import com.ocmms.cmms.service.dto.AlarmPriorityDTO;
import com.ocmms.cmms.service.mapper.AlarmPriorityMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.AlarmPriority}.
 */
@Service
@Transactional
public class AlarmPriorityServiceImpl implements AlarmPriorityService {

    private static final Logger LOG = LoggerFactory.getLogger(AlarmPriorityServiceImpl.class);

    private final AlarmPriorityRepository alarmPriorityRepository;

    private final AlarmPriorityMapper alarmPriorityMapper;

    public AlarmPriorityServiceImpl(AlarmPriorityRepository alarmPriorityRepository, AlarmPriorityMapper alarmPriorityMapper) {
        this.alarmPriorityRepository = alarmPriorityRepository;
        this.alarmPriorityMapper = alarmPriorityMapper;
    }

    @Override
    public AlarmPriorityDTO save(AlarmPriorityDTO alarmPriorityDTO) {
        LOG.debug("Request to save AlarmPriority : {}", alarmPriorityDTO);
        AlarmPriority alarmPriority = alarmPriorityMapper.toEntity(alarmPriorityDTO);
        alarmPriority = alarmPriorityRepository.save(alarmPriority);
        return alarmPriorityMapper.toDto(alarmPriority);
    }

    @Override
    public AlarmPriorityDTO update(AlarmPriorityDTO alarmPriorityDTO) {
        LOG.debug("Request to update AlarmPriority : {}", alarmPriorityDTO);
        AlarmPriority alarmPriority = alarmPriorityMapper.toEntity(alarmPriorityDTO);
        alarmPriority.setIsPersisted();
        alarmPriority = alarmPriorityRepository.save(alarmPriority);
        return alarmPriorityMapper.toDto(alarmPriority);
    }

    @Override
    public Optional<AlarmPriorityDTO> partialUpdate(AlarmPriorityDTO alarmPriorityDTO) {
        LOG.debug("Request to partially update AlarmPriority : {}", alarmPriorityDTO);

        return alarmPriorityRepository
            .findById(alarmPriorityDTO.getId())
            .map(existingAlarmPriority -> {
                alarmPriorityMapper.partialUpdate(existingAlarmPriority, alarmPriorityDTO);

                return existingAlarmPriority;
            })
            .map(alarmPriorityRepository::save)
            .map(alarmPriorityMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AlarmPriorityDTO> findOne(Long id) {
        LOG.debug("Request to get AlarmPriority : {}", id);
        return alarmPriorityRepository.findById(id).map(alarmPriorityMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete AlarmPriority : {}", id);
        alarmPriorityRepository.deleteById(id);
    }
}
