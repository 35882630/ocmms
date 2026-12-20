package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.LiftingWorkPermit;
import com.ocmms.cmms.repository.LiftingWorkPermitRepository;
import com.ocmms.cmms.service.LiftingWorkPermitService;
import com.ocmms.cmms.service.dto.LiftingWorkPermitDTO;
import com.ocmms.cmms.service.mapper.LiftingWorkPermitMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.LiftingWorkPermit}.
 */
@Service
@Transactional
public class LiftingWorkPermitServiceImpl implements LiftingWorkPermitService {

    private static final Logger LOG = LoggerFactory.getLogger(LiftingWorkPermitServiceImpl.class);

    private final LiftingWorkPermitRepository liftingWorkPermitRepository;

    private final LiftingWorkPermitMapper liftingWorkPermitMapper;

    public LiftingWorkPermitServiceImpl(
        LiftingWorkPermitRepository liftingWorkPermitRepository,
        LiftingWorkPermitMapper liftingWorkPermitMapper
    ) {
        this.liftingWorkPermitRepository = liftingWorkPermitRepository;
        this.liftingWorkPermitMapper = liftingWorkPermitMapper;
    }

    @Override
    public LiftingWorkPermitDTO save(LiftingWorkPermitDTO liftingWorkPermitDTO) {
        LOG.debug("Request to save LiftingWorkPermit : {}", liftingWorkPermitDTO);
        LiftingWorkPermit liftingWorkPermit = liftingWorkPermitMapper.toEntity(liftingWorkPermitDTO);
        liftingWorkPermit = liftingWorkPermitRepository.save(liftingWorkPermit);
        return liftingWorkPermitMapper.toDto(liftingWorkPermit);
    }

    @Override
    public LiftingWorkPermitDTO update(LiftingWorkPermitDTO liftingWorkPermitDTO) {
        LOG.debug("Request to update LiftingWorkPermit : {}", liftingWorkPermitDTO);
        LiftingWorkPermit liftingWorkPermit = liftingWorkPermitMapper.toEntity(liftingWorkPermitDTO);
        liftingWorkPermit.setIsPersisted();
        liftingWorkPermit = liftingWorkPermitRepository.save(liftingWorkPermit);
        return liftingWorkPermitMapper.toDto(liftingWorkPermit);
    }

    @Override
    public Optional<LiftingWorkPermitDTO> partialUpdate(LiftingWorkPermitDTO liftingWorkPermitDTO) {
        LOG.debug("Request to partially update LiftingWorkPermit : {}", liftingWorkPermitDTO);

        return liftingWorkPermitRepository
            .findById(liftingWorkPermitDTO.getId())
            .map(existingLiftingWorkPermit -> {
                liftingWorkPermitMapper.partialUpdate(existingLiftingWorkPermit, liftingWorkPermitDTO);

                return existingLiftingWorkPermit;
            })
            .map(liftingWorkPermitRepository::save)
            .map(liftingWorkPermitMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<LiftingWorkPermitDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all LiftingWorkPermits");
        return liftingWorkPermitRepository.findAll(pageable).map(liftingWorkPermitMapper::toDto);
    }

    public Page<LiftingWorkPermitDTO> findAllWithEagerRelationships(Pageable pageable) {
        return liftingWorkPermitRepository.findAllWithEagerRelationships(pageable).map(liftingWorkPermitMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<LiftingWorkPermitDTO> findOne(Long id) {
        LOG.debug("Request to get LiftingWorkPermit : {}", id);
        return liftingWorkPermitRepository.findOneWithEagerRelationships(id).map(liftingWorkPermitMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete LiftingWorkPermit : {}", id);
        liftingWorkPermitRepository.deleteById(id);
    }
}
