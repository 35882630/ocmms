package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.EhssCriticalTypeRepository;
import com.ocmms.cmms.service.EhssCriticalTypeQueryService;
import com.ocmms.cmms.service.EhssCriticalTypeService;
import com.ocmms.cmms.service.criteria.EhssCriticalTypeCriteria;
import com.ocmms.cmms.service.dto.EhssCriticalTypeDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.EhssCriticalType}.
 */
@RestController
@RequestMapping("/api/ehss-critical-types")
public class EhssCriticalTypeResource {

    private static final Logger LOG = LoggerFactory.getLogger(EhssCriticalTypeResource.class);

    private static final String ENTITY_NAME = "ehssCriticalType";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final EhssCriticalTypeService ehssCriticalTypeService;

    private final EhssCriticalTypeRepository ehssCriticalTypeRepository;

    private final EhssCriticalTypeQueryService ehssCriticalTypeQueryService;

    public EhssCriticalTypeResource(
        EhssCriticalTypeService ehssCriticalTypeService,
        EhssCriticalTypeRepository ehssCriticalTypeRepository,
        EhssCriticalTypeQueryService ehssCriticalTypeQueryService
    ) {
        this.ehssCriticalTypeService = ehssCriticalTypeService;
        this.ehssCriticalTypeRepository = ehssCriticalTypeRepository;
        this.ehssCriticalTypeQueryService = ehssCriticalTypeQueryService;
    }

    /**
     * {@code POST  /ehss-critical-types} : Create a new ehssCriticalType.
     *
     * @param ehssCriticalTypeDTO the ehssCriticalTypeDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new ehssCriticalTypeDTO, or with status {@code 400 (Bad Request)} if the ehssCriticalType already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<EhssCriticalTypeDTO> createEhssCriticalType(@RequestBody EhssCriticalTypeDTO ehssCriticalTypeDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save EhssCriticalType : {}", ehssCriticalTypeDTO);
        if (ehssCriticalTypeDTO.getId() != null) {
            throw new BadRequestAlertException("A new ehssCriticalType cannot already have an ID", ENTITY_NAME, "idexists");
        }
        ehssCriticalTypeDTO = ehssCriticalTypeService.save(ehssCriticalTypeDTO);
        return ResponseEntity.created(new URI("/api/ehss-critical-types/" + ehssCriticalTypeDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, ehssCriticalTypeDTO.getId().toString()))
            .body(ehssCriticalTypeDTO);
    }

    /**
     * {@code PUT  /ehss-critical-types/:id} : Updates an existing ehssCriticalType.
     *
     * @param id the id of the ehssCriticalTypeDTO to save.
     * @param ehssCriticalTypeDTO the ehssCriticalTypeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated ehssCriticalTypeDTO,
     * or with status {@code 400 (Bad Request)} if the ehssCriticalTypeDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the ehssCriticalTypeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<EhssCriticalTypeDTO> updateEhssCriticalType(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EhssCriticalTypeDTO ehssCriticalTypeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update EhssCriticalType : {}, {}", id, ehssCriticalTypeDTO);
        if (ehssCriticalTypeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, ehssCriticalTypeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!ehssCriticalTypeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        ehssCriticalTypeDTO = ehssCriticalTypeService.update(ehssCriticalTypeDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, ehssCriticalTypeDTO.getId().toString()))
            .body(ehssCriticalTypeDTO);
    }

    /**
     * {@code PATCH  /ehss-critical-types/:id} : Partial updates given fields of an existing ehssCriticalType, field will ignore if it is null
     *
     * @param id the id of the ehssCriticalTypeDTO to save.
     * @param ehssCriticalTypeDTO the ehssCriticalTypeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated ehssCriticalTypeDTO,
     * or with status {@code 400 (Bad Request)} if the ehssCriticalTypeDTO is not valid,
     * or with status {@code 404 (Not Found)} if the ehssCriticalTypeDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the ehssCriticalTypeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<EhssCriticalTypeDTO> partialUpdateEhssCriticalType(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EhssCriticalTypeDTO ehssCriticalTypeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update EhssCriticalType : {}, {}", id, ehssCriticalTypeDTO);
        if (ehssCriticalTypeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, ehssCriticalTypeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!ehssCriticalTypeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<EhssCriticalTypeDTO> result = ehssCriticalTypeService.partialUpdate(ehssCriticalTypeDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, ehssCriticalTypeDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /ehss-critical-types} : get all the Ehss Critical Types.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Ehss Critical Types in body.
     */
    @GetMapping("")
    public ResponseEntity<List<EhssCriticalTypeDTO>> getAllEhssCriticalTypes(
        EhssCriticalTypeCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get EhssCriticalTypes by criteria: {}", criteria);

        Page<EhssCriticalTypeDTO> page = ehssCriticalTypeQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /ehss-critical-types/count} : count all the ehssCriticalTypes.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countEhssCriticalTypes(EhssCriticalTypeCriteria criteria) {
        LOG.debug("REST request to count EhssCriticalTypes by criteria: {}", criteria);
        return ResponseEntity.ok().body(ehssCriticalTypeQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /ehss-critical-types/:id} : get the "id" ehssCriticalType.
     *
     * @param id the id of the ehssCriticalTypeDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the ehssCriticalTypeDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<EhssCriticalTypeDTO> getEhssCriticalType(@PathVariable("id") Long id) {
        LOG.debug("REST request to get EhssCriticalType : {}", id);
        Optional<EhssCriticalTypeDTO> ehssCriticalTypeDTO = ehssCriticalTypeService.findOne(id);
        return ResponseUtil.wrapOrNotFound(ehssCriticalTypeDTO);
    }

    /**
     * {@code DELETE  /ehss-critical-types/:id} : delete the "id" ehssCriticalType.
     *
     * @param id the id of the ehssCriticalTypeDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEhssCriticalType(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete EhssCriticalType : {}", id);
        ehssCriticalTypeService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
