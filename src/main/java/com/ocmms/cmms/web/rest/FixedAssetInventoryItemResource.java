package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.domain.FixedAssetInventoryItem;
import com.ocmms.cmms.repository.FixedAssetInventoryItemRepository;
import com.ocmms.cmms.service.FixedAssetInventoryItemQueryService;
import com.ocmms.cmms.service.criteria.FixedAssetInventoryItemCriteria;
import com.ocmms.cmms.service.dto.FixedAssetInventoryItemDTO;
import com.ocmms.cmms.service.mapper.FixedAssetInventoryItemMapper;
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
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.ocmms.cmms.domain.FixedAssetInventoryItem}.
 */
@RestController
@RequestMapping("/api/fixed-asset-inventory-items")
@Transactional(rollbackFor = Exception.class)
public class FixedAssetInventoryItemResource {

    private static final Logger LOG = LoggerFactory.getLogger(FixedAssetInventoryItemResource.class);

    private static final String ENTITY_NAME = "fixedAssetInventoryItem";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final FixedAssetInventoryItemRepository fixedAssetInventoryItemRepository;

    private final FixedAssetInventoryItemMapper fixedAssetInventoryItemMapper;

    private final FixedAssetInventoryItemQueryService fixedAssetInventoryItemQueryService;

    public FixedAssetInventoryItemResource(
        FixedAssetInventoryItemRepository fixedAssetInventoryItemRepository,
        FixedAssetInventoryItemMapper fixedAssetInventoryItemMapper,
        FixedAssetInventoryItemQueryService fixedAssetInventoryItemQueryService
    ) {
        this.fixedAssetInventoryItemRepository = fixedAssetInventoryItemRepository;
        this.fixedAssetInventoryItemMapper = fixedAssetInventoryItemMapper;
        this.fixedAssetInventoryItemQueryService = fixedAssetInventoryItemQueryService;
    }

