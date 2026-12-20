package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.ReportDefine;
import com.ocmms.cmms.repository.ReportDefineRepository;
import com.ocmms.cmms.service.ReportDefineService;
import com.ocmms.cmms.service.dto.ReportDefineDTO;
import com.ocmms.cmms.service.mapper.ReportDefineMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ReportDefine}.
 */
@Service
@Transactional
public class ReportDefineServiceImpl implements ReportDefineService {

    private static final Logger LOG = LoggerFactory.getLogger(ReportDefineServiceImpl.class);

    private final ReportDefineRepository reportDefineRepository;

    private final ReportDefineMapper reportDefineMapper;

    public ReportDefineServiceImpl(ReportDefineRepository reportDefineRepository, ReportDefineMapper reportDefineMapper) {
        this.reportDefineRepository = reportDefineRepository;
        this.reportDefineMapper = reportDefineMapper;
    }

    @Override
    public ReportDefineDTO save(ReportDefineDTO reportDefineDTO) {
        LOG.debug("Request to save ReportDefine : {}", reportDefineDTO);
        ReportDefine reportDefine = reportDefineMapper.toEntity(reportDefineDTO);
        reportDefine = reportDefineRepository.save(reportDefine);
        return reportDefineMapper.toDto(reportDefine);
    }

    @Override
    public ReportDefineDTO update(ReportDefineDTO reportDefineDTO) {
        LOG.debug("Request to update ReportDefine : {}", reportDefineDTO);
        ReportDefine reportDefine = reportDefineMapper.toEntity(reportDefineDTO);
        reportDefine.setIsPersisted();
        reportDefine = reportDefineRepository.save(reportDefine);
        return reportDefineMapper.toDto(reportDefine);
    }

    @Override
    public Optional<ReportDefineDTO> partialUpdate(ReportDefineDTO reportDefineDTO) {
        LOG.debug("Request to partially update ReportDefine : {}", reportDefineDTO);

        return reportDefineRepository
            .findById(reportDefineDTO.getId())
            .map(existingReportDefine -> {
                reportDefineMapper.partialUpdate(existingReportDefine, reportDefineDTO);

                return existingReportDefine;
            })
            .map(reportDefineRepository::save)
            .map(reportDefineMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ReportDefineDTO> findOne(Long id) {
        LOG.debug("Request to get ReportDefine : {}", id);
        return reportDefineRepository.findById(id).map(reportDefineMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ReportDefine : {}", id);
        reportDefineRepository.deleteById(id);
    }
}
