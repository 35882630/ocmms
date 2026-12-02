package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.AlarmPriorityRepository;
import com.ocmms.cmms.service.AlarmPriorityQueryService;
import com.ocmms.cmms.service.AlarmPriorityService;
import com.ocmms.cmms.service.criteria.AlarmPriorityCriteria;
import com.ocmms.cmms.service.dto.AlarmPriorityDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.AlarmPriority}.
 */
@RestController
@RequestMapping("/api/alarm-priorities")
public class AlarmPriorityResource {

    private static final Logger LOG = LoggerFactory.getLogger(AlarmPriorityResource.class);

    private static final String ENTITY_NAME = "alarmPriority";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final AlarmPriorityService alarmPriorityService;

    private final AlarmPriorityRepository alarmPriorityRepository;

    private final AlarmPriorityQueryService alarmPriorityQueryService;

    public AlarmPriorityResource(
        AlarmPriorityService alarmPriorityService,
        AlarmPriorityRepository alarmPriorityRepository,
        AlarmPriorityQueryService alarmPriorityQueryService
    ) {
        this.alarmPriorityService = alarmPriorityService;
        this.alarmPriorityRepository = alarmPriorityRepository;
        this.alarmPriorityQueryService = alarmPriorityQueryService;
    }

    /**
     * {@code POST  /alarm-priorities} : Create a new alarmPriority.
     *
     * @param alarmPriorityDTO the alarmPriorityDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new alarmPriorityDTO, or with status {@code 400 (Bad Request)} if the alarmPriority already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<AlarmPriorityDTO> createAlarmPriority(@RequestBody AlarmPriorityDTO alarmPriorityDTO) throws URISyntaxException {
        LOG.debug("REST request to save AlarmPriority : {}", alarmPriorityDTO);
        if (alarmPriorityDTO.getId() != null) {
            throw new BadRequestAlertException("A new alarmPriority cannot already have an ID", ENTITY_NAME, "idexists");
        }
        alarmPriorityDTO = alarmPriorityService.save(alarmPriorityDTO);
        return ResponseEntity.created(new URI("/api/alarm-priorities/" + alarmPriorityDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, alarmPriorityDTO.getId().toString()))
            .body(alarmPriorityDTO);
    }

    /**
     * {@code PUT  /alarm-priorities/:id} : Updates an existing alarmPriority.
     *
     * @param id the id of the alarmPriorityDTO to save.
     * @param alarmPriorityDTO the alarmPriorityDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated alarmPriorityDTO,
     * or with status {@code 400 (Bad Request)} if the alarmPriorityDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the alarmPriorityDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<AlarmPriorityDTO> updateAlarmPriority(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody AlarmPriorityDTO alarmPriorityDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update AlarmPriority : {}, {}", id, alarmPriorityDTO);
        if (alarmPriorityDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, alarmPriorityDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!alarmPriorityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        alarmPriorityDTO = alarmPriorityService.update(alarmPriorityDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, alarmPriorityDTO.getId().toString()))
            .body(alarmPriorityDTO);
    }

    /**
     * {@code PATCH  /alarm-priorities/:id} : Partial updates given fields of an existing alarmPriority, field will ignore if it is null
     *
     * @param id the id of the alarmPriorityDTO to save.
     * @param alarmPriorityDTO the alarmPriorityDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated alarmPriorityDTO,
     * or with status {@code 400 (Bad Request)} if the alarmPriorityDTO is not valid,
     * or with status {@code 404 (Not Found)} if the alarmPriorityDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the alarmPriorityDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<AlarmPriorityDTO> partialUpdateAlarmPriority(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody AlarmPriorityDTO alarmPriorityDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update AlarmPriority : {}, {}", id, alarmPriorityDTO);
        if (alarmPriorityDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, alarmPriorityDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!alarmPriorityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AlarmPriorityDTO> result = alarmPriorityService.partialUpdate(alarmPriorityDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, alarmPriorityDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /alarm-priorities} : get all the Alarm Priorities.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Alarm Priorities in body.
     */
    @GetMapping("")
    public ResponseEntity<List<AlarmPriorityDTO>> getAllAlarmPriorities(
        AlarmPriorityCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get AlarmPriorities by criteria: {}", criteria);

        Page<AlarmPriorityDTO> page = alarmPriorityQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /alarm-priorities/count} : count all the alarmPriorities.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countAlarmPriorities(AlarmPriorityCriteria criteria) {
        LOG.debug("REST request to count AlarmPriorities by criteria: {}", criteria);
        return ResponseEntity.ok().body(alarmPriorityQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /alarm-priorities/:id} : get the "id" alarmPriority.
     *
     * @param id the id of the alarmPriorityDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the alarmPriorityDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<AlarmPriorityDTO> getAlarmPriority(@PathVariable("id") Long id) {
        LOG.debug("REST request to get AlarmPriority : {}", id);
        Optional<AlarmPriorityDTO> alarmPriorityDTO = alarmPriorityService.findOne(id);
        return ResponseUtil.wrapOrNotFound(alarmPriorityDTO);
    }

    /**
     * {@code DELETE  /alarm-priorities/:id} : delete the "id" alarmPriority.
     *
     * @param id the id of the alarmPriorityDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAlarmPriority(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete AlarmPriority : {}", id);
        alarmPriorityService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
