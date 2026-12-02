package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.PlantSectionRepository;
import com.ocmms.cmms.service.PlantSectionQueryService;
import com.ocmms.cmms.service.PlantSectionService;
import com.ocmms.cmms.service.criteria.PlantSectionCriteria;
import com.ocmms.cmms.service.dto.PlantSectionDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.PlantSection}.
 */
@RestController
@RequestMapping("/api/plant-sections")
public class PlantSectionResource {

    private static final Logger LOG = LoggerFactory.getLogger(PlantSectionResource.class);

    private static final String ENTITY_NAME = "plantSection";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final PlantSectionService plantSectionService;

    private final PlantSectionRepository plantSectionRepository;

    private final PlantSectionQueryService plantSectionQueryService;

    public PlantSectionResource(
        PlantSectionService plantSectionService,
        PlantSectionRepository plantSectionRepository,
        PlantSectionQueryService plantSectionQueryService
    ) {
        this.plantSectionService = plantSectionService;
        this.plantSectionRepository = plantSectionRepository;
        this.plantSectionQueryService = plantSectionQueryService;
    }

    /**
     * {@code POST  /plant-sections} : Create a new plantSection.
     *
     * @param plantSectionDTO the plantSectionDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new plantSectionDTO, or with status {@code 400 (Bad Request)} if the plantSection already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<PlantSectionDTO> createPlantSection(@RequestBody PlantSectionDTO plantSectionDTO) throws URISyntaxException {
        LOG.debug("REST request to save PlantSection : {}", plantSectionDTO);
        if (plantSectionDTO.getId() != null) {
            throw new BadRequestAlertException("A new plantSection cannot already have an ID", ENTITY_NAME, "idexists");
        }
        plantSectionDTO = plantSectionService.save(plantSectionDTO);
        return ResponseEntity.created(new URI("/api/plant-sections/" + plantSectionDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, plantSectionDTO.getId().toString()))
            .body(plantSectionDTO);
    }

    /**
     * {@code PUT  /plant-sections/:id} : Updates an existing plantSection.
     *
     * @param id the id of the plantSectionDTO to save.
     * @param plantSectionDTO the plantSectionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated plantSectionDTO,
     * or with status {@code 400 (Bad Request)} if the plantSectionDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the plantSectionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<PlantSectionDTO> updatePlantSection(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody PlantSectionDTO plantSectionDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update PlantSection : {}, {}", id, plantSectionDTO);
        if (plantSectionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, plantSectionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!plantSectionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        plantSectionDTO = plantSectionService.update(plantSectionDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, plantSectionDTO.getId().toString()))
            .body(plantSectionDTO);
    }

    /**
     * {@code PATCH  /plant-sections/:id} : Partial updates given fields of an existing plantSection, field will ignore if it is null
     *
     * @param id the id of the plantSectionDTO to save.
     * @param plantSectionDTO the plantSectionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated plantSectionDTO,
     * or with status {@code 400 (Bad Request)} if the plantSectionDTO is not valid,
     * or with status {@code 404 (Not Found)} if the plantSectionDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the plantSectionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<PlantSectionDTO> partialUpdatePlantSection(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody PlantSectionDTO plantSectionDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update PlantSection : {}, {}", id, plantSectionDTO);
        if (plantSectionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, plantSectionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!plantSectionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<PlantSectionDTO> result = plantSectionService.partialUpdate(plantSectionDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, plantSectionDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /plant-sections} : get all the Plant Sections.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Plant Sections in body.
     */
    @GetMapping("")
    public ResponseEntity<List<PlantSectionDTO>> getAllPlantSections(
        PlantSectionCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get PlantSections by criteria: {}", criteria);

        Page<PlantSectionDTO> page = plantSectionQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /plant-sections/count} : count all the plantSections.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countPlantSections(PlantSectionCriteria criteria) {
        LOG.debug("REST request to count PlantSections by criteria: {}", criteria);
        return ResponseEntity.ok().body(plantSectionQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /plant-sections/:id} : get the "id" plantSection.
     *
     * @param id the id of the plantSectionDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the plantSectionDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<PlantSectionDTO> getPlantSection(@PathVariable("id") Long id) {
        LOG.debug("REST request to get PlantSection : {}", id);
        Optional<PlantSectionDTO> plantSectionDTO = plantSectionService.findOne(id);
        return ResponseUtil.wrapOrNotFound(plantSectionDTO);
    }

    /**
     * {@code DELETE  /plant-sections/:id} : delete the "id" plantSection.
     *
     * @param id the id of the plantSectionDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlantSection(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete PlantSection : {}", id);
        plantSectionService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
