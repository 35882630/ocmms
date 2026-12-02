package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.ElectricalWorkPermitRepository;
import com.ocmms.cmms.service.ElectricalWorkPermitService;
import com.ocmms.cmms.service.dto.ElectricalWorkPermitDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.ElectricalWorkPermit}.
 */
@RestController
@RequestMapping("/api/electrical-work-permits")
public class ElectricalWorkPermitResource {

    private static final Logger LOG = LoggerFactory.getLogger(ElectricalWorkPermitResource.class);

    private static final String ENTITY_NAME = "electricalWorkPermit";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final ElectricalWorkPermitService electricalWorkPermitService;

    private final ElectricalWorkPermitRepository electricalWorkPermitRepository;

    public ElectricalWorkPermitResource(
        ElectricalWorkPermitService electricalWorkPermitService,
        ElectricalWorkPermitRepository electricalWorkPermitRepository
    ) {
        this.electricalWorkPermitService = electricalWorkPermitService;
        this.electricalWorkPermitRepository = electricalWorkPermitRepository;
    }

    /**
     * {@code POST  /electrical-work-permits} : Create a new electricalWorkPermit.
     *
     * @param electricalWorkPermitDTO the electricalWorkPermitDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new electricalWorkPermitDTO, or with status {@code 400 (Bad Request)} if the electricalWorkPermit already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ElectricalWorkPermitDTO> createElectricalWorkPermit(
        @Valid @RequestBody ElectricalWorkPermitDTO electricalWorkPermitDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save ElectricalWorkPermit : {}", electricalWorkPermitDTO);
        if (electricalWorkPermitDTO.getId() != null) {
            throw new BadRequestAlertException("A new electricalWorkPermit cannot already have an ID", ENTITY_NAME, "idexists");
        }
        electricalWorkPermitDTO = electricalWorkPermitService.save(electricalWorkPermitDTO);
        return ResponseEntity.created(new URI("/api/electrical-work-permits/" + electricalWorkPermitDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, electricalWorkPermitDTO.getId().toString()))
            .body(electricalWorkPermitDTO);
    }

    /**
     * {@code PUT  /electrical-work-permits/:id} : Updates an existing electricalWorkPermit.
     *
     * @param id the id of the electricalWorkPermitDTO to save.
     * @param electricalWorkPermitDTO the electricalWorkPermitDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated electricalWorkPermitDTO,
     * or with status {@code 400 (Bad Request)} if the electricalWorkPermitDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the electricalWorkPermitDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ElectricalWorkPermitDTO> updateElectricalWorkPermit(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ElectricalWorkPermitDTO electricalWorkPermitDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ElectricalWorkPermit : {}, {}", id, electricalWorkPermitDTO);
        if (electricalWorkPermitDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, electricalWorkPermitDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!electricalWorkPermitRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        electricalWorkPermitDTO = electricalWorkPermitService.update(electricalWorkPermitDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, electricalWorkPermitDTO.getId().toString()))
            .body(electricalWorkPermitDTO);
    }

    /**
     * {@code PATCH  /electrical-work-permits/:id} : Partial updates given fields of an existing electricalWorkPermit, field will ignore if it is null
     *
     * @param id the id of the electricalWorkPermitDTO to save.
     * @param electricalWorkPermitDTO the electricalWorkPermitDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated electricalWorkPermitDTO,
     * or with status {@code 400 (Bad Request)} if the electricalWorkPermitDTO is not valid,
     * or with status {@code 404 (Not Found)} if the electricalWorkPermitDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the electricalWorkPermitDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ElectricalWorkPermitDTO> partialUpdateElectricalWorkPermit(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ElectricalWorkPermitDTO electricalWorkPermitDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ElectricalWorkPermit : {}, {}", id, electricalWorkPermitDTO);
        if (electricalWorkPermitDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, electricalWorkPermitDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!electricalWorkPermitRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ElectricalWorkPermitDTO> result = electricalWorkPermitService.partialUpdate(electricalWorkPermitDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, electricalWorkPermitDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /electrical-work-permits} : get all the Electrical Work Permits.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Electrical Work Permits in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ElectricalWorkPermitDTO>> getAllElectricalWorkPermits(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get a page of ElectricalWorkPermits");
        Page<ElectricalWorkPermitDTO> page;
        if (eagerload) {
            page = electricalWorkPermitService.findAllWithEagerRelationships(pageable);
        } else {
            page = electricalWorkPermitService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /electrical-work-permits/:id} : get the "id" electricalWorkPermit.
     *
     * @param id the id of the electricalWorkPermitDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the electricalWorkPermitDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ElectricalWorkPermitDTO> getElectricalWorkPermit(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ElectricalWorkPermit : {}", id);
        Optional<ElectricalWorkPermitDTO> electricalWorkPermitDTO = electricalWorkPermitService.findOne(id);
        return ResponseUtil.wrapOrNotFound(electricalWorkPermitDTO);
    }

    /**
     * {@code DELETE  /electrical-work-permits/:id} : delete the "id" electricalWorkPermit.
     *
     * @param id the id of the electricalWorkPermitDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteElectricalWorkPermit(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ElectricalWorkPermit : {}", id);
        electricalWorkPermitService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
