package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.PlantLocationRepository;
import com.ocmms.cmms.service.PlantLocationQueryService;
import com.ocmms.cmms.service.PlantLocationService;
import com.ocmms.cmms.service.criteria.PlantLocationCriteria;
import com.ocmms.cmms.service.dto.PlantLocationDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.PlantLocation}.
 */
@RestController
@RequestMapping("/api/plant-locations")
public class PlantLocationResource {

    private static final Logger LOG = LoggerFactory.getLogger(PlantLocationResource.class);

    private static final String ENTITY_NAME = "plantLocation";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final PlantLocationService plantLocationService;

    private final PlantLocationRepository plantLocationRepository;

    private final PlantLocationQueryService plantLocationQueryService;

    public PlantLocationResource(
        PlantLocationService plantLocationService,
        PlantLocationRepository plantLocationRepository,
        PlantLocationQueryService plantLocationQueryService
    ) {
        this.plantLocationService = plantLocationService;
        this.plantLocationRepository = plantLocationRepository;
        this.plantLocationQueryService = plantLocationQueryService;
    }

    /**
     * {@code POST  /plant-locations} : Create a new plantLocation.
     *
     * @param plantLocationDTO the plantLocationDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new plantLocationDTO, or with status {@code 400 (Bad Request)} if the plantLocation already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<PlantLocationDTO> createPlantLocation(@RequestBody PlantLocationDTO plantLocationDTO) throws URISyntaxException {
        LOG.debug("REST request to save PlantLocation : {}", plantLocationDTO);
        if (plantLocationDTO.getId() != null) {
            throw new BadRequestAlertException("A new plantLocation cannot already have an ID", ENTITY_NAME, "idexists");
        }
        plantLocationDTO = plantLocationService.save(plantLocationDTO);
        return ResponseEntity.created(new URI("/api/plant-locations/" + plantLocationDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, plantLocationDTO.getId().toString()))
            .body(plantLocationDTO);
    }

    /**
     * {@code PUT  /plant-locations/:id} : Updates an existing plantLocation.
     *
     * @param id the id of the plantLocationDTO to save.
     * @param plantLocationDTO the plantLocationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated plantLocationDTO,
     * or with status {@code 400 (Bad Request)} if the plantLocationDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the plantLocationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<PlantLocationDTO> updatePlantLocation(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody PlantLocationDTO plantLocationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update PlantLocation : {}, {}", id, plantLocationDTO);
        if (plantLocationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, plantLocationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!plantLocationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        plantLocationDTO = plantLocationService.update(plantLocationDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, plantLocationDTO.getId().toString()))
            .body(plantLocationDTO);
    }

    /**
     * {@code PATCH  /plant-locations/:id} : Partial updates given fields of an existing plantLocation, field will ignore if it is null
     *
     * @param id the id of the plantLocationDTO to save.
     * @param plantLocationDTO the plantLocationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated plantLocationDTO,
     * or with status {@code 400 (Bad Request)} if the plantLocationDTO is not valid,
     * or with status {@code 404 (Not Found)} if the plantLocationDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the plantLocationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<PlantLocationDTO> partialUpdatePlantLocation(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody PlantLocationDTO plantLocationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update PlantLocation : {}, {}", id, plantLocationDTO);
        if (plantLocationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, plantLocationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!plantLocationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<PlantLocationDTO> result = plantLocationService.partialUpdate(plantLocationDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, plantLocationDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /plant-locations} : get all the Plant Locations.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Plant Locations in body.
     */
    @GetMapping("")
    public ResponseEntity<List<PlantLocationDTO>> getAllPlantLocations(
        PlantLocationCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get PlantLocations by criteria: {}", criteria);

        Page<PlantLocationDTO> page = plantLocationQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /plant-locations/count} : count all the plantLocations.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countPlantLocations(PlantLocationCriteria criteria) {
        LOG.debug("REST request to count PlantLocations by criteria: {}", criteria);
        return ResponseEntity.ok().body(plantLocationQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /plant-locations/:id} : get the "id" plantLocation.
     *
     * @param id the id of the plantLocationDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the plantLocationDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<PlantLocationDTO> getPlantLocation(@PathVariable("id") Long id) {
        LOG.debug("REST request to get PlantLocation : {}", id);
        Optional<PlantLocationDTO> plantLocationDTO = plantLocationService.findOne(id);
        return ResponseUtil.wrapOrNotFound(plantLocationDTO);
    }

    /**
     * {@code DELETE  /plant-locations/:id} : delete the "id" plantLocation.
     *
     * @param id the id of the plantLocationDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlantLocation(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete PlantLocation : {}", id);
        plantLocationService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
