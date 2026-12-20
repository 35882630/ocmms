package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.LotoLabelInformation;
import com.ocmms.cmms.repository.LotoLabelInformationRepository;
import com.ocmms.cmms.service.LotoLabelInformationService;
import com.ocmms.cmms.service.dto.LotoLabelInformationDTO;
import com.ocmms.cmms.service.mapper.LotoLabelInformationMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.LotoLabelInformation}.
 */
@Service
@Transactional
public class LotoLabelInformationServiceImpl implements LotoLabelInformationService {

    private static final Logger LOG = LoggerFactory.getLogger(LotoLabelInformationServiceImpl.class);

    private final LotoLabelInformationRepository lotoLabelInformationRepository;

    private final LotoLabelInformationMapper lotoLabelInformationMapper;

    public LotoLabelInformationServiceImpl(
        LotoLabelInformationRepository lotoLabelInformationRepository,
        LotoLabelInformationMapper lotoLabelInformationMapper
    ) {
        this.lotoLabelInformationRepository = lotoLabelInformationRepository;
        this.lotoLabelInformationMapper = lotoLabelInformationMapper;
    }

    @Override
    public LotoLabelInformationDTO save(LotoLabelInformationDTO lotoLabelInformationDTO) {
        LOG.debug("Request to save LotoLabelInformation : {}", lotoLabelInformationDTO);
        LotoLabelInformation lotoLabelInformation = lotoLabelInformationMapper.toEntity(lotoLabelInformationDTO);
        lotoLabelInformation = lotoLabelInformationRepository.save(lotoLabelInformation);
        return lotoLabelInformationMapper.toDto(lotoLabelInformation);
    }

    @Override
    public LotoLabelInformationDTO update(LotoLabelInformationDTO lotoLabelInformationDTO) {
        LOG.debug("Request to update LotoLabelInformation : {}", lotoLabelInformationDTO);
        LotoLabelInformation lotoLabelInformation = lotoLabelInformationMapper.toEntity(lotoLabelInformationDTO);
        lotoLabelInformation.setIsPersisted();
        lotoLabelInformation = lotoLabelInformationRepository.save(lotoLabelInformation);
        return lotoLabelInformationMapper.toDto(lotoLabelInformation);
    }

    @Override
    public Optional<LotoLabelInformationDTO> partialUpdate(LotoLabelInformationDTO lotoLabelInformationDTO) {
        LOG.debug("Request to partially update LotoLabelInformation : {}", lotoLabelInformationDTO);

        return lotoLabelInformationRepository
            .findById(lotoLabelInformationDTO.getId())
            .map(existingLotoLabelInformation -> {
                lotoLabelInformationMapper.partialUpdate(existingLotoLabelInformation, lotoLabelInformationDTO);

                return existingLotoLabelInformation;
            })
            .map(lotoLabelInformationRepository::save)
            .map(lotoLabelInformationMapper::toDto);
    }

    public Page<LotoLabelInformationDTO> findAllWithEagerRelationships(Pageable pageable) {
        return lotoLabelInformationRepository.findAllWithEagerRelationships(pageable).map(lotoLabelInformationMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<LotoLabelInformationDTO> findOne(Long id) {
        LOG.debug("Request to get LotoLabelInformation : {}", id);
        return lotoLabelInformationRepository.findOneWithEagerRelationships(id).map(lotoLabelInformationMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete LotoLabelInformation : {}", id);
        lotoLabelInformationRepository.deleteById(id);
    }
}
