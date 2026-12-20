package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.MaterialDiscipline;
import com.ocmms.cmms.repository.MaterialDisciplineRepository;
import com.ocmms.cmms.service.MaterialDisciplineService;
import com.ocmms.cmms.service.dto.MaterialDisciplineDTO;
import com.ocmms.cmms.service.mapper.MaterialDisciplineMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.MaterialDiscipline}.
 */
@Service
@Transactional
public class MaterialDisciplineServiceImpl implements MaterialDisciplineService {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialDisciplineServiceImpl.class);

    private final MaterialDisciplineRepository materialDisciplineRepository;

    private final MaterialDisciplineMapper materialDisciplineMapper;

    public MaterialDisciplineServiceImpl(
        MaterialDisciplineRepository materialDisciplineRepository,
        MaterialDisciplineMapper materialDisciplineMapper
    ) {
        this.materialDisciplineRepository = materialDisciplineRepository;
        this.materialDisciplineMapper = materialDisciplineMapper;
    }

    @Override
    public MaterialDisciplineDTO save(MaterialDisciplineDTO materialDisciplineDTO) {
        LOG.debug("Request to save MaterialDiscipline : {}", materialDisciplineDTO);
        MaterialDiscipline materialDiscipline = materialDisciplineMapper.toEntity(materialDisciplineDTO);
        materialDiscipline = materialDisciplineRepository.save(materialDiscipline);
        return materialDisciplineMapper.toDto(materialDiscipline);
    }

    @Override
    public MaterialDisciplineDTO update(MaterialDisciplineDTO materialDisciplineDTO) {
        LOG.debug("Request to update MaterialDiscipline : {}", materialDisciplineDTO);
        MaterialDiscipline materialDiscipline = materialDisciplineMapper.toEntity(materialDisciplineDTO);
        materialDiscipline.setIsPersisted();
        materialDiscipline = materialDisciplineRepository.save(materialDiscipline);
        return materialDisciplineMapper.toDto(materialDiscipline);
    }

    @Override
    public Optional<MaterialDisciplineDTO> partialUpdate(MaterialDisciplineDTO materialDisciplineDTO) {
        LOG.debug("Request to partially update MaterialDiscipline : {}", materialDisciplineDTO);

        return materialDisciplineRepository
            .findById(materialDisciplineDTO.getId())
            .map(existingMaterialDiscipline -> {
                materialDisciplineMapper.partialUpdate(existingMaterialDiscipline, materialDisciplineDTO);

                return existingMaterialDiscipline;
            })
            .map(materialDisciplineRepository::save)
            .map(materialDisciplineMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MaterialDisciplineDTO> findOne(Long id) {
        LOG.debug("Request to get MaterialDiscipline : {}", id);
        return materialDisciplineRepository.findById(id).map(materialDisciplineMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete MaterialDiscipline : {}", id);
        materialDisciplineRepository.deleteById(id);
    }
}
