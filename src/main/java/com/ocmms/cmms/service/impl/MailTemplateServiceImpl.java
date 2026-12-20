package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.MailTemplate;
import com.ocmms.cmms.repository.MailTemplateRepository;
import com.ocmms.cmms.service.MailTemplateService;
import com.ocmms.cmms.service.dto.MailTemplateDTO;
import com.ocmms.cmms.service.mapper.MailTemplateMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.MailTemplate}.
 */
@Service
@Transactional
public class MailTemplateServiceImpl implements MailTemplateService {

    private static final Logger LOG = LoggerFactory.getLogger(MailTemplateServiceImpl.class);

    private final MailTemplateRepository mailTemplateRepository;

    private final MailTemplateMapper mailTemplateMapper;

    public MailTemplateServiceImpl(MailTemplateRepository mailTemplateRepository, MailTemplateMapper mailTemplateMapper) {
        this.mailTemplateRepository = mailTemplateRepository;
        this.mailTemplateMapper = mailTemplateMapper;
    }

    @Override
    public MailTemplateDTO save(MailTemplateDTO mailTemplateDTO) {
        LOG.debug("Request to save MailTemplate : {}", mailTemplateDTO);
        MailTemplate mailTemplate = mailTemplateMapper.toEntity(mailTemplateDTO);
        mailTemplate = mailTemplateRepository.save(mailTemplate);
        return mailTemplateMapper.toDto(mailTemplate);
    }

    @Override
    public MailTemplateDTO update(MailTemplateDTO mailTemplateDTO) {
        LOG.debug("Request to update MailTemplate : {}", mailTemplateDTO);
        MailTemplate mailTemplate = mailTemplateMapper.toEntity(mailTemplateDTO);
        mailTemplate.setIsPersisted();
        mailTemplate = mailTemplateRepository.save(mailTemplate);
        return mailTemplateMapper.toDto(mailTemplate);
    }

    @Override
    public Optional<MailTemplateDTO> partialUpdate(MailTemplateDTO mailTemplateDTO) {
        LOG.debug("Request to partially update MailTemplate : {}", mailTemplateDTO);

        return mailTemplateRepository
            .findById(mailTemplateDTO.getId())
            .map(existingMailTemplate -> {
                mailTemplateMapper.partialUpdate(existingMailTemplate, mailTemplateDTO);

                return existingMailTemplate;
            })
            .map(mailTemplateRepository::save)
            .map(mailTemplateMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MailTemplateDTO> findOne(Long id) {
        LOG.debug("Request to get MailTemplate : {}", id);
        return mailTemplateRepository.findById(id).map(mailTemplateMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete MailTemplate : {}", id);
        mailTemplateRepository.deleteById(id);
    }
}
