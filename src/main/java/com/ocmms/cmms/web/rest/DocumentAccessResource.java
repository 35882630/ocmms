package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.DocumentAccessRepository;
import com.ocmms.cmms.service.DocumentAccessService;
import com.ocmms.cmms.service.dto.DocumentAccessDTO;
import com.ocmms.cmms.web.rest.errors.BadRequestAlertException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.ocmms.cmms.domain.DocumentAccess}.
 */
@RestController
@RequestMapping("/api/document-accesses")
public class DocumentAccessResource {

    private static final Logger LOG = LoggerFactory.getLogger(DocumentAccessResource.class);

    private static final String ENTITY_NAME = "documentAccess";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final DocumentAccessService documentAccessService;

    private final DocumentAccessRepository documentAccessRepository;

    public DocumentAccessResource(DocumentAccessService documentAccessService, DocumentAccessRepository documentAccessRepository) {
        this.documentAccessService = documentAccessService;
        this.documentAccessRepository = documentAccessRepository;
    }

    /**
     * {@code POST  /document-accesses} : Create a new documentAccess.
     *
     * @param documentAccessDTO the documentAccessDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new documentAccessDTO, or with status {@code 400 (Bad Request)} if the documentAccess already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<DocumentAccessDTO> createDocumentAccess(@Valid @RequestBody DocumentAccessDTO documentAccessDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save DocumentAccess : {}", documentAccessDTO);
        if (documentAccessDTO.getId() != null) {
            throw new BadRequestAlertException("A new documentAccess cannot already have an ID", ENTITY_NAME, "idexists");
        }
        documentAccessDTO = documentAccessService.save(documentAccessDTO);
        return ResponseEntity.created(new URI("/api/document-accesses/" + documentAccessDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, documentAccessDTO.getId().toString()))
            .body(documentAccessDTO);
    }

    /**
     * {@code PUT  /document-accesses/:id} : Updates an existing documentAccess.
     *
     * @param id the id of the documentAccessDTO to save.
     * @param documentAccessDTO the documentAccessDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated documentAccessDTO,
     * or with status {@code 400 (Bad Request)} if the documentAccessDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the documentAccessDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<DocumentAccessDTO> updateDocumentAccess(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody DocumentAccessDTO documentAccessDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update DocumentAccess : {}, {}", id, documentAccessDTO);
        if (documentAccessDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, documentAccessDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!documentAccessRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        documentAccessDTO = documentAccessService.update(documentAccessDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, documentAccessDTO.getId().toString()))
            .body(documentAccessDTO);
    }

    /**
     * {@code PATCH  /document-accesses/:id} : Partial updates given fields of an existing documentAccess, field will ignore if it is null
     *
     * @param id the id of the documentAccessDTO to save.
     * @param documentAccessDTO the documentAccessDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated documentAccessDTO,
     * or with status {@code 400 (Bad Request)} if the documentAccessDTO is not valid,
     * or with status {@code 404 (Not Found)} if the documentAccessDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the documentAccessDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<DocumentAccessDTO> partialUpdateDocumentAccess(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody DocumentAccessDTO documentAccessDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update DocumentAccess : {}, {}", id, documentAccessDTO);
        if (documentAccessDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, documentAccessDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!documentAccessRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<DocumentAccessDTO> result = documentAccessService.partialUpdate(documentAccessDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, documentAccessDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /document-accesses} : get all the Document Accesses.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Document Accesses in body.
     */
    @GetMapping("")
    public ResponseEntity<List<DocumentAccessDTO>> getAllDocumentAccesses(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get a page of DocumentAccesses");
        Page<DocumentAccessDTO> page;
        if (eagerload) {
            page = documentAccessService.findAllWithEagerRelationships(pageable);
        } else {
            page = documentAccessService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /document-accesses/:id} : get the "id" documentAccess.
     *
     * @param id the id of the documentAccessDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the documentAccessDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DocumentAccessDTO> getDocumentAccess(@PathVariable("id") Long id) {
        LOG.debug("REST request to get DocumentAccess : {}", id);
        Optional<DocumentAccessDTO> documentAccessDTO = documentAccessService.findOne(id);
        return ResponseUtil.wrapOrNotFound(documentAccessDTO);
    }

    /**
     * {@code DELETE  /document-accesses/:id} : delete the "id" documentAccess.
     *
     * @param id the id of the documentAccessDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDocumentAccess(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete DocumentAccess : {}", id);
        documentAccessService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
