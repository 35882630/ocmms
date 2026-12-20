package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.MaterialInventoryCountItemRepository;
import com.ocmms.cmms.service.MaterialInventoryCountItemQueryService;
import com.ocmms.cmms.service.MaterialInventoryCountItemService;
import com.ocmms.cmms.service.criteria.MaterialInventoryCountItemCriteria;
import com.ocmms.cmms.service.dto.MaterialInventoryCountItemDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.MaterialInventoryCountItem}.
 */
@RestController
@RequestMapping("/api/material-inventory-count-items")
public class MaterialInventoryCountItemResource {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialInventoryCountItemResource.class);

    private static final String ENTITY_NAME = "materialInventoryCountItem";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final MaterialInventoryCountItemService materialInventoryCountItemService;

    private final MaterialInventoryCountItemRepository materialInventoryCountItemRepository;

    private final MaterialInventoryCountItemQueryService materialInventoryCountItemQueryService;

    public MaterialInventoryCountItemResource(
        MaterialInventoryCountItemService materialInventoryCountItemService,
        MaterialInventoryCountItemRepository materialInventoryCountItemRepository,
        MaterialInventoryCountItemQueryService materialInventoryCountItemQueryService
    ) {
        this.materialInventoryCountItemService = materialInventoryCountItemService;
        this.materialInventoryCountItemRepository = materialInventoryCountItemRepository;
        this.materialInventoryCountItemQueryService = materialInventoryCountItemQueryService;
    }

    /**
     * {@code POST  /material-inventory-count-items} : Create a new materialInventoryCountItem.
     *
     * @param materialInventoryCountItemDTO the materialInventoryCountItemDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new materialInventoryCountItemDTO, or with status {@code 400 (Bad Request)} if the materialInventoryCountItem already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MaterialInventoryCountItemDTO> createMaterialInventoryCountItem(
        @Valid @RequestBody MaterialInventoryCountItemDTO materialInventoryCountItemDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save MaterialInventoryCountItem : {}", materialInventoryCountItemDTO);
        if (materialInventoryCountItemDTO.getId() != null) {
            throw new BadRequestAlertException("A new materialInventoryCountItem cannot already have an ID", ENTITY_NAME, "idexists");
        }
        materialInventoryCountItemDTO = materialInventoryCountItemService.save(materialInventoryCountItemDTO);
        return ResponseEntity.created(new URI("/api/material-inventory-count-items/" + materialInventoryCountItemDTO.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, materialInventoryCountItemDTO.getId().toString())
            )
            .body(materialInventoryCountItemDTO);
    }

    /**
     * {@code PUT  /material-inventory-count-items/:id} : Updates an existing materialInventoryCountItem.
     *
     * @param id the id of the materialInventoryCountItemDTO to save.
     * @param materialInventoryCountItemDTO the materialInventoryCountItemDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated materialInventoryCountItemDTO,
     * or with status {@code 400 (Bad Request)} if the materialInventoryCountItemDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the materialInventoryCountItemDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MaterialInventoryCountItemDTO> updateMaterialInventoryCountItem(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody MaterialInventoryCountItemDTO materialInventoryCountItemDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update MaterialInventoryCountItem : {}, {}", id, materialInventoryCountItemDTO);
        if (materialInventoryCountItemDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, materialInventoryCountItemDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!materialInventoryCountItemRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        materialInventoryCountItemDTO = materialInventoryCountItemService.update(materialInventoryCountItemDTO);
        return ResponseEntity.ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, materialInventoryCountItemDTO.getId().toString())
            )
            .body(materialInventoryCountItemDTO);
    }

    /**
     * {@code PATCH  /material-inventory-count-items/:id} : Partial updates given fields of an existing materialInventoryCountItem, field will ignore if it is null
     *
     * @param id the id of the materialInventoryCountItemDTO to save.
     * @param materialInventoryCountItemDTO the materialInventoryCountItemDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated materialInventoryCountItemDTO,
     * or with status {@code 400 (Bad Request)} if the materialInventoryCountItemDTO is not valid,
     * or with status {@code 404 (Not Found)} if the materialInventoryCountItemDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the materialInventoryCountItemDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MaterialInventoryCountItemDTO> partialUpdateMaterialInventoryCountItem(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody MaterialInventoryCountItemDTO materialInventoryCountItemDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update MaterialInventoryCountItem : {}, {}", id, materialInventoryCountItemDTO);
        if (materialInventoryCountItemDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, materialInventoryCountItemDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!materialInventoryCountItemRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MaterialInventoryCountItemDTO> result = materialInventoryCountItemService.partialUpdate(materialInventoryCountItemDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, materialInventoryCountItemDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /material-inventory-count-items} : get all the Material Inventory Count Items.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Material Inventory Count Items in body.
     */
    @GetMapping("")
    public ResponseEntity<List<MaterialInventoryCountItemDTO>> getAllMaterialInventoryCountItems(
        MaterialInventoryCountItemCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get MaterialInventoryCountItems by criteria: {}", criteria);

        Page<MaterialInventoryCountItemDTO> page = materialInventoryCountItemQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /material-inventory-count-items/count} : count all the materialInventoryCountItems.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countMaterialInventoryCountItems(MaterialInventoryCountItemCriteria criteria) {
        LOG.debug("REST request to count MaterialInventoryCountItems by criteria: {}", criteria);
        return ResponseEntity.ok().body(materialInventoryCountItemQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /material-inventory-count-items/:id} : get the "id" materialInventoryCountItem.
     *
     * @param id the id of the materialInventoryCountItemDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the materialInventoryCountItemDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MaterialInventoryCountItemDTO> getMaterialInventoryCountItem(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MaterialInventoryCountItem : {}", id);
        Optional<MaterialInventoryCountItemDTO> materialInventoryCountItemDTO = materialInventoryCountItemService.findOne(id);
        return ResponseUtil.wrapOrNotFound(materialInventoryCountItemDTO);
    }

    /**
     * {@code DELETE  /material-inventory-count-items/:id} : delete the "id" materialInventoryCountItem.
     *
     * @param id the id of the materialInventoryCountItemDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMaterialInventoryCountItem(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MaterialInventoryCountItem : {}", id);
        materialInventoryCountItemService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
