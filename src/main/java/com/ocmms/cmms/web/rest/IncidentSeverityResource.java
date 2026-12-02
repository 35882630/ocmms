package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.IncidentSeverityRepository;
import com.ocmms.cmms.service.IncidentSeverityQueryService;
import com.ocmms.cmms.service.IncidentSeverityService;
import com.ocmms.cmms.service.criteria.IncidentSeverityCriteria;
import com.ocmms.cmms.service.dto.IncidentSeverityDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.IncidentSeverity}.
 */
@RestController
@RequestMapping("/api/incident-severities")
public class IncidentSeverityResource {

    private static final Logger LOG = LoggerFactory.getLogger(IncidentSeverityResource.class);

    private static final String ENTITY_NAME = "incidentSeverity";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final IncidentSeverityService incidentSeverityService;

    private final IncidentSeverityRepository incidentSeverityRepository;

    private final IncidentSeverityQueryService incidentSeverityQueryService;

    public IncidentSeverityResource(
        IncidentSeverityService incidentSeverityService,
        IncidentSeverityRepository incidentSeverityRepository,
        IncidentSeverityQueryService incidentSeverityQueryService
    ) {
        this.incidentSeverityService = incidentSeverityService;
        this.incidentSeverityRepository = incidentSeverityRepository;
        this.incidentSeverityQueryService = incidentSeverityQueryService;
    }

    /**
     * {@code POST  /incident-severities} : Create a new incidentSeverity.
     *
     * @param incidentSeverityDTO the incidentSeverityDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new incidentSeverityDTO, or with status {@code 400 (Bad Request)} if the incidentSeverity already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<IncidentSeverityDTO> createIncidentSeverity(@RequestBody IncidentSeverityDTO incidentSeverityDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save IncidentSeverity : {}", incidentSeverityDTO);
        if (incidentSeverityDTO.getId() != null) {
            throw new BadRequestAlertException("A new incidentSeverity cannot already have an ID", ENTITY_NAME, "idexists");
        }
        incidentSeverityDTO = incidentSeverityService.save(incidentSeverityDTO);
        return ResponseEntity.created(new URI("/api/incident-severities/" + incidentSeverityDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, incidentSeverityDTO.getId().toString()))
            .body(incidentSeverityDTO);
    }

    /**
     * {@code PUT  /incident-severities/:id} : Updates an existing incidentSeverity.
     *
     * @param id the id of the incidentSeverityDTO to save.
     * @param incidentSeverityDTO the incidentSeverityDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated incidentSeverityDTO,
     * or with status {@code 400 (Bad Request)} if the incidentSeverityDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the incidentSeverityDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<IncidentSeverityDTO> updateIncidentSeverity(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody IncidentSeverityDTO incidentSeverityDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update IncidentSeverity : {}, {}", id, incidentSeverityDTO);
        if (incidentSeverityDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, incidentSeverityDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!incidentSeverityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        incidentSeverityDTO = incidentSeverityService.update(incidentSeverityDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, incidentSeverityDTO.getId().toString()))
            .body(incidentSeverityDTO);
    }

    /**
     * {@code PATCH  /incident-severities/:id} : Partial updates given fields of an existing incidentSeverity, field will ignore if it is null
     *
     * @param id the id of the incidentSeverityDTO to save.
     * @param incidentSeverityDTO the incidentSeverityDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated incidentSeverityDTO,
     * or with status {@code 400 (Bad Request)} if the incidentSeverityDTO is not valid,
     * or with status {@code 404 (Not Found)} if the incidentSeverityDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the incidentSeverityDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<IncidentSeverityDTO> partialUpdateIncidentSeverity(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody IncidentSeverityDTO incidentSeverityDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update IncidentSeverity : {}, {}", id, incidentSeverityDTO);
        if (incidentSeverityDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, incidentSeverityDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!incidentSeverityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<IncidentSeverityDTO> result = incidentSeverityService.partialUpdate(incidentSeverityDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, incidentSeverityDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /incident-severities} : get all the Incident Severities.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Incident Severities in body.
     */
    @GetMapping("")
    public ResponseEntity<List<IncidentSeverityDTO>> getAllIncidentSeverities(
        IncidentSeverityCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get IncidentSeverities by criteria: {}", criteria);

        Page<IncidentSeverityDTO> page = incidentSeverityQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /incident-severities/count} : count all the incidentSeverities.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countIncidentSeverities(IncidentSeverityCriteria criteria) {
        LOG.debug("REST request to count IncidentSeverities by criteria: {}", criteria);
        return ResponseEntity.ok().body(incidentSeverityQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /incident-severities/:id} : get the "id" incidentSeverity.
     *
     * @param id the id of the incidentSeverityDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the incidentSeverityDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<IncidentSeverityDTO> getIncidentSeverity(@PathVariable("id") Long id) {
        LOG.debug("REST request to get IncidentSeverity : {}", id);
        Optional<IncidentSeverityDTO> incidentSeverityDTO = incidentSeverityService.findOne(id);
        return ResponseUtil.wrapOrNotFound(incidentSeverityDTO);
    }

    /**
     * {@code DELETE  /incident-severities/:id} : delete the "id" incidentSeverity.
     *
     * @param id the id of the incidentSeverityDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteIncidentSeverity(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete IncidentSeverity : {}", id);
        incidentSeverityService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
