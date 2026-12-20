package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.domain.MaintenanceStandard;
import com.ocmms.cmms.repository.MaintenanceStandardRepository;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.MaintenanceStandard}.
 */
@RestController
@RequestMapping("/api/maintenance-standards")
@Transactional(rollbackFor = Exception.class)
public class MaintenanceStandardResource {

    private static final Logger LOG = LoggerFactory.getLogger(MaintenanceStandardResource.class);

    private static final String ENTITY_NAME = "maintenanceStandard";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final MaintenanceStandardRepository maintenanceStandardRepository;

    public MaintenanceStandardResource(MaintenanceStandardRepository maintenanceStandardRepository) {
        this.maintenanceStandardRepository = maintenanceStandardRepository;
    }

    /**
     * {@code POST  /maintenance-standards} : Create a new maintenanceStandard.
     *
     * @param maintenanceStandard the maintenanceStandard to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new maintenanceStandard, or with status {@code 400 (Bad Request)} if the maintenanceStandard already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MaintenanceStandard> createMaintenanceStandard(@Valid @RequestBody MaintenanceStandard maintenanceStandard)
        throws URISyntaxException {
        LOG.debug("REST request to save MaintenanceStandard : {}", maintenanceStandard);
        if (maintenanceStandard.getId() != null) {
            throw new BadRequestAlertException("A new maintenanceStandard cannot already have an ID", ENTITY_NAME, "idexists");
        }
        maintenanceStandard = maintenanceStandardRepository.save(maintenanceStandard);
        return ResponseEntity.created(new URI("/api/maintenance-standards/" + maintenanceStandard.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, maintenanceStandard.getId().toString()))
            .body(maintenanceStandard);
    }

    /**
     * {@code PUT  /maintenance-standards/:id} : Updates an existing maintenanceStandard.
     *
     * @param id the id of the maintenanceStandard to save.
     * @param maintenanceStandard the maintenanceStandard to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated maintenanceStandard,
     * or with status {@code 400 (Bad Request)} if the maintenanceStandard is not valid,
     * or with status {@code 500 (Internal Server Error)} if the maintenanceStandard couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MaintenanceStandard> updateMaintenanceStandard(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody MaintenanceStandard maintenanceStandard
    ) throws URISyntaxException {
        LOG.debug("REST request to update MaintenanceStandard : {}, {}", id, maintenanceStandard);
        if (maintenanceStandard.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, maintenanceStandard.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!maintenanceStandardRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        maintenanceStandard.setIsPersisted();
        maintenanceStandard = maintenanceStandardRepository.save(maintenanceStandard);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, maintenanceStandard.getId().toString()))
            .body(maintenanceStandard);
    }

    /**
     * {@code PATCH  /maintenance-standards/:id} : Partial updates given fields of an existing maintenanceStandard, field will ignore if it is null
     *
     * @param id the id of the maintenanceStandard to save.
     * @param maintenanceStandard the maintenanceStandard to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated maintenanceStandard,
     * or with status {@code 400 (Bad Request)} if the maintenanceStandard is not valid,
     * or with status {@code 404 (Not Found)} if the maintenanceStandard is not found,
     * or with status {@code 500 (Internal Server Error)} if the maintenanceStandard couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MaintenanceStandard> partialUpdateMaintenanceStandard(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody MaintenanceStandard maintenanceStandard
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update MaintenanceStandard : {}, {}", id, maintenanceStandard);
        if (maintenanceStandard.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, maintenanceStandard.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!maintenanceStandardRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MaintenanceStandard> result = maintenanceStandardRepository
            .findById(maintenanceStandard.getId())
            .map(existingMaintenanceStandard -> {
                updateIfPresent(existingMaintenanceStandard::setStandardCode, maintenanceStandard.getStandardCode());
                updateIfPresent(existingMaintenanceStandard::setName, maintenanceStandard.getName());
                updateIfPresent(existingMaintenanceStandard::setVersion, maintenanceStandard.getVersion());
                updateIfPresent(existingMaintenanceStandard::setStrategy, maintenanceStandard.getStrategy());
                updateIfPresent(existingMaintenanceStandard::setStatus, maintenanceStandard.getStatus());
                updateIfPresent(existingMaintenanceStandard::setDescription, maintenanceStandard.getDescription());
                updateIfPresent(existingMaintenanceStandard::setIntervalValue, maintenanceStandard.getIntervalValue());
                updateIfPresent(existingMaintenanceStandard::setIntervalUnit, maintenanceStandard.getIntervalUnit());
                updateIfPresent(existingMaintenanceStandard::setRecommendedAction, maintenanceStandard.getRecommendedAction());
                updateIfPresent(existingMaintenanceStandard::setValidFrom, maintenanceStandard.getValidFrom());
                updateIfPresent(existingMaintenanceStandard::setValidTo, maintenanceStandard.getValidTo());
                updateIfPresent(existingMaintenanceStandard::setApprovedAt, maintenanceStandard.getApprovedAt());
                updateIfPresent(existingMaintenanceStandard::setNotes, maintenanceStandard.getNotes());
                updateIfPresent(existingMaintenanceStandard::setCreatedBy, maintenanceStandard.getCreatedBy());
                updateIfPresent(existingMaintenanceStandard::setCreatedDate, maintenanceStandard.getCreatedDate());
                updateIfPresent(existingMaintenanceStandard::setLastModifiedBy, maintenanceStandard.getLastModifiedBy());
                updateIfPresent(existingMaintenanceStandard::setLastModifiedDate, maintenanceStandard.getLastModifiedDate());

                return existingMaintenanceStandard;
            })
            .map(maintenanceStandardRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, maintenanceStandard.getId().toString())
        );
    }

    /**
     * {@code GET  /maintenance-standards} : get all the Maintenance Standards.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Maintenance Standards in body.
     */
    @GetMapping("")
    public List<MaintenanceStandard> getAllMaintenanceStandards() {
        LOG.debug("REST request to get all MaintenanceStandards");
        return maintenanceStandardRepository.findAll();
    }

    /**
     * {@code GET  /maintenance-standards/:id} : get the "id" maintenanceStandard.
     *
     * @param id the id of the maintenanceStandard to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the maintenanceStandard, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MaintenanceStandard> getMaintenanceStandard(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MaintenanceStandard : {}", id);
        Optional<MaintenanceStandard> maintenanceStandard = maintenanceStandardRepository.findById(id);
        return ResponseUtil.wrapOrNotFound(maintenanceStandard);
    }

    /**
     * {@code DELETE  /maintenance-standards/:id} : delete the "id" maintenanceStandard.
     *
     * @param id the id of the maintenanceStandard to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMaintenanceStandard(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MaintenanceStandard : {}", id);
        maintenanceStandardRepository.deleteById(id);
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
