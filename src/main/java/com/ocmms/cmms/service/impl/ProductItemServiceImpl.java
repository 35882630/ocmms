package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.ProductItem;
import com.ocmms.cmms.repository.ProductItemRepository;
import com.ocmms.cmms.service.ProductItemService;
import com.ocmms.cmms.service.dto.ProductItemDTO;
import com.ocmms.cmms.service.mapper.ProductItemMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ProductItem}.
 */
@Service
@Transactional
public class ProductItemServiceImpl implements ProductItemService {

    private static final Logger LOG = LoggerFactory.getLogger(ProductItemServiceImpl.class);

    private final ProductItemRepository productItemRepository;

    private final ProductItemMapper productItemMapper;

    public ProductItemServiceImpl(ProductItemRepository productItemRepository, ProductItemMapper productItemMapper) {
        this.productItemRepository = productItemRepository;
        this.productItemMapper = productItemMapper;
    }

    @Override
    public ProductItemDTO save(ProductItemDTO productItemDTO) {
        LOG.debug("Request to save ProductItem : {}", productItemDTO);
        ProductItem productItem = productItemMapper.toEntity(productItemDTO);
        productItem = productItemRepository.save(productItem);
        return productItemMapper.toDto(productItem);
    }

    @Override
    public ProductItemDTO update(ProductItemDTO productItemDTO) {
        LOG.debug("Request to update ProductItem : {}", productItemDTO);
        ProductItem productItem = productItemMapper.toEntity(productItemDTO);
        productItem.setIsPersisted();
        productItem = productItemRepository.save(productItem);
        return productItemMapper.toDto(productItem);
    }

    @Override
    public Optional<ProductItemDTO> partialUpdate(ProductItemDTO productItemDTO) {
        LOG.debug("Request to partially update ProductItem : {}", productItemDTO);

        return productItemRepository
            .findById(productItemDTO.getId())
            .map(existingProductItem -> {
                productItemMapper.partialUpdate(existingProductItem, productItemDTO);

                return existingProductItem;
            })
            .map(productItemRepository::save)
            .map(productItemMapper::toDto);
    }

    public Page<ProductItemDTO> findAllWithEagerRelationships(Pageable pageable) {
        return productItemRepository.findAllWithEagerRelationships(pageable).map(productItemMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProductItemDTO> findOne(Long id) {
        LOG.debug("Request to get ProductItem : {}", id);
        return productItemRepository.findOneWithEagerRelationships(id).map(productItemMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ProductItem : {}", id);
        productItemRepository.deleteById(id);
    }
}
