package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.MaterialInstockRepository;
import com.ocmms.cmms.service.MaterialInstockQueryService;
import com.ocmms.cmms.service.MaterialInstockService;
import com.ocmms.cmms.service.criteria.MaterialInstockCriteria;
import com.ocmms.cmms.service.dto.MaterialInstockDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.MaterialInstock}.
 */
@RestController
@RequestMapping("/api/material-instocks")
public class MaterialInstockResource {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialInstockResource.class);

    private static final String ENTITY_NAME = "materialInstock";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final MaterialInstockService materialInstockService;

    private final MaterialInstockRepository materialInstockRepository;

    private final MaterialInstockQueryService materialInstockQueryService;

    public MaterialInstockResource(
        MaterialInstockService materialInstockService,
        MaterialInstockRepository materialInstockRepository,
        MaterialInstockQueryService materialInstockQueryService
    ) {
        this.materialInstockService = materialInstockService;
        this.materialInstockRepository = materialInstockRepository;
        this.materialInstockQueryService = materialInstockQueryService;
    }

    /**
     * {@code POST  /material-instocks} : Create a new materialInstock.
     *
     * @param materialInstockDTO the materialInstockDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new materialInstockDTO, or with status {@code 400 (Bad Request)} if the materialInstock already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MaterialInstockDTO> createMaterialInstock(@RequestBody MaterialInstockDTO materialInstockDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save MaterialInstock : {}", materialInstockDTO);
        if (materialInstockDTO.getId() != null) {
            throw new BadRequestAlertException("A new materialInstock cannot already have an ID", ENTITY_NAME, "idexists");
        }
        materialInstockDTO = materialInstockService.save(materialInstockDTO);
        return ResponseEntity.created(new URI("/api/material-instocks/" + materialInstockDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, materialInstockDTO.getId().toString()))
            .body(materialInstockDTO);
    }

    /**
     * {@code PUT  /material-instocks/:id} : Updates an existing materialInstock.
     *
     * @param id the id of the materialInstockDTO to save.
     * @param materialInstockDTO the materialInstockDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated materialInstockDTO,
     * or with status {@code 400 (Bad Request)} if the materialInstockDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the materialInstockDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MaterialInstockDTO> updateMaterialInstock(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody MaterialInstockDTO materialInstockDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update MaterialInstock : {}, {}", id, materialInstockDTO);
        if (materialInstockDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, materialInstockDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!materialInstockRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        materialInstockDTO = materialInstockService.update(materialInstockDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, materialInstockDTO.getId().toString()))
            .body(materialInstockDTO);
    }

    /**
     * {@code PATCH  /material-instocks/:id} : Partial updates given fields of an existing materialInstock, field will ignore if it is null
     *
     * @param id the id of the materialInstockDTO to save.
     * @param materialInstockDTO the materialInstockDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated materialInstockDTO,
     * or with status {@code 400 (Bad Request)} if the materialInstockDTO is not valid,
     * or with status {@code 404 (Not Found)} if the materialInstockDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the materialInstockDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MaterialInstockDTO> partialUpdateMaterialInstock(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody MaterialInstockDTO materialInstockDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update MaterialInstock : {}, {}", id, materialInstockDTO);
        if (materialInstockDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, materialInstockDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!materialInstockRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MaterialInstockDTO> result = materialInstockService.partialUpdate(materialInstockDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, materialInstockDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /material-instocks} : get all the Material Instocks.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Material Instocks in body.
     */
    @GetMapping("")
    public ResponseEntity<List<MaterialInstockDTO>> getAllMaterialInstocks(
        MaterialInstockCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get MaterialInstocks by criteria: {}", criteria);

        Page<MaterialInstockDTO> page = materialInstockQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /material-instocks/count} : count all the materialInstocks.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countMaterialInstocks(MaterialInstockCriteria criteria) {
        LOG.debug("REST request to count MaterialInstocks by criteria: {}", criteria);
        return ResponseEntity.ok().body(materialInstockQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /material-instocks/:id} : get the "id" materialInstock.
     *
     * @param id the id of the materialInstockDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the materialInstockDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MaterialInstockDTO> getMaterialInstock(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MaterialInstock : {}", id);
        Optional<MaterialInstockDTO> materialInstockDTO = materialInstockService.findOne(id);
        return ResponseUtil.wrapOrNotFound(materialInstockDTO);
    }

    /**
     * {@code DELETE  /material-instocks/:id} : delete the "id" materialInstock.
     *
     * @param id the id of the materialInstockDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMaterialInstock(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MaterialInstock : {}", id);
        materialInstockService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
