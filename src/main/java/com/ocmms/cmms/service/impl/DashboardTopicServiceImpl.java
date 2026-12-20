package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.DashboardTopic;
import com.ocmms.cmms.repository.DashboardTopicRepository;
import com.ocmms.cmms.service.DashboardTopicService;
import com.ocmms.cmms.service.dto.DashboardTopicDTO;
import com.ocmms.cmms.service.mapper.DashboardTopicMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.DashboardTopic}.
 */
@Service
@Transactional
public class DashboardTopicServiceImpl implements DashboardTopicService {

    private static final Logger LOG = LoggerFactory.getLogger(DashboardTopicServiceImpl.class);

    private final DashboardTopicRepository dashboardTopicRepository;

    private final DashboardTopicMapper dashboardTopicMapper;

    public DashboardTopicServiceImpl(DashboardTopicRepository dashboardTopicRepository, DashboardTopicMapper dashboardTopicMapper) {
        this.dashboardTopicRepository = dashboardTopicRepository;
        this.dashboardTopicMapper = dashboardTopicMapper;
    }

    @Override
    public DashboardTopicDTO save(DashboardTopicDTO dashboardTopicDTO) {
        LOG.debug("Request to save DashboardTopic : {}", dashboardTopicDTO);
        DashboardTopic dashboardTopic = dashboardTopicMapper.toEntity(dashboardTopicDTO);
        dashboardTopic = dashboardTopicRepository.save(dashboardTopic);
        return dashboardTopicMapper.toDto(dashboardTopic);
    }

    @Override
    public DashboardTopicDTO update(DashboardTopicDTO dashboardTopicDTO) {
        LOG.debug("Request to update DashboardTopic : {}", dashboardTopicDTO);
        DashboardTopic dashboardTopic = dashboardTopicMapper.toEntity(dashboardTopicDTO);
        dashboardTopic.setIsPersisted();
        dashboardTopic = dashboardTopicRepository.save(dashboardTopic);
        return dashboardTopicMapper.toDto(dashboardTopic);
    }

    @Override
    public Optional<DashboardTopicDTO> partialUpdate(DashboardTopicDTO dashboardTopicDTO) {
        LOG.debug("Request to partially update DashboardTopic : {}", dashboardTopicDTO);

        return dashboardTopicRepository
            .findById(dashboardTopicDTO.getId())
            .map(existingDashboardTopic -> {
                dashboardTopicMapper.partialUpdate(existingDashboardTopic, dashboardTopicDTO);

                return existingDashboardTopic;
            })
            .map(dashboardTopicRepository::save)
            .map(dashboardTopicMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DashboardTopicDTO> findOne(Long id) {
        LOG.debug("Request to get DashboardTopic : {}", id);
        return dashboardTopicRepository.findById(id).map(dashboardTopicMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete DashboardTopic : {}", id);
        dashboardTopicRepository.deleteById(id);
    }
}
