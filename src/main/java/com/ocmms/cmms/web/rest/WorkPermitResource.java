package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.WorkPermitRepository;
import com.ocmms.cmms.service.WorkPermitService;
import com.ocmms.cmms.service.dto.WorkPermitDTO;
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
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.ocmms.cmms.domain.WorkPermit}.
 */
@RestController
@RequestMapping("/api/work-permits")
public class WorkPermitResource {

    private static final Logger LOG = LoggerFactory.getLogger(WorkPermitResource.class);

    private static final String ENTITY_NAME = "workPermit";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final WorkPermitService workPermitService;

    private final WorkPermitRepository workPermitRepository;

    public WorkPermitResource(WorkPermitService workPermitService, WorkPermitRepository workPermitRepository) {
        this.workPermitService = workPermitService;
        this.workPermitRepository = workPermitRepository;
    }

    /**
     * {@code POST  /work-permits} : Create a new workPermit.
     *
     * @param workPermitDTO the workPermitDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new workPermitDTO, or with status {@code 400 (Bad Request)} if the workPermit already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<WorkPermitDTO> createWorkPermit(@Valid @RequestBody WorkPermitDTO workPermitDTO) throws URISyntaxException {
        LOG.debug("REST request to save WorkPermit : {}", workPermitDTO);
        if (workPermitDTO.getId() != null) {
            throw new BadRequestAlertException("A new workPermit cannot already have an ID", ENTITY_NAME, "idexists");
        }
        workPermitDTO = workPermitService.save(workPermitDTO);
        return ResponseEntity.created(new URI("/api/work-permits/" + workPermitDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, workPermitDTO.getId().toString()))
            .body(workPermitDTO);
    }

    /**
     * {@code PUT  /work-permits/:id} : Updates an existing workPermit.
     *
     * @param id the id of the workPermitDTO to save.
     * @param workPermitDTO the workPermitDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated workPermitDTO,
     * or with status {@code 400 (Bad Request)} if the workPermitDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the workPermitDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<WorkPermitDTO> updateWorkPermit(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody WorkPermitDTO workPermitDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update WorkPermit : {}, {}", id, workPermitDTO);
        if (workPermitDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, workPermitDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!workPermitRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        workPermitDTO = workPermitService.update(workPermitDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, workPermitDTO.getId().toString()))
            .body(workPermitDTO);
    }

    /**
     * {@code PATCH  /work-permits/:id} : Partial updates given fields of an existing workPermit, field will ignore if it is null
     *
     * @param id the id of the workPermitDTO to save.
     * @param workPermitDTO the workPermitDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated workPermitDTO,
     * or with status {@code 400 (Bad Request)} if the workPermitDTO is not valid,
     * or with status {@code 404 (Not Found)} if the workPermitDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the workPermitDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<WorkPermitDTO> partialUpdateWorkPermit(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody WorkPermitDTO workPermitDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update WorkPermit : {}, {}", id, workPermitDTO);
        if (workPermitDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, workPermitDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!workPermitRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<WorkPermitDTO> result = workPermitService.partialUpdate(workPermitDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, workPermitDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /work-permits} : get all the Work Permits.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @param filter the filter of the request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Work Permits in body.
     */
    @GetMapping("")
    public ResponseEntity<List<WorkPermitDTO>> getAllWorkPermits(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "filter", required = false) String filter,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        if ("hotworkpermit-is-null".equals(filter)) {
            LOG.debug("REST request to get all WorkPermits where hotWorkPermit is null");
            return new ResponseEntity<>(workPermitService.findAllWhereHotWorkPermitIsNull(), HttpStatus.OK);
        }

        if ("confinedspacepermit-is-null".equals(filter)) {
            LOG.debug("REST request to get all WorkPermits where confinedSpacePermit is null");
            return new ResponseEntity<>(workPermitService.findAllWhereConfinedSpacePermitIsNull(), HttpStatus.OK);
        }

        if ("workatheightpermit-is-null".equals(filter)) {
            LOG.debug("REST request to get all WorkPermits where workAtHeightPermit is null");
            return new ResponseEntity<>(workPermitService.findAllWhereWorkAtHeightPermitIsNull(), HttpStatus.OK);
        }

        if ("electricalworkpermit-is-null".equals(filter)) {
            LOG.debug("REST request to get all WorkPermits where electricalWorkPermit is null");
            return new ResponseEntity<>(workPermitService.findAllWhereElectricalWorkPermitIsNull(), HttpStatus.OK);
        }

        if ("excavationpermit-is-null".equals(filter)) {
            LOG.debug("REST request to get all WorkPermits where excavationPermit is null");
            return new ResponseEntity<>(workPermitService.findAllWhereExcavationPermitIsNull(), HttpStatus.OK);
        }

        if ("lowtemperatureworkpermit-is-null".equals(filter)) {
            LOG.debug("REST request to get all WorkPermits where lowTemperatureWorkPermit is null");
            return new ResponseEntity<>(workPermitService.findAllWhereLowTemperatureWorkPermitIsNull(), HttpStatus.OK);
        }

        if ("radiationworkpermit-is-null".equals(filter)) {
            LOG.debug("REST request to get all WorkPermits where radiationWorkPermit is null");
            return new ResponseEntity<>(workPermitService.findAllWhereRadiationWorkPermitIsNull(), HttpStatus.OK);
        }

        if ("liftingworkpermit-is-null".equals(filter)) {
            LOG.debug("REST request to get all WorkPermits where liftingWorkPermit is null");
            return new ResponseEntity<>(workPermitService.findAllWhereLiftingWorkPermitIsNull(), HttpStatus.OK);
        }
        LOG.debug("REST request to get a page of WorkPermits");
        Page<WorkPermitDTO> page;
        if (eagerload) {
            page = workPermitService.findAllWithEagerRelationships(pageable);
        } else {
            page = workPermitService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /work-permits/:id} : get the "id" workPermit.
     *
     * @param id the id of the workPermitDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the workPermitDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<WorkPermitDTO> getWorkPermit(@PathVariable("id") Long id) {
        LOG.debug("REST request to get WorkPermit : {}", id);
        Optional<WorkPermitDTO> workPermitDTO = workPermitService.findOne(id);
        return ResponseUtil.wrapOrNotFound(workPermitDTO);
    }

    /**
     * {@code DELETE  /work-permits/:id} : delete the "id" workPermit.
     *
     * @param id the id of the workPermitDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkPermit(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete WorkPermit : {}", id);
        workPermitService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
