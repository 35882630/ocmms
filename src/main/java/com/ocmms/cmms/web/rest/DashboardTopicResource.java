package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.DashboardTopicRepository;
import com.ocmms.cmms.service.DashboardTopicQueryService;
import com.ocmms.cmms.service.DashboardTopicService;
import com.ocmms.cmms.service.criteria.DashboardTopicCriteria;
import com.ocmms.cmms.service.dto.DashboardTopicDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.DashboardTopic}.
 */
@RestController
@RequestMapping("/api/dashboard-topics")
public class DashboardTopicResource {

    private static final Logger LOG = LoggerFactory.getLogger(DashboardTopicResource.class);

    private static final String ENTITY_NAME = "dashboardTopic";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final DashboardTopicService dashboardTopicService;

    private final DashboardTopicRepository dashboardTopicRepository;

    private final DashboardTopicQueryService dashboardTopicQueryService;

    public DashboardTopicResource(
        DashboardTopicService dashboardTopicService,
        DashboardTopicRepository dashboardTopicRepository,
        DashboardTopicQueryService dashboardTopicQueryService
    ) {
        this.dashboardTopicService = dashboardTopicService;
        this.dashboardTopicRepository = dashboardTopicRepository;
        this.dashboardTopicQueryService = dashboardTopicQueryService;
    }

    /**
     * {@code POST  /dashboard-topics} : Create a new dashboardTopic.
     *
     * @param dashboardTopicDTO the dashboardTopicDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new dashboardTopicDTO, or with status {@code 400 (Bad Request)} if the dashboardTopic already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<DashboardTopicDTO> createDashboardTopic(@RequestBody DashboardTopicDTO dashboardTopicDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save DashboardTopic : {}", dashboardTopicDTO);
        if (dashboardTopicDTO.getId() != null) {
            throw new BadRequestAlertException("A new dashboardTopic cannot already have an ID", ENTITY_NAME, "idexists");
        }
        dashboardTopicDTO = dashboardTopicService.save(dashboardTopicDTO);
        return ResponseEntity.created(new URI("/api/dashboard-topics/" + dashboardTopicDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, dashboardTopicDTO.getId().toString()))
            .body(dashboardTopicDTO);
    }

    /**
     * {@code PUT  /dashboard-topics/:id} : Updates an existing dashboardTopic.
     *
     * @param id the id of the dashboardTopicDTO to save.
     * @param dashboardTopicDTO the dashboardTopicDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated dashboardTopicDTO,
     * or with status {@code 400 (Bad Request)} if the dashboardTopicDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the dashboardTopicDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<DashboardTopicDTO> updateDashboardTopic(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody DashboardTopicDTO dashboardTopicDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update DashboardTopic : {}, {}", id, dashboardTopicDTO);
        if (dashboardTopicDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, dashboardTopicDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!dashboardTopicRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        dashboardTopicDTO = dashboardTopicService.update(dashboardTopicDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, dashboardTopicDTO.getId().toString()))
            .body(dashboardTopicDTO);
    }

    /**
     * {@code PATCH  /dashboard-topics/:id} : Partial updates given fields of an existing dashboardTopic, field will ignore if it is null
     *
     * @param id the id of the dashboardTopicDTO to save.
     * @param dashboardTopicDTO the dashboardTopicDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated dashboardTopicDTO,
     * or with status {@code 400 (Bad Request)} if the dashboardTopicDTO is not valid,
     * or with status {@code 404 (Not Found)} if the dashboardTopicDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the dashboardTopicDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<DashboardTopicDTO> partialUpdateDashboardTopic(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody DashboardTopicDTO dashboardTopicDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update DashboardTopic : {}, {}", id, dashboardTopicDTO);
        if (dashboardTopicDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, dashboardTopicDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!dashboardTopicRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<DashboardTopicDTO> result = dashboardTopicService.partialUpdate(dashboardTopicDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, dashboardTopicDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /dashboard-topics} : get all the Dashboard Topics.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Dashboard Topics in body.
     */
    @GetMapping("")
    public ResponseEntity<List<DashboardTopicDTO>> getAllDashboardTopics(
        DashboardTopicCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get DashboardTopics by criteria: {}", criteria);

        Page<DashboardTopicDTO> page = dashboardTopicQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /dashboard-topics/count} : count all the dashboardTopics.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countDashboardTopics(DashboardTopicCriteria criteria) {
        LOG.debug("REST request to count DashboardTopics by criteria: {}", criteria);
        return ResponseEntity.ok().body(dashboardTopicQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /dashboard-topics/:id} : get the "id" dashboardTopic.
     *
     * @param id the id of the dashboardTopicDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the dashboardTopicDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DashboardTopicDTO> getDashboardTopic(@PathVariable("id") Long id) {
        LOG.debug("REST request to get DashboardTopic : {}", id);
        Optional<DashboardTopicDTO> dashboardTopicDTO = dashboardTopicService.findOne(id);
        return ResponseUtil.wrapOrNotFound(dashboardTopicDTO);
    }

    /**
     * {@code DELETE  /dashboard-topics/:id} : delete the "id" dashboardTopic.
     *
     * @param id the id of the dashboardTopicDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDashboardTopic(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete DashboardTopic : {}", id);
        dashboardTopicService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
