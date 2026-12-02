package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.ProjectResourceAllocationRepository;
import com.ocmms.cmms.service.ProjectResourceAllocationQueryService;
import com.ocmms.cmms.service.ProjectResourceAllocationService;
import com.ocmms.cmms.service.criteria.ProjectResourceAllocationCriteria;
import com.ocmms.cmms.service.dto.ProjectResourceAllocationDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.ProjectResourceAllocation}.
 */
@RestController
@RequestMapping("/api/project-resource-allocations")
public class ProjectResourceAllocationResource {

    private static final Logger LOG = LoggerFactory.getLogger(ProjectResourceAllocationResource.class);

    private static final String ENTITY_NAME = "projectResourceAllocation";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final ProjectResourceAllocationService projectResourceAllocationService;

    private final ProjectResourceAllocationRepository projectResourceAllocationRepository;

    private final ProjectResourceAllocationQueryService projectResourceAllocationQueryService;

    public ProjectResourceAllocationResource(
        ProjectResourceAllocationService projectResourceAllocationService,
        ProjectResourceAllocationRepository projectResourceAllocationRepository,
        ProjectResourceAllocationQueryService projectResourceAllocationQueryService
    ) {
        this.projectResourceAllocationService = projectResourceAllocationService;
        this.projectResourceAllocationRepository = projectResourceAllocationRepository;
        this.projectResourceAllocationQueryService = projectResourceAllocationQueryService;
    }

    /**
     * {@code POST  /project-resource-allocations} : Create a new projectResourceAllocation.
     *
     * @param projectResourceAllocationDTO the projectResourceAllocationDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new projectResourceAllocationDTO, or with status {@code 400 (Bad Request)} if the projectResourceAllocation already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ProjectResourceAllocationDTO> createProjectResourceAllocation(
        @Valid @RequestBody ProjectResourceAllocationDTO projectResourceAllocationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save ProjectResourceAllocation : {}", projectResourceAllocationDTO);
        if (projectResourceAllocationDTO.getId() != null) {
            throw new BadRequestAlertException("A new projectResourceAllocation cannot already have an ID", ENTITY_NAME, "idexists");
        }
        projectResourceAllocationDTO = projectResourceAllocationService.save(projectResourceAllocationDTO);
        return ResponseEntity.created(new URI("/api/project-resource-allocations/" + projectResourceAllocationDTO.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, projectResourceAllocationDTO.getId().toString())
            )
            .body(projectResourceAllocationDTO);
    }

    /**
     * {@code PUT  /project-resource-allocations/:id} : Updates an existing projectResourceAllocation.
     *
     * @param id the id of the projectResourceAllocationDTO to save.
     * @param projectResourceAllocationDTO the projectResourceAllocationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated projectResourceAllocationDTO,
     * or with status {@code 400 (Bad Request)} if the projectResourceAllocationDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the projectResourceAllocationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProjectResourceAllocationDTO> updateProjectResourceAllocation(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ProjectResourceAllocationDTO projectResourceAllocationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ProjectResourceAllocation : {}, {}", id, projectResourceAllocationDTO);
        if (projectResourceAllocationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, projectResourceAllocationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!projectResourceAllocationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        projectResourceAllocationDTO = projectResourceAllocationService.update(projectResourceAllocationDTO);
        return ResponseEntity.ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, projectResourceAllocationDTO.getId().toString())
            )
            .body(projectResourceAllocationDTO);
    }

    /**
     * {@code PATCH  /project-resource-allocations/:id} : Partial updates given fields of an existing projectResourceAllocation, field will ignore if it is null
     *
     * @param id the id of the projectResourceAllocationDTO to save.
     * @param projectResourceAllocationDTO the projectResourceAllocationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated projectResourceAllocationDTO,
     * or with status {@code 400 (Bad Request)} if the projectResourceAllocationDTO is not valid,
     * or with status {@code 404 (Not Found)} if the projectResourceAllocationDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the projectResourceAllocationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ProjectResourceAllocationDTO> partialUpdateProjectResourceAllocation(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ProjectResourceAllocationDTO projectResourceAllocationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ProjectResourceAllocation : {}, {}", id, projectResourceAllocationDTO);
        if (projectResourceAllocationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, projectResourceAllocationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!projectResourceAllocationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ProjectResourceAllocationDTO> result = projectResourceAllocationService.partialUpdate(projectResourceAllocationDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, projectResourceAllocationDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /project-resource-allocations} : get all the Project Resource Allocations.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Project Resource Allocations in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ProjectResourceAllocationDTO>> getAllProjectResourceAllocations(
        ProjectResourceAllocationCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get ProjectResourceAllocations by criteria: {}", criteria);

        Page<ProjectResourceAllocationDTO> page = projectResourceAllocationQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /project-resource-allocations/count} : count all the projectResourceAllocations.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countProjectResourceAllocations(ProjectResourceAllocationCriteria criteria) {
        LOG.debug("REST request to count ProjectResourceAllocations by criteria: {}", criteria);
        return ResponseEntity.ok().body(projectResourceAllocationQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /project-resource-allocations/:id} : get the "id" projectResourceAllocation.
     *
     * @param id the id of the projectResourceAllocationDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the projectResourceAllocationDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProjectResourceAllocationDTO> getProjectResourceAllocation(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ProjectResourceAllocation : {}", id);
        Optional<ProjectResourceAllocationDTO> projectResourceAllocationDTO = projectResourceAllocationService.findOne(id);
        return ResponseUtil.wrapOrNotFound(projectResourceAllocationDTO);
    }

    /**
     * {@code DELETE  /project-resource-allocations/:id} : delete the "id" projectResourceAllocation.
     *
     * @param id the id of the projectResourceAllocationDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProjectResourceAllocation(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ProjectResourceAllocation : {}", id);
        projectResourceAllocationService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
