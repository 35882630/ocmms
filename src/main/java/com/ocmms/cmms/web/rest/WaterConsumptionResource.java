package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.WaterConsumptionRepository;
import com.ocmms.cmms.service.WaterConsumptionQueryService;
import com.ocmms.cmms.service.WaterConsumptionService;
import com.ocmms.cmms.service.criteria.WaterConsumptionCriteria;
import com.ocmms.cmms.service.dto.WaterConsumptionDTO;
import com.ocmms.cmms.web.rest.errors.BadRequestAlertException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.WaterConsumption}.
 */
@RestController
@RequestMapping("/api/water-consumptions")
public class WaterConsumptionResource {

    private static final Logger LOG = LoggerFactory.getLogger(WaterConsumptionResource.class);

    private static final String ENTITY_NAME = "waterConsumption";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final WaterConsumptionService waterConsumptionService;

    private final WaterConsumptionRepository waterConsumptionRepository;

    private final WaterConsumptionQueryService waterConsumptionQueryService;

    public WaterConsumptionResource(
        WaterConsumptionService waterConsumptionService,
        WaterConsumptionRepository waterConsumptionRepository,
        WaterConsumptionQueryService waterConsumptionQueryService
    ) {
        this.waterConsumptionService = waterConsumptionService;
        this.waterConsumptionRepository = waterConsumptionRepository;
        this.waterConsumptionQueryService = waterConsumptionQueryService;
    }

    /**
     * {@code POST  /water-consumptions} : Create a new waterConsumption.
     *
     * @param waterConsumptionDTO the waterConsumptionDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new waterConsumptionDTO, or with status {@code 400 (Bad Request)} if the waterConsumption already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<WaterConsumptionDTO> createWaterConsumption(@Valid @RequestBody WaterConsumptionDTO waterConsumptionDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save WaterConsumption : {}", waterConsumptionDTO);
        if (waterConsumptionDTO.getId() != null) {
            throw new BadRequestAlertException("A new waterConsumption cannot already have an ID", ENTITY_NAME, "idexists");
        }
        waterConsumptionDTO = waterConsumptionService.save(waterConsumptionDTO);
        return ResponseEntity.created(new URI("/api/water-consumptions/" + waterConsumptionDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, waterConsumptionDTO.getId().toString()))
            .body(waterConsumptionDTO);
    }

    /**
     * {@code PUT  /water-consumptions/:id} : Updates an existing waterConsumption.
     *
     * @param id the id of the waterConsumptionDTO to save.
     * @param waterConsumptionDTO the waterConsumptionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated waterConsumptionDTO,
     * or with status {@code 400 (Bad Request)} if the waterConsumptionDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the waterConsumptionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<WaterConsumptionDTO> updateWaterConsumption(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody WaterConsumptionDTO waterConsumptionDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update WaterConsumption : {}, {}", id, waterConsumptionDTO);
        if (waterConsumptionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, waterConsumptionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!waterConsumptionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        waterConsumptionDTO = waterConsumptionService.update(waterConsumptionDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, waterConsumptionDTO.getId().toString()))
            .body(waterConsumptionDTO);
    }

    /**
     * {@code PATCH  /water-consumptions/:id} : Partial updates given fields of an existing waterConsumption, field will ignore if it is null
     *
     * @param id the id of the waterConsumptionDTO to save.
     * @param waterConsumptionDTO the waterConsumptionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated waterConsumptionDTO,
     * or with status {@code 400 (Bad Request)} if the waterConsumptionDTO is not valid,
     * or with status {@code 404 (Not Found)} if the waterConsumptionDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the waterConsumptionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<WaterConsumptionDTO> partialUpdateWaterConsumption(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody WaterConsumptionDTO waterConsumptionDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update WaterConsumption : {}, {}", id, waterConsumptionDTO);
        if (waterConsumptionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, waterConsumptionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!waterConsumptionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<WaterConsumptionDTO> result = waterConsumptionService.partialUpdate(waterConsumptionDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, waterConsumptionDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /water-consumptions} : get all the Water Consumptions.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Water Consumptions in body.
     */
    @GetMapping("")
    public ResponseEntity<List<WaterConsumptionDTO>> getAllWaterConsumptions(
        WaterConsumptionCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get WaterConsumptions by criteria: {}", criteria);

        Page<WaterConsumptionDTO> page = waterConsumptionQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /water-consumptions/count} : count all the waterConsumptions.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countWaterConsumptions(WaterConsumptionCriteria criteria) {
        LOG.debug("REST request to count WaterConsumptions by criteria: {}", criteria);
        return ResponseEntity.ok().body(waterConsumptionQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /water-consumptions/:id} : get the "id" waterConsumption.
     *
     * @param id the id of the waterConsumptionDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the waterConsumptionDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<WaterConsumptionDTO> getWaterConsumption(@PathVariable("id") Long id) {
        LOG.debug("REST request to get WaterConsumption : {}", id);
        Optional<WaterConsumptionDTO> waterConsumptionDTO = waterConsumptionService.findOne(id);
        return ResponseUtil.wrapOrNotFound(waterConsumptionDTO);
    }

    /**
     * {@code DELETE  /water-consumptions/:id} : delete the "id" waterConsumption.
     *
     * @param id the id of the waterConsumptionDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWaterConsumption(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete WaterConsumption : {}", id);
        waterConsumptionService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
