package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.DashboardPeriodType;
import com.ocmms.cmms.repository.DashboardPeriodTypeRepository;
import com.ocmms.cmms.service.DashboardPeriodTypeService;
import com.ocmms.cmms.service.dto.DashboardPeriodTypeDTO;
import com.ocmms.cmms.service.mapper.DashboardPeriodTypeMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.DashboardPeriodType}.
 */
@Service
@Transactional
public class DashboardPeriodTypeServiceImpl implements DashboardPeriodTypeService {

    private static final Logger LOG = LoggerFactory.getLogger(DashboardPeriodTypeServiceImpl.class);

    private final DashboardPeriodTypeRepository dashboardPeriodTypeRepository;

    private final DashboardPeriodTypeMapper dashboardPeriodTypeMapper;

    public DashboardPeriodTypeServiceImpl(
        DashboardPeriodTypeRepository dashboardPeriodTypeRepository,
        DashboardPeriodTypeMapper dashboardPeriodTypeMapper
    ) {
        this.dashboardPeriodTypeRepository = dashboardPeriodTypeRepository;
        this.dashboardPeriodTypeMapper = dashboardPeriodTypeMapper;
    }

    @Override
    public DashboardPeriodTypeDTO save(DashboardPeriodTypeDTO dashboardPeriodTypeDTO) {
        LOG.debug("Request to save DashboardPeriodType : {}", dashboardPeriodTypeDTO);
        DashboardPeriodType dashboardPeriodType = dashboardPeriodTypeMapper.toEntity(dashboardPeriodTypeDTO);
        dashboardPeriodType = dashboardPeriodTypeRepository.save(dashboardPeriodType);
        return dashboardPeriodTypeMapper.toDto(dashboardPeriodType);
    }

    @Override
    public DashboardPeriodTypeDTO update(DashboardPeriodTypeDTO dashboardPeriodTypeDTO) {
        LOG.debug("Request to update DashboardPeriodType : {}", dashboardPeriodTypeDTO);
        DashboardPeriodType dashboardPeriodType = dashboardPeriodTypeMapper.toEntity(dashboardPeriodTypeDTO);
        dashboardPeriodType.setIsPersisted();
        dashboardPeriodType = dashboardPeriodTypeRepository.save(dashboardPeriodType);
        return dashboardPeriodTypeMapper.toDto(dashboardPeriodType);
    }

    @Override
    public Optional<DashboardPeriodTypeDTO> partialUpdate(DashboardPeriodTypeDTO dashboardPeriodTypeDTO) {
        LOG.debug("Request to partially update DashboardPeriodType : {}", dashboardPeriodTypeDTO);

        return dashboardPeriodTypeRepository
            .findById(dashboardPeriodTypeDTO.getId())
            .map(existingDashboardPeriodType -> {
                dashboardPeriodTypeMapper.partialUpdate(existingDashboardPeriodType, dashboardPeriodTypeDTO);

                return existingDashboardPeriodType;
            })
            .map(dashboardPeriodTypeRepository::save)
            .map(dashboardPeriodTypeMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DashboardPeriodTypeDTO> findOne(Long id) {
        LOG.debug("Request to get DashboardPeriodType : {}", id);
        return dashboardPeriodTypeRepository.findById(id).map(dashboardPeriodTypeMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete DashboardPeriodType : {}", id);
        dashboardPeriodTypeRepository.deleteById(id);
    }
}
