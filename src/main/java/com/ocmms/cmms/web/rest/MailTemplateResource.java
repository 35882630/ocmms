package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.MailTemplateRepository;
import com.ocmms.cmms.service.MailTemplateQueryService;
import com.ocmms.cmms.service.MailTemplateService;
import com.ocmms.cmms.service.criteria.MailTemplateCriteria;
import com.ocmms.cmms.service.dto.MailTemplateDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.MailTemplate}.
 */
@RestController
@RequestMapping("/api/mail-templates")
public class MailTemplateResource {

    private static final Logger LOG = LoggerFactory.getLogger(MailTemplateResource.class);

    private static final String ENTITY_NAME = "mailTemplate";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final MailTemplateService mailTemplateService;

    private final MailTemplateRepository mailTemplateRepository;

    private final MailTemplateQueryService mailTemplateQueryService;

    public MailTemplateResource(
        MailTemplateService mailTemplateService,
        MailTemplateRepository mailTemplateRepository,
        MailTemplateQueryService mailTemplateQueryService
    ) {
        this.mailTemplateService = mailTemplateService;
        this.mailTemplateRepository = mailTemplateRepository;
        this.mailTemplateQueryService = mailTemplateQueryService;
    }

    /**
     * {@code POST  /mail-templates} : Create a new mailTemplate.
     *
     * @param mailTemplateDTO the mailTemplateDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new mailTemplateDTO, or with status {@code 400 (Bad Request)} if the mailTemplate already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MailTemplateDTO> createMailTemplate(@RequestBody MailTemplateDTO mailTemplateDTO) throws URISyntaxException {
        LOG.debug("REST request to save MailTemplate : {}", mailTemplateDTO);
        if (mailTemplateDTO.getId() != null) {
            throw new BadRequestAlertException("A new mailTemplate cannot already have an ID", ENTITY_NAME, "idexists");
        }
        mailTemplateDTO = mailTemplateService.save(mailTemplateDTO);
        return ResponseEntity.created(new URI("/api/mail-templates/" + mailTemplateDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, mailTemplateDTO.getId().toString()))
            .body(mailTemplateDTO);
    }

    /**
     * {@code PUT  /mail-templates/:id} : Updates an existing mailTemplate.
     *
     * @param id the id of the mailTemplateDTO to save.
     * @param mailTemplateDTO the mailTemplateDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated mailTemplateDTO,
     * or with status {@code 400 (Bad Request)} if the mailTemplateDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the mailTemplateDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MailTemplateDTO> updateMailTemplate(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody MailTemplateDTO mailTemplateDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update MailTemplate : {}, {}", id, mailTemplateDTO);
        if (mailTemplateDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, mailTemplateDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!mailTemplateRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        mailTemplateDTO = mailTemplateService.update(mailTemplateDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, mailTemplateDTO.getId().toString()))
            .body(mailTemplateDTO);
    }

    /**
     * {@code PATCH  /mail-templates/:id} : Partial updates given fields of an existing mailTemplate, field will ignore if it is null
     *
     * @param id the id of the mailTemplateDTO to save.
     * @param mailTemplateDTO the mailTemplateDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated mailTemplateDTO,
     * or with status {@code 400 (Bad Request)} if the mailTemplateDTO is not valid,
     * or with status {@code 404 (Not Found)} if the mailTemplateDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the mailTemplateDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MailTemplateDTO> partialUpdateMailTemplate(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody MailTemplateDTO mailTemplateDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update MailTemplate : {}, {}", id, mailTemplateDTO);
        if (mailTemplateDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, mailTemplateDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!mailTemplateRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MailTemplateDTO> result = mailTemplateService.partialUpdate(mailTemplateDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, mailTemplateDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /mail-templates} : get all the Mail Templates.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Mail Templates in body.
     */
    @GetMapping("")
    public ResponseEntity<List<MailTemplateDTO>> getAllMailTemplates(
        MailTemplateCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get MailTemplates by criteria: {}", criteria);

        Page<MailTemplateDTO> page = mailTemplateQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /mail-templates/count} : count all the mailTemplates.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countMailTemplates(MailTemplateCriteria criteria) {
        LOG.debug("REST request to count MailTemplates by criteria: {}", criteria);
        return ResponseEntity.ok().body(mailTemplateQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /mail-templates/:id} : get the "id" mailTemplate.
     *
     * @param id the id of the mailTemplateDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the mailTemplateDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MailTemplateDTO> getMailTemplate(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MailTemplate : {}", id);
        Optional<MailTemplateDTO> mailTemplateDTO = mailTemplateService.findOne(id);
        return ResponseUtil.wrapOrNotFound(mailTemplateDTO);
    }

    /**
     * {@code DELETE  /mail-templates/:id} : delete the "id" mailTemplate.
     *
     * @param id the id of the mailTemplateDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMailTemplate(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MailTemplate : {}", id);
        mailTemplateService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
