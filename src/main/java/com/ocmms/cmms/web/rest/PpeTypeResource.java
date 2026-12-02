package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.PpeTypeRepository;
import com.ocmms.cmms.service.PpeTypeQueryService;
import com.ocmms.cmms.service.PpeTypeService;
import com.ocmms.cmms.service.criteria.PpeTypeCriteria;
import com.ocmms.cmms.service.dto.PpeTypeDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.PpeType}.
 */
@RestController
@RequestMapping("/api/ppe-types")
public class PpeTypeResource {

    private static final Logger LOG = LoggerFactory.getLogger(PpeTypeResource.class);

    private static final String ENTITY_NAME = "ppeType";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final PpeTypeService ppeTypeService;

    private final PpeTypeRepository ppeTypeRepository;

    private final PpeTypeQueryService ppeTypeQueryService;

    public PpeTypeResource(PpeTypeService ppeTypeService, PpeTypeRepository ppeTypeRepository, PpeTypeQueryService ppeTypeQueryService) {
        this.ppeTypeService = ppeTypeService;
        this.ppeTypeRepository = ppeTypeRepository;
        this.ppeTypeQueryService = ppeTypeQueryService;
    }

    /**
     * {@code POST  /ppe-types} : Create a new ppeType.
     *
     * @param ppeTypeDTO the ppeTypeDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new ppeTypeDTO, or with status {@code 400 (Bad Request)} if the ppeType already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<PpeTypeDTO> createPpeType(@Valid @RequestBody PpeTypeDTO ppeTypeDTO) throws URISyntaxException {
        LOG.debug("REST request to save PpeType : {}", ppeTypeDTO);
        if (ppeTypeDTO.getId() != null) {
            throw new BadRequestAlertException("A new ppeType cannot already have an ID", ENTITY_NAME, "idexists");
        }
        ppeTypeDTO = ppeTypeService.save(ppeTypeDTO);
        return ResponseEntity.created(new URI("/api/ppe-types/" + ppeTypeDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, ppeTypeDTO.getId().toString()))
            .body(ppeTypeDTO);
    }

    /**
     * {@code PUT  /ppe-types/:id} : Updates an existing ppeType.
     *
     * @param id the id of the ppeTypeDTO to save.
     * @param ppeTypeDTO the ppeTypeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated ppeTypeDTO,
     * or with status {@code 400 (Bad Request)} if the ppeTypeDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the ppeTypeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<PpeTypeDTO> updatePpeType(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody PpeTypeDTO ppeTypeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update PpeType : {}, {}", id, ppeTypeDTO);
        if (ppeTypeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, ppeTypeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!ppeTypeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        ppeTypeDTO = ppeTypeService.update(ppeTypeDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, ppeTypeDTO.getId().toString()))
            .body(ppeTypeDTO);
    }

    /**
     * {@code PATCH  /ppe-types/:id} : Partial updates given fields of an existing ppeType, field will ignore if it is null
     *
     * @param id the id of the ppeTypeDTO to save.
     * @param ppeTypeDTO the ppeTypeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated ppeTypeDTO,
     * or with status {@code 400 (Bad Request)} if the ppeTypeDTO is not valid,
     * or with status {@code 404 (Not Found)} if the ppeTypeDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the ppeTypeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<PpeTypeDTO> partialUpdatePpeType(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody PpeTypeDTO ppeTypeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update PpeType : {}, {}", id, ppeTypeDTO);
        if (ppeTypeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, ppeTypeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!ppeTypeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<PpeTypeDTO> result = ppeTypeService.partialUpdate(ppeTypeDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, ppeTypeDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /ppe-types} : get all the Ppe Types.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Ppe Types in body.
     */
    @GetMapping("")
    public ResponseEntity<List<PpeTypeDTO>> getAllPpeTypes(
        PpeTypeCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get PpeTypes by criteria: {}", criteria);

        Page<PpeTypeDTO> page = ppeTypeQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /ppe-types/count} : count all the ppeTypes.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countPpeTypes(PpeTypeCriteria criteria) {
        LOG.debug("REST request to count PpeTypes by criteria: {}", criteria);
        return ResponseEntity.ok().body(ppeTypeQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /ppe-types/:id} : get the "id" ppeType.
     *
     * @param id the id of the ppeTypeDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the ppeTypeDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<PpeTypeDTO> getPpeType(@PathVariable("id") Long id) {
        LOG.debug("REST request to get PpeType : {}", id);
        Optional<PpeTypeDTO> ppeTypeDTO = ppeTypeService.findOne(id);
        return ResponseUtil.wrapOrNotFound(ppeTypeDTO);
    }

    /**
     * {@code DELETE  /ppe-types/:id} : delete the "id" ppeType.
     *
     * @param id the id of the ppeTypeDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePpeType(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete PpeType : {}", id);
        ppeTypeService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
