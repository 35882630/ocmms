package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.EquipmentStatusRepository;
import com.ocmms.cmms.service.EquipmentStatusQueryService;
import com.ocmms.cmms.service.EquipmentStatusService;
import com.ocmms.cmms.service.criteria.EquipmentStatusCriteria;
import com.ocmms.cmms.service.dto.EquipmentStatusDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.EquipmentStatus}.
 */
@RestController
@RequestMapping("/api/equipment-statuses")
public class EquipmentStatusResource {

    private static final Logger LOG = LoggerFactory.getLogger(EquipmentStatusResource.class);

    private static final String ENTITY_NAME = "equipmentStatus";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final EquipmentStatusService equipmentStatusService;

    private final EquipmentStatusRepository equipmentStatusRepository;

    private final EquipmentStatusQueryService equipmentStatusQueryService;

    public EquipmentStatusResource(
        EquipmentStatusService equipmentStatusService,
        EquipmentStatusRepository equipmentStatusRepository,
        EquipmentStatusQueryService equipmentStatusQueryService
    ) {
        this.equipmentStatusService = equipmentStatusService;
        this.equipmentStatusRepository = equipmentStatusRepository;
        this.equipmentStatusQueryService = equipmentStatusQueryService;
    }

    /**
     * {@code POST  /equipment-statuses} : Create a new equipmentStatus.
     *
     * @param equipmentStatusDTO the equipmentStatusDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new equipmentStatusDTO, or with status {@code 400 (Bad Request)} if the equipmentStatus already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<EquipmentStatusDTO> createEquipmentStatus(@RequestBody EquipmentStatusDTO equipmentStatusDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save EquipmentStatus : {}", equipmentStatusDTO);
        if (equipmentStatusDTO.getId() != null) {
            throw new BadRequestAlertException("A new equipmentStatus cannot already have an ID", ENTITY_NAME, "idexists");
        }
        equipmentStatusDTO = equipmentStatusService.save(equipmentStatusDTO);
        return ResponseEntity.created(new URI("/api/equipment-statuses/" + equipmentStatusDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, equipmentStatusDTO.getId().toString()))
            .body(equipmentStatusDTO);
    }

    /**
     * {@code PUT  /equipment-statuses/:id} : Updates an existing equipmentStatus.
     *
     * @param id the id of the equipmentStatusDTO to save.
     * @param equipmentStatusDTO the equipmentStatusDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated equipmentStatusDTO,
     * or with status {@code 400 (Bad Request)} if the equipmentStatusDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the equipmentStatusDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<EquipmentStatusDTO> updateEquipmentStatus(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EquipmentStatusDTO equipmentStatusDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update EquipmentStatus : {}, {}", id, equipmentStatusDTO);
        if (equipmentStatusDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, equipmentStatusDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!equipmentStatusRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        equipmentStatusDTO = equipmentStatusService.update(equipmentStatusDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, equipmentStatusDTO.getId().toString()))
            .body(equipmentStatusDTO);
    }

    /**
     * {@code PATCH  /equipment-statuses/:id} : Partial updates given fields of an existing equipmentStatus, field will ignore if it is null
     *
     * @param id the id of the equipmentStatusDTO to save.
     * @param equipmentStatusDTO the equipmentStatusDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated equipmentStatusDTO,
     * or with status {@code 400 (Bad Request)} if the equipmentStatusDTO is not valid,
     * or with status {@code 404 (Not Found)} if the equipmentStatusDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the equipmentStatusDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<EquipmentStatusDTO> partialUpdateEquipmentStatus(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EquipmentStatusDTO equipmentStatusDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update EquipmentStatus : {}, {}", id, equipmentStatusDTO);
        if (equipmentStatusDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, equipmentStatusDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!equipmentStatusRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<EquipmentStatusDTO> result = equipmentStatusService.partialUpdate(equipmentStatusDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, equipmentStatusDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /equipment-statuses} : get all the Equipment Statuses.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Equipment Statuses in body.
     */
    @GetMapping("")
    public ResponseEntity<List<EquipmentStatusDTO>> getAllEquipmentStatuses(
        EquipmentStatusCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get EquipmentStatuses by criteria: {}", criteria);

        Page<EquipmentStatusDTO> page = equipmentStatusQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /equipment-statuses/count} : count all the equipmentStatuses.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countEquipmentStatuses(EquipmentStatusCriteria criteria) {
        LOG.debug("REST request to count EquipmentStatuses by criteria: {}", criteria);
        return ResponseEntity.ok().body(equipmentStatusQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /equipment-statuses/:id} : get the "id" equipmentStatus.
     *
     * @param id the id of the equipmentStatusDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the equipmentStatusDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<EquipmentStatusDTO> getEquipmentStatus(@PathVariable("id") Long id) {
        LOG.debug("REST request to get EquipmentStatus : {}", id);
        Optional<EquipmentStatusDTO> equipmentStatusDTO = equipmentStatusService.findOne(id);
        return ResponseUtil.wrapOrNotFound(equipmentStatusDTO);
    }

    /**
     * {@code DELETE  /equipment-statuses/:id} : delete the "id" equipmentStatus.
     *
     * @param id the id of the equipmentStatusDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEquipmentStatus(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete EquipmentStatus : {}", id);
        equipmentStatusService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
