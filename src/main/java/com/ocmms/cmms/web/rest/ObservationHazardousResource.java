package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.ObservationHazardousRepository;
import com.ocmms.cmms.service.ObservationHazardousQueryService;
import com.ocmms.cmms.service.ObservationHazardousService;
import com.ocmms.cmms.service.criteria.ObservationHazardousCriteria;
import com.ocmms.cmms.service.dto.ObservationHazardousDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.ObservationHazardous}.
 */
@RestController
@RequestMapping("/api/observation-hazardous")
public class ObservationHazardousResource {

    private static final Logger LOG = LoggerFactory.getLogger(ObservationHazardousResource.class);

    private static final String ENTITY_NAME = "observationHazardous";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final ObservationHazardousService observationHazardousService;

    private final ObservationHazardousRepository observationHazardousRepository;

    private final ObservationHazardousQueryService observationHazardousQueryService;

    public ObservationHazardousResource(
        ObservationHazardousService observationHazardousService,
        ObservationHazardousRepository observationHazardousRepository,
        ObservationHazardousQueryService observationHazardousQueryService
    ) {
        this.observationHazardousService = observationHazardousService;
        this.observationHazardousRepository = observationHazardousRepository;
        this.observationHazardousQueryService = observationHazardousQueryService;
    }

    /**
     * {@code POST  /observation-hazardous} : Create a new observationHazardous.
     *
     * @param observationHazardousDTO the observationHazardousDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new observationHazardousDTO, or with status {@code 400 (Bad Request)} if the observationHazardous already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ObservationHazardousDTO> createObservationHazardous(@RequestBody ObservationHazardousDTO observationHazardousDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save ObservationHazardous : {}", observationHazardousDTO);
        if (observationHazardousDTO.getId() != null) {
            throw new BadRequestAlertException("A new observationHazardous cannot already have an ID", ENTITY_NAME, "idexists");
        }
        observationHazardousDTO = observationHazardousService.save(observationHazardousDTO);
        return ResponseEntity.created(new URI("/api/observation-hazardous/" + observationHazardousDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, observationHazardousDTO.getId().toString()))
            .body(observationHazardousDTO);
    }

    /**
     * {@code PUT  /observation-hazardous/:id} : Updates an existing observationHazardous.
     *
     * @param id the id of the observationHazardousDTO to save.
     * @param observationHazardousDTO the observationHazardousDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated observationHazardousDTO,
     * or with status {@code 400 (Bad Request)} if the observationHazardousDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the observationHazardousDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ObservationHazardousDTO> updateObservationHazardous(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ObservationHazardousDTO observationHazardousDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ObservationHazardous : {}, {}", id, observationHazardousDTO);
        if (observationHazardousDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, observationHazardousDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!observationHazardousRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        observationHazardousDTO = observationHazardousService.update(observationHazardousDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, observationHazardousDTO.getId().toString()))
            .body(observationHazardousDTO);
    }

    /**
     * {@code PATCH  /observation-hazardous/:id} : Partial updates given fields of an existing observationHazardous, field will ignore if it is null
     *
     * @param id the id of the observationHazardousDTO to save.
     * @param observationHazardousDTO the observationHazardousDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated observationHazardousDTO,
     * or with status {@code 400 (Bad Request)} if the observationHazardousDTO is not valid,
     * or with status {@code 404 (Not Found)} if the observationHazardousDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the observationHazardousDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ObservationHazardousDTO> partialUpdateObservationHazardous(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ObservationHazardousDTO observationHazardousDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ObservationHazardous : {}, {}", id, observationHazardousDTO);
        if (observationHazardousDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, observationHazardousDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!observationHazardousRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ObservationHazardousDTO> result = observationHazardousService.partialUpdate(observationHazardousDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, observationHazardousDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /observation-hazardous} : get all the Observation Hazardous.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Observation Hazardous in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ObservationHazardousDTO>> getAllObservationHazardouses(
        ObservationHazardousCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get ObservationHazardouses by criteria: {}", criteria);

        Page<ObservationHazardousDTO> page = observationHazardousQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /observation-hazardous/count} : count all the observationHazardouses.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countObservationHazardouses(ObservationHazardousCriteria criteria) {
        LOG.debug("REST request to count ObservationHazardouses by criteria: {}", criteria);
        return ResponseEntity.ok().body(observationHazardousQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /observation-hazardous/:id} : get the "id" observationHazardous.
     *
     * @param id the id of the observationHazardousDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the observationHazardousDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ObservationHazardousDTO> getObservationHazardous(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ObservationHazardous : {}", id);
        Optional<ObservationHazardousDTO> observationHazardousDTO = observationHazardousService.findOne(id);
        return ResponseUtil.wrapOrNotFound(observationHazardousDTO);
    }

    /**
     * {@code DELETE  /observation-hazardous/:id} : delete the "id" observationHazardous.
     *
     * @param id the id of the observationHazardousDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteObservationHazardous(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ObservationHazardous : {}", id);
        observationHazardousService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
