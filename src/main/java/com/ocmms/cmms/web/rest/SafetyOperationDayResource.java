package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.SafetyOperationDayRepository;
import com.ocmms.cmms.service.SafetyOperationDayQueryService;
import com.ocmms.cmms.service.SafetyOperationDayService;
import com.ocmms.cmms.service.criteria.SafetyOperationDayCriteria;
import com.ocmms.cmms.service.dto.SafetyOperationDayDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.SafetyOperationDay}.
 */
@RestController
@RequestMapping("/api/safety-operation-days")
public class SafetyOperationDayResource {

    private static final Logger LOG = LoggerFactory.getLogger(SafetyOperationDayResource.class);

    private static final String ENTITY_NAME = "safetyOperationDay";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final SafetyOperationDayService safetyOperationDayService;

    private final SafetyOperationDayRepository safetyOperationDayRepository;

    private final SafetyOperationDayQueryService safetyOperationDayQueryService;

    public SafetyOperationDayResource(
        SafetyOperationDayService safetyOperationDayService,
        SafetyOperationDayRepository safetyOperationDayRepository,
        SafetyOperationDayQueryService safetyOperationDayQueryService
    ) {
        this.safetyOperationDayService = safetyOperationDayService;
        this.safetyOperationDayRepository = safetyOperationDayRepository;
        this.safetyOperationDayQueryService = safetyOperationDayQueryService;
    }

    /**
     * {@code POST  /safety-operation-days} : Create a new safetyOperationDay.
     *
     * @param safetyOperationDayDTO the safetyOperationDayDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new safetyOperationDayDTO, or with status {@code 400 (Bad Request)} if the safetyOperationDay already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<SafetyOperationDayDTO> createSafetyOperationDay(@RequestBody SafetyOperationDayDTO safetyOperationDayDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save SafetyOperationDay : {}", safetyOperationDayDTO);
        if (safetyOperationDayDTO.getId() != null) {
            throw new BadRequestAlertException("A new safetyOperationDay cannot already have an ID", ENTITY_NAME, "idexists");
        }
        safetyOperationDayDTO = safetyOperationDayService.save(safetyOperationDayDTO);
        return ResponseEntity.created(new URI("/api/safety-operation-days/" + safetyOperationDayDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, safetyOperationDayDTO.getId().toString()))
            .body(safetyOperationDayDTO);
    }

    /**
     * {@code PUT  /safety-operation-days/:id} : Updates an existing safetyOperationDay.
     *
     * @param id the id of the safetyOperationDayDTO to save.
     * @param safetyOperationDayDTO the safetyOperationDayDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated safetyOperationDayDTO,
     * or with status {@code 400 (Bad Request)} if the safetyOperationDayDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the safetyOperationDayDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<SafetyOperationDayDTO> updateSafetyOperationDay(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody SafetyOperationDayDTO safetyOperationDayDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update SafetyOperationDay : {}, {}", id, safetyOperationDayDTO);
        if (safetyOperationDayDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, safetyOperationDayDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!safetyOperationDayRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        safetyOperationDayDTO = safetyOperationDayService.update(safetyOperationDayDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, safetyOperationDayDTO.getId().toString()))
            .body(safetyOperationDayDTO);
    }

    /**
     * {@code PATCH  /safety-operation-days/:id} : Partial updates given fields of an existing safetyOperationDay, field will ignore if it is null
     *
     * @param id the id of the safetyOperationDayDTO to save.
     * @param safetyOperationDayDTO the safetyOperationDayDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated safetyOperationDayDTO,
     * or with status {@code 400 (Bad Request)} if the safetyOperationDayDTO is not valid,
     * or with status {@code 404 (Not Found)} if the safetyOperationDayDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the safetyOperationDayDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<SafetyOperationDayDTO> partialUpdateSafetyOperationDay(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody SafetyOperationDayDTO safetyOperationDayDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update SafetyOperationDay : {}, {}", id, safetyOperationDayDTO);
        if (safetyOperationDayDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, safetyOperationDayDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!safetyOperationDayRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<SafetyOperationDayDTO> result = safetyOperationDayService.partialUpdate(safetyOperationDayDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, safetyOperationDayDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /safety-operation-days} : get all the Safety Operation Days.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Safety Operation Days in body.
     */
    @GetMapping("")
    public ResponseEntity<List<SafetyOperationDayDTO>> getAllSafetyOperationDays(
        SafetyOperationDayCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get SafetyOperationDays by criteria: {}", criteria);

        Page<SafetyOperationDayDTO> page = safetyOperationDayQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /safety-operation-days/count} : count all the safetyOperationDays.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countSafetyOperationDays(SafetyOperationDayCriteria criteria) {
        LOG.debug("REST request to count SafetyOperationDays by criteria: {}", criteria);
        return ResponseEntity.ok().body(safetyOperationDayQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /safety-operation-days/:id} : get the "id" safetyOperationDay.
     *
     * @param id the id of the safetyOperationDayDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the safetyOperationDayDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<SafetyOperationDayDTO> getSafetyOperationDay(@PathVariable("id") Long id) {
        LOG.debug("REST request to get SafetyOperationDay : {}", id);
        Optional<SafetyOperationDayDTO> safetyOperationDayDTO = safetyOperationDayService.findOne(id);
        return ResponseUtil.wrapOrNotFound(safetyOperationDayDTO);
    }

    /**
     * {@code DELETE  /safety-operation-days/:id} : delete the "id" safetyOperationDay.
     *
     * @param id the id of the safetyOperationDayDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSafetyOperationDay(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete SafetyOperationDay : {}", id);
        safetyOperationDayService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
