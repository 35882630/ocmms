package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.FixedAssetRepository;
import com.ocmms.cmms.service.FixedAssetQueryService;
import com.ocmms.cmms.service.FixedAssetService;
import com.ocmms.cmms.service.criteria.FixedAssetCriteria;
import com.ocmms.cmms.service.dto.FixedAssetDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.FixedAsset}.
 */
@RestController
@RequestMapping("/api/fixed-assets")
public class FixedAssetResource {

    private static final Logger LOG = LoggerFactory.getLogger(FixedAssetResource.class);

    private static final String ENTITY_NAME = "fixedAsset";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final FixedAssetService fixedAssetService;

    private final FixedAssetRepository fixedAssetRepository;

    private final FixedAssetQueryService fixedAssetQueryService;

    public FixedAssetResource(
        FixedAssetService fixedAssetService,
        FixedAssetRepository fixedAssetRepository,
        FixedAssetQueryService fixedAssetQueryService
    ) {
        this.fixedAssetService = fixedAssetService;
        this.fixedAssetRepository = fixedAssetRepository;
        this.fixedAssetQueryService = fixedAssetQueryService;
    }

    /**
     * {@code POST  /fixed-assets} : Create a new fixedAsset.
     *
     * @param fixedAssetDTO the fixedAssetDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new fixedAssetDTO, or with status {@code 400 (Bad Request)} if the fixedAsset already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<FixedAssetDTO> createFixedAsset(@Valid @RequestBody FixedAssetDTO fixedAssetDTO) throws URISyntaxException {
        LOG.debug("REST request to save FixedAsset : {}", fixedAssetDTO);
        if (fixedAssetDTO.getId() != null) {
            throw new BadRequestAlertException("A new fixedAsset cannot already have an ID", ENTITY_NAME, "idexists");
        }
        fixedAssetDTO = fixedAssetService.save(fixedAssetDTO);
        return ResponseEntity.created(new URI("/api/fixed-assets/" + fixedAssetDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, fixedAssetDTO.getId().toString()))
            .body(fixedAssetDTO);
    }

    /**
     * {@code PUT  /fixed-assets/:id} : Updates an existing fixedAsset.
     *
     * @param id the id of the fixedAssetDTO to save.
     * @param fixedAssetDTO the fixedAssetDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fixedAssetDTO,
     * or with status {@code 400 (Bad Request)} if the fixedAssetDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the fixedAssetDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<FixedAssetDTO> updateFixedAsset(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody FixedAssetDTO fixedAssetDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update FixedAsset : {}, {}", id, fixedAssetDTO);
        if (fixedAssetDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fixedAssetDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fixedAssetRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        fixedAssetDTO = fixedAssetService.update(fixedAssetDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, fixedAssetDTO.getId().toString()))
            .body(fixedAssetDTO);
    }

    /**
     * {@code PATCH  /fixed-assets/:id} : Partial updates given fields of an existing fixedAsset, field will ignore if it is null
     *
     * @param id the id of the fixedAssetDTO to save.
     * @param fixedAssetDTO the fixedAssetDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fixedAssetDTO,
     * or with status {@code 400 (Bad Request)} if the fixedAssetDTO is not valid,
     * or with status {@code 404 (Not Found)} if the fixedAssetDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the fixedAssetDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<FixedAssetDTO> partialUpdateFixedAsset(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody FixedAssetDTO fixedAssetDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update FixedAsset : {}, {}", id, fixedAssetDTO);
        if (fixedAssetDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fixedAssetDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fixedAssetRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<FixedAssetDTO> result = fixedAssetService.partialUpdate(fixedAssetDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, fixedAssetDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /fixed-assets} : get all the Fixed Assets.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Fixed Assets in body.
     */
    @GetMapping("")
    public ResponseEntity<List<FixedAssetDTO>> getAllFixedAssets(
        FixedAssetCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get FixedAssets by criteria: {}", criteria);

        Page<FixedAssetDTO> page = fixedAssetQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /fixed-assets/count} : count all the fixedAssets.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countFixedAssets(FixedAssetCriteria criteria) {
        LOG.debug("REST request to count FixedAssets by criteria: {}", criteria);
        return ResponseEntity.ok().body(fixedAssetQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /fixed-assets/:id} : get the "id" fixedAsset.
     *
     * @param id the id of the fixedAssetDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the fixedAssetDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<FixedAssetDTO> getFixedAsset(@PathVariable("id") Long id) {
        LOG.debug("REST request to get FixedAsset : {}", id);
        Optional<FixedAssetDTO> fixedAssetDTO = fixedAssetService.findOne(id);
        return ResponseUtil.wrapOrNotFound(fixedAssetDTO);
    }

    /**
     * {@code DELETE  /fixed-assets/:id} : delete the "id" fixedAsset.
     *
     * @param id the id of the fixedAssetDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFixedAsset(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete FixedAsset : {}", id);
        fixedAssetService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
