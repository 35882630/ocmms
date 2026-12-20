package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.domain.InspectionStandardItem;
import com.ocmms.cmms.repository.InspectionStandardItemRepository;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.InspectionStandardItem}.
 */
@RestController
@RequestMapping("/api/inspection-standard-items")
@Transactional(rollbackFor = Exception.class)
public class InspectionStandardItemResource {

    private static final Logger LOG = LoggerFactory.getLogger(InspectionStandardItemResource.class);

    private static final String ENTITY_NAME = "inspectionStandardItem";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final InspectionStandardItemRepository inspectionStandardItemRepository;

    public InspectionStandardItemResource(InspectionStandardItemRepository inspectionStandardItemRepository) {
        this.inspectionStandardItemRepository = inspectionStandardItemRepository;
    }

    /**
     * {@code POST  /inspection-standard-items} : Create a new inspectionStandardItem.
     *
     * @param inspectionStandardItem the inspectionStandardItem to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new inspectionStandardItem, or with status {@code 400 (Bad Request)} if the inspectionStandardItem already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<InspectionStandardItem> createInspectionStandardItem(
        @Valid @RequestBody InspectionStandardItem inspectionStandardItem
    ) throws URISyntaxException {
        LOG.debug("REST request to save InspectionStandardItem : {}", inspectionStandardItem);
        if (inspectionStandardItem.getId() != null) {
            throw new BadRequestAlertException("A new inspectionStandardItem cannot already have an ID", ENTITY_NAME, "idexists");
        }
        inspectionStandardItem = inspectionStandardItemRepository.save(inspectionStandardItem);
        return ResponseEntity.created(new URI("/api/inspection-standard-items/" + inspectionStandardItem.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, inspectionStandardItem.getId().toString()))
            .body(inspectionStandardItem);
    }

    /**
     * {@code PUT  /inspection-standard-items/:id} : Updates an existing inspectionStandardItem.
     *
     * @param id the id of the inspectionStandardItem to save.
     * @param inspectionStandardItem the inspectionStandardItem to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated inspectionStandardItem,
     * or with status {@code 400 (Bad Request)} if the inspectionStandardItem is not valid,
     * or with status {@code 500 (Internal Server Error)} if the inspectionStandardItem couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<InspectionStandardItem> updateInspectionStandardItem(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody InspectionStandardItem inspectionStandardItem
    ) throws URISyntaxException {
        LOG.debug("REST request to update InspectionStandardItem : {}, {}", id, inspectionStandardItem);
        if (inspectionStandardItem.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, inspectionStandardItem.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!inspectionStandardItemRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        inspectionStandardItem.setIsPersisted();
        inspectionStandardItem = inspectionStandardItemRepository.save(inspectionStandardItem);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, inspectionStandardItem.getId().toString()))
            .body(inspectionStandardItem);
    }

    /**
     * {@code PATCH  /inspection-standard-items/:id} : Partial updates given fields of an existing inspectionStandardItem, field will ignore if it is null
     *
     * @param id the id of the inspectionStandardItem to save.
     * @param inspectionStandardItem the inspectionStandardItem to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated inspectionStandardItem,
     * or with status {@code 400 (Bad Request)} if the inspectionStandardItem is not valid,
     * or with status {@code 404 (Not Found)} if the inspectionStandardItem is not found,
     * or with status {@code 500 (Internal Server Error)} if the inspectionStandardItem couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<InspectionStandardItem> partialUpdateInspectionStandardItem(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody InspectionStandardItem inspectionStandardItem
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update InspectionStandardItem : {}, {}", id, inspectionStandardItem);
        if (inspectionStandardItem.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, inspectionStandardItem.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!inspectionStandardItemRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<InspectionStandardItem> result = inspectionStandardItemRepository
            .findById(inspectionStandardItem.getId())
            .map(existingInspectionStandardItem -> {
                updateIfPresent(existingInspectionStandardItem::setItemCode, inspectionStandardItem.getItemCode());
                updateIfPresent(existingInspectionStandardItem::setItemName, inspectionStandardItem.getItemName());
                updateIfPresent(existingInspectionStandardItem::setInspectionPoint, inspectionStandardItem.getInspectionPoint());
                updateIfPresent(existingInspectionStandardItem::setInspectionMethod, inspectionStandardItem.getInspectionMethod());
                updateIfPresent(existingInspectionStandardItem::setAcceptanceCriteria, inspectionStandardItem.getAcceptanceCriteria());
                updateIfPresent(existingInspectionStandardItem::setUnit, inspectionStandardItem.getUnit());
                updateIfPresent(existingInspectionStandardItem::setLowerLimit, inspectionStandardItem.getLowerLimit());
                updateIfPresent(existingInspectionStandardItem::setUpperLimit, inspectionStandardItem.getUpperLimit());
                updateIfPresent(existingInspectionStandardItem::setSequenceNumber, inspectionStandardItem.getSequenceNumber());
                updateIfPresent(existingInspectionStandardItem::setMandatory, inspectionStandardItem.getMandatory());
                updateIfPresent(existingInspectionStandardItem::setCreatedBy, inspectionStandardItem.getCreatedBy());
                updateIfPresent(existingInspectionStandardItem::setCreatedDate, inspectionStandardItem.getCreatedDate());
                updateIfPresent(existingInspectionStandardItem::setLastModifiedBy, inspectionStandardItem.getLastModifiedBy());
                updateIfPresent(existingInspectionStandardItem::setLastModifiedDate, inspectionStandardItem.getLastModifiedDate());

                return existingInspectionStandardItem;
            })
            .map(inspectionStandardItemRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, inspectionStandardItem.getId().toString())
        );
    }

    /**
     * {@code GET  /inspection-standard-items} : get all the Inspection Standard Items.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Inspection Standard Items in body.
     */
    @GetMapping("")
    public List<InspectionStandardItem> getAllInspectionStandardItems(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all InspectionStandardItems");
        if (eagerload) {
            return inspectionStandardItemRepository.findAllWithEagerRelationships();
        } else {
            return inspectionStandardItemRepository.findAll();
        }
    }

    /**
     * {@code GET  /inspection-standard-items/:id} : get the "id" inspectionStandardItem.
     *
     * @param id the id of the inspectionStandardItem to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the inspectionStandardItem, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<InspectionStandardItem> getInspectionStandardItem(@PathVariable("id") Long id) {
        LOG.debug("REST request to get InspectionStandardItem : {}", id);
        Optional<InspectionStandardItem> inspectionStandardItem = inspectionStandardItemRepository.findOneWithEagerRelationships(id);
        return ResponseUtil.wrapOrNotFound(inspectionStandardItem);
    }

    /**
     * {@code DELETE  /inspection-standard-items/:id} : delete the "id" inspectionStandardItem.
     *
     * @param id the id of the inspectionStandardItem to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInspectionStandardItem(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete InspectionStandardItem : {}", id);
        inspectionStandardItemRepository.deleteById(id);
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
