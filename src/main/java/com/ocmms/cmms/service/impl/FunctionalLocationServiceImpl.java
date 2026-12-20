package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.FunctionalLocation;
import com.ocmms.cmms.repository.FunctionalLocationRepository;
import com.ocmms.cmms.service.FunctionalLocationService;
import com.ocmms.cmms.service.dto.FunctionalLocationDTO;
import com.ocmms.cmms.service.mapper.FunctionalLocationMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.FunctionalLocation}.
 */
@Service
@Transactional
public class FunctionalLocationServiceImpl implements FunctionalLocationService {

    private static final Logger LOG = LoggerFactory.getLogger(FunctionalLocationServiceImpl.class);

    private final FunctionalLocationRepository functionalLocationRepository;

    private final FunctionalLocationMapper functionalLocationMapper;

    public FunctionalLocationServiceImpl(
        FunctionalLocationRepository functionalLocationRepository,
        FunctionalLocationMapper functionalLocationMapper
    ) {
        this.functionalLocationRepository = functionalLocationRepository;
        this.functionalLocationMapper = functionalLocationMapper;
    }

    @Override
    public FunctionalLocationDTO save(FunctionalLocationDTO functionalLocationDTO) {
        LOG.debug("Request to save FunctionalLocation : {}", functionalLocationDTO);
        FunctionalLocation functionalLocation = functionalLocationMapper.toEntity(functionalLocationDTO);
        functionalLocation = functionalLocationRepository.save(functionalLocation);
        return functionalLocationMapper.toDto(functionalLocation);
    }

    @Override
    public FunctionalLocationDTO update(FunctionalLocationDTO functionalLocationDTO) {
        LOG.debug("Request to update FunctionalLocation : {}", functionalLocationDTO);
        FunctionalLocation functionalLocation = functionalLocationMapper.toEntity(functionalLocationDTO);
        functionalLocation.setIsPersisted();
        functionalLocation = functionalLocationRepository.save(functionalLocation);
        return functionalLocationMapper.toDto(functionalLocation);
    }

    @Override
    public Optional<FunctionalLocationDTO> partialUpdate(FunctionalLocationDTO functionalLocationDTO) {
        LOG.debug("Request to partially update FunctionalLocation : {}", functionalLocationDTO);

        return functionalLocationRepository
            .findById(functionalLocationDTO.getId())
            .map(existingFunctionalLocation -> {
                functionalLocationMapper.partialUpdate(existingFunctionalLocation, functionalLocationDTO);

                return existingFunctionalLocation;
            })
            .map(functionalLocationRepository::save)
            .map(functionalLocationMapper::toDto);
    }

    public Page<FunctionalLocationDTO> findAllWithEagerRelationships(Pageable pageable) {
        return functionalLocationRepository.findAllWithEagerRelationships(pageable).map(functionalLocationMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<FunctionalLocationDTO> findOne(Long id) {
        LOG.debug("Request to get FunctionalLocation : {}", id);
        return functionalLocationRepository.findOneWithEagerRelationships(id).map(functionalLocationMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete FunctionalLocation : {}", id);
        functionalLocationRepository.deleteById(id);
    }
}
