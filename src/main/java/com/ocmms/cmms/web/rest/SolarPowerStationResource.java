package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.SolarPowerStationRepository;
import com.ocmms.cmms.service.SolarPowerStationQueryService;
import com.ocmms.cmms.service.SolarPowerStationService;
import com.ocmms.cmms.service.criteria.SolarPowerStationCriteria;
import com.ocmms.cmms.service.dto.SolarPowerStationDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.SolarPowerStation}.
 */
@RestController
@RequestMapping("/api/solar-power-stations")
public class SolarPowerStationResource {

    private static final Logger LOG = LoggerFactory.getLogger(SolarPowerStationResource.class);

    private static final String ENTITY_NAME = "solarPowerStation";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final SolarPowerStationService solarPowerStationService;

    private final SolarPowerStationRepository solarPowerStationRepository;

    private final SolarPowerStationQueryService solarPowerStationQueryService;

    public SolarPowerStationResource(
        SolarPowerStationService solarPowerStationService,
        SolarPowerStationRepository solarPowerStationRepository,
        SolarPowerStationQueryService solarPowerStationQueryService
    ) {
        this.solarPowerStationService = solarPowerStationService;
        this.solarPowerStationRepository = solarPowerStationRepository;
        this.solarPowerStationQueryService = solarPowerStationQueryService;
    }

    /**
     * {@code POST  /solar-power-stations} : Create a new solarPowerStation.
     *
     * @param solarPowerStationDTO the solarPowerStationDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new solarPowerStationDTO, or with status {@code 400 (Bad Request)} if the solarPowerStation already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<SolarPowerStationDTO> createSolarPowerStation(@Valid @RequestBody SolarPowerStationDTO solarPowerStationDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save SolarPowerStation : {}", solarPowerStationDTO);
        if (solarPowerStationDTO.getId() != null) {
            throw new BadRequestAlertException("A new solarPowerStation cannot already have an ID", ENTITY_NAME, "idexists");
        }
        solarPowerStationDTO = solarPowerStationService.save(solarPowerStationDTO);
        return ResponseEntity.created(new URI("/api/solar-power-stations/" + solarPowerStationDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, solarPowerStationDTO.getId().toString()))
            .body(solarPowerStationDTO);
    }

    /**
     * {@code PUT  /solar-power-stations/:id} : Updates an existing solarPowerStation.
     *
     * @param id the id of the solarPowerStationDTO to save.
     * @param solarPowerStationDTO the solarPowerStationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated solarPowerStationDTO,
     * or with status {@code 400 (Bad Request)} if the solarPowerStationDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the solarPowerStationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<SolarPowerStationDTO> updateSolarPowerStation(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody SolarPowerStationDTO solarPowerStationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update SolarPowerStation : {}, {}", id, solarPowerStationDTO);
        if (solarPowerStationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, solarPowerStationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!solarPowerStationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        solarPowerStationDTO = solarPowerStationService.update(solarPowerStationDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, solarPowerStationDTO.getId().toString()))
            .body(solarPowerStationDTO);
    }

    /**
     * {@code PATCH  /solar-power-stations/:id} : Partial updates given fields of an existing solarPowerStation, field will ignore if it is null
     *
     * @param id the id of the solarPowerStationDTO to save.
     * @param solarPowerStationDTO the solarPowerStationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated solarPowerStationDTO,
     * or with status {@code 400 (Bad Request)} if the solarPowerStationDTO is not valid,
     * or with status {@code 404 (Not Found)} if the solarPowerStationDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the solarPowerStationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<SolarPowerStationDTO> partialUpdateSolarPowerStation(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody SolarPowerStationDTO solarPowerStationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update SolarPowerStation : {}, {}", id, solarPowerStationDTO);
        if (solarPowerStationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, solarPowerStationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!solarPowerStationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<SolarPowerStationDTO> result = solarPowerStationService.partialUpdate(solarPowerStationDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, solarPowerStationDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /solar-power-stations} : get all the Solar Power Stations.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Solar Power Stations in body.
     */
    @GetMapping("")
    public ResponseEntity<List<SolarPowerStationDTO>> getAllSolarPowerStations(
        SolarPowerStationCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get SolarPowerStations by criteria: {}", criteria);

        Page<SolarPowerStationDTO> page = solarPowerStationQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /solar-power-stations/count} : count all the solarPowerStations.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countSolarPowerStations(SolarPowerStationCriteria criteria) {
        LOG.debug("REST request to count SolarPowerStations by criteria: {}", criteria);
        return ResponseEntity.ok().body(solarPowerStationQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /solar-power-stations/:id} : get the "id" solarPowerStation.
     *
     * @param id the id of the solarPowerStationDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the solarPowerStationDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<SolarPowerStationDTO> getSolarPowerStation(@PathVariable("id") Long id) {
        LOG.debug("REST request to get SolarPowerStation : {}", id);
        Optional<SolarPowerStationDTO> solarPowerStationDTO = solarPowerStationService.findOne(id);
        return ResponseUtil.wrapOrNotFound(solarPowerStationDTO);
    }

    /**
     * {@code DELETE  /solar-power-stations/:id} : delete the "id" solarPowerStation.
     *
     * @param id the id of the solarPowerStationDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSolarPowerStation(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete SolarPowerStation : {}", id);
        solarPowerStationService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
