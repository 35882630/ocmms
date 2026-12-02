package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.EquipmentCategoryRepository;
import com.ocmms.cmms.service.EquipmentCategoryQueryService;
import com.ocmms.cmms.service.EquipmentCategoryService;
import com.ocmms.cmms.service.criteria.EquipmentCategoryCriteria;
import com.ocmms.cmms.service.dto.EquipmentCategoryDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.EquipmentCategory}.
 */
@RestController
@RequestMapping("/api/equipment-categories")
public class EquipmentCategoryResource {

    private static final Logger LOG = LoggerFactory.getLogger(EquipmentCategoryResource.class);

    private static final String ENTITY_NAME = "equipmentCategory";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final EquipmentCategoryService equipmentCategoryService;

    private final EquipmentCategoryRepository equipmentCategoryRepository;

    private final EquipmentCategoryQueryService equipmentCategoryQueryService;

    public EquipmentCategoryResource(
        EquipmentCategoryService equipmentCategoryService,
        EquipmentCategoryRepository equipmentCategoryRepository,
        EquipmentCategoryQueryService equipmentCategoryQueryService
    ) {
        this.equipmentCategoryService = equipmentCategoryService;
        this.equipmentCategoryRepository = equipmentCategoryRepository;
        this.equipmentCategoryQueryService = equipmentCategoryQueryService;
    }

    /**
     * {@code POST  /equipment-categories} : Create a new equipmentCategory.
     *
     * @param equipmentCategoryDTO the equipmentCategoryDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new equipmentCategoryDTO, or with status {@code 400 (Bad Request)} if the equipmentCategory already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<EquipmentCategoryDTO> createEquipmentCategory(@RequestBody EquipmentCategoryDTO equipmentCategoryDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save EquipmentCategory : {}", equipmentCategoryDTO);
        if (equipmentCategoryDTO.getId() != null) {
            throw new BadRequestAlertException("A new equipmentCategory cannot already have an ID", ENTITY_NAME, "idexists");
        }
        equipmentCategoryDTO = equipmentCategoryService.save(equipmentCategoryDTO);
        return ResponseEntity.created(new URI("/api/equipment-categories/" + equipmentCategoryDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, equipmentCategoryDTO.getId().toString()))
            .body(equipmentCategoryDTO);
    }

    /**
     * {@code PUT  /equipment-categories/:id} : Updates an existing equipmentCategory.
     *
     * @param id the id of the equipmentCategoryDTO to save.
     * @param equipmentCategoryDTO the equipmentCategoryDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated equipmentCategoryDTO,
     * or with status {@code 400 (Bad Request)} if the equipmentCategoryDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the equipmentCategoryDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<EquipmentCategoryDTO> updateEquipmentCategory(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EquipmentCategoryDTO equipmentCategoryDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update EquipmentCategory : {}, {}", id, equipmentCategoryDTO);
        if (equipmentCategoryDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, equipmentCategoryDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!equipmentCategoryRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        equipmentCategoryDTO = equipmentCategoryService.update(equipmentCategoryDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, equipmentCategoryDTO.getId().toString()))
            .body(equipmentCategoryDTO);
    }

    /**
     * {@code PATCH  /equipment-categories/:id} : Partial updates given fields of an existing equipmentCategory, field will ignore if it is null
     *
     * @param id the id of the equipmentCategoryDTO to save.
     * @param equipmentCategoryDTO the equipmentCategoryDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated equipmentCategoryDTO,
     * or with status {@code 400 (Bad Request)} if the equipmentCategoryDTO is not valid,
     * or with status {@code 404 (Not Found)} if the equipmentCategoryDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the equipmentCategoryDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<EquipmentCategoryDTO> partialUpdateEquipmentCategory(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EquipmentCategoryDTO equipmentCategoryDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update EquipmentCategory : {}, {}", id, equipmentCategoryDTO);
        if (equipmentCategoryDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, equipmentCategoryDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!equipmentCategoryRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<EquipmentCategoryDTO> result = equipmentCategoryService.partialUpdate(equipmentCategoryDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, equipmentCategoryDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /equipment-categories} : get all the Equipment Categories.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Equipment Categories in body.
     */
    @GetMapping("")
    public ResponseEntity<List<EquipmentCategoryDTO>> getAllEquipmentCategories(
        EquipmentCategoryCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get EquipmentCategories by criteria: {}", criteria);

        Page<EquipmentCategoryDTO> page = equipmentCategoryQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /equipment-categories/count} : count all the equipmentCategories.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countEquipmentCategories(EquipmentCategoryCriteria criteria) {
        LOG.debug("REST request to count EquipmentCategories by criteria: {}", criteria);
        return ResponseEntity.ok().body(equipmentCategoryQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /equipment-categories/:id} : get the "id" equipmentCategory.
     *
     * @param id the id of the equipmentCategoryDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the equipmentCategoryDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<EquipmentCategoryDTO> getEquipmentCategory(@PathVariable("id") Long id) {
        LOG.debug("REST request to get EquipmentCategory : {}", id);
        Optional<EquipmentCategoryDTO> equipmentCategoryDTO = equipmentCategoryService.findOne(id);
        return ResponseUtil.wrapOrNotFound(equipmentCategoryDTO);
    }

    /**
     * {@code DELETE  /equipment-categories/:id} : delete the "id" equipmentCategory.
     *
     * @param id the id of the equipmentCategoryDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEquipmentCategory(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete EquipmentCategory : {}", id);
        equipmentCategoryService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
