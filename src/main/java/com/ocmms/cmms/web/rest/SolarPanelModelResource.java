package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.SolarPanelModelRepository;
import com.ocmms.cmms.service.SolarPanelModelService;
import com.ocmms.cmms.service.dto.SolarPanelModelDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.SolarPanelModel}.
 */
@RestController
@RequestMapping("/api/solar-panel-models")
public class SolarPanelModelResource {

    private static final Logger LOG = LoggerFactory.getLogger(SolarPanelModelResource.class);

    private static final String ENTITY_NAME = "solarPanelModel";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final SolarPanelModelService solarPanelModelService;

    private final SolarPanelModelRepository solarPanelModelRepository;

    public SolarPanelModelResource(SolarPanelModelService solarPanelModelService, SolarPanelModelRepository solarPanelModelRepository) {
        this.solarPanelModelService = solarPanelModelService;
        this.solarPanelModelRepository = solarPanelModelRepository;
    }

    /**
     * {@code POST  /solar-panel-models} : Create a new solarPanelModel.
     *
     * @param solarPanelModelDTO the solarPanelModelDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new solarPanelModelDTO, or with status {@code 400 (Bad Request)} if the solarPanelModel already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<SolarPanelModelDTO> createSolarPanelModel(@Valid @RequestBody SolarPanelModelDTO solarPanelModelDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save SolarPanelModel : {}", solarPanelModelDTO);
        if (solarPanelModelDTO.getId() != null) {
            throw new BadRequestAlertException("A new solarPanelModel cannot already have an ID", ENTITY_NAME, "idexists");
        }
        solarPanelModelDTO = solarPanelModelService.save(solarPanelModelDTO);
        return ResponseEntity.created(new URI("/api/solar-panel-models/" + solarPanelModelDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, solarPanelModelDTO.getId().toString()))
            .body(solarPanelModelDTO);
    }

    /**
     * {@code PUT  /solar-panel-models/:id} : Updates an existing solarPanelModel.
     *
     * @param id the id of the solarPanelModelDTO to save.
     * @param solarPanelModelDTO the solarPanelModelDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated solarPanelModelDTO,
     * or with status {@code 400 (Bad Request)} if the solarPanelModelDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the solarPanelModelDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<SolarPanelModelDTO> updateSolarPanelModel(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody SolarPanelModelDTO solarPanelModelDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update SolarPanelModel : {}, {}", id, solarPanelModelDTO);
        if (solarPanelModelDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, solarPanelModelDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!solarPanelModelRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        solarPanelModelDTO = solarPanelModelService.update(solarPanelModelDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, solarPanelModelDTO.getId().toString()))
            .body(solarPanelModelDTO);
    }

    /**
     * {@code PATCH  /solar-panel-models/:id} : Partial updates given fields of an existing solarPanelModel, field will ignore if it is null
     *
     * @param id the id of the solarPanelModelDTO to save.
     * @param solarPanelModelDTO the solarPanelModelDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated solarPanelModelDTO,
     * or with status {@code 400 (Bad Request)} if the solarPanelModelDTO is not valid,
     * or with status {@code 404 (Not Found)} if the solarPanelModelDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the solarPanelModelDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<SolarPanelModelDTO> partialUpdateSolarPanelModel(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody SolarPanelModelDTO solarPanelModelDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update SolarPanelModel : {}, {}", id, solarPanelModelDTO);
        if (solarPanelModelDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, solarPanelModelDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!solarPanelModelRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<SolarPanelModelDTO> result = solarPanelModelService.partialUpdate(solarPanelModelDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, solarPanelModelDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /solar-panel-models} : get all the Solar Panel Models.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Solar Panel Models in body.
     */
    @GetMapping("")
    public ResponseEntity<List<SolarPanelModelDTO>> getAllSolarPanelModels(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get a page of SolarPanelModels");
        Page<SolarPanelModelDTO> page = solarPanelModelService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /solar-panel-models/:id} : get the "id" solarPanelModel.
     *
     * @param id the id of the solarPanelModelDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the solarPanelModelDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<SolarPanelModelDTO> getSolarPanelModel(@PathVariable("id") Long id) {
        LOG.debug("REST request to get SolarPanelModel : {}", id);
        Optional<SolarPanelModelDTO> solarPanelModelDTO = solarPanelModelService.findOne(id);
        return ResponseUtil.wrapOrNotFound(solarPanelModelDTO);
    }

    /**
     * {@code DELETE  /solar-panel-models/:id} : delete the "id" solarPanelModel.
     *
     * @param id the id of the solarPanelModelDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSolarPanelModel(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete SolarPanelModel : {}", id);
        solarPanelModelService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
