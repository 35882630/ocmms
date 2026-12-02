package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.InstockTypeRepository;
import com.ocmms.cmms.service.InstockTypeQueryService;
import com.ocmms.cmms.service.InstockTypeService;
import com.ocmms.cmms.service.criteria.InstockTypeCriteria;
import com.ocmms.cmms.service.dto.InstockTypeDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.InstockType}.
 */
@RestController
@RequestMapping("/api/instock-types")
public class InstockTypeResource {

    private static final Logger LOG = LoggerFactory.getLogger(InstockTypeResource.class);

    private static final String ENTITY_NAME = "instockType";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final InstockTypeService instockTypeService;

    private final InstockTypeRepository instockTypeRepository;

    private final InstockTypeQueryService instockTypeQueryService;

    public InstockTypeResource(
        InstockTypeService instockTypeService,
        InstockTypeRepository instockTypeRepository,
        InstockTypeQueryService instockTypeQueryService
    ) {
        this.instockTypeService = instockTypeService;
        this.instockTypeRepository = instockTypeRepository;
        this.instockTypeQueryService = instockTypeQueryService;
    }

    /**
     * {@code POST  /instock-types} : Create a new instockType.
     *
     * @param instockTypeDTO the instockTypeDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new instockTypeDTO, or with status {@code 400 (Bad Request)} if the instockType already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<InstockTypeDTO> createInstockType(@RequestBody InstockTypeDTO instockTypeDTO) throws URISyntaxException {
        LOG.debug("REST request to save InstockType : {}", instockTypeDTO);
        if (instockTypeDTO.getId() != null) {
            throw new BadRequestAlertException("A new instockType cannot already have an ID", ENTITY_NAME, "idexists");
        }
        instockTypeDTO = instockTypeService.save(instockTypeDTO);
        return ResponseEntity.created(new URI("/api/instock-types/" + instockTypeDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, instockTypeDTO.getId().toString()))
            .body(instockTypeDTO);
    }

    /**
     * {@code PUT  /instock-types/:id} : Updates an existing instockType.
     *
     * @param id the id of the instockTypeDTO to save.
     * @param instockTypeDTO the instockTypeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated instockTypeDTO,
     * or with status {@code 400 (Bad Request)} if the instockTypeDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the instockTypeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<InstockTypeDTO> updateInstockType(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody InstockTypeDTO instockTypeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update InstockType : {}, {}", id, instockTypeDTO);
        if (instockTypeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, instockTypeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!instockTypeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        instockTypeDTO = instockTypeService.update(instockTypeDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, instockTypeDTO.getId().toString()))
            .body(instockTypeDTO);
    }

    /**
     * {@code PATCH  /instock-types/:id} : Partial updates given fields of an existing instockType, field will ignore if it is null
     *
     * @param id the id of the instockTypeDTO to save.
     * @param instockTypeDTO the instockTypeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated instockTypeDTO,
     * or with status {@code 400 (Bad Request)} if the instockTypeDTO is not valid,
     * or with status {@code 404 (Not Found)} if the instockTypeDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the instockTypeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<InstockTypeDTO> partialUpdateInstockType(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody InstockTypeDTO instockTypeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update InstockType : {}, {}", id, instockTypeDTO);
        if (instockTypeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, instockTypeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!instockTypeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<InstockTypeDTO> result = instockTypeService.partialUpdate(instockTypeDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, instockTypeDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /instock-types} : get all the Instock Types.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Instock Types in body.
     */
    @GetMapping("")
    public ResponseEntity<List<InstockTypeDTO>> getAllInstockTypes(
        InstockTypeCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get InstockTypes by criteria: {}", criteria);

        Page<InstockTypeDTO> page = instockTypeQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /instock-types/count} : count all the instockTypes.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countInstockTypes(InstockTypeCriteria criteria) {
        LOG.debug("REST request to count InstockTypes by criteria: {}", criteria);
        return ResponseEntity.ok().body(instockTypeQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /instock-types/:id} : get the "id" instockType.
     *
     * @param id the id of the instockTypeDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the instockTypeDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<InstockTypeDTO> getInstockType(@PathVariable("id") Long id) {
        LOG.debug("REST request to get InstockType : {}", id);
        Optional<InstockTypeDTO> instockTypeDTO = instockTypeService.findOne(id);
        return ResponseUtil.wrapOrNotFound(instockTypeDTO);
    }

    /**
     * {@code DELETE  /instock-types/:id} : delete the "id" instockType.
     *
     * @param id the id of the instockTypeDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInstockType(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete InstockType : {}", id);
        instockTypeService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
