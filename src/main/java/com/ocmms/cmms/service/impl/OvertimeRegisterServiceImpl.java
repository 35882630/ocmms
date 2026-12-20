package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.OvertimeRegister;
import com.ocmms.cmms.repository.OvertimeRegisterRepository;
import com.ocmms.cmms.service.OvertimeRegisterService;
import com.ocmms.cmms.service.dto.OvertimeRegisterDTO;
import com.ocmms.cmms.service.mapper.OvertimeRegisterMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.OvertimeRegister}.
 */
@Service
@Transactional
public class OvertimeRegisterServiceImpl implements OvertimeRegisterService {

    private static final Logger LOG = LoggerFactory.getLogger(OvertimeRegisterServiceImpl.class);

    private final OvertimeRegisterRepository overtimeRegisterRepository;

    private final OvertimeRegisterMapper overtimeRegisterMapper;

    public OvertimeRegisterServiceImpl(
        OvertimeRegisterRepository overtimeRegisterRepository,
        OvertimeRegisterMapper overtimeRegisterMapper
    ) {
        this.overtimeRegisterRepository = overtimeRegisterRepository;
        this.overtimeRegisterMapper = overtimeRegisterMapper;
    }

    @Override
    public OvertimeRegisterDTO save(OvertimeRegisterDTO overtimeRegisterDTO) {
        LOG.debug("Request to save OvertimeRegister : {}", overtimeRegisterDTO);
        OvertimeRegister overtimeRegister = overtimeRegisterMapper.toEntity(overtimeRegisterDTO);
        overtimeRegister = overtimeRegisterRepository.save(overtimeRegister);
        return overtimeRegisterMapper.toDto(overtimeRegister);
    }

    @Override
    public OvertimeRegisterDTO update(OvertimeRegisterDTO overtimeRegisterDTO) {
        LOG.debug("Request to update OvertimeRegister : {}", overtimeRegisterDTO);
        OvertimeRegister overtimeRegister = overtimeRegisterMapper.toEntity(overtimeRegisterDTO);
        overtimeRegister.setIsPersisted();
        overtimeRegister = overtimeRegisterRepository.save(overtimeRegister);
        return overtimeRegisterMapper.toDto(overtimeRegister);
    }

    @Override
    public Optional<OvertimeRegisterDTO> partialUpdate(OvertimeRegisterDTO overtimeRegisterDTO) {
        LOG.debug("Request to partially update OvertimeRegister : {}", overtimeRegisterDTO);

        return overtimeRegisterRepository
            .findById(overtimeRegisterDTO.getId())
            .map(existingOvertimeRegister -> {
                overtimeRegisterMapper.partialUpdate(existingOvertimeRegister, overtimeRegisterDTO);

                return existingOvertimeRegister;
            })
            .map(overtimeRegisterRepository::save)
            .map(overtimeRegisterMapper::toDto);
    }

    public Page<OvertimeRegisterDTO> findAllWithEagerRelationships(Pageable pageable) {
        return overtimeRegisterRepository.findAllWithEagerRelationships(pageable).map(overtimeRegisterMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<OvertimeRegisterDTO> findOne(Long id) {
        LOG.debug("Request to get OvertimeRegister : {}", id);
        return overtimeRegisterRepository.findOneWithEagerRelationships(id).map(overtimeRegisterMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete OvertimeRegister : {}", id);
        overtimeRegisterRepository.deleteById(id);
    }
}
