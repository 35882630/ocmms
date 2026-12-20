package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.ProductionRecord;
import com.ocmms.cmms.repository.ProductionRecordRepository;
import com.ocmms.cmms.service.ProductionRecordService;
import com.ocmms.cmms.service.dto.ProductionRecordDTO;
import com.ocmms.cmms.service.mapper.ProductionRecordMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ProductionRecord}.
 */
@Service
@Transactional
public class ProductionRecordServiceImpl implements ProductionRecordService {

    private static final Logger LOG = LoggerFactory.getLogger(ProductionRecordServiceImpl.class);

    private final ProductionRecordRepository productionRecordRepository;

    private final ProductionRecordMapper productionRecordMapper;

    public ProductionRecordServiceImpl(
        ProductionRecordRepository productionRecordRepository,
        ProductionRecordMapper productionRecordMapper
    ) {
        this.productionRecordRepository = productionRecordRepository;
        this.productionRecordMapper = productionRecordMapper;
    }

    @Override
    public ProductionRecordDTO save(ProductionRecordDTO productionRecordDTO) {
        LOG.debug("Request to save ProductionRecord : {}", productionRecordDTO);
        ProductionRecord productionRecord = productionRecordMapper.toEntity(productionRecordDTO);
        productionRecord = productionRecordRepository.save(productionRecord);
        return productionRecordMapper.toDto(productionRecord);
    }

    @Override
    public ProductionRecordDTO update(ProductionRecordDTO productionRecordDTO) {
        LOG.debug("Request to update ProductionRecord : {}", productionRecordDTO);
        ProductionRecord productionRecord = productionRecordMapper.toEntity(productionRecordDTO);
        productionRecord.setIsPersisted();
        productionRecord = productionRecordRepository.save(productionRecord);
        return productionRecordMapper.toDto(productionRecord);
    }

    @Override
    public Optional<ProductionRecordDTO> partialUpdate(ProductionRecordDTO productionRecordDTO) {
        LOG.debug("Request to partially update ProductionRecord : {}", productionRecordDTO);

        return productionRecordRepository
            .findById(productionRecordDTO.getId())
            .map(existingProductionRecord -> {
                productionRecordMapper.partialUpdate(existingProductionRecord, productionRecordDTO);

                return existingProductionRecord;
            })
            .map(productionRecordRepository::save)
            .map(productionRecordMapper::toDto);
    }

    public Page<ProductionRecordDTO> findAllWithEagerRelationships(Pageable pageable) {
        return productionRecordRepository.findAllWithEagerRelationships(pageable).map(productionRecordMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProductionRecordDTO> findOne(Long id) {
        LOG.debug("Request to get ProductionRecord : {}", id);
        return productionRecordRepository.findOneWithEagerRelationships(id).map(productionRecordMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ProductionRecord : {}", id);
        productionRecordRepository.deleteById(id);
    }
}
