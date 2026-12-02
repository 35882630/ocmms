package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.ProjectCostRecordRepository;
import com.ocmms.cmms.service.ProjectCostRecordQueryService;
import com.ocmms.cmms.service.ProjectCostRecordService;
import com.ocmms.cmms.service.criteria.ProjectCostRecordCriteria;
import com.ocmms.cmms.service.dto.ProjectCostRecordDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.ProjectCostRecord}.
 */
@RestController
@RequestMapping("/api/project-cost-records")
public class ProjectCostRecordResource {

    private static final Logger LOG = LoggerFactory.getLogger(ProjectCostRecordResource.class);

    private static final String ENTITY_NAME = "projectCostRecord";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final ProjectCostRecordService projectCostRecordService;

    private final ProjectCostRecordRepository projectCostRecordRepository;

    private final ProjectCostRecordQueryService projectCostRecordQueryService;

    public ProjectCostRecordResource(
        ProjectCostRecordService projectCostRecordService,
        ProjectCostRecordRepository projectCostRecordRepository,
        ProjectCostRecordQueryService projectCostRecordQueryService
    ) {
        this.projectCostRecordService = projectCostRecordService;
        this.projectCostRecordRepository = projectCostRecordRepository;
        this.projectCostRecordQueryService = projectCostRecordQueryService;
    }

    /**
     * {@code POST  /project-cost-records} : Create a new projectCostRecord.
     *
     * @param projectCostRecordDTO the projectCostRecordDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new projectCostRecordDTO, or with status {@code 400 (Bad Request)} if the projectCostRecord already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ProjectCostRecordDTO> createProjectCostRecord(@Valid @RequestBody ProjectCostRecordDTO projectCostRecordDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save ProjectCostRecord : {}", projectCostRecordDTO);
        if (projectCostRecordDTO.getId() != null) {
            throw new BadRequestAlertException("A new projectCostRecord cannot already have an ID", ENTITY_NAME, "idexists");
        }
        projectCostRecordDTO = projectCostRecordService.save(projectCostRecordDTO);
        return ResponseEntity.created(new URI("/api/project-cost-records/" + projectCostRecordDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, projectCostRecordDTO.getId().toString()))
            .body(projectCostRecordDTO);
    }

    /**
     * {@code PUT  /project-cost-records/:id} : Updates an existing projectCostRecord.
     *
     * @param id the id of the projectCostRecordDTO to save.
     * @param projectCostRecordDTO the projectCostRecordDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated projectCostRecordDTO,
     * or with status {@code 400 (Bad Request)} if the projectCostRecordDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the projectCostRecordDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProjectCostRecordDTO> updateProjectCostRecord(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ProjectCostRecordDTO projectCostRecordDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ProjectCostRecord : {}, {}", id, projectCostRecordDTO);
        if (projectCostRecordDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, projectCostRecordDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!projectCostRecordRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        projectCostRecordDTO = projectCostRecordService.update(projectCostRecordDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, projectCostRecordDTO.getId().toString()))
            .body(projectCostRecordDTO);
    }

    /**
     * {@code PATCH  /project-cost-records/:id} : Partial updates given fields of an existing projectCostRecord, field will ignore if it is null
     *
     * @param id the id of the projectCostRecordDTO to save.
     * @param projectCostRecordDTO the projectCostRecordDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated projectCostRecordDTO,
     * or with status {@code 400 (Bad Request)} if the projectCostRecordDTO is not valid,
     * or with status {@code 404 (Not Found)} if the projectCostRecordDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the projectCostRecordDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ProjectCostRecordDTO> partialUpdateProjectCostRecord(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ProjectCostRecordDTO projectCostRecordDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ProjectCostRecord : {}, {}", id, projectCostRecordDTO);
        if (projectCostRecordDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, projectCostRecordDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!projectCostRecordRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ProjectCostRecordDTO> result = projectCostRecordService.partialUpdate(projectCostRecordDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, projectCostRecordDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /project-cost-records} : get all the Project Cost Records.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Project Cost Records in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ProjectCostRecordDTO>> getAllProjectCostRecords(
        ProjectCostRecordCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get ProjectCostRecords by criteria: {}", criteria);

        Page<ProjectCostRecordDTO> page = projectCostRecordQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /project-cost-records/count} : count all the projectCostRecords.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countProjectCostRecords(ProjectCostRecordCriteria criteria) {
        LOG.debug("REST request to count ProjectCostRecords by criteria: {}", criteria);
        return ResponseEntity.ok().body(projectCostRecordQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /project-cost-records/:id} : get the "id" projectCostRecord.
     *
     * @param id the id of the projectCostRecordDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the projectCostRecordDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProjectCostRecordDTO> getProjectCostRecord(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ProjectCostRecord : {}", id);
        Optional<ProjectCostRecordDTO> projectCostRecordDTO = projectCostRecordService.findOne(id);
        return ResponseUtil.wrapOrNotFound(projectCostRecordDTO);
    }

    /**
     * {@code DELETE  /project-cost-records/:id} : delete the "id" projectCostRecord.
     *
     * @param id the id of the projectCostRecordDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProjectCostRecord(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ProjectCostRecord : {}", id);
        projectCostRecordService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
