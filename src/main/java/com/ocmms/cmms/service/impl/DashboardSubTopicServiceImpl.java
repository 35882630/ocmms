package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.DashboardSubTopic;
import com.ocmms.cmms.repository.DashboardSubTopicRepository;
import com.ocmms.cmms.service.DashboardSubTopicService;
import com.ocmms.cmms.service.dto.DashboardSubTopicDTO;
import com.ocmms.cmms.service.mapper.DashboardSubTopicMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.DashboardSubTopic}.
 */
@Service
@Transactional
public class DashboardSubTopicServiceImpl implements DashboardSubTopicService {

    private static final Logger LOG = LoggerFactory.getLogger(DashboardSubTopicServiceImpl.class);

    private final DashboardSubTopicRepository dashboardSubTopicRepository;

    private final DashboardSubTopicMapper dashboardSubTopicMapper;

    public DashboardSubTopicServiceImpl(
        DashboardSubTopicRepository dashboardSubTopicRepository,
        DashboardSubTopicMapper dashboardSubTopicMapper
    ) {
        this.dashboardSubTopicRepository = dashboardSubTopicRepository;
        this.dashboardSubTopicMapper = dashboardSubTopicMapper;
    }

    @Override
    public DashboardSubTopicDTO save(DashboardSubTopicDTO dashboardSubTopicDTO) {
        LOG.debug("Request to save DashboardSubTopic : {}", dashboardSubTopicDTO);
        DashboardSubTopic dashboardSubTopic = dashboardSubTopicMapper.toEntity(dashboardSubTopicDTO);
        dashboardSubTopic = dashboardSubTopicRepository.save(dashboardSubTopic);
        return dashboardSubTopicMapper.toDto(dashboardSubTopic);
    }

    @Override
    public DashboardSubTopicDTO update(DashboardSubTopicDTO dashboardSubTopicDTO) {
        LOG.debug("Request to update DashboardSubTopic : {}", dashboardSubTopicDTO);
        DashboardSubTopic dashboardSubTopic = dashboardSubTopicMapper.toEntity(dashboardSubTopicDTO);
        dashboardSubTopic.setIsPersisted();
        dashboardSubTopic = dashboardSubTopicRepository.save(dashboardSubTopic);
        return dashboardSubTopicMapper.toDto(dashboardSubTopic);
    }

    @Override
    public Optional<DashboardSubTopicDTO> partialUpdate(DashboardSubTopicDTO dashboardSubTopicDTO) {
        LOG.debug("Request to partially update DashboardSubTopic : {}", dashboardSubTopicDTO);

        return dashboardSubTopicRepository
            .findById(dashboardSubTopicDTO.getId())
            .map(existingDashboardSubTopic -> {
                dashboardSubTopicMapper.partialUpdate(existingDashboardSubTopic, dashboardSubTopicDTO);

                return existingDashboardSubTopic;
            })
            .map(dashboardSubTopicRepository::save)
            .map(dashboardSubTopicMapper::toDto);
    }

    public Page<DashboardSubTopicDTO> findAllWithEagerRelationships(Pageable pageable) {
        return dashboardSubTopicRepository.findAllWithEagerRelationships(pageable).map(dashboardSubTopicMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DashboardSubTopicDTO> findOne(Long id) {
        LOG.debug("Request to get DashboardSubTopic : {}", id);
        return dashboardSubTopicRepository.findOneWithEagerRelationships(id).map(dashboardSubTopicMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete DashboardSubTopic : {}", id);
        dashboardSubTopicRepository.deleteById(id);
    }
}
