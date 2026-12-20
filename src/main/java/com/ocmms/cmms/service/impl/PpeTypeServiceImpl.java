package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.PpeType;
import com.ocmms.cmms.repository.PpeTypeRepository;
import com.ocmms.cmms.service.PpeTypeService;
import com.ocmms.cmms.service.dto.PpeTypeDTO;
import com.ocmms.cmms.service.mapper.PpeTypeMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.PpeType}.
 */
@Service
@Transactional
public class PpeTypeServiceImpl implements PpeTypeService {

    private static final Logger LOG = LoggerFactory.getLogger(PpeTypeServiceImpl.class);

    private final PpeTypeRepository ppeTypeRepository;

    private final PpeTypeMapper ppeTypeMapper;

    public PpeTypeServiceImpl(PpeTypeRepository ppeTypeRepository, PpeTypeMapper ppeTypeMapper) {
        this.ppeTypeRepository = ppeTypeRepository;
        this.ppeTypeMapper = ppeTypeMapper;
    }

    @Override
    public PpeTypeDTO save(PpeTypeDTO ppeTypeDTO) {
        LOG.debug("Request to save PpeType : {}", ppeTypeDTO);
        PpeType ppeType = ppeTypeMapper.toEntity(ppeTypeDTO);
        ppeType = ppeTypeRepository.save(ppeType);
        return ppeTypeMapper.toDto(ppeType);
    }

    @Override
    public PpeTypeDTO update(PpeTypeDTO ppeTypeDTO) {
        LOG.debug("Request to update PpeType : {}", ppeTypeDTO);
        PpeType ppeType = ppeTypeMapper.toEntity(ppeTypeDTO);
        ppeType.setIsPersisted();
        ppeType = ppeTypeRepository.save(ppeType);
        return ppeTypeMapper.toDto(ppeType);
    }

    @Override
    public Optional<PpeTypeDTO> partialUpdate(PpeTypeDTO ppeTypeDTO) {
        LOG.debug("Request to partially update PpeType : {}", ppeTypeDTO);

        return ppeTypeRepository
            .findById(ppeTypeDTO.getId())
            .map(existingPpeType -> {
                ppeTypeMapper.partialUpdate(existingPpeType, ppeTypeDTO);

                return existingPpeType;
            })
            .map(ppeTypeRepository::save)
            .map(ppeTypeMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PpeTypeDTO> findOne(Long id) {
        LOG.debug("Request to get PpeType : {}", id);
        return ppeTypeRepository.findById(id).map(ppeTypeMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete PpeType : {}", id);
        ppeTypeRepository.deleteById(id);
    }
}
