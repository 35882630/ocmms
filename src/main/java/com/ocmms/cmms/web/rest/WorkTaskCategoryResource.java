package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.WorkTaskCategoryRepository;
import com.ocmms.cmms.service.WorkTaskCategoryQueryService;
import com.ocmms.cmms.service.WorkTaskCategoryService;
import com.ocmms.cmms.service.criteria.WorkTaskCategoryCriteria;
import com.ocmms.cmms.service.dto.WorkTaskCategoryDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.WorkTaskCategory}.
 */
@RestController
@RequestMapping("/api/work-task-categories")
public class WorkTaskCategoryResource {

    private static final Logger LOG = LoggerFactory.getLogger(WorkTaskCategoryResource.class);

    private static final String ENTITY_NAME = "workTaskCategory";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final WorkTaskCategoryService workTaskCategoryService;

    private final WorkTaskCategoryRepository workTaskCategoryRepository;

    private final WorkTaskCategoryQueryService workTaskCategoryQueryService;

    public WorkTaskCategoryResource(
        WorkTaskCategoryService workTaskCategoryService,
        WorkTaskCategoryRepository workTaskCategoryRepository,
        WorkTaskCategoryQueryService workTaskCategoryQueryService
    ) {
        this.workTaskCategoryService = workTaskCategoryService;
        this.workTaskCategoryRepository = workTaskCategoryRepository;
        this.workTaskCategoryQueryService = workTaskCategoryQueryService;
    }

    /**
     * {@code POST  /work-task-categories} : Create a new workTaskCategory.
     *
     * @param workTaskCategoryDTO the workTaskCategoryDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new workTaskCategoryDTO, or with status {@code 400 (Bad Request)} if the workTaskCategory already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<WorkTaskCategoryDTO> createWorkTaskCategory(@RequestBody WorkTaskCategoryDTO workTaskCategoryDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save WorkTaskCategory : {}", workTaskCategoryDTO);
        if (workTaskCategoryDTO.getId() != null) {
            throw new BadRequestAlertException("A new workTaskCategory cannot already have an ID", ENTITY_NAME, "idexists");
        }
        workTaskCategoryDTO = workTaskCategoryService.save(workTaskCategoryDTO);
        return ResponseEntity.created(new URI("/api/work-task-categories/" + workTaskCategoryDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, workTaskCategoryDTO.getId().toString()))
            .body(workTaskCategoryDTO);
    }

    /**
     * {@code PUT  /work-task-categories/:id} : Updates an existing workTaskCategory.
     *
     * @param id the id of the workTaskCategoryDTO to save.
     * @param workTaskCategoryDTO the workTaskCategoryDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated workTaskCategoryDTO,
     * or with status {@code 400 (Bad Request)} if the workTaskCategoryDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the workTaskCategoryDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<WorkTaskCategoryDTO> updateWorkTaskCategory(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody WorkTaskCategoryDTO workTaskCategoryDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update WorkTaskCategory : {}, {}", id, workTaskCategoryDTO);
        if (workTaskCategoryDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, workTaskCategoryDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!workTaskCategoryRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        workTaskCategoryDTO = workTaskCategoryService.update(workTaskCategoryDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, workTaskCategoryDTO.getId().toString()))
            .body(workTaskCategoryDTO);
    }

    /**
     * {@code PATCH  /work-task-categories/:id} : Partial updates given fields of an existing workTaskCategory, field will ignore if it is null
     *
     * @param id the id of the workTaskCategoryDTO to save.
     * @param workTaskCategoryDTO the workTaskCategoryDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated workTaskCategoryDTO,
     * or with status {@code 400 (Bad Request)} if the workTaskCategoryDTO is not valid,
     * or with status {@code 404 (Not Found)} if the workTaskCategoryDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the workTaskCategoryDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<WorkTaskCategoryDTO> partialUpdateWorkTaskCategory(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody WorkTaskCategoryDTO workTaskCategoryDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update WorkTaskCategory : {}, {}", id, workTaskCategoryDTO);
        if (workTaskCategoryDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, workTaskCategoryDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!workTaskCategoryRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<WorkTaskCategoryDTO> result = workTaskCategoryService.partialUpdate(workTaskCategoryDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, workTaskCategoryDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /work-task-categories} : get all the Work Task Categories.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Work Task Categories in body.
     */
    @GetMapping("")
    public ResponseEntity<List<WorkTaskCategoryDTO>> getAllWorkTaskCategories(
        WorkTaskCategoryCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get WorkTaskCategories by criteria: {}", criteria);

        Page<WorkTaskCategoryDTO> page = workTaskCategoryQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /work-task-categories/count} : count all the workTaskCategories.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countWorkTaskCategories(WorkTaskCategoryCriteria criteria) {
        LOG.debug("REST request to count WorkTaskCategories by criteria: {}", criteria);
        return ResponseEntity.ok().body(workTaskCategoryQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /work-task-categories/:id} : get the "id" workTaskCategory.
     *
     * @param id the id of the workTaskCategoryDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the workTaskCategoryDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<WorkTaskCategoryDTO> getWorkTaskCategory(@PathVariable("id") Long id) {
        LOG.debug("REST request to get WorkTaskCategory : {}", id);
        Optional<WorkTaskCategoryDTO> workTaskCategoryDTO = workTaskCategoryService.findOne(id);
        return ResponseUtil.wrapOrNotFound(workTaskCategoryDTO);
    }

    /**
     * {@code DELETE  /work-task-categories/:id} : delete the "id" workTaskCategory.
     *
     * @param id the id of the workTaskCategoryDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkTaskCategory(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete WorkTaskCategory : {}", id);
        workTaskCategoryService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
