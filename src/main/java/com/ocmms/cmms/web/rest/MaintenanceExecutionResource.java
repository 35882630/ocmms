package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.domain.MaintenanceExecution;
import com.ocmms.cmms.repository.MaintenanceExecutionRepository;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.MaintenanceExecution}.
 */
@RestController
@RequestMapping("/api/maintenance-executions")
@Transactional(rollbackFor = Exception.class)
public class MaintenanceExecutionResource {

    private static final Logger LOG = LoggerFactory.getLogger(MaintenanceExecutionResource.class);

    private static final String ENTITY_NAME = "maintenanceExecution";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final MaintenanceExecutionRepository maintenanceExecutionRepository;

    public MaintenanceExecutionResource(MaintenanceExecutionRepository maintenanceExecutionRepository) {
        this.maintenanceExecutionRepository = maintenanceExecutionRepository;
    }

    /**
     * {@code POST  /maintenance-executions} : Create a new maintenanceExecution.
     *
     * @param maintenanceExecution the maintenanceExecution to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new maintenanceExecution, or with status {@code 400 (Bad Request)} if the maintenanceExecution already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MaintenanceExecution> createMaintenanceExecution(@Valid @RequestBody MaintenanceExecution maintenanceExecution)
        throws URISyntaxException {
        LOG.debug("REST request to save MaintenanceExecution : {}", maintenanceExecution);
        if (maintenanceExecution.getId() != null) {
            throw new BadRequestAlertException("A new maintenanceExecution cannot already have an ID", ENTITY_NAME, "idexists");
        }
        maintenanceExecution = maintenanceExecutionRepository.save(maintenanceExecution);
        return ResponseEntity.created(new URI("/api/maintenance-executions/" + maintenanceExecution.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, maintenanceExecution.getId().toString()))
            .body(maintenanceExecution);
    }

    /**
     * {@code PUT  /maintenance-executions/:id} : Updates an existing maintenanceExecution.
     *
     * @param id the id of the maintenanceExecution to save.
     * @param maintenanceExecution the maintenanceExecution to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated maintenanceExecution,
     * or with status {@code 400 (Bad Request)} if the maintenanceExecution is not valid,
     * or with status {@code 500 (Internal Server Error)} if the maintenanceExecution couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MaintenanceExecution> updateMaintenanceExecution(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody MaintenanceExecution maintenanceExecution
    ) throws URISyntaxException {
        LOG.debug("REST request to update MaintenanceExecution : {}, {}", id, maintenanceExecution);
        if (maintenanceExecution.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, maintenanceExecution.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!maintenanceExecutionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        maintenanceExecution.setIsPersisted();
        maintenanceExecution = maintenanceExecutionRepository.save(maintenanceExecution);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, maintenanceExecution.getId().toString()))
            .body(maintenanceExecution);
    }

    /**
     * {@code PATCH  /maintenance-executions/:id} : Partial updates given fields of an existing maintenanceExecution, field will ignore if it is null
     *
     * @param id the id of the maintenanceExecution to save.
     * @param maintenanceExecution the maintenanceExecution to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated maintenanceExecution,
     * or with status {@code 400 (Bad Request)} if the maintenanceExecution is not valid,
     * or with status {@code 404 (Not Found)} if the maintenanceExecution is not found,
     * or with status {@code 500 (Internal Server Error)} if the maintenanceExecution couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MaintenanceExecution> partialUpdateMaintenanceExecution(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody MaintenanceExecution maintenanceExecution
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update MaintenanceExecution : {}, {}", id, maintenanceExecution);
        if (maintenanceExecution.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, maintenanceExecution.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!maintenanceExecutionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MaintenanceExecution> result = maintenanceExecutionRepository
            .findById(maintenanceExecution.getId())
            .map(existingMaintenanceExecution -> {
                updateIfPresent(existingMaintenanceExecution::setExecutionCode, maintenanceExecution.getExecutionCode());
                updateIfPresent(existingMaintenanceExecution::setStatus, maintenanceExecution.getStatus());
                updateIfPresent(existingMaintenanceExecution::setResult, maintenanceExecution.getResult());
                updateIfPresent(existingMaintenanceExecution::setActualStart, maintenanceExecution.getActualStart());
                updateIfPresent(existingMaintenanceExecution::setActualFinish, maintenanceExecution.getActualFinish());
                updateIfPresent(existingMaintenanceExecution::setFindings, maintenanceExecution.getFindings());
                updateIfPresent(existingMaintenanceExecution::setWorkPerformed, maintenanceExecution.getWorkPerformed());
                updateIfPresent(existingMaintenanceExecution::setDowntimeMinutes, maintenanceExecution.getDowntimeMinutes());
                updateIfPresent(existingMaintenanceExecution::setLaborHours, maintenanceExecution.getLaborHours());
                updateIfPresent(existingMaintenanceExecution::setTotalCost, maintenanceExecution.getTotalCost());
                updateIfPresent(existingMaintenanceExecution::setFollowUpRequired, maintenanceExecution.getFollowUpRequired());
                updateIfPresent(existingMaintenanceExecution::setFollowUpDescription, maintenanceExecution.getFollowUpDescription());
                updateIfPresent(existingMaintenanceExecution::setSignoffNotes, maintenanceExecution.getSignoffNotes());
                updateIfPresent(existingMaintenanceExecution::setCreatedBy, maintenanceExecution.getCreatedBy());
                updateIfPresent(existingMaintenanceExecution::setCreatedDate, maintenanceExecution.getCreatedDate());
                updateIfPresent(existingMaintenanceExecution::setLastModifiedBy, maintenanceExecution.getLastModifiedBy());
                updateIfPresent(existingMaintenanceExecution::setLastModifiedDate, maintenanceExecution.getLastModifiedDate());

                return existingMaintenanceExecution;
            })
            .map(maintenanceExecutionRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, maintenanceExecution.getId().toString())
        );
    }

    /**
     * {@code GET  /maintenance-executions} : get all the Maintenance Executions.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Maintenance Executions in body.
     */
    @GetMapping("")
    public List<MaintenanceExecution> getAllMaintenanceExecutions(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all MaintenanceExecutions");
        if (eagerload) {
            return maintenanceExecutionRepository.findAllWithEagerRelationships();
        } else {
            return maintenanceExecutionRepository.findAll();
        }
    }

    /**
     * {@code GET  /maintenance-executions/:id} : get the "id" maintenanceExecution.
     *
     * @param id the id of the maintenanceExecution to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the maintenanceExecution, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MaintenanceExecution> getMaintenanceExecution(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MaintenanceExecution : {}", id);
        Optional<MaintenanceExecution> maintenanceExecution = maintenanceExecutionRepository.findOneWithEagerRelationships(id);
        return ResponseUtil.wrapOrNotFound(maintenanceExecution);
    }

    /**
     * {@code DELETE  /maintenance-executions/:id} : delete the "id" maintenanceExecution.
     *
     * @param id the id of the maintenanceExecution to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMaintenanceExecution(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MaintenanceExecution : {}", id);
        maintenanceExecutionRepository.deleteById(id);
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
