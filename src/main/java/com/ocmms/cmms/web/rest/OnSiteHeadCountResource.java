package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.OnSiteHeadCountRepository;
import com.ocmms.cmms.service.OnSiteHeadCountQueryService;
import com.ocmms.cmms.service.OnSiteHeadCountService;
import com.ocmms.cmms.service.criteria.OnSiteHeadCountCriteria;
import com.ocmms.cmms.service.dto.OnSiteHeadCountDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.OnSiteHeadCount}.
 */
@RestController
@RequestMapping("/api/on-site-head-counts")
public class OnSiteHeadCountResource {

    private static final Logger LOG = LoggerFactory.getLogger(OnSiteHeadCountResource.class);

    private static final String ENTITY_NAME = "onSiteHeadCount";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final OnSiteHeadCountService onSiteHeadCountService;

    private final OnSiteHeadCountRepository onSiteHeadCountRepository;

    private final OnSiteHeadCountQueryService onSiteHeadCountQueryService;

    public OnSiteHeadCountResource(
        OnSiteHeadCountService onSiteHeadCountService,
        OnSiteHeadCountRepository onSiteHeadCountRepository,
        OnSiteHeadCountQueryService onSiteHeadCountQueryService
    ) {
        this.onSiteHeadCountService = onSiteHeadCountService;
        this.onSiteHeadCountRepository = onSiteHeadCountRepository;
        this.onSiteHeadCountQueryService = onSiteHeadCountQueryService;
    }

    /**
     * {@code POST  /on-site-head-counts} : Create a new onSiteHeadCount.
     *
     * @param onSiteHeadCountDTO the onSiteHeadCountDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new onSiteHeadCountDTO, or with status {@code 400 (Bad Request)} if the onSiteHeadCount already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<OnSiteHeadCountDTO> createOnSiteHeadCount(@Valid @RequestBody OnSiteHeadCountDTO onSiteHeadCountDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save OnSiteHeadCount : {}", onSiteHeadCountDTO);
        if (onSiteHeadCountDTO.getId() != null) {
            throw new BadRequestAlertException("A new onSiteHeadCount cannot already have an ID", ENTITY_NAME, "idexists");
        }
        onSiteHeadCountDTO = onSiteHeadCountService.save(onSiteHeadCountDTO);
        return ResponseEntity.created(new URI("/api/on-site-head-counts/" + onSiteHeadCountDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, onSiteHeadCountDTO.getId().toString()))
            .body(onSiteHeadCountDTO);
    }

    /**
     * {@code PUT  /on-site-head-counts/:id} : Updates an existing onSiteHeadCount.
     *
     * @param id the id of the onSiteHeadCountDTO to save.
     * @param onSiteHeadCountDTO the onSiteHeadCountDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated onSiteHeadCountDTO,
     * or with status {@code 400 (Bad Request)} if the onSiteHeadCountDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the onSiteHeadCountDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<OnSiteHeadCountDTO> updateOnSiteHeadCount(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody OnSiteHeadCountDTO onSiteHeadCountDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update OnSiteHeadCount : {}, {}", id, onSiteHeadCountDTO);
        if (onSiteHeadCountDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, onSiteHeadCountDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!onSiteHeadCountRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        onSiteHeadCountDTO = onSiteHeadCountService.update(onSiteHeadCountDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, onSiteHeadCountDTO.getId().toString()))
            .body(onSiteHeadCountDTO);
    }

    /**
     * {@code PATCH  /on-site-head-counts/:id} : Partial updates given fields of an existing onSiteHeadCount, field will ignore if it is null
     *
     * @param id the id of the onSiteHeadCountDTO to save.
     * @param onSiteHeadCountDTO the onSiteHeadCountDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated onSiteHeadCountDTO,
     * or with status {@code 400 (Bad Request)} if the onSiteHeadCountDTO is not valid,
     * or with status {@code 404 (Not Found)} if the onSiteHeadCountDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the onSiteHeadCountDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<OnSiteHeadCountDTO> partialUpdateOnSiteHeadCount(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody OnSiteHeadCountDTO onSiteHeadCountDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update OnSiteHeadCount : {}, {}", id, onSiteHeadCountDTO);
        if (onSiteHeadCountDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, onSiteHeadCountDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!onSiteHeadCountRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<OnSiteHeadCountDTO> result = onSiteHeadCountService.partialUpdate(onSiteHeadCountDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, onSiteHeadCountDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /on-site-head-counts} : get all the On Site Head Counts.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of On Site Head Counts in body.
     */
    @GetMapping("")
    public ResponseEntity<List<OnSiteHeadCountDTO>> getAllOnSiteHeadCounts(
        OnSiteHeadCountCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get OnSiteHeadCounts by criteria: {}", criteria);

        Page<OnSiteHeadCountDTO> page = onSiteHeadCountQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /on-site-head-counts/count} : count all the onSiteHeadCounts.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countOnSiteHeadCounts(OnSiteHeadCountCriteria criteria) {
        LOG.debug("REST request to count OnSiteHeadCounts by criteria: {}", criteria);
        return ResponseEntity.ok().body(onSiteHeadCountQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /on-site-head-counts/:id} : get the "id" onSiteHeadCount.
     *
     * @param id the id of the onSiteHeadCountDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the onSiteHeadCountDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<OnSiteHeadCountDTO> getOnSiteHeadCount(@PathVariable("id") Long id) {
        LOG.debug("REST request to get OnSiteHeadCount : {}", id);
        Optional<OnSiteHeadCountDTO> onSiteHeadCountDTO = onSiteHeadCountService.findOne(id);
        return ResponseUtil.wrapOrNotFound(onSiteHeadCountDTO);
    }

    /**
     * {@code DELETE  /on-site-head-counts/:id} : delete the "id" onSiteHeadCount.
     *
     * @param id the id of the onSiteHeadCountDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOnSiteHeadCount(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete OnSiteHeadCount : {}", id);
        onSiteHeadCountService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
