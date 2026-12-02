package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.WorkHourSummaryRepository;
import com.ocmms.cmms.service.WorkHourSummaryQueryService;
import com.ocmms.cmms.service.WorkHourSummaryService;
import com.ocmms.cmms.service.criteria.WorkHourSummaryCriteria;
import com.ocmms.cmms.service.dto.WorkHourSummaryDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.WorkHourSummary}.
 */
@RestController
@RequestMapping("/api/work-hour-summaries")
public class WorkHourSummaryResource {

    private static final Logger LOG = LoggerFactory.getLogger(WorkHourSummaryResource.class);

    private static final String ENTITY_NAME = "workHourSummary";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final WorkHourSummaryService workHourSummaryService;

    private final WorkHourSummaryRepository workHourSummaryRepository;

    private final WorkHourSummaryQueryService workHourSummaryQueryService;

    public WorkHourSummaryResource(
        WorkHourSummaryService workHourSummaryService,
        WorkHourSummaryRepository workHourSummaryRepository,
        WorkHourSummaryQueryService workHourSummaryQueryService
    ) {
        this.workHourSummaryService = workHourSummaryService;
        this.workHourSummaryRepository = workHourSummaryRepository;
        this.workHourSummaryQueryService = workHourSummaryQueryService;
    }

    /**
     * {@code POST  /work-hour-summaries} : Create a new workHourSummary.
     *
     * @param workHourSummaryDTO the workHourSummaryDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new workHourSummaryDTO, or with status {@code 400 (Bad Request)} if the workHourSummary already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<WorkHourSummaryDTO> createWorkHourSummary(@Valid @RequestBody WorkHourSummaryDTO workHourSummaryDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save WorkHourSummary : {}", workHourSummaryDTO);
        if (workHourSummaryDTO.getId() != null) {
            throw new BadRequestAlertException("A new workHourSummary cannot already have an ID", ENTITY_NAME, "idexists");
        }
        workHourSummaryDTO = workHourSummaryService.save(workHourSummaryDTO);
        return ResponseEntity.created(new URI("/api/work-hour-summaries/" + workHourSummaryDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, workHourSummaryDTO.getId().toString()))
            .body(workHourSummaryDTO);
    }

    /**
     * {@code PUT  /work-hour-summaries/:id} : Updates an existing workHourSummary.
     *
     * @param id the id of the workHourSummaryDTO to save.
     * @param workHourSummaryDTO the workHourSummaryDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated workHourSummaryDTO,
     * or with status {@code 400 (Bad Request)} if the workHourSummaryDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the workHourSummaryDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<WorkHourSummaryDTO> updateWorkHourSummary(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody WorkHourSummaryDTO workHourSummaryDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update WorkHourSummary : {}, {}", id, workHourSummaryDTO);
        if (workHourSummaryDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, workHourSummaryDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!workHourSummaryRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        workHourSummaryDTO = workHourSummaryService.update(workHourSummaryDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, workHourSummaryDTO.getId().toString()))
            .body(workHourSummaryDTO);
    }

    /**
     * {@code PATCH  /work-hour-summaries/:id} : Partial updates given fields of an existing workHourSummary, field will ignore if it is null
     *
     * @param id the id of the workHourSummaryDTO to save.
     * @param workHourSummaryDTO the workHourSummaryDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated workHourSummaryDTO,
     * or with status {@code 400 (Bad Request)} if the workHourSummaryDTO is not valid,
     * or with status {@code 404 (Not Found)} if the workHourSummaryDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the workHourSummaryDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<WorkHourSummaryDTO> partialUpdateWorkHourSummary(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody WorkHourSummaryDTO workHourSummaryDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update WorkHourSummary : {}, {}", id, workHourSummaryDTO);
        if (workHourSummaryDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, workHourSummaryDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!workHourSummaryRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<WorkHourSummaryDTO> result = workHourSummaryService.partialUpdate(workHourSummaryDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, workHourSummaryDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /work-hour-summaries} : get all the Work Hour Summaries.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Work Hour Summaries in body.
     */
    @GetMapping("")
    public ResponseEntity<List<WorkHourSummaryDTO>> getAllWorkHourSummaries(
        WorkHourSummaryCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get WorkHourSummaries by criteria: {}", criteria);

        Page<WorkHourSummaryDTO> page = workHourSummaryQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /work-hour-summaries/count} : count all the workHourSummaries.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countWorkHourSummaries(WorkHourSummaryCriteria criteria) {
        LOG.debug("REST request to count WorkHourSummaries by criteria: {}", criteria);
        return ResponseEntity.ok().body(workHourSummaryQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /work-hour-summaries/:id} : get the "id" workHourSummary.
     *
     * @param id the id of the workHourSummaryDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the workHourSummaryDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<WorkHourSummaryDTO> getWorkHourSummary(@PathVariable("id") Long id) {
        LOG.debug("REST request to get WorkHourSummary : {}", id);
        Optional<WorkHourSummaryDTO> workHourSummaryDTO = workHourSummaryService.findOne(id);
        return ResponseUtil.wrapOrNotFound(workHourSummaryDTO);
    }

    /**
     * {@code DELETE  /work-hour-summaries/:id} : delete the "id" workHourSummary.
     *
     * @param id the id of the workHourSummaryDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkHourSummary(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete WorkHourSummary : {}", id);
        workHourSummaryService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
