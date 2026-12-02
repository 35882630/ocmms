package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.AbcIndicatorRepository;
import com.ocmms.cmms.service.AbcIndicatorQueryService;
import com.ocmms.cmms.service.AbcIndicatorService;
import com.ocmms.cmms.service.criteria.AbcIndicatorCriteria;
import com.ocmms.cmms.service.dto.AbcIndicatorDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.AbcIndicator}.
 */
@RestController
@RequestMapping("/api/abc-indicators")
public class AbcIndicatorResource {

    private static final Logger LOG = LoggerFactory.getLogger(AbcIndicatorResource.class);

    private static final String ENTITY_NAME = "abcIndicator";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final AbcIndicatorService abcIndicatorService;

    private final AbcIndicatorRepository abcIndicatorRepository;

    private final AbcIndicatorQueryService abcIndicatorQueryService;

    public AbcIndicatorResource(
        AbcIndicatorService abcIndicatorService,
        AbcIndicatorRepository abcIndicatorRepository,
        AbcIndicatorQueryService abcIndicatorQueryService
    ) {
        this.abcIndicatorService = abcIndicatorService;
        this.abcIndicatorRepository = abcIndicatorRepository;
        this.abcIndicatorQueryService = abcIndicatorQueryService;
    }

    /**
     * {@code POST  /abc-indicators} : Create a new abcIndicator.
     *
     * @param abcIndicatorDTO the abcIndicatorDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new abcIndicatorDTO, or with status {@code 400 (Bad Request)} if the abcIndicator already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<AbcIndicatorDTO> createAbcIndicator(@RequestBody AbcIndicatorDTO abcIndicatorDTO) throws URISyntaxException {
        LOG.debug("REST request to save AbcIndicator : {}", abcIndicatorDTO);
        if (abcIndicatorDTO.getId() != null) {
            throw new BadRequestAlertException("A new abcIndicator cannot already have an ID", ENTITY_NAME, "idexists");
        }
        abcIndicatorDTO = abcIndicatorService.save(abcIndicatorDTO);
        return ResponseEntity.created(new URI("/api/abc-indicators/" + abcIndicatorDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, abcIndicatorDTO.getId().toString()))
            .body(abcIndicatorDTO);
    }

    /**
     * {@code PUT  /abc-indicators/:id} : Updates an existing abcIndicator.
     *
     * @param id the id of the abcIndicatorDTO to save.
     * @param abcIndicatorDTO the abcIndicatorDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated abcIndicatorDTO,
     * or with status {@code 400 (Bad Request)} if the abcIndicatorDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the abcIndicatorDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<AbcIndicatorDTO> updateAbcIndicator(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody AbcIndicatorDTO abcIndicatorDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update AbcIndicator : {}, {}", id, abcIndicatorDTO);
        if (abcIndicatorDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, abcIndicatorDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!abcIndicatorRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        abcIndicatorDTO = abcIndicatorService.update(abcIndicatorDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, abcIndicatorDTO.getId().toString()))
            .body(abcIndicatorDTO);
    }

    /**
     * {@code PATCH  /abc-indicators/:id} : Partial updates given fields of an existing abcIndicator, field will ignore if it is null
     *
     * @param id the id of the abcIndicatorDTO to save.
     * @param abcIndicatorDTO the abcIndicatorDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated abcIndicatorDTO,
     * or with status {@code 400 (Bad Request)} if the abcIndicatorDTO is not valid,
     * or with status {@code 404 (Not Found)} if the abcIndicatorDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the abcIndicatorDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<AbcIndicatorDTO> partialUpdateAbcIndicator(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody AbcIndicatorDTO abcIndicatorDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update AbcIndicator : {}, {}", id, abcIndicatorDTO);
        if (abcIndicatorDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, abcIndicatorDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!abcIndicatorRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AbcIndicatorDTO> result = abcIndicatorService.partialUpdate(abcIndicatorDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, abcIndicatorDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /abc-indicators} : get all the Abc Indicators.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Abc Indicators in body.
     */
    @GetMapping("")
    public ResponseEntity<List<AbcIndicatorDTO>> getAllAbcIndicators(
        AbcIndicatorCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get AbcIndicators by criteria: {}", criteria);

        Page<AbcIndicatorDTO> page = abcIndicatorQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /abc-indicators/count} : count all the abcIndicators.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countAbcIndicators(AbcIndicatorCriteria criteria) {
        LOG.debug("REST request to count AbcIndicators by criteria: {}", criteria);
        return ResponseEntity.ok().body(abcIndicatorQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /abc-indicators/:id} : get the "id" abcIndicator.
     *
     * @param id the id of the abcIndicatorDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the abcIndicatorDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<AbcIndicatorDTO> getAbcIndicator(@PathVariable("id") Long id) {
        LOG.debug("REST request to get AbcIndicator : {}", id);
        Optional<AbcIndicatorDTO> abcIndicatorDTO = abcIndicatorService.findOne(id);
        return ResponseUtil.wrapOrNotFound(abcIndicatorDTO);
    }

    /**
     * {@code DELETE  /abc-indicators/:id} : delete the "id" abcIndicator.
     *
     * @param id the id of the abcIndicatorDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAbcIndicator(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete AbcIndicator : {}", id);
        abcIndicatorService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
