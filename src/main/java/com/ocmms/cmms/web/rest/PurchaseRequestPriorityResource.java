package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.PurchaseRequestPriorityRepository;
import com.ocmms.cmms.service.PurchaseRequestPriorityQueryService;
import com.ocmms.cmms.service.PurchaseRequestPriorityService;
import com.ocmms.cmms.service.criteria.PurchaseRequestPriorityCriteria;
import com.ocmms.cmms.service.dto.PurchaseRequestPriorityDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.PurchaseRequestPriority}.
 */
@RestController
@RequestMapping("/api/purchase-request-priorities")
public class PurchaseRequestPriorityResource {

    private static final Logger LOG = LoggerFactory.getLogger(PurchaseRequestPriorityResource.class);

    private static final String ENTITY_NAME = "purchaseRequestPriority";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final PurchaseRequestPriorityService purchaseRequestPriorityService;

    private final PurchaseRequestPriorityRepository purchaseRequestPriorityRepository;

    private final PurchaseRequestPriorityQueryService purchaseRequestPriorityQueryService;

    public PurchaseRequestPriorityResource(
        PurchaseRequestPriorityService purchaseRequestPriorityService,
        PurchaseRequestPriorityRepository purchaseRequestPriorityRepository,
        PurchaseRequestPriorityQueryService purchaseRequestPriorityQueryService
    ) {
        this.purchaseRequestPriorityService = purchaseRequestPriorityService;
        this.purchaseRequestPriorityRepository = purchaseRequestPriorityRepository;
        this.purchaseRequestPriorityQueryService = purchaseRequestPriorityQueryService;
    }

    /**
     * {@code POST  /purchase-request-priorities} : Create a new purchaseRequestPriority.
     *
     * @param purchaseRequestPriorityDTO the purchaseRequestPriorityDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new purchaseRequestPriorityDTO, or with status {@code 400 (Bad Request)} if the purchaseRequestPriority already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<PurchaseRequestPriorityDTO> createPurchaseRequestPriority(
        @RequestBody PurchaseRequestPriorityDTO purchaseRequestPriorityDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save PurchaseRequestPriority : {}", purchaseRequestPriorityDTO);
        if (purchaseRequestPriorityDTO.getId() != null) {
            throw new BadRequestAlertException("A new purchaseRequestPriority cannot already have an ID", ENTITY_NAME, "idexists");
        }
        purchaseRequestPriorityDTO = purchaseRequestPriorityService.save(purchaseRequestPriorityDTO);
        return ResponseEntity.created(new URI("/api/purchase-request-priorities/" + purchaseRequestPriorityDTO.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, purchaseRequestPriorityDTO.getId().toString())
            )
            .body(purchaseRequestPriorityDTO);
    }

    /**
     * {@code PUT  /purchase-request-priorities/:id} : Updates an existing purchaseRequestPriority.
     *
     * @param id the id of the purchaseRequestPriorityDTO to save.
     * @param purchaseRequestPriorityDTO the purchaseRequestPriorityDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated purchaseRequestPriorityDTO,
     * or with status {@code 400 (Bad Request)} if the purchaseRequestPriorityDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the purchaseRequestPriorityDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<PurchaseRequestPriorityDTO> updatePurchaseRequestPriority(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody PurchaseRequestPriorityDTO purchaseRequestPriorityDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update PurchaseRequestPriority : {}, {}", id, purchaseRequestPriorityDTO);
        if (purchaseRequestPriorityDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, purchaseRequestPriorityDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!purchaseRequestPriorityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        purchaseRequestPriorityDTO = purchaseRequestPriorityService.update(purchaseRequestPriorityDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, purchaseRequestPriorityDTO.getId().toString()))
            .body(purchaseRequestPriorityDTO);
    }

    /**
     * {@code PATCH  /purchase-request-priorities/:id} : Partial updates given fields of an existing purchaseRequestPriority, field will ignore if it is null
     *
     * @param id the id of the purchaseRequestPriorityDTO to save.
     * @param purchaseRequestPriorityDTO the purchaseRequestPriorityDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated purchaseRequestPriorityDTO,
     * or with status {@code 400 (Bad Request)} if the purchaseRequestPriorityDTO is not valid,
     * or with status {@code 404 (Not Found)} if the purchaseRequestPriorityDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the purchaseRequestPriorityDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<PurchaseRequestPriorityDTO> partialUpdatePurchaseRequestPriority(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody PurchaseRequestPriorityDTO purchaseRequestPriorityDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update PurchaseRequestPriority : {}, {}", id, purchaseRequestPriorityDTO);
        if (purchaseRequestPriorityDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, purchaseRequestPriorityDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!purchaseRequestPriorityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<PurchaseRequestPriorityDTO> result = purchaseRequestPriorityService.partialUpdate(purchaseRequestPriorityDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, purchaseRequestPriorityDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /purchase-request-priorities} : get all the Purchase Request Priorities.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Purchase Request Priorities in body.
     */
    @GetMapping("")
    public ResponseEntity<List<PurchaseRequestPriorityDTO>> getAllPurchaseRequestPriorities(
        PurchaseRequestPriorityCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get PurchaseRequestPriorities by criteria: {}", criteria);

        Page<PurchaseRequestPriorityDTO> page = purchaseRequestPriorityQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /purchase-request-priorities/count} : count all the purchaseRequestPriorities.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countPurchaseRequestPriorities(PurchaseRequestPriorityCriteria criteria) {
        LOG.debug("REST request to count PurchaseRequestPriorities by criteria: {}", criteria);
        return ResponseEntity.ok().body(purchaseRequestPriorityQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /purchase-request-priorities/:id} : get the "id" purchaseRequestPriority.
     *
     * @param id the id of the purchaseRequestPriorityDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the purchaseRequestPriorityDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<PurchaseRequestPriorityDTO> getPurchaseRequestPriority(@PathVariable("id") Long id) {
        LOG.debug("REST request to get PurchaseRequestPriority : {}", id);
        Optional<PurchaseRequestPriorityDTO> purchaseRequestPriorityDTO = purchaseRequestPriorityService.findOne(id);
        return ResponseUtil.wrapOrNotFound(purchaseRequestPriorityDTO);
    }

    /**
     * {@code DELETE  /purchase-request-priorities/:id} : delete the "id" purchaseRequestPriority.
     *
     * @param id the id of the purchaseRequestPriorityDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePurchaseRequestPriority(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete PurchaseRequestPriority : {}", id);
        purchaseRequestPriorityService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
