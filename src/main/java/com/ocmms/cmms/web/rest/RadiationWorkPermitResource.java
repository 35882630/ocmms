package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.RadiationWorkPermitRepository;
import com.ocmms.cmms.service.RadiationWorkPermitService;
import com.ocmms.cmms.service.dto.RadiationWorkPermitDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.RadiationWorkPermit}.
 */
@RestController
@RequestMapping("/api/radiation-work-permits")
public class RadiationWorkPermitResource {

    private static final Logger LOG = LoggerFactory.getLogger(RadiationWorkPermitResource.class);

    private static final String ENTITY_NAME = "radiationWorkPermit";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final RadiationWorkPermitService radiationWorkPermitService;

    private final RadiationWorkPermitRepository radiationWorkPermitRepository;

    public RadiationWorkPermitResource(
        RadiationWorkPermitService radiationWorkPermitService,
        RadiationWorkPermitRepository radiationWorkPermitRepository
    ) {
        this.radiationWorkPermitService = radiationWorkPermitService;
        this.radiationWorkPermitRepository = radiationWorkPermitRepository;
    }

    /**
     * {@code POST  /radiation-work-permits} : Create a new radiationWorkPermit.
     *
     * @param radiationWorkPermitDTO the radiationWorkPermitDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new radiationWorkPermitDTO, or with status {@code 400 (Bad Request)} if the radiationWorkPermit already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<RadiationWorkPermitDTO> createRadiationWorkPermit(
        @Valid @RequestBody RadiationWorkPermitDTO radiationWorkPermitDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save RadiationWorkPermit : {}", radiationWorkPermitDTO);
        if (radiationWorkPermitDTO.getId() != null) {
            throw new BadRequestAlertException("A new radiationWorkPermit cannot already have an ID", ENTITY_NAME, "idexists");
        }
        radiationWorkPermitDTO = radiationWorkPermitService.save(radiationWorkPermitDTO);
        return ResponseEntity.created(new URI("/api/radiation-work-permits/" + radiationWorkPermitDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, radiationWorkPermitDTO.getId().toString()))
            .body(radiationWorkPermitDTO);
    }

    /**
     * {@code PUT  /radiation-work-permits/:id} : Updates an existing radiationWorkPermit.
     *
     * @param id the id of the radiationWorkPermitDTO to save.
     * @param radiationWorkPermitDTO the radiationWorkPermitDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated radiationWorkPermitDTO,
     * or with status {@code 400 (Bad Request)} if the radiationWorkPermitDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the radiationWorkPermitDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<RadiationWorkPermitDTO> updateRadiationWorkPermit(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody RadiationWorkPermitDTO radiationWorkPermitDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update RadiationWorkPermit : {}, {}", id, radiationWorkPermitDTO);
        if (radiationWorkPermitDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, radiationWorkPermitDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!radiationWorkPermitRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        radiationWorkPermitDTO = radiationWorkPermitService.update(radiationWorkPermitDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, radiationWorkPermitDTO.getId().toString()))
            .body(radiationWorkPermitDTO);
    }

    /**
     * {@code PATCH  /radiation-work-permits/:id} : Partial updates given fields of an existing radiationWorkPermit, field will ignore if it is null
     *
     * @param id the id of the radiationWorkPermitDTO to save.
     * @param radiationWorkPermitDTO the radiationWorkPermitDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated radiationWorkPermitDTO,
     * or with status {@code 400 (Bad Request)} if the radiationWorkPermitDTO is not valid,
     * or with status {@code 404 (Not Found)} if the radiationWorkPermitDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the radiationWorkPermitDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<RadiationWorkPermitDTO> partialUpdateRadiationWorkPermit(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody RadiationWorkPermitDTO radiationWorkPermitDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update RadiationWorkPermit : {}, {}", id, radiationWorkPermitDTO);
        if (radiationWorkPermitDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, radiationWorkPermitDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!radiationWorkPermitRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<RadiationWorkPermitDTO> result = radiationWorkPermitService.partialUpdate(radiationWorkPermitDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, radiationWorkPermitDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /radiation-work-permits} : get all the Radiation Work Permits.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Radiation Work Permits in body.
     */
    @GetMapping("")
    public ResponseEntity<List<RadiationWorkPermitDTO>> getAllRadiationWorkPermits(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get a page of RadiationWorkPermits");
        Page<RadiationWorkPermitDTO> page;
        if (eagerload) {
            page = radiationWorkPermitService.findAllWithEagerRelationships(pageable);
        } else {
            page = radiationWorkPermitService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /radiation-work-permits/:id} : get the "id" radiationWorkPermit.
     *
     * @param id the id of the radiationWorkPermitDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the radiationWorkPermitDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<RadiationWorkPermitDTO> getRadiationWorkPermit(@PathVariable("id") Long id) {
        LOG.debug("REST request to get RadiationWorkPermit : {}", id);
        Optional<RadiationWorkPermitDTO> radiationWorkPermitDTO = radiationWorkPermitService.findOne(id);
        return ResponseUtil.wrapOrNotFound(radiationWorkPermitDTO);
    }

    /**
     * {@code DELETE  /radiation-work-permits/:id} : delete the "id" radiationWorkPermit.
     *
     * @param id the id of the radiationWorkPermitDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRadiationWorkPermit(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete RadiationWorkPermit : {}", id);
        radiationWorkPermitService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
