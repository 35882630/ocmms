package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.WorkPermitRiskAnalysis;
import com.ocmms.cmms.repository.WorkPermitRiskAnalysisRepository;
import com.ocmms.cmms.service.WorkPermitRiskAnalysisService;
import com.ocmms.cmms.service.dto.WorkPermitRiskAnalysisDTO;
import com.ocmms.cmms.service.mapper.WorkPermitRiskAnalysisMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.WorkPermitRiskAnalysis}.
 */
@Service
@Transactional
public class WorkPermitRiskAnalysisServiceImpl implements WorkPermitRiskAnalysisService {

    private static final Logger LOG = LoggerFactory.getLogger(WorkPermitRiskAnalysisServiceImpl.class);

    private final WorkPermitRiskAnalysisRepository workPermitRiskAnalysisRepository;

    private final WorkPermitRiskAnalysisMapper workPermitRiskAnalysisMapper;

    public WorkPermitRiskAnalysisServiceImpl(
        WorkPermitRiskAnalysisRepository workPermitRiskAnalysisRepository,
        WorkPermitRiskAnalysisMapper workPermitRiskAnalysisMapper
    ) {
        this.workPermitRiskAnalysisRepository = workPermitRiskAnalysisRepository;
        this.workPermitRiskAnalysisMapper = workPermitRiskAnalysisMapper;
    }

    @Override
    public WorkPermitRiskAnalysisDTO save(WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO) {
        LOG.debug("Request to save WorkPermitRiskAnalysis : {}", workPermitRiskAnalysisDTO);
        WorkPermitRiskAnalysis workPermitRiskAnalysis = workPermitRiskAnalysisMapper.toEntity(workPermitRiskAnalysisDTO);
        workPermitRiskAnalysis = workPermitRiskAnalysisRepository.save(workPermitRiskAnalysis);
        return workPermitRiskAnalysisMapper.toDto(workPermitRiskAnalysis);
    }

    @Override
    public WorkPermitRiskAnalysisDTO update(WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO) {
        LOG.debug("Request to update WorkPermitRiskAnalysis : {}", workPermitRiskAnalysisDTO);
        WorkPermitRiskAnalysis workPermitRiskAnalysis = workPermitRiskAnalysisMapper.toEntity(workPermitRiskAnalysisDTO);
        workPermitRiskAnalysis.setIsPersisted();
        workPermitRiskAnalysis = workPermitRiskAnalysisRepository.save(workPermitRiskAnalysis);
        return workPermitRiskAnalysisMapper.toDto(workPermitRiskAnalysis);
    }

    @Override
    public Optional<WorkPermitRiskAnalysisDTO> partialUpdate(WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO) {
        LOG.debug("Request to partially update WorkPermitRiskAnalysis : {}", workPermitRiskAnalysisDTO);

        return workPermitRiskAnalysisRepository
            .findById(workPermitRiskAnalysisDTO.getId())
            .map(existingWorkPermitRiskAnalysis -> {
                workPermitRiskAnalysisMapper.partialUpdate(existingWorkPermitRiskAnalysis, workPermitRiskAnalysisDTO);

                return existingWorkPermitRiskAnalysis;
            })
            .map(workPermitRiskAnalysisRepository::save)
            .map(workPermitRiskAnalysisMapper::toDto);
    }

    public Page<WorkPermitRiskAnalysisDTO> findAllWithEagerRelationships(Pageable pageable) {
        return workPermitRiskAnalysisRepository.findAllWithEagerRelationships(pageable).map(workPermitRiskAnalysisMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<WorkPermitRiskAnalysisDTO> findOne(Long id) {
        LOG.debug("Request to get WorkPermitRiskAnalysis : {}", id);
        return workPermitRiskAnalysisRepository.findOneWithEagerRelationships(id).map(workPermitRiskAnalysisMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete WorkPermitRiskAnalysis : {}", id);
        workPermitRiskAnalysisRepository.deleteById(id);
    }
}
