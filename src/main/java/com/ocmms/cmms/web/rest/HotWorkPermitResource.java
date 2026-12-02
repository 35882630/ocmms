package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.HotWorkPermitRepository;
import com.ocmms.cmms.service.HotWorkPermitService;
import com.ocmms.cmms.service.dto.HotWorkPermitDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.HotWorkPermit}.
 */
@RestController
@RequestMapping("/api/hot-work-permits")
public class HotWorkPermitResource {

    private static final Logger LOG = LoggerFactory.getLogger(HotWorkPermitResource.class);

    private static final String ENTITY_NAME = "hotWorkPermit";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final HotWorkPermitService hotWorkPermitService;

    private final HotWorkPermitRepository hotWorkPermitRepository;

    public HotWorkPermitResource(HotWorkPermitService hotWorkPermitService, HotWorkPermitRepository hotWorkPermitRepository) {
        this.hotWorkPermitService = hotWorkPermitService;
        this.hotWorkPermitRepository = hotWorkPermitRepository;
    }

    /**
     * {@code POST  /hot-work-permits} : Create a new hotWorkPermit.
     *
     * @param hotWorkPermitDTO the hotWorkPermitDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new hotWorkPermitDTO, or with status {@code 400 (Bad Request)} if the hotWorkPermit already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<HotWorkPermitDTO> createHotWorkPermit(@Valid @RequestBody HotWorkPermitDTO hotWorkPermitDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save HotWorkPermit : {}", hotWorkPermitDTO);
        if (hotWorkPermitDTO.getId() != null) {
            throw new BadRequestAlertException("A new hotWorkPermit cannot already have an ID", ENTITY_NAME, "idexists");
        }
        hotWorkPermitDTO = hotWorkPermitService.save(hotWorkPermitDTO);
        return ResponseEntity.created(new URI("/api/hot-work-permits/" + hotWorkPermitDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, hotWorkPermitDTO.getId().toString()))
            .body(hotWorkPermitDTO);
    }

    /**
     * {@code PUT  /hot-work-permits/:id} : Updates an existing hotWorkPermit.
     *
     * @param id the id of the hotWorkPermitDTO to save.
     * @param hotWorkPermitDTO the hotWorkPermitDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated hotWorkPermitDTO,
     * or with status {@code 400 (Bad Request)} if the hotWorkPermitDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the hotWorkPermitDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<HotWorkPermitDTO> updateHotWorkPermit(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody HotWorkPermitDTO hotWorkPermitDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update HotWorkPermit : {}, {}", id, hotWorkPermitDTO);
        if (hotWorkPermitDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, hotWorkPermitDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!hotWorkPermitRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        hotWorkPermitDTO = hotWorkPermitService.update(hotWorkPermitDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, hotWorkPermitDTO.getId().toString()))
            .body(hotWorkPermitDTO);
    }

    /**
     * {@code PATCH  /hot-work-permits/:id} : Partial updates given fields of an existing hotWorkPermit, field will ignore if it is null
     *
     * @param id the id of the hotWorkPermitDTO to save.
     * @param hotWorkPermitDTO the hotWorkPermitDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated hotWorkPermitDTO,
     * or with status {@code 400 (Bad Request)} if the hotWorkPermitDTO is not valid,
     * or with status {@code 404 (Not Found)} if the hotWorkPermitDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the hotWorkPermitDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<HotWorkPermitDTO> partialUpdateHotWorkPermit(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody HotWorkPermitDTO hotWorkPermitDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update HotWorkPermit : {}, {}", id, hotWorkPermitDTO);
        if (hotWorkPermitDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, hotWorkPermitDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!hotWorkPermitRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<HotWorkPermitDTO> result = hotWorkPermitService.partialUpdate(hotWorkPermitDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, hotWorkPermitDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /hot-work-permits} : get all the Hot Work Permits.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Hot Work Permits in body.
     */
    @GetMapping("")
    public ResponseEntity<List<HotWorkPermitDTO>> getAllHotWorkPermits(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get a page of HotWorkPermits");
        Page<HotWorkPermitDTO> page;
        if (eagerload) {
            page = hotWorkPermitService.findAllWithEagerRelationships(pageable);
        } else {
            page = hotWorkPermitService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /hot-work-permits/:id} : get the "id" hotWorkPermit.
     *
     * @param id the id of the hotWorkPermitDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the hotWorkPermitDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<HotWorkPermitDTO> getHotWorkPermit(@PathVariable("id") Long id) {
        LOG.debug("REST request to get HotWorkPermit : {}", id);
        Optional<HotWorkPermitDTO> hotWorkPermitDTO = hotWorkPermitService.findOne(id);
        return ResponseUtil.wrapOrNotFound(hotWorkPermitDTO);
    }

    /**
     * {@code DELETE  /hot-work-permits/:id} : delete the "id" hotWorkPermit.
     *
     * @param id the id of the hotWorkPermitDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHotWorkPermit(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete HotWorkPermit : {}", id);
        hotWorkPermitService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
