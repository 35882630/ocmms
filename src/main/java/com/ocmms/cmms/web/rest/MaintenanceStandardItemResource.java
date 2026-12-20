package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.domain.MaintenanceStandardItem;
import com.ocmms.cmms.repository.MaintenanceStandardItemRepository;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.MaintenanceStandardItem}.
 */
@RestController
@RequestMapping("/api/maintenance-standard-items")
@Transactional(rollbackFor = Exception.class)
public class MaintenanceStandardItemResource {

    private static final Logger LOG = LoggerFactory.getLogger(MaintenanceStandardItemResource.class);

    private static final String ENTITY_NAME = "maintenanceStandardItem";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final MaintenanceStandardItemRepository maintenanceStandardItemRepository;

    public MaintenanceStandardItemResource(MaintenanceStandardItemRepository maintenanceStandardItemRepository) {
        this.maintenanceStandardItemRepository = maintenanceStandardItemRepository;
    }

    /**
     * {@code POST  /maintenance-standard-items} : Create a new maintenanceStandardItem.
     *
     * @param maintenanceStandardItem the maintenanceStandardItem to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new maintenanceStandardItem, or with status {@code 400 (Bad Request)} if the maintenanceStandardItem already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MaintenanceStandardItem> createMaintenanceStandardItem(
        @Valid @RequestBody MaintenanceStandardItem maintenanceStandardItem
    ) throws URISyntaxException {
        LOG.debug("REST request to save MaintenanceStandardItem : {}", maintenanceStandardItem);
        if (maintenanceStandardItem.getId() != null) {
            throw new BadRequestAlertException("A new maintenanceStandardItem cannot already have an ID", ENTITY_NAME, "idexists");
        }
        maintenanceStandardItem = maintenanceStandardItemRepository.save(maintenanceStandardItem);
        return ResponseEntity.created(new URI("/api/maintenance-standard-items/" + maintenanceStandardItem.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, maintenanceStandardItem.getId().toString()))
            .body(maintenanceStandardItem);
    }

    /**
     * {@code PUT  /maintenance-standard-items/:id} : Updates an existing maintenanceStandardItem.
     *
     * @param id the id of the maintenanceStandardItem to save.
     * @param maintenanceStandardItem the maintenanceStandardItem to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated maintenanceStandardItem,
     * or with status {@code 400 (Bad Request)} if the maintenanceStandardItem is not valid,
     * or with status {@code 500 (Internal Server Error)} if the maintenanceStandardItem couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MaintenanceStandardItem> updateMaintenanceStandardItem(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody MaintenanceStandardItem maintenanceStandardItem
    ) throws URISyntaxException {
        LOG.debug("REST request to update MaintenanceStandardItem : {}, {}", id, maintenanceStandardItem);
        if (maintenanceStandardItem.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, maintenanceStandardItem.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!maintenanceStandardItemRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        maintenanceStandardItem.setIsPersisted();
        maintenanceStandardItem = maintenanceStandardItemRepository.save(maintenanceStandardItem);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, maintenanceStandardItem.getId().toString()))
            .body(maintenanceStandardItem);
    }

    /**
     * {@code PATCH  /maintenance-standard-items/:id} : Partial updates given fields of an existing maintenanceStandardItem, field will ignore if it is null
     *
     * @param id the id of the maintenanceStandardItem to save.
     * @param maintenanceStandardItem the maintenanceStandardItem to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated maintenanceStandardItem,
     * or with status {@code 400 (Bad Request)} if the maintenanceStandardItem is not valid,
     * or with status {@code 404 (Not Found)} if the maintenanceStandardItem is not found,
     * or with status {@code 500 (Internal Server Error)} if the maintenanceStandardItem couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MaintenanceStandardItem> partialUpdateMaintenanceStandardItem(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody MaintenanceStandardItem maintenanceStandardItem
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update MaintenanceStandardItem : {}, {}", id, maintenanceStandardItem);
        if (maintenanceStandardItem.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, maintenanceStandardItem.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!maintenanceStandardItemRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MaintenanceStandardItem> result = maintenanceStandardItemRepository
            .findById(maintenanceStandardItem.getId())
            .map(existingMaintenanceStandardItem -> {
                updateIfPresent(existingMaintenanceStandardItem::setItemCode, maintenanceStandardItem.getItemCode());
                updateIfPresent(existingMaintenanceStandardItem::setSequenceNumber, maintenanceStandardItem.getSequenceNumber());
                updateIfPresent(existingMaintenanceStandardItem::setAction, maintenanceStandardItem.getAction());
                updateIfPresent(existingMaintenanceStandardItem::setAcceptanceCriteria, maintenanceStandardItem.getAcceptanceCriteria());
                updateIfPresent(existingMaintenanceStandardItem::setMandatory, maintenanceStandardItem.getMandatory());
                updateIfPresent(
                    existingMaintenanceStandardItem::setEstimatedDurationHours,
                    maintenanceStandardItem.getEstimatedDurationHours()
                );
                updateIfPresent(existingMaintenanceStandardItem::setCreatedBy, maintenanceStandardItem.getCreatedBy());
                updateIfPresent(existingMaintenanceStandardItem::setCreatedDate, maintenanceStandardItem.getCreatedDate());
                updateIfPresent(existingMaintenanceStandardItem::setLastModifiedBy, maintenanceStandardItem.getLastModifiedBy());
                updateIfPresent(existingMaintenanceStandardItem::setLastModifiedDate, maintenanceStandardItem.getLastModifiedDate());

                return existingMaintenanceStandardItem;
            })
            .map(maintenanceStandardItemRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, maintenanceStandardItem.getId().toString())
        );
    }

    /**
     * {@code GET  /maintenance-standard-items} : get all the Maintenance Standard Items.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Maintenance Standard Items in body.
     */
    @GetMapping("")
    public List<MaintenanceStandardItem> getAllMaintenanceStandardItems(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all MaintenanceStandardItems");
        if (eagerload) {
            return maintenanceStandardItemRepository.findAllWithEagerRelationships();
        } else {
            return maintenanceStandardItemRepository.findAll();
        }
    }

    /**
     * {@code GET  /maintenance-standard-items/:id} : get the "id" maintenanceStandardItem.
     *
     * @param id the id of the maintenanceStandardItem to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the maintenanceStandardItem, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MaintenanceStandardItem> getMaintenanceStandardItem(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MaintenanceStandardItem : {}", id);
        Optional<MaintenanceStandardItem> maintenanceStandardItem = maintenanceStandardItemRepository.findOneWithEagerRelationships(id);
        return ResponseUtil.wrapOrNotFound(maintenanceStandardItem);
    }

    /**
     * {@code DELETE  /maintenance-standard-items/:id} : delete the "id" maintenanceStandardItem.
     *
     * @param id the id of the maintenanceStandardItem to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMaintenanceStandardItem(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MaintenanceStandardItem : {}", id);
        maintenanceStandardItemRepository.deleteById(id);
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
