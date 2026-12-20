package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.LotoPotentialHazardous;
import com.ocmms.cmms.repository.LotoPotentialHazardousRepository;
import com.ocmms.cmms.service.LotoPotentialHazardousService;
import com.ocmms.cmms.service.dto.LotoPotentialHazardousDTO;
import com.ocmms.cmms.service.mapper.LotoPotentialHazardousMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.LotoPotentialHazardous}.
 */
@Service
@Transactional
public class LotoPotentialHazardousServiceImpl implements LotoPotentialHazardousService {

    private static final Logger LOG = LoggerFactory.getLogger(LotoPotentialHazardousServiceImpl.class);

    private final LotoPotentialHazardousRepository lotoPotentialHazardousRepository;

    private final LotoPotentialHazardousMapper lotoPotentialHazardousMapper;

    public LotoPotentialHazardousServiceImpl(
        LotoPotentialHazardousRepository lotoPotentialHazardousRepository,
        LotoPotentialHazardousMapper lotoPotentialHazardousMapper
    ) {
        this.lotoPotentialHazardousRepository = lotoPotentialHazardousRepository;
        this.lotoPotentialHazardousMapper = lotoPotentialHazardousMapper;
    }

    @Override
    public LotoPotentialHazardousDTO save(LotoPotentialHazardousDTO lotoPotentialHazardousDTO) {
        LOG.debug("Request to save LotoPotentialHazardous : {}", lotoPotentialHazardousDTO);
        LotoPotentialHazardous lotoPotentialHazardous = lotoPotentialHazardousMapper.toEntity(lotoPotentialHazardousDTO);
        lotoPotentialHazardous = lotoPotentialHazardousRepository.save(lotoPotentialHazardous);
        return lotoPotentialHazardousMapper.toDto(lotoPotentialHazardous);
    }

    @Override
    public LotoPotentialHazardousDTO update(LotoPotentialHazardousDTO lotoPotentialHazardousDTO) {
        LOG.debug("Request to update LotoPotentialHazardous : {}", lotoPotentialHazardousDTO);
        LotoPotentialHazardous lotoPotentialHazardous = lotoPotentialHazardousMapper.toEntity(lotoPotentialHazardousDTO);
        lotoPotentialHazardous.setIsPersisted();
        lotoPotentialHazardous = lotoPotentialHazardousRepository.save(lotoPotentialHazardous);
        return lotoPotentialHazardousMapper.toDto(lotoPotentialHazardous);
    }

    @Override
    public Optional<LotoPotentialHazardousDTO> partialUpdate(LotoPotentialHazardousDTO lotoPotentialHazardousDTO) {
        LOG.debug("Request to partially update LotoPotentialHazardous : {}", lotoPotentialHazardousDTO);

        return lotoPotentialHazardousRepository
            .findById(lotoPotentialHazardousDTO.getId())
            .map(existingLotoPotentialHazardous -> {
                lotoPotentialHazardousMapper.partialUpdate(existingLotoPotentialHazardous, lotoPotentialHazardousDTO);

                return existingLotoPotentialHazardous;
            })
            .map(lotoPotentialHazardousRepository::save)
            .map(lotoPotentialHazardousMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<LotoPotentialHazardousDTO> findOne(Long id) {
        LOG.debug("Request to get LotoPotentialHazardous : {}", id);
        return lotoPotentialHazardousRepository.findById(id).map(lotoPotentialHazardousMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete LotoPotentialHazardous : {}", id);
        lotoPotentialHazardousRepository.deleteById(id);
    }
}
