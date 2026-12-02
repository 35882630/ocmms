package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.LotoLabelInformationRepository;
import com.ocmms.cmms.service.LotoLabelInformationQueryService;
import com.ocmms.cmms.service.LotoLabelInformationService;
import com.ocmms.cmms.service.criteria.LotoLabelInformationCriteria;
import com.ocmms.cmms.service.dto.LotoLabelInformationDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.LotoLabelInformation}.
 */
@RestController
@RequestMapping("/api/loto-label-informations")
public class LotoLabelInformationResource {

    private static final Logger LOG = LoggerFactory.getLogger(LotoLabelInformationResource.class);

    private static final String ENTITY_NAME = "lotoLabelInformation";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final LotoLabelInformationService lotoLabelInformationService;

    private final LotoLabelInformationRepository lotoLabelInformationRepository;

    private final LotoLabelInformationQueryService lotoLabelInformationQueryService;

    public LotoLabelInformationResource(
        LotoLabelInformationService lotoLabelInformationService,
        LotoLabelInformationRepository lotoLabelInformationRepository,
        LotoLabelInformationQueryService lotoLabelInformationQueryService
    ) {
        this.lotoLabelInformationService = lotoLabelInformationService;
        this.lotoLabelInformationRepository = lotoLabelInformationRepository;
        this.lotoLabelInformationQueryService = lotoLabelInformationQueryService;
    }

    /**
     * {@code POST  /loto-label-informations} : Create a new lotoLabelInformation.
     *
     * @param lotoLabelInformationDTO the lotoLabelInformationDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new lotoLabelInformationDTO, or with status {@code 400 (Bad Request)} if the lotoLabelInformation already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<LotoLabelInformationDTO> createLotoLabelInformation(@RequestBody LotoLabelInformationDTO lotoLabelInformationDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save LotoLabelInformation : {}", lotoLabelInformationDTO);
        if (lotoLabelInformationDTO.getId() != null) {
            throw new BadRequestAlertException("A new lotoLabelInformation cannot already have an ID", ENTITY_NAME, "idexists");
        }
        lotoLabelInformationDTO = lotoLabelInformationService.save(lotoLabelInformationDTO);
        return ResponseEntity.created(new URI("/api/loto-label-informations/" + lotoLabelInformationDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, lotoLabelInformationDTO.getId().toString()))
            .body(lotoLabelInformationDTO);
    }

    /**
     * {@code PUT  /loto-label-informations/:id} : Updates an existing lotoLabelInformation.
     *
     * @param id the id of the lotoLabelInformationDTO to save.
     * @param lotoLabelInformationDTO the lotoLabelInformationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated lotoLabelInformationDTO,
     * or with status {@code 400 (Bad Request)} if the lotoLabelInformationDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the lotoLabelInformationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<LotoLabelInformationDTO> updateLotoLabelInformation(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody LotoLabelInformationDTO lotoLabelInformationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update LotoLabelInformation : {}, {}", id, lotoLabelInformationDTO);
        if (lotoLabelInformationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, lotoLabelInformationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!lotoLabelInformationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        lotoLabelInformationDTO = lotoLabelInformationService.update(lotoLabelInformationDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, lotoLabelInformationDTO.getId().toString()))
            .body(lotoLabelInformationDTO);
    }

    /**
     * {@code PATCH  /loto-label-informations/:id} : Partial updates given fields of an existing lotoLabelInformation, field will ignore if it is null
     *
     * @param id the id of the lotoLabelInformationDTO to save.
     * @param lotoLabelInformationDTO the lotoLabelInformationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated lotoLabelInformationDTO,
     * or with status {@code 400 (Bad Request)} if the lotoLabelInformationDTO is not valid,
     * or with status {@code 404 (Not Found)} if the lotoLabelInformationDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the lotoLabelInformationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<LotoLabelInformationDTO> partialUpdateLotoLabelInformation(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody LotoLabelInformationDTO lotoLabelInformationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update LotoLabelInformation : {}, {}", id, lotoLabelInformationDTO);
        if (lotoLabelInformationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, lotoLabelInformationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!lotoLabelInformationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<LotoLabelInformationDTO> result = lotoLabelInformationService.partialUpdate(lotoLabelInformationDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, lotoLabelInformationDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /loto-label-informations} : get all the Loto Label Informations.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Loto Label Informations in body.
     */
    @GetMapping("")
    public ResponseEntity<List<LotoLabelInformationDTO>> getAllLotoLabelInformations(
        LotoLabelInformationCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get LotoLabelInformations by criteria: {}", criteria);

        Page<LotoLabelInformationDTO> page = lotoLabelInformationQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /loto-label-informations/count} : count all the lotoLabelInformations.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countLotoLabelInformations(LotoLabelInformationCriteria criteria) {
        LOG.debug("REST request to count LotoLabelInformations by criteria: {}", criteria);
        return ResponseEntity.ok().body(lotoLabelInformationQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /loto-label-informations/:id} : get the "id" lotoLabelInformation.
     *
     * @param id the id of the lotoLabelInformationDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the lotoLabelInformationDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<LotoLabelInformationDTO> getLotoLabelInformation(@PathVariable("id") Long id) {
        LOG.debug("REST request to get LotoLabelInformation : {}", id);
        Optional<LotoLabelInformationDTO> lotoLabelInformationDTO = lotoLabelInformationService.findOne(id);
        return ResponseUtil.wrapOrNotFound(lotoLabelInformationDTO);
    }

    /**
     * {@code DELETE  /loto-label-informations/:id} : delete the "id" lotoLabelInformation.
     *
     * @param id the id of the lotoLabelInformationDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLotoLabelInformation(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete LotoLabelInformation : {}", id);
        lotoLabelInformationService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
