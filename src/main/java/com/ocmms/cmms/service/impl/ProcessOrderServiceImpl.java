package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.ProcessOrder;
import com.ocmms.cmms.repository.ProcessOrderRepository;
import com.ocmms.cmms.service.ProcessOrderService;
import com.ocmms.cmms.service.dto.ProcessOrderDTO;
import com.ocmms.cmms.service.mapper.ProcessOrderMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ProcessOrder}.
 */
@Service
@Transactional
public class ProcessOrderServiceImpl implements ProcessOrderService {

    private static final Logger LOG = LoggerFactory.getLogger(ProcessOrderServiceImpl.class);

    private final ProcessOrderRepository processOrderRepository;

    private final ProcessOrderMapper processOrderMapper;

    public ProcessOrderServiceImpl(ProcessOrderRepository processOrderRepository, ProcessOrderMapper processOrderMapper) {
        this.processOrderRepository = processOrderRepository;
        this.processOrderMapper = processOrderMapper;
    }

    @Override
    public ProcessOrderDTO save(ProcessOrderDTO processOrderDTO) {
        LOG.debug("Request to save ProcessOrder : {}", processOrderDTO);
        ProcessOrder processOrder = processOrderMapper.toEntity(processOrderDTO);
        processOrder = processOrderRepository.save(processOrder);
        return processOrderMapper.toDto(processOrder);
    }

    @Override
    public ProcessOrderDTO update(ProcessOrderDTO processOrderDTO) {
        LOG.debug("Request to update ProcessOrder : {}", processOrderDTO);
        ProcessOrder processOrder = processOrderMapper.toEntity(processOrderDTO);
        processOrder.setIsPersisted();
        processOrder = processOrderRepository.save(processOrder);
        return processOrderMapper.toDto(processOrder);
    }

    @Override
    public Optional<ProcessOrderDTO> partialUpdate(ProcessOrderDTO processOrderDTO) {
        LOG.debug("Request to partially update ProcessOrder : {}", processOrderDTO);

        return processOrderRepository
            .findById(processOrderDTO.getId())
            .map(existingProcessOrder -> {
                processOrderMapper.partialUpdate(existingProcessOrder, processOrderDTO);

                return existingProcessOrder;
            })
            .map(processOrderRepository::save)
            .map(processOrderMapper::toDto);
    }

    public Page<ProcessOrderDTO> findAllWithEagerRelationships(Pageable pageable) {
        return processOrderRepository.findAllWithEagerRelationships(pageable).map(processOrderMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProcessOrderDTO> findOne(Long id) {
        LOG.debug("Request to get ProcessOrder : {}", id);
        return processOrderRepository.findOneWithEagerRelationships(id).map(processOrderMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ProcessOrder : {}", id);
        processOrderRepository.deleteById(id);
    }
}
