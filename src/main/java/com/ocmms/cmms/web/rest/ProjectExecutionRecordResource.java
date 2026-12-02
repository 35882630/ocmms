package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.ProjectExecutionRecordRepository;
import com.ocmms.cmms.service.ProjectExecutionRecordQueryService;
import com.ocmms.cmms.service.ProjectExecutionRecordService;
import com.ocmms.cmms.service.criteria.ProjectExecutionRecordCriteria;
import com.ocmms.cmms.service.dto.ProjectExecutionRecordDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.ProjectExecutionRecord}.
 */
@RestController
@RequestMapping("/api/project-execution-records")
public class ProjectExecutionRecordResource {

    private static final Logger LOG = LoggerFactory.getLogger(ProjectExecutionRecordResource.class);

    private static final String ENTITY_NAME = "projectExecutionRecord";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final ProjectExecutionRecordService projectExecutionRecordService;

    private final ProjectExecutionRecordRepository projectExecutionRecordRepository;

    private final ProjectExecutionRecordQueryService projectExecutionRecordQueryService;

    public ProjectExecutionRecordResource(
        ProjectExecutionRecordService projectExecutionRecordService,
        ProjectExecutionRecordRepository projectExecutionRecordRepository,
        ProjectExecutionRecordQueryService projectExecutionRecordQueryService
    ) {
        this.projectExecutionRecordService = projectExecutionRecordService;
        this.projectExecutionRecordRepository = projectExecutionRecordRepository;
        this.projectExecutionRecordQueryService = projectExecutionRecordQueryService;
    }

    /**
     * {@code POST  /project-execution-records} : Create a new projectExecutionRecord.
     *
     * @param projectExecutionRecordDTO the projectExecutionRecordDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new projectExecutionRecordDTO, or with status {@code 400 (Bad Request)} if the projectExecutionRecord already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ProjectExecutionRecordDTO> createProjectExecutionRecord(
        @Valid @RequestBody ProjectExecutionRecordDTO projectExecutionRecordDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save ProjectExecutionRecord : {}", projectExecutionRecordDTO);
        if (projectExecutionRecordDTO.getId() != null) {
            throw new BadRequestAlertException("A new projectExecutionRecord cannot already have an ID", ENTITY_NAME, "idexists");
        }
        projectExecutionRecordDTO = projectExecutionRecordService.save(projectExecutionRecordDTO);
        return ResponseEntity.created(new URI("/api/project-execution-records/" + projectExecutionRecordDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, projectExecutionRecordDTO.getId().toString()))
            .body(projectExecutionRecordDTO);
    }

    /**
     * {@code PUT  /project-execution-records/:id} : Updates an existing projectExecutionRecord.
     *
     * @param id the id of the projectExecutionRecordDTO to save.
     * @param projectExecutionRecordDTO the projectExecutionRecordDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated projectExecutionRecordDTO,
     * or with status {@code 400 (Bad Request)} if the projectExecutionRecordDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the projectExecutionRecordDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProjectExecutionRecordDTO> updateProjectExecutionRecord(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ProjectExecutionRecordDTO projectExecutionRecordDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ProjectExecutionRecord : {}, {}", id, projectExecutionRecordDTO);
        if (projectExecutionRecordDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, projectExecutionRecordDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!projectExecutionRecordRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        projectExecutionRecordDTO = projectExecutionRecordService.update(projectExecutionRecordDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, projectExecutionRecordDTO.getId().toString()))
            .body(projectExecutionRecordDTO);
    }

    /**
     * {@code PATCH  /project-execution-records/:id} : Partial updates given fields of an existing projectExecutionRecord, field will ignore if it is null
     *
     * @param id the id of the projectExecutionRecordDTO to save.
     * @param projectExecutionRecordDTO the projectExecutionRecordDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated projectExecutionRecordDTO,
     * or with status {@code 400 (Bad Request)} if the projectExecutionRecordDTO is not valid,
     * or with status {@code 404 (Not Found)} if the projectExecutionRecordDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the projectExecutionRecordDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ProjectExecutionRecordDTO> partialUpdateProjectExecutionRecord(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ProjectExecutionRecordDTO projectExecutionRecordDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ProjectExecutionRecord : {}, {}", id, projectExecutionRecordDTO);
        if (projectExecutionRecordDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, projectExecutionRecordDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!projectExecutionRecordRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ProjectExecutionRecordDTO> result = projectExecutionRecordService.partialUpdate(projectExecutionRecordDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, projectExecutionRecordDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /project-execution-records} : get all the Project Execution Records.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Project Execution Records in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ProjectExecutionRecordDTO>> getAllProjectExecutionRecords(
        ProjectExecutionRecordCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get ProjectExecutionRecords by criteria: {}", criteria);

        Page<ProjectExecutionRecordDTO> page = projectExecutionRecordQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /project-execution-records/count} : count all the projectExecutionRecords.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countProjectExecutionRecords(ProjectExecutionRecordCriteria criteria) {
        LOG.debug("REST request to count ProjectExecutionRecords by criteria: {}", criteria);
        return ResponseEntity.ok().body(projectExecutionRecordQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /project-execution-records/:id} : get the "id" projectExecutionRecord.
     *
     * @param id the id of the projectExecutionRecordDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the projectExecutionRecordDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProjectExecutionRecordDTO> getProjectExecutionRecord(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ProjectExecutionRecord : {}", id);
        Optional<ProjectExecutionRecordDTO> projectExecutionRecordDTO = projectExecutionRecordService.findOne(id);
        return ResponseUtil.wrapOrNotFound(projectExecutionRecordDTO);
    }

    /**
     * {@code DELETE  /project-execution-records/:id} : delete the "id" projectExecutionRecord.
     *
     * @param id the id of the projectExecutionRecordDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProjectExecutionRecord(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ProjectExecutionRecord : {}", id);
        projectExecutionRecordService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
