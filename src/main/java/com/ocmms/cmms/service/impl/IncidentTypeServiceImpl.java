package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.IncidentType;
import com.ocmms.cmms.repository.IncidentTypeRepository;
import com.ocmms.cmms.service.IncidentTypeService;
import com.ocmms.cmms.service.dto.IncidentTypeDTO;
import com.ocmms.cmms.service.mapper.IncidentTypeMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.IncidentType}.
 */
@Service
@Transactional
public class IncidentTypeServiceImpl implements IncidentTypeService {

    private static final Logger LOG = LoggerFactory.getLogger(IncidentTypeServiceImpl.class);

    private final IncidentTypeRepository incidentTypeRepository;

    private final IncidentTypeMapper incidentTypeMapper;

    public IncidentTypeServiceImpl(IncidentTypeRepository incidentTypeRepository, IncidentTypeMapper incidentTypeMapper) {
        this.incidentTypeRepository = incidentTypeRepository;
        this.incidentTypeMapper = incidentTypeMapper;
    }

    @Override
    public IncidentTypeDTO save(IncidentTypeDTO incidentTypeDTO) {
        LOG.debug("Request to save IncidentType : {}", incidentTypeDTO);
        IncidentType incidentType = incidentTypeMapper.toEntity(incidentTypeDTO);
        incidentType = incidentTypeRepository.save(incidentType);
        return incidentTypeMapper.toDto(incidentType);
    }

    @Override
    public IncidentTypeDTO update(IncidentTypeDTO incidentTypeDTO) {
        LOG.debug("Request to update IncidentType : {}", incidentTypeDTO);
        IncidentType incidentType = incidentTypeMapper.toEntity(incidentTypeDTO);
        incidentType.setIsPersisted();
        incidentType = incidentTypeRepository.save(incidentType);
        return incidentTypeMapper.toDto(incidentType);
    }

    @Override
    public Optional<IncidentTypeDTO> partialUpdate(IncidentTypeDTO incidentTypeDTO) {
        LOG.debug("Request to partially update IncidentType : {}", incidentTypeDTO);

        return incidentTypeRepository
            .findById(incidentTypeDTO.getId())
            .map(existingIncidentType -> {
                incidentTypeMapper.partialUpdate(existingIncidentType, incidentTypeDTO);

                return existingIncidentType;
            })
            .map(incidentTypeRepository::save)
            .map(incidentTypeMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<IncidentTypeDTO> findOne(Long id) {
        LOG.debug("Request to get IncidentType : {}", id);
        return incidentTypeRepository.findById(id).map(incidentTypeMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete IncidentType : {}", id);
        incidentTypeRepository.deleteById(id);
    }
}
