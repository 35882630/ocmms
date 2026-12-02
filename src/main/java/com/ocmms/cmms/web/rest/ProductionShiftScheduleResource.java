package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.ProductionShiftScheduleRepository;
import com.ocmms.cmms.service.ProductionShiftScheduleQueryService;
import com.ocmms.cmms.service.ProductionShiftScheduleService;
import com.ocmms.cmms.service.criteria.ProductionShiftScheduleCriteria;
import com.ocmms.cmms.service.dto.ProductionShiftScheduleDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.ProductionShiftSchedule}.
 */
@RestController
@RequestMapping("/api/production-shift-schedules")
public class ProductionShiftScheduleResource {

    private static final Logger LOG = LoggerFactory.getLogger(ProductionShiftScheduleResource.class);

    private static final String ENTITY_NAME = "productionShiftSchedule";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final ProductionShiftScheduleService productionShiftScheduleService;

    private final ProductionShiftScheduleRepository productionShiftScheduleRepository;

    private final ProductionShiftScheduleQueryService productionShiftScheduleQueryService;

    public ProductionShiftScheduleResource(
        ProductionShiftScheduleService productionShiftScheduleService,
        ProductionShiftScheduleRepository productionShiftScheduleRepository,
        ProductionShiftScheduleQueryService productionShiftScheduleQueryService
    ) {
        this.productionShiftScheduleService = productionShiftScheduleService;
        this.productionShiftScheduleRepository = productionShiftScheduleRepository;
        this.productionShiftScheduleQueryService = productionShiftScheduleQueryService;
    }

    /**
     * {@code POST  /production-shift-schedules} : Create a new productionShiftSchedule.
     *
     * @param productionShiftScheduleDTO the productionShiftScheduleDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new productionShiftScheduleDTO, or with status {@code 400 (Bad Request)} if the productionShiftSchedule already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ProductionShiftScheduleDTO> createProductionShiftSchedule(
        @Valid @RequestBody ProductionShiftScheduleDTO productionShiftScheduleDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save ProductionShiftSchedule : {}", productionShiftScheduleDTO);
        if (productionShiftScheduleDTO.getId() != null) {
            throw new BadRequestAlertException("A new productionShiftSchedule cannot already have an ID", ENTITY_NAME, "idexists");
        }
        productionShiftScheduleDTO = productionShiftScheduleService.save(productionShiftScheduleDTO);
        return ResponseEntity.created(new URI("/api/production-shift-schedules/" + productionShiftScheduleDTO.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, productionShiftScheduleDTO.getId().toString())
            )
            .body(productionShiftScheduleDTO);
    }

    /**
     * {@code PUT  /production-shift-schedules/:id} : Updates an existing productionShiftSchedule.
     *
     * @param id the id of the productionShiftScheduleDTO to save.
     * @param productionShiftScheduleDTO the productionShiftScheduleDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated productionShiftScheduleDTO,
     * or with status {@code 400 (Bad Request)} if the productionShiftScheduleDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the productionShiftScheduleDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProductionShiftScheduleDTO> updateProductionShiftSchedule(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ProductionShiftScheduleDTO productionShiftScheduleDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ProductionShiftSchedule : {}, {}", id, productionShiftScheduleDTO);
        if (productionShiftScheduleDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, productionShiftScheduleDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!productionShiftScheduleRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        productionShiftScheduleDTO = productionShiftScheduleService.update(productionShiftScheduleDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, productionShiftScheduleDTO.getId().toString()))
            .body(productionShiftScheduleDTO);
    }

    /**
     * {@code PATCH  /production-shift-schedules/:id} : Partial updates given fields of an existing productionShiftSchedule, field will ignore if it is null
     *
     * @param id the id of the productionShiftScheduleDTO to save.
     * @param productionShiftScheduleDTO the productionShiftScheduleDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated productionShiftScheduleDTO,
     * or with status {@code 400 (Bad Request)} if the productionShiftScheduleDTO is not valid,
     * or with status {@code 404 (Not Found)} if the productionShiftScheduleDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the productionShiftScheduleDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ProductionShiftScheduleDTO> partialUpdateProductionShiftSchedule(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ProductionShiftScheduleDTO productionShiftScheduleDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ProductionShiftSchedule : {}, {}", id, productionShiftScheduleDTO);
        if (productionShiftScheduleDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, productionShiftScheduleDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!productionShiftScheduleRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ProductionShiftScheduleDTO> result = productionShiftScheduleService.partialUpdate(productionShiftScheduleDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, productionShiftScheduleDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /production-shift-schedules} : get all the Production Shift Schedules.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Production Shift Schedules in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ProductionShiftScheduleDTO>> getAllProductionShiftSchedules(
        ProductionShiftScheduleCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get ProductionShiftSchedules by criteria: {}", criteria);

        Page<ProductionShiftScheduleDTO> page = productionShiftScheduleQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /production-shift-schedules/count} : count all the productionShiftSchedules.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countProductionShiftSchedules(ProductionShiftScheduleCriteria criteria) {
        LOG.debug("REST request to count ProductionShiftSchedules by criteria: {}", criteria);
        return ResponseEntity.ok().body(productionShiftScheduleQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /production-shift-schedules/:id} : get the "id" productionShiftSchedule.
     *
     * @param id the id of the productionShiftScheduleDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the productionShiftScheduleDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProductionShiftScheduleDTO> getProductionShiftSchedule(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ProductionShiftSchedule : {}", id);
        Optional<ProductionShiftScheduleDTO> productionShiftScheduleDTO = productionShiftScheduleService.findOne(id);
        return ResponseUtil.wrapOrNotFound(productionShiftScheduleDTO);
    }

    /**
     * {@code DELETE  /production-shift-schedules/:id} : delete the "id" productionShiftSchedule.
     *
     * @param id the id of the productionShiftScheduleDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProductionShiftSchedule(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ProductionShiftSchedule : {}", id);
        productionShiftScheduleService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
