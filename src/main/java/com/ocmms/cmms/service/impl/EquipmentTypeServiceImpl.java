package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.EquipmentType;
import com.ocmms.cmms.repository.EquipmentTypeRepository;
import com.ocmms.cmms.service.EquipmentTypeService;
import com.ocmms.cmms.service.dto.EquipmentTypeDTO;
import com.ocmms.cmms.service.mapper.EquipmentTypeMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.EquipmentType}.
 */
@Service
@Transactional
public class EquipmentTypeServiceImpl implements EquipmentTypeService {

    private static final Logger LOG = LoggerFactory.getLogger(EquipmentTypeServiceImpl.class);

    private final EquipmentTypeRepository equipmentTypeRepository;

    private final EquipmentTypeMapper equipmentTypeMapper;

    public EquipmentTypeServiceImpl(EquipmentTypeRepository equipmentTypeRepository, EquipmentTypeMapper equipmentTypeMapper) {
        this.equipmentTypeRepository = equipmentTypeRepository;
        this.equipmentTypeMapper = equipmentTypeMapper;
    }

    @Override
    public EquipmentTypeDTO save(EquipmentTypeDTO equipmentTypeDTO) {
        LOG.debug("Request to save EquipmentType : {}", equipmentTypeDTO);
        EquipmentType equipmentType = equipmentTypeMapper.toEntity(equipmentTypeDTO);
        equipmentType = equipmentTypeRepository.save(equipmentType);
        return equipmentTypeMapper.toDto(equipmentType);
    }

    @Override
    public EquipmentTypeDTO update(EquipmentTypeDTO equipmentTypeDTO) {
        LOG.debug("Request to update EquipmentType : {}", equipmentTypeDTO);
        EquipmentType equipmentType = equipmentTypeMapper.toEntity(equipmentTypeDTO);
        equipmentType.setIsPersisted();
        equipmentType = equipmentTypeRepository.save(equipmentType);
        return equipmentTypeMapper.toDto(equipmentType);
    }

    @Override
    public Optional<EquipmentTypeDTO> partialUpdate(EquipmentTypeDTO equipmentTypeDTO) {
        LOG.debug("Request to partially update EquipmentType : {}", equipmentTypeDTO);

        return equipmentTypeRepository
            .findById(equipmentTypeDTO.getId())
            .map(existingEquipmentType -> {
                equipmentTypeMapper.partialUpdate(existingEquipmentType, equipmentTypeDTO);

                return existingEquipmentType;
            })
            .map(equipmentTypeRepository::save)
            .map(equipmentTypeMapper::toDto);
    }

    public Page<EquipmentTypeDTO> findAllWithEagerRelationships(Pageable pageable) {
        return equipmentTypeRepository.findAllWithEagerRelationships(pageable).map(equipmentTypeMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<EquipmentTypeDTO> findOne(Long id) {
        LOG.debug("Request to get EquipmentType : {}", id);
        return equipmentTypeRepository.findOneWithEagerRelationships(id).map(equipmentTypeMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete EquipmentType : {}", id);
        equipmentTypeRepository.deleteById(id);
    }
}
