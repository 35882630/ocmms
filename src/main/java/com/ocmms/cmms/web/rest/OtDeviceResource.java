package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.OtDeviceRepository;
import com.ocmms.cmms.service.OtDeviceQueryService;
import com.ocmms.cmms.service.OtDeviceService;
import com.ocmms.cmms.service.criteria.OtDeviceCriteria;
import com.ocmms.cmms.service.dto.OtDeviceDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.OtDevice}.
 */
@RestController
@RequestMapping("/api/ot-devices")
public class OtDeviceResource {

    private static final Logger LOG = LoggerFactory.getLogger(OtDeviceResource.class);

    private static final String ENTITY_NAME = "otDevice";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final OtDeviceService otDeviceService;

    private final OtDeviceRepository otDeviceRepository;

    private final OtDeviceQueryService otDeviceQueryService;

    public OtDeviceResource(
        OtDeviceService otDeviceService,
        OtDeviceRepository otDeviceRepository,
        OtDeviceQueryService otDeviceQueryService
    ) {
        this.otDeviceService = otDeviceService;
        this.otDeviceRepository = otDeviceRepository;
        this.otDeviceQueryService = otDeviceQueryService;
    }

    /**
     * {@code POST  /ot-devices} : Create a new otDevice.
     *
     * @param otDeviceDTO the otDeviceDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new otDeviceDTO, or with status {@code 400 (Bad Request)} if the otDevice already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<OtDeviceDTO> createOtDevice(@RequestBody OtDeviceDTO otDeviceDTO) throws URISyntaxException {
        LOG.debug("REST request to save OtDevice : {}", otDeviceDTO);
        if (otDeviceDTO.getId() != null) {
            throw new BadRequestAlertException("A new otDevice cannot already have an ID", ENTITY_NAME, "idexists");
        }
        otDeviceDTO = otDeviceService.save(otDeviceDTO);
        return ResponseEntity.created(new URI("/api/ot-devices/" + otDeviceDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, otDeviceDTO.getId().toString()))
            .body(otDeviceDTO);
    }

    /**
     * {@code PUT  /ot-devices/:id} : Updates an existing otDevice.
     *
     * @param id the id of the otDeviceDTO to save.
     * @param otDeviceDTO the otDeviceDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated otDeviceDTO,
     * or with status {@code 400 (Bad Request)} if the otDeviceDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the otDeviceDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<OtDeviceDTO> updateOtDevice(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody OtDeviceDTO otDeviceDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update OtDevice : {}, {}", id, otDeviceDTO);
        if (otDeviceDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, otDeviceDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!otDeviceRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        otDeviceDTO = otDeviceService.update(otDeviceDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, otDeviceDTO.getId().toString()))
            .body(otDeviceDTO);
    }

    /**
     * {@code PATCH  /ot-devices/:id} : Partial updates given fields of an existing otDevice, field will ignore if it is null
     *
     * @param id the id of the otDeviceDTO to save.
     * @param otDeviceDTO the otDeviceDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated otDeviceDTO,
     * or with status {@code 400 (Bad Request)} if the otDeviceDTO is not valid,
     * or with status {@code 404 (Not Found)} if the otDeviceDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the otDeviceDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<OtDeviceDTO> partialUpdateOtDevice(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody OtDeviceDTO otDeviceDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update OtDevice : {}, {}", id, otDeviceDTO);
        if (otDeviceDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, otDeviceDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!otDeviceRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<OtDeviceDTO> result = otDeviceService.partialUpdate(otDeviceDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, otDeviceDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /ot-devices} : get all the Ot Devices.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Ot Devices in body.
     */
    @GetMapping("")
    public ResponseEntity<List<OtDeviceDTO>> getAllOtDevices(
        OtDeviceCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get OtDevices by criteria: {}", criteria);

        Page<OtDeviceDTO> page = otDeviceQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /ot-devices/count} : count all the otDevices.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countOtDevices(OtDeviceCriteria criteria) {
        LOG.debug("REST request to count OtDevices by criteria: {}", criteria);
        return ResponseEntity.ok().body(otDeviceQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /ot-devices/:id} : get the "id" otDevice.
     *
     * @param id the id of the otDeviceDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the otDeviceDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<OtDeviceDTO> getOtDevice(@PathVariable("id") Long id) {
        LOG.debug("REST request to get OtDevice : {}", id);
        Optional<OtDeviceDTO> otDeviceDTO = otDeviceService.findOne(id);
        return ResponseUtil.wrapOrNotFound(otDeviceDTO);
    }

    /**
     * {@code DELETE  /ot-devices/:id} : delete the "id" otDevice.
     *
     * @param id the id of the otDeviceDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOtDevice(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete OtDevice : {}", id);
        otDeviceService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
