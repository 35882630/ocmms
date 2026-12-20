package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.RegulatoryType;
import com.ocmms.cmms.repository.RegulatoryTypeRepository;
import com.ocmms.cmms.service.RegulatoryTypeService;
import com.ocmms.cmms.service.dto.RegulatoryTypeDTO;
import com.ocmms.cmms.service.mapper.RegulatoryTypeMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.RegulatoryType}.
 */
@Service
@Transactional
public class RegulatoryTypeServiceImpl implements RegulatoryTypeService {

    private static final Logger LOG = LoggerFactory.getLogger(RegulatoryTypeServiceImpl.class);

    private final RegulatoryTypeRepository regulatoryTypeRepository;

    private final RegulatoryTypeMapper regulatoryTypeMapper;

    public RegulatoryTypeServiceImpl(RegulatoryTypeRepository regulatoryTypeRepository, RegulatoryTypeMapper regulatoryTypeMapper) {
        this.regulatoryTypeRepository = regulatoryTypeRepository;
        this.regulatoryTypeMapper = regulatoryTypeMapper;
    }

    @Override
    public RegulatoryTypeDTO save(RegulatoryTypeDTO regulatoryTypeDTO) {
        LOG.debug("Request to save RegulatoryType : {}", regulatoryTypeDTO);
        RegulatoryType regulatoryType = regulatoryTypeMapper.toEntity(regulatoryTypeDTO);
        regulatoryType = regulatoryTypeRepository.save(regulatoryType);
        return regulatoryTypeMapper.toDto(regulatoryType);
    }

    @Override
    public RegulatoryTypeDTO update(RegulatoryTypeDTO regulatoryTypeDTO) {
        LOG.debug("Request to update RegulatoryType : {}", regulatoryTypeDTO);
        RegulatoryType regulatoryType = regulatoryTypeMapper.toEntity(regulatoryTypeDTO);
        regulatoryType.setIsPersisted();
        regulatoryType = regulatoryTypeRepository.save(regulatoryType);
        return regulatoryTypeMapper.toDto(regulatoryType);
    }

    @Override
    public Optional<RegulatoryTypeDTO> partialUpdate(RegulatoryTypeDTO regulatoryTypeDTO) {
        LOG.debug("Request to partially update RegulatoryType : {}", regulatoryTypeDTO);

        return regulatoryTypeRepository
            .findById(regulatoryTypeDTO.getId())
            .map(existingRegulatoryType -> {
                regulatoryTypeMapper.partialUpdate(existingRegulatoryType, regulatoryTypeDTO);

                return existingRegulatoryType;
            })
            .map(regulatoryTypeRepository::save)
            .map(regulatoryTypeMapper::toDto);
    }

    public Page<RegulatoryTypeDTO> findAllWithEagerRelationships(Pageable pageable) {
        return regulatoryTypeRepository.findAllWithEagerRelationships(pageable).map(regulatoryTypeMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<RegulatoryTypeDTO> findOne(Long id) {
        LOG.debug("Request to get RegulatoryType : {}", id);
        return regulatoryTypeRepository.findOneWithEagerRelationships(id).map(regulatoryTypeMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete RegulatoryType : {}", id);
        regulatoryTypeRepository.deleteById(id);
    }
}
