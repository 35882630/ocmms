package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.DashboardPeriodTypeRepository;
import com.ocmms.cmms.service.DashboardPeriodTypeQueryService;
import com.ocmms.cmms.service.DashboardPeriodTypeService;
import com.ocmms.cmms.service.criteria.DashboardPeriodTypeCriteria;
import com.ocmms.cmms.service.dto.DashboardPeriodTypeDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.DashboardPeriodType}.
 */
@RestController
@RequestMapping("/api/dashboard-period-types")
public class DashboardPeriodTypeResource {

    private static final Logger LOG = LoggerFactory.getLogger(DashboardPeriodTypeResource.class);

    private static final String ENTITY_NAME = "dashboardPeriodType";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final DashboardPeriodTypeService dashboardPeriodTypeService;

    private final DashboardPeriodTypeRepository dashboardPeriodTypeRepository;

    private final DashboardPeriodTypeQueryService dashboardPeriodTypeQueryService;

    public DashboardPeriodTypeResource(
        DashboardPeriodTypeService dashboardPeriodTypeService,
        DashboardPeriodTypeRepository dashboardPeriodTypeRepository,
        DashboardPeriodTypeQueryService dashboardPeriodTypeQueryService
    ) {
        this.dashboardPeriodTypeService = dashboardPeriodTypeService;
        this.dashboardPeriodTypeRepository = dashboardPeriodTypeRepository;
        this.dashboardPeriodTypeQueryService = dashboardPeriodTypeQueryService;
    }

    /**
     * {@code POST  /dashboard-period-types} : Create a new dashboardPeriodType.
     *
     * @param dashboardPeriodTypeDTO the dashboardPeriodTypeDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new dashboardPeriodTypeDTO, or with status {@code 400 (Bad Request)} if the dashboardPeriodType already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<DashboardPeriodTypeDTO> createDashboardPeriodType(@RequestBody DashboardPeriodTypeDTO dashboardPeriodTypeDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save DashboardPeriodType : {}", dashboardPeriodTypeDTO);
        if (dashboardPeriodTypeDTO.getId() != null) {
            throw new BadRequestAlertException("A new dashboardPeriodType cannot already have an ID", ENTITY_NAME, "idexists");
        }
        dashboardPeriodTypeDTO = dashboardPeriodTypeService.save(dashboardPeriodTypeDTO);
        return ResponseEntity.created(new URI("/api/dashboard-period-types/" + dashboardPeriodTypeDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, dashboardPeriodTypeDTO.getId().toString()))
            .body(dashboardPeriodTypeDTO);
    }

    /**
     * {@code PUT  /dashboard-period-types/:id} : Updates an existing dashboardPeriodType.
     *
     * @param id the id of the dashboardPeriodTypeDTO to save.
     * @param dashboardPeriodTypeDTO the dashboardPeriodTypeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated dashboardPeriodTypeDTO,
     * or with status {@code 400 (Bad Request)} if the dashboardPeriodTypeDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the dashboardPeriodTypeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<DashboardPeriodTypeDTO> updateDashboardPeriodType(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody DashboardPeriodTypeDTO dashboardPeriodTypeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update DashboardPeriodType : {}, {}", id, dashboardPeriodTypeDTO);
        if (dashboardPeriodTypeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, dashboardPeriodTypeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!dashboardPeriodTypeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        dashboardPeriodTypeDTO = dashboardPeriodTypeService.update(dashboardPeriodTypeDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, dashboardPeriodTypeDTO.getId().toString()))
            .body(dashboardPeriodTypeDTO);
    }

    /**
     * {@code PATCH  /dashboard-period-types/:id} : Partial updates given fields of an existing dashboardPeriodType, field will ignore if it is null
     *
     * @param id the id of the dashboardPeriodTypeDTO to save.
     * @param dashboardPeriodTypeDTO the dashboardPeriodTypeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated dashboardPeriodTypeDTO,
     * or with status {@code 400 (Bad Request)} if the dashboardPeriodTypeDTO is not valid,
     * or with status {@code 404 (Not Found)} if the dashboardPeriodTypeDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the dashboardPeriodTypeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<DashboardPeriodTypeDTO> partialUpdateDashboardPeriodType(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody DashboardPeriodTypeDTO dashboardPeriodTypeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update DashboardPeriodType : {}, {}", id, dashboardPeriodTypeDTO);
        if (dashboardPeriodTypeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, dashboardPeriodTypeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!dashboardPeriodTypeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<DashboardPeriodTypeDTO> result = dashboardPeriodTypeService.partialUpdate(dashboardPeriodTypeDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, dashboardPeriodTypeDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /dashboard-period-types} : get all the Dashboard Period Types.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Dashboard Period Types in body.
     */
    @GetMapping("")
    public ResponseEntity<List<DashboardPeriodTypeDTO>> getAllDashboardPeriodTypes(
        DashboardPeriodTypeCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get DashboardPeriodTypes by criteria: {}", criteria);

        Page<DashboardPeriodTypeDTO> page = dashboardPeriodTypeQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /dashboard-period-types/count} : count all the dashboardPeriodTypes.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countDashboardPeriodTypes(DashboardPeriodTypeCriteria criteria) {
        LOG.debug("REST request to count DashboardPeriodTypes by criteria: {}", criteria);
        return ResponseEntity.ok().body(dashboardPeriodTypeQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /dashboard-period-types/:id} : get the "id" dashboardPeriodType.
     *
     * @param id the id of the dashboardPeriodTypeDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the dashboardPeriodTypeDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DashboardPeriodTypeDTO> getDashboardPeriodType(@PathVariable("id") Long id) {
        LOG.debug("REST request to get DashboardPeriodType : {}", id);
        Optional<DashboardPeriodTypeDTO> dashboardPeriodTypeDTO = dashboardPeriodTypeService.findOne(id);
        return ResponseUtil.wrapOrNotFound(dashboardPeriodTypeDTO);
    }

    /**
     * {@code DELETE  /dashboard-period-types/:id} : delete the "id" dashboardPeriodType.
     *
     * @param id the id of the dashboardPeriodTypeDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDashboardPeriodType(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete DashboardPeriodType : {}", id);
        dashboardPeriodTypeService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
