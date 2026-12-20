package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.EhssCriticalType;
import com.ocmms.cmms.repository.EhssCriticalTypeRepository;
import com.ocmms.cmms.service.EhssCriticalTypeService;
import com.ocmms.cmms.service.dto.EhssCriticalTypeDTO;
import com.ocmms.cmms.service.mapper.EhssCriticalTypeMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.EhssCriticalType}.
 */
@Service
@Transactional
public class EhssCriticalTypeServiceImpl implements EhssCriticalTypeService {

    private static final Logger LOG = LoggerFactory.getLogger(EhssCriticalTypeServiceImpl.class);

    private final EhssCriticalTypeRepository ehssCriticalTypeRepository;

    private final EhssCriticalTypeMapper ehssCriticalTypeMapper;

    public EhssCriticalTypeServiceImpl(
        EhssCriticalTypeRepository ehssCriticalTypeRepository,
        EhssCriticalTypeMapper ehssCriticalTypeMapper
    ) {
        this.ehssCriticalTypeRepository = ehssCriticalTypeRepository;
        this.ehssCriticalTypeMapper = ehssCriticalTypeMapper;
    }

    @Override
    public EhssCriticalTypeDTO save(EhssCriticalTypeDTO ehssCriticalTypeDTO) {
        LOG.debug("Request to save EhssCriticalType : {}", ehssCriticalTypeDTO);
        EhssCriticalType ehssCriticalType = ehssCriticalTypeMapper.toEntity(ehssCriticalTypeDTO);
        ehssCriticalType = ehssCriticalTypeRepository.save(ehssCriticalType);
        return ehssCriticalTypeMapper.toDto(ehssCriticalType);
    }

    @Override
    public EhssCriticalTypeDTO update(EhssCriticalTypeDTO ehssCriticalTypeDTO) {
        LOG.debug("Request to update EhssCriticalType : {}", ehssCriticalTypeDTO);
        EhssCriticalType ehssCriticalType = ehssCriticalTypeMapper.toEntity(ehssCriticalTypeDTO);
        ehssCriticalType.setIsPersisted();
        ehssCriticalType = ehssCriticalTypeRepository.save(ehssCriticalType);
        return ehssCriticalTypeMapper.toDto(ehssCriticalType);
    }

    @Override
    public Optional<EhssCriticalTypeDTO> partialUpdate(EhssCriticalTypeDTO ehssCriticalTypeDTO) {
        LOG.debug("Request to partially update EhssCriticalType : {}", ehssCriticalTypeDTO);

        return ehssCriticalTypeRepository
            .findById(ehssCriticalTypeDTO.getId())
            .map(existingEhssCriticalType -> {
                ehssCriticalTypeMapper.partialUpdate(existingEhssCriticalType, ehssCriticalTypeDTO);

                return existingEhssCriticalType;
            })
            .map(ehssCriticalTypeRepository::save)
            .map(ehssCriticalTypeMapper::toDto);
    }

    public Page<EhssCriticalTypeDTO> findAllWithEagerRelationships(Pageable pageable) {
        return ehssCriticalTypeRepository.findAllWithEagerRelationships(pageable).map(ehssCriticalTypeMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<EhssCriticalTypeDTO> findOne(Long id) {
        LOG.debug("Request to get EhssCriticalType : {}", id);
        return ehssCriticalTypeRepository.findOneWithEagerRelationships(id).map(ehssCriticalTypeMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete EhssCriticalType : {}", id);
        ehssCriticalTypeRepository.deleteById(id);
    }
}
