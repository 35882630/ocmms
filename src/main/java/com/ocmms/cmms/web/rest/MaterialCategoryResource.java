package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.MaterialCategoryRepository;
import com.ocmms.cmms.service.MaterialCategoryQueryService;
import com.ocmms.cmms.service.MaterialCategoryService;
import com.ocmms.cmms.service.criteria.MaterialCategoryCriteria;
import com.ocmms.cmms.service.dto.MaterialCategoryDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.MaterialCategory}.
 */
@RestController
@RequestMapping("/api/material-categories")
public class MaterialCategoryResource {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialCategoryResource.class);

    private static final String ENTITY_NAME = "materialCategory";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final MaterialCategoryService materialCategoryService;

    private final MaterialCategoryRepository materialCategoryRepository;

    private final MaterialCategoryQueryService materialCategoryQueryService;

    public MaterialCategoryResource(
        MaterialCategoryService materialCategoryService,
        MaterialCategoryRepository materialCategoryRepository,
        MaterialCategoryQueryService materialCategoryQueryService
    ) {
        this.materialCategoryService = materialCategoryService;
        this.materialCategoryRepository = materialCategoryRepository;
        this.materialCategoryQueryService = materialCategoryQueryService;
    }

    /**
     * {@code POST  /material-categories} : Create a new materialCategory.
     *
     * @param materialCategoryDTO the materialCategoryDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new materialCategoryDTO, or with status {@code 400 (Bad Request)} if the materialCategory already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MaterialCategoryDTO> createMaterialCategory(@RequestBody MaterialCategoryDTO materialCategoryDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save MaterialCategory : {}", materialCategoryDTO);
        if (materialCategoryDTO.getId() != null) {
            throw new BadRequestAlertException("A new materialCategory cannot already have an ID", ENTITY_NAME, "idexists");
        }
        materialCategoryDTO = materialCategoryService.save(materialCategoryDTO);
        return ResponseEntity.created(new URI("/api/material-categories/" + materialCategoryDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, materialCategoryDTO.getId().toString()))
            .body(materialCategoryDTO);
    }

    /**
     * {@code PUT  /material-categories/:id} : Updates an existing materialCategory.
     *
     * @param id the id of the materialCategoryDTO to save.
     * @param materialCategoryDTO the materialCategoryDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated materialCategoryDTO,
     * or with status {@code 400 (Bad Request)} if the materialCategoryDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the materialCategoryDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MaterialCategoryDTO> updateMaterialCategory(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody MaterialCategoryDTO materialCategoryDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update MaterialCategory : {}, {}", id, materialCategoryDTO);
        if (materialCategoryDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, materialCategoryDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!materialCategoryRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        materialCategoryDTO = materialCategoryService.update(materialCategoryDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, materialCategoryDTO.getId().toString()))
            .body(materialCategoryDTO);
    }

    /**
     * {@code PATCH  /material-categories/:id} : Partial updates given fields of an existing materialCategory, field will ignore if it is null
     *
     * @param id the id of the materialCategoryDTO to save.
     * @param materialCategoryDTO the materialCategoryDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated materialCategoryDTO,
     * or with status {@code 400 (Bad Request)} if the materialCategoryDTO is not valid,
     * or with status {@code 404 (Not Found)} if the materialCategoryDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the materialCategoryDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MaterialCategoryDTO> partialUpdateMaterialCategory(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody MaterialCategoryDTO materialCategoryDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update MaterialCategory : {}, {}", id, materialCategoryDTO);
        if (materialCategoryDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, materialCategoryDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!materialCategoryRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MaterialCategoryDTO> result = materialCategoryService.partialUpdate(materialCategoryDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, materialCategoryDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /material-categories} : get all the Material Categories.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Material Categories in body.
     */
    @GetMapping("")
    public ResponseEntity<List<MaterialCategoryDTO>> getAllMaterialCategories(
        MaterialCategoryCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get MaterialCategories by criteria: {}", criteria);

        Page<MaterialCategoryDTO> page = materialCategoryQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /material-categories/count} : count all the materialCategories.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countMaterialCategories(MaterialCategoryCriteria criteria) {
        LOG.debug("REST request to count MaterialCategories by criteria: {}", criteria);
        return ResponseEntity.ok().body(materialCategoryQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /material-categories/:id} : get the "id" materialCategory.
     *
     * @param id the id of the materialCategoryDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the materialCategoryDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MaterialCategoryDTO> getMaterialCategory(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MaterialCategory : {}", id);
        Optional<MaterialCategoryDTO> materialCategoryDTO = materialCategoryService.findOne(id);
        return ResponseUtil.wrapOrNotFound(materialCategoryDTO);
    }

    /**
     * {@code DELETE  /material-categories/:id} : delete the "id" materialCategory.
     *
     * @param id the id of the materialCategoryDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMaterialCategory(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MaterialCategory : {}", id);
        materialCategoryService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
