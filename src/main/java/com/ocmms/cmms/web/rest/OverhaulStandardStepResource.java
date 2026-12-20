package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.domain.OverhaulStandardStep;
import com.ocmms.cmms.repository.OverhaulStandardStepRepository;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.OverhaulStandardStep}.
 */
@RestController
@RequestMapping("/api/overhaul-standard-steps")
@Transactional(rollbackFor = Exception.class)
public class OverhaulStandardStepResource {

    private static final Logger LOG = LoggerFactory.getLogger(OverhaulStandardStepResource.class);

    private static final String ENTITY_NAME = "overhaulStandardStep";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final OverhaulStandardStepRepository overhaulStandardStepRepository;

    public OverhaulStandardStepResource(OverhaulStandardStepRepository overhaulStandardStepRepository) {
        this.overhaulStandardStepRepository = overhaulStandardStepRepository;
    }

    /**
     * {@code POST  /overhaul-standard-steps} : Create a new overhaulStandardStep.
     *
     * @param overhaulStandardStep the overhaulStandardStep to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new overhaulStandardStep, or with status {@code 400 (Bad Request)} if the overhaulStandardStep already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<OverhaulStandardStep> createOverhaulStandardStep(@Valid @RequestBody OverhaulStandardStep overhaulStandardStep)
        throws URISyntaxException {
        LOG.debug("REST request to save OverhaulStandardStep : {}", overhaulStandardStep);
        if (overhaulStandardStep.getId() != null) {
            throw new BadRequestAlertException("A new overhaulStandardStep cannot already have an ID", ENTITY_NAME, "idexists");
        }
        overhaulStandardStep = overhaulStandardStepRepository.save(overhaulStandardStep);
        return ResponseEntity.created(new URI("/api/overhaul-standard-steps/" + overhaulStandardStep.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, overhaulStandardStep.getId().toString()))
            .body(overhaulStandardStep);
    }

    /**
     * {@code PUT  /overhaul-standard-steps/:id} : Updates an existing overhaulStandardStep.
     *
     * @param id the id of the overhaulStandardStep to save.
     * @param overhaulStandardStep the overhaulStandardStep to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated overhaulStandardStep,
     * or with status {@code 400 (Bad Request)} if the overhaulStandardStep is not valid,
     * or with status {@code 500 (Internal Server Error)} if the overhaulStandardStep couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<OverhaulStandardStep> updateOverhaulStandardStep(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody OverhaulStandardStep overhaulStandardStep
    ) throws URISyntaxException {
        LOG.debug("REST request to update OverhaulStandardStep : {}, {}", id, overhaulStandardStep);
        if (overhaulStandardStep.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, overhaulStandardStep.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!overhaulStandardStepRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        overhaulStandardStep.setIsPersisted();
        overhaulStandardStep = overhaulStandardStepRepository.save(overhaulStandardStep);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, overhaulStandardStep.getId().toString()))
            .body(overhaulStandardStep);
    }

    /**
     * {@code PATCH  /overhaul-standard-steps/:id} : Partial updates given fields of an existing overhaulStandardStep, field will ignore if it is null
     *
     * @param id the id of the overhaulStandardStep to save.
     * @param overhaulStandardStep the overhaulStandardStep to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated overhaulStandardStep,
     * or with status {@code 400 (Bad Request)} if the overhaulStandardStep is not valid,
     * or with status {@code 404 (Not Found)} if the overhaulStandardStep is not found,
     * or with status {@code 500 (Internal Server Error)} if the overhaulStandardStep couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<OverhaulStandardStep> partialUpdateOverhaulStandardStep(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody OverhaulStandardStep overhaulStandardStep
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update OverhaulStandardStep : {}, {}", id, overhaulStandardStep);
        if (overhaulStandardStep.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, overhaulStandardStep.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!overhaulStandardStepRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<OverhaulStandardStep> result = overhaulStandardStepRepository
            .findById(overhaulStandardStep.getId())
            .map(existingOverhaulStandardStep -> {
                updateIfPresent(existingOverhaulStandardStep::setStepCode, overhaulStandardStep.getStepCode());
                updateIfPresent(existingOverhaulStandardStep::setSequenceNumber, overhaulStandardStep.getSequenceNumber());
                updateIfPresent(existingOverhaulStandardStep::setName, overhaulStandardStep.getName());
                updateIfPresent(existingOverhaulStandardStep::setDescription, overhaulStandardStep.getDescription());
                updateIfPresent(existingOverhaulStandardStep::setAcceptanceCriteria, overhaulStandardStep.getAcceptanceCriteria());
                updateIfPresent(existingOverhaulStandardStep::setMandatory, overhaulStandardStep.getMandatory());
                updateIfPresent(existingOverhaulStandardStep::setEstimatedDurationHours, overhaulStandardStep.getEstimatedDurationHours());
                updateIfPresent(existingOverhaulStandardStep::setCreatedBy, overhaulStandardStep.getCreatedBy());
                updateIfPresent(existingOverhaulStandardStep::setCreatedDate, overhaulStandardStep.getCreatedDate());
                updateIfPresent(existingOverhaulStandardStep::setLastModifiedBy, overhaulStandardStep.getLastModifiedBy());
                updateIfPresent(existingOverhaulStandardStep::setLastModifiedDate, overhaulStandardStep.getLastModifiedDate());

                return existingOverhaulStandardStep;
            })
            .map(overhaulStandardStepRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, overhaulStandardStep.getId().toString())
        );
    }

    /**
     * {@code GET  /overhaul-standard-steps} : get all the Overhaul Standard Steps.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Overhaul Standard Steps in body.
     */
    @GetMapping("")
    public List<OverhaulStandardStep> getAllOverhaulStandardSteps(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all OverhaulStandardSteps");
        if (eagerload) {
            return overhaulStandardStepRepository.findAllWithEagerRelationships();
        } else {
            return overhaulStandardStepRepository.findAll();
        }
    }

    /**
     * {@code GET  /overhaul-standard-steps/:id} : get the "id" overhaulStandardStep.
     *
     * @param id the id of the overhaulStandardStep to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the overhaulStandardStep, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<OverhaulStandardStep> getOverhaulStandardStep(@PathVariable("id") Long id) {
        LOG.debug("REST request to get OverhaulStandardStep : {}", id);
        Optional<OverhaulStandardStep> overhaulStandardStep = overhaulStandardStepRepository.findOneWithEagerRelationships(id);
        return ResponseUtil.wrapOrNotFound(overhaulStandardStep);
    }

    /**
     * {@code DELETE  /overhaul-standard-steps/:id} : delete the "id" overhaulStandardStep.
     *
     * @param id the id of the overhaulStandardStep to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOverhaulStandardStep(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete OverhaulStandardStep : {}", id);
        overhaulStandardStepRepository.deleteById(id);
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
