package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.ShiftAssignmentRepository;
import com.ocmms.cmms.service.ShiftAssignmentQueryService;
import com.ocmms.cmms.service.ShiftAssignmentService;
import com.ocmms.cmms.service.criteria.ShiftAssignmentCriteria;
import com.ocmms.cmms.service.dto.ShiftAssignmentDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.ShiftAssignment}.
 */
@RestController
@RequestMapping("/api/shift-assignments")
public class ShiftAssignmentResource {

    private static final Logger LOG = LoggerFactory.getLogger(ShiftAssignmentResource.class);

    private static final String ENTITY_NAME = "shiftAssignment";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final ShiftAssignmentService shiftAssignmentService;

    private final ShiftAssignmentRepository shiftAssignmentRepository;

    private final ShiftAssignmentQueryService shiftAssignmentQueryService;

    public ShiftAssignmentResource(
        ShiftAssignmentService shiftAssignmentService,
        ShiftAssignmentRepository shiftAssignmentRepository,
        ShiftAssignmentQueryService shiftAssignmentQueryService
    ) {
        this.shiftAssignmentService = shiftAssignmentService;
        this.shiftAssignmentRepository = shiftAssignmentRepository;
        this.shiftAssignmentQueryService = shiftAssignmentQueryService;
    }

    /**
     * {@code POST  /shift-assignments} : Create a new shiftAssignment.
     *
     * @param shiftAssignmentDTO the shiftAssignmentDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new shiftAssignmentDTO, or with status {@code 400 (Bad Request)} if the shiftAssignment already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ShiftAssignmentDTO> createShiftAssignment(@Valid @RequestBody ShiftAssignmentDTO shiftAssignmentDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save ShiftAssignment : {}", shiftAssignmentDTO);
        if (shiftAssignmentDTO.getId() != null) {
            throw new BadRequestAlertException("A new shiftAssignment cannot already have an ID", ENTITY_NAME, "idexists");
        }
        shiftAssignmentDTO = shiftAssignmentService.save(shiftAssignmentDTO);
        return ResponseEntity.created(new URI("/api/shift-assignments/" + shiftAssignmentDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, shiftAssignmentDTO.getId().toString()))
            .body(shiftAssignmentDTO);
    }

    /**
     * {@code PUT  /shift-assignments/:id} : Updates an existing shiftAssignment.
     *
     * @param id the id of the shiftAssignmentDTO to save.
     * @param shiftAssignmentDTO the shiftAssignmentDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated shiftAssignmentDTO,
     * or with status {@code 400 (Bad Request)} if the shiftAssignmentDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the shiftAssignmentDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ShiftAssignmentDTO> updateShiftAssignment(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ShiftAssignmentDTO shiftAssignmentDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ShiftAssignment : {}, {}", id, shiftAssignmentDTO);
        if (shiftAssignmentDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, shiftAssignmentDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!shiftAssignmentRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        shiftAssignmentDTO = shiftAssignmentService.update(shiftAssignmentDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, shiftAssignmentDTO.getId().toString()))
            .body(shiftAssignmentDTO);
    }

    /**
     * {@code PATCH  /shift-assignments/:id} : Partial updates given fields of an existing shiftAssignment, field will ignore if it is null
     *
     * @param id the id of the shiftAssignmentDTO to save.
     * @param shiftAssignmentDTO the shiftAssignmentDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated shiftAssignmentDTO,
     * or with status {@code 400 (Bad Request)} if the shiftAssignmentDTO is not valid,
     * or with status {@code 404 (Not Found)} if the shiftAssignmentDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the shiftAssignmentDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ShiftAssignmentDTO> partialUpdateShiftAssignment(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ShiftAssignmentDTO shiftAssignmentDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ShiftAssignment : {}, {}", id, shiftAssignmentDTO);
        if (shiftAssignmentDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, shiftAssignmentDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!shiftAssignmentRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ShiftAssignmentDTO> result = shiftAssignmentService.partialUpdate(shiftAssignmentDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, shiftAssignmentDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /shift-assignments} : get all the Shift Assignments.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Shift Assignments in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ShiftAssignmentDTO>> getAllShiftAssignments(
        ShiftAssignmentCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get ShiftAssignments by criteria: {}", criteria);

        Page<ShiftAssignmentDTO> page = shiftAssignmentQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /shift-assignments/count} : count all the shiftAssignments.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countShiftAssignments(ShiftAssignmentCriteria criteria) {
        LOG.debug("REST request to count ShiftAssignments by criteria: {}", criteria);
        return ResponseEntity.ok().body(shiftAssignmentQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /shift-assignments/:id} : get the "id" shiftAssignment.
     *
     * @param id the id of the shiftAssignmentDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the shiftAssignmentDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ShiftAssignmentDTO> getShiftAssignment(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ShiftAssignment : {}", id);
        Optional<ShiftAssignmentDTO> shiftAssignmentDTO = shiftAssignmentService.findOne(id);
        return ResponseUtil.wrapOrNotFound(shiftAssignmentDTO);
    }

    /**
     * {@code DELETE  /shift-assignments/:id} : delete the "id" shiftAssignment.
     *
     * @param id the id of the shiftAssignmentDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShiftAssignment(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ShiftAssignment : {}", id);
        shiftAssignmentService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
