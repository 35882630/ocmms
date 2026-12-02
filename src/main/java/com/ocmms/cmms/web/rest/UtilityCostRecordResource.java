package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.UtilityCostRecordRepository;
import com.ocmms.cmms.service.UtilityCostRecordQueryService;
import com.ocmms.cmms.service.UtilityCostRecordService;
import com.ocmms.cmms.service.criteria.UtilityCostRecordCriteria;
import com.ocmms.cmms.service.dto.UtilityCostRecordDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.UtilityCostRecord}.
 */
@RestController
@RequestMapping("/api/utility-cost-records")
public class UtilityCostRecordResource {

    private static final Logger LOG = LoggerFactory.getLogger(UtilityCostRecordResource.class);

    private static final String ENTITY_NAME = "utilityCostRecord";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final UtilityCostRecordService utilityCostRecordService;

    private final UtilityCostRecordRepository utilityCostRecordRepository;

    private final UtilityCostRecordQueryService utilityCostRecordQueryService;

    public UtilityCostRecordResource(
        UtilityCostRecordService utilityCostRecordService,
        UtilityCostRecordRepository utilityCostRecordRepository,
        UtilityCostRecordQueryService utilityCostRecordQueryService
    ) {
        this.utilityCostRecordService = utilityCostRecordService;
        this.utilityCostRecordRepository = utilityCostRecordRepository;
        this.utilityCostRecordQueryService = utilityCostRecordQueryService;
    }

    /**
     * {@code POST  /utility-cost-records} : Create a new utilityCostRecord.
     *
     * @param utilityCostRecordDTO the utilityCostRecordDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new utilityCostRecordDTO, or with status {@code 400 (Bad Request)} if the utilityCostRecord already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<UtilityCostRecordDTO> createUtilityCostRecord(@Valid @RequestBody UtilityCostRecordDTO utilityCostRecordDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save UtilityCostRecord : {}", utilityCostRecordDTO);
        if (utilityCostRecordDTO.getId() != null) {
            throw new BadRequestAlertException("A new utilityCostRecord cannot already have an ID", ENTITY_NAME, "idexists");
        }
        utilityCostRecordDTO = utilityCostRecordService.save(utilityCostRecordDTO);
        return ResponseEntity.created(new URI("/api/utility-cost-records/" + utilityCostRecordDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, utilityCostRecordDTO.getId().toString()))
            .body(utilityCostRecordDTO);
    }

    /**
     * {@code PUT  /utility-cost-records/:id} : Updates an existing utilityCostRecord.
     *
     * @param id the id of the utilityCostRecordDTO to save.
     * @param utilityCostRecordDTO the utilityCostRecordDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated utilityCostRecordDTO,
     * or with status {@code 400 (Bad Request)} if the utilityCostRecordDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the utilityCostRecordDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<UtilityCostRecordDTO> updateUtilityCostRecord(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody UtilityCostRecordDTO utilityCostRecordDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update UtilityCostRecord : {}, {}", id, utilityCostRecordDTO);
        if (utilityCostRecordDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, utilityCostRecordDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!utilityCostRecordRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        utilityCostRecordDTO = utilityCostRecordService.update(utilityCostRecordDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, utilityCostRecordDTO.getId().toString()))
            .body(utilityCostRecordDTO);
    }

    /**
     * {@code PATCH  /utility-cost-records/:id} : Partial updates given fields of an existing utilityCostRecord, field will ignore if it is null
     *
     * @param id the id of the utilityCostRecordDTO to save.
     * @param utilityCostRecordDTO the utilityCostRecordDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated utilityCostRecordDTO,
     * or with status {@code 400 (Bad Request)} if the utilityCostRecordDTO is not valid,
     * or with status {@code 404 (Not Found)} if the utilityCostRecordDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the utilityCostRecordDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<UtilityCostRecordDTO> partialUpdateUtilityCostRecord(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody UtilityCostRecordDTO utilityCostRecordDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update UtilityCostRecord : {}, {}", id, utilityCostRecordDTO);
        if (utilityCostRecordDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, utilityCostRecordDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!utilityCostRecordRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<UtilityCostRecordDTO> result = utilityCostRecordService.partialUpdate(utilityCostRecordDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, utilityCostRecordDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /utility-cost-records} : get all the Utility Cost Records.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Utility Cost Records in body.
     */
    @GetMapping("")
    public ResponseEntity<List<UtilityCostRecordDTO>> getAllUtilityCostRecords(
        UtilityCostRecordCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get UtilityCostRecords by criteria: {}", criteria);

        Page<UtilityCostRecordDTO> page = utilityCostRecordQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /utility-cost-records/count} : count all the utilityCostRecords.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countUtilityCostRecords(UtilityCostRecordCriteria criteria) {
        LOG.debug("REST request to count UtilityCostRecords by criteria: {}", criteria);
        return ResponseEntity.ok().body(utilityCostRecordQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /utility-cost-records/:id} : get the "id" utilityCostRecord.
     *
     * @param id the id of the utilityCostRecordDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the utilityCostRecordDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<UtilityCostRecordDTO> getUtilityCostRecord(@PathVariable("id") Long id) {
        LOG.debug("REST request to get UtilityCostRecord : {}", id);
        Optional<UtilityCostRecordDTO> utilityCostRecordDTO = utilityCostRecordService.findOne(id);
        return ResponseUtil.wrapOrNotFound(utilityCostRecordDTO);
    }

    /**
     * {@code DELETE  /utility-cost-records/:id} : delete the "id" utilityCostRecord.
     *
     * @param id the id of the utilityCostRecordDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUtilityCostRecord(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete UtilityCostRecord : {}", id);
        utilityCostRecordService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
