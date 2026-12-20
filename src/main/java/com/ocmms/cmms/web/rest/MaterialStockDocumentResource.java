package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.domain.MaterialStockDocument;
import com.ocmms.cmms.repository.MaterialStockDocumentRepository;
import com.ocmms.cmms.web.rest.errors.BadRequestAlertException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.StreamSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.ocmms.cmms.domain.MaterialStockDocument}.
 */
@RestController
@RequestMapping("/api/material-stock-documents")
@Transactional(rollbackFor = Exception.class)
public class MaterialStockDocumentResource {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialStockDocumentResource.class);

    private static final String ENTITY_NAME = "materialStockDocument";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final MaterialStockDocumentRepository materialStockDocumentRepository;

    public MaterialStockDocumentResource(MaterialStockDocumentRepository materialStockDocumentRepository) {
        this.materialStockDocumentRepository = materialStockDocumentRepository;
    }

    /**
     * {@code POST  /material-stock-documents} : Create a new materialStockDocument.
     *
     * @param materialStockDocument the materialStockDocument to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new materialStockDocument, or with status {@code 400 (Bad Request)} if the materialStockDocument already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MaterialStockDocument> createMaterialStockDocument(
        @Valid @RequestBody MaterialStockDocument materialStockDocument
    ) throws URISyntaxException {
        LOG.debug("REST request to save MaterialStockDocument : {}", materialStockDocument);
        if (materialStockDocument.getId() != null) {
            throw new BadRequestAlertException("A new materialStockDocument cannot already have an ID", ENTITY_NAME, "idexists");
        }
        materialStockDocument = materialStockDocumentRepository.save(materialStockDocument);
        return ResponseEntity.created(new URI("/api/material-stock-documents/" + materialStockDocument.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, materialStockDocument.getId().toString()))
            .body(materialStockDocument);
    }

    /**
     * {@code PUT  /material-stock-documents/:id} : Updates an existing materialStockDocument.
     *
     * @param id the id of the materialStockDocument to save.
     * @param materialStockDocument the materialStockDocument to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated materialStockDocument,
     * or with status {@code 400 (Bad Request)} if the materialStockDocument is not valid,
     * or with status {@code 500 (Internal Server Error)} if the materialStockDocument couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MaterialStockDocument> updateMaterialStockDocument(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody MaterialStockDocument materialStockDocument
    ) throws URISyntaxException {
        LOG.debug("REST request to update MaterialStockDocument : {}, {}", id, materialStockDocument);
        if (materialStockDocument.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, materialStockDocument.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!materialStockDocumentRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        materialStockDocument.setIsPersisted();
        materialStockDocument = materialStockDocumentRepository.save(materialStockDocument);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, materialStockDocument.getId().toString()))
            .body(materialStockDocument);
    }

    /**
     * {@code PATCH  /material-stock-documents/:id} : Partial updates given fields of an existing materialStockDocument, field will ignore if it is null
     *
     * @param id the id of the materialStockDocument to save.
     * @param materialStockDocument the materialStockDocument to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated materialStockDocument,
     * or with status {@code 400 (Bad Request)} if the materialStockDocument is not valid,
     * or with status {@code 404 (Not Found)} if the materialStockDocument is not found,
     * or with status {@code 500 (Internal Server Error)} if the materialStockDocument couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MaterialStockDocument> partialUpdateMaterialStockDocument(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody MaterialStockDocument materialStockDocument
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update MaterialStockDocument : {}, {}", id, materialStockDocument);
        if (materialStockDocument.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, materialStockDocument.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!materialStockDocumentRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MaterialStockDocument> result = materialStockDocumentRepository
            .findById(materialStockDocument.getId())
            .map(existingMaterialStockDocument -> {
                updateIfPresent(existingMaterialStockDocument::setKind, materialStockDocument.getKind());
                updateIfPresent(existingMaterialStockDocument::setStatus, materialStockDocument.getStatus());
                updateIfPresent(existingMaterialStockDocument::setCreatedBy, materialStockDocument.getCreatedBy());
                updateIfPresent(existingMaterialStockDocument::setCreatedDate, materialStockDocument.getCreatedDate());
                updateIfPresent(existingMaterialStockDocument::setLastModifiedBy, materialStockDocument.getLastModifiedBy());
                updateIfPresent(existingMaterialStockDocument::setLastModifiedDate, materialStockDocument.getLastModifiedDate());

                return existingMaterialStockDocument;
            })
            .map(materialStockDocumentRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, materialStockDocument.getId().toString())
        );
    }

    /**
     * {@code GET  /material-stock-documents} : get all the Material Stock Documents.
     *
     * @param filter the filter of the request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Material Stock Documents in body.
     */
    @GetMapping("")
    public List<MaterialStockDocument> getAllMaterialStockDocuments(@RequestParam(name = "filter", required = false) String filter) {
        if ("materialstockdocument-is-null".equals(filter)) {
            LOG.debug("REST request to get all MaterialStockDocuments where materialStockDocument is null");
            return StreamSupport.stream(materialStockDocumentRepository.findAll().spliterator(), false)
                .filter(materialStockDocument -> materialStockDocument.getMaterialStockDocument() == null)
                .toList();
        }
        LOG.debug("REST request to get all MaterialStockDocuments");
        return materialStockDocumentRepository.findAll();
    }

    /**
     * {@code GET  /material-stock-documents/:id} : get the "id" materialStockDocument.
     *
     * @param id the id of the materialStockDocument to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the materialStockDocument, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MaterialStockDocument> getMaterialStockDocument(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MaterialStockDocument : {}", id);
        Optional<MaterialStockDocument> materialStockDocument = materialStockDocumentRepository.findById(id);
        return ResponseUtil.wrapOrNotFound(materialStockDocument);
    }

    /**
     * {@code DELETE  /material-stock-documents/:id} : delete the "id" materialStockDocument.
     *
     * @param id the id of the materialStockDocument to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMaterialStockDocument(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MaterialStockDocument : {}", id);
        materialStockDocumentRepository.deleteById(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }

    private <T> void updateIfPresent(Consumer<T> setter, T value) {
        if (value != null) {
            setter.accept(value);
        }
    }
}
