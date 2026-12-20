package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.ProductionShiftSchedule;
import com.ocmms.cmms.repository.ProductionShiftScheduleRepository;
import com.ocmms.cmms.service.ProductionShiftScheduleService;
import com.ocmms.cmms.service.dto.ProductionShiftScheduleDTO;
import com.ocmms.cmms.service.mapper.ProductionShiftScheduleMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ProductionShiftSchedule}.
 */
@Service
@Transactional
public class ProductionShiftScheduleServiceImpl implements ProductionShiftScheduleService {

    private static final Logger LOG = LoggerFactory.getLogger(ProductionShiftScheduleServiceImpl.class);

    private final ProductionShiftScheduleRepository productionShiftScheduleRepository;

    private final ProductionShiftScheduleMapper productionShiftScheduleMapper;

    public ProductionShiftScheduleServiceImpl(
        ProductionShiftScheduleRepository productionShiftScheduleRepository,
        ProductionShiftScheduleMapper productionShiftScheduleMapper
    ) {
        this.productionShiftScheduleRepository = productionShiftScheduleRepository;
        this.productionShiftScheduleMapper = productionShiftScheduleMapper;
    }

    @Override
    public ProductionShiftScheduleDTO save(ProductionShiftScheduleDTO productionShiftScheduleDTO) {
        LOG.debug("Request to save ProductionShiftSchedule : {}", productionShiftScheduleDTO);
        ProductionShiftSchedule productionShiftSchedule = productionShiftScheduleMapper.toEntity(productionShiftScheduleDTO);
        productionShiftSchedule = productionShiftScheduleRepository.save(productionShiftSchedule);
        return productionShiftScheduleMapper.toDto(productionShiftSchedule);
    }

    @Override
    public ProductionShiftScheduleDTO update(ProductionShiftScheduleDTO productionShiftScheduleDTO) {
        LOG.debug("Request to update ProductionShiftSchedule : {}", productionShiftScheduleDTO);
        ProductionShiftSchedule productionShiftSchedule = productionShiftScheduleMapper.toEntity(productionShiftScheduleDTO);
        productionShiftSchedule.setIsPersisted();
        productionShiftSchedule = productionShiftScheduleRepository.save(productionShiftSchedule);
        return productionShiftScheduleMapper.toDto(productionShiftSchedule);
    }

    @Override
    public Optional<ProductionShiftScheduleDTO> partialUpdate(ProductionShiftScheduleDTO productionShiftScheduleDTO) {
        LOG.debug("Request to partially update ProductionShiftSchedule : {}", productionShiftScheduleDTO);

        return productionShiftScheduleRepository
            .findById(productionShiftScheduleDTO.getId())
            .map(existingProductionShiftSchedule -> {
                productionShiftScheduleMapper.partialUpdate(existingProductionShiftSchedule, productionShiftScheduleDTO);

                return existingProductionShiftSchedule;
            })
            .map(productionShiftScheduleRepository::save)
            .map(productionShiftScheduleMapper::toDto);
    }

    public Page<ProductionShiftScheduleDTO> findAllWithEagerRelationships(Pageable pageable) {
        return productionShiftScheduleRepository.findAllWithEagerRelationships(pageable).map(productionShiftScheduleMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProductionShiftScheduleDTO> findOne(Long id) {
        LOG.debug("Request to get ProductionShiftSchedule : {}", id);
        return productionShiftScheduleRepository.findOneWithEagerRelationships(id).map(productionShiftScheduleMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ProductionShiftSchedule : {}", id);
        productionShiftScheduleRepository.deleteById(id);
    }
}
