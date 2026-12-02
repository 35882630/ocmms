package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.ElectricityConsumptionRepository;
import com.ocmms.cmms.service.ElectricityConsumptionQueryService;
import com.ocmms.cmms.service.ElectricityConsumptionService;
import com.ocmms.cmms.service.criteria.ElectricityConsumptionCriteria;
import com.ocmms.cmms.service.dto.ElectricityConsumptionDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.ElectricityConsumption}.
 */
@RestController
@RequestMapping("/api/electricity-consumptions")
public class ElectricityConsumptionResource {

    private static final Logger LOG = LoggerFactory.getLogger(ElectricityConsumptionResource.class);

    private static final String ENTITY_NAME = "electricityConsumption";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final ElectricityConsumptionService electricityConsumptionService;

    private final ElectricityConsumptionRepository electricityConsumptionRepository;

    private final ElectricityConsumptionQueryService electricityConsumptionQueryService;

    public ElectricityConsumptionResource(
        ElectricityConsumptionService electricityConsumptionService,
        ElectricityConsumptionRepository electricityConsumptionRepository,
        ElectricityConsumptionQueryService electricityConsumptionQueryService
    ) {
        this.electricityConsumptionService = electricityConsumptionService;
        this.electricityConsumptionRepository = electricityConsumptionRepository;
        this.electricityConsumptionQueryService = electricityConsumptionQueryService;
    }

    /**
     * {@code POST  /electricity-consumptions} : Create a new electricityConsumption.
     *
     * @param electricityConsumptionDTO the electricityConsumptionDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new electricityConsumptionDTO, or with status {@code 400 (Bad Request)} if the electricityConsumption already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ElectricityConsumptionDTO> createElectricityConsumption(
        @RequestBody ElectricityConsumptionDTO electricityConsumptionDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save ElectricityConsumption : {}", electricityConsumptionDTO);
        if (electricityConsumptionDTO.getId() != null) {
            throw new BadRequestAlertException("A new electricityConsumption cannot already have an ID", ENTITY_NAME, "idexists");
        }
        electricityConsumptionDTO = electricityConsumptionService.save(electricityConsumptionDTO);
        return ResponseEntity.created(new URI("/api/electricity-consumptions/" + electricityConsumptionDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, electricityConsumptionDTO.getId().toString()))
            .body(electricityConsumptionDTO);
    }

    /**
     * {@code PUT  /electricity-consumptions/:id} : Updates an existing electricityConsumption.
     *
     * @param id the id of the electricityConsumptionDTO to save.
     * @param electricityConsumptionDTO the electricityConsumptionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated electricityConsumptionDTO,
     * or with status {@code 400 (Bad Request)} if the electricityConsumptionDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the electricityConsumptionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ElectricityConsumptionDTO> updateElectricityConsumption(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ElectricityConsumptionDTO electricityConsumptionDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ElectricityConsumption : {}, {}", id, electricityConsumptionDTO);
        if (electricityConsumptionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, electricityConsumptionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!electricityConsumptionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        electricityConsumptionDTO = electricityConsumptionService.update(electricityConsumptionDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, electricityConsumptionDTO.getId().toString()))
            .body(electricityConsumptionDTO);
    }

    /**
     * {@code PATCH  /electricity-consumptions/:id} : Partial updates given fields of an existing electricityConsumption, field will ignore if it is null
     *
     * @param id the id of the electricityConsumptionDTO to save.
     * @param electricityConsumptionDTO the electricityConsumptionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated electricityConsumptionDTO,
     * or with status {@code 400 (Bad Request)} if the electricityConsumptionDTO is not valid,
     * or with status {@code 404 (Not Found)} if the electricityConsumptionDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the electricityConsumptionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ElectricityConsumptionDTO> partialUpdateElectricityConsumption(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ElectricityConsumptionDTO electricityConsumptionDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ElectricityConsumption : {}, {}", id, electricityConsumptionDTO);
        if (electricityConsumptionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, electricityConsumptionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!electricityConsumptionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ElectricityConsumptionDTO> result = electricityConsumptionService.partialUpdate(electricityConsumptionDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, electricityConsumptionDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /electricity-consumptions} : get all the Electricity Consumptions.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Electricity Consumptions in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ElectricityConsumptionDTO>> getAllElectricityConsumptions(
        ElectricityConsumptionCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get ElectricityConsumptions by criteria: {}", criteria);

        Page<ElectricityConsumptionDTO> page = electricityConsumptionQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /electricity-consumptions/count} : count all the electricityConsumptions.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countElectricityConsumptions(ElectricityConsumptionCriteria criteria) {
        LOG.debug("REST request to count ElectricityConsumptions by criteria: {}", criteria);
        return ResponseEntity.ok().body(electricityConsumptionQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /electricity-consumptions/:id} : get the "id" electricityConsumption.
     *
     * @param id the id of the electricityConsumptionDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the electricityConsumptionDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ElectricityConsumptionDTO> getElectricityConsumption(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ElectricityConsumption : {}", id);
        Optional<ElectricityConsumptionDTO> electricityConsumptionDTO = electricityConsumptionService.findOne(id);
        return ResponseUtil.wrapOrNotFound(electricityConsumptionDTO);
    }

    /**
     * {@code DELETE  /electricity-consumptions/:id} : delete the "id" electricityConsumption.
     *
     * @param id the id of the electricityConsumptionDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteElectricityConsumption(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ElectricityConsumption : {}", id);
        electricityConsumptionService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
