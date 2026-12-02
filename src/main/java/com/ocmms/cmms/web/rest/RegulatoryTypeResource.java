package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.RegulatoryTypeRepository;
import com.ocmms.cmms.service.RegulatoryTypeQueryService;
import com.ocmms.cmms.service.RegulatoryTypeService;
import com.ocmms.cmms.service.criteria.RegulatoryTypeCriteria;
import com.ocmms.cmms.service.dto.RegulatoryTypeDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.RegulatoryType}.
 */
@RestController
@RequestMapping("/api/regulatory-types")
public class RegulatoryTypeResource {

    private static final Logger LOG = LoggerFactory.getLogger(RegulatoryTypeResource.class);

    private static final String ENTITY_NAME = "regulatoryType";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final RegulatoryTypeService regulatoryTypeService;

    private final RegulatoryTypeRepository regulatoryTypeRepository;

    private final RegulatoryTypeQueryService regulatoryTypeQueryService;

    public RegulatoryTypeResource(
        RegulatoryTypeService regulatoryTypeService,
        RegulatoryTypeRepository regulatoryTypeRepository,
        RegulatoryTypeQueryService regulatoryTypeQueryService
    ) {
        this.regulatoryTypeService = regulatoryTypeService;
        this.regulatoryTypeRepository = regulatoryTypeRepository;
        this.regulatoryTypeQueryService = regulatoryTypeQueryService;
    }

    /**
     * {@code POST  /regulatory-types} : Create a new regulatoryType.
     *
     * @param regulatoryTypeDTO the regulatoryTypeDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new regulatoryTypeDTO, or with status {@code 400 (Bad Request)} if the regulatoryType already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<RegulatoryTypeDTO> createRegulatoryType(@RequestBody RegulatoryTypeDTO regulatoryTypeDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save RegulatoryType : {}", regulatoryTypeDTO);
        if (regulatoryTypeDTO.getId() != null) {
            throw new BadRequestAlertException("A new regulatoryType cannot already have an ID", ENTITY_NAME, "idexists");
        }
        regulatoryTypeDTO = regulatoryTypeService.save(regulatoryTypeDTO);
        return ResponseEntity.created(new URI("/api/regulatory-types/" + regulatoryTypeDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, regulatoryTypeDTO.getId().toString()))
            .body(regulatoryTypeDTO);
    }

    /**
     * {@code PUT  /regulatory-types/:id} : Updates an existing regulatoryType.
     *
     * @param id the id of the regulatoryTypeDTO to save.
     * @param regulatoryTypeDTO the regulatoryTypeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated regulatoryTypeDTO,
     * or with status {@code 400 (Bad Request)} if the regulatoryTypeDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the regulatoryTypeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<RegulatoryTypeDTO> updateRegulatoryType(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody RegulatoryTypeDTO regulatoryTypeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update RegulatoryType : {}, {}", id, regulatoryTypeDTO);
        if (regulatoryTypeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, regulatoryTypeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!regulatoryTypeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        regulatoryTypeDTO = regulatoryTypeService.update(regulatoryTypeDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, regulatoryTypeDTO.getId().toString()))
            .body(regulatoryTypeDTO);
    }

    /**
     * {@code PATCH  /regulatory-types/:id} : Partial updates given fields of an existing regulatoryType, field will ignore if it is null
     *
     * @param id the id of the regulatoryTypeDTO to save.
     * @param regulatoryTypeDTO the regulatoryTypeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated regulatoryTypeDTO,
     * or with status {@code 400 (Bad Request)} if the regulatoryTypeDTO is not valid,
     * or with status {@code 404 (Not Found)} if the regulatoryTypeDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the regulatoryTypeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<RegulatoryTypeDTO> partialUpdateRegulatoryType(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody RegulatoryTypeDTO regulatoryTypeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update RegulatoryType : {}, {}", id, regulatoryTypeDTO);
        if (regulatoryTypeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, regulatoryTypeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!regulatoryTypeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<RegulatoryTypeDTO> result = regulatoryTypeService.partialUpdate(regulatoryTypeDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, regulatoryTypeDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /regulatory-types} : get all the Regulatory Types.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Regulatory Types in body.
     */
    @GetMapping("")
    public ResponseEntity<List<RegulatoryTypeDTO>> getAllRegulatoryTypes(
        RegulatoryTypeCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get RegulatoryTypes by criteria: {}", criteria);

        Page<RegulatoryTypeDTO> page = regulatoryTypeQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /regulatory-types/count} : count all the regulatoryTypes.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countRegulatoryTypes(RegulatoryTypeCriteria criteria) {
        LOG.debug("REST request to count RegulatoryTypes by criteria: {}", criteria);
        return ResponseEntity.ok().body(regulatoryTypeQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /regulatory-types/:id} : get the "id" regulatoryType.
     *
     * @param id the id of the regulatoryTypeDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the regulatoryTypeDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<RegulatoryTypeDTO> getRegulatoryType(@PathVariable("id") Long id) {
        LOG.debug("REST request to get RegulatoryType : {}", id);
        Optional<RegulatoryTypeDTO> regulatoryTypeDTO = regulatoryTypeService.findOne(id);
        return ResponseUtil.wrapOrNotFound(regulatoryTypeDTO);
    }

    /**
     * {@code DELETE  /regulatory-types/:id} : delete the "id" regulatoryType.
     *
     * @param id the id of the regulatoryTypeDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRegulatoryType(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete RegulatoryType : {}", id);
        regulatoryTypeService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
