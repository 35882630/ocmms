package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.LowTemperatureWorkPermitRepository;
import com.ocmms.cmms.service.LowTemperatureWorkPermitService;
import com.ocmms.cmms.service.dto.LowTemperatureWorkPermitDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.LowTemperatureWorkPermit}.
 */
@RestController
@RequestMapping("/api/low-temperature-work-permits")
public class LowTemperatureWorkPermitResource {

    private static final Logger LOG = LoggerFactory.getLogger(LowTemperatureWorkPermitResource.class);

    private static final String ENTITY_NAME = "lowTemperatureWorkPermit";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final LowTemperatureWorkPermitService lowTemperatureWorkPermitService;

    private final LowTemperatureWorkPermitRepository lowTemperatureWorkPermitRepository;

    public LowTemperatureWorkPermitResource(
        LowTemperatureWorkPermitService lowTemperatureWorkPermitService,
        LowTemperatureWorkPermitRepository lowTemperatureWorkPermitRepository
    ) {
        this.lowTemperatureWorkPermitService = lowTemperatureWorkPermitService;
        this.lowTemperatureWorkPermitRepository = lowTemperatureWorkPermitRepository;
    }

    /**
     * {@code POST  /low-temperature-work-permits} : Create a new lowTemperatureWorkPermit.
     *
     * @param lowTemperatureWorkPermitDTO the lowTemperatureWorkPermitDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new lowTemperatureWorkPermitDTO, or with status {@code 400 (Bad Request)} if the lowTemperatureWorkPermit already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<LowTemperatureWorkPermitDTO> createLowTemperatureWorkPermit(
        @Valid @RequestBody LowTemperatureWorkPermitDTO lowTemperatureWorkPermitDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save LowTemperatureWorkPermit : {}", lowTemperatureWorkPermitDTO);
        if (lowTemperatureWorkPermitDTO.getId() != null) {
            throw new BadRequestAlertException("A new lowTemperatureWorkPermit cannot already have an ID", ENTITY_NAME, "idexists");
        }
        lowTemperatureWorkPermitDTO = lowTemperatureWorkPermitService.save(lowTemperatureWorkPermitDTO);
        return ResponseEntity.created(new URI("/api/low-temperature-work-permits/" + lowTemperatureWorkPermitDTO.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, lowTemperatureWorkPermitDTO.getId().toString())
            )
            .body(lowTemperatureWorkPermitDTO);
    }

    /**
     * {@code PUT  /low-temperature-work-permits/:id} : Updates an existing lowTemperatureWorkPermit.
     *
     * @param id the id of the lowTemperatureWorkPermitDTO to save.
     * @param lowTemperatureWorkPermitDTO the lowTemperatureWorkPermitDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated lowTemperatureWorkPermitDTO,
     * or with status {@code 400 (Bad Request)} if the lowTemperatureWorkPermitDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the lowTemperatureWorkPermitDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<LowTemperatureWorkPermitDTO> updateLowTemperatureWorkPermit(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody LowTemperatureWorkPermitDTO lowTemperatureWorkPermitDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update LowTemperatureWorkPermit : {}, {}", id, lowTemperatureWorkPermitDTO);
        if (lowTemperatureWorkPermitDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, lowTemperatureWorkPermitDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!lowTemperatureWorkPermitRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        lowTemperatureWorkPermitDTO = lowTemperatureWorkPermitService.update(lowTemperatureWorkPermitDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, lowTemperatureWorkPermitDTO.getId().toString()))
            .body(lowTemperatureWorkPermitDTO);
    }

    /**
     * {@code PATCH  /low-temperature-work-permits/:id} : Partial updates given fields of an existing lowTemperatureWorkPermit, field will ignore if it is null
     *
     * @param id the id of the lowTemperatureWorkPermitDTO to save.
     * @param lowTemperatureWorkPermitDTO the lowTemperatureWorkPermitDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated lowTemperatureWorkPermitDTO,
     * or with status {@code 400 (Bad Request)} if the lowTemperatureWorkPermitDTO is not valid,
     * or with status {@code 404 (Not Found)} if the lowTemperatureWorkPermitDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the lowTemperatureWorkPermitDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<LowTemperatureWorkPermitDTO> partialUpdateLowTemperatureWorkPermit(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody LowTemperatureWorkPermitDTO lowTemperatureWorkPermitDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update LowTemperatureWorkPermit : {}, {}", id, lowTemperatureWorkPermitDTO);
        if (lowTemperatureWorkPermitDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, lowTemperatureWorkPermitDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!lowTemperatureWorkPermitRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<LowTemperatureWorkPermitDTO> result = lowTemperatureWorkPermitService.partialUpdate(lowTemperatureWorkPermitDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, lowTemperatureWorkPermitDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /low-temperature-work-permits} : get all the Low Temperature Work Permits.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Low Temperature Work Permits in body.
     */
    @GetMapping("")
    public ResponseEntity<List<LowTemperatureWorkPermitDTO>> getAllLowTemperatureWorkPermits(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get a page of LowTemperatureWorkPermits");
        Page<LowTemperatureWorkPermitDTO> page;
        if (eagerload) {
            page = lowTemperatureWorkPermitService.findAllWithEagerRelationships(pageable);
        } else {
            page = lowTemperatureWorkPermitService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /low-temperature-work-permits/:id} : get the "id" lowTemperatureWorkPermit.
     *
     * @param id the id of the lowTemperatureWorkPermitDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the lowTemperatureWorkPermitDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<LowTemperatureWorkPermitDTO> getLowTemperatureWorkPermit(@PathVariable("id") Long id) {
        LOG.debug("REST request to get LowTemperatureWorkPermit : {}", id);
        Optional<LowTemperatureWorkPermitDTO> lowTemperatureWorkPermitDTO = lowTemperatureWorkPermitService.findOne(id);
        return ResponseUtil.wrapOrNotFound(lowTemperatureWorkPermitDTO);
    }

    /**
     * {@code DELETE  /low-temperature-work-permits/:id} : delete the "id" lowTemperatureWorkPermit.
     *
     * @param id the id of the lowTemperatureWorkPermitDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLowTemperatureWorkPermit(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete LowTemperatureWorkPermit : {}", id);
        lowTemperatureWorkPermitService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
