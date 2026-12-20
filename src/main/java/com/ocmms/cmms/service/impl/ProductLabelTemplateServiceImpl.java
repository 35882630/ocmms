package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.ProductLabelTemplate;
import com.ocmms.cmms.repository.ProductLabelTemplateRepository;
import com.ocmms.cmms.service.ProductLabelTemplateService;
import com.ocmms.cmms.service.dto.ProductLabelTemplateDTO;
import com.ocmms.cmms.service.mapper.ProductLabelTemplateMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ProductLabelTemplate}.
 */
@Service
@Transactional
public class ProductLabelTemplateServiceImpl implements ProductLabelTemplateService {

    private static final Logger LOG = LoggerFactory.getLogger(ProductLabelTemplateServiceImpl.class);

    private final ProductLabelTemplateRepository productLabelTemplateRepository;

    private final ProductLabelTemplateMapper productLabelTemplateMapper;

    public ProductLabelTemplateServiceImpl(
        ProductLabelTemplateRepository productLabelTemplateRepository,
        ProductLabelTemplateMapper productLabelTemplateMapper
    ) {
        this.productLabelTemplateRepository = productLabelTemplateRepository;
        this.productLabelTemplateMapper = productLabelTemplateMapper;
    }

    @Override
    public ProductLabelTemplateDTO save(ProductLabelTemplateDTO productLabelTemplateDTO) {
        LOG.debug("Request to save ProductLabelTemplate : {}", productLabelTemplateDTO);
        ProductLabelTemplate productLabelTemplate = productLabelTemplateMapper.toEntity(productLabelTemplateDTO);
        productLabelTemplate = productLabelTemplateRepository.save(productLabelTemplate);
        return productLabelTemplateMapper.toDto(productLabelTemplate);
    }

    @Override
    public ProductLabelTemplateDTO update(ProductLabelTemplateDTO productLabelTemplateDTO) {
        LOG.debug("Request to update ProductLabelTemplate : {}", productLabelTemplateDTO);
        ProductLabelTemplate productLabelTemplate = productLabelTemplateMapper.toEntity(productLabelTemplateDTO);
        productLabelTemplate.setIsPersisted();
        productLabelTemplate = productLabelTemplateRepository.save(productLabelTemplate);
        return productLabelTemplateMapper.toDto(productLabelTemplate);
    }

    @Override
    public Optional<ProductLabelTemplateDTO> partialUpdate(ProductLabelTemplateDTO productLabelTemplateDTO) {
        LOG.debug("Request to partially update ProductLabelTemplate : {}", productLabelTemplateDTO);

        return productLabelTemplateRepository
            .findById(productLabelTemplateDTO.getId())
            .map(existingProductLabelTemplate -> {
                productLabelTemplateMapper.partialUpdate(existingProductLabelTemplate, productLabelTemplateDTO);

                return existingProductLabelTemplate;
            })
            .map(productLabelTemplateRepository::save)
            .map(productLabelTemplateMapper::toDto);
    }

    public Page<ProductLabelTemplateDTO> findAllWithEagerRelationships(Pageable pageable) {
        return productLabelTemplateRepository.findAllWithEagerRelationships(pageable).map(productLabelTemplateMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProductLabelTemplateDTO> findOne(Long id) {
        LOG.debug("Request to get ProductLabelTemplate : {}", id);
        return productLabelTemplateRepository.findOneWithEagerRelationships(id).map(productLabelTemplateMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ProductLabelTemplate : {}", id);
        productLabelTemplateRepository.deleteById(id);
    }
}
