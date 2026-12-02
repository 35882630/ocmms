package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.ExcavationPermitRepository;
import com.ocmms.cmms.service.ExcavationPermitService;
import com.ocmms.cmms.service.dto.ExcavationPermitDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.ExcavationPermit}.
 */
@RestController
@RequestMapping("/api/excavation-permits")
public class ExcavationPermitResource {

    private static final Logger LOG = LoggerFactory.getLogger(ExcavationPermitResource.class);

    private static final String ENTITY_NAME = "excavationPermit";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final ExcavationPermitService excavationPermitService;

    private final ExcavationPermitRepository excavationPermitRepository;

    public ExcavationPermitResource(
        ExcavationPermitService excavationPermitService,
        ExcavationPermitRepository excavationPermitRepository
    ) {
        this.excavationPermitService = excavationPermitService;
        this.excavationPermitRepository = excavationPermitRepository;
    }

    /**
     * {@code POST  /excavation-permits} : Create a new excavationPermit.
     *
     * @param excavationPermitDTO the excavationPermitDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new excavationPermitDTO, or with status {@code 400 (Bad Request)} if the excavationPermit already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ExcavationPermitDTO> createExcavationPermit(@Valid @RequestBody ExcavationPermitDTO excavationPermitDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save ExcavationPermit : {}", excavationPermitDTO);
        if (excavationPermitDTO.getId() != null) {
            throw new BadRequestAlertException("A new excavationPermit cannot already have an ID", ENTITY_NAME, "idexists");
        }
        excavationPermitDTO = excavationPermitService.save(excavationPermitDTO);
        return ResponseEntity.created(new URI("/api/excavation-permits/" + excavationPermitDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, excavationPermitDTO.getId().toString()))
            .body(excavationPermitDTO);
    }

    /**
     * {@code PUT  /excavation-permits/:id} : Updates an existing excavationPermit.
     *
     * @param id the id of the excavationPermitDTO to save.
     * @param excavationPermitDTO the excavationPermitDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated excavationPermitDTO,
     * or with status {@code 400 (Bad Request)} if the excavationPermitDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the excavationPermitDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ExcavationPermitDTO> updateExcavationPermit(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ExcavationPermitDTO excavationPermitDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ExcavationPermit : {}, {}", id, excavationPermitDTO);
        if (excavationPermitDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, excavationPermitDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!excavationPermitRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        excavationPermitDTO = excavationPermitService.update(excavationPermitDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, excavationPermitDTO.getId().toString()))
            .body(excavationPermitDTO);
    }

    /**
     * {@code PATCH  /excavation-permits/:id} : Partial updates given fields of an existing excavationPermit, field will ignore if it is null
     *
     * @param id the id of the excavationPermitDTO to save.
     * @param excavationPermitDTO the excavationPermitDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated excavationPermitDTO,
     * or with status {@code 400 (Bad Request)} if the excavationPermitDTO is not valid,
     * or with status {@code 404 (Not Found)} if the excavationPermitDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the excavationPermitDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ExcavationPermitDTO> partialUpdateExcavationPermit(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ExcavationPermitDTO excavationPermitDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ExcavationPermit : {}, {}", id, excavationPermitDTO);
        if (excavationPermitDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, excavationPermitDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!excavationPermitRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ExcavationPermitDTO> result = excavationPermitService.partialUpdate(excavationPermitDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, excavationPermitDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /excavation-permits} : get all the Excavation Permits.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Excavation Permits in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ExcavationPermitDTO>> getAllExcavationPermits(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get a page of ExcavationPermits");
        Page<ExcavationPermitDTO> page;
        if (eagerload) {
            page = excavationPermitService.findAllWithEagerRelationships(pageable);
        } else {
            page = excavationPermitService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /excavation-permits/:id} : get the "id" excavationPermit.
     *
     * @param id the id of the excavationPermitDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the excavationPermitDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ExcavationPermitDTO> getExcavationPermit(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ExcavationPermit : {}", id);
        Optional<ExcavationPermitDTO> excavationPermitDTO = excavationPermitService.findOne(id);
        return ResponseUtil.wrapOrNotFound(excavationPermitDTO);
    }

    /**
     * {@code DELETE  /excavation-permits/:id} : delete the "id" excavationPermit.
     *
     * @param id the id of the excavationPermitDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExcavationPermit(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ExcavationPermit : {}", id);
        excavationPermitService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
