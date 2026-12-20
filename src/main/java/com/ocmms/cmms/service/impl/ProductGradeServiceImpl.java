package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.ProductGrade;
import com.ocmms.cmms.repository.ProductGradeRepository;
import com.ocmms.cmms.service.ProductGradeService;
import com.ocmms.cmms.service.dto.ProductGradeDTO;
import com.ocmms.cmms.service.mapper.ProductGradeMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ProductGrade}.
 */
@Service
@Transactional
public class ProductGradeServiceImpl implements ProductGradeService {

    private static final Logger LOG = LoggerFactory.getLogger(ProductGradeServiceImpl.class);

    private final ProductGradeRepository productGradeRepository;

    private final ProductGradeMapper productGradeMapper;

    public ProductGradeServiceImpl(ProductGradeRepository productGradeRepository, ProductGradeMapper productGradeMapper) {
        this.productGradeRepository = productGradeRepository;
        this.productGradeMapper = productGradeMapper;
    }

    @Override
    public ProductGradeDTO save(ProductGradeDTO productGradeDTO) {
        LOG.debug("Request to save ProductGrade : {}", productGradeDTO);
        ProductGrade productGrade = productGradeMapper.toEntity(productGradeDTO);
        productGrade = productGradeRepository.save(productGrade);
        return productGradeMapper.toDto(productGrade);
    }

    @Override
    public ProductGradeDTO update(ProductGradeDTO productGradeDTO) {
        LOG.debug("Request to update ProductGrade : {}", productGradeDTO);
        ProductGrade productGrade = productGradeMapper.toEntity(productGradeDTO);
        productGrade.setIsPersisted();
        productGrade = productGradeRepository.save(productGrade);
        return productGradeMapper.toDto(productGrade);
    }

    @Override
    public Optional<ProductGradeDTO> partialUpdate(ProductGradeDTO productGradeDTO) {
        LOG.debug("Request to partially update ProductGrade : {}", productGradeDTO);

        return productGradeRepository
            .findById(productGradeDTO.getId())
            .map(existingProductGrade -> {
                productGradeMapper.partialUpdate(existingProductGrade, productGradeDTO);

                return existingProductGrade;
            })
            .map(productGradeRepository::save)
            .map(productGradeMapper::toDto);
    }

    public Page<ProductGradeDTO> findAllWithEagerRelationships(Pageable pageable) {
        return productGradeRepository.findAllWithEagerRelationships(pageable).map(productGradeMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProductGradeDTO> findOne(Long id) {
        LOG.debug("Request to get ProductGrade : {}", id);
        return productGradeRepository.findOneWithEagerRelationships(id).map(productGradeMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ProductGrade : {}", id);
        productGradeRepository.deleteById(id);
    }
}
