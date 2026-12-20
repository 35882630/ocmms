package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.SolarFaultDiagnosis;
import com.ocmms.cmms.repository.SolarFaultDiagnosisRepository;
import com.ocmms.cmms.service.SolarFaultDiagnosisService;
import com.ocmms.cmms.service.dto.SolarFaultDiagnosisDTO;
import com.ocmms.cmms.service.mapper.SolarFaultDiagnosisMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.SolarFaultDiagnosis}.
 */
@Service
@Transactional
public class SolarFaultDiagnosisServiceImpl implements SolarFaultDiagnosisService {

    private static final Logger LOG = LoggerFactory.getLogger(SolarFaultDiagnosisServiceImpl.class);

    private final SolarFaultDiagnosisRepository solarFaultDiagnosisRepository;

    private final SolarFaultDiagnosisMapper solarFaultDiagnosisMapper;

    public SolarFaultDiagnosisServiceImpl(
        SolarFaultDiagnosisRepository solarFaultDiagnosisRepository,
        SolarFaultDiagnosisMapper solarFaultDiagnosisMapper
    ) {
        this.solarFaultDiagnosisRepository = solarFaultDiagnosisRepository;
        this.solarFaultDiagnosisMapper = solarFaultDiagnosisMapper;
    }

    @Override
    public SolarFaultDiagnosisDTO save(SolarFaultDiagnosisDTO solarFaultDiagnosisDTO) {
        LOG.debug("Request to save SolarFaultDiagnosis : {}", solarFaultDiagnosisDTO);
        SolarFaultDiagnosis solarFaultDiagnosis = solarFaultDiagnosisMapper.toEntity(solarFaultDiagnosisDTO);
        solarFaultDiagnosis = solarFaultDiagnosisRepository.save(solarFaultDiagnosis);
        return solarFaultDiagnosisMapper.toDto(solarFaultDiagnosis);
    }

    @Override
    public SolarFaultDiagnosisDTO update(SolarFaultDiagnosisDTO solarFaultDiagnosisDTO) {
        LOG.debug("Request to update SolarFaultDiagnosis : {}", solarFaultDiagnosisDTO);
        SolarFaultDiagnosis solarFaultDiagnosis = solarFaultDiagnosisMapper.toEntity(solarFaultDiagnosisDTO);
        solarFaultDiagnosis.setIsPersisted();
        solarFaultDiagnosis = solarFaultDiagnosisRepository.save(solarFaultDiagnosis);
        return solarFaultDiagnosisMapper.toDto(solarFaultDiagnosis);
    }

    @Override
    public Optional<SolarFaultDiagnosisDTO> partialUpdate(SolarFaultDiagnosisDTO solarFaultDiagnosisDTO) {
        LOG.debug("Request to partially update SolarFaultDiagnosis : {}", solarFaultDiagnosisDTO);

        return solarFaultDiagnosisRepository
            .findById(solarFaultDiagnosisDTO.getId())
            .map(existingSolarFaultDiagnosis -> {
                solarFaultDiagnosisMapper.partialUpdate(existingSolarFaultDiagnosis, solarFaultDiagnosisDTO);

                return existingSolarFaultDiagnosis;
            })
            .map(solarFaultDiagnosisRepository::save)
            .map(solarFaultDiagnosisMapper::toDto);
    }

    public Page<SolarFaultDiagnosisDTO> findAllWithEagerRelationships(Pageable pageable) {
        return solarFaultDiagnosisRepository.findAllWithEagerRelationships(pageable).map(solarFaultDiagnosisMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SolarFaultDiagnosisDTO> findOne(Long id) {
        LOG.debug("Request to get SolarFaultDiagnosis : {}", id);
        return solarFaultDiagnosisRepository.findOneWithEagerRelationships(id).map(solarFaultDiagnosisMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete SolarFaultDiagnosis : {}", id);
        solarFaultDiagnosisRepository.deleteById(id);
    }
}
