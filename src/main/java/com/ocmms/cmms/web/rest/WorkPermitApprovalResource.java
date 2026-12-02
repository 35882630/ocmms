package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.WorkPermitApprovalRepository;
import com.ocmms.cmms.service.WorkPermitApprovalService;
import com.ocmms.cmms.service.dto.WorkPermitApprovalDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.WorkPermitApproval}.
 */
@RestController
@RequestMapping("/api/work-permit-approvals")
public class WorkPermitApprovalResource {

    private static final Logger LOG = LoggerFactory.getLogger(WorkPermitApprovalResource.class);

    private static final String ENTITY_NAME = "workPermitApproval";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final WorkPermitApprovalService workPermitApprovalService;

    private final WorkPermitApprovalRepository workPermitApprovalRepository;

    public WorkPermitApprovalResource(
        WorkPermitApprovalService workPermitApprovalService,
        WorkPermitApprovalRepository workPermitApprovalRepository
    ) {
        this.workPermitApprovalService = workPermitApprovalService;
        this.workPermitApprovalRepository = workPermitApprovalRepository;
    }

    /**
     * {@code POST  /work-permit-approvals} : Create a new workPermitApproval.
     *
     * @param workPermitApprovalDTO the workPermitApprovalDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new workPermitApprovalDTO, or with status {@code 400 (Bad Request)} if the workPermitApproval already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<WorkPermitApprovalDTO> createWorkPermitApproval(@Valid @RequestBody WorkPermitApprovalDTO workPermitApprovalDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save WorkPermitApproval : {}", workPermitApprovalDTO);
        if (workPermitApprovalDTO.getId() != null) {
            throw new BadRequestAlertException("A new workPermitApproval cannot already have an ID", ENTITY_NAME, "idexists");
        }
        workPermitApprovalDTO = workPermitApprovalService.save(workPermitApprovalDTO);
        return ResponseEntity.created(new URI("/api/work-permit-approvals/" + workPermitApprovalDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, workPermitApprovalDTO.getId().toString()))
            .body(workPermitApprovalDTO);
    }

    /**
     * {@code PUT  /work-permit-approvals/:id} : Updates an existing workPermitApproval.
     *
     * @param id the id of the workPermitApprovalDTO to save.
     * @param workPermitApprovalDTO the workPermitApprovalDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated workPermitApprovalDTO,
     * or with status {@code 400 (Bad Request)} if the workPermitApprovalDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the workPermitApprovalDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<WorkPermitApprovalDTO> updateWorkPermitApproval(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody WorkPermitApprovalDTO workPermitApprovalDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update WorkPermitApproval : {}, {}", id, workPermitApprovalDTO);
        if (workPermitApprovalDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, workPermitApprovalDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!workPermitApprovalRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        workPermitApprovalDTO = workPermitApprovalService.update(workPermitApprovalDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, workPermitApprovalDTO.getId().toString()))
            .body(workPermitApprovalDTO);
    }

    /**
     * {@code PATCH  /work-permit-approvals/:id} : Partial updates given fields of an existing workPermitApproval, field will ignore if it is null
     *
     * @param id the id of the workPermitApprovalDTO to save.
     * @param workPermitApprovalDTO the workPermitApprovalDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated workPermitApprovalDTO,
     * or with status {@code 400 (Bad Request)} if the workPermitApprovalDTO is not valid,
     * or with status {@code 404 (Not Found)} if the workPermitApprovalDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the workPermitApprovalDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<WorkPermitApprovalDTO> partialUpdateWorkPermitApproval(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody WorkPermitApprovalDTO workPermitApprovalDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update WorkPermitApproval : {}, {}", id, workPermitApprovalDTO);
        if (workPermitApprovalDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, workPermitApprovalDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!workPermitApprovalRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<WorkPermitApprovalDTO> result = workPermitApprovalService.partialUpdate(workPermitApprovalDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, workPermitApprovalDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /work-permit-approvals} : get all the Work Permit Approvals.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Work Permit Approvals in body.
     */
    @GetMapping("")
    public ResponseEntity<List<WorkPermitApprovalDTO>> getAllWorkPermitApprovals(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get a page of WorkPermitApprovals");
        Page<WorkPermitApprovalDTO> page;
        if (eagerload) {
            page = workPermitApprovalService.findAllWithEagerRelationships(pageable);
        } else {
            page = workPermitApprovalService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /work-permit-approvals/:id} : get the "id" workPermitApproval.
     *
     * @param id the id of the workPermitApprovalDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the workPermitApprovalDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<WorkPermitApprovalDTO> getWorkPermitApproval(@PathVariable("id") Long id) {
        LOG.debug("REST request to get WorkPermitApproval : {}", id);
        Optional<WorkPermitApprovalDTO> workPermitApprovalDTO = workPermitApprovalService.findOne(id);
        return ResponseUtil.wrapOrNotFound(workPermitApprovalDTO);
    }

    /**
     * {@code DELETE  /work-permit-approvals/:id} : delete the "id" workPermitApproval.
     *
     * @param id the id of the workPermitApprovalDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkPermitApproval(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete WorkPermitApproval : {}", id);
        workPermitApprovalService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
