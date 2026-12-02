package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.SolarInverterRepository;
import com.ocmms.cmms.service.SolarInverterQueryService;
import com.ocmms.cmms.service.SolarInverterService;
import com.ocmms.cmms.service.criteria.SolarInverterCriteria;
import com.ocmms.cmms.service.dto.SolarInverterDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.SolarInverter}.
 */
@RestController
@RequestMapping("/api/solar-inverters")
public class SolarInverterResource {

    private static final Logger LOG = LoggerFactory.getLogger(SolarInverterResource.class);

    private static final String ENTITY_NAME = "solarInverter";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final SolarInverterService solarInverterService;

    private final SolarInverterRepository solarInverterRepository;

    private final SolarInverterQueryService solarInverterQueryService;

    public SolarInverterResource(
        SolarInverterService solarInverterService,
        SolarInverterRepository solarInverterRepository,
        SolarInverterQueryService solarInverterQueryService
    ) {
        this.solarInverterService = solarInverterService;
        this.solarInverterRepository = solarInverterRepository;
        this.solarInverterQueryService = solarInverterQueryService;
    }

    /**
     * {@code POST  /solar-inverters} : Create a new solarInverter.
     *
     * @param solarInverterDTO the solarInverterDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new solarInverterDTO, or with status {@code 400 (Bad Request)} if the solarInverter already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<SolarInverterDTO> createSolarInverter(@Valid @RequestBody SolarInverterDTO solarInverterDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save SolarInverter : {}", solarInverterDTO);
        if (solarInverterDTO.getId() != null) {
            throw new BadRequestAlertException("A new solarInverter cannot already have an ID", ENTITY_NAME, "idexists");
        }
        solarInverterDTO = solarInverterService.save(solarInverterDTO);
        return ResponseEntity.created(new URI("/api/solar-inverters/" + solarInverterDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, solarInverterDTO.getId().toString()))
            .body(solarInverterDTO);
    }

    /**
     * {@code PUT  /solar-inverters/:id} : Updates an existing solarInverter.
     *
     * @param id the id of the solarInverterDTO to save.
     * @param solarInverterDTO the solarInverterDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated solarInverterDTO,
     * or with status {@code 400 (Bad Request)} if the solarInverterDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the solarInverterDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<SolarInverterDTO> updateSolarInverter(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody SolarInverterDTO solarInverterDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update SolarInverter : {}, {}", id, solarInverterDTO);
        if (solarInverterDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, solarInverterDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!solarInverterRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        solarInverterDTO = solarInverterService.update(solarInverterDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, solarInverterDTO.getId().toString()))
            .body(solarInverterDTO);
    }

    /**
     * {@code PATCH  /solar-inverters/:id} : Partial updates given fields of an existing solarInverter, field will ignore if it is null
     *
     * @param id the id of the solarInverterDTO to save.
     * @param solarInverterDTO the solarInverterDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated solarInverterDTO,
     * or with status {@code 400 (Bad Request)} if the solarInverterDTO is not valid,
     * or with status {@code 404 (Not Found)} if the solarInverterDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the solarInverterDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<SolarInverterDTO> partialUpdateSolarInverter(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody SolarInverterDTO solarInverterDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update SolarInverter : {}, {}", id, solarInverterDTO);
        if (solarInverterDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, solarInverterDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!solarInverterRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<SolarInverterDTO> result = solarInverterService.partialUpdate(solarInverterDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, solarInverterDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /solar-inverters} : get all the Solar Inverters.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Solar Inverters in body.
     */
    @GetMapping("")
    public ResponseEntity<List<SolarInverterDTO>> getAllSolarInverters(
        SolarInverterCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get SolarInverters by criteria: {}", criteria);

        Page<SolarInverterDTO> page = solarInverterQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /solar-inverters/count} : count all the solarInverters.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countSolarInverters(SolarInverterCriteria criteria) {
        LOG.debug("REST request to count SolarInverters by criteria: {}", criteria);
        return ResponseEntity.ok().body(solarInverterQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /solar-inverters/:id} : get the "id" solarInverter.
     *
     * @param id the id of the solarInverterDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the solarInverterDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<SolarInverterDTO> getSolarInverter(@PathVariable("id") Long id) {
        LOG.debug("REST request to get SolarInverter : {}", id);
        Optional<SolarInverterDTO> solarInverterDTO = solarInverterService.findOne(id);
        return ResponseUtil.wrapOrNotFound(solarInverterDTO);
    }

    /**
     * {@code DELETE  /solar-inverters/:id} : delete the "id" solarInverter.
     *
     * @param id the id of the solarInverterDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSolarInverter(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete SolarInverter : {}", id);
        solarInverterService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
