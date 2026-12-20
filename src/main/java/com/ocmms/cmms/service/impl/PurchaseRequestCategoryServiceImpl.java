package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.PurchaseRequestCategory;
import com.ocmms.cmms.repository.PurchaseRequestCategoryRepository;
import com.ocmms.cmms.service.PurchaseRequestCategoryService;
import com.ocmms.cmms.service.dto.PurchaseRequestCategoryDTO;
import com.ocmms.cmms.service.mapper.PurchaseRequestCategoryMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.PurchaseRequestCategory}.
 */
@Service
@Transactional
public class PurchaseRequestCategoryServiceImpl implements PurchaseRequestCategoryService {

    private static final Logger LOG = LoggerFactory.getLogger(PurchaseRequestCategoryServiceImpl.class);

    private final PurchaseRequestCategoryRepository purchaseRequestCategoryRepository;

    private final PurchaseRequestCategoryMapper purchaseRequestCategoryMapper;

    public PurchaseRequestCategoryServiceImpl(
        PurchaseRequestCategoryRepository purchaseRequestCategoryRepository,
        PurchaseRequestCategoryMapper purchaseRequestCategoryMapper
    ) {
        this.purchaseRequestCategoryRepository = purchaseRequestCategoryRepository;
        this.purchaseRequestCategoryMapper = purchaseRequestCategoryMapper;
    }

    @Override
    public PurchaseRequestCategoryDTO save(PurchaseRequestCategoryDTO purchaseRequestCategoryDTO) {
        LOG.debug("Request to save PurchaseRequestCategory : {}", purchaseRequestCategoryDTO);
        PurchaseRequestCategory purchaseRequestCategory = purchaseRequestCategoryMapper.toEntity(purchaseRequestCategoryDTO);
        purchaseRequestCategory = purchaseRequestCategoryRepository.save(purchaseRequestCategory);
        return purchaseRequestCategoryMapper.toDto(purchaseRequestCategory);
    }

    @Override
    public PurchaseRequestCategoryDTO update(PurchaseRequestCategoryDTO purchaseRequestCategoryDTO) {
        LOG.debug("Request to update PurchaseRequestCategory : {}", purchaseRequestCategoryDTO);
        PurchaseRequestCategory purchaseRequestCategory = purchaseRequestCategoryMapper.toEntity(purchaseRequestCategoryDTO);
        purchaseRequestCategory.setIsPersisted();
        purchaseRequestCategory = purchaseRequestCategoryRepository.save(purchaseRequestCategory);
        return purchaseRequestCategoryMapper.toDto(purchaseRequestCategory);
    }

    @Override
    public Optional<PurchaseRequestCategoryDTO> partialUpdate(PurchaseRequestCategoryDTO purchaseRequestCategoryDTO) {
        LOG.debug("Request to partially update PurchaseRequestCategory : {}", purchaseRequestCategoryDTO);

        return purchaseRequestCategoryRepository
            .findById(purchaseRequestCategoryDTO.getId())
            .map(existingPurchaseRequestCategory -> {
                purchaseRequestCategoryMapper.partialUpdate(existingPurchaseRequestCategory, purchaseRequestCategoryDTO);

                return existingPurchaseRequestCategory;
            })
            .map(purchaseRequestCategoryRepository::save)
            .map(purchaseRequestCategoryMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PurchaseRequestCategoryDTO> findOne(Long id) {
        LOG.debug("Request to get PurchaseRequestCategory : {}", id);
        return purchaseRequestCategoryRepository.findById(id).map(purchaseRequestCategoryMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete PurchaseRequestCategory : {}", id);
        purchaseRequestCategoryRepository.deleteById(id);
    }
}
