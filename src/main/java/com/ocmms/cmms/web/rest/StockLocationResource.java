package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.domain.StockLocation;
import com.ocmms.cmms.repository.StockLocationRepository;
import com.ocmms.cmms.service.dto.StockLocationDTO;
import com.ocmms.cmms.service.mapper.StockLocationMapper;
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
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.ocmms.cmms.domain.StockLocation}.
 */
@RestController
@RequestMapping("/api/stock-locations")
@Transactional(rollbackFor = Exception.class)
public class StockLocationResource {

    private static final Logger LOG = LoggerFactory.getLogger(StockLocationResource.class);

    private static final String ENTITY_NAME = "stockLocation";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final StockLocationRepository stockLocationRepository;

    private final StockLocationMapper stockLocationMapper;

    public StockLocationResource(StockLocationRepository stockLocationRepository, StockLocationMapper stockLocationMapper) {
        this.stockLocationRepository = stockLocationRepository;
        this.stockLocationMapper = stockLocationMapper;
    }

    /**
     * {@code POST  /stock-locations} : Create a new stockLocation.
     *
     * @param stockLocationDTO the stockLocationDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new stockLocationDTO, or with status {@code 400 (Bad Request)} if the stockLocation already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<StockLocationDTO> createStockLocation(@Valid @RequestBody StockLocationDTO stockLocationDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save StockLocation : {}", stockLocationDTO);
        if (stockLocationDTO.getId() != null) {
            throw new BadRequestAlertException("A new stockLocation cannot already have an ID", ENTITY_NAME, "idexists");
        }
        StockLocation stockLocation = stockLocationMapper.toEntity(stockLocationDTO);
        stockLocation = stockLocationRepository.save(stockLocation);
        stockLocationDTO = stockLocationMapper.toDto(stockLocation);
        return ResponseEntity.created(new URI("/api/stock-locations/" + stockLocationDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, stockLocationDTO.getId().toString()))
            .body(stockLocationDTO);
    }

    /**
     * {@code PUT  /stock-locations/:id} : Updates an existing stockLocation.
     *
     * @param id the id of the stockLocationDTO to save.
     * @param stockLocationDTO the stockLocationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated stockLocationDTO,
     * or with status {@code 400 (Bad Request)} if the stockLocationDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the stockLocationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<StockLocationDTO> updateStockLocation(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody StockLocationDTO stockLocationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update StockLocation : {}, {}", id, stockLocationDTO);
        if (stockLocationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, stockLocationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!stockLocationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        StockLocation stockLocation = stockLocationMapper.toEntity(stockLocationDTO);
        stockLocation.setIsPersisted();
        stockLocation = stockLocationRepository.save(stockLocation);
        stockLocationDTO = stockLocationMapper.toDto(stockLocation);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, stockLocationDTO.getId().toString()))
            .body(stockLocationDTO);
    }

    /**
     * {@code PATCH  /stock-locations/:id} : Partial updates given fields of an existing stockLocation, field will ignore if it is null
     *
     * @param id the id of the stockLocationDTO to save.
     * @param stockLocationDTO the stockLocationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated stockLocationDTO,
     * or with status {@code 400 (Bad Request)} if the stockLocationDTO is not valid,
     * or with status {@code 404 (Not Found)} if the stockLocationDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the stockLocationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<StockLocationDTO> partialUpdateStockLocation(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody StockLocationDTO stockLocationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update StockLocation : {}, {}", id, stockLocationDTO);
        if (stockLocationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, stockLocationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!stockLocationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<StockLocationDTO> result = stockLocationRepository
            .findById(stockLocationDTO.getId())
            .map(existingStockLocation -> {
                stockLocationMapper.partialUpdate(existingStockLocation, stockLocationDTO);

                return existingStockLocation;
            })
            .map(stockLocationRepository::save)
            .map(stockLocationMapper::toDto);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, stockLocationDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /stock-locations} : get all the Stock Locations.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Stock Locations in body.
     */
    @GetMapping("")
    public List<StockLocationDTO> getAllStockLocations(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all StockLocations");
        List<StockLocation> stockLocations = stockLocationRepository.findAll();
        return stockLocationMapper.toDto(stockLocations);
    }

    /**
     * {@code GET  /stock-locations/:id} : get the "id" stockLocation.
     *
     * @param id the id of the stockLocationDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the stockLocationDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<StockLocationDTO> getStockLocation(@PathVariable("id") Long id) {
        LOG.debug("REST request to get StockLocation : {}", id);
        Optional<StockLocationDTO> stockLocationDTO = stockLocationRepository
            .findOneWithEagerRelationships(id)
            .map(stockLocationMapper::toDto);
        return ResponseUtil.wrapOrNotFound(stockLocationDTO);
    }

    /**
     * {@code DELETE  /stock-locations/:id} : delete the "id" stockLocation.
     *
     * @param id the id of the stockLocationDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStockLocation(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete StockLocation : {}", id);
        stockLocationRepository.deleteById(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
