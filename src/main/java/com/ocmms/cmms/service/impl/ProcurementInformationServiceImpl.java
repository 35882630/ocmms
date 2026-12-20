package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.ProcurementInformation;
import com.ocmms.cmms.repository.ProcurementInformationRepository;
import com.ocmms.cmms.service.ProcurementInformationService;
import com.ocmms.cmms.service.dto.ProcurementInformationDTO;
import com.ocmms.cmms.service.mapper.ProcurementInformationMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ProcurementInformation}.
 */
@Service
@Transactional
public class ProcurementInformationServiceImpl implements ProcurementInformationService {

    private static final Logger LOG = LoggerFactory.getLogger(ProcurementInformationServiceImpl.class);

    private final ProcurementInformationRepository procurementInformationRepository;

    private final ProcurementInformationMapper procurementInformationMapper;

    public ProcurementInformationServiceImpl(
        ProcurementInformationRepository procurementInformationRepository,
        ProcurementInformationMapper procurementInformationMapper
    ) {
        this.procurementInformationRepository = procurementInformationRepository;
        this.procurementInformationMapper = procurementInformationMapper;
    }

    @Override
    public ProcurementInformationDTO save(ProcurementInformationDTO procurementInformationDTO) {
        LOG.debug("Request to save ProcurementInformation : {}", procurementInformationDTO);
        ProcurementInformation procurementInformation = procurementInformationMapper.toEntity(procurementInformationDTO);
        procurementInformation = procurementInformationRepository.save(procurementInformation);
        return procurementInformationMapper.toDto(procurementInformation);
    }

    @Override
    public ProcurementInformationDTO update(ProcurementInformationDTO procurementInformationDTO) {
        LOG.debug("Request to update ProcurementInformation : {}", procurementInformationDTO);
        ProcurementInformation procurementInformation = procurementInformationMapper.toEntity(procurementInformationDTO);
        procurementInformation.setIsPersisted();
        procurementInformation = procurementInformationRepository.save(procurementInformation);
        return procurementInformationMapper.toDto(procurementInformation);
    }

    @Override
    public Optional<ProcurementInformationDTO> partialUpdate(ProcurementInformationDTO procurementInformationDTO) {
        LOG.debug("Request to partially update ProcurementInformation : {}", procurementInformationDTO);

        return procurementInformationRepository
            .findById(procurementInformationDTO.getId())
            .map(existingProcurementInformation -> {
                procurementInformationMapper.partialUpdate(existingProcurementInformation, procurementInformationDTO);

                return existingProcurementInformation;
            })
            .map(procurementInformationRepository::save)
            .map(procurementInformationMapper::toDto);
    }

    public Page<ProcurementInformationDTO> findAllWithEagerRelationships(Pageable pageable) {
        return procurementInformationRepository.findAllWithEagerRelationships(pageable).map(procurementInformationMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProcurementInformationDTO> findOne(Long id) {
        LOG.debug("Request to get ProcurementInformation : {}", id);
        return procurementInformationRepository.findOneWithEagerRelationships(id).map(procurementInformationMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ProcurementInformation : {}", id);
        procurementInformationRepository.deleteById(id);
    }
}
