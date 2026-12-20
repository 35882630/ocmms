package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.MaterialOutstockRepository;
import com.ocmms.cmms.service.MaterialOutstockQueryService;
import com.ocmms.cmms.service.MaterialOutstockService;
import com.ocmms.cmms.service.criteria.MaterialOutstockCriteria;
import com.ocmms.cmms.service.dto.MaterialOutstockDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.MaterialOutstock}.
 */
@RestController
@RequestMapping("/api/material-outstocks")
public class MaterialOutstockResource {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialOutstockResource.class);

    private static final String ENTITY_NAME = "materialOutstock";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final MaterialOutstockService materialOutstockService;

    private final MaterialOutstockRepository materialOutstockRepository;

    private final MaterialOutstockQueryService materialOutstockQueryService;

    public MaterialOutstockResource(
        MaterialOutstockService materialOutstockService,
        MaterialOutstockRepository materialOutstockRepository,
        MaterialOutstockQueryService materialOutstockQueryService
    ) {
        this.materialOutstockService = materialOutstockService;
        this.materialOutstockRepository = materialOutstockRepository;
        this.materialOutstockQueryService = materialOutstockQueryService;
    }

    /**
     * {@code POST  /material-outstocks} : Create a new materialOutstock.
     *
     * @param materialOutstockDTO the materialOutstockDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new materialOutstockDTO, or with status {@code 400 (Bad Request)} if the materialOutstock already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MaterialOutstockDTO> createMaterialOutstock(@RequestBody MaterialOutstockDTO materialOutstockDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save MaterialOutstock : {}", materialOutstockDTO);
        if (materialOutstockDTO.getId() != null) {
            throw new BadRequestAlertException("A new materialOutstock cannot already have an ID", ENTITY_NAME, "idexists");
        }
        materialOutstockDTO = materialOutstockService.save(materialOutstockDTO);
        return ResponseEntity.created(new URI("/api/material-outstocks/" + materialOutstockDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, materialOutstockDTO.getId().toString()))
            .body(materialOutstockDTO);
    }

    /**
     * {@code PUT  /material-outstocks/:id} : Updates an existing materialOutstock.
     *
     * @param id the id of the materialOutstockDTO to save.
     * @param materialOutstockDTO the materialOutstockDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated materialOutstockDTO,
     * or with status {@code 400 (Bad Request)} if the materialOutstockDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the materialOutstockDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MaterialOutstockDTO> updateMaterialOutstock(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody MaterialOutstockDTO materialOutstockDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update MaterialOutstock : {}, {}", id, materialOutstockDTO);
        if (materialOutstockDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, materialOutstockDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!materialOutstockRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        materialOutstockDTO = materialOutstockService.update(materialOutstockDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, materialOutstockDTO.getId().toString()))
            .body(materialOutstockDTO);
    }

    /**
     * {@code PATCH  /material-outstocks/:id} : Partial updates given fields of an existing materialOutstock, field will ignore if it is null
     *
     * @param id the id of the materialOutstockDTO to save.
     * @param materialOutstockDTO the materialOutstockDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated materialOutstockDTO,
     * or with status {@code 400 (Bad Request)} if the materialOutstockDTO is not valid,
     * or with status {@code 404 (Not Found)} if the materialOutstockDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the materialOutstockDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MaterialOutstockDTO> partialUpdateMaterialOutstock(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody MaterialOutstockDTO materialOutstockDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update MaterialOutstock : {}, {}", id, materialOutstockDTO);
        if (materialOutstockDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, materialOutstockDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!materialOutstockRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MaterialOutstockDTO> result = materialOutstockService.partialUpdate(materialOutstockDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, materialOutstockDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /material-outstocks} : get all the Material Outstocks.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Material Outstocks in body.
     */
    @GetMapping("")
    public ResponseEntity<List<MaterialOutstockDTO>> getAllMaterialOutstocks(
        MaterialOutstockCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get MaterialOutstocks by criteria: {}", criteria);

        Page<MaterialOutstockDTO> page = materialOutstockQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /material-outstocks/count} : count all the materialOutstocks.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countMaterialOutstocks(MaterialOutstockCriteria criteria) {
        LOG.debug("REST request to count MaterialOutstocks by criteria: {}", criteria);
        return ResponseEntity.ok().body(materialOutstockQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /material-outstocks/:id} : get the "id" materialOutstock.
     *
     * @param id the id of the materialOutstockDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the materialOutstockDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MaterialOutstockDTO> getMaterialOutstock(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MaterialOutstock : {}", id);
        Optional<MaterialOutstockDTO> materialOutstockDTO = materialOutstockService.findOne(id);
        return ResponseUtil.wrapOrNotFound(materialOutstockDTO);
    }

    /**
     * {@code DELETE  /material-outstocks/:id} : delete the "id" materialOutstock.
     *
     * @param id the id of the materialOutstockDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMaterialOutstock(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MaterialOutstock : {}", id);
        materialOutstockService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
