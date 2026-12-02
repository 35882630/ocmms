package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.LotoHazardousPointRepository;
import com.ocmms.cmms.service.LotoHazardousPointQueryService;
import com.ocmms.cmms.service.LotoHazardousPointService;
import com.ocmms.cmms.service.criteria.LotoHazardousPointCriteria;
import com.ocmms.cmms.service.dto.LotoHazardousPointDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.LotoHazardousPoint}.
 */
@RestController
@RequestMapping("/api/loto-hazardous-points")
public class LotoHazardousPointResource {

    private static final Logger LOG = LoggerFactory.getLogger(LotoHazardousPointResource.class);

    private static final String ENTITY_NAME = "lotoHazardousPoint";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final LotoHazardousPointService lotoHazardousPointService;

    private final LotoHazardousPointRepository lotoHazardousPointRepository;

    private final LotoHazardousPointQueryService lotoHazardousPointQueryService;

    public LotoHazardousPointResource(
        LotoHazardousPointService lotoHazardousPointService,
        LotoHazardousPointRepository lotoHazardousPointRepository,
        LotoHazardousPointQueryService lotoHazardousPointQueryService
    ) {
        this.lotoHazardousPointService = lotoHazardousPointService;
        this.lotoHazardousPointRepository = lotoHazardousPointRepository;
        this.lotoHazardousPointQueryService = lotoHazardousPointQueryService;
    }

    /**
     * {@code POST  /loto-hazardous-points} : Create a new lotoHazardousPoint.
     *
     * @param lotoHazardousPointDTO the lotoHazardousPointDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new lotoHazardousPointDTO, or with status {@code 400 (Bad Request)} if the lotoHazardousPoint already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<LotoHazardousPointDTO> createLotoHazardousPoint(@RequestBody LotoHazardousPointDTO lotoHazardousPointDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save LotoHazardousPoint : {}", lotoHazardousPointDTO);
        if (lotoHazardousPointDTO.getId() != null) {
            throw new BadRequestAlertException("A new lotoHazardousPoint cannot already have an ID", ENTITY_NAME, "idexists");
        }
        lotoHazardousPointDTO = lotoHazardousPointService.save(lotoHazardousPointDTO);
        return ResponseEntity.created(new URI("/api/loto-hazardous-points/" + lotoHazardousPointDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, lotoHazardousPointDTO.getId().toString()))
            .body(lotoHazardousPointDTO);
    }

    /**
     * {@code PUT  /loto-hazardous-points/:id} : Updates an existing lotoHazardousPoint.
     *
     * @param id the id of the lotoHazardousPointDTO to save.
     * @param lotoHazardousPointDTO the lotoHazardousPointDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated lotoHazardousPointDTO,
     * or with status {@code 400 (Bad Request)} if the lotoHazardousPointDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the lotoHazardousPointDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<LotoHazardousPointDTO> updateLotoHazardousPoint(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody LotoHazardousPointDTO lotoHazardousPointDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update LotoHazardousPoint : {}, {}", id, lotoHazardousPointDTO);
        if (lotoHazardousPointDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, lotoHazardousPointDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!lotoHazardousPointRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        lotoHazardousPointDTO = lotoHazardousPointService.update(lotoHazardousPointDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, lotoHazardousPointDTO.getId().toString()))
            .body(lotoHazardousPointDTO);
    }

    /**
     * {@code PATCH  /loto-hazardous-points/:id} : Partial updates given fields of an existing lotoHazardousPoint, field will ignore if it is null
     *
     * @param id the id of the lotoHazardousPointDTO to save.
     * @param lotoHazardousPointDTO the lotoHazardousPointDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated lotoHazardousPointDTO,
     * or with status {@code 400 (Bad Request)} if the lotoHazardousPointDTO is not valid,
     * or with status {@code 404 (Not Found)} if the lotoHazardousPointDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the lotoHazardousPointDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<LotoHazardousPointDTO> partialUpdateLotoHazardousPoint(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody LotoHazardousPointDTO lotoHazardousPointDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update LotoHazardousPoint : {}, {}", id, lotoHazardousPointDTO);
        if (lotoHazardousPointDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, lotoHazardousPointDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!lotoHazardousPointRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<LotoHazardousPointDTO> result = lotoHazardousPointService.partialUpdate(lotoHazardousPointDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, lotoHazardousPointDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /loto-hazardous-points} : get all the Loto Hazardous Points.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Loto Hazardous Points in body.
     */
    @GetMapping("")
    public ResponseEntity<List<LotoHazardousPointDTO>> getAllLotoHazardousPoints(
        LotoHazardousPointCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get LotoHazardousPoints by criteria: {}", criteria);

        Page<LotoHazardousPointDTO> page = lotoHazardousPointQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /loto-hazardous-points/count} : count all the lotoHazardousPoints.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countLotoHazardousPoints(LotoHazardousPointCriteria criteria) {
        LOG.debug("REST request to count LotoHazardousPoints by criteria: {}", criteria);
        return ResponseEntity.ok().body(lotoHazardousPointQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /loto-hazardous-points/:id} : get the "id" lotoHazardousPoint.
     *
     * @param id the id of the lotoHazardousPointDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the lotoHazardousPointDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<LotoHazardousPointDTO> getLotoHazardousPoint(@PathVariable("id") Long id) {
        LOG.debug("REST request to get LotoHazardousPoint : {}", id);
        Optional<LotoHazardousPointDTO> lotoHazardousPointDTO = lotoHazardousPointService.findOne(id);
        return ResponseUtil.wrapOrNotFound(lotoHazardousPointDTO);
    }

    /**
     * {@code DELETE  /loto-hazardous-points/:id} : delete the "id" lotoHazardousPoint.
     *
     * @param id the id of the lotoHazardousPointDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLotoHazardousPoint(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete LotoHazardousPoint : {}", id);
        lotoHazardousPointService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
