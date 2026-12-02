package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.OtDataSourceRepository;
import com.ocmms.cmms.service.OtDataSourceQueryService;
import com.ocmms.cmms.service.OtDataSourceService;
import com.ocmms.cmms.service.criteria.OtDataSourceCriteria;
import com.ocmms.cmms.service.dto.OtDataSourceDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.OtDataSource}.
 */
@RestController
@RequestMapping("/api/ot-data-sources")
public class OtDataSourceResource {

    private static final Logger LOG = LoggerFactory.getLogger(OtDataSourceResource.class);

    private static final String ENTITY_NAME = "otDataSource";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final OtDataSourceService otDataSourceService;

    private final OtDataSourceRepository otDataSourceRepository;

    private final OtDataSourceQueryService otDataSourceQueryService;

    public OtDataSourceResource(
        OtDataSourceService otDataSourceService,
        OtDataSourceRepository otDataSourceRepository,
        OtDataSourceQueryService otDataSourceQueryService
    ) {
        this.otDataSourceService = otDataSourceService;
        this.otDataSourceRepository = otDataSourceRepository;
        this.otDataSourceQueryService = otDataSourceQueryService;
    }

    /**
     * {@code POST  /ot-data-sources} : Create a new otDataSource.
     *
     * @param otDataSourceDTO the otDataSourceDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new otDataSourceDTO, or with status {@code 400 (Bad Request)} if the otDataSource already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<OtDataSourceDTO> createOtDataSource(@RequestBody OtDataSourceDTO otDataSourceDTO) throws URISyntaxException {
        LOG.debug("REST request to save OtDataSource : {}", otDataSourceDTO);
        if (otDataSourceDTO.getId() != null) {
            throw new BadRequestAlertException("A new otDataSource cannot already have an ID", ENTITY_NAME, "idexists");
        }
        otDataSourceDTO = otDataSourceService.save(otDataSourceDTO);
        return ResponseEntity.created(new URI("/api/ot-data-sources/" + otDataSourceDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, otDataSourceDTO.getId().toString()))
            .body(otDataSourceDTO);
    }

    /**
     * {@code PUT  /ot-data-sources/:id} : Updates an existing otDataSource.
     *
     * @param id the id of the otDataSourceDTO to save.
     * @param otDataSourceDTO the otDataSourceDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated otDataSourceDTO,
     * or with status {@code 400 (Bad Request)} if the otDataSourceDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the otDataSourceDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<OtDataSourceDTO> updateOtDataSource(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody OtDataSourceDTO otDataSourceDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update OtDataSource : {}, {}", id, otDataSourceDTO);
        if (otDataSourceDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, otDataSourceDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!otDataSourceRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        otDataSourceDTO = otDataSourceService.update(otDataSourceDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, otDataSourceDTO.getId().toString()))
            .body(otDataSourceDTO);
    }

    /**
     * {@code PATCH  /ot-data-sources/:id} : Partial updates given fields of an existing otDataSource, field will ignore if it is null
     *
     * @param id the id of the otDataSourceDTO to save.
     * @param otDataSourceDTO the otDataSourceDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated otDataSourceDTO,
     * or with status {@code 400 (Bad Request)} if the otDataSourceDTO is not valid,
     * or with status {@code 404 (Not Found)} if the otDataSourceDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the otDataSourceDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<OtDataSourceDTO> partialUpdateOtDataSource(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody OtDataSourceDTO otDataSourceDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update OtDataSource : {}, {}", id, otDataSourceDTO);
        if (otDataSourceDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, otDataSourceDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!otDataSourceRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<OtDataSourceDTO> result = otDataSourceService.partialUpdate(otDataSourceDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, otDataSourceDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /ot-data-sources} : get all the Ot Data Sources.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Ot Data Sources in body.
     */
    @GetMapping("")
    public ResponseEntity<List<OtDataSourceDTO>> getAllOtDataSources(
        OtDataSourceCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get OtDataSources by criteria: {}", criteria);

        Page<OtDataSourceDTO> page = otDataSourceQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /ot-data-sources/count} : count all the otDataSources.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countOtDataSources(OtDataSourceCriteria criteria) {
        LOG.debug("REST request to count OtDataSources by criteria: {}", criteria);
        return ResponseEntity.ok().body(otDataSourceQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /ot-data-sources/:id} : get the "id" otDataSource.
     *
     * @param id the id of the otDataSourceDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the otDataSourceDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<OtDataSourceDTO> getOtDataSource(@PathVariable("id") Long id) {
        LOG.debug("REST request to get OtDataSource : {}", id);
        Optional<OtDataSourceDTO> otDataSourceDTO = otDataSourceService.findOne(id);
        return ResponseUtil.wrapOrNotFound(otDataSourceDTO);
    }

    /**
     * {@code DELETE  /ot-data-sources/:id} : delete the "id" otDataSource.
     *
     * @param id the id of the otDataSourceDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOtDataSource(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete OtDataSource : {}", id);
        otDataSourceService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
