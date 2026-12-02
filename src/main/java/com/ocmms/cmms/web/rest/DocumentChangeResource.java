package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.DocumentChangeRepository;
import com.ocmms.cmms.service.DocumentChangeQueryService;
import com.ocmms.cmms.service.DocumentChangeService;
import com.ocmms.cmms.service.criteria.DocumentChangeCriteria;
import com.ocmms.cmms.service.dto.DocumentChangeDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.DocumentChange}.
 */
@RestController
@RequestMapping("/api/document-changes")
public class DocumentChangeResource {

    private static final Logger LOG = LoggerFactory.getLogger(DocumentChangeResource.class);

    private static final String ENTITY_NAME = "documentChange";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final DocumentChangeService documentChangeService;

    private final DocumentChangeRepository documentChangeRepository;

    private final DocumentChangeQueryService documentChangeQueryService;

    public DocumentChangeResource(
        DocumentChangeService documentChangeService,
        DocumentChangeRepository documentChangeRepository,
        DocumentChangeQueryService documentChangeQueryService
    ) {
        this.documentChangeService = documentChangeService;
        this.documentChangeRepository = documentChangeRepository;
        this.documentChangeQueryService = documentChangeQueryService;
    }

    /**
     * {@code POST  /document-changes} : Create a new documentChange.
     *
     * @param documentChangeDTO the documentChangeDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new documentChangeDTO, or with status {@code 400 (Bad Request)} if the documentChange already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<DocumentChangeDTO> createDocumentChange(@Valid @RequestBody DocumentChangeDTO documentChangeDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save DocumentChange : {}", documentChangeDTO);
        if (documentChangeDTO.getId() != null) {
            throw new BadRequestAlertException("A new documentChange cannot already have an ID", ENTITY_NAME, "idexists");
        }
        documentChangeDTO = documentChangeService.save(documentChangeDTO);
        return ResponseEntity.created(new URI("/api/document-changes/" + documentChangeDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, documentChangeDTO.getId().toString()))
            .body(documentChangeDTO);
    }

    /**
     * {@code PUT  /document-changes/:id} : Updates an existing documentChange.
     *
     * @param id the id of the documentChangeDTO to save.
     * @param documentChangeDTO the documentChangeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated documentChangeDTO,
     * or with status {@code 400 (Bad Request)} if the documentChangeDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the documentChangeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<DocumentChangeDTO> updateDocumentChange(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody DocumentChangeDTO documentChangeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update DocumentChange : {}, {}", id, documentChangeDTO);
        if (documentChangeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, documentChangeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!documentChangeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        documentChangeDTO = documentChangeService.update(documentChangeDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, documentChangeDTO.getId().toString()))
            .body(documentChangeDTO);
    }

    /**
     * {@code PATCH  /document-changes/:id} : Partial updates given fields of an existing documentChange, field will ignore if it is null
     *
     * @param id the id of the documentChangeDTO to save.
     * @param documentChangeDTO the documentChangeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated documentChangeDTO,
     * or with status {@code 400 (Bad Request)} if the documentChangeDTO is not valid,
     * or with status {@code 404 (Not Found)} if the documentChangeDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the documentChangeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<DocumentChangeDTO> partialUpdateDocumentChange(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody DocumentChangeDTO documentChangeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update DocumentChange : {}, {}", id, documentChangeDTO);
        if (documentChangeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, documentChangeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!documentChangeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<DocumentChangeDTO> result = documentChangeService.partialUpdate(documentChangeDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, documentChangeDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /document-changes} : get all the Document Changes.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Document Changes in body.
     */
    @GetMapping("")
    public ResponseEntity<List<DocumentChangeDTO>> getAllDocumentChanges(
        DocumentChangeCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get DocumentChanges by criteria: {}", criteria);

        Page<DocumentChangeDTO> page = documentChangeQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /document-changes/count} : count all the documentChanges.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countDocumentChanges(DocumentChangeCriteria criteria) {
        LOG.debug("REST request to count DocumentChanges by criteria: {}", criteria);
        return ResponseEntity.ok().body(documentChangeQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /document-changes/:id} : get the "id" documentChange.
     *
     * @param id the id of the documentChangeDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the documentChangeDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DocumentChangeDTO> getDocumentChange(@PathVariable("id") Long id) {
        LOG.debug("REST request to get DocumentChange : {}", id);
        Optional<DocumentChangeDTO> documentChangeDTO = documentChangeService.findOne(id);
        return ResponseUtil.wrapOrNotFound(documentChangeDTO);
    }

    /**
     * {@code DELETE  /document-changes/:id} : delete the "id" documentChange.
     *
     * @param id the id of the documentChangeDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDocumentChange(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete DocumentChange : {}", id);
        documentChangeService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
