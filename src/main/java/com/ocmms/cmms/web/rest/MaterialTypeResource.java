package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.MaterialTypeRepository;
import com.ocmms.cmms.service.MaterialTypeQueryService;
import com.ocmms.cmms.service.MaterialTypeService;
import com.ocmms.cmms.service.criteria.MaterialTypeCriteria;
import com.ocmms.cmms.service.dto.MaterialTypeDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.MaterialType}.
 */
@RestController
@RequestMapping("/api/material-types")
public class MaterialTypeResource {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialTypeResource.class);

    private static final String ENTITY_NAME = "materialType";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final MaterialTypeService materialTypeService;

    private final MaterialTypeRepository materialTypeRepository;

    private final MaterialTypeQueryService materialTypeQueryService;

    public MaterialTypeResource(
        MaterialTypeService materialTypeService,
        MaterialTypeRepository materialTypeRepository,
        MaterialTypeQueryService materialTypeQueryService
    ) {
        this.materialTypeService = materialTypeService;
        this.materialTypeRepository = materialTypeRepository;
        this.materialTypeQueryService = materialTypeQueryService;
    }

    /**
     * {@code POST  /material-types} : Create a new materialType.
     *
     * @param materialTypeDTO the materialTypeDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new materialTypeDTO, or with status {@code 400 (Bad Request)} if the materialType already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MaterialTypeDTO> createMaterialType(@RequestBody MaterialTypeDTO materialTypeDTO) throws URISyntaxException {
        LOG.debug("REST request to save MaterialType : {}", materialTypeDTO);
        if (materialTypeDTO.getId() != null) {
            throw new BadRequestAlertException("A new materialType cannot already have an ID", ENTITY_NAME, "idexists");
        }
        materialTypeDTO = materialTypeService.save(materialTypeDTO);
        return ResponseEntity.created(new URI("/api/material-types/" + materialTypeDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, materialTypeDTO.getId().toString()))
            .body(materialTypeDTO);
    }

    /**
     * {@code PUT  /material-types/:id} : Updates an existing materialType.
     *
     * @param id the id of the materialTypeDTO to save.
     * @param materialTypeDTO the materialTypeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated materialTypeDTO,
     * or with status {@code 400 (Bad Request)} if the materialTypeDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the materialTypeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MaterialTypeDTO> updateMaterialType(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody MaterialTypeDTO materialTypeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update MaterialType : {}, {}", id, materialTypeDTO);
        if (materialTypeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, materialTypeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!materialTypeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        materialTypeDTO = materialTypeService.update(materialTypeDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, materialTypeDTO.getId().toString()))
            .body(materialTypeDTO);
    }

    /**
     * {@code PATCH  /material-types/:id} : Partial updates given fields of an existing materialType, field will ignore if it is null
     *
     * @param id the id of the materialTypeDTO to save.
     * @param materialTypeDTO the materialTypeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated materialTypeDTO,
     * or with status {@code 400 (Bad Request)} if the materialTypeDTO is not valid,
     * or with status {@code 404 (Not Found)} if the materialTypeDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the materialTypeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MaterialTypeDTO> partialUpdateMaterialType(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody MaterialTypeDTO materialTypeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update MaterialType : {}, {}", id, materialTypeDTO);
        if (materialTypeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, materialTypeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!materialTypeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MaterialTypeDTO> result = materialTypeService.partialUpdate(materialTypeDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, materialTypeDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /material-types} : get all the Material Types.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Material Types in body.
     */
    @GetMapping("")
    public ResponseEntity<List<MaterialTypeDTO>> getAllMaterialTypes(
        MaterialTypeCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get MaterialTypes by criteria: {}", criteria);

        Page<MaterialTypeDTO> page = materialTypeQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /material-types/count} : count all the materialTypes.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countMaterialTypes(MaterialTypeCriteria criteria) {
        LOG.debug("REST request to count MaterialTypes by criteria: {}", criteria);
        return ResponseEntity.ok().body(materialTypeQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /material-types/:id} : get the "id" materialType.
     *
     * @param id the id of the materialTypeDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the materialTypeDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MaterialTypeDTO> getMaterialType(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MaterialType : {}", id);
        Optional<MaterialTypeDTO> materialTypeDTO = materialTypeService.findOne(id);
        return ResponseUtil.wrapOrNotFound(materialTypeDTO);
    }

    /**
     * {@code DELETE  /material-types/:id} : delete the "id" materialType.
     *
     * @param id the id of the materialTypeDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMaterialType(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MaterialType : {}", id);
        materialTypeService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
