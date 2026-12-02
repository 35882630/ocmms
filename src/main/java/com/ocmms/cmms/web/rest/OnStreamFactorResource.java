package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.OnStreamFactorRepository;
import com.ocmms.cmms.service.OnStreamFactorQueryService;
import com.ocmms.cmms.service.OnStreamFactorService;
import com.ocmms.cmms.service.criteria.OnStreamFactorCriteria;
import com.ocmms.cmms.service.dto.OnStreamFactorDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.OnStreamFactor}.
 */
@RestController
@RequestMapping("/api/on-stream-factors")
public class OnStreamFactorResource {

    private static final Logger LOG = LoggerFactory.getLogger(OnStreamFactorResource.class);

    private static final String ENTITY_NAME = "onStreamFactor";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final OnStreamFactorService onStreamFactorService;

    private final OnStreamFactorRepository onStreamFactorRepository;

    private final OnStreamFactorQueryService onStreamFactorQueryService;

    public OnStreamFactorResource(
        OnStreamFactorService onStreamFactorService,
        OnStreamFactorRepository onStreamFactorRepository,
        OnStreamFactorQueryService onStreamFactorQueryService
    ) {
        this.onStreamFactorService = onStreamFactorService;
        this.onStreamFactorRepository = onStreamFactorRepository;
        this.onStreamFactorQueryService = onStreamFactorQueryService;
    }

    /**
     * {@code POST  /on-stream-factors} : Create a new onStreamFactor.
     *
     * @param onStreamFactorDTO the onStreamFactorDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new onStreamFactorDTO, or with status {@code 400 (Bad Request)} if the onStreamFactor already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<OnStreamFactorDTO> createOnStreamFactor(@RequestBody OnStreamFactorDTO onStreamFactorDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save OnStreamFactor : {}", onStreamFactorDTO);
        if (onStreamFactorDTO.getId() != null) {
            throw new BadRequestAlertException("A new onStreamFactor cannot already have an ID", ENTITY_NAME, "idexists");
        }
        onStreamFactorDTO = onStreamFactorService.save(onStreamFactorDTO);
        return ResponseEntity.created(new URI("/api/on-stream-factors/" + onStreamFactorDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, onStreamFactorDTO.getId().toString()))
            .body(onStreamFactorDTO);
    }

    /**
     * {@code PUT  /on-stream-factors/:id} : Updates an existing onStreamFactor.
     *
     * @param id the id of the onStreamFactorDTO to save.
     * @param onStreamFactorDTO the onStreamFactorDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated onStreamFactorDTO,
     * or with status {@code 400 (Bad Request)} if the onStreamFactorDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the onStreamFactorDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<OnStreamFactorDTO> updateOnStreamFactor(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody OnStreamFactorDTO onStreamFactorDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update OnStreamFactor : {}, {}", id, onStreamFactorDTO);
        if (onStreamFactorDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, onStreamFactorDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!onStreamFactorRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        onStreamFactorDTO = onStreamFactorService.update(onStreamFactorDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, onStreamFactorDTO.getId().toString()))
            .body(onStreamFactorDTO);
    }

    /**
     * {@code PATCH  /on-stream-factors/:id} : Partial updates given fields of an existing onStreamFactor, field will ignore if it is null
     *
     * @param id the id of the onStreamFactorDTO to save.
     * @param onStreamFactorDTO the onStreamFactorDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated onStreamFactorDTO,
     * or with status {@code 400 (Bad Request)} if the onStreamFactorDTO is not valid,
     * or with status {@code 404 (Not Found)} if the onStreamFactorDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the onStreamFactorDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<OnStreamFactorDTO> partialUpdateOnStreamFactor(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody OnStreamFactorDTO onStreamFactorDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update OnStreamFactor : {}, {}", id, onStreamFactorDTO);
        if (onStreamFactorDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, onStreamFactorDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!onStreamFactorRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<OnStreamFactorDTO> result = onStreamFactorService.partialUpdate(onStreamFactorDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, onStreamFactorDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /on-stream-factors} : get all the On Stream Factors.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of On Stream Factors in body.
     */
    @GetMapping("")
    public ResponseEntity<List<OnStreamFactorDTO>> getAllOnStreamFactors(
        OnStreamFactorCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get OnStreamFactors by criteria: {}", criteria);

        Page<OnStreamFactorDTO> page = onStreamFactorQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /on-stream-factors/count} : count all the onStreamFactors.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countOnStreamFactors(OnStreamFactorCriteria criteria) {
        LOG.debug("REST request to count OnStreamFactors by criteria: {}", criteria);
        return ResponseEntity.ok().body(onStreamFactorQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /on-stream-factors/:id} : get the "id" onStreamFactor.
     *
     * @param id the id of the onStreamFactorDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the onStreamFactorDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<OnStreamFactorDTO> getOnStreamFactor(@PathVariable("id") Long id) {
        LOG.debug("REST request to get OnStreamFactor : {}", id);
        Optional<OnStreamFactorDTO> onStreamFactorDTO = onStreamFactorService.findOne(id);
        return ResponseUtil.wrapOrNotFound(onStreamFactorDTO);
    }

    /**
     * {@code DELETE  /on-stream-factors/:id} : delete the "id" onStreamFactor.
     *
     * @param id the id of the onStreamFactorDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOnStreamFactor(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete OnStreamFactor : {}", id);
        onStreamFactorService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
