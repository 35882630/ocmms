package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.ProcessAlarmDefinitionRepository;
import com.ocmms.cmms.service.ProcessAlarmDefinitionQueryService;
import com.ocmms.cmms.service.ProcessAlarmDefinitionService;
import com.ocmms.cmms.service.criteria.ProcessAlarmDefinitionCriteria;
import com.ocmms.cmms.service.dto.ProcessAlarmDefinitionDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.ProcessAlarmDefinition}.
 */
@RestController
@RequestMapping("/api/process-alarm-definitions")
public class ProcessAlarmDefinitionResource {

    private static final Logger LOG = LoggerFactory.getLogger(ProcessAlarmDefinitionResource.class);

    private static final String ENTITY_NAME = "processAlarmDefinition";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final ProcessAlarmDefinitionService processAlarmDefinitionService;

    private final ProcessAlarmDefinitionRepository processAlarmDefinitionRepository;

    private final ProcessAlarmDefinitionQueryService processAlarmDefinitionQueryService;

    public ProcessAlarmDefinitionResource(
        ProcessAlarmDefinitionService processAlarmDefinitionService,
        ProcessAlarmDefinitionRepository processAlarmDefinitionRepository,
        ProcessAlarmDefinitionQueryService processAlarmDefinitionQueryService
    ) {
        this.processAlarmDefinitionService = processAlarmDefinitionService;
        this.processAlarmDefinitionRepository = processAlarmDefinitionRepository;
        this.processAlarmDefinitionQueryService = processAlarmDefinitionQueryService;
    }

    /**
     * {@code POST  /process-alarm-definitions} : Create a new processAlarmDefinition.
     *
     * @param processAlarmDefinitionDTO the processAlarmDefinitionDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new processAlarmDefinitionDTO, or with status {@code 400 (Bad Request)} if the processAlarmDefinition already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ProcessAlarmDefinitionDTO> createProcessAlarmDefinition(
        @RequestBody ProcessAlarmDefinitionDTO processAlarmDefinitionDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save ProcessAlarmDefinition : {}", processAlarmDefinitionDTO);
        if (processAlarmDefinitionDTO.getId() != null) {
            throw new BadRequestAlertException("A new processAlarmDefinition cannot already have an ID", ENTITY_NAME, "idexists");
        }
        processAlarmDefinitionDTO = processAlarmDefinitionService.save(processAlarmDefinitionDTO);
        return ResponseEntity.created(new URI("/api/process-alarm-definitions/" + processAlarmDefinitionDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, processAlarmDefinitionDTO.getId().toString()))
            .body(processAlarmDefinitionDTO);
    }

    /**
     * {@code PUT  /process-alarm-definitions/:id} : Updates an existing processAlarmDefinition.
     *
     * @param id the id of the processAlarmDefinitionDTO to save.
     * @param processAlarmDefinitionDTO the processAlarmDefinitionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated processAlarmDefinitionDTO,
     * or with status {@code 400 (Bad Request)} if the processAlarmDefinitionDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the processAlarmDefinitionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProcessAlarmDefinitionDTO> updateProcessAlarmDefinition(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ProcessAlarmDefinitionDTO processAlarmDefinitionDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ProcessAlarmDefinition : {}, {}", id, processAlarmDefinitionDTO);
        if (processAlarmDefinitionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, processAlarmDefinitionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!processAlarmDefinitionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        processAlarmDefinitionDTO = processAlarmDefinitionService.update(processAlarmDefinitionDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, processAlarmDefinitionDTO.getId().toString()))
            .body(processAlarmDefinitionDTO);
    }

    /**
     * {@code PATCH  /process-alarm-definitions/:id} : Partial updates given fields of an existing processAlarmDefinition, field will ignore if it is null
     *
     * @param id the id of the processAlarmDefinitionDTO to save.
     * @param processAlarmDefinitionDTO the processAlarmDefinitionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated processAlarmDefinitionDTO,
     * or with status {@code 400 (Bad Request)} if the processAlarmDefinitionDTO is not valid,
     * or with status {@code 404 (Not Found)} if the processAlarmDefinitionDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the processAlarmDefinitionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ProcessAlarmDefinitionDTO> partialUpdateProcessAlarmDefinition(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ProcessAlarmDefinitionDTO processAlarmDefinitionDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ProcessAlarmDefinition : {}, {}", id, processAlarmDefinitionDTO);
        if (processAlarmDefinitionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, processAlarmDefinitionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!processAlarmDefinitionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ProcessAlarmDefinitionDTO> result = processAlarmDefinitionService.partialUpdate(processAlarmDefinitionDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, processAlarmDefinitionDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /process-alarm-definitions} : get all the Process Alarm Definitions.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Process Alarm Definitions in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ProcessAlarmDefinitionDTO>> getAllProcessAlarmDefinitions(
        ProcessAlarmDefinitionCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get ProcessAlarmDefinitions by criteria: {}", criteria);

        Page<ProcessAlarmDefinitionDTO> page = processAlarmDefinitionQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /process-alarm-definitions/count} : count all the processAlarmDefinitions.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countProcessAlarmDefinitions(ProcessAlarmDefinitionCriteria criteria) {
        LOG.debug("REST request to count ProcessAlarmDefinitions by criteria: {}", criteria);
        return ResponseEntity.ok().body(processAlarmDefinitionQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /process-alarm-definitions/:id} : get the "id" processAlarmDefinition.
     *
     * @param id the id of the processAlarmDefinitionDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the processAlarmDefinitionDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProcessAlarmDefinitionDTO> getProcessAlarmDefinition(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ProcessAlarmDefinition : {}", id);
        Optional<ProcessAlarmDefinitionDTO> processAlarmDefinitionDTO = processAlarmDefinitionService.findOne(id);
        return ResponseUtil.wrapOrNotFound(processAlarmDefinitionDTO);
    }

    /**
     * {@code DELETE  /process-alarm-definitions/:id} : delete the "id" processAlarmDefinition.
     *
     * @param id the id of the processAlarmDefinitionDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProcessAlarmDefinition(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ProcessAlarmDefinition : {}", id);
        processAlarmDefinitionService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
