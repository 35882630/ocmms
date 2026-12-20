package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.SpecialEquipment;
import com.ocmms.cmms.repository.SpecialEquipmentRepository;
import com.ocmms.cmms.service.SpecialEquipmentService;
import com.ocmms.cmms.service.dto.SpecialEquipmentDTO;
import com.ocmms.cmms.service.mapper.SpecialEquipmentMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.SpecialEquipment}.
 */
@Service
@Transactional
public class SpecialEquipmentServiceImpl implements SpecialEquipmentService {

    private static final Logger LOG = LoggerFactory.getLogger(SpecialEquipmentServiceImpl.class);

    private final SpecialEquipmentRepository specialEquipmentRepository;

    private final SpecialEquipmentMapper specialEquipmentMapper;

    public SpecialEquipmentServiceImpl(
        SpecialEquipmentRepository specialEquipmentRepository,
        SpecialEquipmentMapper specialEquipmentMapper
    ) {
        this.specialEquipmentRepository = specialEquipmentRepository;
        this.specialEquipmentMapper = specialEquipmentMapper;
    }

    @Override
    public SpecialEquipmentDTO save(SpecialEquipmentDTO specialEquipmentDTO) {
        LOG.debug("Request to save SpecialEquipment : {}", specialEquipmentDTO);
        SpecialEquipment specialEquipment = specialEquipmentMapper.toEntity(specialEquipmentDTO);
        specialEquipment = specialEquipmentRepository.save(specialEquipment);
        return specialEquipmentMapper.toDto(specialEquipment);
    }

    @Override
    public SpecialEquipmentDTO update(SpecialEquipmentDTO specialEquipmentDTO) {
        LOG.debug("Request to update SpecialEquipment : {}", specialEquipmentDTO);
        SpecialEquipment specialEquipment = specialEquipmentMapper.toEntity(specialEquipmentDTO);
        specialEquipment.setIsPersisted();
        specialEquipment = specialEquipmentRepository.save(specialEquipment);
        return specialEquipmentMapper.toDto(specialEquipment);
    }

    @Override
    public Optional<SpecialEquipmentDTO> partialUpdate(SpecialEquipmentDTO specialEquipmentDTO) {
        LOG.debug("Request to partially update SpecialEquipment : {}", specialEquipmentDTO);

        return specialEquipmentRepository
            .findById(specialEquipmentDTO.getId())
            .map(existingSpecialEquipment -> {
                specialEquipmentMapper.partialUpdate(existingSpecialEquipment, specialEquipmentDTO);

                return existingSpecialEquipment;
            })
            .map(specialEquipmentRepository::save)
            .map(specialEquipmentMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SpecialEquipmentDTO> findOne(Long id) {
        LOG.debug("Request to get SpecialEquipment : {}", id);
        return specialEquipmentRepository.findById(id).map(specialEquipmentMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete SpecialEquipment : {}", id);
        specialEquipmentRepository.deleteById(id);
    }
}
