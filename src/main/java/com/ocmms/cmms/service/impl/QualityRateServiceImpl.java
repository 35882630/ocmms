package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.QualityRate;
import com.ocmms.cmms.repository.QualityRateRepository;
import com.ocmms.cmms.service.QualityRateService;
import com.ocmms.cmms.service.dto.QualityRateDTO;
import com.ocmms.cmms.service.mapper.QualityRateMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.QualityRate}.
 */
@Service
@Transactional
public class QualityRateServiceImpl implements QualityRateService {

    private static final Logger LOG = LoggerFactory.getLogger(QualityRateServiceImpl.class);

    private final QualityRateRepository qualityRateRepository;

    private final QualityRateMapper qualityRateMapper;

    public QualityRateServiceImpl(QualityRateRepository qualityRateRepository, QualityRateMapper qualityRateMapper) {
        this.qualityRateRepository = qualityRateRepository;
        this.qualityRateMapper = qualityRateMapper;
    }

    @Override
    public QualityRateDTO save(QualityRateDTO qualityRateDTO) {
        LOG.debug("Request to save QualityRate : {}", qualityRateDTO);
        QualityRate qualityRate = qualityRateMapper.toEntity(qualityRateDTO);
        qualityRate = qualityRateRepository.save(qualityRate);
        return qualityRateMapper.toDto(qualityRate);
    }

    @Override
    public QualityRateDTO update(QualityRateDTO qualityRateDTO) {
        LOG.debug("Request to update QualityRate : {}", qualityRateDTO);
        QualityRate qualityRate = qualityRateMapper.toEntity(qualityRateDTO);
        qualityRate.setIsPersisted();
        qualityRate = qualityRateRepository.save(qualityRate);
        return qualityRateMapper.toDto(qualityRate);
    }

    @Override
    public Optional<QualityRateDTO> partialUpdate(QualityRateDTO qualityRateDTO) {
        LOG.debug("Request to partially update QualityRate : {}", qualityRateDTO);

        return qualityRateRepository
            .findById(qualityRateDTO.getId())
            .map(existingQualityRate -> {
                qualityRateMapper.partialUpdate(existingQualityRate, qualityRateDTO);

                return existingQualityRate;
            })
            .map(qualityRateRepository::save)
            .map(qualityRateMapper::toDto);
    }

    public Page<QualityRateDTO> findAllWithEagerRelationships(Pageable pageable) {
        return qualityRateRepository.findAllWithEagerRelationships(pageable).map(qualityRateMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<QualityRateDTO> findOne(Long id) {
        LOG.debug("Request to get QualityRate : {}", id);
        return qualityRateRepository.findOneWithEagerRelationships(id).map(qualityRateMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete QualityRate : {}", id);
        qualityRateRepository.deleteById(id);
    }
}
