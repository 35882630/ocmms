package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.OtTagConfigurationRepository;
import com.ocmms.cmms.service.OtTagConfigurationQueryService;
import com.ocmms.cmms.service.OtTagConfigurationService;
import com.ocmms.cmms.service.criteria.OtTagConfigurationCriteria;
import com.ocmms.cmms.service.dto.OtTagConfigurationDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.OtTagConfiguration}.
 */
@RestController
@RequestMapping("/api/ot-tag-configurations")
public class OtTagConfigurationResource {

    private static final Logger LOG = LoggerFactory.getLogger(OtTagConfigurationResource.class);

    private static final String ENTITY_NAME = "otTagConfiguration";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final OtTagConfigurationService otTagConfigurationService;

    private final OtTagConfigurationRepository otTagConfigurationRepository;

    private final OtTagConfigurationQueryService otTagConfigurationQueryService;

    public OtTagConfigurationResource(
        OtTagConfigurationService otTagConfigurationService,
        OtTagConfigurationRepository otTagConfigurationRepository,
        OtTagConfigurationQueryService otTagConfigurationQueryService
    ) {
        this.otTagConfigurationService = otTagConfigurationService;
        this.otTagConfigurationRepository = otTagConfigurationRepository;
        this.otTagConfigurationQueryService = otTagConfigurationQueryService;
    }

    /**
     * {@code POST  /ot-tag-configurations} : Create a new otTagConfiguration.
     *
     * @param otTagConfigurationDTO the otTagConfigurationDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new otTagConfigurationDTO, or with status {@code 400 (Bad Request)} if the otTagConfiguration already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<OtTagConfigurationDTO> createOtTagConfiguration(@RequestBody OtTagConfigurationDTO otTagConfigurationDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save OtTagConfiguration : {}", otTagConfigurationDTO);
        if (otTagConfigurationDTO.getId() != null) {
            throw new BadRequestAlertException("A new otTagConfiguration cannot already have an ID", ENTITY_NAME, "idexists");
        }
        otTagConfigurationDTO = otTagConfigurationService.save(otTagConfigurationDTO);
        return ResponseEntity.created(new URI("/api/ot-tag-configurations/" + otTagConfigurationDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, otTagConfigurationDTO.getId().toString()))
            .body(otTagConfigurationDTO);
    }

    /**
     * {@code PUT  /ot-tag-configurations/:id} : Updates an existing otTagConfiguration.
     *
     * @param id the id of the otTagConfigurationDTO to save.
     * @param otTagConfigurationDTO the otTagConfigurationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated otTagConfigurationDTO,
     * or with status {@code 400 (Bad Request)} if the otTagConfigurationDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the otTagConfigurationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<OtTagConfigurationDTO> updateOtTagConfiguration(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody OtTagConfigurationDTO otTagConfigurationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update OtTagConfiguration : {}, {}", id, otTagConfigurationDTO);
        if (otTagConfigurationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, otTagConfigurationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!otTagConfigurationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        otTagConfigurationDTO = otTagConfigurationService.update(otTagConfigurationDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, otTagConfigurationDTO.getId().toString()))
            .body(otTagConfigurationDTO);
    }

    /**
     * {@code PATCH  /ot-tag-configurations/:id} : Partial updates given fields of an existing otTagConfiguration, field will ignore if it is null
     *
     * @param id the id of the otTagConfigurationDTO to save.
     * @param otTagConfigurationDTO the otTagConfigurationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated otTagConfigurationDTO,
     * or with status {@code 400 (Bad Request)} if the otTagConfigurationDTO is not valid,
     * or with status {@code 404 (Not Found)} if the otTagConfigurationDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the otTagConfigurationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<OtTagConfigurationDTO> partialUpdateOtTagConfiguration(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody OtTagConfigurationDTO otTagConfigurationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update OtTagConfiguration : {}, {}", id, otTagConfigurationDTO);
        if (otTagConfigurationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, otTagConfigurationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!otTagConfigurationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<OtTagConfigurationDTO> result = otTagConfigurationService.partialUpdate(otTagConfigurationDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, otTagConfigurationDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /ot-tag-configurations} : get all the Ot Tag Configurations.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Ot Tag Configurations in body.
     */
    @GetMapping("")
    public ResponseEntity<List<OtTagConfigurationDTO>> getAllOtTagConfigurations(
        OtTagConfigurationCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get OtTagConfigurations by criteria: {}", criteria);

        Page<OtTagConfigurationDTO> page = otTagConfigurationQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /ot-tag-configurations/count} : count all the otTagConfigurations.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countOtTagConfigurations(OtTagConfigurationCriteria criteria) {
        LOG.debug("REST request to count OtTagConfigurations by criteria: {}", criteria);
        return ResponseEntity.ok().body(otTagConfigurationQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /ot-tag-configurations/:id} : get the "id" otTagConfiguration.
     *
     * @param id the id of the otTagConfigurationDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the otTagConfigurationDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<OtTagConfigurationDTO> getOtTagConfiguration(@PathVariable("id") Long id) {
        LOG.debug("REST request to get OtTagConfiguration : {}", id);
        Optional<OtTagConfigurationDTO> otTagConfigurationDTO = otTagConfigurationService.findOne(id);
        return ResponseUtil.wrapOrNotFound(otTagConfigurationDTO);
    }

    /**
     * {@code DELETE  /ot-tag-configurations/:id} : delete the "id" otTagConfiguration.
     *
     * @param id the id of the otTagConfigurationDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOtTagConfiguration(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete OtTagConfiguration : {}", id);
        otTagConfigurationService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
