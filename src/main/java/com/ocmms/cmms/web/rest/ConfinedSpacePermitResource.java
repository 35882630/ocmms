package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.ConfinedSpacePermitRepository;
import com.ocmms.cmms.service.ConfinedSpacePermitService;
import com.ocmms.cmms.service.dto.ConfinedSpacePermitDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.ConfinedSpacePermit}.
 */
@RestController
@RequestMapping("/api/confined-space-permits")
public class ConfinedSpacePermitResource {

    private static final Logger LOG = LoggerFactory.getLogger(ConfinedSpacePermitResource.class);

    private static final String ENTITY_NAME = "confinedSpacePermit";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final ConfinedSpacePermitService confinedSpacePermitService;

    private final ConfinedSpacePermitRepository confinedSpacePermitRepository;

    public ConfinedSpacePermitResource(
        ConfinedSpacePermitService confinedSpacePermitService,
        ConfinedSpacePermitRepository confinedSpacePermitRepository
    ) {
        this.confinedSpacePermitService = confinedSpacePermitService;
        this.confinedSpacePermitRepository = confinedSpacePermitRepository;
    }

    /**
     * {@code POST  /confined-space-permits} : Create a new confinedSpacePermit.
     *
     * @param confinedSpacePermitDTO the confinedSpacePermitDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new confinedSpacePermitDTO, or with status {@code 400 (Bad Request)} if the confinedSpacePermit already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ConfinedSpacePermitDTO> createConfinedSpacePermit(
        @Valid @RequestBody ConfinedSpacePermitDTO confinedSpacePermitDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save ConfinedSpacePermit : {}", confinedSpacePermitDTO);
        if (confinedSpacePermitDTO.getId() != null) {
            throw new BadRequestAlertException("A new confinedSpacePermit cannot already have an ID", ENTITY_NAME, "idexists");
        }
        confinedSpacePermitDTO = confinedSpacePermitService.save(confinedSpacePermitDTO);
        return ResponseEntity.created(new URI("/api/confined-space-permits/" + confinedSpacePermitDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, confinedSpacePermitDTO.getId().toString()))
            .body(confinedSpacePermitDTO);
    }

    /**
     * {@code PUT  /confined-space-permits/:id} : Updates an existing confinedSpacePermit.
     *
     * @param id the id of the confinedSpacePermitDTO to save.
     * @param confinedSpacePermitDTO the confinedSpacePermitDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated confinedSpacePermitDTO,
     * or with status {@code 400 (Bad Request)} if the confinedSpacePermitDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the confinedSpacePermitDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ConfinedSpacePermitDTO> updateConfinedSpacePermit(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ConfinedSpacePermitDTO confinedSpacePermitDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ConfinedSpacePermit : {}, {}", id, confinedSpacePermitDTO);
        if (confinedSpacePermitDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, confinedSpacePermitDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!confinedSpacePermitRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        confinedSpacePermitDTO = confinedSpacePermitService.update(confinedSpacePermitDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, confinedSpacePermitDTO.getId().toString()))
            .body(confinedSpacePermitDTO);
    }

    /**
     * {@code PATCH  /confined-space-permits/:id} : Partial updates given fields of an existing confinedSpacePermit, field will ignore if it is null
     *
     * @param id the id of the confinedSpacePermitDTO to save.
     * @param confinedSpacePermitDTO the confinedSpacePermitDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated confinedSpacePermitDTO,
     * or with status {@code 400 (Bad Request)} if the confinedSpacePermitDTO is not valid,
     * or with status {@code 404 (Not Found)} if the confinedSpacePermitDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the confinedSpacePermitDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ConfinedSpacePermitDTO> partialUpdateConfinedSpacePermit(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ConfinedSpacePermitDTO confinedSpacePermitDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ConfinedSpacePermit : {}, {}", id, confinedSpacePermitDTO);
        if (confinedSpacePermitDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, confinedSpacePermitDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!confinedSpacePermitRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ConfinedSpacePermitDTO> result = confinedSpacePermitService.partialUpdate(confinedSpacePermitDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, confinedSpacePermitDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /confined-space-permits} : get all the Confined Space Permits.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Confined Space Permits in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ConfinedSpacePermitDTO>> getAllConfinedSpacePermits(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get a page of ConfinedSpacePermits");
        Page<ConfinedSpacePermitDTO> page;
        if (eagerload) {
            page = confinedSpacePermitService.findAllWithEagerRelationships(pageable);
        } else {
            page = confinedSpacePermitService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /confined-space-permits/:id} : get the "id" confinedSpacePermit.
     *
     * @param id the id of the confinedSpacePermitDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the confinedSpacePermitDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ConfinedSpacePermitDTO> getConfinedSpacePermit(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ConfinedSpacePermit : {}", id);
        Optional<ConfinedSpacePermitDTO> confinedSpacePermitDTO = confinedSpacePermitService.findOne(id);
        return ResponseUtil.wrapOrNotFound(confinedSpacePermitDTO);
    }

    /**
     * {@code DELETE  /confined-space-permits/:id} : delete the "id" confinedSpacePermit.
     *
     * @param id the id of the confinedSpacePermitDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteConfinedSpacePermit(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ConfinedSpacePermit : {}", id);
        confinedSpacePermitService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
