package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.RfidReaderTerminal;
import com.ocmms.cmms.repository.RfidReaderTerminalRepository;
import com.ocmms.cmms.service.RfidReaderTerminalService;
import com.ocmms.cmms.service.dto.RfidReaderTerminalDTO;
import com.ocmms.cmms.service.mapper.RfidReaderTerminalMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.RfidReaderTerminal}.
 */
@Service
@Transactional
public class RfidReaderTerminalServiceImpl implements RfidReaderTerminalService {

    private static final Logger LOG = LoggerFactory.getLogger(RfidReaderTerminalServiceImpl.class);

    private final RfidReaderTerminalRepository rfidReaderTerminalRepository;

    private final RfidReaderTerminalMapper rfidReaderTerminalMapper;

    public RfidReaderTerminalServiceImpl(
        RfidReaderTerminalRepository rfidReaderTerminalRepository,
        RfidReaderTerminalMapper rfidReaderTerminalMapper
    ) {
        this.rfidReaderTerminalRepository = rfidReaderTerminalRepository;
        this.rfidReaderTerminalMapper = rfidReaderTerminalMapper;
    }

    @Override
    public RfidReaderTerminalDTO save(RfidReaderTerminalDTO rfidReaderTerminalDTO) {
        LOG.debug("Request to save RfidReaderTerminal : {}", rfidReaderTerminalDTO);
        RfidReaderTerminal rfidReaderTerminal = rfidReaderTerminalMapper.toEntity(rfidReaderTerminalDTO);
        rfidReaderTerminal = rfidReaderTerminalRepository.save(rfidReaderTerminal);
        return rfidReaderTerminalMapper.toDto(rfidReaderTerminal);
    }

    @Override
    public RfidReaderTerminalDTO update(RfidReaderTerminalDTO rfidReaderTerminalDTO) {
        LOG.debug("Request to update RfidReaderTerminal : {}", rfidReaderTerminalDTO);
        RfidReaderTerminal rfidReaderTerminal = rfidReaderTerminalMapper.toEntity(rfidReaderTerminalDTO);
        rfidReaderTerminal.setIsPersisted();
        rfidReaderTerminal = rfidReaderTerminalRepository.save(rfidReaderTerminal);
        return rfidReaderTerminalMapper.toDto(rfidReaderTerminal);
    }

    @Override
    public Optional<RfidReaderTerminalDTO> partialUpdate(RfidReaderTerminalDTO rfidReaderTerminalDTO) {
        LOG.debug("Request to partially update RfidReaderTerminal : {}", rfidReaderTerminalDTO);

        return rfidReaderTerminalRepository
            .findById(rfidReaderTerminalDTO.getId())
            .map(existingRfidReaderTerminal -> {
                rfidReaderTerminalMapper.partialUpdate(existingRfidReaderTerminal, rfidReaderTerminalDTO);

                return existingRfidReaderTerminal;
            })
            .map(rfidReaderTerminalRepository::save)
            .map(rfidReaderTerminalMapper::toDto);
    }

    public Page<RfidReaderTerminalDTO> findAllWithEagerRelationships(Pageable pageable) {
        return rfidReaderTerminalRepository.findAllWithEagerRelationships(pageable).map(rfidReaderTerminalMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<RfidReaderTerminalDTO> findOne(Long id) {
        LOG.debug("Request to get RfidReaderTerminal : {}", id);
        return rfidReaderTerminalRepository.findOneWithEagerRelationships(id).map(rfidReaderTerminalMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete RfidReaderTerminal : {}", id);
        rfidReaderTerminalRepository.deleteById(id);
    }
}
