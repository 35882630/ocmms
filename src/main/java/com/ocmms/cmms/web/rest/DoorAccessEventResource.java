package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.DoorAccessEventRepository;
import com.ocmms.cmms.service.DoorAccessEventQueryService;
import com.ocmms.cmms.service.DoorAccessEventService;
import com.ocmms.cmms.service.criteria.DoorAccessEventCriteria;
import com.ocmms.cmms.service.dto.DoorAccessEventDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.DoorAccessEvent}.
 */
@RestController
@RequestMapping("/api/door-access-events")
public class DoorAccessEventResource {

    private static final Logger LOG = LoggerFactory.getLogger(DoorAccessEventResource.class);

    private static final String ENTITY_NAME = "doorAccessEvent";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final DoorAccessEventService doorAccessEventService;

    private final DoorAccessEventRepository doorAccessEventRepository;

    private final DoorAccessEventQueryService doorAccessEventQueryService;

    public DoorAccessEventResource(
        DoorAccessEventService doorAccessEventService,
        DoorAccessEventRepository doorAccessEventRepository,
        DoorAccessEventQueryService doorAccessEventQueryService
    ) {
        this.doorAccessEventService = doorAccessEventService;
        this.doorAccessEventRepository = doorAccessEventRepository;
        this.doorAccessEventQueryService = doorAccessEventQueryService;
    }

    /**
     * {@code POST  /door-access-events} : Create a new doorAccessEvent.
     *
     * @param doorAccessEventDTO the doorAccessEventDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new doorAccessEventDTO, or with status {@code 400 (Bad Request)} if the doorAccessEvent already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<DoorAccessEventDTO> createDoorAccessEvent(@RequestBody DoorAccessEventDTO doorAccessEventDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save DoorAccessEvent : {}", doorAccessEventDTO);
        if (doorAccessEventDTO.getId() != null) {
            throw new BadRequestAlertException("A new doorAccessEvent cannot already have an ID", ENTITY_NAME, "idexists");
        }
        doorAccessEventDTO = doorAccessEventService.save(doorAccessEventDTO);
        return ResponseEntity.created(new URI("/api/door-access-events/" + doorAccessEventDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, doorAccessEventDTO.getId().toString()))
            .body(doorAccessEventDTO);
    }

    /**
     * {@code PUT  /door-access-events/:id} : Updates an existing doorAccessEvent.
     *
     * @param id the id of the doorAccessEventDTO to save.
     * @param doorAccessEventDTO the doorAccessEventDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated doorAccessEventDTO,
     * or with status {@code 400 (Bad Request)} if the doorAccessEventDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the doorAccessEventDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<DoorAccessEventDTO> updateDoorAccessEvent(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody DoorAccessEventDTO doorAccessEventDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update DoorAccessEvent : {}, {}", id, doorAccessEventDTO);
        if (doorAccessEventDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, doorAccessEventDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!doorAccessEventRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        doorAccessEventDTO = doorAccessEventService.update(doorAccessEventDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, doorAccessEventDTO.getId().toString()))
            .body(doorAccessEventDTO);
    }

    /**
     * {@code PATCH  /door-access-events/:id} : Partial updates given fields of an existing doorAccessEvent, field will ignore if it is null
     *
     * @param id the id of the doorAccessEventDTO to save.
     * @param doorAccessEventDTO the doorAccessEventDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated doorAccessEventDTO,
     * or with status {@code 400 (Bad Request)} if the doorAccessEventDTO is not valid,
     * or with status {@code 404 (Not Found)} if the doorAccessEventDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the doorAccessEventDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<DoorAccessEventDTO> partialUpdateDoorAccessEvent(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody DoorAccessEventDTO doorAccessEventDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update DoorAccessEvent : {}, {}", id, doorAccessEventDTO);
        if (doorAccessEventDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, doorAccessEventDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!doorAccessEventRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<DoorAccessEventDTO> result = doorAccessEventService.partialUpdate(doorAccessEventDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, doorAccessEventDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /door-access-events} : get all the Door Access Events.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Door Access Events in body.
     */
    @GetMapping("")
    public ResponseEntity<List<DoorAccessEventDTO>> getAllDoorAccessEvents(
        DoorAccessEventCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get DoorAccessEvents by criteria: {}", criteria);

        Page<DoorAccessEventDTO> page = doorAccessEventQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /door-access-events/count} : count all the doorAccessEvents.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countDoorAccessEvents(DoorAccessEventCriteria criteria) {
        LOG.debug("REST request to count DoorAccessEvents by criteria: {}", criteria);
        return ResponseEntity.ok().body(doorAccessEventQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /door-access-events/:id} : get the "id" doorAccessEvent.
     *
     * @param id the id of the doorAccessEventDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the doorAccessEventDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DoorAccessEventDTO> getDoorAccessEvent(@PathVariable("id") Long id) {
        LOG.debug("REST request to get DoorAccessEvent : {}", id);
        Optional<DoorAccessEventDTO> doorAccessEventDTO = doorAccessEventService.findOne(id);
        return ResponseUtil.wrapOrNotFound(doorAccessEventDTO);
    }

    /**
     * {@code DELETE  /door-access-events/:id} : delete the "id" doorAccessEvent.
     *
     * @param id the id of the doorAccessEventDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoorAccessEvent(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete DoorAccessEvent : {}", id);
        doorAccessEventService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
