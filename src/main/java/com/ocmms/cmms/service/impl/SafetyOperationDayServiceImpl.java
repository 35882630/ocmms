package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.SafetyOperationDay;
import com.ocmms.cmms.repository.SafetyOperationDayRepository;
import com.ocmms.cmms.service.SafetyOperationDayService;
import com.ocmms.cmms.service.dto.SafetyOperationDayDTO;
import com.ocmms.cmms.service.mapper.SafetyOperationDayMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.SafetyOperationDay}.
 */
@Service
@Transactional
public class SafetyOperationDayServiceImpl implements SafetyOperationDayService {

    private static final Logger LOG = LoggerFactory.getLogger(SafetyOperationDayServiceImpl.class);

    private final SafetyOperationDayRepository safetyOperationDayRepository;

    private final SafetyOperationDayMapper safetyOperationDayMapper;

    public SafetyOperationDayServiceImpl(
        SafetyOperationDayRepository safetyOperationDayRepository,
        SafetyOperationDayMapper safetyOperationDayMapper
    ) {
        this.safetyOperationDayRepository = safetyOperationDayRepository;
        this.safetyOperationDayMapper = safetyOperationDayMapper;
    }

    @Override
    public SafetyOperationDayDTO save(SafetyOperationDayDTO safetyOperationDayDTO) {
        LOG.debug("Request to save SafetyOperationDay : {}", safetyOperationDayDTO);
        SafetyOperationDay safetyOperationDay = safetyOperationDayMapper.toEntity(safetyOperationDayDTO);
        safetyOperationDay = safetyOperationDayRepository.save(safetyOperationDay);
        return safetyOperationDayMapper.toDto(safetyOperationDay);
    }

    @Override
    public SafetyOperationDayDTO update(SafetyOperationDayDTO safetyOperationDayDTO) {
        LOG.debug("Request to update SafetyOperationDay : {}", safetyOperationDayDTO);
        SafetyOperationDay safetyOperationDay = safetyOperationDayMapper.toEntity(safetyOperationDayDTO);
        safetyOperationDay.setIsPersisted();
        safetyOperationDay = safetyOperationDayRepository.save(safetyOperationDay);
        return safetyOperationDayMapper.toDto(safetyOperationDay);
    }

    @Override
    public Optional<SafetyOperationDayDTO> partialUpdate(SafetyOperationDayDTO safetyOperationDayDTO) {
        LOG.debug("Request to partially update SafetyOperationDay : {}", safetyOperationDayDTO);

        return safetyOperationDayRepository
            .findById(safetyOperationDayDTO.getId())
            .map(existingSafetyOperationDay -> {
                safetyOperationDayMapper.partialUpdate(existingSafetyOperationDay, safetyOperationDayDTO);

                return existingSafetyOperationDay;
            })
            .map(safetyOperationDayRepository::save)
            .map(safetyOperationDayMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SafetyOperationDayDTO> findOne(Long id) {
        LOG.debug("Request to get SafetyOperationDay : {}", id);
        return safetyOperationDayRepository.findById(id).map(safetyOperationDayMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete SafetyOperationDay : {}", id);
        safetyOperationDayRepository.deleteById(id);
    }
}
