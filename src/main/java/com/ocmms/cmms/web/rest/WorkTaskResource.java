package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.WorkTaskRepository;
import com.ocmms.cmms.service.WorkTaskQueryService;
import com.ocmms.cmms.service.WorkTaskService;
import com.ocmms.cmms.service.criteria.WorkTaskCriteria;
import com.ocmms.cmms.service.dto.WorkTaskDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.WorkTask}.
 */
@RestController
@RequestMapping("/api/work-tasks")
public class WorkTaskResource {

    private static final Logger LOG = LoggerFactory.getLogger(WorkTaskResource.class);

    private static final String ENTITY_NAME = "workTask";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final WorkTaskService workTaskService;

    private final WorkTaskRepository workTaskRepository;

    private final WorkTaskQueryService workTaskQueryService;

    public WorkTaskResource(
        WorkTaskService workTaskService,
        WorkTaskRepository workTaskRepository,
        WorkTaskQueryService workTaskQueryService
    ) {
        this.workTaskService = workTaskService;
        this.workTaskRepository = workTaskRepository;
        this.workTaskQueryService = workTaskQueryService;
    }

    /**
     * {@code POST  /work-tasks} : Create a new workTask.
     *
     * @param workTaskDTO the workTaskDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new workTaskDTO, or with status {@code 400 (Bad Request)} if the workTask already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<WorkTaskDTO> createWorkTask(@RequestBody WorkTaskDTO workTaskDTO) throws URISyntaxException {
        LOG.debug("REST request to save WorkTask : {}", workTaskDTO);
        if (workTaskDTO.getId() != null) {
            throw new BadRequestAlertException("A new workTask cannot already have an ID", ENTITY_NAME, "idexists");
        }
        workTaskDTO = workTaskService.save(workTaskDTO);
        return ResponseEntity.created(new URI("/api/work-tasks/" + workTaskDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, workTaskDTO.getId().toString()))
            .body(workTaskDTO);
    }

    /**
     * {@code PUT  /work-tasks/:id} : Updates an existing workTask.
     *
     * @param id the id of the workTaskDTO to save.
     * @param workTaskDTO the workTaskDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated workTaskDTO,
     * or with status {@code 400 (Bad Request)} if the workTaskDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the workTaskDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<WorkTaskDTO> updateWorkTask(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody WorkTaskDTO workTaskDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update WorkTask : {}, {}", id, workTaskDTO);
        if (workTaskDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, workTaskDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!workTaskRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        workTaskDTO = workTaskService.update(workTaskDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, workTaskDTO.getId().toString()))
            .body(workTaskDTO);
    }

    /**
     * {@code PATCH  /work-tasks/:id} : Partial updates given fields of an existing workTask, field will ignore if it is null
     *
     * @param id the id of the workTaskDTO to save.
     * @param workTaskDTO the workTaskDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated workTaskDTO,
     * or with status {@code 400 (Bad Request)} if the workTaskDTO is not valid,
     * or with status {@code 404 (Not Found)} if the workTaskDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the workTaskDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<WorkTaskDTO> partialUpdateWorkTask(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody WorkTaskDTO workTaskDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update WorkTask : {}, {}", id, workTaskDTO);
        if (workTaskDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, workTaskDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!workTaskRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<WorkTaskDTO> result = workTaskService.partialUpdate(workTaskDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, workTaskDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /work-tasks} : get all the Work Tasks.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Work Tasks in body.
     */
    @GetMapping("")
    public ResponseEntity<List<WorkTaskDTO>> getAllWorkTasks(
        WorkTaskCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get WorkTasks by criteria: {}", criteria);

        Page<WorkTaskDTO> page = workTaskQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /work-tasks/count} : count all the workTasks.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countWorkTasks(WorkTaskCriteria criteria) {
        LOG.debug("REST request to count WorkTasks by criteria: {}", criteria);
        return ResponseEntity.ok().body(workTaskQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /work-tasks/:id} : get the "id" workTask.
     *
     * @param id the id of the workTaskDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the workTaskDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<WorkTaskDTO> getWorkTask(@PathVariable("id") Long id) {
        LOG.debug("REST request to get WorkTask : {}", id);
        Optional<WorkTaskDTO> workTaskDTO = workTaskService.findOne(id);
        return ResponseUtil.wrapOrNotFound(workTaskDTO);
    }

    /**
     * {@code DELETE  /work-tasks/:id} : delete the "id" workTask.
     *
     * @param id the id of the workTaskDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkTask(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete WorkTask : {}", id);
        workTaskService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
