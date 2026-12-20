package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.DocumentAccess;
import com.ocmms.cmms.repository.DocumentAccessRepository;
import com.ocmms.cmms.service.DocumentAccessService;
import com.ocmms.cmms.service.dto.DocumentAccessDTO;
import com.ocmms.cmms.service.mapper.DocumentAccessMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.DocumentAccess}.
 */
@Service
@Transactional
public class DocumentAccessServiceImpl implements DocumentAccessService {

    private static final Logger LOG = LoggerFactory.getLogger(DocumentAccessServiceImpl.class);

    private final DocumentAccessRepository documentAccessRepository;

    private final DocumentAccessMapper documentAccessMapper;

    public DocumentAccessServiceImpl(DocumentAccessRepository documentAccessRepository, DocumentAccessMapper documentAccessMapper) {
        this.documentAccessRepository = documentAccessRepository;
        this.documentAccessMapper = documentAccessMapper;
    }

    @Override
    public DocumentAccessDTO save(DocumentAccessDTO documentAccessDTO) {
        LOG.debug("Request to save DocumentAccess : {}", documentAccessDTO);
        DocumentAccess documentAccess = documentAccessMapper.toEntity(documentAccessDTO);
        documentAccess = documentAccessRepository.save(documentAccess);
        return documentAccessMapper.toDto(documentAccess);
    }

    @Override
    public DocumentAccessDTO update(DocumentAccessDTO documentAccessDTO) {
        LOG.debug("Request to update DocumentAccess : {}", documentAccessDTO);
        DocumentAccess documentAccess = documentAccessMapper.toEntity(documentAccessDTO);
        documentAccess.setIsPersisted();
        documentAccess = documentAccessRepository.save(documentAccess);
        return documentAccessMapper.toDto(documentAccess);
    }

    @Override
    public Optional<DocumentAccessDTO> partialUpdate(DocumentAccessDTO documentAccessDTO) {
        LOG.debug("Request to partially update DocumentAccess : {}", documentAccessDTO);

        return documentAccessRepository
            .findById(documentAccessDTO.getId())
            .map(existingDocumentAccess -> {
                documentAccessMapper.partialUpdate(existingDocumentAccess, documentAccessDTO);

                return existingDocumentAccess;
            })
            .map(documentAccessRepository::save)
            .map(documentAccessMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<DocumentAccessDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all DocumentAccesses");
        return documentAccessRepository.findAll(pageable).map(documentAccessMapper::toDto);
    }

    public Page<DocumentAccessDTO> findAllWithEagerRelationships(Pageable pageable) {
        return documentAccessRepository.findAllWithEagerRelationships(pageable).map(documentAccessMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DocumentAccessDTO> findOne(Long id) {
        LOG.debug("Request to get DocumentAccess : {}", id);
        return documentAccessRepository.findOneWithEagerRelationships(id).map(documentAccessMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete DocumentAccess : {}", id);
        documentAccessRepository.deleteById(id);
    }
}
