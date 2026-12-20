package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.LotoHazardousPoint;
import com.ocmms.cmms.repository.LotoHazardousPointRepository;
import com.ocmms.cmms.service.LotoHazardousPointService;
import com.ocmms.cmms.service.dto.LotoHazardousPointDTO;
import com.ocmms.cmms.service.mapper.LotoHazardousPointMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.LotoHazardousPoint}.
 */
@Service
@Transactional
public class LotoHazardousPointServiceImpl implements LotoHazardousPointService {

    private static final Logger LOG = LoggerFactory.getLogger(LotoHazardousPointServiceImpl.class);

    private final LotoHazardousPointRepository lotoHazardousPointRepository;

    private final LotoHazardousPointMapper lotoHazardousPointMapper;

    public LotoHazardousPointServiceImpl(
        LotoHazardousPointRepository lotoHazardousPointRepository,
        LotoHazardousPointMapper lotoHazardousPointMapper
    ) {
        this.lotoHazardousPointRepository = lotoHazardousPointRepository;
        this.lotoHazardousPointMapper = lotoHazardousPointMapper;
    }

    @Override
    public LotoHazardousPointDTO save(LotoHazardousPointDTO lotoHazardousPointDTO) {
        LOG.debug("Request to save LotoHazardousPoint : {}", lotoHazardousPointDTO);
        LotoHazardousPoint lotoHazardousPoint = lotoHazardousPointMapper.toEntity(lotoHazardousPointDTO);
        lotoHazardousPoint = lotoHazardousPointRepository.save(lotoHazardousPoint);
        return lotoHazardousPointMapper.toDto(lotoHazardousPoint);
    }

    @Override
    public LotoHazardousPointDTO update(LotoHazardousPointDTO lotoHazardousPointDTO) {
        LOG.debug("Request to update LotoHazardousPoint : {}", lotoHazardousPointDTO);
        LotoHazardousPoint lotoHazardousPoint = lotoHazardousPointMapper.toEntity(lotoHazardousPointDTO);
        lotoHazardousPoint.setIsPersisted();
        lotoHazardousPoint = lotoHazardousPointRepository.save(lotoHazardousPoint);
        return lotoHazardousPointMapper.toDto(lotoHazardousPoint);
    }

    @Override
    public Optional<LotoHazardousPointDTO> partialUpdate(LotoHazardousPointDTO lotoHazardousPointDTO) {
        LOG.debug("Request to partially update LotoHazardousPoint : {}", lotoHazardousPointDTO);

        return lotoHazardousPointRepository
            .findById(lotoHazardousPointDTO.getId())
            .map(existingLotoHazardousPoint -> {
                lotoHazardousPointMapper.partialUpdate(existingLotoHazardousPoint, lotoHazardousPointDTO);

                return existingLotoHazardousPoint;
            })
            .map(lotoHazardousPointRepository::save)
            .map(lotoHazardousPointMapper::toDto);
    }

    public Page<LotoHazardousPointDTO> findAllWithEagerRelationships(Pageable pageable) {
        return lotoHazardousPointRepository.findAllWithEagerRelationships(pageable).map(lotoHazardousPointMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<LotoHazardousPointDTO> findOne(Long id) {
        LOG.debug("Request to get LotoHazardousPoint : {}", id);
        return lotoHazardousPointRepository.findOneWithEagerRelationships(id).map(lotoHazardousPointMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete LotoHazardousPoint : {}", id);
        lotoHazardousPointRepository.deleteById(id);
    }
}
