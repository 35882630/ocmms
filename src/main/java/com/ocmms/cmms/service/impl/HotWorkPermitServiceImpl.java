package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.HotWorkPermit;
import com.ocmms.cmms.repository.HotWorkPermitRepository;
import com.ocmms.cmms.service.HotWorkPermitService;
import com.ocmms.cmms.service.dto.HotWorkPermitDTO;
import com.ocmms.cmms.service.mapper.HotWorkPermitMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.HotWorkPermit}.
 */
@Service
@Transactional
public class HotWorkPermitServiceImpl implements HotWorkPermitService {

    private static final Logger LOG = LoggerFactory.getLogger(HotWorkPermitServiceImpl.class);

    private final HotWorkPermitRepository hotWorkPermitRepository;

    private final HotWorkPermitMapper hotWorkPermitMapper;

    public HotWorkPermitServiceImpl(HotWorkPermitRepository hotWorkPermitRepository, HotWorkPermitMapper hotWorkPermitMapper) {
        this.hotWorkPermitRepository = hotWorkPermitRepository;
        this.hotWorkPermitMapper = hotWorkPermitMapper;
    }

    @Override
    public HotWorkPermitDTO save(HotWorkPermitDTO hotWorkPermitDTO) {
        LOG.debug("Request to save HotWorkPermit : {}", hotWorkPermitDTO);
        HotWorkPermit hotWorkPermit = hotWorkPermitMapper.toEntity(hotWorkPermitDTO);
        hotWorkPermit = hotWorkPermitRepository.save(hotWorkPermit);
        return hotWorkPermitMapper.toDto(hotWorkPermit);
    }

    @Override
    public HotWorkPermitDTO update(HotWorkPermitDTO hotWorkPermitDTO) {
        LOG.debug("Request to update HotWorkPermit : {}", hotWorkPermitDTO);
        HotWorkPermit hotWorkPermit = hotWorkPermitMapper.toEntity(hotWorkPermitDTO);
        hotWorkPermit.setIsPersisted();
        hotWorkPermit = hotWorkPermitRepository.save(hotWorkPermit);
        return hotWorkPermitMapper.toDto(hotWorkPermit);
    }

    @Override
    public Optional<HotWorkPermitDTO> partialUpdate(HotWorkPermitDTO hotWorkPermitDTO) {
        LOG.debug("Request to partially update HotWorkPermit : {}", hotWorkPermitDTO);

        return hotWorkPermitRepository
            .findById(hotWorkPermitDTO.getId())
            .map(existingHotWorkPermit -> {
                hotWorkPermitMapper.partialUpdate(existingHotWorkPermit, hotWorkPermitDTO);

                return existingHotWorkPermit;
            })
            .map(hotWorkPermitRepository::save)
            .map(hotWorkPermitMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<HotWorkPermitDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all HotWorkPermits");
        return hotWorkPermitRepository.findAll(pageable).map(hotWorkPermitMapper::toDto);
    }

    public Page<HotWorkPermitDTO> findAllWithEagerRelationships(Pageable pageable) {
        return hotWorkPermitRepository.findAllWithEagerRelationships(pageable).map(hotWorkPermitMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<HotWorkPermitDTO> findOne(Long id) {
        LOG.debug("Request to get HotWorkPermit : {}", id);
        return hotWorkPermitRepository.findOneWithEagerRelationships(id).map(hotWorkPermitMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete HotWorkPermit : {}", id);
        hotWorkPermitRepository.deleteById(id);
    }
}
