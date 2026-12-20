package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.WorkAtHeightPermit;
import com.ocmms.cmms.repository.WorkAtHeightPermitRepository;
import com.ocmms.cmms.service.WorkAtHeightPermitService;
import com.ocmms.cmms.service.dto.WorkAtHeightPermitDTO;
import com.ocmms.cmms.service.mapper.WorkAtHeightPermitMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.WorkAtHeightPermit}.
 */
@Service
@Transactional
public class WorkAtHeightPermitServiceImpl implements WorkAtHeightPermitService {

    private static final Logger LOG = LoggerFactory.getLogger(WorkAtHeightPermitServiceImpl.class);

    private final WorkAtHeightPermitRepository workAtHeightPermitRepository;

    private final WorkAtHeightPermitMapper workAtHeightPermitMapper;

    public WorkAtHeightPermitServiceImpl(
        WorkAtHeightPermitRepository workAtHeightPermitRepository,
        WorkAtHeightPermitMapper workAtHeightPermitMapper
    ) {
        this.workAtHeightPermitRepository = workAtHeightPermitRepository;
        this.workAtHeightPermitMapper = workAtHeightPermitMapper;
    }

    @Override
    public WorkAtHeightPermitDTO save(WorkAtHeightPermitDTO workAtHeightPermitDTO) {
        LOG.debug("Request to save WorkAtHeightPermit : {}", workAtHeightPermitDTO);
        WorkAtHeightPermit workAtHeightPermit = workAtHeightPermitMapper.toEntity(workAtHeightPermitDTO);
        workAtHeightPermit = workAtHeightPermitRepository.save(workAtHeightPermit);
        return workAtHeightPermitMapper.toDto(workAtHeightPermit);
    }

    @Override
    public WorkAtHeightPermitDTO update(WorkAtHeightPermitDTO workAtHeightPermitDTO) {
        LOG.debug("Request to update WorkAtHeightPermit : {}", workAtHeightPermitDTO);
        WorkAtHeightPermit workAtHeightPermit = workAtHeightPermitMapper.toEntity(workAtHeightPermitDTO);
        workAtHeightPermit.setIsPersisted();
        workAtHeightPermit = workAtHeightPermitRepository.save(workAtHeightPermit);
        return workAtHeightPermitMapper.toDto(workAtHeightPermit);
    }

    @Override
    public Optional<WorkAtHeightPermitDTO> partialUpdate(WorkAtHeightPermitDTO workAtHeightPermitDTO) {
        LOG.debug("Request to partially update WorkAtHeightPermit : {}", workAtHeightPermitDTO);

        return workAtHeightPermitRepository
            .findById(workAtHeightPermitDTO.getId())
            .map(existingWorkAtHeightPermit -> {
                workAtHeightPermitMapper.partialUpdate(existingWorkAtHeightPermit, workAtHeightPermitDTO);

                return existingWorkAtHeightPermit;
            })
            .map(workAtHeightPermitRepository::save)
            .map(workAtHeightPermitMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<WorkAtHeightPermitDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all WorkAtHeightPermits");
        return workAtHeightPermitRepository.findAll(pageable).map(workAtHeightPermitMapper::toDto);
    }

    public Page<WorkAtHeightPermitDTO> findAllWithEagerRelationships(Pageable pageable) {
        return workAtHeightPermitRepository.findAllWithEagerRelationships(pageable).map(workAtHeightPermitMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<WorkAtHeightPermitDTO> findOne(Long id) {
        LOG.debug("Request to get WorkAtHeightPermit : {}", id);
        return workAtHeightPermitRepository.findOneWithEagerRelationships(id).map(workAtHeightPermitMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete WorkAtHeightPermit : {}", id);
        workAtHeightPermitRepository.deleteById(id);
    }
}
