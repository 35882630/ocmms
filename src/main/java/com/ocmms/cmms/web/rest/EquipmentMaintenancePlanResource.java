package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.domain.EquipmentMaintenancePlan;
import com.ocmms.cmms.repository.EquipmentMaintenancePlanRepository;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.EquipmentMaintenancePlan}.
 */
@RestController
@RequestMapping("/api/equipment-maintenance-plans")
@Transactional(rollbackFor = Exception.class)
public class EquipmentMaintenancePlanResource {

    private static final Logger LOG = LoggerFactory.getLogger(EquipmentMaintenancePlanResource.class);

    private static final String ENTITY_NAME = "equipmentMaintenancePlan";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final EquipmentMaintenancePlanRepository equipmentMaintenancePlanRepository;

    public EquipmentMaintenancePlanResource(EquipmentMaintenancePlanRepository equipmentMaintenancePlanRepository) {
        this.equipmentMaintenancePlanRepository = equipmentMaintenancePlanRepository;
    }

    /**
     * {@code POST  /equipment-maintenance-plans} : Create a new equipmentMaintenancePlan.
     *
     * @param equipmentMaintenancePlan the equipmentMaintenancePlan to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new equipmentMaintenancePlan, or with status {@code 400 (Bad Request)} if the equipmentMaintenancePlan already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<EquipmentMaintenancePlan> createEquipmentMaintenancePlan(
        @Valid @RequestBody EquipmentMaintenancePlan equipmentMaintenancePlan
    ) throws URISyntaxException {
        LOG.debug("REST request to save EquipmentMaintenancePlan : {}", equipmentMaintenancePlan);
        if (equipmentMaintenancePlan.getId() != null) {
            throw new BadRequestAlertException("A new equipmentMaintenancePlan cannot already have an ID", ENTITY_NAME, "idexists");
        }
        equipmentMaintenancePlan = equipmentMaintenancePlanRepository.save(equipmentMaintenancePlan);
        return ResponseEntity.created(new URI("/api/equipment-maintenance-plans/" + equipmentMaintenancePlan.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, equipmentMaintenancePlan.getId().toString()))
            .body(equipmentMaintenancePlan);
    }

    /**
     * {@code PUT  /equipment-maintenance-plans/:id} : Updates an existing equipmentMaintenancePlan.
     *
     * @param id the id of the equipmentMaintenancePlan to save.
     * @param equipmentMaintenancePlan the equipmentMaintenancePlan to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated equipmentMaintenancePlan,
     * or with status {@code 400 (Bad Request)} if the equipmentMaintenancePlan is not valid,
     * or with status {@code 500 (Internal Server Error)} if the equipmentMaintenancePlan couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<EquipmentMaintenancePlan> updateEquipmentMaintenancePlan(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody EquipmentMaintenancePlan equipmentMaintenancePlan
    ) throws URISyntaxException {
        LOG.debug("REST request to update EquipmentMaintenancePlan : {}, {}", id, equipmentMaintenancePlan);
        if (equipmentMaintenancePlan.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, equipmentMaintenancePlan.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!equipmentMaintenancePlanRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        equipmentMaintenancePlan.setIsPersisted();
        equipmentMaintenancePlan = equipmentMaintenancePlanRepository.save(equipmentMaintenancePlan);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, equipmentMaintenancePlan.getId().toString()))
            .body(equipmentMaintenancePlan);
    }

    /**
     * {@code PATCH  /equipment-maintenance-plans/:id} : Partial updates given fields of an existing equipmentMaintenancePlan, field will ignore if it is null
     *
     * @param id the id of the equipmentMaintenancePlan to save.
     * @param equipmentMaintenancePlan the equipmentMaintenancePlan to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated equipmentMaintenancePlan,
     * or with status {@code 400 (Bad Request)} if the equipmentMaintenancePlan is not valid,
     * or with status {@code 404 (Not Found)} if the equipmentMaintenancePlan is not found,
     * or with status {@code 500 (Internal Server Error)} if the equipmentMaintenancePlan couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<EquipmentMaintenancePlan> partialUpdateEquipmentMaintenancePlan(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody EquipmentMaintenancePlan equipmentMaintenancePlan
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update EquipmentMaintenancePlan : {}, {}", id, equipmentMaintenancePlan);
        if (equipmentMaintenancePlan.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, equipmentMaintenancePlan.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!equipmentMaintenancePlanRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<EquipmentMaintenancePlan> result = equipmentMaintenancePlanRepository
            .findById(equipmentMaintenancePlan.getId())
            .map(existingEquipmentMaintenancePlan -> {
                updateIfPresent(existingEquipmentMaintenancePlan::setPlanCode, equipmentMaintenancePlan.getPlanCode());
                updateIfPresent(existingEquipmentMaintenancePlan::setTitle, equipmentMaintenancePlan.getTitle());
                updateIfPresent(existingEquipmentMaintenancePlan::setPlanType, equipmentMaintenancePlan.getPlanType());
                updateIfPresent(existingEquipmentMaintenancePlan::setStatus, equipmentMaintenancePlan.getStatus());
                updateIfPresent(existingEquipmentMaintenancePlan::setTriggerSource, equipmentMaintenancePlan.getTriggerSource());
                updateIfPresent(existingEquipmentMaintenancePlan::setPriority, equipmentMaintenancePlan.getPriority());
                updateIfPresent(existingEquipmentMaintenancePlan::setPlannedStart, equipmentMaintenancePlan.getPlannedStart());
                updateIfPresent(existingEquipmentMaintenancePlan::setPlannedFinish, equipmentMaintenancePlan.getPlannedFinish());
                updateIfPresent(existingEquipmentMaintenancePlan::setTriggeredAt, equipmentMaintenancePlan.getTriggeredAt());
                updateIfPresent(existingEquipmentMaintenancePlan::setTriggerDescription, equipmentMaintenancePlan.getTriggerDescription());
                updateIfPresent(existingEquipmentMaintenancePlan::setTriggerValue, equipmentMaintenancePlan.getTriggerValue());
                updateIfPresent(
                    existingEquipmentMaintenancePlan::setEstimatedDurationHours,
                    equipmentMaintenancePlan.getEstimatedDurationHours()
                );
                updateIfPresent(existingEquipmentMaintenancePlan::setRecurrenceValue, equipmentMaintenancePlan.getRecurrenceValue());
                updateIfPresent(existingEquipmentMaintenancePlan::setRecurrenceUnit, equipmentMaintenancePlan.getRecurrenceUnit());
                updateIfPresent(existingEquipmentMaintenancePlan::setMemo, equipmentMaintenancePlan.getMemo());
                updateIfPresent(existingEquipmentMaintenancePlan::setCreatedBy, equipmentMaintenancePlan.getCreatedBy());
                updateIfPresent(existingEquipmentMaintenancePlan::setCreatedDate, equipmentMaintenancePlan.getCreatedDate());
                updateIfPresent(existingEquipmentMaintenancePlan::setLastModifiedBy, equipmentMaintenancePlan.getLastModifiedBy());
                updateIfPresent(existingEquipmentMaintenancePlan::setLastModifiedDate, equipmentMaintenancePlan.getLastModifiedDate());

                return existingEquipmentMaintenancePlan;
            })
            .map(equipmentMaintenancePlanRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, equipmentMaintenancePlan.getId().toString())
        );
    }

    /**
     * {@code GET  /equipment-maintenance-plans} : get all the Equipment Maintenance Plans.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Equipment Maintenance Plans in body.
     */
    @GetMapping("")
    public List<EquipmentMaintenancePlan> getAllEquipmentMaintenancePlans(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all EquipmentMaintenancePlans");
        if (eagerload) {
            return equipmentMaintenancePlanRepository.findAllWithEagerRelationships();
        } else {
            return equipmentMaintenancePlanRepository.findAll();
        }
    }

    /**
     * {@code GET  /equipment-maintenance-plans/:id} : get the "id" equipmentMaintenancePlan.
     *
     * @param id the id of the equipmentMaintenancePlan to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the equipmentMaintenancePlan, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<EquipmentMaintenancePlan> getEquipmentMaintenancePlan(@PathVariable("id") Long id) {
        LOG.debug("REST request to get EquipmentMaintenancePlan : {}", id);
        Optional<EquipmentMaintenancePlan> equipmentMaintenancePlan = equipmentMaintenancePlanRepository.findOneWithEagerRelationships(id);
        return ResponseUtil.wrapOrNotFound(equipmentMaintenancePlan);
    }

    /**
     * {@code DELETE  /equipment-maintenance-plans/:id} : delete the "id" equipmentMaintenancePlan.
     *
     * @param id the id of the equipmentMaintenancePlan to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEquipmentMaintenancePlan(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete EquipmentMaintenancePlan : {}", id);
        equipmentMaintenancePlanRepository.deleteById(id);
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
