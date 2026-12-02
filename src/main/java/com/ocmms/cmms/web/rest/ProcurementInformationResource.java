package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.ProcurementInformationRepository;
import com.ocmms.cmms.service.ProcurementInformationQueryService;
import com.ocmms.cmms.service.ProcurementInformationService;
import com.ocmms.cmms.service.criteria.ProcurementInformationCriteria;
import com.ocmms.cmms.service.dto.ProcurementInformationDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.ProcurementInformation}.
 */
@RestController
@RequestMapping("/api/procurement-informations")
public class ProcurementInformationResource {

    private static final Logger LOG = LoggerFactory.getLogger(ProcurementInformationResource.class);

    private static final String ENTITY_NAME = "procurementInformation";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final ProcurementInformationService procurementInformationService;

    private final ProcurementInformationRepository procurementInformationRepository;

    private final ProcurementInformationQueryService procurementInformationQueryService;

    public ProcurementInformationResource(
        ProcurementInformationService procurementInformationService,
        ProcurementInformationRepository procurementInformationRepository,
        ProcurementInformationQueryService procurementInformationQueryService
    ) {
        this.procurementInformationService = procurementInformationService;
        this.procurementInformationRepository = procurementInformationRepository;
        this.procurementInformationQueryService = procurementInformationQueryService;
    }

    /**
     * {@code POST  /procurement-informations} : Create a new procurementInformation.
     *
     * @param procurementInformationDTO the procurementInformationDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new procurementInformationDTO, or with status {@code 400 (Bad Request)} if the procurementInformation already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ProcurementInformationDTO> createProcurementInformation(
        @RequestBody ProcurementInformationDTO procurementInformationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save ProcurementInformation : {}", procurementInformationDTO);
        if (procurementInformationDTO.getId() != null) {
            throw new BadRequestAlertException("A new procurementInformation cannot already have an ID", ENTITY_NAME, "idexists");
        }
        procurementInformationDTO = procurementInformationService.save(procurementInformationDTO);
        return ResponseEntity.created(new URI("/api/procurement-informations/" + procurementInformationDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, procurementInformationDTO.getId().toString()))
            .body(procurementInformationDTO);
    }

    /**
     * {@code PUT  /procurement-informations/:id} : Updates an existing procurementInformation.
     *
     * @param id the id of the procurementInformationDTO to save.
     * @param procurementInformationDTO the procurementInformationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated procurementInformationDTO,
     * or with status {@code 400 (Bad Request)} if the procurementInformationDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the procurementInformationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProcurementInformationDTO> updateProcurementInformation(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ProcurementInformationDTO procurementInformationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ProcurementInformation : {}, {}", id, procurementInformationDTO);
        if (procurementInformationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, procurementInformationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!procurementInformationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        procurementInformationDTO = procurementInformationService.update(procurementInformationDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, procurementInformationDTO.getId().toString()))
            .body(procurementInformationDTO);
    }

    /**
     * {@code PATCH  /procurement-informations/:id} : Partial updates given fields of an existing procurementInformation, field will ignore if it is null
     *
     * @param id the id of the procurementInformationDTO to save.
     * @param procurementInformationDTO the procurementInformationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated procurementInformationDTO,
     * or with status {@code 400 (Bad Request)} if the procurementInformationDTO is not valid,
     * or with status {@code 404 (Not Found)} if the procurementInformationDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the procurementInformationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ProcurementInformationDTO> partialUpdateProcurementInformation(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ProcurementInformationDTO procurementInformationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ProcurementInformation : {}, {}", id, procurementInformationDTO);
        if (procurementInformationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, procurementInformationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!procurementInformationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ProcurementInformationDTO> result = procurementInformationService.partialUpdate(procurementInformationDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, procurementInformationDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /procurement-informations} : get all the Procurement Informations.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Procurement Informations in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ProcurementInformationDTO>> getAllProcurementInformations(
        ProcurementInformationCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get ProcurementInformations by criteria: {}", criteria);

        Page<ProcurementInformationDTO> page = procurementInformationQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /procurement-informations/count} : count all the procurementInformations.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countProcurementInformations(ProcurementInformationCriteria criteria) {
        LOG.debug("REST request to count ProcurementInformations by criteria: {}", criteria);
        return ResponseEntity.ok().body(procurementInformationQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /procurement-informations/:id} : get the "id" procurementInformation.
     *
     * @param id the id of the procurementInformationDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the procurementInformationDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProcurementInformationDTO> getProcurementInformation(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ProcurementInformation : {}", id);
        Optional<ProcurementInformationDTO> procurementInformationDTO = procurementInformationService.findOne(id);
        return ResponseUtil.wrapOrNotFound(procurementInformationDTO);
    }

    /**
     * {@code DELETE  /procurement-informations/:id} : delete the "id" procurementInformation.
     *
     * @param id the id of the procurementInformationDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProcurementInformation(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ProcurementInformation : {}", id);
        procurementInformationService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
