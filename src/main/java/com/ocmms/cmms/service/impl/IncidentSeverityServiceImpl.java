package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.IncidentSeverity;
import com.ocmms.cmms.repository.IncidentSeverityRepository;
import com.ocmms.cmms.service.IncidentSeverityService;
import com.ocmms.cmms.service.dto.IncidentSeverityDTO;
import com.ocmms.cmms.service.mapper.IncidentSeverityMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.IncidentSeverity}.
 */
@Service
@Transactional
public class IncidentSeverityServiceImpl implements IncidentSeverityService {

    private static final Logger LOG = LoggerFactory.getLogger(IncidentSeverityServiceImpl.class);

    private final IncidentSeverityRepository incidentSeverityRepository;

    private final IncidentSeverityMapper incidentSeverityMapper;

    public IncidentSeverityServiceImpl(
        IncidentSeverityRepository incidentSeverityRepository,
        IncidentSeverityMapper incidentSeverityMapper
    ) {
        this.incidentSeverityRepository = incidentSeverityRepository;
        this.incidentSeverityMapper = incidentSeverityMapper;
    }

    @Override
    public IncidentSeverityDTO save(IncidentSeverityDTO incidentSeverityDTO) {
        LOG.debug("Request to save IncidentSeverity : {}", incidentSeverityDTO);
        IncidentSeverity incidentSeverity = incidentSeverityMapper.toEntity(incidentSeverityDTO);
        incidentSeverity = incidentSeverityRepository.save(incidentSeverity);
        return incidentSeverityMapper.toDto(incidentSeverity);
    }

    @Override
    public IncidentSeverityDTO update(IncidentSeverityDTO incidentSeverityDTO) {
        LOG.debug("Request to update IncidentSeverity : {}", incidentSeverityDTO);
        IncidentSeverity incidentSeverity = incidentSeverityMapper.toEntity(incidentSeverityDTO);
        incidentSeverity.setIsPersisted();
        incidentSeverity = incidentSeverityRepository.save(incidentSeverity);
        return incidentSeverityMapper.toDto(incidentSeverity);
    }

    @Override
    public Optional<IncidentSeverityDTO> partialUpdate(IncidentSeverityDTO incidentSeverityDTO) {
        LOG.debug("Request to partially update IncidentSeverity : {}", incidentSeverityDTO);

        return incidentSeverityRepository
            .findById(incidentSeverityDTO.getId())
            .map(existingIncidentSeverity -> {
                incidentSeverityMapper.partialUpdate(existingIncidentSeverity, incidentSeverityDTO);

                return existingIncidentSeverity;
            })
            .map(incidentSeverityRepository::save)
            .map(incidentSeverityMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<IncidentSeverityDTO> findOne(Long id) {
        LOG.debug("Request to get IncidentSeverity : {}", id);
        return incidentSeverityRepository.findById(id).map(incidentSeverityMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete IncidentSeverity : {}", id);
        incidentSeverityRepository.deleteById(id);
    }
}
