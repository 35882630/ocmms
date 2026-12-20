package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.CostCenter;
import com.ocmms.cmms.repository.CostCenterRepository;
import com.ocmms.cmms.service.CostCenterService;
import com.ocmms.cmms.service.dto.CostCenterDTO;
import com.ocmms.cmms.service.mapper.CostCenterMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.CostCenter}.
 */
@Service
@Transactional
public class CostCenterServiceImpl implements CostCenterService {

    private static final Logger LOG = LoggerFactory.getLogger(CostCenterServiceImpl.class);

    private final CostCenterRepository costCenterRepository;

    private final CostCenterMapper costCenterMapper;

    public CostCenterServiceImpl(CostCenterRepository costCenterRepository, CostCenterMapper costCenterMapper) {
        this.costCenterRepository = costCenterRepository;
        this.costCenterMapper = costCenterMapper;
    }

    @Override
    public CostCenterDTO save(CostCenterDTO costCenterDTO) {
        LOG.debug("Request to save CostCenter : {}", costCenterDTO);
        CostCenter costCenter = costCenterMapper.toEntity(costCenterDTO);
        costCenter = costCenterRepository.save(costCenter);
        return costCenterMapper.toDto(costCenter);
    }

    @Override
    public CostCenterDTO update(CostCenterDTO costCenterDTO) {
        LOG.debug("Request to update CostCenter : {}", costCenterDTO);
        CostCenter costCenter = costCenterMapper.toEntity(costCenterDTO);
        costCenter.setIsPersisted();
        costCenter = costCenterRepository.save(costCenter);
        return costCenterMapper.toDto(costCenter);
    }

    @Override
    public Optional<CostCenterDTO> partialUpdate(CostCenterDTO costCenterDTO) {
        LOG.debug("Request to partially update CostCenter : {}", costCenterDTO);

        return costCenterRepository
            .findById(costCenterDTO.getId())
            .map(existingCostCenter -> {
                costCenterMapper.partialUpdate(existingCostCenter, costCenterDTO);

                return existingCostCenter;
            })
            .map(costCenterRepository::save)
            .map(costCenterMapper::toDto);
    }

    public Page<CostCenterDTO> findAllWithEagerRelationships(Pageable pageable) {
        return costCenterRepository.findAllWithEagerRelationships(pageable).map(costCenterMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CostCenterDTO> findOne(Long id) {
        LOG.debug("Request to get CostCenter : {}", id);
        return costCenterRepository.findOneWithEagerRelationships(id).map(costCenterMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete CostCenter : {}", id);
        costCenterRepository.deleteById(id);
    }
}
