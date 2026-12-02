package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.OutputPerManHourRepository;
import com.ocmms.cmms.service.OutputPerManHourQueryService;
import com.ocmms.cmms.service.OutputPerManHourService;
import com.ocmms.cmms.service.criteria.OutputPerManHourCriteria;
import com.ocmms.cmms.service.dto.OutputPerManHourDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.OutputPerManHour}.
 */
@RestController
@RequestMapping("/api/output-per-man-hours")
public class OutputPerManHourResource {

    private static final Logger LOG = LoggerFactory.getLogger(OutputPerManHourResource.class);

    private static final String ENTITY_NAME = "outputPerManHour";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final OutputPerManHourService outputPerManHourService;

    private final OutputPerManHourRepository outputPerManHourRepository;

    private final OutputPerManHourQueryService outputPerManHourQueryService;

    public OutputPerManHourResource(
        OutputPerManHourService outputPerManHourService,
        OutputPerManHourRepository outputPerManHourRepository,
        OutputPerManHourQueryService outputPerManHourQueryService
    ) {
        this.outputPerManHourService = outputPerManHourService;
        this.outputPerManHourRepository = outputPerManHourRepository;
        this.outputPerManHourQueryService = outputPerManHourQueryService;
    }

    /**
     * {@code POST  /output-per-man-hours} : Create a new outputPerManHour.
     *
     * @param outputPerManHourDTO the outputPerManHourDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new outputPerManHourDTO, or with status {@code 400 (Bad Request)} if the outputPerManHour already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<OutputPerManHourDTO> createOutputPerManHour(@RequestBody OutputPerManHourDTO outputPerManHourDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save OutputPerManHour : {}", outputPerManHourDTO);
        if (outputPerManHourDTO.getId() != null) {
            throw new BadRequestAlertException("A new outputPerManHour cannot already have an ID", ENTITY_NAME, "idexists");
        }
        outputPerManHourDTO = outputPerManHourService.save(outputPerManHourDTO);
        return ResponseEntity.created(new URI("/api/output-per-man-hours/" + outputPerManHourDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, outputPerManHourDTO.getId().toString()))
            .body(outputPerManHourDTO);
    }

    /**
     * {@code PUT  /output-per-man-hours/:id} : Updates an existing outputPerManHour.
     *
     * @param id the id of the outputPerManHourDTO to save.
     * @param outputPerManHourDTO the outputPerManHourDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated outputPerManHourDTO,
     * or with status {@code 400 (Bad Request)} if the outputPerManHourDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the outputPerManHourDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<OutputPerManHourDTO> updateOutputPerManHour(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody OutputPerManHourDTO outputPerManHourDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update OutputPerManHour : {}, {}", id, outputPerManHourDTO);
        if (outputPerManHourDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, outputPerManHourDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!outputPerManHourRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        outputPerManHourDTO = outputPerManHourService.update(outputPerManHourDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, outputPerManHourDTO.getId().toString()))
            .body(outputPerManHourDTO);
    }

    /**
     * {@code PATCH  /output-per-man-hours/:id} : Partial updates given fields of an existing outputPerManHour, field will ignore if it is null
     *
     * @param id the id of the outputPerManHourDTO to save.
     * @param outputPerManHourDTO the outputPerManHourDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated outputPerManHourDTO,
     * or with status {@code 400 (Bad Request)} if the outputPerManHourDTO is not valid,
     * or with status {@code 404 (Not Found)} if the outputPerManHourDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the outputPerManHourDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<OutputPerManHourDTO> partialUpdateOutputPerManHour(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody OutputPerManHourDTO outputPerManHourDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update OutputPerManHour : {}, {}", id, outputPerManHourDTO);
        if (outputPerManHourDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, outputPerManHourDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!outputPerManHourRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<OutputPerManHourDTO> result = outputPerManHourService.partialUpdate(outputPerManHourDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, outputPerManHourDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /output-per-man-hours} : get all the Output Per Man Hours.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Output Per Man Hours in body.
     */
    @GetMapping("")
    public ResponseEntity<List<OutputPerManHourDTO>> getAllOutputPerManHours(
        OutputPerManHourCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get OutputPerManHours by criteria: {}", criteria);

        Page<OutputPerManHourDTO> page = outputPerManHourQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /output-per-man-hours/count} : count all the outputPerManHours.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countOutputPerManHours(OutputPerManHourCriteria criteria) {
        LOG.debug("REST request to count OutputPerManHours by criteria: {}", criteria);
        return ResponseEntity.ok().body(outputPerManHourQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /output-per-man-hours/:id} : get the "id" outputPerManHour.
     *
     * @param id the id of the outputPerManHourDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the outputPerManHourDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<OutputPerManHourDTO> getOutputPerManHour(@PathVariable("id") Long id) {
        LOG.debug("REST request to get OutputPerManHour : {}", id);
        Optional<OutputPerManHourDTO> outputPerManHourDTO = outputPerManHourService.findOne(id);
        return ResponseUtil.wrapOrNotFound(outputPerManHourDTO);
    }

    /**
     * {@code DELETE  /output-per-man-hours/:id} : delete the "id" outputPerManHour.
     *
     * @param id the id of the outputPerManHourDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOutputPerManHour(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete OutputPerManHour : {}", id);
        outputPerManHourService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
