package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.InstockType;
import com.ocmms.cmms.repository.InstockTypeRepository;
import com.ocmms.cmms.service.InstockTypeService;
import com.ocmms.cmms.service.dto.InstockTypeDTO;
import com.ocmms.cmms.service.mapper.InstockTypeMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.InstockType}.
 */
@Service
@Transactional
public class InstockTypeServiceImpl implements InstockTypeService {

    private static final Logger LOG = LoggerFactory.getLogger(InstockTypeServiceImpl.class);

    private final InstockTypeRepository instockTypeRepository;

    private final InstockTypeMapper instockTypeMapper;

    public InstockTypeServiceImpl(InstockTypeRepository instockTypeRepository, InstockTypeMapper instockTypeMapper) {
        this.instockTypeRepository = instockTypeRepository;
        this.instockTypeMapper = instockTypeMapper;
    }

    @Override
    public InstockTypeDTO save(InstockTypeDTO instockTypeDTO) {
        LOG.debug("Request to save InstockType : {}", instockTypeDTO);
        InstockType instockType = instockTypeMapper.toEntity(instockTypeDTO);
        instockType = instockTypeRepository.save(instockType);
        return instockTypeMapper.toDto(instockType);
    }

    @Override
    public InstockTypeDTO update(InstockTypeDTO instockTypeDTO) {
        LOG.debug("Request to update InstockType : {}", instockTypeDTO);
        InstockType instockType = instockTypeMapper.toEntity(instockTypeDTO);
        instockType.setIsPersisted();
        instockType = instockTypeRepository.save(instockType);
        return instockTypeMapper.toDto(instockType);
    }

    @Override
    public Optional<InstockTypeDTO> partialUpdate(InstockTypeDTO instockTypeDTO) {
        LOG.debug("Request to partially update InstockType : {}", instockTypeDTO);

        return instockTypeRepository
            .findById(instockTypeDTO.getId())
            .map(existingInstockType -> {
                instockTypeMapper.partialUpdate(existingInstockType, instockTypeDTO);

                return existingInstockType;
            })
            .map(instockTypeRepository::save)
            .map(instockTypeMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<InstockTypeDTO> findOne(Long id) {
        LOG.debug("Request to get InstockType : {}", id);
        return instockTypeRepository.findById(id).map(instockTypeMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete InstockType : {}", id);
        instockTypeRepository.deleteById(id);
    }
}
