package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.WorkPermitPpeRepository;
import com.ocmms.cmms.service.WorkPermitPpeQueryService;
import com.ocmms.cmms.service.WorkPermitPpeService;
import com.ocmms.cmms.service.criteria.WorkPermitPpeCriteria;
import com.ocmms.cmms.service.dto.WorkPermitPpeDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.WorkPermitPpe}.
 */
@RestController
@RequestMapping("/api/work-permit-ppes")
public class WorkPermitPpeResource {

    private static final Logger LOG = LoggerFactory.getLogger(WorkPermitPpeResource.class);

    private static final String ENTITY_NAME = "workPermitPpe";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final WorkPermitPpeService workPermitPpeService;

    private final WorkPermitPpeRepository workPermitPpeRepository;

    private final WorkPermitPpeQueryService workPermitPpeQueryService;

    public WorkPermitPpeResource(
        WorkPermitPpeService workPermitPpeService,
        WorkPermitPpeRepository workPermitPpeRepository,
        WorkPermitPpeQueryService workPermitPpeQueryService
    ) {
        this.workPermitPpeService = workPermitPpeService;
        this.workPermitPpeRepository = workPermitPpeRepository;
        this.workPermitPpeQueryService = workPermitPpeQueryService;
    }

    /**
     * {@code POST  /work-permit-ppes} : Create a new workPermitPpe.
     *
     * @param workPermitPpeDTO the workPermitPpeDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new workPermitPpeDTO, or with status {@code 400 (Bad Request)} if the workPermitPpe already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<WorkPermitPpeDTO> createWorkPermitPpe(@Valid @RequestBody WorkPermitPpeDTO workPermitPpeDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save WorkPermitPpe : {}", workPermitPpeDTO);
        if (workPermitPpeDTO.getId() != null) {
            throw new BadRequestAlertException("A new workPermitPpe cannot already have an ID", ENTITY_NAME, "idexists");
        }
        workPermitPpeDTO = workPermitPpeService.save(workPermitPpeDTO);
        return ResponseEntity.created(new URI("/api/work-permit-ppes/" + workPermitPpeDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, workPermitPpeDTO.getId().toString()))
            .body(workPermitPpeDTO);
    }

    /**
     * {@code PUT  /work-permit-ppes/:id} : Updates an existing workPermitPpe.
     *
     * @param id the id of the workPermitPpeDTO to save.
     * @param workPermitPpeDTO the workPermitPpeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated workPermitPpeDTO,
     * or with status {@code 400 (Bad Request)} if the workPermitPpeDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the workPermitPpeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<WorkPermitPpeDTO> updateWorkPermitPpe(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody WorkPermitPpeDTO workPermitPpeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update WorkPermitPpe : {}, {}", id, workPermitPpeDTO);
        if (workPermitPpeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, workPermitPpeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!workPermitPpeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        workPermitPpeDTO = workPermitPpeService.update(workPermitPpeDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, workPermitPpeDTO.getId().toString()))
            .body(workPermitPpeDTO);
    }

    /**
     * {@code PATCH  /work-permit-ppes/:id} : Partial updates given fields of an existing workPermitPpe, field will ignore if it is null
     *
     * @param id the id of the workPermitPpeDTO to save.
     * @param workPermitPpeDTO the workPermitPpeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated workPermitPpeDTO,
     * or with status {@code 400 (Bad Request)} if the workPermitPpeDTO is not valid,
     * or with status {@code 404 (Not Found)} if the workPermitPpeDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the workPermitPpeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<WorkPermitPpeDTO> partialUpdateWorkPermitPpe(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody WorkPermitPpeDTO workPermitPpeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update WorkPermitPpe : {}, {}", id, workPermitPpeDTO);
        if (workPermitPpeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, workPermitPpeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!workPermitPpeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<WorkPermitPpeDTO> result = workPermitPpeService.partialUpdate(workPermitPpeDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, workPermitPpeDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /work-permit-ppes} : get all the Work Permit Ppes.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Work Permit Ppes in body.
     */
    @GetMapping("")
    public ResponseEntity<List<WorkPermitPpeDTO>> getAllWorkPermitPpes(
        WorkPermitPpeCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get WorkPermitPpes by criteria: {}", criteria);

        Page<WorkPermitPpeDTO> page = workPermitPpeQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /work-permit-ppes/count} : count all the workPermitPpes.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countWorkPermitPpes(WorkPermitPpeCriteria criteria) {
        LOG.debug("REST request to count WorkPermitPpes by criteria: {}", criteria);
        return ResponseEntity.ok().body(workPermitPpeQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /work-permit-ppes/:id} : get the "id" workPermitPpe.
     *
     * @param id the id of the workPermitPpeDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the workPermitPpeDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<WorkPermitPpeDTO> getWorkPermitPpe(@PathVariable("id") Long id) {
        LOG.debug("REST request to get WorkPermitPpe : {}", id);
        Optional<WorkPermitPpeDTO> workPermitPpeDTO = workPermitPpeService.findOne(id);
        return ResponseUtil.wrapOrNotFound(workPermitPpeDTO);
    }

    /**
     * {@code DELETE  /work-permit-ppes/:id} : delete the "id" workPermitPpe.
     *
     * @param id the id of the workPermitPpeDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkPermitPpe(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete WorkPermitPpe : {}", id);
        workPermitPpeService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
