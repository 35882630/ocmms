package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.ArtemisConfigurationRepository;
import com.ocmms.cmms.service.ArtemisConfigurationQueryService;
import com.ocmms.cmms.service.ArtemisConfigurationService;
import com.ocmms.cmms.service.criteria.ArtemisConfigurationCriteria;
import com.ocmms.cmms.service.dto.ArtemisConfigurationDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.ArtemisConfiguration}.
 */
@RestController
@RequestMapping("/api/artemis-configurations")
public class ArtemisConfigurationResource {

    private static final Logger LOG = LoggerFactory.getLogger(ArtemisConfigurationResource.class);

    private static final String ENTITY_NAME = "artemisConfiguration";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final ArtemisConfigurationService artemisConfigurationService;

    private final ArtemisConfigurationRepository artemisConfigurationRepository;

    private final ArtemisConfigurationQueryService artemisConfigurationQueryService;

    public ArtemisConfigurationResource(
        ArtemisConfigurationService artemisConfigurationService,
        ArtemisConfigurationRepository artemisConfigurationRepository,
        ArtemisConfigurationQueryService artemisConfigurationQueryService
    ) {
        this.artemisConfigurationService = artemisConfigurationService;
        this.artemisConfigurationRepository = artemisConfigurationRepository;
        this.artemisConfigurationQueryService = artemisConfigurationQueryService;
    }

    /**
     * {@code POST  /artemis-configurations} : Create a new artemisConfiguration.
     *
     * @param artemisConfigurationDTO the artemisConfigurationDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new artemisConfigurationDTO, or with status {@code 400 (Bad Request)} if the artemisConfiguration already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ArtemisConfigurationDTO> createArtemisConfiguration(@RequestBody ArtemisConfigurationDTO artemisConfigurationDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save ArtemisConfiguration : {}", artemisConfigurationDTO);
        if (artemisConfigurationDTO.getId() != null) {
            throw new BadRequestAlertException("A new artemisConfiguration cannot already have an ID", ENTITY_NAME, "idexists");
        }
        artemisConfigurationDTO = artemisConfigurationService.save(artemisConfigurationDTO);
        return ResponseEntity.created(new URI("/api/artemis-configurations/" + artemisConfigurationDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, artemisConfigurationDTO.getId().toString()))
            .body(artemisConfigurationDTO);
    }

    /**
     * {@code PUT  /artemis-configurations/:id} : Updates an existing artemisConfiguration.
     *
     * @param id the id of the artemisConfigurationDTO to save.
     * @param artemisConfigurationDTO the artemisConfigurationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated artemisConfigurationDTO,
     * or with status {@code 400 (Bad Request)} if the artemisConfigurationDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the artemisConfigurationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ArtemisConfigurationDTO> updateArtemisConfiguration(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ArtemisConfigurationDTO artemisConfigurationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ArtemisConfiguration : {}, {}", id, artemisConfigurationDTO);
        if (artemisConfigurationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, artemisConfigurationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!artemisConfigurationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        artemisConfigurationDTO = artemisConfigurationService.update(artemisConfigurationDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, artemisConfigurationDTO.getId().toString()))
            .body(artemisConfigurationDTO);
    }

    /**
     * {@code PATCH  /artemis-configurations/:id} : Partial updates given fields of an existing artemisConfiguration, field will ignore if it is null
     *
     * @param id the id of the artemisConfigurationDTO to save.
     * @param artemisConfigurationDTO the artemisConfigurationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated artemisConfigurationDTO,
     * or with status {@code 400 (Bad Request)} if the artemisConfigurationDTO is not valid,
     * or with status {@code 404 (Not Found)} if the artemisConfigurationDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the artemisConfigurationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ArtemisConfigurationDTO> partialUpdateArtemisConfiguration(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ArtemisConfigurationDTO artemisConfigurationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ArtemisConfiguration : {}, {}", id, artemisConfigurationDTO);
        if (artemisConfigurationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, artemisConfigurationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!artemisConfigurationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ArtemisConfigurationDTO> result = artemisConfigurationService.partialUpdate(artemisConfigurationDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, artemisConfigurationDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /artemis-configurations} : get all the Artemis Configurations.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Artemis Configurations in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ArtemisConfigurationDTO>> getAllArtemisConfigurations(
        ArtemisConfigurationCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get ArtemisConfigurations by criteria: {}", criteria);

        Page<ArtemisConfigurationDTO> page = artemisConfigurationQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /artemis-configurations/count} : count all the artemisConfigurations.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countArtemisConfigurations(ArtemisConfigurationCriteria criteria) {
        LOG.debug("REST request to count ArtemisConfigurations by criteria: {}", criteria);
        return ResponseEntity.ok().body(artemisConfigurationQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /artemis-configurations/:id} : get the "id" artemisConfiguration.
     *
     * @param id the id of the artemisConfigurationDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the artemisConfigurationDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ArtemisConfigurationDTO> getArtemisConfiguration(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ArtemisConfiguration : {}", id);
        Optional<ArtemisConfigurationDTO> artemisConfigurationDTO = artemisConfigurationService.findOne(id);
        return ResponseUtil.wrapOrNotFound(artemisConfigurationDTO);
    }

    /**
     * {@code DELETE  /artemis-configurations/:id} : delete the "id" artemisConfiguration.
     *
     * @param id the id of the artemisConfigurationDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteArtemisConfiguration(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ArtemisConfiguration : {}", id);
        artemisConfigurationService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
