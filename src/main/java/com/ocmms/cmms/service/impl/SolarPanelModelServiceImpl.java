package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.SolarPanelModel;
import com.ocmms.cmms.repository.SolarPanelModelRepository;
import com.ocmms.cmms.service.SolarPanelModelService;
import com.ocmms.cmms.service.dto.SolarPanelModelDTO;
import com.ocmms.cmms.service.mapper.SolarPanelModelMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.SolarPanelModel}.
 */
@Service
@Transactional
public class SolarPanelModelServiceImpl implements SolarPanelModelService {

    private static final Logger LOG = LoggerFactory.getLogger(SolarPanelModelServiceImpl.class);

    private final SolarPanelModelRepository solarPanelModelRepository;

    private final SolarPanelModelMapper solarPanelModelMapper;

    public SolarPanelModelServiceImpl(SolarPanelModelRepository solarPanelModelRepository, SolarPanelModelMapper solarPanelModelMapper) {
        this.solarPanelModelRepository = solarPanelModelRepository;
        this.solarPanelModelMapper = solarPanelModelMapper;
    }

    @Override
    public SolarPanelModelDTO save(SolarPanelModelDTO solarPanelModelDTO) {
        LOG.debug("Request to save SolarPanelModel : {}", solarPanelModelDTO);
        SolarPanelModel solarPanelModel = solarPanelModelMapper.toEntity(solarPanelModelDTO);
        solarPanelModel = solarPanelModelRepository.save(solarPanelModel);
        return solarPanelModelMapper.toDto(solarPanelModel);
    }

    @Override
    public SolarPanelModelDTO update(SolarPanelModelDTO solarPanelModelDTO) {
        LOG.debug("Request to update SolarPanelModel : {}", solarPanelModelDTO);
        SolarPanelModel solarPanelModel = solarPanelModelMapper.toEntity(solarPanelModelDTO);
        solarPanelModel.setIsPersisted();
        solarPanelModel = solarPanelModelRepository.save(solarPanelModel);
        return solarPanelModelMapper.toDto(solarPanelModel);
    }

    @Override
    public Optional<SolarPanelModelDTO> partialUpdate(SolarPanelModelDTO solarPanelModelDTO) {
        LOG.debug("Request to partially update SolarPanelModel : {}", solarPanelModelDTO);

        return solarPanelModelRepository
            .findById(solarPanelModelDTO.getId())
            .map(existingSolarPanelModel -> {
                solarPanelModelMapper.partialUpdate(existingSolarPanelModel, solarPanelModelDTO);

                return existingSolarPanelModel;
            })
            .map(solarPanelModelRepository::save)
            .map(solarPanelModelMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<SolarPanelModelDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all SolarPanelModels");
        return solarPanelModelRepository.findAll(pageable).map(solarPanelModelMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SolarPanelModelDTO> findOne(Long id) {
        LOG.debug("Request to get SolarPanelModel : {}", id);
        return solarPanelModelRepository.findById(id).map(solarPanelModelMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete SolarPanelModel : {}", id);
        solarPanelModelRepository.deleteById(id);
    }
}
