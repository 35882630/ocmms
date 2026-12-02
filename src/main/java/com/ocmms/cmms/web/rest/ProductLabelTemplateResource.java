package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.ProductLabelTemplateRepository;
import com.ocmms.cmms.service.ProductLabelTemplateQueryService;
import com.ocmms.cmms.service.ProductLabelTemplateService;
import com.ocmms.cmms.service.criteria.ProductLabelTemplateCriteria;
import com.ocmms.cmms.service.dto.ProductLabelTemplateDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.ProductLabelTemplate}.
 */
@RestController
@RequestMapping("/api/product-label-templates")
public class ProductLabelTemplateResource {

    private static final Logger LOG = LoggerFactory.getLogger(ProductLabelTemplateResource.class);

    private static final String ENTITY_NAME = "productLabelTemplate";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final ProductLabelTemplateService productLabelTemplateService;

    private final ProductLabelTemplateRepository productLabelTemplateRepository;

    private final ProductLabelTemplateQueryService productLabelTemplateQueryService;

    public ProductLabelTemplateResource(
        ProductLabelTemplateService productLabelTemplateService,
        ProductLabelTemplateRepository productLabelTemplateRepository,
        ProductLabelTemplateQueryService productLabelTemplateQueryService
    ) {
        this.productLabelTemplateService = productLabelTemplateService;
        this.productLabelTemplateRepository = productLabelTemplateRepository;
        this.productLabelTemplateQueryService = productLabelTemplateQueryService;
    }

    /**
     * {@code POST  /product-label-templates} : Create a new productLabelTemplate.
     *
     * @param productLabelTemplateDTO the productLabelTemplateDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new productLabelTemplateDTO, or with status {@code 400 (Bad Request)} if the productLabelTemplate already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ProductLabelTemplateDTO> createProductLabelTemplate(@RequestBody ProductLabelTemplateDTO productLabelTemplateDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save ProductLabelTemplate : {}", productLabelTemplateDTO);
        if (productLabelTemplateDTO.getId() != null) {
            throw new BadRequestAlertException("A new productLabelTemplate cannot already have an ID", ENTITY_NAME, "idexists");
        }
        productLabelTemplateDTO = productLabelTemplateService.save(productLabelTemplateDTO);
        return ResponseEntity.created(new URI("/api/product-label-templates/" + productLabelTemplateDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, productLabelTemplateDTO.getId().toString()))
            .body(productLabelTemplateDTO);
    }

    /**
     * {@code PUT  /product-label-templates/:id} : Updates an existing productLabelTemplate.
     *
     * @param id the id of the productLabelTemplateDTO to save.
     * @param productLabelTemplateDTO the productLabelTemplateDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated productLabelTemplateDTO,
     * or with status {@code 400 (Bad Request)} if the productLabelTemplateDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the productLabelTemplateDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProductLabelTemplateDTO> updateProductLabelTemplate(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ProductLabelTemplateDTO productLabelTemplateDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ProductLabelTemplate : {}, {}", id, productLabelTemplateDTO);
        if (productLabelTemplateDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, productLabelTemplateDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!productLabelTemplateRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        productLabelTemplateDTO = productLabelTemplateService.update(productLabelTemplateDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, productLabelTemplateDTO.getId().toString()))
            .body(productLabelTemplateDTO);
    }

    /**
     * {@code PATCH  /product-label-templates/:id} : Partial updates given fields of an existing productLabelTemplate, field will ignore if it is null
     *
     * @param id the id of the productLabelTemplateDTO to save.
     * @param productLabelTemplateDTO the productLabelTemplateDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated productLabelTemplateDTO,
     * or with status {@code 400 (Bad Request)} if the productLabelTemplateDTO is not valid,
     * or with status {@code 404 (Not Found)} if the productLabelTemplateDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the productLabelTemplateDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ProductLabelTemplateDTO> partialUpdateProductLabelTemplate(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ProductLabelTemplateDTO productLabelTemplateDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ProductLabelTemplate : {}, {}", id, productLabelTemplateDTO);
        if (productLabelTemplateDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, productLabelTemplateDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!productLabelTemplateRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ProductLabelTemplateDTO> result = productLabelTemplateService.partialUpdate(productLabelTemplateDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, productLabelTemplateDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /product-label-templates} : get all the Product Label Templates.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Product Label Templates in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ProductLabelTemplateDTO>> getAllProductLabelTemplates(
        ProductLabelTemplateCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get ProductLabelTemplates by criteria: {}", criteria);

        Page<ProductLabelTemplateDTO> page = productLabelTemplateQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /product-label-templates/count} : count all the productLabelTemplates.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countProductLabelTemplates(ProductLabelTemplateCriteria criteria) {
        LOG.debug("REST request to count ProductLabelTemplates by criteria: {}", criteria);
        return ResponseEntity.ok().body(productLabelTemplateQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /product-label-templates/:id} : get the "id" productLabelTemplate.
     *
     * @param id the id of the productLabelTemplateDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the productLabelTemplateDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProductLabelTemplateDTO> getProductLabelTemplate(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ProductLabelTemplate : {}", id);
        Optional<ProductLabelTemplateDTO> productLabelTemplateDTO = productLabelTemplateService.findOne(id);
        return ResponseUtil.wrapOrNotFound(productLabelTemplateDTO);
    }

    /**
     * {@code DELETE  /product-label-templates/:id} : delete the "id" productLabelTemplate.
     *
     * @param id the id of the productLabelTemplateDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProductLabelTemplate(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ProductLabelTemplate : {}", id);
        productLabelTemplateService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
