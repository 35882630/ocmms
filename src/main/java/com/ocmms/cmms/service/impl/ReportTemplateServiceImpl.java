package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.ReportTemplate;
import com.ocmms.cmms.repository.ReportTemplateRepository;
import com.ocmms.cmms.service.ReportTemplateService;
import com.ocmms.cmms.service.dto.ReportTemplateDTO;
import com.ocmms.cmms.service.mapper.ReportTemplateMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ReportTemplate}.
 */
@Service
@Transactional
public class ReportTemplateServiceImpl implements ReportTemplateService {

    private static final Logger LOG = LoggerFactory.getLogger(ReportTemplateServiceImpl.class);

    private final ReportTemplateRepository reportTemplateRepository;

    private final ReportTemplateMapper reportTemplateMapper;

    public ReportTemplateServiceImpl(ReportTemplateRepository reportTemplateRepository, ReportTemplateMapper reportTemplateMapper) {
        this.reportTemplateRepository = reportTemplateRepository;
        this.reportTemplateMapper = reportTemplateMapper;
    }

    @Override
    public ReportTemplateDTO save(ReportTemplateDTO reportTemplateDTO) {
        LOG.debug("Request to save ReportTemplate : {}", reportTemplateDTO);
        ReportTemplate reportTemplate = reportTemplateMapper.toEntity(reportTemplateDTO);
        reportTemplate = reportTemplateRepository.save(reportTemplate);
        return reportTemplateMapper.toDto(reportTemplate);
    }

    @Override
    public ReportTemplateDTO update(ReportTemplateDTO reportTemplateDTO) {
        LOG.debug("Request to update ReportTemplate : {}", reportTemplateDTO);
        ReportTemplate reportTemplate = reportTemplateMapper.toEntity(reportTemplateDTO);
        reportTemplate.setIsPersisted();
        reportTemplate = reportTemplateRepository.save(reportTemplate);
        return reportTemplateMapper.toDto(reportTemplate);
    }

    @Override
    public Optional<ReportTemplateDTO> partialUpdate(ReportTemplateDTO reportTemplateDTO) {
        LOG.debug("Request to partially update ReportTemplate : {}", reportTemplateDTO);

        return reportTemplateRepository
            .findById(reportTemplateDTO.getId())
            .map(existingReportTemplate -> {
                reportTemplateMapper.partialUpdate(existingReportTemplate, reportTemplateDTO);

                return existingReportTemplate;
            })
            .map(reportTemplateRepository::save)
            .map(reportTemplateMapper::toDto);
    }

    public Page<ReportTemplateDTO> findAllWithEagerRelationships(Pageable pageable) {
        return reportTemplateRepository.findAllWithEagerRelationships(pageable).map(reportTemplateMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ReportTemplateDTO> findOne(Long id) {
        LOG.debug("Request to get ReportTemplate : {}", id);
        return reportTemplateRepository.findOneWithEagerRelationships(id).map(reportTemplateMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ReportTemplate : {}", id);
        reportTemplateRepository.deleteById(id);
    }
}
