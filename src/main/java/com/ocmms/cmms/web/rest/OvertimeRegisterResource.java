package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.OvertimeRegisterRepository;
import com.ocmms.cmms.service.OvertimeRegisterQueryService;
import com.ocmms.cmms.service.OvertimeRegisterService;
import com.ocmms.cmms.service.criteria.OvertimeRegisterCriteria;
import com.ocmms.cmms.service.dto.OvertimeRegisterDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.OvertimeRegister}.
 */
@RestController
@RequestMapping("/api/overtime-registers")
public class OvertimeRegisterResource {

    private static final Logger LOG = LoggerFactory.getLogger(OvertimeRegisterResource.class);

    private static final String ENTITY_NAME = "overtimeRegister";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final OvertimeRegisterService overtimeRegisterService;

    private final OvertimeRegisterRepository overtimeRegisterRepository;

    private final OvertimeRegisterQueryService overtimeRegisterQueryService;

    public OvertimeRegisterResource(
        OvertimeRegisterService overtimeRegisterService,
        OvertimeRegisterRepository overtimeRegisterRepository,
        OvertimeRegisterQueryService overtimeRegisterQueryService
    ) {
        this.overtimeRegisterService = overtimeRegisterService;
        this.overtimeRegisterRepository = overtimeRegisterRepository;
        this.overtimeRegisterQueryService = overtimeRegisterQueryService;
    }

    /**
     * {@code POST  /overtime-registers} : Create a new overtimeRegister.
     *
     * @param overtimeRegisterDTO the overtimeRegisterDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new overtimeRegisterDTO, or with status {@code 400 (Bad Request)} if the overtimeRegister already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<OvertimeRegisterDTO> createOvertimeRegister(@Valid @RequestBody OvertimeRegisterDTO overtimeRegisterDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save OvertimeRegister : {}", overtimeRegisterDTO);
        if (overtimeRegisterDTO.getId() != null) {
            throw new BadRequestAlertException("A new overtimeRegister cannot already have an ID", ENTITY_NAME, "idexists");
        }
        overtimeRegisterDTO = overtimeRegisterService.save(overtimeRegisterDTO);
        return ResponseEntity.created(new URI("/api/overtime-registers/" + overtimeRegisterDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, overtimeRegisterDTO.getId().toString()))
            .body(overtimeRegisterDTO);
    }

    /**
     * {@code PUT  /overtime-registers/:id} : Updates an existing overtimeRegister.
     *
     * @param id the id of the overtimeRegisterDTO to save.
     * @param overtimeRegisterDTO the overtimeRegisterDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated overtimeRegisterDTO,
     * or with status {@code 400 (Bad Request)} if the overtimeRegisterDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the overtimeRegisterDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<OvertimeRegisterDTO> updateOvertimeRegister(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody OvertimeRegisterDTO overtimeRegisterDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update OvertimeRegister : {}, {}", id, overtimeRegisterDTO);
        if (overtimeRegisterDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, overtimeRegisterDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!overtimeRegisterRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        overtimeRegisterDTO = overtimeRegisterService.update(overtimeRegisterDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, overtimeRegisterDTO.getId().toString()))
            .body(overtimeRegisterDTO);
    }

    /**
     * {@code PATCH  /overtime-registers/:id} : Partial updates given fields of an existing overtimeRegister, field will ignore if it is null
     *
     * @param id the id of the overtimeRegisterDTO to save.
     * @param overtimeRegisterDTO the overtimeRegisterDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated overtimeRegisterDTO,
     * or with status {@code 400 (Bad Request)} if the overtimeRegisterDTO is not valid,
     * or with status {@code 404 (Not Found)} if the overtimeRegisterDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the overtimeRegisterDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<OvertimeRegisterDTO> partialUpdateOvertimeRegister(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody OvertimeRegisterDTO overtimeRegisterDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update OvertimeRegister : {}, {}", id, overtimeRegisterDTO);
        if (overtimeRegisterDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, overtimeRegisterDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!overtimeRegisterRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<OvertimeRegisterDTO> result = overtimeRegisterService.partialUpdate(overtimeRegisterDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, overtimeRegisterDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /overtime-registers} : get all the Overtime Registers.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Overtime Registers in body.
     */
    @GetMapping("")
    public ResponseEntity<List<OvertimeRegisterDTO>> getAllOvertimeRegisters(
        OvertimeRegisterCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get OvertimeRegisters by criteria: {}", criteria);

        Page<OvertimeRegisterDTO> page = overtimeRegisterQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /overtime-registers/count} : count all the overtimeRegisters.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countOvertimeRegisters(OvertimeRegisterCriteria criteria) {
        LOG.debug("REST request to count OvertimeRegisters by criteria: {}", criteria);
        return ResponseEntity.ok().body(overtimeRegisterQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /overtime-registers/:id} : get the "id" overtimeRegister.
     *
     * @param id the id of the overtimeRegisterDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the overtimeRegisterDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<OvertimeRegisterDTO> getOvertimeRegister(@PathVariable("id") Long id) {
        LOG.debug("REST request to get OvertimeRegister : {}", id);
        Optional<OvertimeRegisterDTO> overtimeRegisterDTO = overtimeRegisterService.findOne(id);
        return ResponseUtil.wrapOrNotFound(overtimeRegisterDTO);
    }

    /**
     * {@code DELETE  /overtime-registers/:id} : delete the "id" overtimeRegister.
     *
     * @param id the id of the overtimeRegisterDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOvertimeRegister(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete OvertimeRegister : {}", id);
        overtimeRegisterService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
