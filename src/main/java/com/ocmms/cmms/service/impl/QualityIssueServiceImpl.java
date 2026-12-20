package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.QualityIssue;
import com.ocmms.cmms.repository.QualityIssueRepository;
import com.ocmms.cmms.service.QualityIssueService;
import com.ocmms.cmms.service.dto.QualityIssueDTO;
import com.ocmms.cmms.service.mapper.QualityIssueMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.QualityIssue}.
 */
@Service
@Transactional
public class QualityIssueServiceImpl implements QualityIssueService {

    private static final Logger LOG = LoggerFactory.getLogger(QualityIssueServiceImpl.class);

    private final QualityIssueRepository qualityIssueRepository;

    private final QualityIssueMapper qualityIssueMapper;

    public QualityIssueServiceImpl(QualityIssueRepository qualityIssueRepository, QualityIssueMapper qualityIssueMapper) {
        this.qualityIssueRepository = qualityIssueRepository;
        this.qualityIssueMapper = qualityIssueMapper;
    }

    @Override
    public QualityIssueDTO save(QualityIssueDTO qualityIssueDTO) {
        LOG.debug("Request to save QualityIssue : {}", qualityIssueDTO);
        QualityIssue qualityIssue = qualityIssueMapper.toEntity(qualityIssueDTO);
        qualityIssue = qualityIssueRepository.save(qualityIssue);
        return qualityIssueMapper.toDto(qualityIssue);
    }

    @Override
    public QualityIssueDTO update(QualityIssueDTO qualityIssueDTO) {
        LOG.debug("Request to update QualityIssue : {}", qualityIssueDTO);
        QualityIssue qualityIssue = qualityIssueMapper.toEntity(qualityIssueDTO);
        qualityIssue.setIsPersisted();
        qualityIssue = qualityIssueRepository.save(qualityIssue);
        return qualityIssueMapper.toDto(qualityIssue);
    }

    @Override
    public Optional<QualityIssueDTO> partialUpdate(QualityIssueDTO qualityIssueDTO) {
        LOG.debug("Request to partially update QualityIssue : {}", qualityIssueDTO);

        return qualityIssueRepository
            .findById(qualityIssueDTO.getId())
            .map(existingQualityIssue -> {
                qualityIssueMapper.partialUpdate(existingQualityIssue, qualityIssueDTO);

                return existingQualityIssue;
            })
            .map(qualityIssueRepository::save)
            .map(qualityIssueMapper::toDto);
    }

    public Page<QualityIssueDTO> findAllWithEagerRelationships(Pageable pageable) {
        return qualityIssueRepository.findAllWithEagerRelationships(pageable).map(qualityIssueMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<QualityIssueDTO> findOne(Long id) {
        LOG.debug("Request to get QualityIssue : {}", id);
        return qualityIssueRepository.findOneWithEagerRelationships(id).map(qualityIssueMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete QualityIssue : {}", id);
        qualityIssueRepository.deleteById(id);
    }
}
