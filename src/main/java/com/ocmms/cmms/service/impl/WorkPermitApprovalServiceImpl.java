package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.WorkPermitApproval;
import com.ocmms.cmms.repository.WorkPermitApprovalRepository;
import com.ocmms.cmms.service.WorkPermitApprovalService;
import com.ocmms.cmms.service.dto.WorkPermitApprovalDTO;
import com.ocmms.cmms.service.mapper.WorkPermitApprovalMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.WorkPermitApproval}.
 */
@Service
@Transactional
public class WorkPermitApprovalServiceImpl implements WorkPermitApprovalService {

    private static final Logger LOG = LoggerFactory.getLogger(WorkPermitApprovalServiceImpl.class);

    private final WorkPermitApprovalRepository workPermitApprovalRepository;

    private final WorkPermitApprovalMapper workPermitApprovalMapper;

    public WorkPermitApprovalServiceImpl(
        WorkPermitApprovalRepository workPermitApprovalRepository,
        WorkPermitApprovalMapper workPermitApprovalMapper
    ) {
        this.workPermitApprovalRepository = workPermitApprovalRepository;
        this.workPermitApprovalMapper = workPermitApprovalMapper;
    }

    @Override
    public WorkPermitApprovalDTO save(WorkPermitApprovalDTO workPermitApprovalDTO) {
        LOG.debug("Request to save WorkPermitApproval : {}", workPermitApprovalDTO);
        WorkPermitApproval workPermitApproval = workPermitApprovalMapper.toEntity(workPermitApprovalDTO);
        workPermitApproval = workPermitApprovalRepository.save(workPermitApproval);
        return workPermitApprovalMapper.toDto(workPermitApproval);
    }

    @Override
    public WorkPermitApprovalDTO update(WorkPermitApprovalDTO workPermitApprovalDTO) {
        LOG.debug("Request to update WorkPermitApproval : {}", workPermitApprovalDTO);
        WorkPermitApproval workPermitApproval = workPermitApprovalMapper.toEntity(workPermitApprovalDTO);
        workPermitApproval.setIsPersisted();
        workPermitApproval = workPermitApprovalRepository.save(workPermitApproval);
        return workPermitApprovalMapper.toDto(workPermitApproval);
    }

    @Override
    public Optional<WorkPermitApprovalDTO> partialUpdate(WorkPermitApprovalDTO workPermitApprovalDTO) {
        LOG.debug("Request to partially update WorkPermitApproval : {}", workPermitApprovalDTO);

        return workPermitApprovalRepository
            .findById(workPermitApprovalDTO.getId())
            .map(existingWorkPermitApproval -> {
                workPermitApprovalMapper.partialUpdate(existingWorkPermitApproval, workPermitApprovalDTO);

                return existingWorkPermitApproval;
            })
            .map(workPermitApprovalRepository::save)
            .map(workPermitApprovalMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<WorkPermitApprovalDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all WorkPermitApprovals");
        return workPermitApprovalRepository.findAll(pageable).map(workPermitApprovalMapper::toDto);
    }

    public Page<WorkPermitApprovalDTO> findAllWithEagerRelationships(Pageable pageable) {
        return workPermitApprovalRepository.findAllWithEagerRelationships(pageable).map(workPermitApprovalMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<WorkPermitApprovalDTO> findOne(Long id) {
        LOG.debug("Request to get WorkPermitApproval : {}", id);
        return workPermitApprovalRepository.findOneWithEagerRelationships(id).map(workPermitApprovalMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete WorkPermitApproval : {}", id);
        workPermitApprovalRepository.deleteById(id);
    }
}
