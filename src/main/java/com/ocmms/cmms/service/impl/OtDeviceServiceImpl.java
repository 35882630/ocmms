package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.OtDevice;
import com.ocmms.cmms.repository.OtDeviceRepository;
import com.ocmms.cmms.service.OtDeviceService;
import com.ocmms.cmms.service.dto.OtDeviceDTO;
import com.ocmms.cmms.service.mapper.OtDeviceMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.OtDevice}.
 */
@Service
@Transactional
public class OtDeviceServiceImpl implements OtDeviceService {

    private static final Logger LOG = LoggerFactory.getLogger(OtDeviceServiceImpl.class);

    private final OtDeviceRepository otDeviceRepository;

    private final OtDeviceMapper otDeviceMapper;

    public OtDeviceServiceImpl(OtDeviceRepository otDeviceRepository, OtDeviceMapper otDeviceMapper) {
        this.otDeviceRepository = otDeviceRepository;
        this.otDeviceMapper = otDeviceMapper;
    }

    @Override
    public OtDeviceDTO save(OtDeviceDTO otDeviceDTO) {
        LOG.debug("Request to save OtDevice : {}", otDeviceDTO);
        OtDevice otDevice = otDeviceMapper.toEntity(otDeviceDTO);
        otDevice = otDeviceRepository.save(otDevice);
        return otDeviceMapper.toDto(otDevice);
    }

    @Override
    public OtDeviceDTO update(OtDeviceDTO otDeviceDTO) {
        LOG.debug("Request to update OtDevice : {}", otDeviceDTO);
        OtDevice otDevice = otDeviceMapper.toEntity(otDeviceDTO);
        otDevice.setIsPersisted();
        otDevice = otDeviceRepository.save(otDevice);
        return otDeviceMapper.toDto(otDevice);
    }

    @Override
    public Optional<OtDeviceDTO> partialUpdate(OtDeviceDTO otDeviceDTO) {
        LOG.debug("Request to partially update OtDevice : {}", otDeviceDTO);

        return otDeviceRepository
            .findById(otDeviceDTO.getId())
            .map(existingOtDevice -> {
                otDeviceMapper.partialUpdate(existingOtDevice, otDeviceDTO);

                return existingOtDevice;
            })
            .map(otDeviceRepository::save)
            .map(otDeviceMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<OtDeviceDTO> findOne(Long id) {
        LOG.debug("Request to get OtDevice : {}", id);
        return otDeviceRepository.findById(id).map(otDeviceMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete OtDevice : {}", id);
        otDeviceRepository.deleteById(id);
    }
}
