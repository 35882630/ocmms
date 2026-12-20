package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.domain.MaintenanceExecutionItem;
import com.ocmms.cmms.repository.MaintenanceExecutionItemRepository;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.MaintenanceExecutionItem}.
 */
@RestController
@RequestMapping("/api/maintenance-execution-items")
@Transactional(rollbackFor = Exception.class)
public class MaintenanceExecutionItemResource {

    private static final Logger LOG = LoggerFactory.getLogger(MaintenanceExecutionItemResource.class);

    private static final String ENTITY_NAME = "maintenanceExecutionItem";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final MaintenanceExecutionItemRepository maintenanceExecutionItemRepository;

    public MaintenanceExecutionItemResource(MaintenanceExecutionItemRepository maintenanceExecutionItemRepository) {
        this.maintenanceExecutionItemRepository = maintenanceExecutionItemRepository;
    }

    /**
     * {@code POST  /maintenance-execution-items} : Create a new maintenanceExecutionItem.
     *
     * @param maintenanceExecutionItem the maintenanceExecutionItem to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new maintenanceExecutionItem, or with status {@code 400 (Bad Request)} if the maintenanceExecutionItem already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MaintenanceExecutionItem> createMaintenanceExecutionItem(
        @Valid @RequestBody MaintenanceExecutionItem maintenanceExecutionItem
    ) throws URISyntaxException {
        LOG.debug("REST request to save MaintenanceExecutionItem : {}", maintenanceExecutionItem);
        if (maintenanceExecutionItem.getId() != null) {
            throw new BadRequestAlertException("A new maintenanceExecutionItem cannot already have an ID", ENTITY_NAME, "idexists");
        }
        maintenanceExecutionItem = maintenanceExecutionItemRepository.save(maintenanceExecutionItem);
        return ResponseEntity.created(new URI("/api/maintenance-execution-items/" + maintenanceExecutionItem.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, maintenanceExecutionItem.getId().toString()))
            .body(maintenanceExecutionItem);
    }

    /**
     * {@code PUT  /maintenance-execution-items/:id} : Updates an existing maintenanceExecutionItem.
     *
     * @param id the id of the maintenanceExecutionItem to save.
     * @param maintenanceExecutionItem the maintenanceExecutionItem to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated maintenanceExecutionItem,
     * or with status {@code 400 (Bad Request)} if the maintenanceExecutionItem is not valid,
     * or with status {@code 500 (Internal Server Error)} if the maintenanceExecutionItem couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MaintenanceExecutionItem> updateMaintenanceExecutionItem(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody MaintenanceExecutionItem maintenanceExecutionItem
    ) throws URISyntaxException {
        LOG.debug("REST request to update MaintenanceExecutionItem : {}, {}", id, maintenanceExecutionItem);
        if (maintenanceExecutionItem.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, maintenanceExecutionItem.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!maintenanceExecutionItemRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        maintenanceExecutionItem.setIsPersisted();
        maintenanceExecutionItem = maintenanceExecutionItemRepository.save(maintenanceExecutionItem);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, maintenanceExecutionItem.getId().toString()))
            .body(maintenanceExecutionItem);
    }

    /**
     * {@code PATCH  /maintenance-execution-items/:id} : Partial updates given fields of an existing maintenanceExecutionItem, field will ignore if it is null
     *
     * @param id the id of the maintenanceExecutionItem to save.
     * @param maintenanceExecutionItem the maintenanceExecutionItem to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated maintenanceExecutionItem,
     * or with status {@code 400 (Bad Request)} if the maintenanceExecutionItem is not valid,
     * or with status {@code 404 (Not Found)} if the maintenanceExecutionItem is not found,
     * or with status {@code 500 (Internal Server Error)} if the maintenanceExecutionItem couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MaintenanceExecutionItem> partialUpdateMaintenanceExecutionItem(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody MaintenanceExecutionItem maintenanceExecutionItem
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update MaintenanceExecutionItem : {}, {}", id, maintenanceExecutionItem);
        if (maintenanceExecutionItem.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, maintenanceExecutionItem.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!maintenanceExecutionItemRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MaintenanceExecutionItem> result = maintenanceExecutionItemRepository
            .findById(maintenanceExecutionItem.getId())
            .map(existingMaintenanceExecutionItem -> {
                updateIfPresent(existingMaintenanceExecutionItem::setSequenceNumber, maintenanceExecutionItem.getSequenceNumber());
                updateIfPresent(existingMaintenanceExecutionItem::setItemName, maintenanceExecutionItem.getItemName());
                updateIfPresent(existingMaintenanceExecutionItem::setExpectedCriteria, maintenanceExecutionItem.getExpectedCriteria());
                updateIfPresent(existingMaintenanceExecutionItem::setMeasuredValue, maintenanceExecutionItem.getMeasuredValue());
                updateIfPresent(existingMaintenanceExecutionItem::setMeasuredText, maintenanceExecutionItem.getMeasuredText());
                updateIfPresent(existingMaintenanceExecutionItem::setActualResult, maintenanceExecutionItem.getActualResult());
                updateIfPresent(existingMaintenanceExecutionItem::setResultStatus, maintenanceExecutionItem.getResultStatus());
                updateIfPresent(existingMaintenanceExecutionItem::setNotes, maintenanceExecutionItem.getNotes());
                updateIfPresent(existingMaintenanceExecutionItem::setCreatedBy, maintenanceExecutionItem.getCreatedBy());
                updateIfPresent(existingMaintenanceExecutionItem::setCreatedDate, maintenanceExecutionItem.getCreatedDate());
                updateIfPresent(existingMaintenanceExecutionItem::setLastModifiedBy, maintenanceExecutionItem.getLastModifiedBy());
                updateIfPresent(existingMaintenanceExecutionItem::setLastModifiedDate, maintenanceExecutionItem.getLastModifiedDate());

                return existingMaintenanceExecutionItem;
            })
            .map(maintenanceExecutionItemRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, maintenanceExecutionItem.getId().toString())
        );
    }

    /**
     * {@code GET  /maintenance-execution-items} : get all the Maintenance Execution Items.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Maintenance Execution Items in body.
     */
    @GetMapping("")
    public List<MaintenanceExecutionItem> getAllMaintenanceExecutionItems(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all MaintenanceExecutionItems");
        if (eagerload) {
            return maintenanceExecutionItemRepository.findAllWithEagerRelationships();
        } else {
            return maintenanceExecutionItemRepository.findAll();
        }
    }

    /**
     * {@code GET  /maintenance-execution-items/:id} : get the "id" maintenanceExecutionItem.
     *
     * @param id the id of the maintenanceExecutionItem to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the maintenanceExecutionItem, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MaintenanceExecutionItem> getMaintenanceExecutionItem(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MaintenanceExecutionItem : {}", id);
        Optional<MaintenanceExecutionItem> maintenanceExecutionItem = maintenanceExecutionItemRepository.findOneWithEagerRelationships(id);
        return ResponseUtil.wrapOrNotFound(maintenanceExecutionItem);
    }

    /**
     * {@code DELETE  /maintenance-execution-items/:id} : delete the "id" maintenanceExecutionItem.
     *
     * @param id the id of the maintenanceExecutionItem to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMaintenanceExecutionItem(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MaintenanceExecutionItem : {}", id);
        maintenanceExecutionItemRepository.deleteById(id);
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
