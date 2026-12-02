package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.WorkShiftRepository;
import com.ocmms.cmms.service.WorkShiftQueryService;
import com.ocmms.cmms.service.WorkShiftService;
import com.ocmms.cmms.service.criteria.WorkShiftCriteria;
import com.ocmms.cmms.service.dto.WorkShiftDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.WorkShift}.
 */
@RestController
@RequestMapping("/api/work-shifts")
public class WorkShiftResource {

    private static final Logger LOG = LoggerFactory.getLogger(WorkShiftResource.class);

    private static final String ENTITY_NAME = "workShift";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final WorkShiftService workShiftService;

    private final WorkShiftRepository workShiftRepository;

    private final WorkShiftQueryService workShiftQueryService;

    public WorkShiftResource(
        WorkShiftService workShiftService,
        WorkShiftRepository workShiftRepository,
        WorkShiftQueryService workShiftQueryService
    ) {
        this.workShiftService = workShiftService;
        this.workShiftRepository = workShiftRepository;
        this.workShiftQueryService = workShiftQueryService;
    }

    /**
     * {@code POST  /work-shifts} : Create a new workShift.
     *
     * @param workShiftDTO the workShiftDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new workShiftDTO, or with status {@code 400 (Bad Request)} if the workShift already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<WorkShiftDTO> createWorkShift(@Valid @RequestBody WorkShiftDTO workShiftDTO) throws URISyntaxException {
        LOG.debug("REST request to save WorkShift : {}", workShiftDTO);
        if (workShiftDTO.getId() != null) {
            throw new BadRequestAlertException("A new workShift cannot already have an ID", ENTITY_NAME, "idexists");
        }
        workShiftDTO = workShiftService.save(workShiftDTO);
        return ResponseEntity.created(new URI("/api/work-shifts/" + workShiftDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, workShiftDTO.getId().toString()))
            .body(workShiftDTO);
    }

    /**
     * {@code PUT  /work-shifts/:id} : Updates an existing workShift.
     *
     * @param id the id of the workShiftDTO to save.
     * @param workShiftDTO the workShiftDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated workShiftDTO,
     * or with status {@code 400 (Bad Request)} if the workShiftDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the workShiftDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<WorkShiftDTO> updateWorkShift(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody WorkShiftDTO workShiftDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update WorkShift : {}, {}", id, workShiftDTO);
        if (workShiftDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, workShiftDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!workShiftRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        workShiftDTO = workShiftService.update(workShiftDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, workShiftDTO.getId().toString()))
            .body(workShiftDTO);
    }

    /**
     * {@code PATCH  /work-shifts/:id} : Partial updates given fields of an existing workShift, field will ignore if it is null
     *
     * @param id the id of the workShiftDTO to save.
     * @param workShiftDTO the workShiftDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated workShiftDTO,
     * or with status {@code 400 (Bad Request)} if the workShiftDTO is not valid,
     * or with status {@code 404 (Not Found)} if the workShiftDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the workShiftDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<WorkShiftDTO> partialUpdateWorkShift(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody WorkShiftDTO workShiftDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update WorkShift : {}, {}", id, workShiftDTO);
        if (workShiftDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, workShiftDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!workShiftRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<WorkShiftDTO> result = workShiftService.partialUpdate(workShiftDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, workShiftDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /work-shifts} : get all the Work Shifts.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Work Shifts in body.
     */
    @GetMapping("")
    public ResponseEntity<List<WorkShiftDTO>> getAllWorkShifts(
        WorkShiftCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get WorkShifts by criteria: {}", criteria);

        Page<WorkShiftDTO> page = workShiftQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /work-shifts/count} : count all the workShifts.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countWorkShifts(WorkShiftCriteria criteria) {
        LOG.debug("REST request to count WorkShifts by criteria: {}", criteria);
        return ResponseEntity.ok().body(workShiftQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /work-shifts/:id} : get the "id" workShift.
     *
     * @param id the id of the workShiftDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the workShiftDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<WorkShiftDTO> getWorkShift(@PathVariable("id") Long id) {
        LOG.debug("REST request to get WorkShift : {}", id);
        Optional<WorkShiftDTO> workShiftDTO = workShiftService.findOne(id);
        return ResponseUtil.wrapOrNotFound(workShiftDTO);
    }

    /**
     * {@code DELETE  /work-shifts/:id} : delete the "id" workShift.
     *
     * @param id the id of the workShiftDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkShift(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete WorkShift : {}", id);
        workShiftService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
