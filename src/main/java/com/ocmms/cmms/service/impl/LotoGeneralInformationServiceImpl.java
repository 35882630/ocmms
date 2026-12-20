package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.LotoGeneralInformation;
import com.ocmms.cmms.repository.LotoGeneralInformationRepository;
import com.ocmms.cmms.service.LotoGeneralInformationService;
import com.ocmms.cmms.service.dto.LotoGeneralInformationDTO;
import com.ocmms.cmms.service.mapper.LotoGeneralInformationMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.LotoGeneralInformation}.
 */
@Service
@Transactional
public class LotoGeneralInformationServiceImpl implements LotoGeneralInformationService {

    private static final Logger LOG = LoggerFactory.getLogger(LotoGeneralInformationServiceImpl.class);

    private final LotoGeneralInformationRepository lotoGeneralInformationRepository;

    private final LotoGeneralInformationMapper lotoGeneralInformationMapper;

    public LotoGeneralInformationServiceImpl(
        LotoGeneralInformationRepository lotoGeneralInformationRepository,
        LotoGeneralInformationMapper lotoGeneralInformationMapper
    ) {
        this.lotoGeneralInformationRepository = lotoGeneralInformationRepository;
        this.lotoGeneralInformationMapper = lotoGeneralInformationMapper;
    }

    @Override
    public LotoGeneralInformationDTO save(LotoGeneralInformationDTO lotoGeneralInformationDTO) {
        LOG.debug("Request to save LotoGeneralInformation : {}", lotoGeneralInformationDTO);
        LotoGeneralInformation lotoGeneralInformation = lotoGeneralInformationMapper.toEntity(lotoGeneralInformationDTO);
        lotoGeneralInformation = lotoGeneralInformationRepository.save(lotoGeneralInformation);
        return lotoGeneralInformationMapper.toDto(lotoGeneralInformation);
    }

    @Override
    public LotoGeneralInformationDTO update(LotoGeneralInformationDTO lotoGeneralInformationDTO) {
        LOG.debug("Request to update LotoGeneralInformation : {}", lotoGeneralInformationDTO);
        LotoGeneralInformation lotoGeneralInformation = lotoGeneralInformationMapper.toEntity(lotoGeneralInformationDTO);
        lotoGeneralInformation.setIsPersisted();
        lotoGeneralInformation = lotoGeneralInformationRepository.save(lotoGeneralInformation);
        return lotoGeneralInformationMapper.toDto(lotoGeneralInformation);
    }

    @Override
    public Optional<LotoGeneralInformationDTO> partialUpdate(LotoGeneralInformationDTO lotoGeneralInformationDTO) {
        LOG.debug("Request to partially update LotoGeneralInformation : {}", lotoGeneralInformationDTO);

        return lotoGeneralInformationRepository
            .findById(lotoGeneralInformationDTO.getId())
            .map(existingLotoGeneralInformation -> {
                lotoGeneralInformationMapper.partialUpdate(existingLotoGeneralInformation, lotoGeneralInformationDTO);

                return existingLotoGeneralInformation;
            })
            .map(lotoGeneralInformationRepository::save)
            .map(lotoGeneralInformationMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<LotoGeneralInformationDTO> findOne(Long id) {
        LOG.debug("Request to get LotoGeneralInformation : {}", id);
        return lotoGeneralInformationRepository.findById(id).map(lotoGeneralInformationMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete LotoGeneralInformation : {}", id);
        lotoGeneralInformationRepository.deleteById(id);
    }
}
