package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.EffectiveCapabilityRepository;
import com.ocmms.cmms.service.EffectiveCapabilityQueryService;
import com.ocmms.cmms.service.EffectiveCapabilityService;
import com.ocmms.cmms.service.criteria.EffectiveCapabilityCriteria;
import com.ocmms.cmms.service.dto.EffectiveCapabilityDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.EffectiveCapability}.
 */
@RestController
@RequestMapping("/api/effective-capabilities")
public class EffectiveCapabilityResource {

    private static final Logger LOG = LoggerFactory.getLogger(EffectiveCapabilityResource.class);

    private static final String ENTITY_NAME = "effectiveCapability";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final EffectiveCapabilityService effectiveCapabilityService;

    private final EffectiveCapabilityRepository effectiveCapabilityRepository;

    private final EffectiveCapabilityQueryService effectiveCapabilityQueryService;

    public EffectiveCapabilityResource(
        EffectiveCapabilityService effectiveCapabilityService,
        EffectiveCapabilityRepository effectiveCapabilityRepository,
        EffectiveCapabilityQueryService effectiveCapabilityQueryService
    ) {
        this.effectiveCapabilityService = effectiveCapabilityService;
        this.effectiveCapabilityRepository = effectiveCapabilityRepository;
        this.effectiveCapabilityQueryService = effectiveCapabilityQueryService;
    }

    /**
     * {@code POST  /effective-capabilities} : Create a new effectiveCapability.
     *
     * @param effectiveCapabilityDTO the effectiveCapabilityDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new effectiveCapabilityDTO, or with status {@code 400 (Bad Request)} if the effectiveCapability already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<EffectiveCapabilityDTO> createEffectiveCapability(@RequestBody EffectiveCapabilityDTO effectiveCapabilityDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save EffectiveCapability : {}", effectiveCapabilityDTO);
        if (effectiveCapabilityDTO.getId() != null) {
            throw new BadRequestAlertException("A new effectiveCapability cannot already have an ID", ENTITY_NAME, "idexists");
        }
        effectiveCapabilityDTO = effectiveCapabilityService.save(effectiveCapabilityDTO);
        return ResponseEntity.created(new URI("/api/effective-capabilities/" + effectiveCapabilityDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, effectiveCapabilityDTO.getId().toString()))
            .body(effectiveCapabilityDTO);
    }

    /**
     * {@code PUT  /effective-capabilities/:id} : Updates an existing effectiveCapability.
     *
     * @param id the id of the effectiveCapabilityDTO to save.
     * @param effectiveCapabilityDTO the effectiveCapabilityDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated effectiveCapabilityDTO,
     * or with status {@code 400 (Bad Request)} if the effectiveCapabilityDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the effectiveCapabilityDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<EffectiveCapabilityDTO> updateEffectiveCapability(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EffectiveCapabilityDTO effectiveCapabilityDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update EffectiveCapability : {}, {}", id, effectiveCapabilityDTO);
        if (effectiveCapabilityDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, effectiveCapabilityDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!effectiveCapabilityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        effectiveCapabilityDTO = effectiveCapabilityService.update(effectiveCapabilityDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, effectiveCapabilityDTO.getId().toString()))
            .body(effectiveCapabilityDTO);
    }

    /**
     * {@code PATCH  /effective-capabilities/:id} : Partial updates given fields of an existing effectiveCapability, field will ignore if it is null
     *
     * @param id the id of the effectiveCapabilityDTO to save.
     * @param effectiveCapabilityDTO the effectiveCapabilityDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated effectiveCapabilityDTO,
     * or with status {@code 400 (Bad Request)} if the effectiveCapabilityDTO is not valid,
     * or with status {@code 404 (Not Found)} if the effectiveCapabilityDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the effectiveCapabilityDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<EffectiveCapabilityDTO> partialUpdateEffectiveCapability(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EffectiveCapabilityDTO effectiveCapabilityDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update EffectiveCapability : {}, {}", id, effectiveCapabilityDTO);
        if (effectiveCapabilityDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, effectiveCapabilityDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!effectiveCapabilityRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<EffectiveCapabilityDTO> result = effectiveCapabilityService.partialUpdate(effectiveCapabilityDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, effectiveCapabilityDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /effective-capabilities} : get all the Effective Capabilities.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Effective Capabilities in body.
     */
    @GetMapping("")
    public ResponseEntity<List<EffectiveCapabilityDTO>> getAllEffectiveCapabilities(
        EffectiveCapabilityCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get EffectiveCapabilities by criteria: {}", criteria);

        Page<EffectiveCapabilityDTO> page = effectiveCapabilityQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /effective-capabilities/count} : count all the effectiveCapabilities.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countEffectiveCapabilities(EffectiveCapabilityCriteria criteria) {
        LOG.debug("REST request to count EffectiveCapabilities by criteria: {}", criteria);
        return ResponseEntity.ok().body(effectiveCapabilityQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /effective-capabilities/:id} : get the "id" effectiveCapability.
     *
     * @param id the id of the effectiveCapabilityDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the effectiveCapabilityDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<EffectiveCapabilityDTO> getEffectiveCapability(@PathVariable("id") Long id) {
        LOG.debug("REST request to get EffectiveCapability : {}", id);
        Optional<EffectiveCapabilityDTO> effectiveCapabilityDTO = effectiveCapabilityService.findOne(id);
        return ResponseUtil.wrapOrNotFound(effectiveCapabilityDTO);
    }

    /**
     * {@code DELETE  /effective-capabilities/:id} : delete the "id" effectiveCapability.
     *
     * @param id the id of the effectiveCapabilityDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEffectiveCapability(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete EffectiveCapability : {}", id);
        effectiveCapabilityService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
