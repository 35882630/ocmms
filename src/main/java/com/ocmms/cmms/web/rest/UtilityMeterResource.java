package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.UtilityMeterRepository;
import com.ocmms.cmms.service.UtilityMeterQueryService;
import com.ocmms.cmms.service.UtilityMeterService;
import com.ocmms.cmms.service.criteria.UtilityMeterCriteria;
import com.ocmms.cmms.service.dto.UtilityMeterDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.UtilityMeter}.
 */
@RestController
@RequestMapping("/api/utility-meters")
public class UtilityMeterResource {

    private static final Logger LOG = LoggerFactory.getLogger(UtilityMeterResource.class);

    private static final String ENTITY_NAME = "utilityMeter";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final UtilityMeterService utilityMeterService;

    private final UtilityMeterRepository utilityMeterRepository;

    private final UtilityMeterQueryService utilityMeterQueryService;

    public UtilityMeterResource(
        UtilityMeterService utilityMeterService,
        UtilityMeterRepository utilityMeterRepository,
        UtilityMeterQueryService utilityMeterQueryService
    ) {
        this.utilityMeterService = utilityMeterService;
        this.utilityMeterRepository = utilityMeterRepository;
        this.utilityMeterQueryService = utilityMeterQueryService;
    }

    /**
     * {@code POST  /utility-meters} : Create a new utilityMeter.
     *
     * @param utilityMeterDTO the utilityMeterDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new utilityMeterDTO, or with status {@code 400 (Bad Request)} if the utilityMeter already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<UtilityMeterDTO> createUtilityMeter(@Valid @RequestBody UtilityMeterDTO utilityMeterDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save UtilityMeter : {}", utilityMeterDTO);
        if (utilityMeterDTO.getId() != null) {
            throw new BadRequestAlertException("A new utilityMeter cannot already have an ID", ENTITY_NAME, "idexists");
        }
        utilityMeterDTO = utilityMeterService.save(utilityMeterDTO);
        return ResponseEntity.created(new URI("/api/utility-meters/" + utilityMeterDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, utilityMeterDTO.getId().toString()))
            .body(utilityMeterDTO);
    }

    /**
     * {@code PUT  /utility-meters/:id} : Updates an existing utilityMeter.
     *
     * @param id the id of the utilityMeterDTO to save.
     * @param utilityMeterDTO the utilityMeterDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated utilityMeterDTO,
     * or with status {@code 400 (Bad Request)} if the utilityMeterDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the utilityMeterDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<UtilityMeterDTO> updateUtilityMeter(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody UtilityMeterDTO utilityMeterDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update UtilityMeter : {}, {}", id, utilityMeterDTO);
        if (utilityMeterDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, utilityMeterDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!utilityMeterRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        utilityMeterDTO = utilityMeterService.update(utilityMeterDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, utilityMeterDTO.getId().toString()))
            .body(utilityMeterDTO);
    }

    /**
     * {@code PATCH  /utility-meters/:id} : Partial updates given fields of an existing utilityMeter, field will ignore if it is null
     *
     * @param id the id of the utilityMeterDTO to save.
     * @param utilityMeterDTO the utilityMeterDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated utilityMeterDTO,
     * or with status {@code 400 (Bad Request)} if the utilityMeterDTO is not valid,
     * or with status {@code 404 (Not Found)} if the utilityMeterDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the utilityMeterDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<UtilityMeterDTO> partialUpdateUtilityMeter(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody UtilityMeterDTO utilityMeterDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update UtilityMeter : {}, {}", id, utilityMeterDTO);
        if (utilityMeterDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, utilityMeterDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!utilityMeterRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<UtilityMeterDTO> result = utilityMeterService.partialUpdate(utilityMeterDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, utilityMeterDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /utility-meters} : get all the Utility Meters.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Utility Meters in body.
     */
    @GetMapping("")
    public ResponseEntity<List<UtilityMeterDTO>> getAllUtilityMeters(
        UtilityMeterCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get UtilityMeters by criteria: {}", criteria);

        Page<UtilityMeterDTO> page = utilityMeterQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /utility-meters/count} : count all the utilityMeters.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countUtilityMeters(UtilityMeterCriteria criteria) {
        LOG.debug("REST request to count UtilityMeters by criteria: {}", criteria);
        return ResponseEntity.ok().body(utilityMeterQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /utility-meters/:id} : get the "id" utilityMeter.
     *
     * @param id the id of the utilityMeterDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the utilityMeterDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<UtilityMeterDTO> getUtilityMeter(@PathVariable("id") Long id) {
        LOG.debug("REST request to get UtilityMeter : {}", id);
        Optional<UtilityMeterDTO> utilityMeterDTO = utilityMeterService.findOne(id);
        return ResponseUtil.wrapOrNotFound(utilityMeterDTO);
    }

    /**
     * {@code DELETE  /utility-meters/:id} : delete the "id" utilityMeter.
     *
     * @param id the id of the utilityMeterDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUtilityMeter(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete UtilityMeter : {}", id);
        utilityMeterService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
