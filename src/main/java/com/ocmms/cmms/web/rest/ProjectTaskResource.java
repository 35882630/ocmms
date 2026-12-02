package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.ProjectTaskRepository;
import com.ocmms.cmms.service.ProjectTaskQueryService;
import com.ocmms.cmms.service.ProjectTaskService;
import com.ocmms.cmms.service.criteria.ProjectTaskCriteria;
import com.ocmms.cmms.service.dto.ProjectTaskDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.ProjectTask}.
 */
@RestController
@RequestMapping("/api/project-tasks")
public class ProjectTaskResource {

    private static final Logger LOG = LoggerFactory.getLogger(ProjectTaskResource.class);

    private static final String ENTITY_NAME = "projectTask";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final ProjectTaskService projectTaskService;

    private final ProjectTaskRepository projectTaskRepository;

    private final ProjectTaskQueryService projectTaskQueryService;

    public ProjectTaskResource(
        ProjectTaskService projectTaskService,
        ProjectTaskRepository projectTaskRepository,
        ProjectTaskQueryService projectTaskQueryService
    ) {
        this.projectTaskService = projectTaskService;
        this.projectTaskRepository = projectTaskRepository;
        this.projectTaskQueryService = projectTaskQueryService;
    }

    /**
     * {@code POST  /project-tasks} : Create a new projectTask.
     *
     * @param projectTaskDTO the projectTaskDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new projectTaskDTO, or with status {@code 400 (Bad Request)} if the projectTask already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ProjectTaskDTO> createProjectTask(@Valid @RequestBody ProjectTaskDTO projectTaskDTO) throws URISyntaxException {
        LOG.debug("REST request to save ProjectTask : {}", projectTaskDTO);
        if (projectTaskDTO.getId() != null) {
            throw new BadRequestAlertException("A new projectTask cannot already have an ID", ENTITY_NAME, "idexists");
        }
        projectTaskDTO = projectTaskService.save(projectTaskDTO);
        return ResponseEntity.created(new URI("/api/project-tasks/" + projectTaskDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, projectTaskDTO.getId().toString()))
            .body(projectTaskDTO);
    }

    /**
     * {@code PUT  /project-tasks/:id} : Updates an existing projectTask.
     *
     * @param id the id of the projectTaskDTO to save.
     * @param projectTaskDTO the projectTaskDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated projectTaskDTO,
     * or with status {@code 400 (Bad Request)} if the projectTaskDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the projectTaskDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProjectTaskDTO> updateProjectTask(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ProjectTaskDTO projectTaskDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ProjectTask : {}, {}", id, projectTaskDTO);
        if (projectTaskDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, projectTaskDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!projectTaskRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        projectTaskDTO = projectTaskService.update(projectTaskDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, projectTaskDTO.getId().toString()))
            .body(projectTaskDTO);
    }

    /**
     * {@code PATCH  /project-tasks/:id} : Partial updates given fields of an existing projectTask, field will ignore if it is null
     *
     * @param id the id of the projectTaskDTO to save.
     * @param projectTaskDTO the projectTaskDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated projectTaskDTO,
     * or with status {@code 400 (Bad Request)} if the projectTaskDTO is not valid,
     * or with status {@code 404 (Not Found)} if the projectTaskDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the projectTaskDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ProjectTaskDTO> partialUpdateProjectTask(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ProjectTaskDTO projectTaskDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ProjectTask : {}, {}", id, projectTaskDTO);
        if (projectTaskDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, projectTaskDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!projectTaskRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ProjectTaskDTO> result = projectTaskService.partialUpdate(projectTaskDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, projectTaskDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /project-tasks} : get all the Project Tasks.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Project Tasks in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ProjectTaskDTO>> getAllProjectTasks(
        ProjectTaskCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get ProjectTasks by criteria: {}", criteria);

        Page<ProjectTaskDTO> page = projectTaskQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /project-tasks/count} : count all the projectTasks.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countProjectTasks(ProjectTaskCriteria criteria) {
        LOG.debug("REST request to count ProjectTasks by criteria: {}", criteria);
        return ResponseEntity.ok().body(projectTaskQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /project-tasks/:id} : get the "id" projectTask.
     *
     * @param id the id of the projectTaskDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the projectTaskDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProjectTaskDTO> getProjectTask(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ProjectTask : {}", id);
        Optional<ProjectTaskDTO> projectTaskDTO = projectTaskService.findOne(id);
        return ResponseUtil.wrapOrNotFound(projectTaskDTO);
    }

    /**
     * {@code DELETE  /project-tasks/:id} : delete the "id" projectTask.
     *
     * @param id the id of the projectTaskDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProjectTask(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ProjectTask : {}", id);
        projectTaskService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
