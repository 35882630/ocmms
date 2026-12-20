package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.domain.MaterialStockLine;
import com.ocmms.cmms.repository.MaterialStockLineRepository;
import com.ocmms.cmms.web.rest.errors.BadRequestAlertException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.ocmms.cmms.domain.MaterialStockLine}.
 */
@RestController
@RequestMapping("/api/material-stock-lines")
@Transactional(rollbackFor = Exception.class)
public class MaterialStockLineResource {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialStockLineResource.class);

    private static final String ENTITY_NAME = "materialStockLine";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final MaterialStockLineRepository materialStockLineRepository;

    public MaterialStockLineResource(MaterialStockLineRepository materialStockLineRepository) {
        this.materialStockLineRepository = materialStockLineRepository;
    }

    /**
     * {@code POST  /material-stock-lines} : Create a new materialStockLine.
     *
     * @param materialStockLine the materialStockLine to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new materialStockLine, or with status {@code 400 (Bad Request)} if the materialStockLine already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MaterialStockLine> createMaterialStockLine(@Valid @RequestBody MaterialStockLine materialStockLine)
        throws URISyntaxException {
        LOG.debug("REST request to save MaterialStockLine : {}", materialStockLine);
        if (materialStockLine.getId() != null) {
            throw new BadRequestAlertException("A new materialStockLine cannot already have an ID", ENTITY_NAME, "idexists");
        }
        materialStockLine = materialStockLineRepository.save(materialStockLine);
        return ResponseEntity.created(new URI("/api/material-stock-lines/" + materialStockLine.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, materialStockLine.getId().toString()))
            .body(materialStockLine);
    }

    /**
     * {@code PUT  /material-stock-lines/:id} : Updates an existing materialStockLine.
     *
     * @param id the id of the materialStockLine to save.
     * @param materialStockLine the materialStockLine to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated materialStockLine,
     * or with status {@code 400 (Bad Request)} if the materialStockLine is not valid,
     * or with status {@code 500 (Internal Server Error)} if the materialStockLine couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MaterialStockLine> updateMaterialStockLine(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody MaterialStockLine materialStockLine
    ) throws URISyntaxException {
        LOG.debug("REST request to update MaterialStockLine : {}, {}", id, materialStockLine);
        if (materialStockLine.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, materialStockLine.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!materialStockLineRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        materialStockLine.setIsPersisted();
        materialStockLine = materialStockLineRepository.save(materialStockLine);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, materialStockLine.getId().toString()))
            .body(materialStockLine);
    }

    /**
     * {@code PATCH  /material-stock-lines/:id} : Partial updates given fields of an existing materialStockLine, field will ignore if it is null
     *
     * @param id the id of the materialStockLine to save.
     * @param materialStockLine the materialStockLine to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated materialStockLine,
     * or with status {@code 400 (Bad Request)} if the materialStockLine is not valid,
     * or with status {@code 404 (Not Found)} if the materialStockLine is not found,
     * or with status {@code 500 (Internal Server Error)} if the materialStockLine couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MaterialStockLine> partialUpdateMaterialStockLine(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody MaterialStockLine materialStockLine
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update MaterialStockLine : {}, {}", id, materialStockLine);
        if (materialStockLine.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, materialStockLine.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!materialStockLineRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MaterialStockLine> result = materialStockLineRepository
            .findById(materialStockLine.getId())
            .map(existingMaterialStockLine -> {
                updateIfPresent(existingMaterialStockLine::setQuantity, materialStockLine.getQuantity());
                updateIfPresent(existingMaterialStockLine::setSnapshotQuantity, materialStockLine.getSnapshotQuantity());
                updateIfPresent(existingMaterialStockLine::setSnapshotRevision, materialStockLine.getSnapshotRevision());
                updateIfPresent(existingMaterialStockLine::setPostedDelta, materialStockLine.getPostedDelta());
                updateIfPresent(existingMaterialStockLine::setCreatedBy, materialStockLine.getCreatedBy());
                updateIfPresent(existingMaterialStockLine::setCreatedDate, materialStockLine.getCreatedDate());
                updateIfPresent(existingMaterialStockLine::setLastModifiedBy, materialStockLine.getLastModifiedBy());
                updateIfPresent(existingMaterialStockLine::setLastModifiedDate, materialStockLine.getLastModifiedDate());

                return existingMaterialStockLine;
            })
            .map(materialStockLineRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, materialStockLine.getId().toString())
        );
    }

    /**
     * {@code GET  /material-stock-lines} : get all the Material Stock Lines.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Material Stock Lines in body.
     */
    @GetMapping("")
    public List<MaterialStockLine> getAllMaterialStockLines(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all MaterialStockLines");
        if (eagerload) {
            return materialStockLineRepository.findAllWithEagerRelationships();
        } else {
            return materialStockLineRepository.findAll();
        }
    }

    /**
     * {@code GET  /material-stock-lines/:id} : get the "id" materialStockLine.
     *
     * @param id the id of the materialStockLine to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the materialStockLine, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MaterialStockLine> getMaterialStockLine(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MaterialStockLine : {}", id);
        Optional<MaterialStockLine> materialStockLine = materialStockLineRepository.findOneWithEagerRelationships(id);
        return ResponseUtil.wrapOrNotFound(materialStockLine);
    }

    /**
     * {@code DELETE  /material-stock-lines/:id} : delete the "id" materialStockLine.
     *
     * @param id the id of the materialStockLine to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMaterialStockLine(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MaterialStockLine : {}", id);
        materialStockLineRepository.deleteById(id);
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
