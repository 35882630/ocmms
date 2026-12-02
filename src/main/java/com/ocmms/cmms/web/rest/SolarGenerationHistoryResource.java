package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.SolarGenerationHistoryRepository;
import com.ocmms.cmms.service.SolarGenerationHistoryQueryService;
import com.ocmms.cmms.service.SolarGenerationHistoryService;
import com.ocmms.cmms.service.criteria.SolarGenerationHistoryCriteria;
import com.ocmms.cmms.service.dto.SolarGenerationHistoryDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.SolarGenerationHistory}.
 */
@RestController
@RequestMapping("/api/solar-generation-histories")
public class SolarGenerationHistoryResource {

    private static final Logger LOG = LoggerFactory.getLogger(SolarGenerationHistoryResource.class);

    private static final String ENTITY_NAME = "solarGenerationHistory";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final SolarGenerationHistoryService solarGenerationHistoryService;

    private final SolarGenerationHistoryRepository solarGenerationHistoryRepository;

    private final SolarGenerationHistoryQueryService solarGenerationHistoryQueryService;

    public SolarGenerationHistoryResource(
        SolarGenerationHistoryService solarGenerationHistoryService,
        SolarGenerationHistoryRepository solarGenerationHistoryRepository,
        SolarGenerationHistoryQueryService solarGenerationHistoryQueryService
    ) {
        this.solarGenerationHistoryService = solarGenerationHistoryService;
        this.solarGenerationHistoryRepository = solarGenerationHistoryRepository;
        this.solarGenerationHistoryQueryService = solarGenerationHistoryQueryService;
    }

    /**
     * {@code POST  /solar-generation-histories} : Create a new solarGenerationHistory.
     *
     * @param solarGenerationHistoryDTO the solarGenerationHistoryDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new solarGenerationHistoryDTO, or with status {@code 400 (Bad Request)} if the solarGenerationHistory already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<SolarGenerationHistoryDTO> createSolarGenerationHistory(
        @Valid @RequestBody SolarGenerationHistoryDTO solarGenerationHistoryDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save SolarGenerationHistory : {}", solarGenerationHistoryDTO);
        if (solarGenerationHistoryDTO.getId() != null) {
            throw new BadRequestAlertException("A new solarGenerationHistory cannot already have an ID", ENTITY_NAME, "idexists");
        }
        solarGenerationHistoryDTO = solarGenerationHistoryService.save(solarGenerationHistoryDTO);
        return ResponseEntity.created(new URI("/api/solar-generation-histories/" + solarGenerationHistoryDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, solarGenerationHistoryDTO.getId().toString()))
            .body(solarGenerationHistoryDTO);
    }

    /**
     * {@code PUT  /solar-generation-histories/:id} : Updates an existing solarGenerationHistory.
     *
     * @param id the id of the solarGenerationHistoryDTO to save.
     * @param solarGenerationHistoryDTO the solarGenerationHistoryDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated solarGenerationHistoryDTO,
     * or with status {@code 400 (Bad Request)} if the solarGenerationHistoryDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the solarGenerationHistoryDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<SolarGenerationHistoryDTO> updateSolarGenerationHistory(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody SolarGenerationHistoryDTO solarGenerationHistoryDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update SolarGenerationHistory : {}, {}", id, solarGenerationHistoryDTO);
        if (solarGenerationHistoryDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, solarGenerationHistoryDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!solarGenerationHistoryRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        solarGenerationHistoryDTO = solarGenerationHistoryService.update(solarGenerationHistoryDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, solarGenerationHistoryDTO.getId().toString()))
            .body(solarGenerationHistoryDTO);
    }

    /**
     * {@code PATCH  /solar-generation-histories/:id} : Partial updates given fields of an existing solarGenerationHistory, field will ignore if it is null
     *
     * @param id the id of the solarGenerationHistoryDTO to save.
     * @param solarGenerationHistoryDTO the solarGenerationHistoryDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated solarGenerationHistoryDTO,
     * or with status {@code 400 (Bad Request)} if the solarGenerationHistoryDTO is not valid,
     * or with status {@code 404 (Not Found)} if the solarGenerationHistoryDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the solarGenerationHistoryDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<SolarGenerationHistoryDTO> partialUpdateSolarGenerationHistory(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody SolarGenerationHistoryDTO solarGenerationHistoryDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update SolarGenerationHistory : {}, {}", id, solarGenerationHistoryDTO);
        if (solarGenerationHistoryDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, solarGenerationHistoryDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!solarGenerationHistoryRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<SolarGenerationHistoryDTO> result = solarGenerationHistoryService.partialUpdate(solarGenerationHistoryDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, solarGenerationHistoryDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /solar-generation-histories} : get all the Solar Generation Histories.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Solar Generation Histories in body.
     */
    @GetMapping("")
    public ResponseEntity<List<SolarGenerationHistoryDTO>> getAllSolarGenerationHistories(
        SolarGenerationHistoryCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get SolarGenerationHistories by criteria: {}", criteria);

        Page<SolarGenerationHistoryDTO> page = solarGenerationHistoryQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /solar-generation-histories/count} : count all the solarGenerationHistories.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countSolarGenerationHistories(SolarGenerationHistoryCriteria criteria) {
        LOG.debug("REST request to count SolarGenerationHistories by criteria: {}", criteria);
        return ResponseEntity.ok().body(solarGenerationHistoryQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /solar-generation-histories/:id} : get the "id" solarGenerationHistory.
     *
     * @param id the id of the solarGenerationHistoryDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the solarGenerationHistoryDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<SolarGenerationHistoryDTO> getSolarGenerationHistory(@PathVariable("id") Long id) {
        LOG.debug("REST request to get SolarGenerationHistory : {}", id);
        Optional<SolarGenerationHistoryDTO> solarGenerationHistoryDTO = solarGenerationHistoryService.findOne(id);
        return ResponseUtil.wrapOrNotFound(solarGenerationHistoryDTO);
    }

    /**
     * {@code DELETE  /solar-generation-histories/:id} : delete the "id" solarGenerationHistory.
     *
     * @param id the id of the solarGenerationHistoryDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSolarGenerationHistory(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete SolarGenerationHistory : {}", id);
        solarGenerationHistoryService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
