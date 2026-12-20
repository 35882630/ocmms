package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.SolarPowerStation;
import com.ocmms.cmms.repository.SolarPowerStationRepository;
import com.ocmms.cmms.service.SolarPowerStationService;
import com.ocmms.cmms.service.dto.SolarPowerStationDTO;
import com.ocmms.cmms.service.mapper.SolarPowerStationMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.SolarPowerStation}.
 */
@Service
@Transactional
public class SolarPowerStationServiceImpl implements SolarPowerStationService {

    private static final Logger LOG = LoggerFactory.getLogger(SolarPowerStationServiceImpl.class);

    private final SolarPowerStationRepository solarPowerStationRepository;

    private final SolarPowerStationMapper solarPowerStationMapper;

    public SolarPowerStationServiceImpl(
        SolarPowerStationRepository solarPowerStationRepository,
        SolarPowerStationMapper solarPowerStationMapper
    ) {
        this.solarPowerStationRepository = solarPowerStationRepository;
        this.solarPowerStationMapper = solarPowerStationMapper;
    }

    @Override
    public SolarPowerStationDTO save(SolarPowerStationDTO solarPowerStationDTO) {
        LOG.debug("Request to save SolarPowerStation : {}", solarPowerStationDTO);
        SolarPowerStation solarPowerStation = solarPowerStationMapper.toEntity(solarPowerStationDTO);
        solarPowerStation = solarPowerStationRepository.save(solarPowerStation);
        return solarPowerStationMapper.toDto(solarPowerStation);
    }

    @Override
    public SolarPowerStationDTO update(SolarPowerStationDTO solarPowerStationDTO) {
        LOG.debug("Request to update SolarPowerStation : {}", solarPowerStationDTO);
        SolarPowerStation solarPowerStation = solarPowerStationMapper.toEntity(solarPowerStationDTO);
        solarPowerStation.setIsPersisted();
        solarPowerStation = solarPowerStationRepository.save(solarPowerStation);
        return solarPowerStationMapper.toDto(solarPowerStation);
    }

    @Override
    public Optional<SolarPowerStationDTO> partialUpdate(SolarPowerStationDTO solarPowerStationDTO) {
        LOG.debug("Request to partially update SolarPowerStation : {}", solarPowerStationDTO);

        return solarPowerStationRepository
            .findById(solarPowerStationDTO.getId())
            .map(existingSolarPowerStation -> {
                solarPowerStationMapper.partialUpdate(existingSolarPowerStation, solarPowerStationDTO);

                return existingSolarPowerStation;
            })
            .map(solarPowerStationRepository::save)
            .map(solarPowerStationMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SolarPowerStationDTO> findOne(Long id) {
        LOG.debug("Request to get SolarPowerStation : {}", id);
        return solarPowerStationRepository.findById(id).map(solarPowerStationMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete SolarPowerStation : {}", id);
        solarPowerStationRepository.deleteById(id);
    }
}
