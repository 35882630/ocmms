package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.FunctionalLocationRepository;
import com.ocmms.cmms.service.FunctionalLocationQueryService;
import com.ocmms.cmms.service.FunctionalLocationService;
import com.ocmms.cmms.service.criteria.FunctionalLocationCriteria;
import com.ocmms.cmms.service.dto.FunctionalLocationDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.FunctionalLocation}.
 */
@RestController
@RequestMapping("/api/functional-locations")
public class FunctionalLocationResource {

    private static final Logger LOG = LoggerFactory.getLogger(FunctionalLocationResource.class);

    private static final String ENTITY_NAME = "functionalLocation";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final FunctionalLocationService functionalLocationService;

    private final FunctionalLocationRepository functionalLocationRepository;

    private final FunctionalLocationQueryService functionalLocationQueryService;

    public FunctionalLocationResource(
        FunctionalLocationService functionalLocationService,
        FunctionalLocationRepository functionalLocationRepository,
        FunctionalLocationQueryService functionalLocationQueryService
    ) {
        this.functionalLocationService = functionalLocationService;
        this.functionalLocationRepository = functionalLocationRepository;
        this.functionalLocationQueryService = functionalLocationQueryService;
    }

    /**
     * {@code POST  /functional-locations} : Create a new functionalLocation.
     *
     * @param functionalLocationDTO the functionalLocationDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new functionalLocationDTO, or with status {@code 400 (Bad Request)} if the functionalLocation already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<FunctionalLocationDTO> createFunctionalLocation(@RequestBody FunctionalLocationDTO functionalLocationDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save FunctionalLocation : {}", functionalLocationDTO);
        if (functionalLocationDTO.getId() != null) {
            throw new BadRequestAlertException("A new functionalLocation cannot already have an ID", ENTITY_NAME, "idexists");
        }
        functionalLocationDTO = functionalLocationService.save(functionalLocationDTO);
        return ResponseEntity.created(new URI("/api/functional-locations/" + functionalLocationDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, functionalLocationDTO.getId().toString()))
            .body(functionalLocationDTO);
    }

    /**
     * {@code PUT  /functional-locations/:id} : Updates an existing functionalLocation.
     *
     * @param id the id of the functionalLocationDTO to save.
     * @param functionalLocationDTO the functionalLocationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated functionalLocationDTO,
     * or with status {@code 400 (Bad Request)} if the functionalLocationDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the functionalLocationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<FunctionalLocationDTO> updateFunctionalLocation(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody FunctionalLocationDTO functionalLocationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update FunctionalLocation : {}, {}", id, functionalLocationDTO);
        if (functionalLocationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, functionalLocationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!functionalLocationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        functionalLocationDTO = functionalLocationService.update(functionalLocationDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, functionalLocationDTO.getId().toString()))
            .body(functionalLocationDTO);
    }

    /**
     * {@code PATCH  /functional-locations/:id} : Partial updates given fields of an existing functionalLocation, field will ignore if it is null
     *
     * @param id the id of the functionalLocationDTO to save.
     * @param functionalLocationDTO the functionalLocationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated functionalLocationDTO,
     * or with status {@code 400 (Bad Request)} if the functionalLocationDTO is not valid,
     * or with status {@code 404 (Not Found)} if the functionalLocationDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the functionalLocationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<FunctionalLocationDTO> partialUpdateFunctionalLocation(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody FunctionalLocationDTO functionalLocationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update FunctionalLocation : {}, {}", id, functionalLocationDTO);
        if (functionalLocationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, functionalLocationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!functionalLocationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<FunctionalLocationDTO> result = functionalLocationService.partialUpdate(functionalLocationDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, functionalLocationDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /functional-locations} : get all the Functional Locations.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Functional Locations in body.
     */
    @GetMapping("")
    public ResponseEntity<List<FunctionalLocationDTO>> getAllFunctionalLocations(
        FunctionalLocationCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get FunctionalLocations by criteria: {}", criteria);

        Page<FunctionalLocationDTO> page = functionalLocationQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /functional-locations/count} : count all the functionalLocations.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countFunctionalLocations(FunctionalLocationCriteria criteria) {
        LOG.debug("REST request to count FunctionalLocations by criteria: {}", criteria);
        return ResponseEntity.ok().body(functionalLocationQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /functional-locations/:id} : get the "id" functionalLocation.
     *
     * @param id the id of the functionalLocationDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the functionalLocationDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<FunctionalLocationDTO> getFunctionalLocation(@PathVariable("id") Long id) {
        LOG.debug("REST request to get FunctionalLocation : {}", id);
        Optional<FunctionalLocationDTO> functionalLocationDTO = functionalLocationService.findOne(id);
        return ResponseUtil.wrapOrNotFound(functionalLocationDTO);
    }

    /**
     * {@code DELETE  /functional-locations/:id} : delete the "id" functionalLocation.
     *
     * @param id the id of the functionalLocationDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFunctionalLocation(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete FunctionalLocation : {}", id);
        functionalLocationService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
