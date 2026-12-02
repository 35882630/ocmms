package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.ReportDefineRepository;
import com.ocmms.cmms.service.ReportDefineQueryService;
import com.ocmms.cmms.service.ReportDefineService;
import com.ocmms.cmms.service.criteria.ReportDefineCriteria;
import com.ocmms.cmms.service.dto.ReportDefineDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.ReportDefine}.
 */
@RestController
@RequestMapping("/api/report-defines")
public class ReportDefineResource {

    private static final Logger LOG = LoggerFactory.getLogger(ReportDefineResource.class);

    private static final String ENTITY_NAME = "reportDefine";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final ReportDefineService reportDefineService;

    private final ReportDefineRepository reportDefineRepository;

    private final ReportDefineQueryService reportDefineQueryService;

    public ReportDefineResource(
        ReportDefineService reportDefineService,
        ReportDefineRepository reportDefineRepository,
        ReportDefineQueryService reportDefineQueryService
    ) {
        this.reportDefineService = reportDefineService;
        this.reportDefineRepository = reportDefineRepository;
        this.reportDefineQueryService = reportDefineQueryService;
    }

    /**
     * {@code POST  /report-defines} : Create a new reportDefine.
     *
     * @param reportDefineDTO the reportDefineDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new reportDefineDTO, or with status {@code 400 (Bad Request)} if the reportDefine already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ReportDefineDTO> createReportDefine(@RequestBody ReportDefineDTO reportDefineDTO) throws URISyntaxException {
        LOG.debug("REST request to save ReportDefine : {}", reportDefineDTO);
        if (reportDefineDTO.getId() != null) {
            throw new BadRequestAlertException("A new reportDefine cannot already have an ID", ENTITY_NAME, "idexists");
        }
        reportDefineDTO = reportDefineService.save(reportDefineDTO);
        return ResponseEntity.created(new URI("/api/report-defines/" + reportDefineDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, reportDefineDTO.getId().toString()))
            .body(reportDefineDTO);
    }

    /**
     * {@code PUT  /report-defines/:id} : Updates an existing reportDefine.
     *
     * @param id the id of the reportDefineDTO to save.
     * @param reportDefineDTO the reportDefineDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated reportDefineDTO,
     * or with status {@code 400 (Bad Request)} if the reportDefineDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the reportDefineDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ReportDefineDTO> updateReportDefine(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ReportDefineDTO reportDefineDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ReportDefine : {}, {}", id, reportDefineDTO);
        if (reportDefineDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, reportDefineDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!reportDefineRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        reportDefineDTO = reportDefineService.update(reportDefineDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, reportDefineDTO.getId().toString()))
            .body(reportDefineDTO);
    }

    /**
     * {@code PATCH  /report-defines/:id} : Partial updates given fields of an existing reportDefine, field will ignore if it is null
     *
     * @param id the id of the reportDefineDTO to save.
     * @param reportDefineDTO the reportDefineDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated reportDefineDTO,
     * or with status {@code 400 (Bad Request)} if the reportDefineDTO is not valid,
     * or with status {@code 404 (Not Found)} if the reportDefineDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the reportDefineDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ReportDefineDTO> partialUpdateReportDefine(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ReportDefineDTO reportDefineDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ReportDefine : {}, {}", id, reportDefineDTO);
        if (reportDefineDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, reportDefineDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!reportDefineRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ReportDefineDTO> result = reportDefineService.partialUpdate(reportDefineDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, reportDefineDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /report-defines} : get all the Report Defines.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Report Defines in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ReportDefineDTO>> getAllReportDefines(
        ReportDefineCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get ReportDefines by criteria: {}", criteria);

        Page<ReportDefineDTO> page = reportDefineQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /report-defines/count} : count all the reportDefines.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countReportDefines(ReportDefineCriteria criteria) {
        LOG.debug("REST request to count ReportDefines by criteria: {}", criteria);
        return ResponseEntity.ok().body(reportDefineQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /report-defines/:id} : get the "id" reportDefine.
     *
     * @param id the id of the reportDefineDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the reportDefineDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ReportDefineDTO> getReportDefine(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ReportDefine : {}", id);
        Optional<ReportDefineDTO> reportDefineDTO = reportDefineService.findOne(id);
        return ResponseUtil.wrapOrNotFound(reportDefineDTO);
    }

    /**
     * {@code DELETE  /report-defines/:id} : delete the "id" reportDefine.
     *
     * @param id the id of the reportDefineDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReportDefine(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ReportDefine : {}", id);
        reportDefineService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
