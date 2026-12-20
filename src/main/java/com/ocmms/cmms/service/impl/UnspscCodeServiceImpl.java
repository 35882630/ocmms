package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.UnspscCode;
import com.ocmms.cmms.repository.UnspscCodeRepository;
import com.ocmms.cmms.service.UnspscCodeService;
import com.ocmms.cmms.service.dto.UnspscCodeDTO;
import com.ocmms.cmms.service.mapper.UnspscCodeMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.UnspscCode}.
 */
@Service
@Transactional
public class UnspscCodeServiceImpl implements UnspscCodeService {

    private static final Logger LOG = LoggerFactory.getLogger(UnspscCodeServiceImpl.class);

    private final UnspscCodeRepository unspscCodeRepository;

    private final UnspscCodeMapper unspscCodeMapper;

    public UnspscCodeServiceImpl(UnspscCodeRepository unspscCodeRepository, UnspscCodeMapper unspscCodeMapper) {
        this.unspscCodeRepository = unspscCodeRepository;
        this.unspscCodeMapper = unspscCodeMapper;
    }

    @Override
    public UnspscCodeDTO save(UnspscCodeDTO unspscCodeDTO) {
        LOG.debug("Request to save UnspscCode : {}", unspscCodeDTO);
        UnspscCode unspscCode = unspscCodeMapper.toEntity(unspscCodeDTO);
        unspscCode = unspscCodeRepository.save(unspscCode);
        return unspscCodeMapper.toDto(unspscCode);
    }

    @Override
    public UnspscCodeDTO update(UnspscCodeDTO unspscCodeDTO) {
        LOG.debug("Request to update UnspscCode : {}", unspscCodeDTO);
        UnspscCode unspscCode = unspscCodeMapper.toEntity(unspscCodeDTO);
        unspscCode.setIsPersisted();
        unspscCode = unspscCodeRepository.save(unspscCode);
        return unspscCodeMapper.toDto(unspscCode);
    }

    @Override
    public Optional<UnspscCodeDTO> partialUpdate(UnspscCodeDTO unspscCodeDTO) {
        LOG.debug("Request to partially update UnspscCode : {}", unspscCodeDTO);

        return unspscCodeRepository
            .findById(unspscCodeDTO.getId())
            .map(existingUnspscCode -> {
                unspscCodeMapper.partialUpdate(existingUnspscCode, unspscCodeDTO);

                return existingUnspscCode;
            })
            .map(unspscCodeRepository::save)
            .map(unspscCodeMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<UnspscCodeDTO> findOne(Long id) {
        LOG.debug("Request to get UnspscCode : {}", id);
        return unspscCodeRepository.findById(id).map(unspscCodeMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete UnspscCode : {}", id);
        unspscCodeRepository.deleteById(id);
    }
}
