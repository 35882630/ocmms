package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.AccessControlDoor;
import com.ocmms.cmms.repository.AccessControlDoorRepository;
import com.ocmms.cmms.service.AccessControlDoorService;
import com.ocmms.cmms.service.dto.AccessControlDoorDTO;
import com.ocmms.cmms.service.mapper.AccessControlDoorMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.AccessControlDoor}.
 */
@Service
@Transactional
public class AccessControlDoorServiceImpl implements AccessControlDoorService {

    private static final Logger LOG = LoggerFactory.getLogger(AccessControlDoorServiceImpl.class);

    private final AccessControlDoorRepository accessControlDoorRepository;

    private final AccessControlDoorMapper accessControlDoorMapper;

    public AccessControlDoorServiceImpl(
        AccessControlDoorRepository accessControlDoorRepository,
        AccessControlDoorMapper accessControlDoorMapper
    ) {
        this.accessControlDoorRepository = accessControlDoorRepository;
        this.accessControlDoorMapper = accessControlDoorMapper;
    }

    @Override
    public AccessControlDoorDTO save(AccessControlDoorDTO accessControlDoorDTO) {
        LOG.debug("Request to save AccessControlDoor : {}", accessControlDoorDTO);
        AccessControlDoor accessControlDoor = accessControlDoorMapper.toEntity(accessControlDoorDTO);
        accessControlDoor = accessControlDoorRepository.save(accessControlDoor);
        return accessControlDoorMapper.toDto(accessControlDoor);
    }

    @Override
    public AccessControlDoorDTO update(AccessControlDoorDTO accessControlDoorDTO) {
        LOG.debug("Request to update AccessControlDoor : {}", accessControlDoorDTO);
        AccessControlDoor accessControlDoor = accessControlDoorMapper.toEntity(accessControlDoorDTO);
        accessControlDoor.setIsPersisted();
        accessControlDoor = accessControlDoorRepository.save(accessControlDoor);
        return accessControlDoorMapper.toDto(accessControlDoor);
    }

    @Override
    public Optional<AccessControlDoorDTO> partialUpdate(AccessControlDoorDTO accessControlDoorDTO) {
        LOG.debug("Request to partially update AccessControlDoor : {}", accessControlDoorDTO);

        return accessControlDoorRepository
            .findById(accessControlDoorDTO.getId())
            .map(existingAccessControlDoor -> {
                accessControlDoorMapper.partialUpdate(existingAccessControlDoor, accessControlDoorDTO);

                return existingAccessControlDoor;
            })
            .map(accessControlDoorRepository::save)
            .map(accessControlDoorMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AccessControlDoorDTO> findOne(Long id) {
        LOG.debug("Request to get AccessControlDoor : {}", id);
        return accessControlDoorRepository.findById(id).map(accessControlDoorMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete AccessControlDoor : {}", id);
        accessControlDoorRepository.deleteById(id);
    }
}
