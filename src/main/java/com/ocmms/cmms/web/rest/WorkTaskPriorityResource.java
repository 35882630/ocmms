package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.WorkTaskPriorityRepository;
import com.ocmms.cmms.service.WorkTaskPriorityQueryService;
import com.ocmms.cmms.service.WorkTaskPriorityService;
import com.ocmms.cmms.service.criteria.WorkTaskPriorityCriteria;
import com.ocmms.cmms.service.dto.WorkTaskPriorityDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.WorkTaskPriority}.
 */
@RestController
@RequestMapping("/api/work-task-priorities")
public class WorkTaskPriorityResource {

    private static final Logger LOG = LoggerFactory.getLogger(WorkTaskPriorityResource.class);

    private static final String ENTITY_NAME = "workTaskPriority";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final WorkTaskPriorityService workTaskPriorityService;

    private final WorkTaskPriorityRepository workTaskPriorityRepository;

    private final WorkTaskPriorityQueryService workTaskPriorityQueryService;

    public WorkTaskPriorityResource(
        WorkTaskPriorityService workTaskPriorityService,
        WorkTaskPriorityRepository workTaskPriorityRepository,
        WorkTaskPriorityQueryService workTaskPriorityQueryService
    ) {
        this.workTaskPriorityService = workTaskPriorityService;
        this.workTaskPriorityRepository = workTaskPriorityRepository;
        this.workTaskPriorityQueryService = workTaskPriorityQueryService;
    }

    /**
     * {@code POST  /work-task-priorities} : Create a new workTaskPriority.
     *
     * @param workTaskPriorityDTO the workTaskPriorityDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new workTaskPriorityDTO, or with status {@code 400 (Bad Request)} if the workTaskPriority already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<WorkTaskPriorityDTO> createWorkTaskPriority(@RequestBody WorkTaskPriorityDTO workTaskPriorityDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save WorkTaskPriority : {}", workTaskPriorityDTO);
        if (workTaskPriorityDTO.getId() != null) {
            throw new BadRequestAlertException("A new workTaskPriority cannot already have an ID", ENTITY_NAME, "idexists");
        }
        workTaskPriorityDTO = workTaskPriorityService.save(workTaskPriorityDTO);
        return ResponseEntity.created(new URI("/api/work-task-priorities/" + workTaskPriorityDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, workTaskPriorityDTO.getId().toString()))
            .body(workTaskPriorityDTO);
    }

    /**
     * {@code PUT  /work-task-priorities/:id} : Updates an existing workTaskPriority.
     *
     * @param id the id of the workTaskPriorityDTO to save.
     * @param workTaskPriorityDTO the workTaskPriorityDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated workTaskPriorityDTO,
     * or with status {@code 400 (Bad Request)} if the workTaskPriorityDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the workTaskPriorityDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<WorkTaskPriorityDTO> updateWorkTaskPriority(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody WorkTaskPriorityDTO workTaskPriorityDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update WorkTaskPriority : {}, {}", id, workTaskPriorityDTO);
        if (workTaskPriorityDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, workTaskPriorityDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!workTaskPriorityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        workTaskPriorityDTO = workTaskPriorityService.update(workTaskPriorityDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, workTaskPriorityDTO.getId().toString()))
            .body(workTaskPriorityDTO);
    }

    /**
     * {@code PATCH  /work-task-priorities/:id} : Partial updates given fields of an existing workTaskPriority, field will ignore if it is null
     *
     * @param id the id of the workTaskPriorityDTO to save.
     * @param workTaskPriorityDTO the workTaskPriorityDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated workTaskPriorityDTO,
     * or with status {@code 400 (Bad Request)} if the workTaskPriorityDTO is not valid,
     * or with status {@code 404 (Not Found)} if the workTaskPriorityDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the workTaskPriorityDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<WorkTaskPriorityDTO> partialUpdateWorkTaskPriority(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody WorkTaskPriorityDTO workTaskPriorityDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update WorkTaskPriority : {}, {}", id, workTaskPriorityDTO);
        if (workTaskPriorityDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, workTaskPriorityDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!workTaskPriorityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<WorkTaskPriorityDTO> result = workTaskPriorityService.partialUpdate(workTaskPriorityDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, workTaskPriorityDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /work-task-priorities} : get all the Work Task Priorities.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Work Task Priorities in body.
     */
    @GetMapping("")
    public ResponseEntity<List<WorkTaskPriorityDTO>> getAllWorkTaskPriorities(
        WorkTaskPriorityCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get WorkTaskPriorities by criteria: {}", criteria);

        Page<WorkTaskPriorityDTO> page = workTaskPriorityQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /work-task-priorities/count} : count all the workTaskPriorities.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countWorkTaskPriorities(WorkTaskPriorityCriteria criteria) {
        LOG.debug("REST request to count WorkTaskPriorities by criteria: {}", criteria);
        return ResponseEntity.ok().body(workTaskPriorityQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /work-task-priorities/:id} : get the "id" workTaskPriority.
     *
     * @param id the id of the workTaskPriorityDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the workTaskPriorityDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<WorkTaskPriorityDTO> getWorkTaskPriority(@PathVariable("id") Long id) {
        LOG.debug("REST request to get WorkTaskPriority : {}", id);
        Optional<WorkTaskPriorityDTO> workTaskPriorityDTO = workTaskPriorityService.findOne(id);
        return ResponseUtil.wrapOrNotFound(workTaskPriorityDTO);
    }

    /**
     * {@code DELETE  /work-task-priorities/:id} : delete the "id" workTaskPriority.
     *
     * @param id the id of the workTaskPriorityDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkTaskPriority(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete WorkTaskPriority : {}", id);
        workTaskPriorityService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
