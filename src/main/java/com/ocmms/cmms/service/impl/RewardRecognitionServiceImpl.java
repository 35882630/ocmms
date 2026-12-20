package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.RewardRecognition;
import com.ocmms.cmms.repository.RewardRecognitionRepository;
import com.ocmms.cmms.service.RewardRecognitionService;
import com.ocmms.cmms.service.dto.RewardRecognitionDTO;
import com.ocmms.cmms.service.mapper.RewardRecognitionMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.RewardRecognition}.
 */
@Service
@Transactional
public class RewardRecognitionServiceImpl implements RewardRecognitionService {

    private static final Logger LOG = LoggerFactory.getLogger(RewardRecognitionServiceImpl.class);

    private final RewardRecognitionRepository rewardRecognitionRepository;

    private final RewardRecognitionMapper rewardRecognitionMapper;

    public RewardRecognitionServiceImpl(
        RewardRecognitionRepository rewardRecognitionRepository,
        RewardRecognitionMapper rewardRecognitionMapper
    ) {
        this.rewardRecognitionRepository = rewardRecognitionRepository;
        this.rewardRecognitionMapper = rewardRecognitionMapper;
    }

    @Override
    public RewardRecognitionDTO save(RewardRecognitionDTO rewardRecognitionDTO) {
        LOG.debug("Request to save RewardRecognition : {}", rewardRecognitionDTO);
        RewardRecognition rewardRecognition = rewardRecognitionMapper.toEntity(rewardRecognitionDTO);
        rewardRecognition = rewardRecognitionRepository.save(rewardRecognition);
        return rewardRecognitionMapper.toDto(rewardRecognition);
    }

    @Override
    public RewardRecognitionDTO update(RewardRecognitionDTO rewardRecognitionDTO) {
        LOG.debug("Request to update RewardRecognition : {}", rewardRecognitionDTO);
        RewardRecognition rewardRecognition = rewardRecognitionMapper.toEntity(rewardRecognitionDTO);
        rewardRecognition.setIsPersisted();
        rewardRecognition = rewardRecognitionRepository.save(rewardRecognition);
        return rewardRecognitionMapper.toDto(rewardRecognition);
    }

    @Override
    public Optional<RewardRecognitionDTO> partialUpdate(RewardRecognitionDTO rewardRecognitionDTO) {
        LOG.debug("Request to partially update RewardRecognition : {}", rewardRecognitionDTO);

        return rewardRecognitionRepository
            .findById(rewardRecognitionDTO.getId())
            .map(existingRewardRecognition -> {
                rewardRecognitionMapper.partialUpdate(existingRewardRecognition, rewardRecognitionDTO);

                return existingRewardRecognition;
            })
            .map(rewardRecognitionRepository::save)
            .map(rewardRecognitionMapper::toDto);
    }

    public Page<RewardRecognitionDTO> findAllWithEagerRelationships(Pageable pageable) {
        return rewardRecognitionRepository.findAllWithEagerRelationships(pageable).map(rewardRecognitionMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<RewardRecognitionDTO> findOne(Long id) {
        LOG.debug("Request to get RewardRecognition : {}", id);
        return rewardRecognitionRepository.findOneWithEagerRelationships(id).map(rewardRecognitionMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete RewardRecognition : {}", id);
        rewardRecognitionRepository.deleteById(id);
    }
}
