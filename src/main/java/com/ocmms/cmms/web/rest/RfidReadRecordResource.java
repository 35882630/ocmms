package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.RfidReadRecordRepository;
import com.ocmms.cmms.service.RfidReadRecordQueryService;
import com.ocmms.cmms.service.RfidReadRecordService;
import com.ocmms.cmms.service.criteria.RfidReadRecordCriteria;
import com.ocmms.cmms.service.dto.RfidReadRecordDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.RfidReadRecord}.
 */
@RestController
@RequestMapping("/api/rfid-read-records")
public class RfidReadRecordResource {

    private static final Logger LOG = LoggerFactory.getLogger(RfidReadRecordResource.class);

    private static final String ENTITY_NAME = "rfidReadRecord";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final RfidReadRecordService rfidReadRecordService;

    private final RfidReadRecordRepository rfidReadRecordRepository;

    private final RfidReadRecordQueryService rfidReadRecordQueryService;

    public RfidReadRecordResource(
        RfidReadRecordService rfidReadRecordService,
        RfidReadRecordRepository rfidReadRecordRepository,
        RfidReadRecordQueryService rfidReadRecordQueryService
    ) {
        this.rfidReadRecordService = rfidReadRecordService;
        this.rfidReadRecordRepository = rfidReadRecordRepository;
        this.rfidReadRecordQueryService = rfidReadRecordQueryService;
    }

    /**
     * {@code POST  /rfid-read-records} : Create a new rfidReadRecord.
     *
     * @param rfidReadRecordDTO the rfidReadRecordDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new rfidReadRecordDTO, or with status {@code 400 (Bad Request)} if the rfidReadRecord already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<RfidReadRecordDTO> createRfidReadRecord(@Valid @RequestBody RfidReadRecordDTO rfidReadRecordDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save RfidReadRecord : {}", rfidReadRecordDTO);
        if (rfidReadRecordDTO.getId() != null) {
            throw new BadRequestAlertException("A new rfidReadRecord cannot already have an ID", ENTITY_NAME, "idexists");
        }
        rfidReadRecordDTO = rfidReadRecordService.save(rfidReadRecordDTO);
        return ResponseEntity.created(new URI("/api/rfid-read-records/" + rfidReadRecordDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, rfidReadRecordDTO.getId().toString()))
            .body(rfidReadRecordDTO);
    }

    /**
     * {@code PUT  /rfid-read-records/:id} : Updates an existing rfidReadRecord.
     *
     * @param id the id of the rfidReadRecordDTO to save.
     * @param rfidReadRecordDTO the rfidReadRecordDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated rfidReadRecordDTO,
     * or with status {@code 400 (Bad Request)} if the rfidReadRecordDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the rfidReadRecordDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<RfidReadRecordDTO> updateRfidReadRecord(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody RfidReadRecordDTO rfidReadRecordDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update RfidReadRecord : {}, {}", id, rfidReadRecordDTO);
        if (rfidReadRecordDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, rfidReadRecordDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!rfidReadRecordRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        rfidReadRecordDTO = rfidReadRecordService.update(rfidReadRecordDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, rfidReadRecordDTO.getId().toString()))
            .body(rfidReadRecordDTO);
    }

    /**
     * {@code PATCH  /rfid-read-records/:id} : Partial updates given fields of an existing rfidReadRecord, field will ignore if it is null
     *
     * @param id the id of the rfidReadRecordDTO to save.
     * @param rfidReadRecordDTO the rfidReadRecordDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated rfidReadRecordDTO,
     * or with status {@code 400 (Bad Request)} if the rfidReadRecordDTO is not valid,
     * or with status {@code 404 (Not Found)} if the rfidReadRecordDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the rfidReadRecordDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<RfidReadRecordDTO> partialUpdateRfidReadRecord(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody RfidReadRecordDTO rfidReadRecordDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update RfidReadRecord : {}, {}", id, rfidReadRecordDTO);
        if (rfidReadRecordDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, rfidReadRecordDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!rfidReadRecordRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<RfidReadRecordDTO> result = rfidReadRecordService.partialUpdate(rfidReadRecordDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, rfidReadRecordDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /rfid-read-records} : get all the Rfid Read Records.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Rfid Read Records in body.
     */
    @GetMapping("")
    public ResponseEntity<List<RfidReadRecordDTO>> getAllRfidReadRecords(
        RfidReadRecordCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get RfidReadRecords by criteria: {}", criteria);

        Page<RfidReadRecordDTO> page = rfidReadRecordQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /rfid-read-records/count} : count all the rfidReadRecords.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countRfidReadRecords(RfidReadRecordCriteria criteria) {
        LOG.debug("REST request to count RfidReadRecords by criteria: {}", criteria);
        return ResponseEntity.ok().body(rfidReadRecordQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /rfid-read-records/:id} : get the "id" rfidReadRecord.
     *
     * @param id the id of the rfidReadRecordDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the rfidReadRecordDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<RfidReadRecordDTO> getRfidReadRecord(@PathVariable("id") Long id) {
        LOG.debug("REST request to get RfidReadRecord : {}", id);
        Optional<RfidReadRecordDTO> rfidReadRecordDTO = rfidReadRecordService.findOne(id);
        return ResponseUtil.wrapOrNotFound(rfidReadRecordDTO);
    }

    /**
     * {@code DELETE  /rfid-read-records/:id} : delete the "id" rfidReadRecord.
     *
     * @param id the id of the rfidReadRecordDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRfidReadRecord(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete RfidReadRecord : {}", id);
        rfidReadRecordService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
