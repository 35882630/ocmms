package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.EquipmentTypeRepository;
import com.ocmms.cmms.service.EquipmentTypeQueryService;
import com.ocmms.cmms.service.EquipmentTypeService;
import com.ocmms.cmms.service.criteria.EquipmentTypeCriteria;
import com.ocmms.cmms.service.dto.EquipmentTypeDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.EquipmentType}.
 */
@RestController
@RequestMapping("/api/equipment-types")
public class EquipmentTypeResource {

    private static final Logger LOG = LoggerFactory.getLogger(EquipmentTypeResource.class);

    private static final String ENTITY_NAME = "equipmentType";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final EquipmentTypeService equipmentTypeService;

    private final EquipmentTypeRepository equipmentTypeRepository;

    private final EquipmentTypeQueryService equipmentTypeQueryService;

    public EquipmentTypeResource(
        EquipmentTypeService equipmentTypeService,
        EquipmentTypeRepository equipmentTypeRepository,
        EquipmentTypeQueryService equipmentTypeQueryService
    ) {
        this.equipmentTypeService = equipmentTypeService;
        this.equipmentTypeRepository = equipmentTypeRepository;
        this.equipmentTypeQueryService = equipmentTypeQueryService;
    }

    /**
     * {@code POST  /equipment-types} : Create a new equipmentType.
     *
     * @param equipmentTypeDTO the equipmentTypeDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new equipmentTypeDTO, or with status {@code 400 (Bad Request)} if the equipmentType already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<EquipmentTypeDTO> createEquipmentType(@RequestBody EquipmentTypeDTO equipmentTypeDTO) throws URISyntaxException {
        LOG.debug("REST request to save EquipmentType : {}", equipmentTypeDTO);
        if (equipmentTypeDTO.getId() != null) {
            throw new BadRequestAlertException("A new equipmentType cannot already have an ID", ENTITY_NAME, "idexists");
        }
        equipmentTypeDTO = equipmentTypeService.save(equipmentTypeDTO);
        return ResponseEntity.created(new URI("/api/equipment-types/" + equipmentTypeDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, equipmentTypeDTO.getId().toString()))
            .body(equipmentTypeDTO);
    }

    /**
     * {@code PUT  /equipment-types/:id} : Updates an existing equipmentType.
     *
     * @param id the id of the equipmentTypeDTO to save.
     * @param equipmentTypeDTO the equipmentTypeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated equipmentTypeDTO,
     * or with status {@code 400 (Bad Request)} if the equipmentTypeDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the equipmentTypeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<EquipmentTypeDTO> updateEquipmentType(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EquipmentTypeDTO equipmentTypeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update EquipmentType : {}, {}", id, equipmentTypeDTO);
        if (equipmentTypeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, equipmentTypeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!equipmentTypeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        equipmentTypeDTO = equipmentTypeService.update(equipmentTypeDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, equipmentTypeDTO.getId().toString()))
            .body(equipmentTypeDTO);
    }

    /**
     * {@code PATCH  /equipment-types/:id} : Partial updates given fields of an existing equipmentType, field will ignore if it is null
     *
     * @param id the id of the equipmentTypeDTO to save.
     * @param equipmentTypeDTO the equipmentTypeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated equipmentTypeDTO,
     * or with status {@code 400 (Bad Request)} if the equipmentTypeDTO is not valid,
     * or with status {@code 404 (Not Found)} if the equipmentTypeDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the equipmentTypeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<EquipmentTypeDTO> partialUpdateEquipmentType(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EquipmentTypeDTO equipmentTypeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update EquipmentType : {}, {}", id, equipmentTypeDTO);
        if (equipmentTypeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, equipmentTypeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!equipmentTypeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<EquipmentTypeDTO> result = equipmentTypeService.partialUpdate(equipmentTypeDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, equipmentTypeDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /equipment-types} : get all the Equipment Types.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Equipment Types in body.
     */
    @GetMapping("")
    public ResponseEntity<List<EquipmentTypeDTO>> getAllEquipmentTypes(
        EquipmentTypeCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get EquipmentTypes by criteria: {}", criteria);

        Page<EquipmentTypeDTO> page = equipmentTypeQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /equipment-types/count} : count all the equipmentTypes.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countEquipmentTypes(EquipmentTypeCriteria criteria) {
        LOG.debug("REST request to count EquipmentTypes by criteria: {}", criteria);
        return ResponseEntity.ok().body(equipmentTypeQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /equipment-types/:id} : get the "id" equipmentType.
     *
     * @param id the id of the equipmentTypeDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the equipmentTypeDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<EquipmentTypeDTO> getEquipmentType(@PathVariable("id") Long id) {
        LOG.debug("REST request to get EquipmentType : {}", id);
        Optional<EquipmentTypeDTO> equipmentTypeDTO = equipmentTypeService.findOne(id);
        return ResponseUtil.wrapOrNotFound(equipmentTypeDTO);
    }

    /**
     * {@code DELETE  /equipment-types/:id} : delete the "id" equipmentType.
     *
     * @param id the id of the equipmentTypeDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEquipmentType(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete EquipmentType : {}", id);
        equipmentTypeService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
