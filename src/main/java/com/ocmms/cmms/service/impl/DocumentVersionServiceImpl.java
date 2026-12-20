package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.DocumentVersion;
import com.ocmms.cmms.repository.DocumentVersionRepository;
import com.ocmms.cmms.service.DocumentVersionService;
import com.ocmms.cmms.service.dto.DocumentVersionDTO;
import com.ocmms.cmms.service.mapper.DocumentVersionMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.DocumentVersion}.
 */
@Service
@Transactional
public class DocumentVersionServiceImpl implements DocumentVersionService {

    private static final Logger LOG = LoggerFactory.getLogger(DocumentVersionServiceImpl.class);

    private final DocumentVersionRepository documentVersionRepository;

    private final DocumentVersionMapper documentVersionMapper;

    public DocumentVersionServiceImpl(DocumentVersionRepository documentVersionRepository, DocumentVersionMapper documentVersionMapper) {
        this.documentVersionRepository = documentVersionRepository;
        this.documentVersionMapper = documentVersionMapper;
    }

    @Override
    public DocumentVersionDTO save(DocumentVersionDTO documentVersionDTO) {
        LOG.debug("Request to save DocumentVersion : {}", documentVersionDTO);
        DocumentVersion documentVersion = documentVersionMapper.toEntity(documentVersionDTO);
        documentVersion = documentVersionRepository.save(documentVersion);
        return documentVersionMapper.toDto(documentVersion);
    }

    @Override
    public DocumentVersionDTO update(DocumentVersionDTO documentVersionDTO) {
        LOG.debug("Request to update DocumentVersion : {}", documentVersionDTO);
        DocumentVersion documentVersion = documentVersionMapper.toEntity(documentVersionDTO);
        documentVersion.setIsPersisted();
        documentVersion = documentVersionRepository.save(documentVersion);
        return documentVersionMapper.toDto(documentVersion);
    }

    @Override
    public Optional<DocumentVersionDTO> partialUpdate(DocumentVersionDTO documentVersionDTO) {
        LOG.debug("Request to partially update DocumentVersion : {}", documentVersionDTO);

        return documentVersionRepository
            .findById(documentVersionDTO.getId())
            .map(existingDocumentVersion -> {
                documentVersionMapper.partialUpdate(existingDocumentVersion, documentVersionDTO);

                return existingDocumentVersion;
            })
            .map(documentVersionRepository::save)
            .map(documentVersionMapper::toDto);
    }

    public Page<DocumentVersionDTO> findAllWithEagerRelationships(Pageable pageable) {
        return documentVersionRepository.findAllWithEagerRelationships(pageable).map(documentVersionMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DocumentVersionDTO> findOne(Long id) {
        LOG.debug("Request to get DocumentVersion : {}", id);
        return documentVersionRepository.findOneWithEagerRelationships(id).map(documentVersionMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete DocumentVersion : {}", id);
        documentVersionRepository.deleteById(id);
    }
}
