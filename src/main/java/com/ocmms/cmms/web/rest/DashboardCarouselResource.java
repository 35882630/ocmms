package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.DashboardCarouselRepository;
import com.ocmms.cmms.service.DashboardCarouselQueryService;
import com.ocmms.cmms.service.DashboardCarouselService;
import com.ocmms.cmms.service.criteria.DashboardCarouselCriteria;
import com.ocmms.cmms.service.dto.DashboardCarouselDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.DashboardCarousel}.
 */
@RestController
@RequestMapping("/api/dashboard-carousels")
public class DashboardCarouselResource {

    private static final Logger LOG = LoggerFactory.getLogger(DashboardCarouselResource.class);

    private static final String ENTITY_NAME = "dashboardCarousel";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final DashboardCarouselService dashboardCarouselService;

    private final DashboardCarouselRepository dashboardCarouselRepository;

    private final DashboardCarouselQueryService dashboardCarouselQueryService;

    public DashboardCarouselResource(
        DashboardCarouselService dashboardCarouselService,
        DashboardCarouselRepository dashboardCarouselRepository,
        DashboardCarouselQueryService dashboardCarouselQueryService
    ) {
        this.dashboardCarouselService = dashboardCarouselService;
        this.dashboardCarouselRepository = dashboardCarouselRepository;
        this.dashboardCarouselQueryService = dashboardCarouselQueryService;
    }

    /**
     * {@code POST  /dashboard-carousels} : Create a new dashboardCarousel.
     *
     * @param dashboardCarouselDTO the dashboardCarouselDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new dashboardCarouselDTO, or with status {@code 400 (Bad Request)} if the dashboardCarousel already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<DashboardCarouselDTO> createDashboardCarousel(@RequestBody DashboardCarouselDTO dashboardCarouselDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save DashboardCarousel : {}", dashboardCarouselDTO);
        if (dashboardCarouselDTO.getId() != null) {
            throw new BadRequestAlertException("A new dashboardCarousel cannot already have an ID", ENTITY_NAME, "idexists");
        }
        dashboardCarouselDTO = dashboardCarouselService.save(dashboardCarouselDTO);
        return ResponseEntity.created(new URI("/api/dashboard-carousels/" + dashboardCarouselDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, dashboardCarouselDTO.getId().toString()))
            .body(dashboardCarouselDTO);
    }

    /**
     * {@code PUT  /dashboard-carousels/:id} : Updates an existing dashboardCarousel.
     *
     * @param id the id of the dashboardCarouselDTO to save.
     * @param dashboardCarouselDTO the dashboardCarouselDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated dashboardCarouselDTO,
     * or with status {@code 400 (Bad Request)} if the dashboardCarouselDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the dashboardCarouselDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<DashboardCarouselDTO> updateDashboardCarousel(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody DashboardCarouselDTO dashboardCarouselDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update DashboardCarousel : {}, {}", id, dashboardCarouselDTO);
        if (dashboardCarouselDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, dashboardCarouselDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!dashboardCarouselRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        dashboardCarouselDTO = dashboardCarouselService.update(dashboardCarouselDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, dashboardCarouselDTO.getId().toString()))
            .body(dashboardCarouselDTO);
    }

    /**
     * {@code PATCH  /dashboard-carousels/:id} : Partial updates given fields of an existing dashboardCarousel, field will ignore if it is null
     *
     * @param id the id of the dashboardCarouselDTO to save.
     * @param dashboardCarouselDTO the dashboardCarouselDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated dashboardCarouselDTO,
     * or with status {@code 400 (Bad Request)} if the dashboardCarouselDTO is not valid,
     * or with status {@code 404 (Not Found)} if the dashboardCarouselDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the dashboardCarouselDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<DashboardCarouselDTO> partialUpdateDashboardCarousel(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody DashboardCarouselDTO dashboardCarouselDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update DashboardCarousel : {}, {}", id, dashboardCarouselDTO);
        if (dashboardCarouselDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, dashboardCarouselDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!dashboardCarouselRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<DashboardCarouselDTO> result = dashboardCarouselService.partialUpdate(dashboardCarouselDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, dashboardCarouselDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /dashboard-carousels} : get all the Dashboard Carousels.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Dashboard Carousels in body.
     */
    @GetMapping("")
    public ResponseEntity<List<DashboardCarouselDTO>> getAllDashboardCarousels(
        DashboardCarouselCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get DashboardCarousels by criteria: {}", criteria);

        Page<DashboardCarouselDTO> page = dashboardCarouselQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /dashboard-carousels/count} : count all the dashboardCarousels.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countDashboardCarousels(DashboardCarouselCriteria criteria) {
        LOG.debug("REST request to count DashboardCarousels by criteria: {}", criteria);
        return ResponseEntity.ok().body(dashboardCarouselQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /dashboard-carousels/:id} : get the "id" dashboardCarousel.
     *
     * @param id the id of the dashboardCarouselDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the dashboardCarouselDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DashboardCarouselDTO> getDashboardCarousel(@PathVariable("id") Long id) {
        LOG.debug("REST request to get DashboardCarousel : {}", id);
        Optional<DashboardCarouselDTO> dashboardCarouselDTO = dashboardCarouselService.findOne(id);
        return ResponseUtil.wrapOrNotFound(dashboardCarouselDTO);
    }

    /**
     * {@code DELETE  /dashboard-carousels/:id} : delete the "id" dashboardCarousel.
     *
     * @param id the id of the dashboardCarouselDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDashboardCarousel(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete DashboardCarousel : {}", id);
        dashboardCarouselService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
