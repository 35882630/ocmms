package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.SolarDcArrayRepository;
import com.ocmms.cmms.service.SolarDcArrayService;
import com.ocmms.cmms.service.dto.SolarDcArrayDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.SolarDcArray}.
 */
@RestController
@RequestMapping("/api/solar-dc-arrays")
public class SolarDcArrayResource {

    private static final Logger LOG = LoggerFactory.getLogger(SolarDcArrayResource.class);

    private static final String ENTITY_NAME = "solarDcArray";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final SolarDcArrayService solarDcArrayService;

    private final SolarDcArrayRepository solarDcArrayRepository;

    public SolarDcArrayResource(SolarDcArrayService solarDcArrayService, SolarDcArrayRepository solarDcArrayRepository) {
        this.solarDcArrayService = solarDcArrayService;
        this.solarDcArrayRepository = solarDcArrayRepository;
    }

    /**
     * {@code POST  /solar-dc-arrays} : Create a new solarDcArray.
     *
     * @param solarDcArrayDTO the solarDcArrayDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new solarDcArrayDTO, or with status {@code 400 (Bad Request)} if the solarDcArray already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<SolarDcArrayDTO> createSolarDcArray(@Valid @RequestBody SolarDcArrayDTO solarDcArrayDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save SolarDcArray : {}", solarDcArrayDTO);
        if (solarDcArrayDTO.getId() != null) {
            throw new BadRequestAlertException("A new solarDcArray cannot already have an ID", ENTITY_NAME, "idexists");
        }
        solarDcArrayDTO = solarDcArrayService.save(solarDcArrayDTO);
        return ResponseEntity.created(new URI("/api/solar-dc-arrays/" + solarDcArrayDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, solarDcArrayDTO.getId().toString()))
            .body(solarDcArrayDTO);
    }

    /**
     * {@code PUT  /solar-dc-arrays/:id} : Updates an existing solarDcArray.
     *
     * @param id the id of the solarDcArrayDTO to save.
     * @param solarDcArrayDTO the solarDcArrayDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated solarDcArrayDTO,
     * or with status {@code 400 (Bad Request)} if the solarDcArrayDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the solarDcArrayDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<SolarDcArrayDTO> updateSolarDcArray(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody SolarDcArrayDTO solarDcArrayDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update SolarDcArray : {}, {}", id, solarDcArrayDTO);
        if (solarDcArrayDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, solarDcArrayDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!solarDcArrayRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        solarDcArrayDTO = solarDcArrayService.update(solarDcArrayDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, solarDcArrayDTO.getId().toString()))
            .body(solarDcArrayDTO);
    }

    /**
     * {@code PATCH  /solar-dc-arrays/:id} : Partial updates given fields of an existing solarDcArray, field will ignore if it is null
     *
     * @param id the id of the solarDcArrayDTO to save.
     * @param solarDcArrayDTO the solarDcArrayDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated solarDcArrayDTO,
     * or with status {@code 400 (Bad Request)} if the solarDcArrayDTO is not valid,
     * or with status {@code 404 (Not Found)} if the solarDcArrayDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the solarDcArrayDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<SolarDcArrayDTO> partialUpdateSolarDcArray(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody SolarDcArrayDTO solarDcArrayDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update SolarDcArray : {}, {}", id, solarDcArrayDTO);
        if (solarDcArrayDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, solarDcArrayDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!solarDcArrayRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<SolarDcArrayDTO> result = solarDcArrayService.partialUpdate(solarDcArrayDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, solarDcArrayDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /solar-dc-arrays} : get all the Solar Dc Arrays.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Solar Dc Arrays in body.
     */
    @GetMapping("")
    public ResponseEntity<List<SolarDcArrayDTO>> getAllSolarDcArrays(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get a page of SolarDcArrays");
        Page<SolarDcArrayDTO> page;
        if (eagerload) {
            page = solarDcArrayService.findAllWithEagerRelationships(pageable);
        } else {
            page = solarDcArrayService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /solar-dc-arrays/:id} : get the "id" solarDcArray.
     *
     * @param id the id of the solarDcArrayDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the solarDcArrayDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<SolarDcArrayDTO> getSolarDcArray(@PathVariable("id") Long id) {
        LOG.debug("REST request to get SolarDcArray : {}", id);
        Optional<SolarDcArrayDTO> solarDcArrayDTO = solarDcArrayService.findOne(id);
        return ResponseUtil.wrapOrNotFound(solarDcArrayDTO);
    }

    /**
     * {@code DELETE  /solar-dc-arrays/:id} : delete the "id" solarDcArray.
     *
     * @param id the id of the solarDcArrayDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSolarDcArray(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete SolarDcArray : {}", id);
        solarDcArrayService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
