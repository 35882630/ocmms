package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.AccessControlDoorRepository;
import com.ocmms.cmms.service.AccessControlDoorQueryService;
import com.ocmms.cmms.service.AccessControlDoorService;
import com.ocmms.cmms.service.criteria.AccessControlDoorCriteria;
import com.ocmms.cmms.service.dto.AccessControlDoorDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.AccessControlDoor}.
 */
@RestController
@RequestMapping("/api/access-control-doors")
public class AccessControlDoorResource {

    private static final Logger LOG = LoggerFactory.getLogger(AccessControlDoorResource.class);

    private static final String ENTITY_NAME = "accessControlDoor";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final AccessControlDoorService accessControlDoorService;

    private final AccessControlDoorRepository accessControlDoorRepository;

    private final AccessControlDoorQueryService accessControlDoorQueryService;

    public AccessControlDoorResource(
        AccessControlDoorService accessControlDoorService,
        AccessControlDoorRepository accessControlDoorRepository,
        AccessControlDoorQueryService accessControlDoorQueryService
    ) {
        this.accessControlDoorService = accessControlDoorService;
        this.accessControlDoorRepository = accessControlDoorRepository;
        this.accessControlDoorQueryService = accessControlDoorQueryService;
    }

    /**
     * {@code POST  /access-control-doors} : Create a new accessControlDoor.
     *
     * @param accessControlDoorDTO the accessControlDoorDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new accessControlDoorDTO, or with status {@code 400 (Bad Request)} if the accessControlDoor already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<AccessControlDoorDTO> createAccessControlDoor(@RequestBody AccessControlDoorDTO accessControlDoorDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save AccessControlDoor : {}", accessControlDoorDTO);
        if (accessControlDoorDTO.getId() != null) {
            throw new BadRequestAlertException("A new accessControlDoor cannot already have an ID", ENTITY_NAME, "idexists");
        }
        accessControlDoorDTO = accessControlDoorService.save(accessControlDoorDTO);
        return ResponseEntity.created(new URI("/api/access-control-doors/" + accessControlDoorDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, accessControlDoorDTO.getId().toString()))
            .body(accessControlDoorDTO);
    }

    /**
     * {@code PUT  /access-control-doors/:id} : Updates an existing accessControlDoor.
     *
     * @param id the id of the accessControlDoorDTO to save.
     * @param accessControlDoorDTO the accessControlDoorDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated accessControlDoorDTO,
     * or with status {@code 400 (Bad Request)} if the accessControlDoorDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the accessControlDoorDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<AccessControlDoorDTO> updateAccessControlDoor(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody AccessControlDoorDTO accessControlDoorDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update AccessControlDoor : {}, {}", id, accessControlDoorDTO);
        if (accessControlDoorDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, accessControlDoorDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!accessControlDoorRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        accessControlDoorDTO = accessControlDoorService.update(accessControlDoorDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, accessControlDoorDTO.getId().toString()))
            .body(accessControlDoorDTO);
    }

    /**
     * {@code PATCH  /access-control-doors/:id} : Partial updates given fields of an existing accessControlDoor, field will ignore if it is null
     *
     * @param id the id of the accessControlDoorDTO to save.
     * @param accessControlDoorDTO the accessControlDoorDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated accessControlDoorDTO,
     * or with status {@code 400 (Bad Request)} if the accessControlDoorDTO is not valid,
     * or with status {@code 404 (Not Found)} if the accessControlDoorDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the accessControlDoorDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<AccessControlDoorDTO> partialUpdateAccessControlDoor(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody AccessControlDoorDTO accessControlDoorDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update AccessControlDoor : {}, {}", id, accessControlDoorDTO);
        if (accessControlDoorDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, accessControlDoorDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!accessControlDoorRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AccessControlDoorDTO> result = accessControlDoorService.partialUpdate(accessControlDoorDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, accessControlDoorDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /access-control-doors} : get all the Access Control Doors.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Access Control Doors in body.
     */
    @GetMapping("")
    public ResponseEntity<List<AccessControlDoorDTO>> getAllAccessControlDoors(
        AccessControlDoorCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get AccessControlDoors by criteria: {}", criteria);

        Page<AccessControlDoorDTO> page = accessControlDoorQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /access-control-doors/count} : count all the accessControlDoors.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countAccessControlDoors(AccessControlDoorCriteria criteria) {
        LOG.debug("REST request to count AccessControlDoors by criteria: {}", criteria);
        return ResponseEntity.ok().body(accessControlDoorQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /access-control-doors/:id} : get the "id" accessControlDoor.
     *
     * @param id the id of the accessControlDoorDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the accessControlDoorDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<AccessControlDoorDTO> getAccessControlDoor(@PathVariable("id") Long id) {
        LOG.debug("REST request to get AccessControlDoor : {}", id);
        Optional<AccessControlDoorDTO> accessControlDoorDTO = accessControlDoorService.findOne(id);
        return ResponseUtil.wrapOrNotFound(accessControlDoorDTO);
    }

    /**
     * {@code DELETE  /access-control-doors/:id} : delete the "id" accessControlDoor.
     *
     * @param id the id of the accessControlDoorDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccessControlDoor(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete AccessControlDoor : {}", id);
        accessControlDoorService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
