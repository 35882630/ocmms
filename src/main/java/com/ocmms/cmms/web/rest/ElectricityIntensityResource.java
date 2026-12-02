package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.ElectricityIntensityRepository;
import com.ocmms.cmms.service.ElectricityIntensityQueryService;
import com.ocmms.cmms.service.ElectricityIntensityService;
import com.ocmms.cmms.service.criteria.ElectricityIntensityCriteria;
import com.ocmms.cmms.service.dto.ElectricityIntensityDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.ElectricityIntensity}.
 */
@RestController
@RequestMapping("/api/electricity-intensities")
public class ElectricityIntensityResource {

    private static final Logger LOG = LoggerFactory.getLogger(ElectricityIntensityResource.class);

    private static final String ENTITY_NAME = "electricityIntensity";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final ElectricityIntensityService electricityIntensityService;

    private final ElectricityIntensityRepository electricityIntensityRepository;

    private final ElectricityIntensityQueryService electricityIntensityQueryService;

    public ElectricityIntensityResource(
        ElectricityIntensityService electricityIntensityService,
        ElectricityIntensityRepository electricityIntensityRepository,
        ElectricityIntensityQueryService electricityIntensityQueryService
    ) {
        this.electricityIntensityService = electricityIntensityService;
        this.electricityIntensityRepository = electricityIntensityRepository;
        this.electricityIntensityQueryService = electricityIntensityQueryService;
    }

    /**
     * {@code POST  /electricity-intensities} : Create a new electricityIntensity.
     *
     * @param electricityIntensityDTO the electricityIntensityDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new electricityIntensityDTO, or with status {@code 400 (Bad Request)} if the electricityIntensity already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ElectricityIntensityDTO> createElectricityIntensity(@RequestBody ElectricityIntensityDTO electricityIntensityDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save ElectricityIntensity : {}", electricityIntensityDTO);
        if (electricityIntensityDTO.getId() != null) {
            throw new BadRequestAlertException("A new electricityIntensity cannot already have an ID", ENTITY_NAME, "idexists");
        }
        electricityIntensityDTO = electricityIntensityService.save(electricityIntensityDTO);
        return ResponseEntity.created(new URI("/api/electricity-intensities/" + electricityIntensityDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, electricityIntensityDTO.getId().toString()))
            .body(electricityIntensityDTO);
    }

    /**
     * {@code PUT  /electricity-intensities/:id} : Updates an existing electricityIntensity.
     *
     * @param id the id of the electricityIntensityDTO to save.
     * @param electricityIntensityDTO the electricityIntensityDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated electricityIntensityDTO,
     * or with status {@code 400 (Bad Request)} if the electricityIntensityDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the electricityIntensityDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ElectricityIntensityDTO> updateElectricityIntensity(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ElectricityIntensityDTO electricityIntensityDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ElectricityIntensity : {}, {}", id, electricityIntensityDTO);
        if (electricityIntensityDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, electricityIntensityDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!electricityIntensityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        electricityIntensityDTO = electricityIntensityService.update(electricityIntensityDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, electricityIntensityDTO.getId().toString()))
            .body(electricityIntensityDTO);
    }

    /**
     * {@code PATCH  /electricity-intensities/:id} : Partial updates given fields of an existing electricityIntensity, field will ignore if it is null
     *
     * @param id the id of the electricityIntensityDTO to save.
     * @param electricityIntensityDTO the electricityIntensityDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated electricityIntensityDTO,
     * or with status {@code 400 (Bad Request)} if the electricityIntensityDTO is not valid,
     * or with status {@code 404 (Not Found)} if the electricityIntensityDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the electricityIntensityDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ElectricityIntensityDTO> partialUpdateElectricityIntensity(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ElectricityIntensityDTO electricityIntensityDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ElectricityIntensity : {}, {}", id, electricityIntensityDTO);
        if (electricityIntensityDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, electricityIntensityDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!electricityIntensityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ElectricityIntensityDTO> result = electricityIntensityService.partialUpdate(electricityIntensityDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, electricityIntensityDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /electricity-intensities} : get all the Electricity Intensities.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Electricity Intensities in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ElectricityIntensityDTO>> getAllElectricityIntensities(
        ElectricityIntensityCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get ElectricityIntensities by criteria: {}", criteria);

        Page<ElectricityIntensityDTO> page = electricityIntensityQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /electricity-intensities/count} : count all the electricityIntensities.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countElectricityIntensities(ElectricityIntensityCriteria criteria) {
        LOG.debug("REST request to count ElectricityIntensities by criteria: {}", criteria);
        return ResponseEntity.ok().body(electricityIntensityQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /electricity-intensities/:id} : get the "id" electricityIntensity.
     *
     * @param id the id of the electricityIntensityDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the electricityIntensityDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ElectricityIntensityDTO> getElectricityIntensity(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ElectricityIntensity : {}", id);
        Optional<ElectricityIntensityDTO> electricityIntensityDTO = electricityIntensityService.findOne(id);
        return ResponseUtil.wrapOrNotFound(electricityIntensityDTO);
    }

    /**
     * {@code DELETE  /electricity-intensities/:id} : delete the "id" electricityIntensity.
     *
     * @param id the id of the electricityIntensityDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteElectricityIntensity(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ElectricityIntensity : {}", id);
        electricityIntensityService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
