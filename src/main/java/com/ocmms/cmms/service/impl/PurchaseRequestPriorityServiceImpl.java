package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.PurchaseRequestPriority;
import com.ocmms.cmms.repository.PurchaseRequestPriorityRepository;
import com.ocmms.cmms.service.PurchaseRequestPriorityService;
import com.ocmms.cmms.service.dto.PurchaseRequestPriorityDTO;
import com.ocmms.cmms.service.mapper.PurchaseRequestPriorityMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.PurchaseRequestPriority}.
 */
@Service
@Transactional
public class PurchaseRequestPriorityServiceImpl implements PurchaseRequestPriorityService {

    private static final Logger LOG = LoggerFactory.getLogger(PurchaseRequestPriorityServiceImpl.class);

    private final PurchaseRequestPriorityRepository purchaseRequestPriorityRepository;

    private final PurchaseRequestPriorityMapper purchaseRequestPriorityMapper;

    public PurchaseRequestPriorityServiceImpl(
        PurchaseRequestPriorityRepository purchaseRequestPriorityRepository,
        PurchaseRequestPriorityMapper purchaseRequestPriorityMapper
    ) {
        this.purchaseRequestPriorityRepository = purchaseRequestPriorityRepository;
        this.purchaseRequestPriorityMapper = purchaseRequestPriorityMapper;
    }

    @Override
    public PurchaseRequestPriorityDTO save(PurchaseRequestPriorityDTO purchaseRequestPriorityDTO) {
        LOG.debug("Request to save PurchaseRequestPriority : {}", purchaseRequestPriorityDTO);
        PurchaseRequestPriority purchaseRequestPriority = purchaseRequestPriorityMapper.toEntity(purchaseRequestPriorityDTO);
        purchaseRequestPriority = purchaseRequestPriorityRepository.save(purchaseRequestPriority);
        return purchaseRequestPriorityMapper.toDto(purchaseRequestPriority);
    }

    @Override
    public PurchaseRequestPriorityDTO update(PurchaseRequestPriorityDTO purchaseRequestPriorityDTO) {
        LOG.debug("Request to update PurchaseRequestPriority : {}", purchaseRequestPriorityDTO);
        PurchaseRequestPriority purchaseRequestPriority = purchaseRequestPriorityMapper.toEntity(purchaseRequestPriorityDTO);
        purchaseRequestPriority.setIsPersisted();
        purchaseRequestPriority = purchaseRequestPriorityRepository.save(purchaseRequestPriority);
        return purchaseRequestPriorityMapper.toDto(purchaseRequestPriority);
    }

    @Override
    public Optional<PurchaseRequestPriorityDTO> partialUpdate(PurchaseRequestPriorityDTO purchaseRequestPriorityDTO) {
        LOG.debug("Request to partially update PurchaseRequestPriority : {}", purchaseRequestPriorityDTO);

        return purchaseRequestPriorityRepository
            .findById(purchaseRequestPriorityDTO.getId())
            .map(existingPurchaseRequestPriority -> {
                purchaseRequestPriorityMapper.partialUpdate(existingPurchaseRequestPriority, purchaseRequestPriorityDTO);

                return existingPurchaseRequestPriority;
            })
            .map(purchaseRequestPriorityRepository::save)
            .map(purchaseRequestPriorityMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PurchaseRequestPriorityDTO> findOne(Long id) {
        LOG.debug("Request to get PurchaseRequestPriority : {}", id);
        return purchaseRequestPriorityRepository.findById(id).map(purchaseRequestPriorityMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete PurchaseRequestPriority : {}", id);
        purchaseRequestPriorityRepository.deleteById(id);
    }
}
