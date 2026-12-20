package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.ShiftAssignment;
import com.ocmms.cmms.repository.ShiftAssignmentRepository;
import com.ocmms.cmms.service.ShiftAssignmentService;
import com.ocmms.cmms.service.dto.ShiftAssignmentDTO;
import com.ocmms.cmms.service.mapper.ShiftAssignmentMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ShiftAssignment}.
 */
@Service
@Transactional
public class ShiftAssignmentServiceImpl implements ShiftAssignmentService {

    private static final Logger LOG = LoggerFactory.getLogger(ShiftAssignmentServiceImpl.class);

    private final ShiftAssignmentRepository shiftAssignmentRepository;

    private final ShiftAssignmentMapper shiftAssignmentMapper;

    public ShiftAssignmentServiceImpl(ShiftAssignmentRepository shiftAssignmentRepository, ShiftAssignmentMapper shiftAssignmentMapper) {
        this.shiftAssignmentRepository = shiftAssignmentRepository;
        this.shiftAssignmentMapper = shiftAssignmentMapper;
    }

    @Override
    public ShiftAssignmentDTO save(ShiftAssignmentDTO shiftAssignmentDTO) {
        LOG.debug("Request to save ShiftAssignment : {}", shiftAssignmentDTO);
        ShiftAssignment shiftAssignment = shiftAssignmentMapper.toEntity(shiftAssignmentDTO);
        shiftAssignment = shiftAssignmentRepository.save(shiftAssignment);
        return shiftAssignmentMapper.toDto(shiftAssignment);
    }

    @Override
    public ShiftAssignmentDTO update(ShiftAssignmentDTO shiftAssignmentDTO) {
        LOG.debug("Request to update ShiftAssignment : {}", shiftAssignmentDTO);
        ShiftAssignment shiftAssignment = shiftAssignmentMapper.toEntity(shiftAssignmentDTO);
        shiftAssignment.setIsPersisted();
        shiftAssignment = shiftAssignmentRepository.save(shiftAssignment);
        return shiftAssignmentMapper.toDto(shiftAssignment);
    }

    @Override
    public Optional<ShiftAssignmentDTO> partialUpdate(ShiftAssignmentDTO shiftAssignmentDTO) {
        LOG.debug("Request to partially update ShiftAssignment : {}", shiftAssignmentDTO);

        return shiftAssignmentRepository
            .findById(shiftAssignmentDTO.getId())
            .map(existingShiftAssignment -> {
                shiftAssignmentMapper.partialUpdate(existingShiftAssignment, shiftAssignmentDTO);

                return existingShiftAssignment;
            })
            .map(shiftAssignmentRepository::save)
            .map(shiftAssignmentMapper::toDto);
    }

    public Page<ShiftAssignmentDTO> findAllWithEagerRelationships(Pageable pageable) {
        return shiftAssignmentRepository.findAllWithEagerRelationships(pageable).map(shiftAssignmentMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ShiftAssignmentDTO> findOne(Long id) {
        LOG.debug("Request to get ShiftAssignment : {}", id);
        return shiftAssignmentRepository.findOneWithEagerRelationships(id).map(shiftAssignmentMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ShiftAssignment : {}", id);
        shiftAssignmentRepository.deleteById(id);
    }
}
