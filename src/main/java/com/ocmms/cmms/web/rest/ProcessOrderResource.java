package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.ProcessOrderRepository;
import com.ocmms.cmms.service.ProcessOrderQueryService;
import com.ocmms.cmms.service.ProcessOrderService;
import com.ocmms.cmms.service.criteria.ProcessOrderCriteria;
import com.ocmms.cmms.service.dto.ProcessOrderDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.ProcessOrder}.
 */
@RestController
@RequestMapping("/api/process-orders")
public class ProcessOrderResource {

    private static final Logger LOG = LoggerFactory.getLogger(ProcessOrderResource.class);

    private static final String ENTITY_NAME = "processOrder";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final ProcessOrderService processOrderService;

    private final ProcessOrderRepository processOrderRepository;

    private final ProcessOrderQueryService processOrderQueryService;

    public ProcessOrderResource(
        ProcessOrderService processOrderService,
        ProcessOrderRepository processOrderRepository,
        ProcessOrderQueryService processOrderQueryService
    ) {
        this.processOrderService = processOrderService;
        this.processOrderRepository = processOrderRepository;
        this.processOrderQueryService = processOrderQueryService;
    }

    /**
     * {@code POST  /process-orders} : Create a new processOrder.
     *
     * @param processOrderDTO the processOrderDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new processOrderDTO, or with status {@code 400 (Bad Request)} if the processOrder already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ProcessOrderDTO> createProcessOrder(@RequestBody ProcessOrderDTO processOrderDTO) throws URISyntaxException {
        LOG.debug("REST request to save ProcessOrder : {}", processOrderDTO);
        if (processOrderDTO.getId() != null) {
            throw new BadRequestAlertException("A new processOrder cannot already have an ID", ENTITY_NAME, "idexists");
        }
        processOrderDTO = processOrderService.save(processOrderDTO);
        return ResponseEntity.created(new URI("/api/process-orders/" + processOrderDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, processOrderDTO.getId().toString()))
            .body(processOrderDTO);
    }

    /**
     * {@code PUT  /process-orders/:id} : Updates an existing processOrder.
     *
     * @param id the id of the processOrderDTO to save.
     * @param processOrderDTO the processOrderDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated processOrderDTO,
     * or with status {@code 400 (Bad Request)} if the processOrderDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the processOrderDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProcessOrderDTO> updateProcessOrder(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ProcessOrderDTO processOrderDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ProcessOrder : {}, {}", id, processOrderDTO);
        if (processOrderDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, processOrderDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!processOrderRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        processOrderDTO = processOrderService.update(processOrderDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, processOrderDTO.getId().toString()))
            .body(processOrderDTO);
    }

    /**
     * {@code PATCH  /process-orders/:id} : Partial updates given fields of an existing processOrder, field will ignore if it is null
     *
     * @param id the id of the processOrderDTO to save.
     * @param processOrderDTO the processOrderDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated processOrderDTO,
     * or with status {@code 400 (Bad Request)} if the processOrderDTO is not valid,
     * or with status {@code 404 (Not Found)} if the processOrderDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the processOrderDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ProcessOrderDTO> partialUpdateProcessOrder(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ProcessOrderDTO processOrderDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ProcessOrder : {}, {}", id, processOrderDTO);
        if (processOrderDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, processOrderDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!processOrderRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ProcessOrderDTO> result = processOrderService.partialUpdate(processOrderDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, processOrderDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /process-orders} : get all the Process Orders.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Process Orders in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ProcessOrderDTO>> getAllProcessOrders(
        ProcessOrderCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get ProcessOrders by criteria: {}", criteria);

        Page<ProcessOrderDTO> page = processOrderQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /process-orders/count} : count all the processOrders.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countProcessOrders(ProcessOrderCriteria criteria) {
        LOG.debug("REST request to count ProcessOrders by criteria: {}", criteria);
        return ResponseEntity.ok().body(processOrderQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /process-orders/:id} : get the "id" processOrder.
     *
     * @param id the id of the processOrderDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the processOrderDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProcessOrderDTO> getProcessOrder(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ProcessOrder : {}", id);
        Optional<ProcessOrderDTO> processOrderDTO = processOrderService.findOne(id);
        return ResponseUtil.wrapOrNotFound(processOrderDTO);
    }

    /**
     * {@code DELETE  /process-orders/:id} : delete the "id" processOrder.
     *
     * @param id the id of the processOrderDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProcessOrder(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ProcessOrder : {}", id);
        processOrderService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
