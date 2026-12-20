package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.ElectricalWorkPermit;
import com.ocmms.cmms.repository.ElectricalWorkPermitRepository;
import com.ocmms.cmms.service.ElectricalWorkPermitService;
import com.ocmms.cmms.service.dto.ElectricalWorkPermitDTO;
import com.ocmms.cmms.service.mapper.ElectricalWorkPermitMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ElectricalWorkPermit}.
 */
@Service
@Transactional
public class ElectricalWorkPermitServiceImpl implements ElectricalWorkPermitService {

    private static final Logger LOG = LoggerFactory.getLogger(ElectricalWorkPermitServiceImpl.class);

    private final ElectricalWorkPermitRepository electricalWorkPermitRepository;

    private final ElectricalWorkPermitMapper electricalWorkPermitMapper;

    public ElectricalWorkPermitServiceImpl(
        ElectricalWorkPermitRepository electricalWorkPermitRepository,
        ElectricalWorkPermitMapper electricalWorkPermitMapper
    ) {
        this.electricalWorkPermitRepository = electricalWorkPermitRepository;
        this.electricalWorkPermitMapper = electricalWorkPermitMapper;
    }

    @Override
    public ElectricalWorkPermitDTO save(ElectricalWorkPermitDTO electricalWorkPermitDTO) {
        LOG.debug("Request to save ElectricalWorkPermit : {}", electricalWorkPermitDTO);
        ElectricalWorkPermit electricalWorkPermit = electricalWorkPermitMapper.toEntity(electricalWorkPermitDTO);
        electricalWorkPermit = electricalWorkPermitRepository.save(electricalWorkPermit);
        return electricalWorkPermitMapper.toDto(electricalWorkPermit);
    }

    @Override
    public ElectricalWorkPermitDTO update(ElectricalWorkPermitDTO electricalWorkPermitDTO) {
        LOG.debug("Request to update ElectricalWorkPermit : {}", electricalWorkPermitDTO);
        ElectricalWorkPermit electricalWorkPermit = electricalWorkPermitMapper.toEntity(electricalWorkPermitDTO);
        electricalWorkPermit.setIsPersisted();
        electricalWorkPermit = electricalWorkPermitRepository.save(electricalWorkPermit);
        return electricalWorkPermitMapper.toDto(electricalWorkPermit);
    }

    @Override
    public Optional<ElectricalWorkPermitDTO> partialUpdate(ElectricalWorkPermitDTO electricalWorkPermitDTO) {
        LOG.debug("Request to partially update ElectricalWorkPermit : {}", electricalWorkPermitDTO);

        return electricalWorkPermitRepository
            .findById(electricalWorkPermitDTO.getId())
            .map(existingElectricalWorkPermit -> {
                electricalWorkPermitMapper.partialUpdate(existingElectricalWorkPermit, electricalWorkPermitDTO);

                return existingElectricalWorkPermit;
            })
            .map(electricalWorkPermitRepository::save)
            .map(electricalWorkPermitMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ElectricalWorkPermitDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all ElectricalWorkPermits");
        return electricalWorkPermitRepository.findAll(pageable).map(electricalWorkPermitMapper::toDto);
    }

    public Page<ElectricalWorkPermitDTO> findAllWithEagerRelationships(Pageable pageable) {
        return electricalWorkPermitRepository.findAllWithEagerRelationships(pageable).map(electricalWorkPermitMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ElectricalWorkPermitDTO> findOne(Long id) {
        LOG.debug("Request to get ElectricalWorkPermit : {}", id);
        return electricalWorkPermitRepository.findOneWithEagerRelationships(id).map(electricalWorkPermitMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ElectricalWorkPermit : {}", id);
        electricalWorkPermitRepository.deleteById(id);
    }
}
