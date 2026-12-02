package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.SolarInverterRealtimeDataRepository;
import com.ocmms.cmms.service.SolarInverterRealtimeDataService;
import com.ocmms.cmms.service.dto.SolarInverterRealtimeDataDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.SolarInverterRealtimeData}.
 */
@RestController
@RequestMapping("/api/solar-inverter-realtime-data")
public class SolarInverterRealtimeDataResource {

    private static final Logger LOG = LoggerFactory.getLogger(SolarInverterRealtimeDataResource.class);

    private static final String ENTITY_NAME = "solarInverterRealtimeData";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final SolarInverterRealtimeDataService solarInverterRealtimeDataService;

    private final SolarInverterRealtimeDataRepository solarInverterRealtimeDataRepository;

    public SolarInverterRealtimeDataResource(
        SolarInverterRealtimeDataService solarInverterRealtimeDataService,
        SolarInverterRealtimeDataRepository solarInverterRealtimeDataRepository
    ) {
        this.solarInverterRealtimeDataService = solarInverterRealtimeDataService;
        this.solarInverterRealtimeDataRepository = solarInverterRealtimeDataRepository;
    }

    /**
     * {@code POST  /solar-inverter-realtime-data} : Create a new solarInverterRealtimeData.
     *
     * @param solarInverterRealtimeDataDTO the solarInverterRealtimeDataDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new solarInverterRealtimeDataDTO, or with status {@code 400 (Bad Request)} if the solarInverterRealtimeData already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<SolarInverterRealtimeDataDTO> createSolarInverterRealtimeData(
        @Valid @RequestBody SolarInverterRealtimeDataDTO solarInverterRealtimeDataDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save SolarInverterRealtimeData : {}", solarInverterRealtimeDataDTO);
        if (solarInverterRealtimeDataDTO.getId() != null) {
            throw new BadRequestAlertException("A new solarInverterRealtimeData cannot already have an ID", ENTITY_NAME, "idexists");
        }
        solarInverterRealtimeDataDTO = solarInverterRealtimeDataService.save(solarInverterRealtimeDataDTO);
        return ResponseEntity.created(new URI("/api/solar-inverter-realtime-data/" + solarInverterRealtimeDataDTO.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, solarInverterRealtimeDataDTO.getId().toString())
            )
            .body(solarInverterRealtimeDataDTO);
    }

    /**
     * {@code PUT  /solar-inverter-realtime-data/:id} : Updates an existing solarInverterRealtimeData.
     *
     * @param id the id of the solarInverterRealtimeDataDTO to save.
     * @param solarInverterRealtimeDataDTO the solarInverterRealtimeDataDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated solarInverterRealtimeDataDTO,
     * or with status {@code 400 (Bad Request)} if the solarInverterRealtimeDataDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the solarInverterRealtimeDataDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<SolarInverterRealtimeDataDTO> updateSolarInverterRealtimeData(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody SolarInverterRealtimeDataDTO solarInverterRealtimeDataDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update SolarInverterRealtimeData : {}, {}", id, solarInverterRealtimeDataDTO);
        if (solarInverterRealtimeDataDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, solarInverterRealtimeDataDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!solarInverterRealtimeDataRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        solarInverterRealtimeDataDTO = solarInverterRealtimeDataService.update(solarInverterRealtimeDataDTO);
        return ResponseEntity.ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, solarInverterRealtimeDataDTO.getId().toString())
            )
            .body(solarInverterRealtimeDataDTO);
    }

    /**
     * {@code PATCH  /solar-inverter-realtime-data/:id} : Partial updates given fields of an existing solarInverterRealtimeData, field will ignore if it is null
     *
     * @param id the id of the solarInverterRealtimeDataDTO to save.
     * @param solarInverterRealtimeDataDTO the solarInverterRealtimeDataDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated solarInverterRealtimeDataDTO,
     * or with status {@code 400 (Bad Request)} if the solarInverterRealtimeDataDTO is not valid,
     * or with status {@code 404 (Not Found)} if the solarInverterRealtimeDataDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the solarInverterRealtimeDataDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<SolarInverterRealtimeDataDTO> partialUpdateSolarInverterRealtimeData(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody SolarInverterRealtimeDataDTO solarInverterRealtimeDataDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update SolarInverterRealtimeData : {}, {}", id, solarInverterRealtimeDataDTO);
        if (solarInverterRealtimeDataDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, solarInverterRealtimeDataDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!solarInverterRealtimeDataRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<SolarInverterRealtimeDataDTO> result = solarInverterRealtimeDataService.partialUpdate(solarInverterRealtimeDataDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, solarInverterRealtimeDataDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /solar-inverter-realtime-data} : get all the Solar Inverter Realtime Data.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Solar Inverter Realtime Data in body.
     */
    @GetMapping("")
    public ResponseEntity<List<SolarInverterRealtimeDataDTO>> getAllSolarInverterRealtimeDatas(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get a page of SolarInverterRealtimeDatas");
        Page<SolarInverterRealtimeDataDTO> page;
        if (eagerload) {
            page = solarInverterRealtimeDataService.findAllWithEagerRelationships(pageable);
        } else {
            page = solarInverterRealtimeDataService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /solar-inverter-realtime-data/:id} : get the "id" solarInverterRealtimeData.
     *
     * @param id the id of the solarInverterRealtimeDataDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the solarInverterRealtimeDataDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<SolarInverterRealtimeDataDTO> getSolarInverterRealtimeData(@PathVariable("id") Long id) {
        LOG.debug("REST request to get SolarInverterRealtimeData : {}", id);
        Optional<SolarInverterRealtimeDataDTO> solarInverterRealtimeDataDTO = solarInverterRealtimeDataService.findOne(id);
        return ResponseUtil.wrapOrNotFound(solarInverterRealtimeDataDTO);
    }

    /**
     * {@code DELETE  /solar-inverter-realtime-data/:id} : delete the "id" solarInverterRealtimeData.
     *
     * @param id the id of the solarInverterRealtimeDataDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSolarInverterRealtimeData(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete SolarInverterRealtimeData : {}", id);
        solarInverterRealtimeDataService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
