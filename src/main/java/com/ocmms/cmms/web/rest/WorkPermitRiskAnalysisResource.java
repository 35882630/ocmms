package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.WorkPermitRiskAnalysisRepository;
import com.ocmms.cmms.service.WorkPermitRiskAnalysisQueryService;
import com.ocmms.cmms.service.WorkPermitRiskAnalysisService;
import com.ocmms.cmms.service.criteria.WorkPermitRiskAnalysisCriteria;
import com.ocmms.cmms.service.dto.WorkPermitRiskAnalysisDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.WorkPermitRiskAnalysis}.
 */
@RestController
@RequestMapping("/api/work-permit-risk-analyses")
public class WorkPermitRiskAnalysisResource {

    private static final Logger LOG = LoggerFactory.getLogger(WorkPermitRiskAnalysisResource.class);

    private static final String ENTITY_NAME = "workPermitRiskAnalysis";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final WorkPermitRiskAnalysisService workPermitRiskAnalysisService;

    private final WorkPermitRiskAnalysisRepository workPermitRiskAnalysisRepository;

    private final WorkPermitRiskAnalysisQueryService workPermitRiskAnalysisQueryService;

    public WorkPermitRiskAnalysisResource(
        WorkPermitRiskAnalysisService workPermitRiskAnalysisService,
        WorkPermitRiskAnalysisRepository workPermitRiskAnalysisRepository,
        WorkPermitRiskAnalysisQueryService workPermitRiskAnalysisQueryService
    ) {
        this.workPermitRiskAnalysisService = workPermitRiskAnalysisService;
        this.workPermitRiskAnalysisRepository = workPermitRiskAnalysisRepository;
        this.workPermitRiskAnalysisQueryService = workPermitRiskAnalysisQueryService;
    }

    /**
     * {@code POST  /work-permit-risk-analyses} : Create a new workPermitRiskAnalysis.
     *
     * @param workPermitRiskAnalysisDTO the workPermitRiskAnalysisDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new workPermitRiskAnalysisDTO, or with status {@code 400 (Bad Request)} if the workPermitRiskAnalysis already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<WorkPermitRiskAnalysisDTO> createWorkPermitRiskAnalysis(
        @Valid @RequestBody WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save WorkPermitRiskAnalysis : {}", workPermitRiskAnalysisDTO);
        if (workPermitRiskAnalysisDTO.getId() != null) {
            throw new BadRequestAlertException("A new workPermitRiskAnalysis cannot already have an ID", ENTITY_NAME, "idexists");
        }
        workPermitRiskAnalysisDTO = workPermitRiskAnalysisService.save(workPermitRiskAnalysisDTO);
        return ResponseEntity.created(new URI("/api/work-permit-risk-analyses/" + workPermitRiskAnalysisDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, workPermitRiskAnalysisDTO.getId().toString()))
            .body(workPermitRiskAnalysisDTO);
    }

    /**
     * {@code PUT  /work-permit-risk-analyses/:id} : Updates an existing workPermitRiskAnalysis.
     *
     * @param id the id of the workPermitRiskAnalysisDTO to save.
     * @param workPermitRiskAnalysisDTO the workPermitRiskAnalysisDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated workPermitRiskAnalysisDTO,
     * or with status {@code 400 (Bad Request)} if the workPermitRiskAnalysisDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the workPermitRiskAnalysisDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<WorkPermitRiskAnalysisDTO> updateWorkPermitRiskAnalysis(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update WorkPermitRiskAnalysis : {}, {}", id, workPermitRiskAnalysisDTO);
        if (workPermitRiskAnalysisDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, workPermitRiskAnalysisDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!workPermitRiskAnalysisRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        workPermitRiskAnalysisDTO = workPermitRiskAnalysisService.update(workPermitRiskAnalysisDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, workPermitRiskAnalysisDTO.getId().toString()))
            .body(workPermitRiskAnalysisDTO);
    }

    /**
     * {@code PATCH  /work-permit-risk-analyses/:id} : Partial updates given fields of an existing workPermitRiskAnalysis, field will ignore if it is null
     *
     * @param id the id of the workPermitRiskAnalysisDTO to save.
     * @param workPermitRiskAnalysisDTO the workPermitRiskAnalysisDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated workPermitRiskAnalysisDTO,
     * or with status {@code 400 (Bad Request)} if the workPermitRiskAnalysisDTO is not valid,
     * or with status {@code 404 (Not Found)} if the workPermitRiskAnalysisDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the workPermitRiskAnalysisDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<WorkPermitRiskAnalysisDTO> partialUpdateWorkPermitRiskAnalysis(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update WorkPermitRiskAnalysis : {}, {}", id, workPermitRiskAnalysisDTO);
        if (workPermitRiskAnalysisDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, workPermitRiskAnalysisDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!workPermitRiskAnalysisRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<WorkPermitRiskAnalysisDTO> result = workPermitRiskAnalysisService.partialUpdate(workPermitRiskAnalysisDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, workPermitRiskAnalysisDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /work-permit-risk-analyses} : get all the Work Permit Risk Analyses.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Work Permit Risk Analyses in body.
     */
    @GetMapping("")
    public ResponseEntity<List<WorkPermitRiskAnalysisDTO>> getAllWorkPermitRiskAnalyses(
        WorkPermitRiskAnalysisCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get WorkPermitRiskAnalyses by criteria: {}", criteria);

        Page<WorkPermitRiskAnalysisDTO> page = workPermitRiskAnalysisQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /work-permit-risk-analyses/count} : count all the workPermitRiskAnalyses.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countWorkPermitRiskAnalyses(WorkPermitRiskAnalysisCriteria criteria) {
        LOG.debug("REST request to count WorkPermitRiskAnalyses by criteria: {}", criteria);
        return ResponseEntity.ok().body(workPermitRiskAnalysisQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /work-permit-risk-analyses/:id} : get the "id" workPermitRiskAnalysis.
     *
     * @param id the id of the workPermitRiskAnalysisDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the workPermitRiskAnalysisDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<WorkPermitRiskAnalysisDTO> getWorkPermitRiskAnalysis(@PathVariable("id") Long id) {
        LOG.debug("REST request to get WorkPermitRiskAnalysis : {}", id);
        Optional<WorkPermitRiskAnalysisDTO> workPermitRiskAnalysisDTO = workPermitRiskAnalysisService.findOne(id);
        return ResponseUtil.wrapOrNotFound(workPermitRiskAnalysisDTO);
    }

    /**
     * {@code DELETE  /work-permit-risk-analyses/:id} : delete the "id" workPermitRiskAnalysis.
     *
     * @param id the id of the workPermitRiskAnalysisDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkPermitRiskAnalysis(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete WorkPermitRiskAnalysis : {}", id);
        workPermitRiskAnalysisService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
