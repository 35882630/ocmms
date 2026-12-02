package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.CustomerVoiceRepository;
import com.ocmms.cmms.service.CustomerVoiceQueryService;
import com.ocmms.cmms.service.CustomerVoiceService;
import com.ocmms.cmms.service.criteria.CustomerVoiceCriteria;
import com.ocmms.cmms.service.dto.CustomerVoiceDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.CustomerVoice}.
 */
@RestController
@RequestMapping("/api/customer-voices")
public class CustomerVoiceResource {

    private static final Logger LOG = LoggerFactory.getLogger(CustomerVoiceResource.class);

    private static final String ENTITY_NAME = "customerVoice";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final CustomerVoiceService customerVoiceService;

    private final CustomerVoiceRepository customerVoiceRepository;

    private final CustomerVoiceQueryService customerVoiceQueryService;

    public CustomerVoiceResource(
        CustomerVoiceService customerVoiceService,
        CustomerVoiceRepository customerVoiceRepository,
        CustomerVoiceQueryService customerVoiceQueryService
    ) {
        this.customerVoiceService = customerVoiceService;
        this.customerVoiceRepository = customerVoiceRepository;
        this.customerVoiceQueryService = customerVoiceQueryService;
    }

    /**
     * {@code POST  /customer-voices} : Create a new customerVoice.
     *
     * @param customerVoiceDTO the customerVoiceDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new customerVoiceDTO, or with status {@code 400 (Bad Request)} if the customerVoice already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<CustomerVoiceDTO> createCustomerVoice(@RequestBody CustomerVoiceDTO customerVoiceDTO) throws URISyntaxException {
        LOG.debug("REST request to save CustomerVoice : {}", customerVoiceDTO);
        if (customerVoiceDTO.getId() != null) {
            throw new BadRequestAlertException("A new customerVoice cannot already have an ID", ENTITY_NAME, "idexists");
        }
        customerVoiceDTO = customerVoiceService.save(customerVoiceDTO);
        return ResponseEntity.created(new URI("/api/customer-voices/" + customerVoiceDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, customerVoiceDTO.getId().toString()))
            .body(customerVoiceDTO);
    }

    /**
     * {@code PUT  /customer-voices/:id} : Updates an existing customerVoice.
     *
     * @param id the id of the customerVoiceDTO to save.
     * @param customerVoiceDTO the customerVoiceDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated customerVoiceDTO,
     * or with status {@code 400 (Bad Request)} if the customerVoiceDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the customerVoiceDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<CustomerVoiceDTO> updateCustomerVoice(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody CustomerVoiceDTO customerVoiceDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update CustomerVoice : {}, {}", id, customerVoiceDTO);
        if (customerVoiceDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, customerVoiceDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!customerVoiceRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        customerVoiceDTO = customerVoiceService.update(customerVoiceDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, customerVoiceDTO.getId().toString()))
            .body(customerVoiceDTO);
    }

    /**
     * {@code PATCH  /customer-voices/:id} : Partial updates given fields of an existing customerVoice, field will ignore if it is null
     *
     * @param id the id of the customerVoiceDTO to save.
     * @param customerVoiceDTO the customerVoiceDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated customerVoiceDTO,
     * or with status {@code 400 (Bad Request)} if the customerVoiceDTO is not valid,
     * or with status {@code 404 (Not Found)} if the customerVoiceDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the customerVoiceDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<CustomerVoiceDTO> partialUpdateCustomerVoice(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody CustomerVoiceDTO customerVoiceDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update CustomerVoice : {}, {}", id, customerVoiceDTO);
        if (customerVoiceDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, customerVoiceDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!customerVoiceRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<CustomerVoiceDTO> result = customerVoiceService.partialUpdate(customerVoiceDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, customerVoiceDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /customer-voices} : get all the Customer Voices.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Customer Voices in body.
     */
    @GetMapping("")
    public ResponseEntity<List<CustomerVoiceDTO>> getAllCustomerVoices(
        CustomerVoiceCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get CustomerVoices by criteria: {}", criteria);

        Page<CustomerVoiceDTO> page = customerVoiceQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /customer-voices/count} : count all the customerVoices.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countCustomerVoices(CustomerVoiceCriteria criteria) {
        LOG.debug("REST request to count CustomerVoices by criteria: {}", criteria);
        return ResponseEntity.ok().body(customerVoiceQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /customer-voices/:id} : get the "id" customerVoice.
     *
     * @param id the id of the customerVoiceDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the customerVoiceDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<CustomerVoiceDTO> getCustomerVoice(@PathVariable("id") Long id) {
        LOG.debug("REST request to get CustomerVoice : {}", id);
        Optional<CustomerVoiceDTO> customerVoiceDTO = customerVoiceService.findOne(id);
        return ResponseUtil.wrapOrNotFound(customerVoiceDTO);
    }

    /**
     * {@code DELETE  /customer-voices/:id} : delete the "id" customerVoice.
     *
     * @param id the id of the customerVoiceDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomerVoice(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete CustomerVoice : {}", id);
        customerVoiceService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
