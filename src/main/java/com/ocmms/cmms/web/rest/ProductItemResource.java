package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.ProductItemRepository;
import com.ocmms.cmms.service.ProductItemQueryService;
import com.ocmms.cmms.service.ProductItemService;
import com.ocmms.cmms.service.criteria.ProductItemCriteria;
import com.ocmms.cmms.service.dto.ProductItemDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.ProductItem}.
 */
@RestController
@RequestMapping("/api/product-items")
public class ProductItemResource {

    private static final Logger LOG = LoggerFactory.getLogger(ProductItemResource.class);

    private static final String ENTITY_NAME = "productItem";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final ProductItemService productItemService;

    private final ProductItemRepository productItemRepository;

    private final ProductItemQueryService productItemQueryService;

    public ProductItemResource(
        ProductItemService productItemService,
        ProductItemRepository productItemRepository,
        ProductItemQueryService productItemQueryService
    ) {
        this.productItemService = productItemService;
        this.productItemRepository = productItemRepository;
        this.productItemQueryService = productItemQueryService;
    }

    /**
     * {@code POST  /product-items} : Create a new productItem.
     *
     * @param productItemDTO the productItemDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new productItemDTO, or with status {@code 400 (Bad Request)} if the productItem already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ProductItemDTO> createProductItem(@RequestBody ProductItemDTO productItemDTO) throws URISyntaxException {
        LOG.debug("REST request to save ProductItem : {}", productItemDTO);
        if (productItemDTO.getId() != null) {
            throw new BadRequestAlertException("A new productItem cannot already have an ID", ENTITY_NAME, "idexists");
        }
        productItemDTO = productItemService.save(productItemDTO);
        return ResponseEntity.created(new URI("/api/product-items/" + productItemDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, productItemDTO.getId().toString()))
            .body(productItemDTO);
    }

    /**
     * {@code PUT  /product-items/:id} : Updates an existing productItem.
     *
     * @param id the id of the productItemDTO to save.
     * @param productItemDTO the productItemDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated productItemDTO,
     * or with status {@code 400 (Bad Request)} if the productItemDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the productItemDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProductItemDTO> updateProductItem(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ProductItemDTO productItemDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ProductItem : {}, {}", id, productItemDTO);
        if (productItemDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, productItemDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!productItemRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        productItemDTO = productItemService.update(productItemDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, productItemDTO.getId().toString()))
            .body(productItemDTO);
    }

    /**
     * {@code PATCH  /product-items/:id} : Partial updates given fields of an existing productItem, field will ignore if it is null
     *
     * @param id the id of the productItemDTO to save.
     * @param productItemDTO the productItemDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated productItemDTO,
     * or with status {@code 400 (Bad Request)} if the productItemDTO is not valid,
     * or with status {@code 404 (Not Found)} if the productItemDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the productItemDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ProductItemDTO> partialUpdateProductItem(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ProductItemDTO productItemDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ProductItem : {}, {}", id, productItemDTO);
        if (productItemDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, productItemDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!productItemRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ProductItemDTO> result = productItemService.partialUpdate(productItemDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, productItemDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /product-items} : get all the Product Items.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Product Items in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ProductItemDTO>> getAllProductItems(
        ProductItemCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get ProductItems by criteria: {}", criteria);

        Page<ProductItemDTO> page = productItemQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /product-items/count} : count all the productItems.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countProductItems(ProductItemCriteria criteria) {
        LOG.debug("REST request to count ProductItems by criteria: {}", criteria);
        return ResponseEntity.ok().body(productItemQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /product-items/:id} : get the "id" productItem.
     *
     * @param id the id of the productItemDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the productItemDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProductItemDTO> getProductItem(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ProductItem : {}", id);
        Optional<ProductItemDTO> productItemDTO = productItemService.findOne(id);
        return ResponseUtil.wrapOrNotFound(productItemDTO);
    }

    /**
     * {@code DELETE  /product-items/:id} : delete the "id" productItem.
     *
     * @param id the id of the productItemDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProductItem(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ProductItem : {}", id);
        productItemService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
