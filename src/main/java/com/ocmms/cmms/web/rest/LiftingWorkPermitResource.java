package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.LiftingWorkPermitRepository;
import com.ocmms.cmms.service.LiftingWorkPermitService;
import com.ocmms.cmms.service.dto.LiftingWorkPermitDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.LiftingWorkPermit}.
 */
@RestController
@RequestMapping("/api/lifting-work-permits")
public class LiftingWorkPermitResource {

    private static final Logger LOG = LoggerFactory.getLogger(LiftingWorkPermitResource.class);

    private static final String ENTITY_NAME = "liftingWorkPermit";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final LiftingWorkPermitService liftingWorkPermitService;

    private final LiftingWorkPermitRepository liftingWorkPermitRepository;

    public LiftingWorkPermitResource(
        LiftingWorkPermitService liftingWorkPermitService,
        LiftingWorkPermitRepository liftingWorkPermitRepository
    ) {
        this.liftingWorkPermitService = liftingWorkPermitService;
        this.liftingWorkPermitRepository = liftingWorkPermitRepository;
    }

    /**
     * {@code POST  /lifting-work-permits} : Create a new liftingWorkPermit.
     *
     * @param liftingWorkPermitDTO the liftingWorkPermitDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new liftingWorkPermitDTO, or with status {@code 400 (Bad Request)} if the liftingWorkPermit already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<LiftingWorkPermitDTO> createLiftingWorkPermit(@Valid @RequestBody LiftingWorkPermitDTO liftingWorkPermitDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save LiftingWorkPermit : {}", liftingWorkPermitDTO);
        if (liftingWorkPermitDTO.getId() != null) {
            throw new BadRequestAlertException("A new liftingWorkPermit cannot already have an ID", ENTITY_NAME, "idexists");
        }
        liftingWorkPermitDTO = liftingWorkPermitService.save(liftingWorkPermitDTO);
        return ResponseEntity.created(new URI("/api/lifting-work-permits/" + liftingWorkPermitDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, liftingWorkPermitDTO.getId().toString()))
            .body(liftingWorkPermitDTO);
    }

    /**
     * {@code PUT  /lifting-work-permits/:id} : Updates an existing liftingWorkPermit.
     *
     * @param id the id of the liftingWorkPermitDTO to save.
     * @param liftingWorkPermitDTO the liftingWorkPermitDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated liftingWorkPermitDTO,
     * or with status {@code 400 (Bad Request)} if the liftingWorkPermitDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the liftingWorkPermitDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<LiftingWorkPermitDTO> updateLiftingWorkPermit(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody LiftingWorkPermitDTO liftingWorkPermitDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update LiftingWorkPermit : {}, {}", id, liftingWorkPermitDTO);
        if (liftingWorkPermitDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, liftingWorkPermitDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!liftingWorkPermitRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        liftingWorkPermitDTO = liftingWorkPermitService.update(liftingWorkPermitDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, liftingWorkPermitDTO.getId().toString()))
            .body(liftingWorkPermitDTO);
    }

    /**
     * {@code PATCH  /lifting-work-permits/:id} : Partial updates given fields of an existing liftingWorkPermit, field will ignore if it is null
     *
     * @param id the id of the liftingWorkPermitDTO to save.
     * @param liftingWorkPermitDTO the liftingWorkPermitDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated liftingWorkPermitDTO,
     * or with status {@code 400 (Bad Request)} if the liftingWorkPermitDTO is not valid,
     * or with status {@code 404 (Not Found)} if the liftingWorkPermitDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the liftingWorkPermitDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<LiftingWorkPermitDTO> partialUpdateLiftingWorkPermit(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody LiftingWorkPermitDTO liftingWorkPermitDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update LiftingWorkPermit : {}, {}", id, liftingWorkPermitDTO);
        if (liftingWorkPermitDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, liftingWorkPermitDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!liftingWorkPermitRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<LiftingWorkPermitDTO> result = liftingWorkPermitService.partialUpdate(liftingWorkPermitDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, liftingWorkPermitDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /lifting-work-permits} : get all the Lifting Work Permits.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Lifting Work Permits in body.
     */
    @GetMapping("")
    public ResponseEntity<List<LiftingWorkPermitDTO>> getAllLiftingWorkPermits(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get a page of LiftingWorkPermits");
        Page<LiftingWorkPermitDTO> page;
        if (eagerload) {
            page = liftingWorkPermitService.findAllWithEagerRelationships(pageable);
        } else {
            page = liftingWorkPermitService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /lifting-work-permits/:id} : get the "id" liftingWorkPermit.
     *
     * @param id the id of the liftingWorkPermitDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the liftingWorkPermitDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<LiftingWorkPermitDTO> getLiftingWorkPermit(@PathVariable("id") Long id) {
        LOG.debug("REST request to get LiftingWorkPermit : {}", id);
        Optional<LiftingWorkPermitDTO> liftingWorkPermitDTO = liftingWorkPermitService.findOne(id);
        return ResponseUtil.wrapOrNotFound(liftingWorkPermitDTO);
    }

    /**
     * {@code DELETE  /lifting-work-permits/:id} : delete the "id" liftingWorkPermit.
     *
     * @param id the id of the liftingWorkPermitDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLiftingWorkPermit(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete LiftingWorkPermit : {}", id);
        liftingWorkPermitService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
