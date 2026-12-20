package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.domain.MaterialStockReconciliation;
import com.ocmms.cmms.repository.MaterialStockReconciliationRepository;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.MaterialStockReconciliation}.
 */
@RestController
@RequestMapping("/api/material-stock-reconciliations")
@Transactional(rollbackFor = Exception.class)
public class MaterialStockReconciliationResource {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialStockReconciliationResource.class);

    private static final String ENTITY_NAME = "materialStockReconciliation";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final MaterialStockReconciliationRepository materialStockReconciliationRepository;

    public MaterialStockReconciliationResource(MaterialStockReconciliationRepository materialStockReconciliationRepository) {
        this.materialStockReconciliationRepository = materialStockReconciliationRepository;
    }

    /**
     * {@code POST  /material-stock-reconciliations} : Create a new materialStockReconciliation.
     *
     * @param materialStockReconciliation the materialStockReconciliation to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new materialStockReconciliation, or with status {@code 400 (Bad Request)} if the materialStockReconciliation already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MaterialStockReconciliation> createMaterialStockReconciliation(
        @Valid @RequestBody MaterialStockReconciliation materialStockReconciliation
    ) throws URISyntaxException {
        LOG.debug("REST request to save MaterialStockReconciliation : {}", materialStockReconciliation);
        if (materialStockReconciliation.getId() != null) {
            throw new BadRequestAlertException("A new materialStockReconciliation cannot already have an ID", ENTITY_NAME, "idexists");
        }
        materialStockReconciliation = materialStockReconciliationRepository.save(materialStockReconciliation);
        return ResponseEntity.created(new URI("/api/material-stock-reconciliations/" + materialStockReconciliation.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, materialStockReconciliation.getId().toString())
            )
            .body(materialStockReconciliation);
    }

    /**
     * {@code PUT  /material-stock-reconciliations/:id} : Updates an existing materialStockReconciliation.
     *
     * @param id the id of the materialStockReconciliation to save.
     * @param materialStockReconciliation the materialStockReconciliation to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated materialStockReconciliation,
     * or with status {@code 400 (Bad Request)} if the materialStockReconciliation is not valid,
     * or with status {@code 500 (Internal Server Error)} if the materialStockReconciliation couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MaterialStockReconciliation> updateMaterialStockReconciliation(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody MaterialStockReconciliation materialStockReconciliation
    ) throws URISyntaxException {
        LOG.debug("REST request to update MaterialStockReconciliation : {}, {}", id, materialStockReconciliation);
        if (materialStockReconciliation.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, materialStockReconciliation.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!materialStockReconciliationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        materialStockReconciliation.setIsPersisted();
        materialStockReconciliation = materialStockReconciliationRepository.save(materialStockReconciliation);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, materialStockReconciliation.getId().toString()))
            .body(materialStockReconciliation);
    }

    /**
     * {@code PATCH  /material-stock-reconciliations/:id} : Partial updates given fields of an existing materialStockReconciliation, field will ignore if it is null
     *
     * @param id the id of the materialStockReconciliation to save.
     * @param materialStockReconciliation the materialStockReconciliation to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated materialStockReconciliation,
     * or with status {@code 400 (Bad Request)} if the materialStockReconciliation is not valid,
     * or with status {@code 404 (Not Found)} if the materialStockReconciliation is not found,
     * or with status {@code 500 (Internal Server Error)} if the materialStockReconciliation couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MaterialStockReconciliation> partialUpdateMaterialStockReconciliation(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody MaterialStockReconciliation materialStockReconciliation
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update MaterialStockReconciliation : {}, {}", id, materialStockReconciliation);
        if (materialStockReconciliation.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, materialStockReconciliation.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!materialStockReconciliationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MaterialStockReconciliation> result = materialStockReconciliationRepository
            .findById(materialStockReconciliation.getId())
            .map(existingMaterialStockReconciliation -> {
                updateIfPresent(existingMaterialStockReconciliation::setEntityType, materialStockReconciliation.getEntityType());
                updateIfPresent(existingMaterialStockReconciliation::setEntityId, materialStockReconciliation.getEntityId());
                updateIfPresent(
                    existingMaterialStockReconciliation::setPreviousValueKnown,
                    materialStockReconciliation.getPreviousValueKnown()
                );
                updateIfPresent(
                    existingMaterialStockReconciliation::setPreviousQuantity,
                    materialStockReconciliation.getPreviousQuantity()
                );
                updateIfPresent(existingMaterialStockReconciliation::setQuantity, materialStockReconciliation.getQuantity());
                updateIfPresent(existingMaterialStockReconciliation::setReconciledBy, materialStockReconciliation.getReconciledBy());
                updateIfPresent(existingMaterialStockReconciliation::setReconciledAt, materialStockReconciliation.getReconciledAt());
                updateIfPresent(existingMaterialStockReconciliation::setCreatedBy, materialStockReconciliation.getCreatedBy());
                updateIfPresent(existingMaterialStockReconciliation::setCreatedDate, materialStockReconciliation.getCreatedDate());
                updateIfPresent(existingMaterialStockReconciliation::setLastModifiedBy, materialStockReconciliation.getLastModifiedBy());
                updateIfPresent(
                    existingMaterialStockReconciliation::setLastModifiedDate,
                    materialStockReconciliation.getLastModifiedDate()
                );

                return existingMaterialStockReconciliation;
            })
            .map(materialStockReconciliationRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, materialStockReconciliation.getId().toString())
        );
    }

    /**
     * {@code GET  /material-stock-reconciliations} : get all the Material Stock Reconciliations.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Material Stock Reconciliations in body.
     */
    @GetMapping("")
    public List<MaterialStockReconciliation> getAllMaterialStockReconciliations() {
        LOG.debug("REST request to get all MaterialStockReconciliations");
        return materialStockReconciliationRepository.findAll();
    }

    /**
     * {@code GET  /material-stock-reconciliations/:id} : get the "id" materialStockReconciliation.
     *
     * @param id the id of the materialStockReconciliation to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the materialStockReconciliation, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MaterialStockReconciliation> getMaterialStockReconciliation(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MaterialStockReconciliation : {}", id);
        Optional<MaterialStockReconciliation> materialStockReconciliation = materialStockReconciliationRepository.findById(id);
        return ResponseUtil.wrapOrNotFound(materialStockReconciliation);
    }

    /**
     * {@code DELETE  /material-stock-reconciliations/:id} : delete the "id" materialStockReconciliation.
     *
     * @param id the id of the materialStockReconciliation to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMaterialStockReconciliation(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MaterialStockReconciliation : {}", id);
        materialStockReconciliationRepository.deleteById(id);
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
