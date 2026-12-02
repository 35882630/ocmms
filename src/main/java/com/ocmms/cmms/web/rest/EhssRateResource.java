package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.EhssRateRepository;
import com.ocmms.cmms.service.EhssRateQueryService;
import com.ocmms.cmms.service.EhssRateService;
import com.ocmms.cmms.service.criteria.EhssRateCriteria;
import com.ocmms.cmms.service.dto.EhssRateDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.EhssRate}.
 */
@RestController
@RequestMapping("/api/ehss-rates")
public class EhssRateResource {

    private static final Logger LOG = LoggerFactory.getLogger(EhssRateResource.class);

    private static final String ENTITY_NAME = "ehssRate";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final EhssRateService ehssRateService;

    private final EhssRateRepository ehssRateRepository;

    private final EhssRateQueryService ehssRateQueryService;

    public EhssRateResource(
        EhssRateService ehssRateService,
        EhssRateRepository ehssRateRepository,
        EhssRateQueryService ehssRateQueryService
    ) {
        this.ehssRateService = ehssRateService;
        this.ehssRateRepository = ehssRateRepository;
        this.ehssRateQueryService = ehssRateQueryService;
    }

    /**
     * {@code POST  /ehss-rates} : Create a new ehssRate.
     *
     * @param ehssRateDTO the ehssRateDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new ehssRateDTO, or with status {@code 400 (Bad Request)} if the ehssRate already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<EhssRateDTO> createEhssRate(@RequestBody EhssRateDTO ehssRateDTO) throws URISyntaxException {
        LOG.debug("REST request to save EhssRate : {}", ehssRateDTO);
        if (ehssRateDTO.getId() != null) {
            throw new BadRequestAlertException("A new ehssRate cannot already have an ID", ENTITY_NAME, "idexists");
        }
        ehssRateDTO = ehssRateService.save(ehssRateDTO);
        return ResponseEntity.created(new URI("/api/ehss-rates/" + ehssRateDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, ehssRateDTO.getId().toString()))
            .body(ehssRateDTO);
    }

    /**
     * {@code PUT  /ehss-rates/:id} : Updates an existing ehssRate.
     *
     * @param id the id of the ehssRateDTO to save.
     * @param ehssRateDTO the ehssRateDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated ehssRateDTO,
     * or with status {@code 400 (Bad Request)} if the ehssRateDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the ehssRateDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<EhssRateDTO> updateEhssRate(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EhssRateDTO ehssRateDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update EhssRate : {}, {}", id, ehssRateDTO);
        if (ehssRateDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, ehssRateDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!ehssRateRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        ehssRateDTO = ehssRateService.update(ehssRateDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, ehssRateDTO.getId().toString()))
            .body(ehssRateDTO);
    }

    /**
     * {@code PATCH  /ehss-rates/:id} : Partial updates given fields of an existing ehssRate, field will ignore if it is null
     *
     * @param id the id of the ehssRateDTO to save.
     * @param ehssRateDTO the ehssRateDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated ehssRateDTO,
     * or with status {@code 400 (Bad Request)} if the ehssRateDTO is not valid,
     * or with status {@code 404 (Not Found)} if the ehssRateDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the ehssRateDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<EhssRateDTO> partialUpdateEhssRate(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EhssRateDTO ehssRateDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update EhssRate : {}, {}", id, ehssRateDTO);
        if (ehssRateDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, ehssRateDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!ehssRateRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<EhssRateDTO> result = ehssRateService.partialUpdate(ehssRateDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, ehssRateDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /ehss-rates} : get all the Ehss Rates.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Ehss Rates in body.
     */
    @GetMapping("")
    public ResponseEntity<List<EhssRateDTO>> getAllEhssRates(
        EhssRateCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get EhssRates by criteria: {}", criteria);

        Page<EhssRateDTO> page = ehssRateQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /ehss-rates/count} : count all the ehssRates.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countEhssRates(EhssRateCriteria criteria) {
        LOG.debug("REST request to count EhssRates by criteria: {}", criteria);
        return ResponseEntity.ok().body(ehssRateQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /ehss-rates/:id} : get the "id" ehssRate.
     *
     * @param id the id of the ehssRateDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the ehssRateDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<EhssRateDTO> getEhssRate(@PathVariable("id") Long id) {
        LOG.debug("REST request to get EhssRate : {}", id);
        Optional<EhssRateDTO> ehssRateDTO = ehssRateService.findOne(id);
        return ResponseUtil.wrapOrNotFound(ehssRateDTO);
    }

    /**
     * {@code DELETE  /ehss-rates/:id} : delete the "id" ehssRate.
     *
     * @param id the id of the ehssRateDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEhssRate(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete EhssRate : {}", id);
        ehssRateService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
