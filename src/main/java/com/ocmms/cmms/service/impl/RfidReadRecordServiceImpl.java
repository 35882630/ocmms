package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.RfidReadRecord;
import com.ocmms.cmms.repository.RfidReadRecordRepository;
import com.ocmms.cmms.service.RfidReadRecordService;
import com.ocmms.cmms.service.dto.RfidReadRecordDTO;
import com.ocmms.cmms.service.mapper.RfidReadRecordMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.RfidReadRecord}.
 */
@Service
@Transactional
public class RfidReadRecordServiceImpl implements RfidReadRecordService {

    private static final Logger LOG = LoggerFactory.getLogger(RfidReadRecordServiceImpl.class);

    private final RfidReadRecordRepository rfidReadRecordRepository;

    private final RfidReadRecordMapper rfidReadRecordMapper;

    public RfidReadRecordServiceImpl(RfidReadRecordRepository rfidReadRecordRepository, RfidReadRecordMapper rfidReadRecordMapper) {
        this.rfidReadRecordRepository = rfidReadRecordRepository;
        this.rfidReadRecordMapper = rfidReadRecordMapper;
    }

    @Override
    public RfidReadRecordDTO save(RfidReadRecordDTO rfidReadRecordDTO) {
        LOG.debug("Request to save RfidReadRecord : {}", rfidReadRecordDTO);
        RfidReadRecord rfidReadRecord = rfidReadRecordMapper.toEntity(rfidReadRecordDTO);
        rfidReadRecord = rfidReadRecordRepository.save(rfidReadRecord);
        return rfidReadRecordMapper.toDto(rfidReadRecord);
    }

    @Override
    public RfidReadRecordDTO update(RfidReadRecordDTO rfidReadRecordDTO) {
        LOG.debug("Request to update RfidReadRecord : {}", rfidReadRecordDTO);
        RfidReadRecord rfidReadRecord = rfidReadRecordMapper.toEntity(rfidReadRecordDTO);
        rfidReadRecord.setIsPersisted();
        rfidReadRecord = rfidReadRecordRepository.save(rfidReadRecord);
        return rfidReadRecordMapper.toDto(rfidReadRecord);
    }

    @Override
    public Optional<RfidReadRecordDTO> partialUpdate(RfidReadRecordDTO rfidReadRecordDTO) {
        LOG.debug("Request to partially update RfidReadRecord : {}", rfidReadRecordDTO);

        return rfidReadRecordRepository
            .findById(rfidReadRecordDTO.getId())
            .map(existingRfidReadRecord -> {
                rfidReadRecordMapper.partialUpdate(existingRfidReadRecord, rfidReadRecordDTO);

                return existingRfidReadRecord;
            })
            .map(rfidReadRecordRepository::save)
            .map(rfidReadRecordMapper::toDto);
    }

    public Page<RfidReadRecordDTO> findAllWithEagerRelationships(Pageable pageable) {
        return rfidReadRecordRepository.findAllWithEagerRelationships(pageable).map(rfidReadRecordMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<RfidReadRecordDTO> findOne(Long id) {
        LOG.debug("Request to get RfidReadRecord : {}", id);
        return rfidReadRecordRepository.findOneWithEagerRelationships(id).map(rfidReadRecordMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete RfidReadRecord : {}", id);
        rfidReadRecordRepository.deleteById(id);
    }
}
