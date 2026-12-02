package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.RfidTagRepository;
import com.ocmms.cmms.service.RfidTagQueryService;
import com.ocmms.cmms.service.RfidTagService;
import com.ocmms.cmms.service.criteria.RfidTagCriteria;
import com.ocmms.cmms.service.dto.RfidTagDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.RfidTag}.
 */
@RestController
@RequestMapping("/api/rfid-tags")
public class RfidTagResource {

    private static final Logger LOG = LoggerFactory.getLogger(RfidTagResource.class);

    private static final String ENTITY_NAME = "rfidTag";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final RfidTagService rfidTagService;

    private final RfidTagRepository rfidTagRepository;

    private final RfidTagQueryService rfidTagQueryService;

    public RfidTagResource(RfidTagService rfidTagService, RfidTagRepository rfidTagRepository, RfidTagQueryService rfidTagQueryService) {
        this.rfidTagService = rfidTagService;
        this.rfidTagRepository = rfidTagRepository;
        this.rfidTagQueryService = rfidTagQueryService;
    }

    /**
     * {@code POST  /rfid-tags} : Create a new rfidTag.
     *
     * @param rfidTagDTO the rfidTagDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new rfidTagDTO, or with status {@code 400 (Bad Request)} if the rfidTag already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<RfidTagDTO> createRfidTag(@Valid @RequestBody RfidTagDTO rfidTagDTO) throws URISyntaxException {
        LOG.debug("REST request to save RfidTag : {}", rfidTagDTO);
        if (rfidTagDTO.getId() != null) {
            throw new BadRequestAlertException("A new rfidTag cannot already have an ID", ENTITY_NAME, "idexists");
        }
        rfidTagDTO = rfidTagService.save(rfidTagDTO);
        return ResponseEntity.created(new URI("/api/rfid-tags/" + rfidTagDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, rfidTagDTO.getId().toString()))
            .body(rfidTagDTO);
    }

    /**
     * {@code PUT  /rfid-tags/:id} : Updates an existing rfidTag.
     *
     * @param id the id of the rfidTagDTO to save.
     * @param rfidTagDTO the rfidTagDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated rfidTagDTO,
     * or with status {@code 400 (Bad Request)} if the rfidTagDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the rfidTagDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<RfidTagDTO> updateRfidTag(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody RfidTagDTO rfidTagDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update RfidTag : {}, {}", id, rfidTagDTO);
        if (rfidTagDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, rfidTagDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!rfidTagRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        rfidTagDTO = rfidTagService.update(rfidTagDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, rfidTagDTO.getId().toString()))
            .body(rfidTagDTO);
    }

    /**
     * {@code PATCH  /rfid-tags/:id} : Partial updates given fields of an existing rfidTag, field will ignore if it is null
     *
     * @param id the id of the rfidTagDTO to save.
     * @param rfidTagDTO the rfidTagDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated rfidTagDTO,
     * or with status {@code 400 (Bad Request)} if the rfidTagDTO is not valid,
     * or with status {@code 404 (Not Found)} if the rfidTagDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the rfidTagDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<RfidTagDTO> partialUpdateRfidTag(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody RfidTagDTO rfidTagDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update RfidTag : {}, {}", id, rfidTagDTO);
        if (rfidTagDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, rfidTagDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!rfidTagRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<RfidTagDTO> result = rfidTagService.partialUpdate(rfidTagDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, rfidTagDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /rfid-tags} : get all the Rfid Tags.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Rfid Tags in body.
     */
    @GetMapping("")
    public ResponseEntity<List<RfidTagDTO>> getAllRfidTags(
        RfidTagCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get RfidTags by criteria: {}", criteria);

        Page<RfidTagDTO> page = rfidTagQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /rfid-tags/count} : count all the rfidTags.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countRfidTags(RfidTagCriteria criteria) {
        LOG.debug("REST request to count RfidTags by criteria: {}", criteria);
        return ResponseEntity.ok().body(rfidTagQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /rfid-tags/:id} : get the "id" rfidTag.
     *
     * @param id the id of the rfidTagDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the rfidTagDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<RfidTagDTO> getRfidTag(@PathVariable("id") Long id) {
        LOG.debug("REST request to get RfidTag : {}", id);
        Optional<RfidTagDTO> rfidTagDTO = rfidTagService.findOne(id);
        return ResponseUtil.wrapOrNotFound(rfidTagDTO);
    }

    /**
     * {@code DELETE  /rfid-tags/:id} : delete the "id" rfidTag.
     *
     * @param id the id of the rfidTagDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRfidTag(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete RfidTag : {}", id);
        rfidTagService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