    /**
     * {@code POST  /fixed-asset-inventory-items} : Create a new fixedAssetInventoryItem.
     *
     * @param fixedAssetInventoryItemDTO the fixedAssetInventoryItemDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new fixedAssetInventoryItemDTO, or with status {@code 400 (Bad Request)} if the fixedAssetInventoryItem already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<FixedAssetInventoryItemDTO> createFixedAssetInventoryItem(
        @Valid @RequestBody FixedAssetInventoryItemDTO fixedAssetInventoryItemDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save FixedAssetInventoryItem : {}", fixedAssetInventoryItemDTO);
        if (fixedAssetInventoryItemDTO.getId() != null) {
            throw new BadRequestAlertException("A new fixedAssetInventoryItem cannot already have an ID", ENTITY_NAME, "idexists");
        }
        FixedAssetInventoryItem fixedAssetInventoryItem = fixedAssetInventoryItemMapper.toEntity(fixedAssetInventoryItemDTO);
        fixedAssetInventoryItem = fixedAssetInventoryItemRepository.save(fixedAssetInventoryItem);
        fixedAssetInventoryItemDTO = fixedAssetInventoryItemMapper.toDto(fixedAssetInventoryItem);
        return ResponseEntity.created(new URI("/api/fixed-asset-inventory-items/" + fixedAssetInventoryItemDTO.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, fixedAssetInventoryItemDTO.getId().toString())
            )
            .body(fixedAssetInventoryItemDTO);
    }

    /**
     * {@code PUT  /fixed-asset-inventory-items/:id} : Updates an existing fixedAssetInventoryItem.
     *
     * @param id the id of the fixedAssetInventoryItemDTO to save.
     * @param fixedAssetInventoryItemDTO the fixedAssetInventoryItemDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fixedAssetInventoryItemDTO,
     * or with status {@code 400 (Bad Request)} if the fixedAssetInventoryItemDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the fixedAssetInventoryItemDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<FixedAssetInventoryItemDTO> updateFixedAssetInventoryItem(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody FixedAssetInventoryItemDTO fixedAssetInventoryItemDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update FixedAssetInventoryItem : {}, {}", id, fixedAssetInventoryItemDTO);
        if (fixedAssetInventoryItemDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fixedAssetInventoryItemDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fixedAssetInventoryItemRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        FixedAssetInventoryItem fixedAssetInventoryItem = fixedAssetInventoryItemMapper.toEntity(fixedAssetInventoryItemDTO);
        fixedAssetInventoryItem.setIsPersisted();
        fixedAssetInventoryItem = fixedAssetInventoryItemRepository.save(fixedAssetInventoryItem);
        fixedAssetInventoryItemDTO = fixedAssetInventoryItemMapper.toDto(fixedAssetInventoryItem);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, fixedAssetInventoryItemDTO.getId().toString()))
            .body(fixedAssetInventoryItemDTO);
    }

    /**
     * {@code PATCH  /fixed-asset-inventory-items/:id} : Partial updates given fields of an existing fixedAssetInventoryItem, field will ignore if it is null
     *
     * @param id the id of the fixedAssetInventoryItemDTO to save.
     * @param fixedAssetInventoryItemDTO the fixedAssetInventoryItemDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated fixedAssetInventoryItemDTO,
     * or with status {@code 400 (Bad Request)} if the fixedAssetInventoryItemDTO is not valid,
     * or with status {@code 404 (Not Found)} if the fixedAssetInventoryItemDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the fixedAssetInventoryItemDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<FixedAssetInventoryItemDTO> partialUpdateFixedAssetInventoryItem(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody FixedAssetInventoryItemDTO fixedAssetInventoryItemDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update FixedAssetInventoryItem : {}, {}", id, fixedAssetInventoryItemDTO);
        if (fixedAssetInventoryItemDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, fixedAssetInventoryItemDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!fixedAssetInventoryItemRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<FixedAssetInventoryItemDTO> result = fixedAssetInventoryItemRepository
            .findById(fixedAssetInventoryItemDTO.getId())
            .map(existingFixedAssetInventoryItem -> {
                fixedAssetInventoryItemMapper.partialUpdate(existingFixedAssetInventoryItem, fixedAssetInventoryItemDTO);

                return existingFixedAssetInventoryItem;
            })
            .map(fixedAssetInventoryItemRepository::save)
            .map(fixedAssetInventoryItemMapper::toDto);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, fixedAssetInventoryItemDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /fixed-asset-inventory-items} : get all the Fixed Asset Inventory Items.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Fixed Asset Inventory Items in body.
     */
    @GetMapping("")
    public ResponseEntity<List<FixedAssetInventoryItemDTO>> getAllFixedAssetInventoryItems(
        FixedAssetInventoryItemCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get FixedAssetInventoryItems by criteria: {}", criteria);

        Page<FixedAssetInventoryItemDTO> page = fixedAssetInventoryItemQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /fixed-asset-inventory-items/count} : count all the fixedAssetInventoryItems.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countFixedAssetInventoryItems(FixedAssetInventoryItemCriteria criteria) {
        LOG.debug("REST request to count FixedAssetInventoryItems by criteria: {}", criteria);
        return ResponseEntity.ok().body(fixedAssetInventoryItemQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /fixed-asset-inventory-items/:id} : get the "id" fixedAssetInventoryItem.
     *
     * @param id the id of the fixedAssetInventoryItemDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the fixedAssetInventoryItemDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<FixedAssetInventoryItemDTO> getFixedAssetInventoryItem(@PathVariable("id") Long id) {
        LOG.debug("REST request to get FixedAssetInventoryItem : {}", id);
        Optional<FixedAssetInventoryItemDTO> fixedAssetInventoryItemDTO = fixedAssetInventoryItemRepository
            .findOneWithEagerRelationships(id)
            .map(fixedAssetInventoryItemMapper::toDto);
        return ResponseUtil.wrapOrNotFound(fixedAssetInventoryItemDTO);
    }

    /**
     * {@code DELETE  /fixed-asset-inventory-items/:id} : delete the "id" fixedAssetInventoryItem.
     *
     * @param id the id of the fixedAssetInventoryItemDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFixedAssetInventoryItem(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete FixedAssetInventoryItem : {}", id);
        fixedAssetInventoryItemRepository.deleteById(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
