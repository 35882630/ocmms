package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.DashboardChartTypeRepository;
import com.ocmms.cmms.service.DashboardChartTypeQueryService;
import com.ocmms.cmms.service.DashboardChartTypeService;
import com.ocmms.cmms.service.criteria.DashboardChartTypeCriteria;
import com.ocmms.cmms.service.dto.DashboardChartTypeDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.DashboardChartType}.
 */
@RestController
@RequestMapping("/api/dashboard-chart-types")
public class DashboardChartTypeResource {

    private static final Logger LOG = LoggerFactory.getLogger(DashboardChartTypeResource.class);

    private static final String ENTITY_NAME = "dashboardChartType";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final DashboardChartTypeService dashboardChartTypeService;

    private final DashboardChartTypeRepository dashboardChartTypeRepository;

    private final DashboardChartTypeQueryService dashboardChartTypeQueryService;

    public DashboardChartTypeResource(
        DashboardChartTypeService dashboardChartTypeService,
        DashboardChartTypeRepository dashboardChartTypeRepository,
        DashboardChartTypeQueryService dashboardChartTypeQueryService
    ) {
        this.dashboardChartTypeService = dashboardChartTypeService;
        this.dashboardChartTypeRepository = dashboardChartTypeRepository;
        this.dashboardChartTypeQueryService = dashboardChartTypeQueryService;
    }

    /**
     * {@code POST  /dashboard-chart-types} : Create a new dashboardChartType.
     *
     * @param dashboardChartTypeDTO the dashboardChartTypeDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new dashboardChartTypeDTO, or with status {@code 400 (Bad Request)} if the dashboardChartType already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<DashboardChartTypeDTO> createDashboardChartType(@RequestBody DashboardChartTypeDTO dashboardChartTypeDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save DashboardChartType : {}", dashboardChartTypeDTO);
        if (dashboardChartTypeDTO.getId() != null) {
            throw new BadRequestAlertException("A new dashboardChartType cannot already have an ID", ENTITY_NAME, "idexists");
        }
        dashboardChartTypeDTO = dashboardChartTypeService.save(dashboardChartTypeDTO);
        return ResponseEntity.created(new URI("/api/dashboard-chart-types/" + dashboardChartTypeDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, dashboardChartTypeDTO.getId().toString()))
            .body(dashboardChartTypeDTO);
    }

    /**
     * {@code PUT  /dashboard-chart-types/:id} : Updates an existing dashboardChartType.
     *
     * @param id the id of the dashboardChartTypeDTO to save.
     * @param dashboardChartTypeDTO the dashboardChartTypeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated dashboardChartTypeDTO,
     * or with status {@code 400 (Bad Request)} if the dashboardChartTypeDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the dashboardChartTypeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<DashboardChartTypeDTO> updateDashboardChartType(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody DashboardChartTypeDTO dashboardChartTypeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update DashboardChartType : {}, {}", id, dashboardChartTypeDTO);
        if (dashboardChartTypeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, dashboardChartTypeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!dashboardChartTypeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        dashboardChartTypeDTO = dashboardChartTypeService.update(dashboardChartTypeDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, dashboardChartTypeDTO.getId().toString()))
            .body(dashboardChartTypeDTO);
    }

    /**
     * {@code PATCH  /dashboard-chart-types/:id} : Partial updates given fields of an existing dashboardChartType, field will ignore if it is null
     *
     * @param id the id of the dashboardChartTypeDTO to save.
     * @param dashboardChartTypeDTO the dashboardChartTypeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated dashboardChartTypeDTO,
     * or with status {@code 400 (Bad Request)} if the dashboardChartTypeDTO is not valid,
     * or with status {@code 404 (Not Found)} if the dashboardChartTypeDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the dashboardChartTypeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<DashboardChartTypeDTO> partialUpdateDashboardChartType(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody DashboardChartTypeDTO dashboardChartTypeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update DashboardChartType : {}, {}", id, dashboardChartTypeDTO);
        if (dashboardChartTypeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, dashboardChartTypeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!dashboardChartTypeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<DashboardChartTypeDTO> result = dashboardChartTypeService.partialUpdate(dashboardChartTypeDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, dashboardChartTypeDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /dashboard-chart-types} : get all the Dashboard Chart Types.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Dashboard Chart Types in body.
     */
    @GetMapping("")
    public ResponseEntity<List<DashboardChartTypeDTO>> getAllDashboardChartTypes(
        DashboardChartTypeCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get DashboardChartTypes by criteria: {}", criteria);

        Page<DashboardChartTypeDTO> page = dashboardChartTypeQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /dashboard-chart-types/count} : count all the dashboardChartTypes.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countDashboardChartTypes(DashboardChartTypeCriteria criteria) {
        LOG.debug("REST request to count DashboardChartTypes by criteria: {}", criteria);
        return ResponseEntity.ok().body(dashboardChartTypeQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /dashboard-chart-types/:id} : get the "id" dashboardChartType.
     *
     * @param id the id of the dashboardChartTypeDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the dashboardChartTypeDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DashboardChartTypeDTO> getDashboardChartType(@PathVariable("id") Long id) {
        LOG.debug("REST request to get DashboardChartType : {}", id);
        Optional<DashboardChartTypeDTO> dashboardChartTypeDTO = dashboardChartTypeService.findOne(id);
        return ResponseUtil.wrapOrNotFound(dashboardChartTypeDTO);
    }

    /**
     * {@code DELETE  /dashboard-chart-types/:id} : delete the "id" dashboardChartType.
     *
     * @param id the id of the dashboardChartTypeDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDashboardChartType(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete DashboardChartType : {}", id);
        dashboardChartTypeService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
