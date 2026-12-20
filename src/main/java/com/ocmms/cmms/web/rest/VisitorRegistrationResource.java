package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.VisitorRegistrationRepository;
import com.ocmms.cmms.service.VisitorRegistrationQueryService;
import com.ocmms.cmms.service.VisitorRegistrationService;
import com.ocmms.cmms.service.criteria.VisitorRegistrationCriteria;
import com.ocmms.cmms.service.dto.VisitorRegistrationDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.VisitorRegistration}.
 */
@RestController
@RequestMapping("/api/visitor-registrations")
public class VisitorRegistrationResource {

    private static final Logger LOG = LoggerFactory.getLogger(VisitorRegistrationResource.class);

    private static final String ENTITY_NAME = "visitorRegistration";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final VisitorRegistrationService visitorRegistrationService;

    private final VisitorRegistrationRepository visitorRegistrationRepository;

    private final VisitorRegistrationQueryService visitorRegistrationQueryService;

    public VisitorRegistrationResource(
        VisitorRegistrationService visitorRegistrationService,
        VisitorRegistrationRepository visitorRegistrationRepository,
        VisitorRegistrationQueryService visitorRegistrationQueryService
    ) {
        this.visitorRegistrationService = visitorRegistrationService;
        this.visitorRegistrationRepository = visitorRegistrationRepository;
        this.visitorRegistrationQueryService = visitorRegistrationQueryService;
    }

    /**
     * {@code POST  /visitor-registrations} : Create a new visitorRegistration.
     *
     * @param visitorRegistrationDTO the visitorRegistrationDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new visitorRegistrationDTO, or with status {@code 400 (Bad Request)} if the visitorRegistration already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<VisitorRegistrationDTO> createVisitorRegistration(@RequestBody VisitorRegistrationDTO visitorRegistrationDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save VisitorRegistration : {}", visitorRegistrationDTO);
        if (visitorRegistrationDTO.getId() != null) {
            throw new BadRequestAlertException("A new visitorRegistration cannot already have an ID", ENTITY_NAME, "idexists");
        }
        visitorRegistrationDTO = visitorRegistrationService.save(visitorRegistrationDTO);
        return ResponseEntity.created(new URI("/api/visitor-registrations/" + visitorRegistrationDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, visitorRegistrationDTO.getId().toString()))
            .body(visitorRegistrationDTO);
    }

    /**
     * {@code PUT  /visitor-registrations/:id} : Updates an existing visitorRegistration.
     *
     * @param id the id of the visitorRegistrationDTO to save.
     * @param visitorRegistrationDTO the visitorRegistrationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated visitorRegistrationDTO,
     * or with status {@code 400 (Bad Request)} if the visitorRegistrationDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the visitorRegistrationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<VisitorRegistrationDTO> updateVisitorRegistration(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody VisitorRegistrationDTO visitorRegistrationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update VisitorRegistration : {}, {}", id, visitorRegistrationDTO);
        if (visitorRegistrationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, visitorRegistrationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!visitorRegistrationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        visitorRegistrationDTO = visitorRegistrationService.update(visitorRegistrationDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, visitorRegistrationDTO.getId().toString()))
            .body(visitorRegistrationDTO);
    }

    /**
     * {@code PATCH  /visitor-registrations/:id} : Partial updates given fields of an existing visitorRegistration, field will ignore if it is null
     *
     * @param id the id of the visitorRegistrationDTO to save.
     * @param visitorRegistrationDTO the visitorRegistrationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated visitorRegistrationDTO,
     * or with status {@code 400 (Bad Request)} if the visitorRegistrationDTO is not valid,
     * or with status {@code 404 (Not Found)} if the visitorRegistrationDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the visitorRegistrationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<VisitorRegistrationDTO> partialUpdateVisitorRegistration(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody VisitorRegistrationDTO visitorRegistrationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update VisitorRegistration : {}, {}", id, visitorRegistrationDTO);
        if (visitorRegistrationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, visitorRegistrationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!visitorRegistrationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<VisitorRegistrationDTO> result = visitorRegistrationService.partialUpdate(visitorRegistrationDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, visitorRegistrationDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /visitor-registrations} : get all the Visitor Registrations.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Visitor Registrations in body.
     */
    @GetMapping("")
    public ResponseEntity<List<VisitorRegistrationDTO>> getAllVisitorRegistrations(
        VisitorRegistrationCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get VisitorRegistrations by criteria: {}", criteria);

        Page<VisitorRegistrationDTO> page = visitorRegistrationQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /visitor-registrations/count} : count all the visitorRegistrations.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countVisitorRegistrations(VisitorRegistrationCriteria criteria) {
        LOG.debug("REST request to count VisitorRegistrations by criteria: {}", criteria);
        return ResponseEntity.ok().body(visitorRegistrationQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /visitor-registrations/:id} : get the "id" visitorRegistration.
     *
     * @param id the id of the visitorRegistrationDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the visitorRegistrationDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<VisitorRegistrationDTO> getVisitorRegistration(@PathVariable("id") Long id) {
        LOG.debug("REST request to get VisitorRegistration : {}", id);
        Optional<VisitorRegistrationDTO> visitorRegistrationDTO = visitorRegistrationService.findOne(id);
        return ResponseUtil.wrapOrNotFound(visitorRegistrationDTO);
    }

    /**
     * {@code DELETE  /visitor-registrations/:id} : delete the "id" visitorRegistration.
     *
     * @param id the id of the visitorRegistrationDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVisitorRegistration(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete VisitorRegistration : {}", id);
        visitorRegistrationService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
