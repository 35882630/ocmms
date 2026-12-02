package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.ProductionRecordRepository;
import com.ocmms.cmms.service.ProductionRecordQueryService;
import com.ocmms.cmms.service.ProductionRecordService;
import com.ocmms.cmms.service.criteria.ProductionRecordCriteria;
import com.ocmms.cmms.service.dto.ProductionRecordDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.ProductionRecord}.
 */
@RestController
@RequestMapping("/api/production-records")
public class ProductionRecordResource {

    private static final Logger LOG = LoggerFactory.getLogger(ProductionRecordResource.class);

    private static final String ENTITY_NAME = "productionRecord";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final ProductionRecordService productionRecordService;

    private final ProductionRecordRepository productionRecordRepository;

    private final ProductionRecordQueryService productionRecordQueryService;

    public ProductionRecordResource(
        ProductionRecordService productionRecordService,
        ProductionRecordRepository productionRecordRepository,
        ProductionRecordQueryService productionRecordQueryService
    ) {
        this.productionRecordService = productionRecordService;
        this.productionRecordRepository = productionRecordRepository;
        this.productionRecordQueryService = productionRecordQueryService;
    }

    /**
     * {@code POST  /production-records} : Create a new productionRecord.
     *
     * @param productionRecordDTO the productionRecordDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new productionRecordDTO, or with status {@code 400 (Bad Request)} if the productionRecord already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ProductionRecordDTO> createProductionRecord(@Valid @RequestBody ProductionRecordDTO productionRecordDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save ProductionRecord : {}", productionRecordDTO);
        if (productionRecordDTO.getId() != null) {
            throw new BadRequestAlertException("A new productionRecord cannot already have an ID", ENTITY_NAME, "idexists");
        }
        productionRecordDTO = productionRecordService.save(productionRecordDTO);
        return ResponseEntity.created(new URI("/api/production-records/" + productionRecordDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, productionRecordDTO.getId().toString()))
            .body(productionRecordDTO);
    }

    /**
     * {@code PUT  /production-records/:id} : Updates an existing productionRecord.
     *
     * @param id the id of the productionRecordDTO to save.
     * @param productionRecordDTO the productionRecordDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated productionRecordDTO,
     * or with status {@code 400 (Bad Request)} if the productionRecordDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the productionRecordDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProductionRecordDTO> updateProductionRecord(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ProductionRecordDTO productionRecordDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ProductionRecord : {}, {}", id, productionRecordDTO);
        if (productionRecordDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, productionRecordDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!productionRecordRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        productionRecordDTO = productionRecordService.update(productionRecordDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, productionRecordDTO.getId().toString()))
            .body(productionRecordDTO);
    }

    /**
     * {@code PATCH  /production-records/:id} : Partial updates given fields of an existing productionRecord, field will ignore if it is null
     *
     * @param id the id of the productionRecordDTO to save.
     * @param productionRecordDTO the productionRecordDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated productionRecordDTO,
     * or with status {@code 400 (Bad Request)} if the productionRecordDTO is not valid,
     * or with status {@code 404 (Not Found)} if the productionRecordDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the productionRecordDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ProductionRecordDTO> partialUpdateProductionRecord(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ProductionRecordDTO productionRecordDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ProductionRecord : {}, {}", id, productionRecordDTO);
        if (productionRecordDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, productionRecordDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!productionRecordRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ProductionRecordDTO> result = productionRecordService.partialUpdate(productionRecordDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, productionRecordDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /production-records} : get all the Production Records.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Production Records in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ProductionRecordDTO>> getAllProductionRecords(
        ProductionRecordCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get ProductionRecords by criteria: {}", criteria);

        Page<ProductionRecordDTO> page = productionRecordQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /production-records/count} : count all the productionRecords.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countProductionRecords(ProductionRecordCriteria criteria) {
        LOG.debug("REST request to count ProductionRecords by criteria: {}", criteria);
        return ResponseEntity.ok().body(productionRecordQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /production-records/:id} : get the "id" productionRecord.
     *
     * @param id the id of the productionRecordDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the productionRecordDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProductionRecordDTO> getProductionRecord(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ProductionRecord : {}", id);
        Optional<ProductionRecordDTO> productionRecordDTO = productionRecordService.findOne(id);
        return ResponseUtil.wrapOrNotFound(productionRecordDTO);
    }

    /**
     * {@code DELETE  /production-records/:id} : delete the "id" productionRecord.
     *
     * @param id the id of the productionRecordDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProductionRecord(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ProductionRecord : {}", id);
        productionRecordService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
