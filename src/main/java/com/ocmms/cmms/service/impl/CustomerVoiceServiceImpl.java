package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.CustomerVoice;
import com.ocmms.cmms.repository.CustomerVoiceRepository;
import com.ocmms.cmms.service.CustomerVoiceService;
import com.ocmms.cmms.service.dto.CustomerVoiceDTO;
import com.ocmms.cmms.service.mapper.CustomerVoiceMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.CustomerVoice}.
 */
@Service
@Transactional
public class CustomerVoiceServiceImpl implements CustomerVoiceService {

    private static final Logger LOG = LoggerFactory.getLogger(CustomerVoiceServiceImpl.class);

    private final CustomerVoiceRepository customerVoiceRepository;

    private final CustomerVoiceMapper customerVoiceMapper;

    public CustomerVoiceServiceImpl(CustomerVoiceRepository customerVoiceRepository, CustomerVoiceMapper customerVoiceMapper) {
        this.customerVoiceRepository = customerVoiceRepository;
        this.customerVoiceMapper = customerVoiceMapper;
    }

    @Override
    public CustomerVoiceDTO save(CustomerVoiceDTO customerVoiceDTO) {
        LOG.debug("Request to save CustomerVoice : {}", customerVoiceDTO);
        CustomerVoice customerVoice = customerVoiceMapper.toEntity(customerVoiceDTO);
        customerVoice = customerVoiceRepository.save(customerVoice);
        return customerVoiceMapper.toDto(customerVoice);
    }

    @Override
    public CustomerVoiceDTO update(CustomerVoiceDTO customerVoiceDTO) {
        LOG.debug("Request to update CustomerVoice : {}", customerVoiceDTO);
        CustomerVoice customerVoice = customerVoiceMapper.toEntity(customerVoiceDTO);
        customerVoice.setIsPersisted();
        customerVoice = customerVoiceRepository.save(customerVoice);
        return customerVoiceMapper.toDto(customerVoice);
    }

    @Override
    public Optional<CustomerVoiceDTO> partialUpdate(CustomerVoiceDTO customerVoiceDTO) {
        LOG.debug("Request to partially update CustomerVoice : {}", customerVoiceDTO);

        return customerVoiceRepository
            .findById(customerVoiceDTO.getId())
            .map(existingCustomerVoice -> {
                customerVoiceMapper.partialUpdate(existingCustomerVoice, customerVoiceDTO);

                return existingCustomerVoice;
            })
            .map(customerVoiceRepository::save)
            .map(customerVoiceMapper::toDto);
    }

    public Page<CustomerVoiceDTO> findAllWithEagerRelationships(Pageable pageable) {
        return customerVoiceRepository.findAllWithEagerRelationships(pageable).map(customerVoiceMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CustomerVoiceDTO> findOne(Long id) {
        LOG.debug("Request to get CustomerVoice : {}", id);
        return customerVoiceRepository.findOneWithEagerRelationships(id).map(customerVoiceMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete CustomerVoice : {}", id);
        customerVoiceRepository.deleteById(id);
    }
}
