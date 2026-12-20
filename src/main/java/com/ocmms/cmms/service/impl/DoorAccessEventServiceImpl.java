package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.DoorAccessEvent;
import com.ocmms.cmms.repository.DoorAccessEventRepository;
import com.ocmms.cmms.service.DoorAccessEventService;
import com.ocmms.cmms.service.dto.DoorAccessEventDTO;
import com.ocmms.cmms.service.mapper.DoorAccessEventMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.DoorAccessEvent}.
 */
@Service
@Transactional
public class DoorAccessEventServiceImpl implements DoorAccessEventService {

    private static final Logger LOG = LoggerFactory.getLogger(DoorAccessEventServiceImpl.class);

    private final DoorAccessEventRepository doorAccessEventRepository;

    private final DoorAccessEventMapper doorAccessEventMapper;

    public DoorAccessEventServiceImpl(DoorAccessEventRepository doorAccessEventRepository, DoorAccessEventMapper doorAccessEventMapper) {
        this.doorAccessEventRepository = doorAccessEventRepository;
        this.doorAccessEventMapper = doorAccessEventMapper;
    }

    @Override
    public DoorAccessEventDTO save(DoorAccessEventDTO doorAccessEventDTO) {
        LOG.debug("Request to save DoorAccessEvent : {}", doorAccessEventDTO);
        DoorAccessEvent doorAccessEvent = doorAccessEventMapper.toEntity(doorAccessEventDTO);
        doorAccessEvent = doorAccessEventRepository.save(doorAccessEvent);
        return doorAccessEventMapper.toDto(doorAccessEvent);
    }

    @Override
    public DoorAccessEventDTO update(DoorAccessEventDTO doorAccessEventDTO) {
        LOG.debug("Request to update DoorAccessEvent : {}", doorAccessEventDTO);
        DoorAccessEvent doorAccessEvent = doorAccessEventMapper.toEntity(doorAccessEventDTO);
        doorAccessEvent.setIsPersisted();
        doorAccessEvent = doorAccessEventRepository.save(doorAccessEvent);
        return doorAccessEventMapper.toDto(doorAccessEvent);
    }

    @Override
    public Optional<DoorAccessEventDTO> partialUpdate(DoorAccessEventDTO doorAccessEventDTO) {
        LOG.debug("Request to partially update DoorAccessEvent : {}", doorAccessEventDTO);

        return doorAccessEventRepository
            .findById(doorAccessEventDTO.getId())
            .map(existingDoorAccessEvent -> {
                doorAccessEventMapper.partialUpdate(existingDoorAccessEvent, doorAccessEventDTO);

                return existingDoorAccessEvent;
            })
            .map(doorAccessEventRepository::save)
            .map(doorAccessEventMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DoorAccessEventDTO> findOne(Long id) {
        LOG.debug("Request to get DoorAccessEvent : {}", id);
        return doorAccessEventRepository.findById(id).map(doorAccessEventMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete DoorAccessEvent : {}", id);
        doorAccessEventRepository.deleteById(id);
    }
}
