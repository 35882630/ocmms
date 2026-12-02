package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.RfidReaderTerminalRepository;
import com.ocmms.cmms.service.RfidReaderTerminalQueryService;
import com.ocmms.cmms.service.RfidReaderTerminalService;
import com.ocmms.cmms.service.criteria.RfidReaderTerminalCriteria;
import com.ocmms.cmms.service.dto.RfidReaderTerminalDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.RfidReaderTerminal}.
 */
@RestController
@RequestMapping("/api/rfid-reader-terminals")
public class RfidReaderTerminalResource {

    private static final Logger LOG = LoggerFactory.getLogger(RfidReaderTerminalResource.class);

    private static final String ENTITY_NAME = "rfidReaderTerminal";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final RfidReaderTerminalService rfidReaderTerminalService;

    private final RfidReaderTerminalRepository rfidReaderTerminalRepository;

    private final RfidReaderTerminalQueryService rfidReaderTerminalQueryService;

    public RfidReaderTerminalResource(
        RfidReaderTerminalService rfidReaderTerminalService,
        RfidReaderTerminalRepository rfidReaderTerminalRepository,
        RfidReaderTerminalQueryService rfidReaderTerminalQueryService
    ) {
        this.rfidReaderTerminalService = rfidReaderTerminalService;
        this.rfidReaderTerminalRepository = rfidReaderTerminalRepository;
        this.rfidReaderTerminalQueryService = rfidReaderTerminalQueryService;
    }

    /**
     * {@code POST  /rfid-reader-terminals} : Create a new rfidReaderTerminal.
     *
     * @param rfidReaderTerminalDTO the rfidReaderTerminalDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new rfidReaderTerminalDTO, or with status {@code 400 (Bad Request)} if the rfidReaderTerminal already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<RfidReaderTerminalDTO> createRfidReaderTerminal(@Valid @RequestBody RfidReaderTerminalDTO rfidReaderTerminalDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save RfidReaderTerminal : {}", rfidReaderTerminalDTO);
        if (rfidReaderTerminalDTO.getId() != null) {
            throw new BadRequestAlertException("A new rfidReaderTerminal cannot already have an ID", ENTITY_NAME, "idexists");
        }
        rfidReaderTerminalDTO = rfidReaderTerminalService.save(rfidReaderTerminalDTO);
        return ResponseEntity.created(new URI("/api/rfid-reader-terminals/" + rfidReaderTerminalDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, rfidReaderTerminalDTO.getId().toString()))
            .body(rfidReaderTerminalDTO);
    }

    /**
     * {@code PUT  /rfid-reader-terminals/:id} : Updates an existing rfidReaderTerminal.
     *
     * @param id the id of the rfidReaderTerminalDTO to save.
     * @param rfidReaderTerminalDTO the rfidReaderTerminalDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated rfidReaderTerminalDTO,
     * or with status {@code 400 (Bad Request)} if the rfidReaderTerminalDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the rfidReaderTerminalDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<RfidReaderTerminalDTO> updateRfidReaderTerminal(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody RfidReaderTerminalDTO rfidReaderTerminalDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update RfidReaderTerminal : {}, {}", id, rfidReaderTerminalDTO);
        if (rfidReaderTerminalDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, rfidReaderTerminalDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!rfidReaderTerminalRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        rfidReaderTerminalDTO = rfidReaderTerminalService.update(rfidReaderTerminalDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, rfidReaderTerminalDTO.getId().toString()))
            .body(rfidReaderTerminalDTO);
    }

    /**
     * {@code PATCH  /rfid-reader-terminals/:id} : Partial updates given fields of an existing rfidReaderTerminal, field will ignore if it is null
     *
     * @param id the id of the rfidReaderTerminalDTO to save.
     * @param rfidReaderTerminalDTO the rfidReaderTerminalDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated rfidReaderTerminalDTO,
     * or with status {@code 400 (Bad Request)} if the rfidReaderTerminalDTO is not valid,
     * or with status {@code 404 (Not Found)} if the rfidReaderTerminalDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the rfidReaderTerminalDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<RfidReaderTerminalDTO> partialUpdateRfidReaderTerminal(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody RfidReaderTerminalDTO rfidReaderTerminalDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update RfidReaderTerminal : {}, {}", id, rfidReaderTerminalDTO);
        if (rfidReaderTerminalDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, rfidReaderTerminalDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!rfidReaderTerminalRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<RfidReaderTerminalDTO> result = rfidReaderTerminalService.partialUpdate(rfidReaderTerminalDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, rfidReaderTerminalDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /rfid-reader-terminals} : get all the Rfid Reader Terminals.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Rfid Reader Terminals in body.
     */
    @GetMapping("")
    public ResponseEntity<List<RfidReaderTerminalDTO>> getAllRfidReaderTerminals(
        RfidReaderTerminalCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get RfidReaderTerminals by criteria: {}", criteria);

        Page<RfidReaderTerminalDTO> page = rfidReaderTerminalQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /rfid-reader-terminals/count} : count all the rfidReaderTerminals.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countRfidReaderTerminals(RfidReaderTerminalCriteria criteria) {
        LOG.debug("REST request to count RfidReaderTerminals by criteria: {}", criteria);
        return ResponseEntity.ok().body(rfidReaderTerminalQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /rfid-reader-terminals/:id} : get the "id" rfidReaderTerminal.
     *
     * @param id the id of the rfidReaderTerminalDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the rfidReaderTerminalDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<RfidReaderTerminalDTO> getRfidReaderTerminal(@PathVariable("id") Long id) {
        LOG.debug("REST request to get RfidReaderTerminal : {}", id);
        Optional<RfidReaderTerminalDTO> rfidReaderTerminalDTO = rfidReaderTerminalService.findOne(id);
        return ResponseUtil.wrapOrNotFound(rfidReaderTerminalDTO);
    }

    /**
     * {@code DELETE  /rfid-reader-terminals/:id} : delete the "id" rfidReaderTerminal.
     *
     * @param id the id of the rfidReaderTerminalDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRfidReaderTerminal(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete RfidReaderTerminal : {}", id);
        rfidReaderTerminalService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
