package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.MaterialOutstock;
import com.ocmms.cmms.repository.MaterialOutstockRepository;
import com.ocmms.cmms.service.MaterialOutstockService;
import com.ocmms.cmms.service.dto.MaterialOutstockDTO;
import com.ocmms.cmms.service.mapper.MaterialOutstockMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.MaterialOutstock}.
 */
@Service
@Transactional
public class MaterialOutstockServiceImpl implements MaterialOutstockService {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialOutstockServiceImpl.class);

    private final MaterialOutstockRepository materialOutstockRepository;

    private final MaterialOutstockMapper materialOutstockMapper;

    public MaterialOutstockServiceImpl(
        MaterialOutstockRepository materialOutstockRepository,
        MaterialOutstockMapper materialOutstockMapper
    ) {
        this.materialOutstockRepository = materialOutstockRepository;
        this.materialOutstockMapper = materialOutstockMapper;
    }

    @Override
    public MaterialOutstockDTO save(MaterialOutstockDTO materialOutstockDTO) {
        LOG.debug("Request to save MaterialOutstock : {}", materialOutstockDTO);
        MaterialOutstock materialOutstock = materialOutstockMapper.toEntity(materialOutstockDTO);
        materialOutstock = materialOutstockRepository.save(materialOutstock);
        return materialOutstockMapper.toDto(materialOutstock);
    }

    @Override
    public MaterialOutstockDTO update(MaterialOutstockDTO materialOutstockDTO) {
        LOG.debug("Request to update MaterialOutstock : {}", materialOutstockDTO);
        MaterialOutstock materialOutstock = materialOutstockMapper.toEntity(materialOutstockDTO);
        materialOutstock.setIsPersisted();
        materialOutstock = materialOutstockRepository.save(materialOutstock);
        return materialOutstockMapper.toDto(materialOutstock);
    }

    @Override
    public Optional<MaterialOutstockDTO> partialUpdate(MaterialOutstockDTO materialOutstockDTO) {
        LOG.debug("Request to partially update MaterialOutstock : {}", materialOutstockDTO);

        return materialOutstockRepository
            .findById(materialOutstockDTO.getId())
            .map(existingMaterialOutstock -> {
                materialOutstockMapper.partialUpdate(existingMaterialOutstock, materialOutstockDTO);

                return existingMaterialOutstock;
            })
            .map(materialOutstockRepository::save)
            .map(materialOutstockMapper::toDto);
    }

    public Page<MaterialOutstockDTO> findAllWithEagerRelationships(Pageable pageable) {
        return materialOutstockRepository.findAllWithEagerRelationships(pageable).map(materialOutstockMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MaterialOutstockDTO> findOne(Long id) {
        LOG.debug("Request to get MaterialOutstock : {}", id);
        return materialOutstockRepository.findOneWithEagerRelationships(id).map(materialOutstockMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete MaterialOutstock : {}", id);
        materialOutstockRepository.deleteById(id);
    }
}
