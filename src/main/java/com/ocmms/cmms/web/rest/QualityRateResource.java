package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.QualityRateRepository;
import com.ocmms.cmms.service.QualityRateQueryService;
import com.ocmms.cmms.service.QualityRateService;
import com.ocmms.cmms.service.criteria.QualityRateCriteria;
import com.ocmms.cmms.service.dto.QualityRateDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.QualityRate}.
 */
@RestController
@RequestMapping("/api/quality-rates")
public class QualityRateResource {

    private static final Logger LOG = LoggerFactory.getLogger(QualityRateResource.class);

    private static final String ENTITY_NAME = "qualityRate";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final QualityRateService qualityRateService;

    private final QualityRateRepository qualityRateRepository;

    private final QualityRateQueryService qualityRateQueryService;

    public QualityRateResource(
        QualityRateService qualityRateService,
        QualityRateRepository qualityRateRepository,
        QualityRateQueryService qualityRateQueryService
    ) {
        this.qualityRateService = qualityRateService;
        this.qualityRateRepository = qualityRateRepository;
        this.qualityRateQueryService = qualityRateQueryService;
    }

    /**
     * {@code POST  /quality-rates} : Create a new qualityRate.
     *
     * @param qualityRateDTO the qualityRateDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new qualityRateDTO, or with status {@code 400 (Bad Request)} if the qualityRate already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<QualityRateDTO> createQualityRate(@RequestBody QualityRateDTO qualityRateDTO) throws URISyntaxException {
        LOG.debug("REST request to save QualityRate : {}", qualityRateDTO);
        if (qualityRateDTO.getId() != null) {
            throw new BadRequestAlertException("A new qualityRate cannot already have an ID", ENTITY_NAME, "idexists");
        }
        qualityRateDTO = qualityRateService.save(qualityRateDTO);
        return ResponseEntity.created(new URI("/api/quality-rates/" + qualityRateDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, qualityRateDTO.getId().toString()))
            .body(qualityRateDTO);
    }

    /**
     * {@code PUT  /quality-rates/:id} : Updates an existing qualityRate.
     *
     * @param id the id of the qualityRateDTO to save.
     * @param qualityRateDTO the qualityRateDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated qualityRateDTO,
     * or with status {@code 400 (Bad Request)} if the qualityRateDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the qualityRateDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<QualityRateDTO> updateQualityRate(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody QualityRateDTO qualityRateDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update QualityRate : {}, {}", id, qualityRateDTO);
        if (qualityRateDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, qualityRateDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!qualityRateRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        qualityRateDTO = qualityRateService.update(qualityRateDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, qualityRateDTO.getId().toString()))
            .body(qualityRateDTO);
    }

    /**
     * {@code PATCH  /quality-rates/:id} : Partial updates given fields of an existing qualityRate, field will ignore if it is null
     *
     * @param id the id of the qualityRateDTO to save.
     * @param qualityRateDTO the qualityRateDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated qualityRateDTO,
     * or with status {@code 400 (Bad Request)} if the qualityRateDTO is not valid,
     * or with status {@code 404 (Not Found)} if the qualityRateDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the qualityRateDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<QualityRateDTO> partialUpdateQualityRate(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody QualityRateDTO qualityRateDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update QualityRate : {}, {}", id, qualityRateDTO);
        if (qualityRateDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, qualityRateDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!qualityRateRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<QualityRateDTO> result = qualityRateService.partialUpdate(qualityRateDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, qualityRateDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /quality-rates} : get all the Quality Rates.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Quality Rates in body.
     */
    @GetMapping("")
    public ResponseEntity<List<QualityRateDTO>> getAllQualityRates(
        QualityRateCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get QualityRates by criteria: {}", criteria);

        Page<QualityRateDTO> page = qualityRateQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /quality-rates/count} : count all the qualityRates.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countQualityRates(QualityRateCriteria criteria) {
        LOG.debug("REST request to count QualityRates by criteria: {}", criteria);
        return ResponseEntity.ok().body(qualityRateQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /quality-rates/:id} : get the "id" qualityRate.
     *
     * @param id the id of the qualityRateDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the qualityRateDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<QualityRateDTO> getQualityRate(@PathVariable("id") Long id) {
        LOG.debug("REST request to get QualityRate : {}", id);
        Optional<QualityRateDTO> qualityRateDTO = qualityRateService.findOne(id);
        return ResponseUtil.wrapOrNotFound(qualityRateDTO);
    }

    /**
     * {@code DELETE  /quality-rates/:id} : delete the "id" qualityRate.
     *
     * @param id the id of the qualityRateDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQualityRate(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete QualityRate : {}", id);
        qualityRateService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
