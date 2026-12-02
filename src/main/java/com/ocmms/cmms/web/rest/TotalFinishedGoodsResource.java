package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.TotalFinishedGoodsRepository;
import com.ocmms.cmms.service.TotalFinishedGoodsQueryService;
import com.ocmms.cmms.service.TotalFinishedGoodsService;
import com.ocmms.cmms.service.criteria.TotalFinishedGoodsCriteria;
import com.ocmms.cmms.service.dto.TotalFinishedGoodsDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.TotalFinishedGoods}.
 */
@RestController
@RequestMapping("/api/total-finished-goods")
public class TotalFinishedGoodsResource {

    private static final Logger LOG = LoggerFactory.getLogger(TotalFinishedGoodsResource.class);

    private static final String ENTITY_NAME = "totalFinishedGoods";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final TotalFinishedGoodsService totalFinishedGoodsService;

    private final TotalFinishedGoodsRepository totalFinishedGoodsRepository;

    private final TotalFinishedGoodsQueryService totalFinishedGoodsQueryService;

    public TotalFinishedGoodsResource(
        TotalFinishedGoodsService totalFinishedGoodsService,
        TotalFinishedGoodsRepository totalFinishedGoodsRepository,
        TotalFinishedGoodsQueryService totalFinishedGoodsQueryService
    ) {
        this.totalFinishedGoodsService = totalFinishedGoodsService;
        this.totalFinishedGoodsRepository = totalFinishedGoodsRepository;
        this.totalFinishedGoodsQueryService = totalFinishedGoodsQueryService;
    }

    /**
     * {@code POST  /total-finished-goods} : Create a new totalFinishedGoods.
     *
     * @param totalFinishedGoodsDTO the totalFinishedGoodsDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new totalFinishedGoodsDTO, or with status {@code 400 (Bad Request)} if the totalFinishedGoods already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<TotalFinishedGoodsDTO> createTotalFinishedGoods(@RequestBody TotalFinishedGoodsDTO totalFinishedGoodsDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save TotalFinishedGoods : {}", totalFinishedGoodsDTO);
        if (totalFinishedGoodsDTO.getId() != null) {
            throw new BadRequestAlertException("A new totalFinishedGoods cannot already have an ID", ENTITY_NAME, "idexists");
        }
        totalFinishedGoodsDTO = totalFinishedGoodsService.save(totalFinishedGoodsDTO);
        return ResponseEntity.created(new URI("/api/total-finished-goods/" + totalFinishedGoodsDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, totalFinishedGoodsDTO.getId().toString()))
            .body(totalFinishedGoodsDTO);
    }

    /**
     * {@code PUT  /total-finished-goods/:id} : Updates an existing totalFinishedGoods.
     *
     * @param id the id of the totalFinishedGoodsDTO to save.
     * @param totalFinishedGoodsDTO the totalFinishedGoodsDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated totalFinishedGoodsDTO,
     * or with status {@code 400 (Bad Request)} if the totalFinishedGoodsDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the totalFinishedGoodsDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TotalFinishedGoodsDTO> updateTotalFinishedGoods(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TotalFinishedGoodsDTO totalFinishedGoodsDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update TotalFinishedGoods : {}, {}", id, totalFinishedGoodsDTO);
        if (totalFinishedGoodsDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, totalFinishedGoodsDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!totalFinishedGoodsRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        totalFinishedGoodsDTO = totalFinishedGoodsService.update(totalFinishedGoodsDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, totalFinishedGoodsDTO.getId().toString()))
            .body(totalFinishedGoodsDTO);
    }

    /**
     * {@code PATCH  /total-finished-goods/:id} : Partial updates given fields of an existing totalFinishedGoods, field will ignore if it is null
     *
     * @param id the id of the totalFinishedGoodsDTO to save.
     * @param totalFinishedGoodsDTO the totalFinishedGoodsDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated totalFinishedGoodsDTO,
     * or with status {@code 400 (Bad Request)} if the totalFinishedGoodsDTO is not valid,
     * or with status {@code 404 (Not Found)} if the totalFinishedGoodsDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the totalFinishedGoodsDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<TotalFinishedGoodsDTO> partialUpdateTotalFinishedGoods(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TotalFinishedGoodsDTO totalFinishedGoodsDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update TotalFinishedGoods : {}, {}", id, totalFinishedGoodsDTO);
        if (totalFinishedGoodsDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, totalFinishedGoodsDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!totalFinishedGoodsRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TotalFinishedGoodsDTO> result = totalFinishedGoodsService.partialUpdate(totalFinishedGoodsDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, totalFinishedGoodsDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /total-finished-goods} : get all the Total Finished Goods.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Total Finished Goods in body.
     */
    @GetMapping("")
    public ResponseEntity<List<TotalFinishedGoodsDTO>> getAllTotalFinishedGoodses(
        TotalFinishedGoodsCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get TotalFinishedGoodses by criteria: {}", criteria);

        Page<TotalFinishedGoodsDTO> page = totalFinishedGoodsQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /total-finished-goods/count} : count all the totalFinishedGoodses.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countTotalFinishedGoodses(TotalFinishedGoodsCriteria criteria) {
        LOG.debug("REST request to count TotalFinishedGoodses by criteria: {}", criteria);
        return ResponseEntity.ok().body(totalFinishedGoodsQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /total-finished-goods/:id} : get the "id" totalFinishedGoods.
     *
     * @param id the id of the totalFinishedGoodsDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the totalFinishedGoodsDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TotalFinishedGoodsDTO> getTotalFinishedGoods(@PathVariable("id") Long id) {
        LOG.debug("REST request to get TotalFinishedGoods : {}", id);
        Optional<TotalFinishedGoodsDTO> totalFinishedGoodsDTO = totalFinishedGoodsService.findOne(id);
        return ResponseUtil.wrapOrNotFound(totalFinishedGoodsDTO);
    }

    /**
     * {@code DELETE  /total-finished-goods/:id} : delete the "id" totalFinishedGoods.
     *
     * @param id the id of the totalFinishedGoodsDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTotalFinishedGoods(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete TotalFinishedGoods : {}", id);
        totalFinishedGoodsService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
