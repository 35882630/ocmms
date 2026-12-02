package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.ProcessAlarmChangeLogRepository;
import com.ocmms.cmms.service.ProcessAlarmChangeLogQueryService;
import com.ocmms.cmms.service.ProcessAlarmChangeLogService;
import com.ocmms.cmms.service.criteria.ProcessAlarmChangeLogCriteria;
import com.ocmms.cmms.service.dto.ProcessAlarmChangeLogDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.ProcessAlarmChangeLog}.
 */
@RestController
@RequestMapping("/api/process-alarm-change-logs")
public class ProcessAlarmChangeLogResource {

    private static final Logger LOG = LoggerFactory.getLogger(ProcessAlarmChangeLogResource.class);

    private static final String ENTITY_NAME = "processAlarmChangeLog";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final ProcessAlarmChangeLogService processAlarmChangeLogService;

    private final ProcessAlarmChangeLogRepository processAlarmChangeLogRepository;

    private final ProcessAlarmChangeLogQueryService processAlarmChangeLogQueryService;

    public ProcessAlarmChangeLogResource(
        ProcessAlarmChangeLogService processAlarmChangeLogService,
        ProcessAlarmChangeLogRepository processAlarmChangeLogRepository,
        ProcessAlarmChangeLogQueryService processAlarmChangeLogQueryService
    ) {
        this.processAlarmChangeLogService = processAlarmChangeLogService;
        this.processAlarmChangeLogRepository = processAlarmChangeLogRepository;
        this.processAlarmChangeLogQueryService = processAlarmChangeLogQueryService;
    }

    /**
     * {@code POST  /process-alarm-change-logs} : Create a new processAlarmChangeLog.
     *
     * @param processAlarmChangeLogDTO the processAlarmChangeLogDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new processAlarmChangeLogDTO, or with status {@code 400 (Bad Request)} if the processAlarmChangeLog already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ProcessAlarmChangeLogDTO> createProcessAlarmChangeLog(
        @RequestBody ProcessAlarmChangeLogDTO processAlarmChangeLogDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save ProcessAlarmChangeLog : {}", processAlarmChangeLogDTO);
        if (processAlarmChangeLogDTO.getId() != null) {
            throw new BadRequestAlertException("A new processAlarmChangeLog cannot already have an ID", ENTITY_NAME, "idexists");
        }
        processAlarmChangeLogDTO = processAlarmChangeLogService.save(processAlarmChangeLogDTO);
        return ResponseEntity.created(new URI("/api/process-alarm-change-logs/" + processAlarmChangeLogDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, processAlarmChangeLogDTO.getId().toString()))
            .body(processAlarmChangeLogDTO);
    }

    /**
     * {@code PUT  /process-alarm-change-logs/:id} : Updates an existing processAlarmChangeLog.
     *
     * @param id the id of the processAlarmChangeLogDTO to save.
     * @param processAlarmChangeLogDTO the processAlarmChangeLogDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated processAlarmChangeLogDTO,
     * or with status {@code 400 (Bad Request)} if the processAlarmChangeLogDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the processAlarmChangeLogDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProcessAlarmChangeLogDTO> updateProcessAlarmChangeLog(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ProcessAlarmChangeLogDTO processAlarmChangeLogDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ProcessAlarmChangeLog : {}, {}", id, processAlarmChangeLogDTO);
        if (processAlarmChangeLogDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, processAlarmChangeLogDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!processAlarmChangeLogRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        processAlarmChangeLogDTO = processAlarmChangeLogService.update(processAlarmChangeLogDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, processAlarmChangeLogDTO.getId().toString()))
            .body(processAlarmChangeLogDTO);
    }

    /**
     * {@code PATCH  /process-alarm-change-logs/:id} : Partial updates given fields of an existing processAlarmChangeLog, field will ignore if it is null
     *
     * @param id the id of the processAlarmChangeLogDTO to save.
     * @param processAlarmChangeLogDTO the processAlarmChangeLogDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated processAlarmChangeLogDTO,
     * or with status {@code 400 (Bad Request)} if the processAlarmChangeLogDTO is not valid,
     * or with status {@code 404 (Not Found)} if the processAlarmChangeLogDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the processAlarmChangeLogDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ProcessAlarmChangeLogDTO> partialUpdateProcessAlarmChangeLog(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ProcessAlarmChangeLogDTO processAlarmChangeLogDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ProcessAlarmChangeLog : {}, {}", id, processAlarmChangeLogDTO);
        if (processAlarmChangeLogDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, processAlarmChangeLogDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!processAlarmChangeLogRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ProcessAlarmChangeLogDTO> result = processAlarmChangeLogService.partialUpdate(processAlarmChangeLogDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, processAlarmChangeLogDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /process-alarm-change-logs} : get all the Process Alarm Change Logs.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Process Alarm Change Logs in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ProcessAlarmChangeLogDTO>> getAllProcessAlarmChangeLogs(
        ProcessAlarmChangeLogCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get ProcessAlarmChangeLogs by criteria: {}", criteria);

        Page<ProcessAlarmChangeLogDTO> page = processAlarmChangeLogQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /process-alarm-change-logs/count} : count all the processAlarmChangeLogs.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countProcessAlarmChangeLogs(ProcessAlarmChangeLogCriteria criteria) {
        LOG.debug("REST request to count ProcessAlarmChangeLogs by criteria: {}", criteria);
        return ResponseEntity.ok().body(processAlarmChangeLogQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /process-alarm-change-logs/:id} : get the "id" processAlarmChangeLog.
     *
     * @param id the id of the processAlarmChangeLogDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the processAlarmChangeLogDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProcessAlarmChangeLogDTO> getProcessAlarmChangeLog(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ProcessAlarmChangeLog : {}", id);
        Optional<ProcessAlarmChangeLogDTO> processAlarmChangeLogDTO = processAlarmChangeLogService.findOne(id);
        return ResponseUtil.wrapOrNotFound(processAlarmChangeLogDTO);
    }

    /**
     * {@code DELETE  /process-alarm-change-logs/:id} : delete the "id" processAlarmChangeLog.
     *
     * @param id the id of the processAlarmChangeLogDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProcessAlarmChangeLog(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ProcessAlarmChangeLog : {}", id);
        processAlarmChangeLogService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
