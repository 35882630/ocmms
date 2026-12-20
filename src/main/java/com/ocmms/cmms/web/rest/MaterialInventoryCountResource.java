package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.MaterialInventoryCountRepository;
import com.ocmms.cmms.service.MaterialInventoryCountQueryService;
import com.ocmms.cmms.service.MaterialInventoryCountService;
import com.ocmms.cmms.service.criteria.MaterialInventoryCountCriteria;
import com.ocmms.cmms.service.dto.MaterialInventoryCountDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.MaterialInventoryCount}.
 */
@RestController
@RequestMapping("/api/material-inventory-counts")
public class MaterialInventoryCountResource {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialInventoryCountResource.class);

    private static final String ENTITY_NAME = "materialInventoryCount";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final MaterialInventoryCountService materialInventoryCountService;

    private final MaterialInventoryCountRepository materialInventoryCountRepository;

    private final MaterialInventoryCountQueryService materialInventoryCountQueryService;

    public MaterialInventoryCountResource(
        MaterialInventoryCountService materialInventoryCountService,
        MaterialInventoryCountRepository materialInventoryCountRepository,
        MaterialInventoryCountQueryService materialInventoryCountQueryService
    ) {
        this.materialInventoryCountService = materialInventoryCountService;
        this.materialInventoryCountRepository = materialInventoryCountRepository;
        this.materialInventoryCountQueryService = materialInventoryCountQueryService;
    }

    /**
     * {@code POST  /material-inventory-counts} : Create a new materialInventoryCount.
     *
     * @param materialInventoryCountDTO the materialInventoryCountDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new materialInventoryCountDTO, or with status {@code 400 (Bad Request)} if the materialInventoryCount already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MaterialInventoryCountDTO> createMaterialInventoryCount(
        @Valid @RequestBody MaterialInventoryCountDTO materialInventoryCountDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save MaterialInventoryCount : {}", materialInventoryCountDTO);
        if (materialInventoryCountDTO.getId() != null) {
            throw new BadRequestAlertException("A new materialInventoryCount cannot already have an ID", ENTITY_NAME, "idexists");
        }
        materialInventoryCountDTO = materialInventoryCountService.save(materialInventoryCountDTO);
        return ResponseEntity.created(new URI("/api/material-inventory-counts/" + materialInventoryCountDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, materialInventoryCountDTO.getId().toString()))
            .body(materialInventoryCountDTO);
    }

    /**
     * {@code PUT  /material-inventory-counts/:id} : Updates an existing materialInventoryCount.
     *
     * @param id the id of the materialInventoryCountDTO to save.
     * @param materialInventoryCountDTO the materialInventoryCountDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated materialInventoryCountDTO,
     * or with status {@code 400 (Bad Request)} if the materialInventoryCountDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the materialInventoryCountDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MaterialInventoryCountDTO> updateMaterialInventoryCount(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody MaterialInventoryCountDTO materialInventoryCountDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update MaterialInventoryCount : {}, {}", id, materialInventoryCountDTO);
        if (materialInventoryCountDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, materialInventoryCountDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!materialInventoryCountRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        materialInventoryCountDTO = materialInventoryCountService.update(materialInventoryCountDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, materialInventoryCountDTO.getId().toString()))
            .body(materialInventoryCountDTO);
    }

    /**
     * {@code PATCH  /material-inventory-counts/:id} : Partial updates given fields of an existing materialInventoryCount, field will ignore if it is null
     *
     * @param id the id of the materialInventoryCountDTO to save.
     * @param materialInventoryCountDTO the materialInventoryCountDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated materialInventoryCountDTO,
     * or with status {@code 400 (Bad Request)} if the materialInventoryCountDTO is not valid,
     * or with status {@code 404 (Not Found)} if the materialInventoryCountDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the materialInventoryCountDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MaterialInventoryCountDTO> partialUpdateMaterialInventoryCount(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody MaterialInventoryCountDTO materialInventoryCountDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update MaterialInventoryCount : {}, {}", id, materialInventoryCountDTO);
        if (materialInventoryCountDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, materialInventoryCountDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!materialInventoryCountRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MaterialInventoryCountDTO> result = materialInventoryCountService.partialUpdate(materialInventoryCountDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, materialInventoryCountDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /material-inventory-counts} : get all the Material Inventory Counts.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Material Inventory Counts in body.
     */
    @GetMapping("")
    public ResponseEntity<List<MaterialInventoryCountDTO>> getAllMaterialInventoryCounts(
        MaterialInventoryCountCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get MaterialInventoryCounts by criteria: {}", criteria);

        Page<MaterialInventoryCountDTO> page = materialInventoryCountQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /material-inventory-counts/count} : count all the materialInventoryCounts.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countMaterialInventoryCounts(MaterialInventoryCountCriteria criteria) {
        LOG.debug("REST request to count MaterialInventoryCounts by criteria: {}", criteria);
        return ResponseEntity.ok().body(materialInventoryCountQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /material-inventory-counts/:id} : get the "id" materialInventoryCount.
     *
     * @param id the id of the materialInventoryCountDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the materialInventoryCountDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MaterialInventoryCountDTO> getMaterialInventoryCount(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MaterialInventoryCount : {}", id);
        Optional<MaterialInventoryCountDTO> materialInventoryCountDTO = materialInventoryCountService.findOne(id);
        return ResponseUtil.wrapOrNotFound(materialInventoryCountDTO);
    }

    /**
     * {@code DELETE  /material-inventory-counts/:id} : delete the "id" materialInventoryCount.
     *
     * @param id the id of the materialInventoryCountDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMaterialInventoryCount(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MaterialInventoryCount : {}", id);
        materialInventoryCountService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
