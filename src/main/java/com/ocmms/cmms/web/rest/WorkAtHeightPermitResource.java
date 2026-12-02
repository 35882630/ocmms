package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.WorkAtHeightPermitRepository;
import com.ocmms.cmms.service.WorkAtHeightPermitService;
import com.ocmms.cmms.service.dto.WorkAtHeightPermitDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.WorkAtHeightPermit}.
 */
@RestController
@RequestMapping("/api/work-at-height-permits")
public class WorkAtHeightPermitResource {

    private static final Logger LOG = LoggerFactory.getLogger(WorkAtHeightPermitResource.class);

    private static final String ENTITY_NAME = "workAtHeightPermit";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final WorkAtHeightPermitService workAtHeightPermitService;

    private final WorkAtHeightPermitRepository workAtHeightPermitRepository;

    public WorkAtHeightPermitResource(
        WorkAtHeightPermitService workAtHeightPermitService,
        WorkAtHeightPermitRepository workAtHeightPermitRepository
    ) {
        this.workAtHeightPermitService = workAtHeightPermitService;
        this.workAtHeightPermitRepository = workAtHeightPermitRepository;
    }

    /**
     * {@code POST  /work-at-height-permits} : Create a new workAtHeightPermit.
     *
     * @param workAtHeightPermitDTO the workAtHeightPermitDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new workAtHeightPermitDTO, or with status {@code 400 (Bad Request)} if the workAtHeightPermit already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<WorkAtHeightPermitDTO> createWorkAtHeightPermit(@Valid @RequestBody WorkAtHeightPermitDTO workAtHeightPermitDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save WorkAtHeightPermit : {}", workAtHeightPermitDTO);
        if (workAtHeightPermitDTO.getId() != null) {
            throw new BadRequestAlertException("A new workAtHeightPermit cannot already have an ID", ENTITY_NAME, "idexists");
        }
        workAtHeightPermitDTO = workAtHeightPermitService.save(workAtHeightPermitDTO);
        return ResponseEntity.created(new URI("/api/work-at-height-permits/" + workAtHeightPermitDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, workAtHeightPermitDTO.getId().toString()))
            .body(workAtHeightPermitDTO);
    }

    /**
     * {@code PUT  /work-at-height-permits/:id} : Updates an existing workAtHeightPermit.
     *
     * @param id the id of the workAtHeightPermitDTO to save.
     * @param workAtHeightPermitDTO the workAtHeightPermitDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated workAtHeightPermitDTO,
     * or with status {@code 400 (Bad Request)} if the workAtHeightPermitDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the workAtHeightPermitDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<WorkAtHeightPermitDTO> updateWorkAtHeightPermit(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody WorkAtHeightPermitDTO workAtHeightPermitDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update WorkAtHeightPermit : {}, {}", id, workAtHeightPermitDTO);
        if (workAtHeightPermitDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, workAtHeightPermitDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!workAtHeightPermitRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        workAtHeightPermitDTO = workAtHeightPermitService.update(workAtHeightPermitDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, workAtHeightPermitDTO.getId().toString()))
            .body(workAtHeightPermitDTO);
    }

    /**
     * {@code PATCH  /work-at-height-permits/:id} : Partial updates given fields of an existing workAtHeightPermit, field will ignore if it is null
     *
     * @param id the id of the workAtHeightPermitDTO to save.
     * @param workAtHeightPermitDTO the workAtHeightPermitDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated workAtHeightPermitDTO,
     * or with status {@code 400 (Bad Request)} if the workAtHeightPermitDTO is not valid,
     * or with status {@code 404 (Not Found)} if the workAtHeightPermitDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the workAtHeightPermitDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<WorkAtHeightPermitDTO> partialUpdateWorkAtHeightPermit(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody WorkAtHeightPermitDTO workAtHeightPermitDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update WorkAtHeightPermit : {}, {}", id, workAtHeightPermitDTO);
        if (workAtHeightPermitDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, workAtHeightPermitDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!workAtHeightPermitRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<WorkAtHeightPermitDTO> result = workAtHeightPermitService.partialUpdate(workAtHeightPermitDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, workAtHeightPermitDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /work-at-height-permits} : get all the Work At Height Permits.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Work At Height Permits in body.
     */
    @GetMapping("")
    public ResponseEntity<List<WorkAtHeightPermitDTO>> getAllWorkAtHeightPermits(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get a page of WorkAtHeightPermits");
        Page<WorkAtHeightPermitDTO> page;
        if (eagerload) {
            page = workAtHeightPermitService.findAllWithEagerRelationships(pageable);
        } else {
            page = workAtHeightPermitService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /work-at-height-permits/:id} : get the "id" workAtHeightPermit.
     *
     * @param id the id of the workAtHeightPermitDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the workAtHeightPermitDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<WorkAtHeightPermitDTO> getWorkAtHeightPermit(@PathVariable("id") Long id) {
        LOG.debug("REST request to get WorkAtHeightPermit : {}", id);
        Optional<WorkAtHeightPermitDTO> workAtHeightPermitDTO = workAtHeightPermitService.findOne(id);
        return ResponseUtil.wrapOrNotFound(workAtHeightPermitDTO);
    }

    /**
     * {@code DELETE  /work-at-height-permits/:id} : delete the "id" workAtHeightPermit.
     *
     * @param id the id of the workAtHeightPermitDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkAtHeightPermit(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete WorkAtHeightPermit : {}", id);
        workAtHeightPermitService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
