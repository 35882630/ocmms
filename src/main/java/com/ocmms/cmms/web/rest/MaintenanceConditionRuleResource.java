package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.domain.MaintenanceConditionRule;
import com.ocmms.cmms.repository.MaintenanceConditionRuleRepository;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.MaintenanceConditionRule}.
 */
@RestController
@RequestMapping("/api/maintenance-condition-rules")
@Transactional(rollbackFor = Exception.class)
public class MaintenanceConditionRuleResource {

    private static final Logger LOG = LoggerFactory.getLogger(MaintenanceConditionRuleResource.class);

    private static final String ENTITY_NAME = "maintenanceConditionRule";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final MaintenanceConditionRuleRepository maintenanceConditionRuleRepository;

    public MaintenanceConditionRuleResource(MaintenanceConditionRuleRepository maintenanceConditionRuleRepository) {
        this.maintenanceConditionRuleRepository = maintenanceConditionRuleRepository;
    }

    /**
     * {@code POST  /maintenance-condition-rules} : Create a new maintenanceConditionRule.
     *
     * @param maintenanceConditionRule the maintenanceConditionRule to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new maintenanceConditionRule, or with status {@code 400 (Bad Request)} if the maintenanceConditionRule already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MaintenanceConditionRule> createMaintenanceConditionRule(
        @Valid @RequestBody MaintenanceConditionRule maintenanceConditionRule
    ) throws URISyntaxException {
        LOG.debug("REST request to save MaintenanceConditionRule : {}", maintenanceConditionRule);
        if (maintenanceConditionRule.getId() != null) {
            throw new BadRequestAlertException("A new maintenanceConditionRule cannot already have an ID", ENTITY_NAME, "idexists");
        }
        maintenanceConditionRule = maintenanceConditionRuleRepository.save(maintenanceConditionRule);
        return ResponseEntity.created(new URI("/api/maintenance-condition-rules/" + maintenanceConditionRule.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, maintenanceConditionRule.getId().toString()))
            .body(maintenanceConditionRule);
    }

    /**
     * {@code PUT  /maintenance-condition-rules/:id} : Updates an existing maintenanceConditionRule.
     *
     * @param id the id of the maintenanceConditionRule to save.
     * @param maintenanceConditionRule the maintenanceConditionRule to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated maintenanceConditionRule,
     * or with status {@code 400 (Bad Request)} if the maintenanceConditionRule is not valid,
     * or with status {@code 500 (Internal Server Error)} if the maintenanceConditionRule couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MaintenanceConditionRule> updateMaintenanceConditionRule(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody MaintenanceConditionRule maintenanceConditionRule
    ) throws URISyntaxException {
        LOG.debug("REST request to update MaintenanceConditionRule : {}, {}", id, maintenanceConditionRule);
        if (maintenanceConditionRule.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, maintenanceConditionRule.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!maintenanceConditionRuleRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        maintenanceConditionRule.setIsPersisted();
        maintenanceConditionRule = maintenanceConditionRuleRepository.save(maintenanceConditionRule);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, maintenanceConditionRule.getId().toString()))
            .body(maintenanceConditionRule);
    }

    /**
     * {@code PATCH  /maintenance-condition-rules/:id} : Partial updates given fields of an existing maintenanceConditionRule, field will ignore if it is null
     *
     * @param id the id of the maintenanceConditionRule to save.
     * @param maintenanceConditionRule the maintenanceConditionRule to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated maintenanceConditionRule,
     * or with status {@code 400 (Bad Request)} if the maintenanceConditionRule is not valid,
     * or with status {@code 404 (Not Found)} if the maintenanceConditionRule is not found,
     * or with status {@code 500 (Internal Server Error)} if the maintenanceConditionRule couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MaintenanceConditionRule> partialUpdateMaintenanceConditionRule(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody MaintenanceConditionRule maintenanceConditionRule
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update MaintenanceConditionRule : {}, {}", id, maintenanceConditionRule);
        if (maintenanceConditionRule.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, maintenanceConditionRule.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!maintenanceConditionRuleRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MaintenanceConditionRule> result = maintenanceConditionRuleRepository
            .findById(maintenanceConditionRule.getId())
            .map(existingMaintenanceConditionRule -> {
                updateIfPresent(existingMaintenanceConditionRule::setRuleCode, maintenanceConditionRule.getRuleCode());
                updateIfPresent(existingMaintenanceConditionRule::setName, maintenanceConditionRule.getName());
                updateIfPresent(existingMaintenanceConditionRule::setMonitoredParameter, maintenanceConditionRule.getMonitoredParameter());
                updateIfPresent(existingMaintenanceConditionRule::setComparisonOperator, maintenanceConditionRule.getComparisonOperator());
                updateIfPresent(existingMaintenanceConditionRule::setThresholdValue, maintenanceConditionRule.getThresholdValue());
                updateIfPresent(
                    existingMaintenanceConditionRule::setUpperThresholdValue,
                    maintenanceConditionRule.getUpperThresholdValue()
                );
                updateIfPresent(existingMaintenanceConditionRule::setPersistenceMinutes, maintenanceConditionRule.getPersistenceMinutes());
                updateIfPresent(existingMaintenanceConditionRule::setEnabled, maintenanceConditionRule.getEnabled());
                updateIfPresent(existingMaintenanceConditionRule::setMemo, maintenanceConditionRule.getMemo());
                updateIfPresent(existingMaintenanceConditionRule::setCreatedBy, maintenanceConditionRule.getCreatedBy());
                updateIfPresent(existingMaintenanceConditionRule::setCreatedDate, maintenanceConditionRule.getCreatedDate());
                updateIfPresent(existingMaintenanceConditionRule::setLastModifiedBy, maintenanceConditionRule.getLastModifiedBy());
                updateIfPresent(existingMaintenanceConditionRule::setLastModifiedDate, maintenanceConditionRule.getLastModifiedDate());

                return existingMaintenanceConditionRule;
            })
            .map(maintenanceConditionRuleRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, maintenanceConditionRule.getId().toString())
        );
    }

    /**
     * {@code GET  /maintenance-condition-rules} : get all the Maintenance Condition Rules.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Maintenance Condition Rules in body.
     */
    @GetMapping("")
    public List<MaintenanceConditionRule> getAllMaintenanceConditionRules(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all MaintenanceConditionRules");
        if (eagerload) {
            return maintenanceConditionRuleRepository.findAllWithEagerRelationships();
        } else {
            return maintenanceConditionRuleRepository.findAll();
        }
    }

    /**
     * {@code GET  /maintenance-condition-rules/:id} : get the "id" maintenanceConditionRule.
     *
     * @param id the id of the maintenanceConditionRule to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the maintenanceConditionRule, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MaintenanceConditionRule> getMaintenanceConditionRule(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MaintenanceConditionRule : {}", id);
        Optional<MaintenanceConditionRule> maintenanceConditionRule = maintenanceConditionRuleRepository.findOneWithEagerRelationships(id);
        return ResponseUtil.wrapOrNotFound(maintenanceConditionRule);
    }

    /**
     * {@code DELETE  /maintenance-condition-rules/:id} : delete the "id" maintenanceConditionRule.
     *
     * @param id the id of the maintenanceConditionRule to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMaintenanceConditionRule(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MaintenanceConditionRule : {}", id);
        maintenanceConditionRuleRepository.deleteById(id);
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
