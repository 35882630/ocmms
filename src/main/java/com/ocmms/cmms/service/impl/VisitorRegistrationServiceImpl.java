package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.VisitorRegistration;
import com.ocmms.cmms.repository.VisitorRegistrationRepository;
import com.ocmms.cmms.service.VisitorRegistrationService;
import com.ocmms.cmms.service.dto.VisitorRegistrationDTO;
import com.ocmms.cmms.service.mapper.VisitorRegistrationMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.VisitorRegistration}.
 */
@Service
@Transactional
public class VisitorRegistrationServiceImpl implements VisitorRegistrationService {

    private static final Logger LOG = LoggerFactory.getLogger(VisitorRegistrationServiceImpl.class);

    private final VisitorRegistrationRepository visitorRegistrationRepository;

    private final VisitorRegistrationMapper visitorRegistrationMapper;

    public VisitorRegistrationServiceImpl(
        VisitorRegistrationRepository visitorRegistrationRepository,
        VisitorRegistrationMapper visitorRegistrationMapper
    ) {
        this.visitorRegistrationRepository = visitorRegistrationRepository;
        this.visitorRegistrationMapper = visitorRegistrationMapper;
    }

    @Override
    public VisitorRegistrationDTO save(VisitorRegistrationDTO visitorRegistrationDTO) {
        LOG.debug("Request to save VisitorRegistration : {}", visitorRegistrationDTO);
        VisitorRegistration visitorRegistration = visitorRegistrationMapper.toEntity(visitorRegistrationDTO);
        visitorRegistration = visitorRegistrationRepository.save(visitorRegistration);
        return visitorRegistrationMapper.toDto(visitorRegistration);
    }

    @Override
    public VisitorRegistrationDTO update(VisitorRegistrationDTO visitorRegistrationDTO) {
        LOG.debug("Request to update VisitorRegistration : {}", visitorRegistrationDTO);
        VisitorRegistration visitorRegistration = visitorRegistrationMapper.toEntity(visitorRegistrationDTO);
        visitorRegistration.setIsPersisted();
        visitorRegistration = visitorRegistrationRepository.save(visitorRegistration);
        return visitorRegistrationMapper.toDto(visitorRegistration);
    }

    @Override
    public Optional<VisitorRegistrationDTO> partialUpdate(VisitorRegistrationDTO visitorRegistrationDTO) {
        LOG.debug("Request to partially update VisitorRegistration : {}", visitorRegistrationDTO);

        return visitorRegistrationRepository
            .findById(visitorRegistrationDTO.getId())
            .map(existingVisitorRegistration -> {
                visitorRegistrationMapper.partialUpdate(existingVisitorRegistration, visitorRegistrationDTO);

                return existingVisitorRegistration;
            })
            .map(visitorRegistrationRepository::save)
            .map(visitorRegistrationMapper::toDto);
    }

    public Page<VisitorRegistrationDTO> findAllWithEagerRelationships(Pageable pageable) {
        return visitorRegistrationRepository.findAllWithEagerRelationships(pageable).map(visitorRegistrationMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<VisitorRegistrationDTO> findOne(Long id) {
        LOG.debug("Request to get VisitorRegistration : {}", id);
        return visitorRegistrationRepository.findOneWithEagerRelationships(id).map(visitorRegistrationMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete VisitorRegistration : {}", id);
        visitorRegistrationRepository.deleteById(id);
    }
}
