package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.domain.MaterialStockBalance;
import com.ocmms.cmms.repository.MaterialStockBalanceRepository;
import com.ocmms.cmms.web.rest.errors.BadRequestAlertException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.ocmms.cmms.domain.MaterialStockBalance}.
 */
@RestController
@RequestMapping("/api/material-stock-balances")
@Transactional(rollbackFor = Exception.class)
public class MaterialStockBalanceResource {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialStockBalanceResource.class);

    private static final String ENTITY_NAME = "materialStockBalance";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final MaterialStockBalanceRepository materialStockBalanceRepository;

    public MaterialStockBalanceResource(MaterialStockBalanceRepository materialStockBalanceRepository) {
        this.materialStockBalanceRepository = materialStockBalanceRepository;
    }

    /**
     * {@code POST  /material-stock-balances} : Create a new materialStockBalance.
     *
     * @param materialStockBalance the materialStockBalance to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new materialStockBalance, or with status {@code 400 (Bad Request)} if the materialStockBalance already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MaterialStockBalance> createMaterialStockBalance(@Valid @RequestBody MaterialStockBalance materialStockBalance)
        throws URISyntaxException {
        LOG.debug("REST request to save MaterialStockBalance : {}", materialStockBalance);
        if (materialStockBalance.getId() != null) {
            throw new BadRequestAlertException("A new materialStockBalance cannot already have an ID", ENTITY_NAME, "idexists");
        }
        materialStockBalance = materialStockBalanceRepository.save(materialStockBalance);
        return ResponseEntity.created(new URI("/api/material-stock-balances/" + materialStockBalance.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, materialStockBalance.getId().toString()))
            .body(materialStockBalance);
    }

    /**
     * {@code PUT  /material-stock-balances/:id} : Updates an existing materialStockBalance.
     *
     * @param id the id of the materialStockBalance to save.
     * @param materialStockBalance the materialStockBalance to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated materialStockBalance,
     * or with status {@code 400 (Bad Request)} if the materialStockBalance is not valid,
     * or with status {@code 500 (Internal Server Error)} if the materialStockBalance couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MaterialStockBalance> updateMaterialStockBalance(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody MaterialStockBalance materialStockBalance
    ) throws URISyntaxException {
        LOG.debug("REST request to update MaterialStockBalance : {}, {}", id, materialStockBalance);
        if (materialStockBalance.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, materialStockBalance.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!materialStockBalanceRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        materialStockBalance.setIsPersisted();
        materialStockBalance = materialStockBalanceRepository.save(materialStockBalance);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, materialStockBalance.getId().toString()))
            .body(materialStockBalance);
    }

    /**
     * {@code PATCH  /material-stock-balances/:id} : Partial updates given fields of an existing materialStockBalance, field will ignore if it is null
     *
     * @param id the id of the materialStockBalance to save.
     * @param materialStockBalance the materialStockBalance to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated materialStockBalance,
     * or with status {@code 400 (Bad Request)} if the materialStockBalance is not valid,
     * or with status {@code 404 (Not Found)} if the materialStockBalance is not found,
     * or with status {@code 500 (Internal Server Error)} if the materialStockBalance couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MaterialStockBalance> partialUpdateMaterialStockBalance(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody MaterialStockBalance materialStockBalance
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update MaterialStockBalance : {}, {}", id, materialStockBalance);
        if (materialStockBalance.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, materialStockBalance.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!materialStockBalanceRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MaterialStockBalance> result = materialStockBalanceRepository
            .findById(materialStockBalance.getId())
            .map(existingMaterialStockBalance -> {
                updateIfPresent(existingMaterialStockBalance::setQuantity, materialStockBalance.getQuantity());
                updateIfPresent(existingMaterialStockBalance::setRevision, materialStockBalance.getRevision());
                updateIfPresent(existingMaterialStockBalance::setCreatedBy, materialStockBalance.getCreatedBy());
                updateIfPresent(existingMaterialStockBalance::setCreatedDate, materialStockBalance.getCreatedDate());
                updateIfPresent(existingMaterialStockBalance::setLastModifiedBy, materialStockBalance.getLastModifiedBy());
                updateIfPresent(existingMaterialStockBalance::setLastModifiedDate, materialStockBalance.getLastModifiedDate());

                return existingMaterialStockBalance;
            })
            .map(materialStockBalanceRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, materialStockBalance.getId().toString())
        );
    }

    /**
     * {@code GET  /material-stock-balances} : get all the Material Stock Balances.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Material Stock Balances in body.
     */
    @GetMapping("")
    public List<MaterialStockBalance> getAllMaterialStockBalances(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all MaterialStockBalances");
        if (eagerload) {
            return materialStockBalanceRepository.findAllWithEagerRelationships();
        } else {
            return materialStockBalanceRepository.findAll();
        }
    }

    /**
     * {@code GET  /material-stock-balances/:id} : get the "id" materialStockBalance.
     *
     * @param id the id of the materialStockBalance to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the materialStockBalance, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MaterialStockBalance> getMaterialStockBalance(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MaterialStockBalance : {}", id);
        Optional<MaterialStockBalance> materialStockBalance = materialStockBalanceRepository.findOneWithEagerRelationships(id);
        return ResponseUtil.wrapOrNotFound(materialStockBalance);
    }

    /**
     * {@code DELETE  /material-stock-balances/:id} : delete the "id" materialStockBalance.
     *
     * @param id the id of the materialStockBalance to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMaterialStockBalance(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MaterialStockBalance : {}", id);
        materialStockBalanceRepository.deleteById(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }

    private <T> void updateIfPresent(Consumer<T> setter, T value) {
        if (value != null) {
            setter.accept(value);
        }
    }
}
