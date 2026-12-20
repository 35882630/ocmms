package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.ExcavationPermit;
import com.ocmms.cmms.repository.ExcavationPermitRepository;
import com.ocmms.cmms.service.ExcavationPermitService;
import com.ocmms.cmms.service.dto.ExcavationPermitDTO;
import com.ocmms.cmms.service.mapper.ExcavationPermitMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ExcavationPermit}.
 */
@Service
@Transactional
public class ExcavationPermitServiceImpl implements ExcavationPermitService {

    private static final Logger LOG = LoggerFactory.getLogger(ExcavationPermitServiceImpl.class);

    private final ExcavationPermitRepository excavationPermitRepository;

    private final ExcavationPermitMapper excavationPermitMapper;

    public ExcavationPermitServiceImpl(
        ExcavationPermitRepository excavationPermitRepository,
        ExcavationPermitMapper excavationPermitMapper
    ) {
        this.excavationPermitRepository = excavationPermitRepository;
        this.excavationPermitMapper = excavationPermitMapper;
    }

    @Override
    public ExcavationPermitDTO save(ExcavationPermitDTO excavationPermitDTO) {
        LOG.debug("Request to save ExcavationPermit : {}", excavationPermitDTO);
        ExcavationPermit excavationPermit = excavationPermitMapper.toEntity(excavationPermitDTO);
        excavationPermit = excavationPermitRepository.save(excavationPermit);
        return excavationPermitMapper.toDto(excavationPermit);
    }

    @Override
    public ExcavationPermitDTO update(ExcavationPermitDTO excavationPermitDTO) {
        LOG.debug("Request to update ExcavationPermit : {}", excavationPermitDTO);
        ExcavationPermit excavationPermit = excavationPermitMapper.toEntity(excavationPermitDTO);
        excavationPermit.setIsPersisted();
        excavationPermit = excavationPermitRepository.save(excavationPermit);
        return excavationPermitMapper.toDto(excavationPermit);
    }

    @Override
    public Optional<ExcavationPermitDTO> partialUpdate(ExcavationPermitDTO excavationPermitDTO) {
        LOG.debug("Request to partially update ExcavationPermit : {}", excavationPermitDTO);

        return excavationPermitRepository
            .findById(excavationPermitDTO.getId())
            .map(existingExcavationPermit -> {
                excavationPermitMapper.partialUpdate(existingExcavationPermit, excavationPermitDTO);

                return existingExcavationPermit;
            })
            .map(excavationPermitRepository::save)
            .map(excavationPermitMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ExcavationPermitDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all ExcavationPermits");
        return excavationPermitRepository.findAll(pageable).map(excavationPermitMapper::toDto);
    }

    public Page<ExcavationPermitDTO> findAllWithEagerRelationships(Pageable pageable) {
        return excavationPermitRepository.findAllWithEagerRelationships(pageable).map(excavationPermitMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ExcavationPermitDTO> findOne(Long id) {
        LOG.debug("Request to get ExcavationPermit : {}", id);
        return excavationPermitRepository.findOneWithEagerRelationships(id).map(excavationPermitMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ExcavationPermit : {}", id);
        excavationPermitRepository.deleteById(id);
    }
}
