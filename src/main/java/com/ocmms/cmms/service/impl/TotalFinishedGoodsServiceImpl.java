package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.TotalFinishedGoods;
import com.ocmms.cmms.repository.TotalFinishedGoodsRepository;
import com.ocmms.cmms.service.TotalFinishedGoodsService;
import com.ocmms.cmms.service.dto.TotalFinishedGoodsDTO;
import com.ocmms.cmms.service.mapper.TotalFinishedGoodsMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.TotalFinishedGoods}.
 */
@Service
@Transactional
public class TotalFinishedGoodsServiceImpl implements TotalFinishedGoodsService {

    private static final Logger LOG = LoggerFactory.getLogger(TotalFinishedGoodsServiceImpl.class);

    private final TotalFinishedGoodsRepository totalFinishedGoodsRepository;

    private final TotalFinishedGoodsMapper totalFinishedGoodsMapper;

    public TotalFinishedGoodsServiceImpl(
        TotalFinishedGoodsRepository totalFinishedGoodsRepository,
        TotalFinishedGoodsMapper totalFinishedGoodsMapper
    ) {
        this.totalFinishedGoodsRepository = totalFinishedGoodsRepository;
        this.totalFinishedGoodsMapper = totalFinishedGoodsMapper;
    }

    @Override
    public TotalFinishedGoodsDTO save(TotalFinishedGoodsDTO totalFinishedGoodsDTO) {
        LOG.debug("Request to save TotalFinishedGoods : {}", totalFinishedGoodsDTO);
        TotalFinishedGoods totalFinishedGoods = totalFinishedGoodsMapper.toEntity(totalFinishedGoodsDTO);
        totalFinishedGoods = totalFinishedGoodsRepository.save(totalFinishedGoods);
        return totalFinishedGoodsMapper.toDto(totalFinishedGoods);
    }

    @Override
    public TotalFinishedGoodsDTO update(TotalFinishedGoodsDTO totalFinishedGoodsDTO) {
        LOG.debug("Request to update TotalFinishedGoods : {}", totalFinishedGoodsDTO);
        TotalFinishedGoods totalFinishedGoods = totalFinishedGoodsMapper.toEntity(totalFinishedGoodsDTO);
        totalFinishedGoods.setIsPersisted();
        totalFinishedGoods = totalFinishedGoodsRepository.save(totalFinishedGoods);
        return totalFinishedGoodsMapper.toDto(totalFinishedGoods);
    }

    @Override
    public Optional<TotalFinishedGoodsDTO> partialUpdate(TotalFinishedGoodsDTO totalFinishedGoodsDTO) {
        LOG.debug("Request to partially update TotalFinishedGoods : {}", totalFinishedGoodsDTO);

        return totalFinishedGoodsRepository
            .findById(totalFinishedGoodsDTO.getId())
            .map(existingTotalFinishedGoods -> {
                totalFinishedGoodsMapper.partialUpdate(existingTotalFinishedGoods, totalFinishedGoodsDTO);

                return existingTotalFinishedGoods;
            })
            .map(totalFinishedGoodsRepository::save)
            .map(totalFinishedGoodsMapper::toDto);
    }

    public Page<TotalFinishedGoodsDTO> findAllWithEagerRelationships(Pageable pageable) {
        return totalFinishedGoodsRepository.findAllWithEagerRelationships(pageable).map(totalFinishedGoodsMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TotalFinishedGoodsDTO> findOne(Long id) {
        LOG.debug("Request to get TotalFinishedGoods : {}", id);
        return totalFinishedGoodsRepository.findOneWithEagerRelationships(id).map(totalFinishedGoodsMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete TotalFinishedGoods : {}", id);
        totalFinishedGoodsRepository.deleteById(id);
    }
}
