package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.WaterIntensityRepository;
import com.ocmms.cmms.service.WaterIntensityQueryService;
import com.ocmms.cmms.service.WaterIntensityService;
import com.ocmms.cmms.service.criteria.WaterIntensityCriteria;
import com.ocmms.cmms.service.dto.WaterIntensityDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.WaterIntensity}.
 */
@RestController
@RequestMapping("/api/water-intensities")
public class WaterIntensityResource {

    private static final Logger LOG = LoggerFactory.getLogger(WaterIntensityResource.class);

    private static final String ENTITY_NAME = "waterIntensity";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final WaterIntensityService waterIntensityService;

    private final WaterIntensityRepository waterIntensityRepository;

    private final WaterIntensityQueryService waterIntensityQueryService;

    public WaterIntensityResource(
        WaterIntensityService waterIntensityService,
        WaterIntensityRepository waterIntensityRepository,
        WaterIntensityQueryService waterIntensityQueryService
    ) {
        this.waterIntensityService = waterIntensityService;
        this.waterIntensityRepository = waterIntensityRepository;
        this.waterIntensityQueryService = waterIntensityQueryService;
    }

    /**
     * {@code POST  /water-intensities} : Create a new waterIntensity.
     *
     * @param waterIntensityDTO the waterIntensityDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new waterIntensityDTO, or with status {@code 400 (Bad Request)} if the waterIntensity already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<WaterIntensityDTO> createWaterIntensity(@RequestBody WaterIntensityDTO waterIntensityDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save WaterIntensity : {}", waterIntensityDTO);
        if (waterIntensityDTO.getId() != null) {
            throw new BadRequestAlertException("A new waterIntensity cannot already have an ID", ENTITY_NAME, "idexists");
        }
        waterIntensityDTO = waterIntensityService.save(waterIntensityDTO);
        return ResponseEntity.created(new URI("/api/water-intensities/" + waterIntensityDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, waterIntensityDTO.getId().toString()))
            .body(waterIntensityDTO);
    }

    /**
     * {@code PUT  /water-intensities/:id} : Updates an existing waterIntensity.
     *
     * @param id the id of the waterIntensityDTO to save.
     * @param waterIntensityDTO the waterIntensityDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated waterIntensityDTO,
     * or with status {@code 400 (Bad Request)} if the waterIntensityDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the waterIntensityDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<WaterIntensityDTO> updateWaterIntensity(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody WaterIntensityDTO waterIntensityDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update WaterIntensity : {}, {}", id, waterIntensityDTO);
        if (waterIntensityDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, waterIntensityDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!waterIntensityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        waterIntensityDTO = waterIntensityService.update(waterIntensityDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, waterIntensityDTO.getId().toString()))
            .body(waterIntensityDTO);
    }

    /**
     * {@code PATCH  /water-intensities/:id} : Partial updates given fields of an existing waterIntensity, field will ignore if it is null
     *
     * @param id the id of the waterIntensityDTO to save.
     * @param waterIntensityDTO the waterIntensityDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated waterIntensityDTO,
     * or with status {@code 400 (Bad Request)} if the waterIntensityDTO is not valid,
     * or with status {@code 404 (Not Found)} if the waterIntensityDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the waterIntensityDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<WaterIntensityDTO> partialUpdateWaterIntensity(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody WaterIntensityDTO waterIntensityDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update WaterIntensity : {}, {}", id, waterIntensityDTO);
        if (waterIntensityDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, waterIntensityDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!waterIntensityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<WaterIntensityDTO> result = waterIntensityService.partialUpdate(waterIntensityDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, waterIntensityDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /water-intensities} : get all the Water Intensities.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Water Intensities in body.
     */
    @GetMapping("")
    public ResponseEntity<List<WaterIntensityDTO>> getAllWaterIntensities(
        WaterIntensityCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get WaterIntensities by criteria: {}", criteria);

        Page<WaterIntensityDTO> page = waterIntensityQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /water-intensities/count} : count all the waterIntensities.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countWaterIntensities(WaterIntensityCriteria criteria) {
        LOG.debug("REST request to count WaterIntensities by criteria: {}", criteria);
        return ResponseEntity.ok().body(waterIntensityQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /water-intensities/:id} : get the "id" waterIntensity.
     *
     * @param id the id of the waterIntensityDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the waterIntensityDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<WaterIntensityDTO> getWaterIntensity(@PathVariable("id") Long id) {
        LOG.debug("REST request to get WaterIntensity : {}", id);
        Optional<WaterIntensityDTO> waterIntensityDTO = waterIntensityService.findOne(id);
        return ResponseUtil.wrapOrNotFound(waterIntensityDTO);
    }

    /**
     * {@code DELETE  /water-intensities/:id} : delete the "id" waterIntensity.
     *
     * @param id the id of the waterIntensityDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWaterIntensity(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete WaterIntensity : {}", id);
        waterIntensityService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
