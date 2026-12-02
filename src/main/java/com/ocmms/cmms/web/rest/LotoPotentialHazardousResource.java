package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.LotoPotentialHazardousRepository;
import com.ocmms.cmms.service.LotoPotentialHazardousQueryService;
import com.ocmms.cmms.service.LotoPotentialHazardousService;
import com.ocmms.cmms.service.criteria.LotoPotentialHazardousCriteria;
import com.ocmms.cmms.service.dto.LotoPotentialHazardousDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.LotoPotentialHazardous}.
 */
@RestController
@RequestMapping("/api/loto-potential-hazardous")
public class LotoPotentialHazardousResource {

    private static final Logger LOG = LoggerFactory.getLogger(LotoPotentialHazardousResource.class);

    private static final String ENTITY_NAME = "lotoPotentialHazardous";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final LotoPotentialHazardousService lotoPotentialHazardousService;

    private final LotoPotentialHazardousRepository lotoPotentialHazardousRepository;

    private final LotoPotentialHazardousQueryService lotoPotentialHazardousQueryService;

    public LotoPotentialHazardousResource(
        LotoPotentialHazardousService lotoPotentialHazardousService,
        LotoPotentialHazardousRepository lotoPotentialHazardousRepository,
        LotoPotentialHazardousQueryService lotoPotentialHazardousQueryService
    ) {
        this.lotoPotentialHazardousService = lotoPotentialHazardousService;
        this.lotoPotentialHazardousRepository = lotoPotentialHazardousRepository;
        this.lotoPotentialHazardousQueryService = lotoPotentialHazardousQueryService;
    }

    /**
     * {@code POST  /loto-potential-hazardous} : Create a new lotoPotentialHazardous.
     *
     * @param lotoPotentialHazardousDTO the lotoPotentialHazardousDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new lotoPotentialHazardousDTO, or with status {@code 400 (Bad Request)} if the lotoPotentialHazardous already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<LotoPotentialHazardousDTO> createLotoPotentialHazardous(
        @RequestBody LotoPotentialHazardousDTO lotoPotentialHazardousDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save LotoPotentialHazardous : {}", lotoPotentialHazardousDTO);
        if (lotoPotentialHazardousDTO.getId() != null) {
            throw new BadRequestAlertException("A new lotoPotentialHazardous cannot already have an ID", ENTITY_NAME, "idexists");
        }
        lotoPotentialHazardousDTO = lotoPotentialHazardousService.save(lotoPotentialHazardousDTO);
        return ResponseEntity.created(new URI("/api/loto-potential-hazardous/" + lotoPotentialHazardousDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, lotoPotentialHazardousDTO.getId().toString()))
            .body(lotoPotentialHazardousDTO);
    }

    /**
     * {@code PUT  /loto-potential-hazardous/:id} : Updates an existing lotoPotentialHazardous.
     *
     * @param id the id of the lotoPotentialHazardousDTO to save.
     * @param lotoPotentialHazardousDTO the lotoPotentialHazardousDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated lotoPotentialHazardousDTO,
     * or with status {@code 400 (Bad Request)} if the lotoPotentialHazardousDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the lotoPotentialHazardousDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<LotoPotentialHazardousDTO> updateLotoPotentialHazardous(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody LotoPotentialHazardousDTO lotoPotentialHazardousDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update LotoPotentialHazardous : {}, {}", id, lotoPotentialHazardousDTO);
        if (lotoPotentialHazardousDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, lotoPotentialHazardousDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!lotoPotentialHazardousRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        lotoPotentialHazardousDTO = lotoPotentialHazardousService.update(lotoPotentialHazardousDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, lotoPotentialHazardousDTO.getId().toString()))
            .body(lotoPotentialHazardousDTO);
    }

    /**
     * {@code PATCH  /loto-potential-hazardous/:id} : Partial updates given fields of an existing lotoPotentialHazardous, field will ignore if it is null
     *
     * @param id the id of the lotoPotentialHazardousDTO to save.
     * @param lotoPotentialHazardousDTO the lotoPotentialHazardousDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated lotoPotentialHazardousDTO,
     * or with status {@code 400 (Bad Request)} if the lotoPotentialHazardousDTO is not valid,
     * or with status {@code 404 (Not Found)} if the lotoPotentialHazardousDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the lotoPotentialHazardousDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<LotoPotentialHazardousDTO> partialUpdateLotoPotentialHazardous(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody LotoPotentialHazardousDTO lotoPotentialHazardousDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update LotoPotentialHazardous : {}, {}", id, lotoPotentialHazardousDTO);
        if (lotoPotentialHazardousDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, lotoPotentialHazardousDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!lotoPotentialHazardousRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<LotoPotentialHazardousDTO> result = lotoPotentialHazardousService.partialUpdate(lotoPotentialHazardousDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, lotoPotentialHazardousDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /loto-potential-hazardous} : get all the Loto Potential Hazardous.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Loto Potential Hazardous in body.
     */
    @GetMapping("")
    public ResponseEntity<List<LotoPotentialHazardousDTO>> getAllLotoPotentialHazardouses(
        LotoPotentialHazardousCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get LotoPotentialHazardouses by criteria: {}", criteria);

        Page<LotoPotentialHazardousDTO> page = lotoPotentialHazardousQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /loto-potential-hazardous/count} : count all the lotoPotentialHazardouses.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countLotoPotentialHazardouses(LotoPotentialHazardousCriteria criteria) {
        LOG.debug("REST request to count LotoPotentialHazardouses by criteria: {}", criteria);
        return ResponseEntity.ok().body(lotoPotentialHazardousQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /loto-potential-hazardous/:id} : get the "id" lotoPotentialHazardous.
     *
     * @param id the id of the lotoPotentialHazardousDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the lotoPotentialHazardousDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<LotoPotentialHazardousDTO> getLotoPotentialHazardous(@PathVariable("id") Long id) {
        LOG.debug("REST request to get LotoPotentialHazardous : {}", id);
        Optional<LotoPotentialHazardousDTO> lotoPotentialHazardousDTO = lotoPotentialHazardousService.findOne(id);
        return ResponseUtil.wrapOrNotFound(lotoPotentialHazardousDTO);
    }

    /**
     * {@code DELETE  /loto-potential-hazardous/:id} : delete the "id" lotoPotentialHazardous.
     *
     * @param id the id of the lotoPotentialHazardousDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLotoPotentialHazardous(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete LotoPotentialHazardous : {}", id);
        lotoPotentialHazardousService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
