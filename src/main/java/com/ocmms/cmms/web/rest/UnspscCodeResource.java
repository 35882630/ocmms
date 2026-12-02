package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.UnspscCodeRepository;
import com.ocmms.cmms.service.UnspscCodeQueryService;
import com.ocmms.cmms.service.UnspscCodeService;
import com.ocmms.cmms.service.criteria.UnspscCodeCriteria;
import com.ocmms.cmms.service.dto.UnspscCodeDTO;
import com.ocmms.cmms.web.rest.errors.BadRequestAlertException;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.UnspscCode}.
 */
@RestController
@RequestMapping("/api/unspsc-codes")
public class UnspscCodeResource {

    private static final Logger LOG = LoggerFactory.getLogger(UnspscCodeResource.class);

    private static final String ENTITY_NAME = "unspscCode";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final UnspscCodeService unspscCodeService;

    private final UnspscCodeRepository unspscCodeRepository;

    private final UnspscCodeQueryService unspscCodeQueryService;

    public UnspscCodeResource(
        UnspscCodeService unspscCodeService,
        UnspscCodeRepository unspscCodeRepository,
        UnspscCodeQueryService unspscCodeQueryService
    ) {
        this.unspscCodeService = unspscCodeService;
        this.unspscCodeRepository = unspscCodeRepository;
        this.unspscCodeQueryService = unspscCodeQueryService;
    }

    /**
     * {@code POST  /unspsc-codes} : Create a new unspscCode.
     *
     * @param unspscCodeDTO the unspscCodeDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new unspscCodeDTO, or with status {@code 400 (Bad Request)} if the unspscCode already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<UnspscCodeDTO> createUnspscCode(@RequestBody UnspscCodeDTO unspscCodeDTO) throws URISyntaxException {
        LOG.debug("REST request to save UnspscCode : {}", unspscCodeDTO);
        if (unspscCodeDTO.getId() != null) {
            throw new BadRequestAlertException("A new unspscCode cannot already have an ID", ENTITY_NAME, "idexists");
        }
        unspscCodeDTO = unspscCodeService.save(unspscCodeDTO);
        return ResponseEntity.created(new URI("/api/unspsc-codes/" + unspscCodeDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, unspscCodeDTO.getId().toString()))
            .body(unspscCodeDTO);
    }

    /**
     * {@code PUT  /unspsc-codes/:id} : Updates an existing unspscCode.
     *
     * @param id the id of the unspscCodeDTO to save.
     * @param unspscCodeDTO the unspscCodeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated unspscCodeDTO,
     * or with status {@code 400 (Bad Request)} if the unspscCodeDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the unspscCodeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<UnspscCodeDTO> updateUnspscCode(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody UnspscCodeDTO unspscCodeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update UnspscCode : {}, {}", id, unspscCodeDTO);
        if (unspscCodeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, unspscCodeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!unspscCodeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        unspscCodeDTO = unspscCodeService.update(unspscCodeDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, unspscCodeDTO.getId().toString()))
            .body(unspscCodeDTO);
    }

    /**
     * {@code PATCH  /unspsc-codes/:id} : Partial updates given fields of an existing unspscCode, field will ignore if it is null
     *
     * @param id the id of the unspscCodeDTO to save.
     * @param unspscCodeDTO the unspscCodeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated unspscCodeDTO,
     * or with status {@code 400 (Bad Request)} if the unspscCodeDTO is not valid,
     * or with status {@code 404 (Not Found)} if the unspscCodeDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the unspscCodeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<UnspscCodeDTO> partialUpdateUnspscCode(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody UnspscCodeDTO unspscCodeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update UnspscCode : {}, {}", id, unspscCodeDTO);
        if (unspscCodeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, unspscCodeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!unspscCodeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<UnspscCodeDTO> result = unspscCodeService.partialUpdate(unspscCodeDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, unspscCodeDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /unspsc-codes} : get all the Unspsc Codes.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Unspsc Codes in body.
     */
    @GetMapping("")
    public ResponseEntity<List<UnspscCodeDTO>> getAllUnspscCodes(
        UnspscCodeCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get UnspscCodes by criteria: {}", criteria);

        Page<UnspscCodeDTO> page = unspscCodeQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /unspsc-codes/count} : count all the unspscCodes.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countUnspscCodes(UnspscCodeCriteria criteria) {
        LOG.debug("REST request to count UnspscCodes by criteria: {}", criteria);
        return ResponseEntity.ok().body(unspscCodeQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /unspsc-codes/:id} : get the "id" unspscCode.
     *
     * @param id the id of the unspscCodeDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the unspscCodeDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<UnspscCodeDTO> getUnspscCode(@PathVariable("id") Long id) {
        LOG.debug("REST request to get UnspscCode : {}", id);
        Optional<UnspscCodeDTO> unspscCodeDTO = unspscCodeService.findOne(id);
        return ResponseUtil.wrapOrNotFound(unspscCodeDTO);
    }

    /**
     * {@code DELETE  /unspsc-codes/:id} : delete the "id" unspscCode.
     *
     * @param id the id of the unspscCodeDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUnspscCode(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete UnspscCode : {}", id);
        unspscCodeService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
