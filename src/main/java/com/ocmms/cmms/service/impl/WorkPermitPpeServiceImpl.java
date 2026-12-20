package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.WorkPermitPpe;
import com.ocmms.cmms.repository.WorkPermitPpeRepository;
import com.ocmms.cmms.service.WorkPermitPpeService;
import com.ocmms.cmms.service.dto.WorkPermitPpeDTO;
import com.ocmms.cmms.service.mapper.WorkPermitPpeMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.WorkPermitPpe}.
 */
@Service
@Transactional
public class WorkPermitPpeServiceImpl implements WorkPermitPpeService {

    private static final Logger LOG = LoggerFactory.getLogger(WorkPermitPpeServiceImpl.class);

    private final WorkPermitPpeRepository workPermitPpeRepository;

    private final WorkPermitPpeMapper workPermitPpeMapper;

    public WorkPermitPpeServiceImpl(WorkPermitPpeRepository workPermitPpeRepository, WorkPermitPpeMapper workPermitPpeMapper) {
        this.workPermitPpeRepository = workPermitPpeRepository;
        this.workPermitPpeMapper = workPermitPpeMapper;
    }

    @Override
    public WorkPermitPpeDTO save(WorkPermitPpeDTO workPermitPpeDTO) {
        LOG.debug("Request to save WorkPermitPpe : {}", workPermitPpeDTO);
        WorkPermitPpe workPermitPpe = workPermitPpeMapper.toEntity(workPermitPpeDTO);
        workPermitPpe = workPermitPpeRepository.save(workPermitPpe);
        return workPermitPpeMapper.toDto(workPermitPpe);
    }

    @Override
    public WorkPermitPpeDTO update(WorkPermitPpeDTO workPermitPpeDTO) {
        LOG.debug("Request to update WorkPermitPpe : {}", workPermitPpeDTO);
        WorkPermitPpe workPermitPpe = workPermitPpeMapper.toEntity(workPermitPpeDTO);
        workPermitPpe.setIsPersisted();
        workPermitPpe = workPermitPpeRepository.save(workPermitPpe);
        return workPermitPpeMapper.toDto(workPermitPpe);
    }

    @Override
    public Optional<WorkPermitPpeDTO> partialUpdate(WorkPermitPpeDTO workPermitPpeDTO) {
        LOG.debug("Request to partially update WorkPermitPpe : {}", workPermitPpeDTO);

        return workPermitPpeRepository
            .findById(workPermitPpeDTO.getId())
            .map(existingWorkPermitPpe -> {
                workPermitPpeMapper.partialUpdate(existingWorkPermitPpe, workPermitPpeDTO);

                return existingWorkPermitPpe;
            })
            .map(workPermitPpeRepository::save)
            .map(workPermitPpeMapper::toDto);
    }

    public Page<WorkPermitPpeDTO> findAllWithEagerRelationships(Pageable pageable) {
        return workPermitPpeRepository.findAllWithEagerRelationships(pageable).map(workPermitPpeMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<WorkPermitPpeDTO> findOne(Long id) {
        LOG.debug("Request to get WorkPermitPpe : {}", id);
        return workPermitPpeRepository.findOneWithEagerRelationships(id).map(workPermitPpeMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete WorkPermitPpe : {}", id);
        workPermitPpeRepository.deleteById(id);
    }
}
