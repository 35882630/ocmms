package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.DashboardCarousel;
import com.ocmms.cmms.repository.DashboardCarouselRepository;
import com.ocmms.cmms.service.DashboardCarouselService;
import com.ocmms.cmms.service.dto.DashboardCarouselDTO;
import com.ocmms.cmms.service.mapper.DashboardCarouselMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.DashboardCarousel}.
 */
@Service
@Transactional
public class DashboardCarouselServiceImpl implements DashboardCarouselService {

    private static final Logger LOG = LoggerFactory.getLogger(DashboardCarouselServiceImpl.class);

    private final DashboardCarouselRepository dashboardCarouselRepository;

    private final DashboardCarouselMapper dashboardCarouselMapper;

    public DashboardCarouselServiceImpl(
        DashboardCarouselRepository dashboardCarouselRepository,
        DashboardCarouselMapper dashboardCarouselMapper
    ) {
        this.dashboardCarouselRepository = dashboardCarouselRepository;
        this.dashboardCarouselMapper = dashboardCarouselMapper;
    }

    @Override
    public DashboardCarouselDTO save(DashboardCarouselDTO dashboardCarouselDTO) {
        LOG.debug("Request to save DashboardCarousel : {}", dashboardCarouselDTO);
        DashboardCarousel dashboardCarousel = dashboardCarouselMapper.toEntity(dashboardCarouselDTO);
        dashboardCarousel = dashboardCarouselRepository.save(dashboardCarousel);
        return dashboardCarouselMapper.toDto(dashboardCarousel);
    }

    @Override
    public DashboardCarouselDTO update(DashboardCarouselDTO dashboardCarouselDTO) {
        LOG.debug("Request to update DashboardCarousel : {}", dashboardCarouselDTO);
        DashboardCarousel dashboardCarousel = dashboardCarouselMapper.toEntity(dashboardCarouselDTO);
        dashboardCarousel.setIsPersisted();
        dashboardCarousel = dashboardCarouselRepository.save(dashboardCarousel);
        return dashboardCarouselMapper.toDto(dashboardCarousel);
    }

    @Override
    public Optional<DashboardCarouselDTO> partialUpdate(DashboardCarouselDTO dashboardCarouselDTO) {
        LOG.debug("Request to partially update DashboardCarousel : {}", dashboardCarouselDTO);

        return dashboardCarouselRepository
            .findById(dashboardCarouselDTO.getId())
            .map(existingDashboardCarousel -> {
                dashboardCarouselMapper.partialUpdate(existingDashboardCarousel, dashboardCarouselDTO);

                return existingDashboardCarousel;
            })
            .map(dashboardCarouselRepository::save)
            .map(dashboardCarouselMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DashboardCarouselDTO> findOne(Long id) {
        LOG.debug("Request to get DashboardCarousel : {}", id);
        return dashboardCarouselRepository.findById(id).map(dashboardCarouselMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete DashboardCarousel : {}", id);
        dashboardCarouselRepository.deleteById(id);
    }
}
