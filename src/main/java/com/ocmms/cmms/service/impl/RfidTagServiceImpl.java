package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.RfidTag;
import com.ocmms.cmms.repository.RfidTagRepository;
import com.ocmms.cmms.service.RfidTagService;
import com.ocmms.cmms.service.dto.RfidTagDTO;
import com.ocmms.cmms.service.mapper.RfidTagMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.RfidTag}.
 */
@Service
@Transactional
public class RfidTagServiceImpl implements RfidTagService {

    private static final Logger LOG = LoggerFactory.getLogger(RfidTagServiceImpl.class);

    private final RfidTagRepository rfidTagRepository;

    private final RfidTagMapper rfidTagMapper;

    public RfidTagServiceImpl(RfidTagRepository rfidTagRepository, RfidTagMapper rfidTagMapper) {
        this.rfidTagRepository = rfidTagRepository;
        this.rfidTagMapper = rfidTagMapper;
    }

    @Override
    public RfidTagDTO save(RfidTagDTO rfidTagDTO) {
        LOG.debug("Request to save RfidTag : {}", rfidTagDTO);
        RfidTag rfidTag = rfidTagMapper.toEntity(rfidTagDTO);
        rfidTag = rfidTagRepository.save(rfidTag);
        return rfidTagMapper.toDto(rfidTag);
    }

    @Override
    public RfidTagDTO update(RfidTagDTO rfidTagDTO) {
        LOG.debug("Request to update RfidTag : {}", rfidTagDTO);
        RfidTag rfidTag = rfidTagMapper.toEntity(rfidTagDTO);
        rfidTag.setIsPersisted();
        rfidTag = rfidTagRepository.save(rfidTag);
        return rfidTagMapper.toDto(rfidTag);
    }

    @Override
    public Optional<RfidTagDTO> partialUpdate(RfidTagDTO rfidTagDTO) {
        LOG.debug("Request to partially update RfidTag : {}", rfidTagDTO);

        return rfidTagRepository
            .findById(rfidTagDTO.getId())
            .map(existingRfidTag -> {
                rfidTagMapper.partialUpdate(existingRfidTag, rfidTagDTO);

                return existingRfidTag;
            })
            .map(rfidTagRepository::save)
            .map(rfidTagMapper::toDto);
    }

    public Page<RfidTagDTO> findAllWithEagerRelationships(Pageable pageable) {
        return rfidTagRepository.findAllWithEagerRelationships(pageable).map(rfidTagMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<RfidTagDTO> findOne(Long id) {
        LOG.debug("Request to get RfidTag : {}", id);
        return rfidTagRepository.findOneWithEagerRelationships(id).map(rfidTagMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete RfidTag : {}", id);
        rfidTagRepository.deleteById(id);
    }
}
