package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.UtilityCostRecord;
import com.ocmms.cmms.repository.UtilityCostRecordRepository;
import com.ocmms.cmms.service.UtilityCostRecordService;
import com.ocmms.cmms.service.dto.UtilityCostRecordDTO;
import com.ocmms.cmms.service.mapper.UtilityCostRecordMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.UtilityCostRecord}.
 */
@Service
@Transactional
public class UtilityCostRecordServiceImpl implements UtilityCostRecordService {

    private static final Logger LOG = LoggerFactory.getLogger(UtilityCostRecordServiceImpl.class);

    private final UtilityCostRecordRepository utilityCostRecordRepository;

    private final UtilityCostRecordMapper utilityCostRecordMapper;

    public UtilityCostRecordServiceImpl(
        UtilityCostRecordRepository utilityCostRecordRepository,
        UtilityCostRecordMapper utilityCostRecordMapper
    ) {
        this.utilityCostRecordRepository = utilityCostRecordRepository;
        this.utilityCostRecordMapper = utilityCostRecordMapper;
    }

    @Override
    public UtilityCostRecordDTO save(UtilityCostRecordDTO utilityCostRecordDTO) {
        LOG.debug("Request to save UtilityCostRecord : {}", utilityCostRecordDTO);
        UtilityCostRecord utilityCostRecord = utilityCostRecordMapper.toEntity(utilityCostRecordDTO);
        utilityCostRecord = utilityCostRecordRepository.save(utilityCostRecord);
        return utilityCostRecordMapper.toDto(utilityCostRecord);
    }

    @Override
    public UtilityCostRecordDTO update(UtilityCostRecordDTO utilityCostRecordDTO) {
        LOG.debug("Request to update UtilityCostRecord : {}", utilityCostRecordDTO);
        UtilityCostRecord utilityCostRecord = utilityCostRecordMapper.toEntity(utilityCostRecordDTO);
        utilityCostRecord.setIsPersisted();
        utilityCostRecord = utilityCostRecordRepository.save(utilityCostRecord);
        return utilityCostRecordMapper.toDto(utilityCostRecord);
    }

    @Override
    public Optional<UtilityCostRecordDTO> partialUpdate(UtilityCostRecordDTO utilityCostRecordDTO) {
        LOG.debug("Request to partially update UtilityCostRecord : {}", utilityCostRecordDTO);

        return utilityCostRecordRepository
            .findById(utilityCostRecordDTO.getId())
            .map(existingUtilityCostRecord -> {
                utilityCostRecordMapper.partialUpdate(existingUtilityCostRecord, utilityCostRecordDTO);

                return existingUtilityCostRecord;
            })
            .map(utilityCostRecordRepository::save)
            .map(utilityCostRecordMapper::toDto);
    }

    public Page<UtilityCostRecordDTO> findAllWithEagerRelationships(Pageable pageable) {
        return utilityCostRecordRepository.findAllWithEagerRelationships(pageable).map(utilityCostRecordMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<UtilityCostRecordDTO> findOne(Long id) {
        LOG.debug("Request to get UtilityCostRecord : {}", id);
        return utilityCostRecordRepository.findOneWithEagerRelationships(id).map(utilityCostRecordMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete UtilityCostRecord : {}", id);
        utilityCostRecordRepository.deleteById(id);
    }
}
