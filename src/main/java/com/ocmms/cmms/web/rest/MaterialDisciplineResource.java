package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.MaterialDisciplineRepository;
import com.ocmms.cmms.service.MaterialDisciplineQueryService;
import com.ocmms.cmms.service.MaterialDisciplineService;
import com.ocmms.cmms.service.criteria.MaterialDisciplineCriteria;
import com.ocmms.cmms.service.dto.MaterialDisciplineDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.MaterialDiscipline}.
 */
@RestController
@RequestMapping("/api/material-disciplines")
public class MaterialDisciplineResource {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialDisciplineResource.class);

    private static final String ENTITY_NAME = "materialDiscipline";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final MaterialDisciplineService materialDisciplineService;

    private final MaterialDisciplineRepository materialDisciplineRepository;

    private final MaterialDisciplineQueryService materialDisciplineQueryService;

    public MaterialDisciplineResource(
        MaterialDisciplineService materialDisciplineService,
        MaterialDisciplineRepository materialDisciplineRepository,
        MaterialDisciplineQueryService materialDisciplineQueryService
    ) {
        this.materialDisciplineService = materialDisciplineService;
        this.materialDisciplineRepository = materialDisciplineRepository;
        this.materialDisciplineQueryService = materialDisciplineQueryService;
    }

    /**
     * {@code POST  /material-disciplines} : Create a new materialDiscipline.
     *
     * @param materialDisciplineDTO the materialDisciplineDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new materialDisciplineDTO, or with status {@code 400 (Bad Request)} if the materialDiscipline already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MaterialDisciplineDTO> createMaterialDiscipline(@RequestBody MaterialDisciplineDTO materialDisciplineDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save MaterialDiscipline : {}", materialDisciplineDTO);
        if (materialDisciplineDTO.getId() != null) {
            throw new BadRequestAlertException("A new materialDiscipline cannot already have an ID", ENTITY_NAME, "idexists");
        }
        materialDisciplineDTO = materialDisciplineService.save(materialDisciplineDTO);
        return ResponseEntity.created(new URI("/api/material-disciplines/" + materialDisciplineDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, materialDisciplineDTO.getId().toString()))
            .body(materialDisciplineDTO);
    }

    /**
     * {@code PUT  /material-disciplines/:id} : Updates an existing materialDiscipline.
     *
     * @param id the id of the materialDisciplineDTO to save.
     * @param materialDisciplineDTO the materialDisciplineDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated materialDisciplineDTO,
     * or with status {@code 400 (Bad Request)} if the materialDisciplineDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the materialDisciplineDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MaterialDisciplineDTO> updateMaterialDiscipline(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody MaterialDisciplineDTO materialDisciplineDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update MaterialDiscipline : {}, {}", id, materialDisciplineDTO);
        if (materialDisciplineDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, materialDisciplineDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!materialDisciplineRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        materialDisciplineDTO = materialDisciplineService.update(materialDisciplineDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, materialDisciplineDTO.getId().toString()))
            .body(materialDisciplineDTO);
    }

    /**
     * {@code PATCH  /material-disciplines/:id} : Partial updates given fields of an existing materialDiscipline, field will ignore if it is null
     *
     * @param id the id of the materialDisciplineDTO to save.
     * @param materialDisciplineDTO the materialDisciplineDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated materialDisciplineDTO,
     * or with status {@code 400 (Bad Request)} if the materialDisciplineDTO is not valid,
     * or with status {@code 404 (Not Found)} if the materialDisciplineDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the materialDisciplineDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MaterialDisciplineDTO> partialUpdateMaterialDiscipline(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody MaterialDisciplineDTO materialDisciplineDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update MaterialDiscipline : {}, {}", id, materialDisciplineDTO);
        if (materialDisciplineDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, materialDisciplineDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!materialDisciplineRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MaterialDisciplineDTO> result = materialDisciplineService.partialUpdate(materialDisciplineDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, materialDisciplineDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /material-disciplines} : get all the Material Disciplines.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Material Disciplines in body.
     */
    @GetMapping("")
    public ResponseEntity<List<MaterialDisciplineDTO>> getAllMaterialDisciplines(
        MaterialDisciplineCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get MaterialDisciplines by criteria: {}", criteria);

        Page<MaterialDisciplineDTO> page = materialDisciplineQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /material-disciplines/count} : count all the materialDisciplines.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countMaterialDisciplines(MaterialDisciplineCriteria criteria) {
        LOG.debug("REST request to count MaterialDisciplines by criteria: {}", criteria);
        return ResponseEntity.ok().body(materialDisciplineQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /material-disciplines/:id} : get the "id" materialDiscipline.
     *
     * @param id the id of the materialDisciplineDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the materialDisciplineDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MaterialDisciplineDTO> getMaterialDiscipline(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MaterialDiscipline : {}", id);
        Optional<MaterialDisciplineDTO> materialDisciplineDTO = materialDisciplineService.findOne(id);
        return ResponseUtil.wrapOrNotFound(materialDisciplineDTO);
    }

    /**
     * {@code DELETE  /material-disciplines/:id} : delete the "id" materialDiscipline.
     *
     * @param id the id of the materialDisciplineDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMaterialDiscipline(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MaterialDiscipline : {}", id);
        materialDisciplineService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
