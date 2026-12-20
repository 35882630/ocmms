package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.EquipmentStatus;
import com.ocmms.cmms.repository.EquipmentStatusRepository;
import com.ocmms.cmms.service.EquipmentStatusService;
import com.ocmms.cmms.service.dto.EquipmentStatusDTO;
import com.ocmms.cmms.service.mapper.EquipmentStatusMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.EquipmentStatus}.
 */
@Service
@Transactional
public class EquipmentStatusServiceImpl implements EquipmentStatusService {

    private static final Logger LOG = LoggerFactory.getLogger(EquipmentStatusServiceImpl.class);

    private final EquipmentStatusRepository equipmentStatusRepository;

    private final EquipmentStatusMapper equipmentStatusMapper;

    public EquipmentStatusServiceImpl(EquipmentStatusRepository equipmentStatusRepository, EquipmentStatusMapper equipmentStatusMapper) {
        this.equipmentStatusRepository = equipmentStatusRepository;
        this.equipmentStatusMapper = equipmentStatusMapper;
    }

    @Override
    public EquipmentStatusDTO save(EquipmentStatusDTO equipmentStatusDTO) {
        LOG.debug("Request to save EquipmentStatus : {}", equipmentStatusDTO);
        EquipmentStatus equipmentStatus = equipmentStatusMapper.toEntity(equipmentStatusDTO);
        equipmentStatus = equipmentStatusRepository.save(equipmentStatus);
        return equipmentStatusMapper.toDto(equipmentStatus);
    }

    @Override
    public EquipmentStatusDTO update(EquipmentStatusDTO equipmentStatusDTO) {
        LOG.debug("Request to update EquipmentStatus : {}", equipmentStatusDTO);
        EquipmentStatus equipmentStatus = equipmentStatusMapper.toEntity(equipmentStatusDTO);
        equipmentStatus.setIsPersisted();
        equipmentStatus = equipmentStatusRepository.save(equipmentStatus);
        return equipmentStatusMapper.toDto(equipmentStatus);
    }

    @Override
    public Optional<EquipmentStatusDTO> partialUpdate(EquipmentStatusDTO equipmentStatusDTO) {
        LOG.debug("Request to partially update EquipmentStatus : {}", equipmentStatusDTO);

        return equipmentStatusRepository
            .findById(equipmentStatusDTO.getId())
            .map(existingEquipmentStatus -> {
                equipmentStatusMapper.partialUpdate(existingEquipmentStatus, equipmentStatusDTO);

                return existingEquipmentStatus;
            })
            .map(equipmentStatusRepository::save)
            .map(equipmentStatusMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<EquipmentStatusDTO> findOne(Long id) {
        LOG.debug("Request to get EquipmentStatus : {}", id);
        return equipmentStatusRepository.findById(id).map(equipmentStatusMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete EquipmentStatus : {}", id);
        equipmentStatusRepository.deleteById(id);
    }
}
