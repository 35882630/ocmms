package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.ObservationStatusRepository;
import com.ocmms.cmms.service.ObservationStatusQueryService;
import com.ocmms.cmms.service.ObservationStatusService;
import com.ocmms.cmms.service.criteria.ObservationStatusCriteria;
import com.ocmms.cmms.service.dto.ObservationStatusDTO;
import com.ocmms.cmms.web.rest.errors.BadRequestAlertException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.ocmms.cmms.domain.ObservationStatus}.
 */
@RestController
@RequestMapping("/api/observation-statuses")
public class ObservationStatusResource {

    private static final Logger LOG = LoggerFactory.getLogger(ObservationStatusResource.class);

    private static final String ENTITY_NAME = "observationStatus";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final ObservationStatusService observationStatusService;

    private final ObservationStatusRepository observationStatusRepository;

    private final ObservationStatusQueryService observationStatusQueryService;

    public ObservationStatusResource(
        ObservationStatusService observationStatusService,
        ObservationStatusRepository observationStatusRepository,
        ObservationStatusQueryService observationStatusQueryService
    ) {
        this.observationStatusService = observationStatusService;
        this.observationStatusRepository = observationStatusRepository;
        this.observationStatusQueryService = observationStatusQueryService;
    }

    /**
     * {@code POST  /observation-statuses} : Create a new observationStatus.
     *
     * @param observationStatusDTO the observationStatusDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new observationStatusDTO, or with status {@code 400 (Bad Request)} if the observationStatus already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ObservationStatusDTO> createObservationStatus(@RequestBody ObservationStatusDTO observationStatusDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save ObservationStatus : {}", observationStatusDTO);
        if (observationStatusDTO.getId() != null) {
            throw new BadRequestAlertException("A new observationStatus cannot already have an ID", ENTITY_NAME, "idexists");
        }
        observationStatusDTO = observationStatusService.save(observationStatusDTO);
        return ResponseEntity.created(new URI("/api/observation-statuses/" + observationStatusDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, observationStatusDTO.getId().toString()))
            .body(observationStatusDTO);
    }

    /**
     * {@code PUT  /observation-statuses/:id} : Updates an existing observationStatus.
     *
     * @param id the id of the observationStatusDTO to save.
     * @param observationStatusDTO the observationStatusDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated observationStatusDTO,
     * or with status {@code 400 (Bad Request)} if the observationStatusDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the observationStatusDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ObservationStatusDTO> updateObservationStatus(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ObservationStatusDTO observationStatusDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ObservationStatus : {}, {}", id, observationStatusDTO);
        if (observationStatusDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, observationStatusDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!observationStatusRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        observationStatusDTO = observationStatusService.update(observationStatusDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, observationStatusDTO.getId().toString()))
            .body(observationStatusDTO);
    }

    /**
     * {@code PATCH  /observation-statuses/:id} : Partial updates given fields of an existing observationStatus, field will ignore if it is null
     *
     * @param id the id of the observationStatusDTO to save.
     * @param observationStatusDTO the observationStatusDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated observationStatusDTO,
     * or with status {@code 400 (Bad Request)} if the observationStatusDTO is not valid,
     * or with status {@code 404 (Not Found)} if the observationStatusDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the observationStatusDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ObservationStatusDTO> partialUpdateObservationStatus(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ObservationStatusDTO observationStatusDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ObservationStatus : {}, {}", id, observationStatusDTO);
        if (observationStatusDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, observationStatusDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!observationStatusRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ObservationStatusDTO> result = observationStatusService.partialUpdate(observationStatusDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, observationStatusDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /observation-statuses} : get all the Observation Statuses.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Observation Statuses in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ObservationStatusDTO>> getAllObservationStatuses(
        ObservationStatusCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get ObservationStatuses by criteria: {}", criteria);

        Page<ObservationStatusDTO> page = observationStatusQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /observation-statuses/count} : count all the observationStatuses.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countObservationStatuses(ObservationStatusCriteria criteria) {
        LOG.debug("REST request to count ObservationStatuses by criteria: {}", criteria);
        return ResponseEntity.ok().body(observationStatusQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /observation-statuses/:id} : get the "id" observationStatus.
     *
     * @param id the id of the observationStatusDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the observationStatusDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ObservationStatusDTO> getObservationStatus(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ObservationStatus : {}", id);
        Optional<ObservationStatusDTO> observationStatusDTO = observationStatusService.findOne(id);
        return ResponseUtil.wrapOrNotFound(observationStatusDTO);
    }

    /**
     * {@code DELETE  /observation-statuses/:id} : delete the "id" observationStatus.
     *
     * @param id the id of the observationStatusDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteObservationStatus(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ObservationStatus : {}", id);
        observationStatusService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
