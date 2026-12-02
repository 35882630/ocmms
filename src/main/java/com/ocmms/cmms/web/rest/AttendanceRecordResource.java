package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.AttendanceRecordRepository;
import com.ocmms.cmms.service.AttendanceRecordQueryService;
import com.ocmms.cmms.service.AttendanceRecordService;
import com.ocmms.cmms.service.criteria.AttendanceRecordCriteria;
import com.ocmms.cmms.service.dto.AttendanceRecordDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.AttendanceRecord}.
 */
@RestController
@RequestMapping("/api/attendance-records")
public class AttendanceRecordResource {

    private static final Logger LOG = LoggerFactory.getLogger(AttendanceRecordResource.class);

    private static final String ENTITY_NAME = "attendanceRecord";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final AttendanceRecordService attendanceRecordService;

    private final AttendanceRecordRepository attendanceRecordRepository;

    private final AttendanceRecordQueryService attendanceRecordQueryService;

    public AttendanceRecordResource(
        AttendanceRecordService attendanceRecordService,
        AttendanceRecordRepository attendanceRecordRepository,
        AttendanceRecordQueryService attendanceRecordQueryService
    ) {
        this.attendanceRecordService = attendanceRecordService;
        this.attendanceRecordRepository = attendanceRecordRepository;
        this.attendanceRecordQueryService = attendanceRecordQueryService;
    }

    /**
     * {@code POST  /attendance-records} : Create a new attendanceRecord.
     *
     * @param attendanceRecordDTO the attendanceRecordDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new attendanceRecordDTO, or with status {@code 400 (Bad Request)} if the attendanceRecord already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<AttendanceRecordDTO> createAttendanceRecord(@Valid @RequestBody AttendanceRecordDTO attendanceRecordDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save AttendanceRecord : {}", attendanceRecordDTO);
        if (attendanceRecordDTO.getId() != null) {
            throw new BadRequestAlertException("A new attendanceRecord cannot already have an ID", ENTITY_NAME, "idexists");
        }
        attendanceRecordDTO = attendanceRecordService.save(attendanceRecordDTO);
        return ResponseEntity.created(new URI("/api/attendance-records/" + attendanceRecordDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, attendanceRecordDTO.getId().toString()))
            .body(attendanceRecordDTO);
    }

    /**
     * {@code PUT  /attendance-records/:id} : Updates an existing attendanceRecord.
     *
     * @param id the id of the attendanceRecordDTO to save.
     * @param attendanceRecordDTO the attendanceRecordDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated attendanceRecordDTO,
     * or with status {@code 400 (Bad Request)} if the attendanceRecordDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the attendanceRecordDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<AttendanceRecordDTO> updateAttendanceRecord(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody AttendanceRecordDTO attendanceRecordDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update AttendanceRecord : {}, {}", id, attendanceRecordDTO);
        if (attendanceRecordDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, attendanceRecordDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!attendanceRecordRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        attendanceRecordDTO = attendanceRecordService.update(attendanceRecordDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, attendanceRecordDTO.getId().toString()))
            .body(attendanceRecordDTO);
    }

    /**
     * {@code PATCH  /attendance-records/:id} : Partial updates given fields of an existing attendanceRecord, field will ignore if it is null
     *
     * @param id the id of the attendanceRecordDTO to save.
     * @param attendanceRecordDTO the attendanceRecordDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated attendanceRecordDTO,
     * or with status {@code 400 (Bad Request)} if the attendanceRecordDTO is not valid,
     * or with status {@code 404 (Not Found)} if the attendanceRecordDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the attendanceRecordDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<AttendanceRecordDTO> partialUpdateAttendanceRecord(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody AttendanceRecordDTO attendanceRecordDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update AttendanceRecord : {}, {}", id, attendanceRecordDTO);
        if (attendanceRecordDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, attendanceRecordDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!attendanceRecordRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AttendanceRecordDTO> result = attendanceRecordService.partialUpdate(attendanceRecordDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, attendanceRecordDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /attendance-records} : get all the Attendance Records.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Attendance Records in body.
     */
    @GetMapping("")
    public ResponseEntity<List<AttendanceRecordDTO>> getAllAttendanceRecords(
        AttendanceRecordCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get AttendanceRecords by criteria: {}", criteria);

        Page<AttendanceRecordDTO> page = attendanceRecordQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /attendance-records/count} : count all the attendanceRecords.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countAttendanceRecords(AttendanceRecordCriteria criteria) {
        LOG.debug("REST request to count AttendanceRecords by criteria: {}", criteria);
        return ResponseEntity.ok().body(attendanceRecordQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /attendance-records/:id} : get the "id" attendanceRecord.
     *
     * @param id the id of the attendanceRecordDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the attendanceRecordDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<AttendanceRecordDTO> getAttendanceRecord(@PathVariable("id") Long id) {
        LOG.debug("REST request to get AttendanceRecord : {}", id);
        Optional<AttendanceRecordDTO> attendanceRecordDTO = attendanceRecordService.findOne(id);
        return ResponseUtil.wrapOrNotFound(attendanceRecordDTO);
    }

    /**
     * {@code DELETE  /attendance-records/:id} : delete the "id" attendanceRecord.
     *
     * @param id the id of the attendanceRecordDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAttendanceRecord(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete AttendanceRecord : {}", id);
        attendanceRecordService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
