package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.QualityIssueRepository;
import com.ocmms.cmms.service.QualityIssueQueryService;
import com.ocmms.cmms.service.QualityIssueService;
import com.ocmms.cmms.service.criteria.QualityIssueCriteria;
import com.ocmms.cmms.service.dto.QualityIssueDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.QualityIssue}.
 */
@RestController
@RequestMapping("/api/quality-issues")
public class QualityIssueResource {

    private static final Logger LOG = LoggerFactory.getLogger(QualityIssueResource.class);

    private static final String ENTITY_NAME = "qualityIssue";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final QualityIssueService qualityIssueService;

    private final QualityIssueRepository qualityIssueRepository;

    private final QualityIssueQueryService qualityIssueQueryService;

    public QualityIssueResource(
        QualityIssueService qualityIssueService,
        QualityIssueRepository qualityIssueRepository,
        QualityIssueQueryService qualityIssueQueryService
    ) {
        this.qualityIssueService = qualityIssueService;
        this.qualityIssueRepository = qualityIssueRepository;
        this.qualityIssueQueryService = qualityIssueQueryService;
    }

    /**
     * {@code POST  /quality-issues} : Create a new qualityIssue.
     *
     * @param qualityIssueDTO the qualityIssueDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new qualityIssueDTO, or with status {@code 400 (Bad Request)} if the qualityIssue already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<QualityIssueDTO> createQualityIssue(@RequestBody QualityIssueDTO qualityIssueDTO) throws URISyntaxException {
        LOG.debug("REST request to save QualityIssue : {}", qualityIssueDTO);
        if (qualityIssueDTO.getId() != null) {
            throw new BadRequestAlertException("A new qualityIssue cannot already have an ID", ENTITY_NAME, "idexists");
        }
        qualityIssueDTO = qualityIssueService.save(qualityIssueDTO);
        return ResponseEntity.created(new URI("/api/quality-issues/" + qualityIssueDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, qualityIssueDTO.getId().toString()))
            .body(qualityIssueDTO);
    }

    /**
     * {@code PUT  /quality-issues/:id} : Updates an existing qualityIssue.
     *
     * @param id the id of the qualityIssueDTO to save.
     * @param qualityIssueDTO the qualityIssueDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated qualityIssueDTO,
     * or with status {@code 400 (Bad Request)} if the qualityIssueDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the qualityIssueDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<QualityIssueDTO> updateQualityIssue(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody QualityIssueDTO qualityIssueDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update QualityIssue : {}, {}", id, qualityIssueDTO);
        if (qualityIssueDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, qualityIssueDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!qualityIssueRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        qualityIssueDTO = qualityIssueService.update(qualityIssueDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, qualityIssueDTO.getId().toString()))
            .body(qualityIssueDTO);
    }

    /**
     * {@code PATCH  /quality-issues/:id} : Partial updates given fields of an existing qualityIssue, field will ignore if it is null
     *
     * @param id the id of the qualityIssueDTO to save.
     * @param qualityIssueDTO the qualityIssueDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated qualityIssueDTO,
     * or with status {@code 400 (Bad Request)} if the qualityIssueDTO is not valid,
     * or with status {@code 404 (Not Found)} if the qualityIssueDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the qualityIssueDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<QualityIssueDTO> partialUpdateQualityIssue(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody QualityIssueDTO qualityIssueDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update QualityIssue : {}, {}", id, qualityIssueDTO);
        if (qualityIssueDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, qualityIssueDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!qualityIssueRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<QualityIssueDTO> result = qualityIssueService.partialUpdate(qualityIssueDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, qualityIssueDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /quality-issues} : get all the Quality Issues.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Quality Issues in body.
     */
    @GetMapping("")
    public ResponseEntity<List<QualityIssueDTO>> getAllQualityIssues(
        QualityIssueCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get QualityIssues by criteria: {}", criteria);

        Page<QualityIssueDTO> page = qualityIssueQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /quality-issues/count} : count all the qualityIssues.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countQualityIssues(QualityIssueCriteria criteria) {
        LOG.debug("REST request to count QualityIssues by criteria: {}", criteria);
        return ResponseEntity.ok().body(qualityIssueQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /quality-issues/:id} : get the "id" qualityIssue.
     *
     * @param id the id of the qualityIssueDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the qualityIssueDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<QualityIssueDTO> getQualityIssue(@PathVariable("id") Long id) {
        LOG.debug("REST request to get QualityIssue : {}", id);
        Optional<QualityIssueDTO> qualityIssueDTO = qualityIssueService.findOne(id);
        return ResponseUtil.wrapOrNotFound(qualityIssueDTO);
    }

    /**
     * {@code DELETE  /quality-issues/:id} : delete the "id" qualityIssue.
     *
     * @param id the id of the qualityIssueDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQualityIssue(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete QualityIssue : {}", id);
        qualityIssueService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
