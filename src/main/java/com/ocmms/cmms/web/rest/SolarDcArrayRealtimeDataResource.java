package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.SolarDcArrayRealtimeDataRepository;
import com.ocmms.cmms.service.SolarDcArrayRealtimeDataService;
import com.ocmms.cmms.service.dto.SolarDcArrayRealtimeDataDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.SolarDcArrayRealtimeData}.
 */
@RestController
@RequestMapping("/api/solar-dc-array-realtime-data")
public class SolarDcArrayRealtimeDataResource {

    private static final Logger LOG = LoggerFactory.getLogger(SolarDcArrayRealtimeDataResource.class);

    private static final String ENTITY_NAME = "solarDcArrayRealtimeData";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final SolarDcArrayRealtimeDataService solarDcArrayRealtimeDataService;

    private final SolarDcArrayRealtimeDataRepository solarDcArrayRealtimeDataRepository;

    public SolarDcArrayRealtimeDataResource(
        SolarDcArrayRealtimeDataService solarDcArrayRealtimeDataService,
        SolarDcArrayRealtimeDataRepository solarDcArrayRealtimeDataRepository
    ) {
        this.solarDcArrayRealtimeDataService = solarDcArrayRealtimeDataService;
        this.solarDcArrayRealtimeDataRepository = solarDcArrayRealtimeDataRepository;
    }

    /**
     * {@code POST  /solar-dc-array-realtime-data} : Create a new solarDcArrayRealtimeData.
     *
     * @param solarDcArrayRealtimeDataDTO the solarDcArrayRealtimeDataDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new solarDcArrayRealtimeDataDTO, or with status {@code 400 (Bad Request)} if the solarDcArrayRealtimeData already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<SolarDcArrayRealtimeDataDTO> createSolarDcArrayRealtimeData(
        @Valid @RequestBody SolarDcArrayRealtimeDataDTO solarDcArrayRealtimeDataDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save SolarDcArrayRealtimeData : {}", solarDcArrayRealtimeDataDTO);
        if (solarDcArrayRealtimeDataDTO.getId() != null) {
            throw new BadRequestAlertException("A new solarDcArrayRealtimeData cannot already have an ID", ENTITY_NAME, "idexists");
        }
        solarDcArrayRealtimeDataDTO = solarDcArrayRealtimeDataService.save(solarDcArrayRealtimeDataDTO);
        return ResponseEntity.created(new URI("/api/solar-dc-array-realtime-data/" + solarDcArrayRealtimeDataDTO.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, solarDcArrayRealtimeDataDTO.getId().toString())
            )
            .body(solarDcArrayRealtimeDataDTO);
    }

    /**
     * {@code PUT  /solar-dc-array-realtime-data/:id} : Updates an existing solarDcArrayRealtimeData.
     *
     * @param id the id of the solarDcArrayRealtimeDataDTO to save.
     * @param solarDcArrayRealtimeDataDTO the solarDcArrayRealtimeDataDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated solarDcArrayRealtimeDataDTO,
     * or with status {@code 400 (Bad Request)} if the solarDcArrayRealtimeDataDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the solarDcArrayRealtimeDataDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<SolarDcArrayRealtimeDataDTO> updateSolarDcArrayRealtimeData(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody SolarDcArrayRealtimeDataDTO solarDcArrayRealtimeDataDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update SolarDcArrayRealtimeData : {}, {}", id, solarDcArrayRealtimeDataDTO);
        if (solarDcArrayRealtimeDataDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, solarDcArrayRealtimeDataDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!solarDcArrayRealtimeDataRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        solarDcArrayRealtimeDataDTO = solarDcArrayRealtimeDataService.update(solarDcArrayRealtimeDataDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, solarDcArrayRealtimeDataDTO.getId().toString()))
            .body(solarDcArrayRealtimeDataDTO);
    }

    /**
     * {@code PATCH  /solar-dc-array-realtime-data/:id} : Partial updates given fields of an existing solarDcArrayRealtimeData, field will ignore if it is null
     *
     * @param id the id of the solarDcArrayRealtimeDataDTO to save.
     * @param solarDcArrayRealtimeDataDTO the solarDcArrayRealtimeDataDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated solarDcArrayRealtimeDataDTO,
     * or with status {@code 400 (Bad Request)} if the solarDcArrayRealtimeDataDTO is not valid,
     * or with status {@code 404 (Not Found)} if the solarDcArrayRealtimeDataDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the solarDcArrayRealtimeDataDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<SolarDcArrayRealtimeDataDTO> partialUpdateSolarDcArrayRealtimeData(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody SolarDcArrayRealtimeDataDTO solarDcArrayRealtimeDataDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update SolarDcArrayRealtimeData : {}, {}", id, solarDcArrayRealtimeDataDTO);
        if (solarDcArrayRealtimeDataDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, solarDcArrayRealtimeDataDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!solarDcArrayRealtimeDataRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<SolarDcArrayRealtimeDataDTO> result = solarDcArrayRealtimeDataService.partialUpdate(solarDcArrayRealtimeDataDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, solarDcArrayRealtimeDataDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /solar-dc-array-realtime-data} : get all the Solar Dc Array Realtime Data.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Solar Dc Array Realtime Data in body.
     */
    @GetMapping("")
    public ResponseEntity<List<SolarDcArrayRealtimeDataDTO>> getAllSolarDcArrayRealtimeDatas(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get a page of SolarDcArrayRealtimeDatas");
        Page<SolarDcArrayRealtimeDataDTO> page;
        if (eagerload) {
            page = solarDcArrayRealtimeDataService.findAllWithEagerRelationships(pageable);
        } else {
            page = solarDcArrayRealtimeDataService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /solar-dc-array-realtime-data/:id} : get the "id" solarDcArrayRealtimeData.
     *
     * @param id the id of the solarDcArrayRealtimeDataDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the solarDcArrayRealtimeDataDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<SolarDcArrayRealtimeDataDTO> getSolarDcArrayRealtimeData(@PathVariable("id") Long id) {
        LOG.debug("REST request to get SolarDcArrayRealtimeData : {}", id);
        Optional<SolarDcArrayRealtimeDataDTO> solarDcArrayRealtimeDataDTO = solarDcArrayRealtimeDataService.findOne(id);
        return ResponseUtil.wrapOrNotFound(solarDcArrayRealtimeDataDTO);
    }

    /**
     * {@code DELETE  /solar-dc-array-realtime-data/:id} : delete the "id" solarDcArrayRealtimeData.
     *
     * @param id the id of the solarDcArrayRealtimeDataDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSolarDcArrayRealtimeData(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete SolarDcArrayRealtimeData : {}", id);
        solarDcArrayRealtimeDataService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
