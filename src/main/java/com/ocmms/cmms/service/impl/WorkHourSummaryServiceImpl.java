package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.WorkHourSummary;
import com.ocmms.cmms.repository.WorkHourSummaryRepository;
import com.ocmms.cmms.service.WorkHourSummaryService;
import com.ocmms.cmms.service.dto.WorkHourSummaryDTO;
import com.ocmms.cmms.service.mapper.WorkHourSummaryMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.WorkHourSummary}.
 */
@Service
@Transactional
public class WorkHourSummaryServiceImpl implements WorkHourSummaryService {

    private static final Logger LOG = LoggerFactory.getLogger(WorkHourSummaryServiceImpl.class);

    private final WorkHourSummaryRepository workHourSummaryRepository;

    private final WorkHourSummaryMapper workHourSummaryMapper;

    public WorkHourSummaryServiceImpl(WorkHourSummaryRepository workHourSummaryRepository, WorkHourSummaryMapper workHourSummaryMapper) {
        this.workHourSummaryRepository = workHourSummaryRepository;
        this.workHourSummaryMapper = workHourSummaryMapper;
    }

    @Override
    public WorkHourSummaryDTO save(WorkHourSummaryDTO workHourSummaryDTO) {
        LOG.debug("Request to save WorkHourSummary : {}", workHourSummaryDTO);
        WorkHourSummary workHourSummary = workHourSummaryMapper.toEntity(workHourSummaryDTO);
        workHourSummary = workHourSummaryRepository.save(workHourSummary);
        return workHourSummaryMapper.toDto(workHourSummary);
    }

    @Override
    public WorkHourSummaryDTO update(WorkHourSummaryDTO workHourSummaryDTO) {
        LOG.debug("Request to update WorkHourSummary : {}", workHourSummaryDTO);
        WorkHourSummary workHourSummary = workHourSummaryMapper.toEntity(workHourSummaryDTO);
        workHourSummary.setIsPersisted();
        workHourSummary = workHourSummaryRepository.save(workHourSummary);
        return workHourSummaryMapper.toDto(workHourSummary);
    }

    @Override
    public Optional<WorkHourSummaryDTO> partialUpdate(WorkHourSummaryDTO workHourSummaryDTO) {
        LOG.debug("Request to partially update WorkHourSummary : {}", workHourSummaryDTO);

        return workHourSummaryRepository
            .findById(workHourSummaryDTO.getId())
            .map(existingWorkHourSummary -> {
                workHourSummaryMapper.partialUpdate(existingWorkHourSummary, workHourSummaryDTO);

                return existingWorkHourSummary;
            })
            .map(workHourSummaryRepository::save)
            .map(workHourSummaryMapper::toDto);
    }

    public Page<WorkHourSummaryDTO> findAllWithEagerRelationships(Pageable pageable) {
        return workHourSummaryRepository.findAllWithEagerRelationships(pageable).map(workHourSummaryMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<WorkHourSummaryDTO> findOne(Long id) {
        LOG.debug("Request to get WorkHourSummary : {}", id);
        return workHourSummaryRepository.findOneWithEagerRelationships(id).map(workHourSummaryMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete WorkHourSummary : {}", id);
        workHourSummaryRepository.deleteById(id);
    }
}
