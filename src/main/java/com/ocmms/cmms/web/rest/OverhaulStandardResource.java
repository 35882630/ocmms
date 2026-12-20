package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.domain.OverhaulStandard;
import com.ocmms.cmms.repository.OverhaulStandardRepository;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.OverhaulStandard}.
 */
@RestController
@RequestMapping("/api/overhaul-standards")
@Transactional(rollbackFor = Exception.class)
public class OverhaulStandardResource {

    private static final Logger LOG = LoggerFactory.getLogger(OverhaulStandardResource.class);

    private static final String ENTITY_NAME = "overhaulStandard";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final OverhaulStandardRepository overhaulStandardRepository;

    public OverhaulStandardResource(OverhaulStandardRepository overhaulStandardRepository) {
        this.overhaulStandardRepository = overhaulStandardRepository;
    }

    /**
     * {@code POST  /overhaul-standards} : Create a new overhaulStandard.
     *
     * @param overhaulStandard the overhaulStandard to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new overhaulStandard, or with status {@code 400 (Bad Request)} if the overhaulStandard already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<OverhaulStandard> createOverhaulStandard(@Valid @RequestBody OverhaulStandard overhaulStandard)
        throws URISyntaxException {
        LOG.debug("REST request to save OverhaulStandard : {}", overhaulStandard);
        if (overhaulStandard.getId() != null) {
            throw new BadRequestAlertException("A new overhaulStandard cannot already have an ID", ENTITY_NAME, "idexists");
        }
        overhaulStandard = overhaulStandardRepository.save(overhaulStandard);
        return ResponseEntity.created(new URI("/api/overhaul-standards/" + overhaulStandard.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, overhaulStandard.getId().toString()))
            .body(overhaulStandard);
    }

    /**
     * {@code PUT  /overhaul-standards/:id} : Updates an existing overhaulStandard.
     *
     * @param id the id of the overhaulStandard to save.
     * @param overhaulStandard the overhaulStandard to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated overhaulStandard,
     * or with status {@code 400 (Bad Request)} if the overhaulStandard is not valid,
     * or with status {@code 500 (Internal Server Error)} if the overhaulStandard couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<OverhaulStandard> updateOverhaulStandard(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody OverhaulStandard overhaulStandard
    ) throws URISyntaxException {
        LOG.debug("REST request to update OverhaulStandard : {}, {}", id, overhaulStandard);
        if (overhaulStandard.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, overhaulStandard.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!overhaulStandardRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        overhaulStandard.setIsPersisted();
        overhaulStandard = overhaulStandardRepository.save(overhaulStandard);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, overhaulStandard.getId().toString()))
            .body(overhaulStandard);
    }

    /**
     * {@code PATCH  /overhaul-standards/:id} : Partial updates given fields of an existing overhaulStandard, field will ignore if it is null
     *
     * @param id the id of the overhaulStandard to save.
     * @param overhaulStandard the overhaulStandard to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated overhaulStandard,
     * or with status {@code 400 (Bad Request)} if the overhaulStandard is not valid,
     * or with status {@code 404 (Not Found)} if the overhaulStandard is not found,
     * or with status {@code 500 (Internal Server Error)} if the overhaulStandard couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<OverhaulStandard> partialUpdateOverhaulStandard(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody OverhaulStandard overhaulStandard
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update OverhaulStandard : {}, {}", id, overhaulStandard);
        if (overhaulStandard.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, overhaulStandard.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!overhaulStandardRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<OverhaulStandard> result = overhaulStandardRepository
            .findById(overhaulStandard.getId())
            .map(existingOverhaulStandard -> {
                updateIfPresent(existingOverhaulStandard::setStandardCode, overhaulStandard.getStandardCode());
                updateIfPresent(existingOverhaulStandard::setName, overhaulStandard.getName());
                updateIfPresent(existingOverhaulStandard::setVersion, overhaulStandard.getVersion());
                updateIfPresent(existingOverhaulStandard::setStatus, overhaulStandard.getStatus());
                updateIfPresent(existingOverhaulStandard::setScope, overhaulStandard.getScope());
                updateIfPresent(existingOverhaulStandard::setAcceptanceCriteria, overhaulStandard.getAcceptanceCriteria());
                updateIfPresent(existingOverhaulStandard::setSafetyRequirements, overhaulStandard.getSafetyRequirements());
                updateIfPresent(existingOverhaulStandard::setEstimatedDurationHours, overhaulStandard.getEstimatedDurationHours());
                updateIfPresent(existingOverhaulStandard::setValidFrom, overhaulStandard.getValidFrom());
                updateIfPresent(existingOverhaulStandard::setValidTo, overhaulStandard.getValidTo());
                updateIfPresent(existingOverhaulStandard::setApprovedAt, overhaulStandard.getApprovedAt());
                updateIfPresent(existingOverhaulStandard::setNotes, overhaulStandard.getNotes());
                updateIfPresent(existingOverhaulStandard::setCreatedBy, overhaulStandard.getCreatedBy());
                updateIfPresent(existingOverhaulStandard::setCreatedDate, overhaulStandard.getCreatedDate());
                updateIfPresent(existingOverhaulStandard::setLastModifiedBy, overhaulStandard.getLastModifiedBy());
                updateIfPresent(existingOverhaulStandard::setLastModifiedDate, overhaulStandard.getLastModifiedDate());

                return existingOverhaulStandard;
            })
            .map(overhaulStandardRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, overhaulStandard.getId().toString())
        );
    }

    /**
     * {@code GET  /overhaul-standards} : get all the Overhaul Standards.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Overhaul Standards in body.
     */
    @GetMapping("")
    public List<OverhaulStandard> getAllOverhaulStandards() {
        LOG.debug("REST request to get all OverhaulStandards");
        return overhaulStandardRepository.findAll();
    }

    /**
     * {@code GET  /overhaul-standards/:id} : get the "id" overhaulStandard.
     *
     * @param id the id of the overhaulStandard to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the overhaulStandard, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<OverhaulStandard> getOverhaulStandard(@PathVariable("id") Long id) {
        LOG.debug("REST request to get OverhaulStandard : {}", id);
        Optional<OverhaulStandard> overhaulStandard = overhaulStandardRepository.findById(id);
        return ResponseUtil.wrapOrNotFound(overhaulStandard);
    }

    /**
     * {@code DELETE  /overhaul-standards/:id} : delete the "id" overhaulStandard.
     *
     * @param id the id of the overhaulStandard to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOverhaulStandard(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete OverhaulStandard : {}", id);
        overhaulStandardRepository.deleteById(id);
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
