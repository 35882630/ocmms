package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.ShortMessage;
import com.ocmms.cmms.repository.ShortMessageRepository;
import com.ocmms.cmms.service.ShortMessageService;
import com.ocmms.cmms.service.dto.ShortMessageDTO;
import com.ocmms.cmms.service.mapper.ShortMessageMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ShortMessage}.
 */
@Service
@Transactional
public class ShortMessageServiceImpl implements ShortMessageService {

    private static final Logger LOG = LoggerFactory.getLogger(ShortMessageServiceImpl.class);

    private final ShortMessageRepository shortMessageRepository;

    private final ShortMessageMapper shortMessageMapper;

    public ShortMessageServiceImpl(ShortMessageRepository shortMessageRepository, ShortMessageMapper shortMessageMapper) {
        this.shortMessageRepository = shortMessageRepository;
        this.shortMessageMapper = shortMessageMapper;
    }

    @Override
    public ShortMessageDTO save(ShortMessageDTO shortMessageDTO) {
        LOG.debug("Request to save ShortMessage : {}", shortMessageDTO);
        ShortMessage shortMessage = shortMessageMapper.toEntity(shortMessageDTO);
        shortMessage = shortMessageRepository.save(shortMessage);
        return shortMessageMapper.toDto(shortMessage);
    }

    @Override
    public ShortMessageDTO update(ShortMessageDTO shortMessageDTO) {
        LOG.debug("Request to update ShortMessage : {}", shortMessageDTO);
        ShortMessage shortMessage = shortMessageMapper.toEntity(shortMessageDTO);
        shortMessage.setIsPersisted();
        shortMessage = shortMessageRepository.save(shortMessage);
        return shortMessageMapper.toDto(shortMessage);
    }

    @Override
    public Optional<ShortMessageDTO> partialUpdate(ShortMessageDTO shortMessageDTO) {
        LOG.debug("Request to partially update ShortMessage : {}", shortMessageDTO);

        return shortMessageRepository
            .findById(shortMessageDTO.getId())
            .map(existingShortMessage -> {
                shortMessageMapper.partialUpdate(existingShortMessage, shortMessageDTO);

                return existingShortMessage;
            })
            .map(shortMessageRepository::save)
            .map(shortMessageMapper::toDto);
    }

    public Page<ShortMessageDTO> findAllWithEagerRelationships(Pageable pageable) {
        return shortMessageRepository.findAllWithEagerRelationships(pageable).map(shortMessageMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ShortMessageDTO> findOne(Long id) {
        LOG.debug("Request to get ShortMessage : {}", id);
        return shortMessageRepository.findOneWithEagerRelationships(id).map(shortMessageMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ShortMessage : {}", id);
        shortMessageRepository.deleteById(id);
    }
}
