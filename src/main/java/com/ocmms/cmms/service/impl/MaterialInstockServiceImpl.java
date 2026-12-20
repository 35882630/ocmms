package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.MaterialInstock;
import com.ocmms.cmms.repository.MaterialInstockRepository;
import com.ocmms.cmms.service.MaterialInstockService;
import com.ocmms.cmms.service.dto.MaterialInstockDTO;
import com.ocmms.cmms.service.mapper.MaterialInstockMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.MaterialInstock}.
 */
@Service
@Transactional
public class MaterialInstockServiceImpl implements MaterialInstockService {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialInstockServiceImpl.class);

    private final MaterialInstockRepository materialInstockRepository;

    private final MaterialInstockMapper materialInstockMapper;

    public MaterialInstockServiceImpl(MaterialInstockRepository materialInstockRepository, MaterialInstockMapper materialInstockMapper) {
        this.materialInstockRepository = materialInstockRepository;
        this.materialInstockMapper = materialInstockMapper;
    }

    @Override
    public MaterialInstockDTO save(MaterialInstockDTO materialInstockDTO) {
        LOG.debug("Request to save MaterialInstock : {}", materialInstockDTO);
        MaterialInstock materialInstock = materialInstockMapper.toEntity(materialInstockDTO);
        materialInstock = materialInstockRepository.save(materialInstock);
        return materialInstockMapper.toDto(materialInstock);
    }

    @Override
    public MaterialInstockDTO update(MaterialInstockDTO materialInstockDTO) {
        LOG.debug("Request to update MaterialInstock : {}", materialInstockDTO);
        MaterialInstock materialInstock = materialInstockMapper.toEntity(materialInstockDTO);
        materialInstock.setIsPersisted();
        materialInstock = materialInstockRepository.save(materialInstock);
        return materialInstockMapper.toDto(materialInstock);
    }

    @Override
    public Optional<MaterialInstockDTO> partialUpdate(MaterialInstockDTO materialInstockDTO) {
        LOG.debug("Request to partially update MaterialInstock : {}", materialInstockDTO);

        return materialInstockRepository
            .findById(materialInstockDTO.getId())
            .map(existingMaterialInstock -> {
                materialInstockMapper.partialUpdate(existingMaterialInstock, materialInstockDTO);

                return existingMaterialInstock;
            })
            .map(materialInstockRepository::save)
            .map(materialInstockMapper::toDto);
    }

    public Page<MaterialInstockDTO> findAllWithEagerRelationships(Pageable pageable) {
        return materialInstockRepository.findAllWithEagerRelationships(pageable).map(materialInstockMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MaterialInstockDTO> findOne(Long id) {
        LOG.debug("Request to get MaterialInstock : {}", id);
        return materialInstockRepository.findOneWithEagerRelationships(id).map(materialInstockMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete MaterialInstock : {}", id);
        materialInstockRepository.deleteById(id);
    }
}
