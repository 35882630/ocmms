package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.LotoGeneralInformationRepository;
import com.ocmms.cmms.service.LotoGeneralInformationQueryService;
import com.ocmms.cmms.service.LotoGeneralInformationService;
import com.ocmms.cmms.service.criteria.LotoGeneralInformationCriteria;
import com.ocmms.cmms.service.dto.LotoGeneralInformationDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.LotoGeneralInformation}.
 */
@RestController
@RequestMapping("/api/loto-general-informations")
public class LotoGeneralInformationResource {

    private static final Logger LOG = LoggerFactory.getLogger(LotoGeneralInformationResource.class);

    private static final String ENTITY_NAME = "lotoGeneralInformation";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final LotoGeneralInformationService lotoGeneralInformationService;

    private final LotoGeneralInformationRepository lotoGeneralInformationRepository;

    private final LotoGeneralInformationQueryService lotoGeneralInformationQueryService;

    public LotoGeneralInformationResource(
        LotoGeneralInformationService lotoGeneralInformationService,
        LotoGeneralInformationRepository lotoGeneralInformationRepository,
        LotoGeneralInformationQueryService lotoGeneralInformationQueryService
    ) {
        this.lotoGeneralInformationService = lotoGeneralInformationService;
        this.lotoGeneralInformationRepository = lotoGeneralInformationRepository;
        this.lotoGeneralInformationQueryService = lotoGeneralInformationQueryService;
    }

    /**
     * {@code POST  /loto-general-informations} : Create a new lotoGeneralInformation.
     *
     * @param lotoGeneralInformationDTO the lotoGeneralInformationDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new lotoGeneralInformationDTO, or with status {@code 400 (Bad Request)} if the lotoGeneralInformation already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<LotoGeneralInformationDTO> createLotoGeneralInformation(
        @RequestBody LotoGeneralInformationDTO lotoGeneralInformationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save LotoGeneralInformation : {}", lotoGeneralInformationDTO);
        if (lotoGeneralInformationDTO.getId() != null) {
            throw new BadRequestAlertException("A new lotoGeneralInformation cannot already have an ID", ENTITY_NAME, "idexists");
        }
        lotoGeneralInformationDTO = lotoGeneralInformationService.save(lotoGeneralInformationDTO);
        return ResponseEntity.created(new URI("/api/loto-general-informations/" + lotoGeneralInformationDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, lotoGeneralInformationDTO.getId().toString()))
            .body(lotoGeneralInformationDTO);
    }

    /**
     * {@code PUT  /loto-general-informations/:id} : Updates an existing lotoGeneralInformation.
     *
     * @param id the id of the lotoGeneralInformationDTO to save.
     * @param lotoGeneralInformationDTO the lotoGeneralInformationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated lotoGeneralInformationDTO,
     * or with status {@code 400 (Bad Request)} if the lotoGeneralInformationDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the lotoGeneralInformationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<LotoGeneralInformationDTO> updateLotoGeneralInformation(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody LotoGeneralInformationDTO lotoGeneralInformationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update LotoGeneralInformation : {}, {}", id, lotoGeneralInformationDTO);
        if (lotoGeneralInformationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, lotoGeneralInformationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!lotoGeneralInformationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        lotoGeneralInformationDTO = lotoGeneralInformationService.update(lotoGeneralInformationDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, lotoGeneralInformationDTO.getId().toString()))
            .body(lotoGeneralInformationDTO);
    }

    /**
     * {@code PATCH  /loto-general-informations/:id} : Partial updates given fields of an existing lotoGeneralInformation, field will ignore if it is null
     *
     * @param id the id of the lotoGeneralInformationDTO to save.
     * @param lotoGeneralInformationDTO the lotoGeneralInformationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated lotoGeneralInformationDTO,
     * or with status {@code 400 (Bad Request)} if the lotoGeneralInformationDTO is not valid,
     * or with status {@code 404 (Not Found)} if the lotoGeneralInformationDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the lotoGeneralInformationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<LotoGeneralInformationDTO> partialUpdateLotoGeneralInformation(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody LotoGeneralInformationDTO lotoGeneralInformationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update LotoGeneralInformation : {}, {}", id, lotoGeneralInformationDTO);
        if (lotoGeneralInformationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, lotoGeneralInformationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!lotoGeneralInformationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<LotoGeneralInformationDTO> result = lotoGeneralInformationService.partialUpdate(lotoGeneralInformationDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, lotoGeneralInformationDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /loto-general-informations} : get all the Loto General Informations.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Loto General Informations in body.
     */
    @GetMapping("")
    public ResponseEntity<List<LotoGeneralInformationDTO>> getAllLotoGeneralInformations(
        LotoGeneralInformationCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get LotoGeneralInformations by criteria: {}", criteria);

        Page<LotoGeneralInformationDTO> page = lotoGeneralInformationQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /loto-general-informations/count} : count all the lotoGeneralInformations.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countLotoGeneralInformations(LotoGeneralInformationCriteria criteria) {
        LOG.debug("REST request to count LotoGeneralInformations by criteria: {}", criteria);
        return ResponseEntity.ok().body(lotoGeneralInformationQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /loto-general-informations/:id} : get the "id" lotoGeneralInformation.
     *
     * @param id the id of the lotoGeneralInformationDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the lotoGeneralInformationDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<LotoGeneralInformationDTO> getLotoGeneralInformation(@PathVariable("id") Long id) {
        LOG.debug("REST request to get LotoGeneralInformation : {}", id);
        Optional<LotoGeneralInformationDTO> lotoGeneralInformationDTO = lotoGeneralInformationService.findOne(id);
        return ResponseUtil.wrapOrNotFound(lotoGeneralInformationDTO);
    }

    /**
     * {@code DELETE  /loto-general-informations/:id} : delete the "id" lotoGeneralInformation.
     *
     * @param id the id of the lotoGeneralInformationDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLotoGeneralInformation(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete LotoGeneralInformation : {}", id);
        lotoGeneralInformationService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
