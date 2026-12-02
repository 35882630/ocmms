package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.SolarFaultDiagnosisRepository;
import com.ocmms.cmms.service.SolarFaultDiagnosisQueryService;
import com.ocmms.cmms.service.SolarFaultDiagnosisService;
import com.ocmms.cmms.service.criteria.SolarFaultDiagnosisCriteria;
import com.ocmms.cmms.service.dto.SolarFaultDiagnosisDTO;
import com.ocmms.cmms.web.rest.errors.BadRequestAlertException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.SolarFaultDiagnosis}.
 */
@RestController
@RequestMapping("/api/solar-fault-diagnoses")
public class SolarFaultDiagnosisResource {

    private static final Logger LOG = LoggerFactory.getLogger(SolarFaultDiagnosisResource.class);

    private static final String ENTITY_NAME = "solarFaultDiagnosis";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final SolarFaultDiagnosisService solarFaultDiagnosisService;

    private final SolarFaultDiagnosisRepository solarFaultDiagnosisRepository;

    private final SolarFaultDiagnosisQueryService solarFaultDiagnosisQueryService;

    public SolarFaultDiagnosisResource(
        SolarFaultDiagnosisService solarFaultDiagnosisService,
        SolarFaultDiagnosisRepository solarFaultDiagnosisRepository,
        SolarFaultDiagnosisQueryService solarFaultDiagnosisQueryService
    ) {
        this.solarFaultDiagnosisService = solarFaultDiagnosisService;
        this.solarFaultDiagnosisRepository = solarFaultDiagnosisRepository;
        this.solarFaultDiagnosisQueryService = solarFaultDiagnosisQueryService;
    }

    /**
     * {@code POST  /solar-fault-diagnoses} : Create a new solarFaultDiagnosis.
     *
     * @param solarFaultDiagnosisDTO the solarFaultDiagnosisDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new solarFaultDiagnosisDTO, or with status {@code 400 (Bad Request)} if the solarFaultDiagnosis already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<SolarFaultDiagnosisDTO> createSolarFaultDiagnosis(
        @Valid @RequestBody SolarFaultDiagnosisDTO solarFaultDiagnosisDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save SolarFaultDiagnosis : {}", solarFaultDiagnosisDTO);
        if (solarFaultDiagnosisDTO.getId() != null) {
            throw new BadRequestAlertException("A new solarFaultDiagnosis cannot already have an ID", ENTITY_NAME, "idexists");
        }
        solarFaultDiagnosisDTO = solarFaultDiagnosisService.save(solarFaultDiagnosisDTO);
        return ResponseEntity.created(new URI("/api/solar-fault-diagnoses/" + solarFaultDiagnosisDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, solarFaultDiagnosisDTO.getId().toString()))
            .body(solarFaultDiagnosisDTO);
    }

    /**
     * {@code PUT  /solar-fault-diagnoses/:id} : Updates an existing solarFaultDiagnosis.
     *
     * @param id the id of the solarFaultDiagnosisDTO to save.
     * @param solarFaultDiagnosisDTO the solarFaultDiagnosisDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated solarFaultDiagnosisDTO,
     * or with status {@code 400 (Bad Request)} if the solarFaultDiagnosisDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the solarFaultDiagnosisDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<SolarFaultDiagnosisDTO> updateSolarFaultDiagnosis(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody SolarFaultDiagnosisDTO solarFaultDiagnosisDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update SolarFaultDiagnosis : {}, {}", id, solarFaultDiagnosisDTO);
        if (solarFaultDiagnosisDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, solarFaultDiagnosisDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!solarFaultDiagnosisRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        solarFaultDiagnosisDTO = solarFaultDiagnosisService.update(solarFaultDiagnosisDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, solarFaultDiagnosisDTO.getId().toString()))
            .body(solarFaultDiagnosisDTO);
    }

    /**
     * {@code PATCH  /solar-fault-diagnoses/:id} : Partial updates given fields of an existing solarFaultDiagnosis, field will ignore if it is null
     *
     * @param id the id of the solarFaultDiagnosisDTO to save.
     * @param solarFaultDiagnosisDTO the solarFaultDiagnosisDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated solarFaultDiagnosisDTO,
     * or with status {@code 400 (Bad Request)} if the solarFaultDiagnosisDTO is not valid,
     * or with status {@code 404 (Not Found)} if the solarFaultDiagnosisDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the solarFaultDiagnosisDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<SolarFaultDiagnosisDTO> partialUpdateSolarFaultDiagnosis(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody SolarFaultDiagnosisDTO solarFaultDiagnosisDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update SolarFaultDiagnosis : {}, {}", id, solarFaultDiagnosisDTO);
        if (solarFaultDiagnosisDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, solarFaultDiagnosisDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!solarFaultDiagnosisRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<SolarFaultDiagnosisDTO> result = solarFaultDiagnosisService.partialUpdate(solarFaultDiagnosisDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, solarFaultDiagnosisDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /solar-fault-diagnoses} : get all the Solar Fault Diagnoses.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Solar Fault Diagnoses in body.
     */
    @GetMapping("")
    public ResponseEntity<List<SolarFaultDiagnosisDTO>> getAllSolarFaultDiagnoses(
        SolarFaultDiagnosisCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get SolarFaultDiagnoses by criteria: {}", criteria);

        Page<SolarFaultDiagnosisDTO> page = solarFaultDiagnosisQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /solar-fault-diagnoses/count} : count all the solarFaultDiagnoses.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countSolarFaultDiagnoses(SolarFaultDiagnosisCriteria criteria) {
        LOG.debug("REST request to count SolarFaultDiagnoses by criteria: {}", criteria);
        return ResponseEntity.ok().body(solarFaultDiagnosisQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /solar-fault-diagnoses/:id} : get the "id" solarFaultDiagnosis.
     *
     * @param id the id of the solarFaultDiagnosisDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the solarFaultDiagnosisDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<SolarFaultDiagnosisDTO> getSolarFaultDiagnosis(@PathVariable("id") Long id) {
        LOG.debug("REST request to get SolarFaultDiagnosis : {}", id);
        Optional<SolarFaultDiagnosisDTO> solarFaultDiagnosisDTO = solarFaultDiagnosisService.findOne(id);
        return ResponseUtil.wrapOrNotFound(solarFaultDiagnosisDTO);
    }

    /**
     * {@code DELETE  /solar-fault-diagnoses/:id} : delete the "id" solarFaultDiagnosis.
     *
     * @param id the id of the solarFaultDiagnosisDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSolarFaultDiagnosis(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete SolarFaultDiagnosis : {}", id);
        solarFaultDiagnosisService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
