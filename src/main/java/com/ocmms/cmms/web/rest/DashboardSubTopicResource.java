package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.DashboardSubTopicRepository;
import com.ocmms.cmms.service.DashboardSubTopicQueryService;
import com.ocmms.cmms.service.DashboardSubTopicService;
import com.ocmms.cmms.service.criteria.DashboardSubTopicCriteria;
import com.ocmms.cmms.service.dto.DashboardSubTopicDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.DashboardSubTopic}.
 */
@RestController
@RequestMapping("/api/dashboard-sub-topics")
public class DashboardSubTopicResource {

    private static final Logger LOG = LoggerFactory.getLogger(DashboardSubTopicResource.class);

    private static final String ENTITY_NAME = "dashboardSubTopic";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final DashboardSubTopicService dashboardSubTopicService;

    private final DashboardSubTopicRepository dashboardSubTopicRepository;

    private final DashboardSubTopicQueryService dashboardSubTopicQueryService;

    public DashboardSubTopicResource(
        DashboardSubTopicService dashboardSubTopicService,
        DashboardSubTopicRepository dashboardSubTopicRepository,
        DashboardSubTopicQueryService dashboardSubTopicQueryService
    ) {
        this.dashboardSubTopicService = dashboardSubTopicService;
        this.dashboardSubTopicRepository = dashboardSubTopicRepository;
        this.dashboardSubTopicQueryService = dashboardSubTopicQueryService;
    }

    /**
     * {@code POST  /dashboard-sub-topics} : Create a new dashboardSubTopic.
     *
     * @param dashboardSubTopicDTO the dashboardSubTopicDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new dashboardSubTopicDTO, or with status {@code 400 (Bad Request)} if the dashboardSubTopic already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<DashboardSubTopicDTO> createDashboardSubTopic(@RequestBody DashboardSubTopicDTO dashboardSubTopicDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save DashboardSubTopic : {}", dashboardSubTopicDTO);
        if (dashboardSubTopicDTO.getId() != null) {
            throw new BadRequestAlertException("A new dashboardSubTopic cannot already have an ID", ENTITY_NAME, "idexists");
        }
        dashboardSubTopicDTO = dashboardSubTopicService.save(dashboardSubTopicDTO);
        return ResponseEntity.created(new URI("/api/dashboard-sub-topics/" + dashboardSubTopicDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, dashboardSubTopicDTO.getId().toString()))
            .body(dashboardSubTopicDTO);
    }

    /**
     * {@code PUT  /dashboard-sub-topics/:id} : Updates an existing dashboardSubTopic.
     *
     * @param id the id of the dashboardSubTopicDTO to save.
     * @param dashboardSubTopicDTO the dashboardSubTopicDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated dashboardSubTopicDTO,
     * or with status {@code 400 (Bad Request)} if the dashboardSubTopicDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the dashboardSubTopicDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<DashboardSubTopicDTO> updateDashboardSubTopic(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody DashboardSubTopicDTO dashboardSubTopicDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update DashboardSubTopic : {}, {}", id, dashboardSubTopicDTO);
        if (dashboardSubTopicDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, dashboardSubTopicDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!dashboardSubTopicRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        dashboardSubTopicDTO = dashboardSubTopicService.update(dashboardSubTopicDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, dashboardSubTopicDTO.getId().toString()))
            .body(dashboardSubTopicDTO);
    }

    /**
     * {@code PATCH  /dashboard-sub-topics/:id} : Partial updates given fields of an existing dashboardSubTopic, field will ignore if it is null
     *
     * @param id the id of the dashboardSubTopicDTO to save.
     * @param dashboardSubTopicDTO the dashboardSubTopicDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated dashboardSubTopicDTO,
     * or with status {@code 400 (Bad Request)} if the dashboardSubTopicDTO is not valid,
     * or with status {@code 404 (Not Found)} if the dashboardSubTopicDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the dashboardSubTopicDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<DashboardSubTopicDTO> partialUpdateDashboardSubTopic(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody DashboardSubTopicDTO dashboardSubTopicDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update DashboardSubTopic : {}, {}", id, dashboardSubTopicDTO);
        if (dashboardSubTopicDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, dashboardSubTopicDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!dashboardSubTopicRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<DashboardSubTopicDTO> result = dashboardSubTopicService.partialUpdate(dashboardSubTopicDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, dashboardSubTopicDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /dashboard-sub-topics} : get all the Dashboard Sub Topics.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Dashboard Sub Topics in body.
     */
    @GetMapping("")
    public ResponseEntity<List<DashboardSubTopicDTO>> getAllDashboardSubTopics(
        DashboardSubTopicCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get DashboardSubTopics by criteria: {}", criteria);

        Page<DashboardSubTopicDTO> page = dashboardSubTopicQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /dashboard-sub-topics/count} : count all the dashboardSubTopics.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countDashboardSubTopics(DashboardSubTopicCriteria criteria) {
        LOG.debug("REST request to count DashboardSubTopics by criteria: {}", criteria);
        return ResponseEntity.ok().body(dashboardSubTopicQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /dashboard-sub-topics/:id} : get the "id" dashboardSubTopic.
     *
     * @param id the id of the dashboardSubTopicDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the dashboardSubTopicDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DashboardSubTopicDTO> getDashboardSubTopic(@PathVariable("id") Long id) {
        LOG.debug("REST request to get DashboardSubTopic : {}", id);
        Optional<DashboardSubTopicDTO> dashboardSubTopicDTO = dashboardSubTopicService.findOne(id);
        return ResponseUtil.wrapOrNotFound(dashboardSubTopicDTO);
    }

    /**
     * {@code DELETE  /dashboard-sub-topics/:id} : delete the "id" dashboardSubTopic.
     *
     * @param id the id of the dashboardSubTopicDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDashboardSubTopic(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete DashboardSubTopic : {}", id);
        dashboardSubTopicService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
