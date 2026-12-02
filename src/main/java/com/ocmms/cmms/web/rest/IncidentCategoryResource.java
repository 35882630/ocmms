package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.IncidentCategoryRepository;
import com.ocmms.cmms.service.IncidentCategoryQueryService;
import com.ocmms.cmms.service.IncidentCategoryService;
import com.ocmms.cmms.service.criteria.IncidentCategoryCriteria;
import com.ocmms.cmms.service.dto.IncidentCategoryDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.IncidentCategory}.
 */
@RestController
@RequestMapping("/api/incident-categories")
public class IncidentCategoryResource {

    private static final Logger LOG = LoggerFactory.getLogger(IncidentCategoryResource.class);

    private static final String ENTITY_NAME = "incidentCategory";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final IncidentCategoryService incidentCategoryService;

    private final IncidentCategoryRepository incidentCategoryRepository;

    private final IncidentCategoryQueryService incidentCategoryQueryService;

    public IncidentCategoryResource(
        IncidentCategoryService incidentCategoryService,
        IncidentCategoryRepository incidentCategoryRepository,
        IncidentCategoryQueryService incidentCategoryQueryService
    ) {
        this.incidentCategoryService = incidentCategoryService;
        this.incidentCategoryRepository = incidentCategoryRepository;
        this.incidentCategoryQueryService = incidentCategoryQueryService;
    }

    /**
     * {@code POST  /incident-categories} : Create a new incidentCategory.
     *
     * @param incidentCategoryDTO the incidentCategoryDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new incidentCategoryDTO, or with status {@code 400 (Bad Request)} if the incidentCategory already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<IncidentCategoryDTO> createIncidentCategory(@RequestBody IncidentCategoryDTO incidentCategoryDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save IncidentCategory : {}", incidentCategoryDTO);
        if (incidentCategoryDTO.getId() != null) {
            throw new BadRequestAlertException("A new incidentCategory cannot already have an ID", ENTITY_NAME, "idexists");
        }
        incidentCategoryDTO = incidentCategoryService.save(incidentCategoryDTO);
        return ResponseEntity.created(new URI("/api/incident-categories/" + incidentCategoryDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, incidentCategoryDTO.getId().toString()))
            .body(incidentCategoryDTO);
    }

    /**
     * {@code PUT  /incident-categories/:id} : Updates an existing incidentCategory.
     *
     * @param id the id of the incidentCategoryDTO to save.
     * @param incidentCategoryDTO the incidentCategoryDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated incidentCategoryDTO,
     * or with status {@code 400 (Bad Request)} if the incidentCategoryDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the incidentCategoryDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<IncidentCategoryDTO> updateIncidentCategory(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody IncidentCategoryDTO incidentCategoryDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update IncidentCategory : {}, {}", id, incidentCategoryDTO);
        if (incidentCategoryDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, incidentCategoryDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!incidentCategoryRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        incidentCategoryDTO = incidentCategoryService.update(incidentCategoryDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, incidentCategoryDTO.getId().toString()))
            .body(incidentCategoryDTO);
    }

    /**
     * {@code PATCH  /incident-categories/:id} : Partial updates given fields of an existing incidentCategory, field will ignore if it is null
     *
     * @param id the id of the incidentCategoryDTO to save.
     * @param incidentCategoryDTO the incidentCategoryDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated incidentCategoryDTO,
     * or with status {@code 400 (Bad Request)} if the incidentCategoryDTO is not valid,
     * or with status {@code 404 (Not Found)} if the incidentCategoryDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the incidentCategoryDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<IncidentCategoryDTO> partialUpdateIncidentCategory(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody IncidentCategoryDTO incidentCategoryDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update IncidentCategory : {}, {}", id, incidentCategoryDTO);
        if (incidentCategoryDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, incidentCategoryDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!incidentCategoryRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<IncidentCategoryDTO> result = incidentCategoryService.partialUpdate(incidentCategoryDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, incidentCategoryDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /incident-categories} : get all the Incident Categories.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Incident Categories in body.
     */
    @GetMapping("")
    public ResponseEntity<List<IncidentCategoryDTO>> getAllIncidentCategories(
        IncidentCategoryCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get IncidentCategories by criteria: {}", criteria);

        Page<IncidentCategoryDTO> page = incidentCategoryQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /incident-categories/count} : count all the incidentCategories.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countIncidentCategories(IncidentCategoryCriteria criteria) {
        LOG.debug("REST request to count IncidentCategories by criteria: {}", criteria);
        return ResponseEntity.ok().body(incidentCategoryQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /incident-categories/:id} : get the "id" incidentCategory.
     *
     * @param id the id of the incidentCategoryDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the incidentCategoryDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<IncidentCategoryDTO> getIncidentCategory(@PathVariable("id") Long id) {
        LOG.debug("REST request to get IncidentCategory : {}", id);
        Optional<IncidentCategoryDTO> incidentCategoryDTO = incidentCategoryService.findOne(id);
        return ResponseUtil.wrapOrNotFound(incidentCategoryDTO);
    }

    /**
     * {@code DELETE  /incident-categories/:id} : delete the "id" incidentCategory.
     *
     * @param id the id of the incidentCategoryDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteIncidentCategory(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete IncidentCategory : {}", id);
        incidentCategoryService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
