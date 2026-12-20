package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.FixedAssetInventoryRepository;
import com.ocmms.cmms.service.FixedAssetInventoryQueryService;
import com.ocmms.cmms.service.FixedAssetInventoryService;
import com.ocmms.cmms.service.criteria.FixedAssetInventoryCriteria;
import com.ocmms.cmms.service.dto.FixedAssetInventoryDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.FixedAssetInventory}.
 */
@RestController
@RequestMapping("/api/fixed-asset-inventories")
public class FixedAssetInventoryResource {

    private static final Logger LOG = LoggerFactory.getLogger(FixedAssetInventoryResource.class);

    private static final String ENTITY_NAME = "fixedAssetInventory";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final FixedAssetInventoryService fixedAssetInventoryService;

    private final FixedAssetInventoryRepository fixedAssetInventoryRepository;

    private final FixedAssetInventoryQueryService fixedAssetInventoryQueryService;

    public FixedAssetInventoryResource(
        FixedAssetInventoryService fixedAssetInventoryService,
        FixedAssetInventoryRepository fixedAssetInventoryRepository,
        FixedAssetInventoryQueryService fixedAssetInventoryQueryService
    ) {
        this.fixedAssetInventoryService = fixedAssetInventoryService;
        this.fixedAssetInventoryRepository = fixedAssetInventoryRepository;
        this.fixedAssetInventoryQueryService = fixedAssetInventoryQueryService;
    }

    /**
     * {@code POST  /fixed-asset-inventories} : Create a new fixedAssetInventory.
     *
     * @param fixedAssetInventoryDTO the fixedAssetInventoryDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new fixedAssetInventoryDTO, or with status {@code 400 (Bad Request)} if the fixedAssetInventory already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<FixedAssetInventoryDTO> createFixedAssetInventory(
        @Valid @RequestBody FixedAssetInventoryDTO fixedAssetInventoryDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save FixedAssetInventory : {}", fixedAssetInventoryDTO);
        if (fixedAssetInventoryDTO.getId() != null) {
            throw new BadRequestAlertException("A new fixedAssetInventory cannot already have an ID", ENTITY_NAME, "idexists");
        }
        fixedAssetInventoryDTO = fixedAssetInventoryService.save(fixedAssetInventoryDTO);
        return ResponseEntity.created(new URI("/api/fixed-asset-inventories/" + fixedAssetInventoryDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, fixedAssetInventoryDTO.getId().toString()))
            .body(fixedAssetInventoryDTO);
    }

    /**
     * {@code PUT  /fixed-asset-inventories/:id} : Updates an existing fixedAssetInventory.
     *
     * @param id the id of the fixedAssetInventoryDTO to save.
     * @param fixedAssetInventoryDTO the fixedAssetInventoryDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fixedAssetInventoryDTO,
     * or with status {@code 400 (Bad Request)} if the fixedAssetInventoryDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the fixedAssetInventoryDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<FixedAssetInventoryDTO> updateFixedAssetInventory(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody FixedAssetInventoryDTO fixedAssetInventoryDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update FixedAssetInventory : {}, {}", id, fixedAssetInventoryDTO);
        if (fixedAssetInventoryDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fixedAssetInventoryDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fixedAssetInventoryRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        fixedAssetInventoryDTO = fixedAssetInventoryService.update(fixedAssetInventoryDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, fixedAssetInventoryDTO.getId().toString()))
            .body(fixedAssetInventoryDTO);
    }

    /**
     * {@code PATCH  /fixed-asset-inventories/:id} : Partial updates given fields of an existing fixedAssetInventory, field will ignore if it is null
     *
     * @param id the id of the fixedAssetInventoryDTO to save.
     * @param fixedAssetInventoryDTO the fixedAssetInventoryDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fixedAssetInventoryDTO,
     * or with status {@code 400 (Bad Request)} if the fixedAssetInventoryDTO is not valid,
     * or with status {@code 404 (Not Found)} if the fixedAssetInventoryDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the fixedAssetInventoryDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<FixedAssetInventoryDTO> partialUpdateFixedAssetInventory(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody FixedAssetInventoryDTO fixedAssetInventoryDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update FixedAssetInventory : {}, {}", id, fixedAssetInventoryDTO);
        if (fixedAssetInventoryDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fixedAssetInventoryDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fixedAssetInventoryRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<FixedAssetInventoryDTO> result = fixedAssetInventoryService.partialUpdate(fixedAssetInventoryDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, fixedAssetInventoryDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /fixed-asset-inventories} : get all the Fixed Asset Inventories.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Fixed Asset Inventories in body.
     */
    @GetMapping("")
    public ResponseEntity<List<FixedAssetInventoryDTO>> getAllFixedAssetInventories(
        FixedAssetInventoryCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get FixedAssetInventories by criteria: {}", criteria);

        Page<FixedAssetInventoryDTO> page = fixedAssetInventoryQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /fixed-asset-inventories/count} : count all the fixedAssetInventories.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countFixedAssetInventories(FixedAssetInventoryCriteria criteria) {
        LOG.debug("REST request to count FixedAssetInventories by criteria: {}", criteria);
        return ResponseEntity.ok().body(fixedAssetInventoryQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /fixed-asset-inventories/:id} : get the "id" fixedAssetInventory.
     *
     * @param id the id of the fixedAssetInventoryDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the fixedAssetInventoryDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<FixedAssetInventoryDTO> getFixedAssetInventory(@PathVariable("id") Long id) {
        LOG.debug("REST request to get FixedAssetInventory : {}", id);
        Optional<FixedAssetInventoryDTO> fixedAssetInventoryDTO = fixedAssetInventoryService.findOne(id);
        return ResponseUtil.wrapOrNotFound(fixedAssetInventoryDTO);
    }

    /**
     * {@code DELETE  /fixed-asset-inventories/:id} : delete the "id" fixedAssetInventory.
     *
     * @param id the id of the fixedAssetInventoryDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFixedAssetInventory(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete FixedAssetInventory : {}", id);
        fixedAssetInventoryService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
