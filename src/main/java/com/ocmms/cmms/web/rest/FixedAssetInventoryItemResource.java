package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.domain.FixedAssetInventoryItem;
import com.ocmms.cmms.repository.FixedAssetInventoryItemRepository;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.FixedAssetInventoryItem}.
 */
@RestController
@RequestMapping("/api/fixed-asset-inventory-items")
@Transactional(rollbackFor = Exception.class)
public class FixedAssetInventoryItemResource {

    private static final Logger LOG = LoggerFactory.getLogger(FixedAssetInventoryItemResource.class);

    private static final String ENTITY_NAME = "fixedAssetInventoryItem";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final FixedAssetInventoryItemRepository fixedAssetInventoryItemRepository;

    public FixedAssetInventoryItemResource(FixedAssetInventoryItemRepository fixedAssetInventoryItemRepository) {
        this.fixedAssetInventoryItemRepository = fixedAssetInventoryItemRepository;
    }

    /**
     * {@code POST  /fixed-asset-inventory-items} : Create a new fixedAssetInventoryItem.
     *
     * @param fixedAssetInventoryItem the fixedAssetInventoryItem to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new fixedAssetInventoryItem, or with status {@code 400 (Bad Request)} if the fixedAssetInventoryItem already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<FixedAssetInventoryItem> createFixedAssetInventoryItem(
        @Valid @RequestBody FixedAssetInventoryItem fixedAssetInventoryItem
    ) throws URISyntaxException {
        LOG.debug("REST request to save FixedAssetInventoryItem : {}", fixedAssetInventoryItem);
        if (fixedAssetInventoryItem.getId() != null) {
            throw new BadRequestAlertException("A new fixedAssetInventoryItem cannot already have an ID", ENTITY_NAME, "idexists");
        }
        fixedAssetInventoryItem = fixedAssetInventoryItemRepository.save(fixedAssetInventoryItem);
        return ResponseEntity.created(new URI("/api/fixed-asset-inventory-items/" + fixedAssetInventoryItem.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, fixedAssetInventoryItem.getId().toString()))
            .body(fixedAssetInventoryItem);
    }

    /**
     * {@code PUT  /fixed-asset-inventory-items/:id} : Updates an existing fixedAssetInventoryItem.
     *
     * @param id the id of the fixedAssetInventoryItem to save.
     * @param fixedAssetInventoryItem the fixedAssetInventoryItem to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fixedAssetInventoryItem,
     * or with status {@code 400 (Bad Request)} if the fixedAssetInventoryItem is not valid,
     * or with status {@code 500 (Internal Server Error)} if the fixedAssetInventoryItem couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<FixedAssetInventoryItem> updateFixedAssetInventoryItem(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody FixedAssetInventoryItem fixedAssetInventoryItem
    ) throws URISyntaxException {
        LOG.debug("REST request to update FixedAssetInventoryItem : {}, {}", id, fixedAssetInventoryItem);
        if (fixedAssetInventoryItem.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fixedAssetInventoryItem.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fixedAssetInventoryItemRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        fixedAssetInventoryItem = fixedAssetInventoryItemRepository.save(fixedAssetInventoryItem);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, fixedAssetInventoryItem.getId().toString()))
            .body(fixedAssetInventoryItem);
    }

    /**
     * {@code PATCH  /fixed-asset-inventory-items/:id} : Partial updates given fields of an existing fixedAssetInventoryItem, field will ignore if it is null
     *
     * @param id the id of the fixedAssetInventoryItem to save.
     * @param fixedAssetInventoryItem the fixedAssetInventoryItem to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fixedAssetInventoryItem,
     * or with status {@code 400 (Bad Request)} if the fixedAssetInventoryItem is not valid,
     * or with status {@code 404 (Not Found)} if the fixedAssetInventoryItem is not found,
     * or with status {@code 500 (Internal Server Error)} if the fixedAssetInventoryItem couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<FixedAssetInventoryItem> partialUpdateFixedAssetInventoryItem(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody FixedAssetInventoryItem fixedAssetInventoryItem
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update FixedAssetInventoryItem : {}, {}", id, fixedAssetInventoryItem);
        if (fixedAssetInventoryItem.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fixedAssetInventoryItem.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fixedAssetInventoryItemRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<FixedAssetInventoryItem> result = fixedAssetInventoryItemRepository
            .findById(fixedAssetInventoryItem.getId())
            .map(existingFixedAssetInventoryItem -> {
                updateIfPresent(existingFixedAssetInventoryItem::setLineNumber, fixedAssetInventoryItem.getLineNumber());
                updateIfPresent(existingFixedAssetInventoryItem::setResultStatus, fixedAssetInventoryItem.getResultStatus());
                updateIfPresent(existingFixedAssetInventoryItem::setInventoryMethod, fixedAssetInventoryItem.getInventoryMethod());
                updateIfPresent(existingFixedAssetInventoryItem::setExpectedDepartment, fixedAssetInventoryItem.getExpectedDepartment());
                updateIfPresent(existingFixedAssetInventoryItem::setActualDepartment, fixedAssetInventoryItem.getActualDepartment());
                updateIfPresent(existingFixedAssetInventoryItem::setExpectedLocation, fixedAssetInventoryItem.getExpectedLocation());
                updateIfPresent(existingFixedAssetInventoryItem::setActualLocation, fixedAssetInventoryItem.getActualLocation());
                updateIfPresent(existingFixedAssetInventoryItem::setExpectedRoom, fixedAssetInventoryItem.getExpectedRoom());
                updateIfPresent(existingFixedAssetInventoryItem::setActualRoom, fixedAssetInventoryItem.getActualRoom());
                updateIfPresent(existingFixedAssetInventoryItem::setExpectedCustodian, fixedAssetInventoryItem.getExpectedCustodian());
                updateIfPresent(existingFixedAssetInventoryItem::setActualCustodian, fixedAssetInventoryItem.getActualCustodian());
                updateIfPresent(existingFixedAssetInventoryItem::setExpectedAssetStatus, fixedAssetInventoryItem.getExpectedAssetStatus());
                updateIfPresent(existingFixedAssetInventoryItem::setObservedAssetCode, fixedAssetInventoryItem.getObservedAssetCode());
                updateIfPresent(existingFixedAssetInventoryItem::setObservedDescription, fixedAssetInventoryItem.getObservedDescription());
                updateIfPresent(
                    existingFixedAssetInventoryItem::setObservedSerialNumber,
                    fixedAssetInventoryItem.getObservedSerialNumber()
                );
                updateIfPresent(existingFixedAssetInventoryItem::setObservedCondition, fixedAssetInventoryItem.getObservedCondition());
                updateIfPresent(existingFixedAssetInventoryItem::setLocationMatches, fixedAssetInventoryItem.getLocationMatches());
                updateIfPresent(existingFixedAssetInventoryItem::setCustodianMatches, fixedAssetInventoryItem.getCustodianMatches());
                updateIfPresent(existingFixedAssetInventoryItem::setConditionMatches, fixedAssetInventoryItem.getConditionMatches());
                updateIfPresent(existingFixedAssetInventoryItem::setTagVerified, fixedAssetInventoryItem.getTagVerified());
                updateIfPresent(existingFixedAssetInventoryItem::setCountedAt, fixedAssetInventoryItem.getCountedAt());
                updateIfPresent(existingFixedAssetInventoryItem::setNotes, fixedAssetInventoryItem.getNotes());

                return existingFixedAssetInventoryItem;
            })
            .map(fixedAssetInventoryItemRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, fixedAssetInventoryItem.getId().toString())
        );
    }

    /**
     * {@code GET  /fixed-asset-inventory-items} : get all the Fixed Asset Inventory Items.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Fixed Asset Inventory Items in body.
     */
    @GetMapping("")
    public List<FixedAssetInventoryItem> getAllFixedAssetInventoryItems(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all FixedAssetInventoryItems");
        if (eagerload) {
            return fixedAssetInventoryItemRepository.findAllWithEagerRelationships();
        } else {
            return fixedAssetInventoryItemRepository.findAll();
        }
    }

    /**
     * {@code GET  /fixed-asset-inventory-items/:id} : get the "id" fixedAssetInventoryItem.
     *
     * @param id the id of the fixedAssetInventoryItem to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the fixedAssetInventoryItem, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<FixedAssetInventoryItem> getFixedAssetInventoryItem(@PathVariable("id") Long id) {
        LOG.debug("REST request to get FixedAssetInventoryItem : {}", id);
        Optional<FixedAssetInventoryItem> fixedAssetInventoryItem = fixedAssetInventoryItemRepository.findOneWithEagerRelationships(id);
        return ResponseUtil.wrapOrNotFound(fixedAssetInventoryItem);
    }

    /**
     * {@code DELETE  /fixed-asset-inventory-items/:id} : delete the "id" fixedAssetInventoryItem.
     *
     * @param id the id of the fixedAssetInventoryItem to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFixedAssetInventoryItem(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete FixedAssetInventoryItem : {}", id);
        fixedAssetInventoryItemRepository.deleteById(id);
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
