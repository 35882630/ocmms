package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.IncidentTypeRepository;
import com.ocmms.cmms.service.IncidentTypeQueryService;
import com.ocmms.cmms.service.IncidentTypeService;
import com.ocmms.cmms.service.criteria.IncidentTypeCriteria;
import com.ocmms.cmms.service.dto.IncidentTypeDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.IncidentType}.
 */
@RestController
@RequestMapping("/api/incident-types")
public class IncidentTypeResource {

    private static final Logger LOG = LoggerFactory.getLogger(IncidentTypeResource.class);

    private static final String ENTITY_NAME = "incidentType";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final IncidentTypeService incidentTypeService;

    private final IncidentTypeRepository incidentTypeRepository;

    private final IncidentTypeQueryService incidentTypeQueryService;

    public IncidentTypeResource(
        IncidentTypeService incidentTypeService,
        IncidentTypeRepository incidentTypeRepository,
        IncidentTypeQueryService incidentTypeQueryService
    ) {
        this.incidentTypeService = incidentTypeService;
        this.incidentTypeRepository = incidentTypeRepository;
        this.incidentTypeQueryService = incidentTypeQueryService;
    }

    /**
     * {@code POST  /incident-types} : Create a new incidentType.
     *
     * @param incidentTypeDTO the incidentTypeDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new incidentTypeDTO, or with status {@code 400 (Bad Request)} if the incidentType already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<IncidentTypeDTO> createIncidentType(@RequestBody IncidentTypeDTO incidentTypeDTO) throws URISyntaxException {
        LOG.debug("REST request to save IncidentType : {}", incidentTypeDTO);
        if (incidentTypeDTO.getId() != null) {
            throw new BadRequestAlertException("A new incidentType cannot already have an ID", ENTITY_NAME, "idexists");
        }
        incidentTypeDTO = incidentTypeService.save(incidentTypeDTO);
        return ResponseEntity.created(new URI("/api/incident-types/" + incidentTypeDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, incidentTypeDTO.getId().toString()))
            .body(incidentTypeDTO);
    }

    /**
     * {@code PUT  /incident-types/:id} : Updates an existing incidentType.
     *
     * @param id the id of the incidentTypeDTO to save.
     * @param incidentTypeDTO the incidentTypeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated incidentTypeDTO,
     * or with status {@code 400 (Bad Request)} if the incidentTypeDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the incidentTypeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<IncidentTypeDTO> updateIncidentType(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody IncidentTypeDTO incidentTypeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update IncidentType : {}, {}", id, incidentTypeDTO);
        if (incidentTypeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, incidentTypeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!incidentTypeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        incidentTypeDTO = incidentTypeService.update(incidentTypeDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, incidentTypeDTO.getId().toString()))
            .body(incidentTypeDTO);
    }

    /**
     * {@code PATCH  /incident-types/:id} : Partial updates given fields of an existing incidentType, field will ignore if it is null
     *
     * @param id the id of the incidentTypeDTO to save.
     * @param incidentTypeDTO the incidentTypeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated incidentTypeDTO,
     * or with status {@code 400 (Bad Request)} if the incidentTypeDTO is not valid,
     * or with status {@code 404 (Not Found)} if the incidentTypeDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the incidentTypeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<IncidentTypeDTO> partialUpdateIncidentType(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody IncidentTypeDTO incidentTypeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update IncidentType : {}, {}", id, incidentTypeDTO);
        if (incidentTypeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, incidentTypeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!incidentTypeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<IncidentTypeDTO> result = incidentTypeService.partialUpdate(incidentTypeDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, incidentTypeDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /incident-types} : get all the Incident Types.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Incident Types in body.
     */
    @GetMapping("")
    public ResponseEntity<List<IncidentTypeDTO>> getAllIncidentTypes(
        IncidentTypeCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get IncidentTypes by criteria: {}", criteria);

        Page<IncidentTypeDTO> page = incidentTypeQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /incident-types/count} : count all the incidentTypes.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countIncidentTypes(IncidentTypeCriteria criteria) {
        LOG.debug("REST request to count IncidentTypes by criteria: {}", criteria);
        return ResponseEntity.ok().body(incidentTypeQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /incident-types/:id} : get the "id" incidentType.
     *
     * @param id the id of the incidentTypeDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the incidentTypeDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<IncidentTypeDTO> getIncidentType(@PathVariable("id") Long id) {
        LOG.debug("REST request to get IncidentType : {}", id);
        Optional<IncidentTypeDTO> incidentTypeDTO = incidentTypeService.findOne(id);
        return ResponseUtil.wrapOrNotFound(incidentTypeDTO);
    }

    /**
     * {@code DELETE  /incident-types/:id} : delete the "id" incidentType.
     *
     * @param id the id of the incidentTypeDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteIncidentType(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete IncidentType : {}", id);
        incidentTypeService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
