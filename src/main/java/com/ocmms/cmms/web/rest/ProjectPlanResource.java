package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.ProjectPlanRepository;
import com.ocmms.cmms.service.ProjectPlanQueryService;
import com.ocmms.cmms.service.ProjectPlanService;
import com.ocmms.cmms.service.criteria.ProjectPlanCriteria;
import com.ocmms.cmms.service.dto.ProjectPlanDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.ProjectPlan}.
 */
@RestController
@RequestMapping("/api/project-plans")
public class ProjectPlanResource {

    private static final Logger LOG = LoggerFactory.getLogger(ProjectPlanResource.class);

    private static final String ENTITY_NAME = "projectPlan";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final ProjectPlanService projectPlanService;

    private final ProjectPlanRepository projectPlanRepository;

    private final ProjectPlanQueryService projectPlanQueryService;

    public ProjectPlanResource(
        ProjectPlanService projectPlanService,
        ProjectPlanRepository projectPlanRepository,
        ProjectPlanQueryService projectPlanQueryService
    ) {
        this.projectPlanService = projectPlanService;
        this.projectPlanRepository = projectPlanRepository;
        this.projectPlanQueryService = projectPlanQueryService;
    }

    /**
     * {@code POST  /project-plans} : Create a new projectPlan.
     *
     * @param projectPlanDTO the projectPlanDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new projectPlanDTO, or with status {@code 400 (Bad Request)} if the projectPlan already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ProjectPlanDTO> createProjectPlan(@Valid @RequestBody ProjectPlanDTO projectPlanDTO) throws URISyntaxException {
        LOG.debug("REST request to save ProjectPlan : {}", projectPlanDTO);
        if (projectPlanDTO.getId() != null) {
            throw new BadRequestAlertException("A new projectPlan cannot already have an ID", ENTITY_NAME, "idexists");
        }
        projectPlanDTO = projectPlanService.save(projectPlanDTO);
        return ResponseEntity.created(new URI("/api/project-plans/" + projectPlanDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, projectPlanDTO.getId().toString()))
            .body(projectPlanDTO);
    }

    /**
     * {@code PUT  /project-plans/:id} : Updates an existing projectPlan.
     *
     * @param id the id of the projectPlanDTO to save.
     * @param projectPlanDTO the projectPlanDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated projectPlanDTO,
     * or with status {@code 400 (Bad Request)} if the projectPlanDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the projectPlanDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProjectPlanDTO> updateProjectPlan(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ProjectPlanDTO projectPlanDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ProjectPlan : {}, {}", id, projectPlanDTO);
        if (projectPlanDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, projectPlanDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!projectPlanRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        projectPlanDTO = projectPlanService.update(projectPlanDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, projectPlanDTO.getId().toString()))
            .body(projectPlanDTO);
    }

    /**
     * {@code PATCH  /project-plans/:id} : Partial updates given fields of an existing projectPlan, field will ignore if it is null
     *
     * @param id the id of the projectPlanDTO to save.
     * @param projectPlanDTO the projectPlanDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated projectPlanDTO,
     * or with status {@code 400 (Bad Request)} if the projectPlanDTO is not valid,
     * or with status {@code 404 (Not Found)} if the projectPlanDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the projectPlanDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ProjectPlanDTO> partialUpdateProjectPlan(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ProjectPlanDTO projectPlanDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ProjectPlan : {}, {}", id, projectPlanDTO);
        if (projectPlanDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, projectPlanDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!projectPlanRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ProjectPlanDTO> result = projectPlanService.partialUpdate(projectPlanDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, projectPlanDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /project-plans} : get all the Project Plans.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Project Plans in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ProjectPlanDTO>> getAllProjectPlans(
        ProjectPlanCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get ProjectPlans by criteria: {}", criteria);

        Page<ProjectPlanDTO> page = projectPlanQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /project-plans/count} : count all the projectPlans.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countProjectPlans(ProjectPlanCriteria criteria) {
        LOG.debug("REST request to count ProjectPlans by criteria: {}", criteria);
        return ResponseEntity.ok().body(projectPlanQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /project-plans/:id} : get the "id" projectPlan.
     *
     * @param id the id of the projectPlanDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the projectPlanDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProjectPlanDTO> getProjectPlan(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ProjectPlan : {}", id);
        Optional<ProjectPlanDTO> projectPlanDTO = projectPlanService.findOne(id);
        return ResponseUtil.wrapOrNotFound(projectPlanDTO);
    }

    /**
     * {@code DELETE  /project-plans/:id} : delete the "id" projectPlan.
     *
     * @param id the id of the projectPlanDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProjectPlan(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ProjectPlan : {}", id);
        projectPlanService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
