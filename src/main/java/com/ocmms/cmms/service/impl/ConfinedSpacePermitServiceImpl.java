package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.ConfinedSpacePermit;
import com.ocmms.cmms.repository.ConfinedSpacePermitRepository;
import com.ocmms.cmms.service.ConfinedSpacePermitService;
import com.ocmms.cmms.service.dto.ConfinedSpacePermitDTO;
import com.ocmms.cmms.service.mapper.ConfinedSpacePermitMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ConfinedSpacePermit}.
 */
@Service
@Transactional
public class ConfinedSpacePermitServiceImpl implements ConfinedSpacePermitService {

    private static final Logger LOG = LoggerFactory.getLogger(ConfinedSpacePermitServiceImpl.class);

    private final ConfinedSpacePermitRepository confinedSpacePermitRepository;

    private final ConfinedSpacePermitMapper confinedSpacePermitMapper;

    public ConfinedSpacePermitServiceImpl(
        ConfinedSpacePermitRepository confinedSpacePermitRepository,
        ConfinedSpacePermitMapper confinedSpacePermitMapper
    ) {
        this.confinedSpacePermitRepository = confinedSpacePermitRepository;
        this.confinedSpacePermitMapper = confinedSpacePermitMapper;
    }

    @Override
    public ConfinedSpacePermitDTO save(ConfinedSpacePermitDTO confinedSpacePermitDTO) {
        LOG.debug("Request to save ConfinedSpacePermit : {}", confinedSpacePermitDTO);
        ConfinedSpacePermit confinedSpacePermit = confinedSpacePermitMapper.toEntity(confinedSpacePermitDTO);
        confinedSpacePermit = confinedSpacePermitRepository.save(confinedSpacePermit);
        return confinedSpacePermitMapper.toDto(confinedSpacePermit);
    }

    @Override
    public ConfinedSpacePermitDTO update(ConfinedSpacePermitDTO confinedSpacePermitDTO) {
        LOG.debug("Request to update ConfinedSpacePermit : {}", confinedSpacePermitDTO);
        ConfinedSpacePermit confinedSpacePermit = confinedSpacePermitMapper.toEntity(confinedSpacePermitDTO);
        confinedSpacePermit.setIsPersisted();
        confinedSpacePermit = confinedSpacePermitRepository.save(confinedSpacePermit);
        return confinedSpacePermitMapper.toDto(confinedSpacePermit);
    }

    @Override
    public Optional<ConfinedSpacePermitDTO> partialUpdate(ConfinedSpacePermitDTO confinedSpacePermitDTO) {
        LOG.debug("Request to partially update ConfinedSpacePermit : {}", confinedSpacePermitDTO);

        return confinedSpacePermitRepository
            .findById(confinedSpacePermitDTO.getId())
            .map(existingConfinedSpacePermit -> {
                confinedSpacePermitMapper.partialUpdate(existingConfinedSpacePermit, confinedSpacePermitDTO);

                return existingConfinedSpacePermit;
            })
            .map(confinedSpacePermitRepository::save)
            .map(confinedSpacePermitMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ConfinedSpacePermitDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all ConfinedSpacePermits");
        return confinedSpacePermitRepository.findAll(pageable).map(confinedSpacePermitMapper::toDto);
    }

    public Page<ConfinedSpacePermitDTO> findAllWithEagerRelationships(Pageable pageable) {
        return confinedSpacePermitRepository.findAllWithEagerRelationships(pageable).map(confinedSpacePermitMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ConfinedSpacePermitDTO> findOne(Long id) {
        LOG.debug("Request to get ConfinedSpacePermit : {}", id);
        return confinedSpacePermitRepository.findOneWithEagerRelationships(id).map(confinedSpacePermitMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ConfinedSpacePermit : {}", id);
        confinedSpacePermitRepository.deleteById(id);
    }
}
