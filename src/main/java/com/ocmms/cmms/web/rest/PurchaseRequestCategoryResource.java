package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.PurchaseRequestCategoryRepository;
import com.ocmms.cmms.service.PurchaseRequestCategoryQueryService;
import com.ocmms.cmms.service.PurchaseRequestCategoryService;
import com.ocmms.cmms.service.criteria.PurchaseRequestCategoryCriteria;
import com.ocmms.cmms.service.dto.PurchaseRequestCategoryDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.PurchaseRequestCategory}.
 */
@RestController
@RequestMapping("/api/purchase-request-categories")
public class PurchaseRequestCategoryResource {

    private static final Logger LOG = LoggerFactory.getLogger(PurchaseRequestCategoryResource.class);

    private static final String ENTITY_NAME = "purchaseRequestCategory";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final PurchaseRequestCategoryService purchaseRequestCategoryService;

    private final PurchaseRequestCategoryRepository purchaseRequestCategoryRepository;

    private final PurchaseRequestCategoryQueryService purchaseRequestCategoryQueryService;

    public PurchaseRequestCategoryResource(
        PurchaseRequestCategoryService purchaseRequestCategoryService,
        PurchaseRequestCategoryRepository purchaseRequestCategoryRepository,
        PurchaseRequestCategoryQueryService purchaseRequestCategoryQueryService
    ) {
        this.purchaseRequestCategoryService = purchaseRequestCategoryService;
        this.purchaseRequestCategoryRepository = purchaseRequestCategoryRepository;
        this.purchaseRequestCategoryQueryService = purchaseRequestCategoryQueryService;
    }

    /**
     * {@code POST  /purchase-request-categories} : Create a new purchaseRequestCategory.
     *
     * @param purchaseRequestCategoryDTO the purchaseRequestCategoryDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new purchaseRequestCategoryDTO, or with status {@code 400 (Bad Request)} if the purchaseRequestCategory already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<PurchaseRequestCategoryDTO> createPurchaseRequestCategory(
        @RequestBody PurchaseRequestCategoryDTO purchaseRequestCategoryDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save PurchaseRequestCategory : {}", purchaseRequestCategoryDTO);
        if (purchaseRequestCategoryDTO.getId() != null) {
            throw new BadRequestAlertException("A new purchaseRequestCategory cannot already have an ID", ENTITY_NAME, "idexists");
        }
        purchaseRequestCategoryDTO = purchaseRequestCategoryService.save(purchaseRequestCategoryDTO);
        return ResponseEntity.created(new URI("/api/purchase-request-categories/" + purchaseRequestCategoryDTO.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, purchaseRequestCategoryDTO.getId().toString())
            )
            .body(purchaseRequestCategoryDTO);
    }

    /**
     * {@code PUT  /purchase-request-categories/:id} : Updates an existing purchaseRequestCategory.
     *
     * @param id the id of the purchaseRequestCategoryDTO to save.
     * @param purchaseRequestCategoryDTO the purchaseRequestCategoryDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated purchaseRequestCategoryDTO,
     * or with status {@code 400 (Bad Request)} if the purchaseRequestCategoryDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the purchaseRequestCategoryDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<PurchaseRequestCategoryDTO> updatePurchaseRequestCategory(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody PurchaseRequestCategoryDTO purchaseRequestCategoryDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update PurchaseRequestCategory : {}, {}", id, purchaseRequestCategoryDTO);
        if (purchaseRequestCategoryDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, purchaseRequestCategoryDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!purchaseRequestCategoryRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        purchaseRequestCategoryDTO = purchaseRequestCategoryService.update(purchaseRequestCategoryDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, purchaseRequestCategoryDTO.getId().toString()))
            .body(purchaseRequestCategoryDTO);
    }

    /**
     * {@code PATCH  /purchase-request-categories/:id} : Partial updates given fields of an existing purchaseRequestCategory, field will ignore if it is null
     *
     * @param id the id of the purchaseRequestCategoryDTO to save.
     * @param purchaseRequestCategoryDTO the purchaseRequestCategoryDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated purchaseRequestCategoryDTO,
     * or with status {@code 400 (Bad Request)} if the purchaseRequestCategoryDTO is not valid,
     * or with status {@code 404 (Not Found)} if the purchaseRequestCategoryDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the purchaseRequestCategoryDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<PurchaseRequestCategoryDTO> partialUpdatePurchaseRequestCategory(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody PurchaseRequestCategoryDTO purchaseRequestCategoryDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update PurchaseRequestCategory : {}, {}", id, purchaseRequestCategoryDTO);
        if (purchaseRequestCategoryDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, purchaseRequestCategoryDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!purchaseRequestCategoryRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<PurchaseRequestCategoryDTO> result = purchaseRequestCategoryService.partialUpdate(purchaseRequestCategoryDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, purchaseRequestCategoryDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /purchase-request-categories} : get all the Purchase Request Categories.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Purchase Request Categories in body.
     */
    @GetMapping("")
    public ResponseEntity<List<PurchaseRequestCategoryDTO>> getAllPurchaseRequestCategories(
        PurchaseRequestCategoryCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get PurchaseRequestCategories by criteria: {}", criteria);

        Page<PurchaseRequestCategoryDTO> page = purchaseRequestCategoryQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /purchase-request-categories/count} : count all the purchaseRequestCategories.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countPurchaseRequestCategories(PurchaseRequestCategoryCriteria criteria) {
        LOG.debug("REST request to count PurchaseRequestCategories by criteria: {}", criteria);
        return ResponseEntity.ok().body(purchaseRequestCategoryQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /purchase-request-categories/:id} : get the "id" purchaseRequestCategory.
     *
     * @param id the id of the purchaseRequestCategoryDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the purchaseRequestCategoryDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<PurchaseRequestCategoryDTO> getPurchaseRequestCategory(@PathVariable("id") Long id) {
        LOG.debug("REST request to get PurchaseRequestCategory : {}", id);
        Optional<PurchaseRequestCategoryDTO> purchaseRequestCategoryDTO = purchaseRequestCategoryService.findOne(id);
        return ResponseUtil.wrapOrNotFound(purchaseRequestCategoryDTO);
    }

    /**
     * {@code DELETE  /purchase-request-categories/:id} : delete the "id" purchaseRequestCategory.
     *
     * @param id the id of the purchaseRequestCategoryDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePurchaseRequestCategory(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete PurchaseRequestCategory : {}", id);
        purchaseRequestCategoryService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
