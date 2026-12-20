package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.ProcessAlarmDefinition;
import com.ocmms.cmms.repository.ProcessAlarmDefinitionRepository;
import com.ocmms.cmms.service.ProcessAlarmDefinitionService;
import com.ocmms.cmms.service.dto.ProcessAlarmDefinitionDTO;
import com.ocmms.cmms.service.mapper.ProcessAlarmDefinitionMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ProcessAlarmDefinition}.
 */
@Service
@Transactional
public class ProcessAlarmDefinitionServiceImpl implements ProcessAlarmDefinitionService {

    private static final Logger LOG = LoggerFactory.getLogger(ProcessAlarmDefinitionServiceImpl.class);

    private final ProcessAlarmDefinitionRepository processAlarmDefinitionRepository;

    private final ProcessAlarmDefinitionMapper processAlarmDefinitionMapper;

    public ProcessAlarmDefinitionServiceImpl(
        ProcessAlarmDefinitionRepository processAlarmDefinitionRepository,
        ProcessAlarmDefinitionMapper processAlarmDefinitionMapper
    ) {
        this.processAlarmDefinitionRepository = processAlarmDefinitionRepository;
        this.processAlarmDefinitionMapper = processAlarmDefinitionMapper;
    }

    @Override
    public ProcessAlarmDefinitionDTO save(ProcessAlarmDefinitionDTO processAlarmDefinitionDTO) {
        LOG.debug("Request to save ProcessAlarmDefinition : {}", processAlarmDefinitionDTO);
        ProcessAlarmDefinition processAlarmDefinition = processAlarmDefinitionMapper.toEntity(processAlarmDefinitionDTO);
        processAlarmDefinition = processAlarmDefinitionRepository.save(processAlarmDefinition);
        return processAlarmDefinitionMapper.toDto(processAlarmDefinition);
    }

    @Override
    public ProcessAlarmDefinitionDTO update(ProcessAlarmDefinitionDTO processAlarmDefinitionDTO) {
        LOG.debug("Request to update ProcessAlarmDefinition : {}", processAlarmDefinitionDTO);
        ProcessAlarmDefinition processAlarmDefinition = processAlarmDefinitionMapper.toEntity(processAlarmDefinitionDTO);
        processAlarmDefinition.setIsPersisted();
        processAlarmDefinition = processAlarmDefinitionRepository.save(processAlarmDefinition);
        return processAlarmDefinitionMapper.toDto(processAlarmDefinition);
    }

    @Override
    public Optional<ProcessAlarmDefinitionDTO> partialUpdate(ProcessAlarmDefinitionDTO processAlarmDefinitionDTO) {
        LOG.debug("Request to partially update ProcessAlarmDefinition : {}", processAlarmDefinitionDTO);

        return processAlarmDefinitionRepository
            .findById(processAlarmDefinitionDTO.getId())
            .map(existingProcessAlarmDefinition -> {
                processAlarmDefinitionMapper.partialUpdate(existingProcessAlarmDefinition, processAlarmDefinitionDTO);

                return existingProcessAlarmDefinition;
            })
            .map(processAlarmDefinitionRepository::save)
            .map(processAlarmDefinitionMapper::toDto);
    }

    public Page<ProcessAlarmDefinitionDTO> findAllWithEagerRelationships(Pageable pageable) {
        return processAlarmDefinitionRepository.findAllWithEagerRelationships(pageable).map(processAlarmDefinitionMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProcessAlarmDefinitionDTO> findOne(Long id) {
        LOG.debug("Request to get ProcessAlarmDefinition : {}", id);
        return processAlarmDefinitionRepository.findOneWithEagerRelationships(id).map(processAlarmDefinitionMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ProcessAlarmDefinition : {}", id);
        processAlarmDefinitionRepository.deleteById(id);
    }
}
