package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.RadiationWorkPermit;
import com.ocmms.cmms.repository.RadiationWorkPermitRepository;
import com.ocmms.cmms.service.RadiationWorkPermitService;
import com.ocmms.cmms.service.dto.RadiationWorkPermitDTO;
import com.ocmms.cmms.service.mapper.RadiationWorkPermitMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.RadiationWorkPermit}.
 */
@Service
@Transactional
public class RadiationWorkPermitServiceImpl implements RadiationWorkPermitService {

    private static final Logger LOG = LoggerFactory.getLogger(RadiationWorkPermitServiceImpl.class);

    private final RadiationWorkPermitRepository radiationWorkPermitRepository;

    private final RadiationWorkPermitMapper radiationWorkPermitMapper;

    public RadiationWorkPermitServiceImpl(
        RadiationWorkPermitRepository radiationWorkPermitRepository,
        RadiationWorkPermitMapper radiationWorkPermitMapper
    ) {
        this.radiationWorkPermitRepository = radiationWorkPermitRepository;
        this.radiationWorkPermitMapper = radiationWorkPermitMapper;
    }

    @Override
    public RadiationWorkPermitDTO save(RadiationWorkPermitDTO radiationWorkPermitDTO) {
        LOG.debug("Request to save RadiationWorkPermit : {}", radiationWorkPermitDTO);
        RadiationWorkPermit radiationWorkPermit = radiationWorkPermitMapper.toEntity(radiationWorkPermitDTO);
        radiationWorkPermit = radiationWorkPermitRepository.save(radiationWorkPermit);
        return radiationWorkPermitMapper.toDto(radiationWorkPermit);
    }

    @Override
    public RadiationWorkPermitDTO update(RadiationWorkPermitDTO radiationWorkPermitDTO) {
        LOG.debug("Request to update RadiationWorkPermit : {}", radiationWorkPermitDTO);
        RadiationWorkPermit radiationWorkPermit = radiationWorkPermitMapper.toEntity(radiationWorkPermitDTO);
        radiationWorkPermit.setIsPersisted();
        radiationWorkPermit = radiationWorkPermitRepository.save(radiationWorkPermit);
        return radiationWorkPermitMapper.toDto(radiationWorkPermit);
    }

    @Override
    public Optional<RadiationWorkPermitDTO> partialUpdate(RadiationWorkPermitDTO radiationWorkPermitDTO) {
        LOG.debug("Request to partially update RadiationWorkPermit : {}", radiationWorkPermitDTO);

        return radiationWorkPermitRepository
            .findById(radiationWorkPermitDTO.getId())
            .map(existingRadiationWorkPermit -> {
                radiationWorkPermitMapper.partialUpdate(existingRadiationWorkPermit, radiationWorkPermitDTO);

                return existingRadiationWorkPermit;
            })
            .map(radiationWorkPermitRepository::save)
            .map(radiationWorkPermitMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RadiationWorkPermitDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all RadiationWorkPermits");
        return radiationWorkPermitRepository.findAll(pageable).map(radiationWorkPermitMapper::toDto);
    }

    public Page<RadiationWorkPermitDTO> findAllWithEagerRelationships(Pageable pageable) {
        return radiationWorkPermitRepository.findAllWithEagerRelationships(pageable).map(radiationWorkPermitMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<RadiationWorkPermitDTO> findOne(Long id) {
        LOG.debug("Request to get RadiationWorkPermit : {}", id);
        return radiationWorkPermitRepository.findOneWithEagerRelationships(id).map(radiationWorkPermitMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete RadiationWorkPermit : {}", id);
        radiationWorkPermitRepository.deleteById(id);
    }
}
