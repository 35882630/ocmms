package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.ProductGradeRepository;
import com.ocmms.cmms.service.ProductGradeQueryService;
import com.ocmms.cmms.service.ProductGradeService;
import com.ocmms.cmms.service.criteria.ProductGradeCriteria;
import com.ocmms.cmms.service.dto.ProductGradeDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.ProductGrade}.
 */
@RestController
@RequestMapping("/api/product-grades")
public class ProductGradeResource {

    private static final Logger LOG = LoggerFactory.getLogger(ProductGradeResource.class);

    private static final String ENTITY_NAME = "productGrade";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final ProductGradeService productGradeService;

    private final ProductGradeRepository productGradeRepository;

    private final ProductGradeQueryService productGradeQueryService;

    public ProductGradeResource(
        ProductGradeService productGradeService,
        ProductGradeRepository productGradeRepository,
        ProductGradeQueryService productGradeQueryService
    ) {
        this.productGradeService = productGradeService;
        this.productGradeRepository = productGradeRepository;
        this.productGradeQueryService = productGradeQueryService;
    }

    /**
     * {@code POST  /product-grades} : Create a new productGrade.
     *
     * @param productGradeDTO the productGradeDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new productGradeDTO, or with status {@code 400 (Bad Request)} if the productGrade already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ProductGradeDTO> createProductGrade(@RequestBody ProductGradeDTO productGradeDTO) throws URISyntaxException {
        LOG.debug("REST request to save ProductGrade : {}", productGradeDTO);
        if (productGradeDTO.getId() != null) {
            throw new BadRequestAlertException("A new productGrade cannot already have an ID", ENTITY_NAME, "idexists");
        }
        productGradeDTO = productGradeService.save(productGradeDTO);
        return ResponseEntity.created(new URI("/api/product-grades/" + productGradeDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, productGradeDTO.getId().toString()))
            .body(productGradeDTO);
    }

    /**
     * {@code PUT  /product-grades/:id} : Updates an existing productGrade.
     *
     * @param id the id of the productGradeDTO to save.
     * @param productGradeDTO the productGradeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated productGradeDTO,
     * or with status {@code 400 (Bad Request)} if the productGradeDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the productGradeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProductGradeDTO> updateProductGrade(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ProductGradeDTO productGradeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ProductGrade : {}, {}", id, productGradeDTO);
        if (productGradeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, productGradeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!productGradeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        productGradeDTO = productGradeService.update(productGradeDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, productGradeDTO.getId().toString()))
            .body(productGradeDTO);
    }

    /**
     * {@code PATCH  /product-grades/:id} : Partial updates given fields of an existing productGrade, field will ignore if it is null
     *
     * @param id the id of the productGradeDTO to save.
     * @param productGradeDTO the productGradeDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated productGradeDTO,
     * or with status {@code 400 (Bad Request)} if the productGradeDTO is not valid,
     * or with status {@code 404 (Not Found)} if the productGradeDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the productGradeDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ProductGradeDTO> partialUpdateProductGrade(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ProductGradeDTO productGradeDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ProductGrade : {}, {}", id, productGradeDTO);
        if (productGradeDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, productGradeDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!productGradeRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ProductGradeDTO> result = productGradeService.partialUpdate(productGradeDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, productGradeDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /product-grades} : get all the Product Grades.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Product Grades in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ProductGradeDTO>> getAllProductGrades(
        ProductGradeCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get ProductGrades by criteria: {}", criteria);

        Page<ProductGradeDTO> page = productGradeQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /product-grades/count} : count all the productGrades.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countProductGrades(ProductGradeCriteria criteria) {
        LOG.debug("REST request to count ProductGrades by criteria: {}", criteria);
        return ResponseEntity.ok().body(productGradeQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /product-grades/:id} : get the "id" productGrade.
     *
     * @param id the id of the productGradeDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the productGradeDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProductGradeDTO> getProductGrade(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ProductGrade : {}", id);
        Optional<ProductGradeDTO> productGradeDTO = productGradeService.findOne(id);
        return ResponseUtil.wrapOrNotFound(productGradeDTO);
    }

    /**
     * {@code DELETE  /product-grades/:id} : delete the "id" productGrade.
     *
     * @param id the id of the productGradeDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProductGrade(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ProductGrade : {}", id);
        productGradeService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
