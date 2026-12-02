package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.SpecialEquipmentRepository;
import com.ocmms.cmms.service.SpecialEquipmentQueryService;
import com.ocmms.cmms.service.SpecialEquipmentService;
import com.ocmms.cmms.service.criteria.SpecialEquipmentCriteria;
import com.ocmms.cmms.service.dto.SpecialEquipmentDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.SpecialEquipment}.
 */
@RestController
@RequestMapping("/api/special-equipments")
public class SpecialEquipmentResource {

    private static final Logger LOG = LoggerFactory.getLogger(SpecialEquipmentResource.class);

    private static final String ENTITY_NAME = "specialEquipment";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final SpecialEquipmentService specialEquipmentService;

    private final SpecialEquipmentRepository specialEquipmentRepository;

    private final SpecialEquipmentQueryService specialEquipmentQueryService;

    public SpecialEquipmentResource(
        SpecialEquipmentService specialEquipmentService,
        SpecialEquipmentRepository specialEquipmentRepository,
        SpecialEquipmentQueryService specialEquipmentQueryService
    ) {
        this.specialEquipmentService = specialEquipmentService;
        this.specialEquipmentRepository = specialEquipmentRepository;
        this.specialEquipmentQueryService = specialEquipmentQueryService;
    }

    /**
     * {@code POST  /special-equipments} : Create a new specialEquipment.
     *
     * @param specialEquipmentDTO the specialEquipmentDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new specialEquipmentDTO, or with status {@code 400 (Bad Request)} if the specialEquipment already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<SpecialEquipmentDTO> createSpecialEquipment(@RequestBody SpecialEquipmentDTO specialEquipmentDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save SpecialEquipment : {}", specialEquipmentDTO);
        if (specialEquipmentDTO.getId() != null) {
            throw new BadRequestAlertException("A new specialEquipment cannot already have an ID", ENTITY_NAME, "idexists");
        }
        specialEquipmentDTO = specialEquipmentService.save(specialEquipmentDTO);
        return ResponseEntity.created(new URI("/api/special-equipments/" + specialEquipmentDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, specialEquipmentDTO.getId().toString()))
            .body(specialEquipmentDTO);
    }

    /**
     * {@code PUT  /special-equipments/:id} : Updates an existing specialEquipment.
     *
     * @param id the id of the specialEquipmentDTO to save.
     * @param specialEquipmentDTO the specialEquipmentDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated specialEquipmentDTO,
     * or with status {@code 400 (Bad Request)} if the specialEquipmentDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the specialEquipmentDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<SpecialEquipmentDTO> updateSpecialEquipment(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody SpecialEquipmentDTO specialEquipmentDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update SpecialEquipment : {}, {}", id, specialEquipmentDTO);
        if (specialEquipmentDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, specialEquipmentDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!specialEquipmentRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        specialEquipmentDTO = specialEquipmentService.update(specialEquipmentDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, specialEquipmentDTO.getId().toString()))
            .body(specialEquipmentDTO);
    }

    /**
     * {@code PATCH  /special-equipments/:id} : Partial updates given fields of an existing specialEquipment, field will ignore if it is null
     *
     * @param id the id of the specialEquipmentDTO to save.
     * @param specialEquipmentDTO the specialEquipmentDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated specialEquipmentDTO,
     * or with status {@code 400 (Bad Request)} if the specialEquipmentDTO is not valid,
     * or with status {@code 404 (Not Found)} if the specialEquipmentDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the specialEquipmentDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<SpecialEquipmentDTO> partialUpdateSpecialEquipment(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody SpecialEquipmentDTO specialEquipmentDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update SpecialEquipment : {}, {}", id, specialEquipmentDTO);
        if (specialEquipmentDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, specialEquipmentDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!specialEquipmentRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<SpecialEquipmentDTO> result = specialEquipmentService.partialUpdate(specialEquipmentDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, specialEquipmentDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /special-equipments} : get all the Special Equipments.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Special Equipments in body.
     */
    @GetMapping("")
    public ResponseEntity<List<SpecialEquipmentDTO>> getAllSpecialEquipments(
        SpecialEquipmentCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get SpecialEquipments by criteria: {}", criteria);

        Page<SpecialEquipmentDTO> page = specialEquipmentQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /special-equipments/count} : count all the specialEquipments.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countSpecialEquipments(SpecialEquipmentCriteria criteria) {
        LOG.debug("REST request to count SpecialEquipments by criteria: {}", criteria);
        return ResponseEntity.ok().body(specialEquipmentQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /special-equipments/:id} : get the "id" specialEquipment.
     *
     * @param id the id of the specialEquipmentDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the specialEquipmentDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<SpecialEquipmentDTO> getSpecialEquipment(@PathVariable("id") Long id) {
        LOG.debug("REST request to get SpecialEquipment : {}", id);
        Optional<SpecialEquipmentDTO> specialEquipmentDTO = specialEquipmentService.findOne(id);
        return ResponseUtil.wrapOrNotFound(specialEquipmentDTO);
    }

    /**
     * {@code DELETE  /special-equipments/:id} : delete the "id" specialEquipment.
     *
     * @param id the id of the specialEquipmentDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSpecialEquipment(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete SpecialEquipment : {}", id);
        specialEquipmentService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
