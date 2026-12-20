package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.domain.InspectionStandard;
import com.ocmms.cmms.repository.InspectionStandardRepository;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.InspectionStandard}.
 */
@RestController
@RequestMapping("/api/inspection-standards")
@Transactional(rollbackFor = Exception.class)
public class InspectionStandardResource {

    private static final Logger LOG = LoggerFactory.getLogger(InspectionStandardResource.class);

    private static final String ENTITY_NAME = "inspectionStandard";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final InspectionStandardRepository inspectionStandardRepository;

    public InspectionStandardResource(InspectionStandardRepository inspectionStandardRepository) {
        this.inspectionStandardRepository = inspectionStandardRepository;
    }

    /**
     * {@code POST  /inspection-standards} : Create a new inspectionStandard.
     *
     * @param inspectionStandard the inspectionStandard to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new inspectionStandard, or with status {@code 400 (Bad Request)} if the inspectionStandard already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<InspectionStandard> createInspectionStandard(@Valid @RequestBody InspectionStandard inspectionStandard)
        throws URISyntaxException {
        LOG.debug("REST request to save InspectionStandard : {}", inspectionStandard);
        if (inspectionStandard.getId() != null) {
            throw new BadRequestAlertException("A new inspectionStandard cannot already have an ID", ENTITY_NAME, "idexists");
        }
        inspectionStandard = inspectionStandardRepository.save(inspectionStandard);
        return ResponseEntity.created(new URI("/api/inspection-standards/" + inspectionStandard.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, inspectionStandard.getId().toString()))
            .body(inspectionStandard);
    }

    /**
     * {@code PUT  /inspection-standards/:id} : Updates an existing inspectionStandard.
     *
     * @param id the id of the inspectionStandard to save.
     * @param inspectionStandard the inspectionStandard to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated inspectionStandard,
     * or with status {@code 400 (Bad Request)} if the inspectionStandard is not valid,
     * or with status {@code 500 (Internal Server Error)} if the inspectionStandard couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<InspectionStandard> updateInspectionStandard(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody InspectionStandard inspectionStandard
    ) throws URISyntaxException {
        LOG.debug("REST request to update InspectionStandard : {}, {}", id, inspectionStandard);
        if (inspectionStandard.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, inspectionStandard.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!inspectionStandardRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        inspectionStandard.setIsPersisted();
        inspectionStandard = inspectionStandardRepository.save(inspectionStandard);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, inspectionStandard.getId().toString()))
            .body(inspectionStandard);
    }

    /**
     * {@code PATCH  /inspection-standards/:id} : Partial updates given fields of an existing inspectionStandard, field will ignore if it is null
     *
     * @param id the id of the inspectionStandard to save.
     * @param inspectionStandard the inspectionStandard to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated inspectionStandard,
     * or with status {@code 400 (Bad Request)} if the inspectionStandard is not valid,
     * or with status {@code 404 (Not Found)} if the inspectionStandard is not found,
     * or with status {@code 500 (Internal Server Error)} if the inspectionStandard couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<InspectionStandard> partialUpdateInspectionStandard(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody InspectionStandard inspectionStandard
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update InspectionStandard : {}, {}", id, inspectionStandard);
        if (inspectionStandard.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, inspectionStandard.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!inspectionStandardRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<InspectionStandard> result = inspectionStandardRepository
            .findById(inspectionStandard.getId())
            .map(existingInspectionStandard -> {
                updateIfPresent(existingInspectionStandard::setStandardCode, inspectionStandard.getStandardCode());
                updateIfPresent(existingInspectionStandard::setName, inspectionStandard.getName());
                updateIfPresent(existingInspectionStandard::setVersion, inspectionStandard.getVersion());
                updateIfPresent(existingInspectionStandard::setStatus, inspectionStandard.getStatus());
                updateIfPresent(existingInspectionStandard::setDescription, inspectionStandard.getDescription());
                updateIfPresent(existingInspectionStandard::setFrequencyValue, inspectionStandard.getFrequencyValue());
                updateIfPresent(existingInspectionStandard::setFrequencyUnit, inspectionStandard.getFrequencyUnit());
                updateIfPresent(existingInspectionStandard::setValidFrom, inspectionStandard.getValidFrom());
                updateIfPresent(existingInspectionStandard::setValidTo, inspectionStandard.getValidTo());
                updateIfPresent(existingInspectionStandard::setApprovedAt, inspectionStandard.getApprovedAt());
                updateIfPresent(existingInspectionStandard::setNotes, inspectionStandard.getNotes());
                updateIfPresent(existingInspectionStandard::setCreatedBy, inspectionStandard.getCreatedBy());
                updateIfPresent(existingInspectionStandard::setCreatedDate, inspectionStandard.getCreatedDate());
                updateIfPresent(existingInspectionStandard::setLastModifiedBy, inspectionStandard.getLastModifiedBy());
                updateIfPresent(existingInspectionStandard::setLastModifiedDate, inspectionStandard.getLastModifiedDate());

                return existingInspectionStandard;
            })
            .map(inspectionStandardRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, inspectionStandard.getId().toString())
        );
    }

    /**
     * {@code GET  /inspection-standards} : get all the Inspection Standards.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Inspection Standards in body.
     */
    @GetMapping("")
    public List<InspectionStandard> getAllInspectionStandards() {
        LOG.debug("REST request to get all InspectionStandards");
        return inspectionStandardRepository.findAll();
    }

    /**
     * {@code GET  /inspection-standards/:id} : get the "id" inspectionStandard.
     *
     * @param id the id of the inspectionStandard to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the inspectionStandard, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<InspectionStandard> getInspectionStandard(@PathVariable("id") Long id) {
        LOG.debug("REST request to get InspectionStandard : {}", id);
        Optional<InspectionStandard> inspectionStandard = inspectionStandardRepository.findById(id);
        return ResponseUtil.wrapOrNotFound(inspectionStandard);
    }

    /**
     * {@code DELETE  /inspection-standards/:id} : delete the "id" inspectionStandard.
     *
     * @param id the id of the inspectionStandard to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInspectionStandard(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete InspectionStandard : {}", id);
        inspectionStandardRepository.deleteById(id);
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
