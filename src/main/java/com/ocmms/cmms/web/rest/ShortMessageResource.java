package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.ShortMessageRepository;
import com.ocmms.cmms.service.ShortMessageQueryService;
import com.ocmms.cmms.service.ShortMessageService;
import com.ocmms.cmms.service.criteria.ShortMessageCriteria;
import com.ocmms.cmms.service.dto.ShortMessageDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.ShortMessage}.
 */
@RestController
@RequestMapping("/api/short-messages")
public class ShortMessageResource {

    private static final Logger LOG = LoggerFactory.getLogger(ShortMessageResource.class);

    private static final String ENTITY_NAME = "shortMessage";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final ShortMessageService shortMessageService;

    private final ShortMessageRepository shortMessageRepository;

    private final ShortMessageQueryService shortMessageQueryService;

    public ShortMessageResource(
        ShortMessageService shortMessageService,
        ShortMessageRepository shortMessageRepository,
        ShortMessageQueryService shortMessageQueryService
    ) {
        this.shortMessageService = shortMessageService;
        this.shortMessageRepository = shortMessageRepository;
        this.shortMessageQueryService = shortMessageQueryService;
    }

    /**
     * {@code POST  /short-messages} : Create a new shortMessage.
     *
     * @param shortMessageDTO the shortMessageDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new shortMessageDTO, or with status {@code 400 (Bad Request)} if the shortMessage already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ShortMessageDTO> createShortMessage(@RequestBody ShortMessageDTO shortMessageDTO) throws URISyntaxException {
        LOG.debug("REST request to save ShortMessage : {}", shortMessageDTO);
        if (shortMessageDTO.getId() != null) {
            throw new BadRequestAlertException("A new shortMessage cannot already have an ID", ENTITY_NAME, "idexists");
        }
        shortMessageDTO = shortMessageService.save(shortMessageDTO);
        return ResponseEntity.created(new URI("/api/short-messages/" + shortMessageDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, shortMessageDTO.getId().toString()))
            .body(shortMessageDTO);
    }

    /**
     * {@code PUT  /short-messages/:id} : Updates an existing shortMessage.
     *
     * @param id the id of the shortMessageDTO to save.
     * @param shortMessageDTO the shortMessageDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated shortMessageDTO,
     * or with status {@code 400 (Bad Request)} if the shortMessageDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the shortMessageDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ShortMessageDTO> updateShortMessage(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ShortMessageDTO shortMessageDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ShortMessage : {}, {}", id, shortMessageDTO);
        if (shortMessageDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, shortMessageDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!shortMessageRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        shortMessageDTO = shortMessageService.update(shortMessageDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, shortMessageDTO.getId().toString()))
            .body(shortMessageDTO);
    }

    /**
     * {@code PATCH  /short-messages/:id} : Partial updates given fields of an existing shortMessage, field will ignore if it is null
     *
     * @param id the id of the shortMessageDTO to save.
     * @param shortMessageDTO the shortMessageDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated shortMessageDTO,
     * or with status {@code 400 (Bad Request)} if the shortMessageDTO is not valid,
     * or with status {@code 404 (Not Found)} if the shortMessageDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the shortMessageDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ShortMessageDTO> partialUpdateShortMessage(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ShortMessageDTO shortMessageDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ShortMessage : {}, {}", id, shortMessageDTO);
        if (shortMessageDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, shortMessageDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!shortMessageRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ShortMessageDTO> result = shortMessageService.partialUpdate(shortMessageDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, shortMessageDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /short-messages} : get all the Short Messages.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Short Messages in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ShortMessageDTO>> getAllShortMessages(
        ShortMessageCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get ShortMessages by criteria: {}", criteria);

        Page<ShortMessageDTO> page = shortMessageQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /short-messages/count} : count all the shortMessages.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countShortMessages(ShortMessageCriteria criteria) {
        LOG.debug("REST request to count ShortMessages by criteria: {}", criteria);
        return ResponseEntity.ok().body(shortMessageQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /short-messages/:id} : get the "id" shortMessage.
     *
     * @param id the id of the shortMessageDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the shortMessageDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ShortMessageDTO> getShortMessage(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ShortMessage : {}", id);
        Optional<ShortMessageDTO> shortMessageDTO = shortMessageService.findOne(id);
        return ResponseUtil.wrapOrNotFound(shortMessageDTO);
    }

    /**
     * {@code DELETE  /short-messages/:id} : delete the "id" shortMessage.
     *
     * @param id the id of the shortMessageDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShortMessage(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ShortMessage : {}", id);
        shortMessageService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
