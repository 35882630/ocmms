package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.DocumentChange;
import com.ocmms.cmms.repository.DocumentChangeRepository;
import com.ocmms.cmms.service.DocumentChangeService;
import com.ocmms.cmms.service.dto.DocumentChangeDTO;
import com.ocmms.cmms.service.mapper.DocumentChangeMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.DocumentChange}.
 */
@Service
@Transactional
public class DocumentChangeServiceImpl implements DocumentChangeService {

    private static final Logger LOG = LoggerFactory.getLogger(DocumentChangeServiceImpl.class);

    private final DocumentChangeRepository documentChangeRepository;

    private final DocumentChangeMapper documentChangeMapper;

    public DocumentChangeServiceImpl(DocumentChangeRepository documentChangeRepository, DocumentChangeMapper documentChangeMapper) {
        this.documentChangeRepository = documentChangeRepository;
        this.documentChangeMapper = documentChangeMapper;
    }

    @Override
    public DocumentChangeDTO save(DocumentChangeDTO documentChangeDTO) {
        LOG.debug("Request to save DocumentChange : {}", documentChangeDTO);
        DocumentChange documentChange = documentChangeMapper.toEntity(documentChangeDTO);
        documentChange = documentChangeRepository.save(documentChange);
        return documentChangeMapper.toDto(documentChange);
    }

    @Override
    public DocumentChangeDTO update(DocumentChangeDTO documentChangeDTO) {
        LOG.debug("Request to update DocumentChange : {}", documentChangeDTO);
        DocumentChange documentChange = documentChangeMapper.toEntity(documentChangeDTO);
        documentChange.setIsPersisted();
        documentChange = documentChangeRepository.save(documentChange);
        return documentChangeMapper.toDto(documentChange);
    }

    @Override
    public Optional<DocumentChangeDTO> partialUpdate(DocumentChangeDTO documentChangeDTO) {
        LOG.debug("Request to partially update DocumentChange : {}", documentChangeDTO);

        return documentChangeRepository
            .findById(documentChangeDTO.getId())
            .map(existingDocumentChange -> {
                documentChangeMapper.partialUpdate(existingDocumentChange, documentChangeDTO);

                return existingDocumentChange;
            })
            .map(documentChangeRepository::save)
            .map(documentChangeMapper::toDto);
    }

    public Page<DocumentChangeDTO> findAllWithEagerRelationships(Pageable pageable) {
        return documentChangeRepository.findAllWithEagerRelationships(pageable).map(documentChangeMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DocumentChangeDTO> findOne(Long id) {
        LOG.debug("Request to get DocumentChange : {}", id);
        return documentChangeRepository.findOneWithEagerRelationships(id).map(documentChangeMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete DocumentChange : {}", id);
        documentChangeRepository.deleteById(id);
    }
}
