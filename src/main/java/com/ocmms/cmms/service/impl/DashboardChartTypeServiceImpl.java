package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.DashboardChartType;
import com.ocmms.cmms.repository.DashboardChartTypeRepository;
import com.ocmms.cmms.service.DashboardChartTypeService;
import com.ocmms.cmms.service.dto.DashboardChartTypeDTO;
import com.ocmms.cmms.service.mapper.DashboardChartTypeMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.DashboardChartType}.
 */
@Service
@Transactional
public class DashboardChartTypeServiceImpl implements DashboardChartTypeService {

    private static final Logger LOG = LoggerFactory.getLogger(DashboardChartTypeServiceImpl.class);

    private final DashboardChartTypeRepository dashboardChartTypeRepository;

    private final DashboardChartTypeMapper dashboardChartTypeMapper;

    public DashboardChartTypeServiceImpl(
        DashboardChartTypeRepository dashboardChartTypeRepository,
        DashboardChartTypeMapper dashboardChartTypeMapper
    ) {
        this.dashboardChartTypeRepository = dashboardChartTypeRepository;
        this.dashboardChartTypeMapper = dashboardChartTypeMapper;
    }

    @Override
    public DashboardChartTypeDTO save(DashboardChartTypeDTO dashboardChartTypeDTO) {
        LOG.debug("Request to save DashboardChartType : {}", dashboardChartTypeDTO);
        DashboardChartType dashboardChartType = dashboardChartTypeMapper.toEntity(dashboardChartTypeDTO);
        dashboardChartType = dashboardChartTypeRepository.save(dashboardChartType);
        return dashboardChartTypeMapper.toDto(dashboardChartType);
    }

    @Override
    public DashboardChartTypeDTO update(DashboardChartTypeDTO dashboardChartTypeDTO) {
        LOG.debug("Request to update DashboardChartType : {}", dashboardChartTypeDTO);
        DashboardChartType dashboardChartType = dashboardChartTypeMapper.toEntity(dashboardChartTypeDTO);
        dashboardChartType.setIsPersisted();
        dashboardChartType = dashboardChartTypeRepository.save(dashboardChartType);
        return dashboardChartTypeMapper.toDto(dashboardChartType);
    }

    @Override
    public Optional<DashboardChartTypeDTO> partialUpdate(DashboardChartTypeDTO dashboardChartTypeDTO) {
        LOG.debug("Request to partially update DashboardChartType : {}", dashboardChartTypeDTO);

        return dashboardChartTypeRepository
            .findById(dashboardChartTypeDTO.getId())
            .map(existingDashboardChartType -> {
                dashboardChartTypeMapper.partialUpdate(existingDashboardChartType, dashboardChartTypeDTO);

                return existingDashboardChartType;
            })
            .map(dashboardChartTypeRepository::save)
            .map(dashboardChartTypeMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DashboardChartTypeDTO> findOne(Long id) {
        LOG.debug("Request to get DashboardChartType : {}", id);
        return dashboardChartTypeRepository.findById(id).map(dashboardChartTypeMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete DashboardChartType : {}", id);
        dashboardChartTypeRepository.deleteById(id);
    }
}
