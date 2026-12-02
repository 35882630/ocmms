package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.domain.FixedAssetInventory;
import com.ocmms.cmms.repository.FixedAssetInventoryRepository;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.FixedAssetInventory}.
 */
@RestController
@RequestMapping("/api/fixed-asset-inventories")
@Transactional(rollbackFor = Exception.class)
public class FixedAssetInventoryResource {

    private static final Logger LOG = LoggerFactory.getLogger(FixedAssetInventoryResource.class);

    private static final String ENTITY_NAME = "fixedAssetInventory";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final FixedAssetInventoryRepository fixedAssetInventoryRepository;

    public FixedAssetInventoryResource(FixedAssetInventoryRepository fixedAssetInventoryRepository) {
        this.fixedAssetInventoryRepository = fixedAssetInventoryRepository;
    }

    /**
     * {@code POST  /fixed-asset-inventories} : Create a new fixedAssetInventory.
     *
     * @param fixedAssetInventory the fixedAssetInventory to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new fixedAssetInventory, or with status {@code 400 (Bad Request)} if the fixedAssetInventory already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<FixedAssetInventory> createFixedAssetInventory(@Valid @RequestBody FixedAssetInventory fixedAssetInventory)
        throws URISyntaxException {
        LOG.debug("REST request to save FixedAssetInventory : {}", fixedAssetInventory);
        if (fixedAssetInventory.getId() != null) {
            throw new BadRequestAlertException("A new fixedAssetInventory cannot already have an ID", ENTITY_NAME, "idexists");
        }
        fixedAssetInventory = fixedAssetInventoryRepository.save(fixedAssetInventory);
        return ResponseEntity.created(new URI("/api/fixed-asset-inventories/" + fixedAssetInventory.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, fixedAssetInventory.getId().toString()))
            .body(fixedAssetInventory);
    }

    /**
     * {@code PUT  /fixed-asset-inventories/:id} : Updates an existing fixedAssetInventory.
     *
     * @param id the id of the fixedAssetInventory to save.
     * @param fixedAssetInventory the fixedAssetInventory to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fixedAssetInventory,
     * or with status {@code 400 (Bad Request)} if the fixedAssetInventory is not valid,
     * or with status {@code 500 (Internal Server Error)} if the fixedAssetInventory couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<FixedAssetInventory> updateFixedAssetInventory(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody FixedAssetInventory fixedAssetInventory
    ) throws URISyntaxException {
        LOG.debug("REST request to update FixedAssetInventory : {}, {}", id, fixedAssetInventory);
        if (fixedAssetInventory.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fixedAssetInventory.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fixedAssetInventoryRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        fixedAssetInventory = fixedAssetInventoryRepository.save(fixedAssetInventory);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, fixedAssetInventory.getId().toString()))
            .body(fixedAssetInventory);
    }

    /**
     * {@code PATCH  /fixed-asset-inventories/:id} : Partial updates given fields of an existing fixedAssetInventory, field will ignore if it is null
     *
     * @param id the id of the fixedAssetInventory to save.
     * @param fixedAssetInventory the fixedAssetInventory to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fixedAssetInventory,
     * or with status {@code 400 (Bad Request)} if the fixedAssetInventory is not valid,
     * or with status {@code 404 (Not Found)} if the fixedAssetInventory is not found,
     * or with status {@code 500 (Internal Server Error)} if the fixedAssetInventory couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<FixedAssetInventory> partialUpdateFixedAssetInventory(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody FixedAssetInventory fixedAssetInventory
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update FixedAssetInventory : {}, {}", id, fixedAssetInventory);
        if (fixedAssetInventory.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fixedAssetInventory.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fixedAssetInventoryRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<FixedAssetInventory> result = fixedAssetInventoryRepository
            .findById(fixedAssetInventory.getId())
            .map(existingFixedAssetInventory -> {
                updateIfPresent(existingFixedAssetInventory::setInventoryCode, fixedAssetInventory.getInventoryCode());
                updateIfPresent(existingFixedAssetInventory::setName, fixedAssetInventory.getName());
                updateIfPresent(existingFixedAssetInventory::setInventoryType, fixedAssetInventory.getInventoryType());
                updateIfPresent(existingFixedAssetInventory::setStatus, fixedAssetInventory.getStatus());
                updateIfPresent(existingFixedAssetInventory::setScopeDescription, fixedAssetInventory.getScopeDescription());
                updateIfPresent(existingFixedAssetInventory::setInventoryDate, fixedAssetInventory.getInventoryDate());
                updateIfPresent(existingFixedAssetInventory::setPlannedStart, fixedAssetInventory.getPlannedStart());
                updateIfPresent(existingFixedAssetInventory::setPlannedFinish, fixedAssetInventory.getPlannedFinish());
                updateIfPresent(existingFixedAssetInventory::setStartedAt, fixedAssetInventory.getStartedAt());
                updateIfPresent(existingFixedAssetInventory::setSubmittedAt, fixedAssetInventory.getSubmittedAt());
                updateIfPresent(existingFixedAssetInventory::setApprovedAt, fixedAssetInventory.getApprovedAt());
                updateIfPresent(existingFixedAssetInventory::setClosedAt, fixedAssetInventory.getClosedAt());
                updateIfPresent(existingFixedAssetInventory::setIncludeDisposedAssets, fixedAssetInventory.getIncludeDisposedAssets());
                updateIfPresent(existingFixedAssetInventory::setMemo, fixedAssetInventory.getMemo());

                return existingFixedAssetInventory;
            })
            .map(fixedAssetInventoryRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, fixedAssetInventory.getId().toString())
        );
    }

    /**
     * {@code GET  /fixed-asset-inventories} : get all the Fixed Asset Inventories.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Fixed Asset Inventories in body.
     */
    @GetMapping("")
    public List<FixedAssetInventory> getAllFixedAssetInventories(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all FixedAssetInventories");
        if (eagerload) {
            return fixedAssetInventoryRepository.findAllWithEagerRelationships();
        } else {
            return fixedAssetInventoryRepository.findAll();
        }
    }

    /**
     * {@code GET  /fixed-asset-inventories/:id} : get the "id" fixedAssetInventory.
     *
     * @param id the id of the fixedAssetInventory to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the fixedAssetInventory, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<FixedAssetInventory> getFixedAssetInventory(@PathVariable("id") Long id) {
        LOG.debug("REST request to get FixedAssetInventory : {}", id);
        Optional<FixedAssetInventory> fixedAssetInventory = fixedAssetInventoryRepository.findOneWithEagerRelationships(id);
        return ResponseUtil.wrapOrNotFound(fixedAssetInventory);
    }

    /**
     * {@code DELETE  /fixed-asset-inventories/:id} : delete the "id" fixedAssetInventory.
     *
     * @param id the id of the fixedAssetInventory to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFixedAssetInventory(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete FixedAssetInventory : {}", id);
        fixedAssetInventoryRepository.deleteById(id);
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
