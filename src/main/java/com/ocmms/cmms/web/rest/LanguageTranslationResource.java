package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.LanguageTranslationRepository;
import com.ocmms.cmms.service.LanguageTranslationQueryService;
import com.ocmms.cmms.service.LanguageTranslationService;
import com.ocmms.cmms.service.criteria.LanguageTranslationCriteria;
import com.ocmms.cmms.service.dto.LanguageTranslationDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.LanguageTranslation}.
 */
@RestController
@RequestMapping("/api/language-translations")
public class LanguageTranslationResource {

    private static final Logger LOG = LoggerFactory.getLogger(LanguageTranslationResource.class);

    private static final String ENTITY_NAME = "languageTranslation";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final LanguageTranslationService languageTranslationService;

    private final LanguageTranslationRepository languageTranslationRepository;

    private final LanguageTranslationQueryService languageTranslationQueryService;

    public LanguageTranslationResource(
        LanguageTranslationService languageTranslationService,
        LanguageTranslationRepository languageTranslationRepository,
        LanguageTranslationQueryService languageTranslationQueryService
    ) {
        this.languageTranslationService = languageTranslationService;
        this.languageTranslationRepository = languageTranslationRepository;
        this.languageTranslationQueryService = languageTranslationQueryService;
    }

    /**
     * {@code POST  /language-translations} : Create a new languageTranslation.
     *
     * @param languageTranslationDTO the languageTranslationDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new languageTranslationDTO, or with status {@code 400 (Bad Request)} if the languageTranslation already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<LanguageTranslationDTO> createLanguageTranslation(@RequestBody LanguageTranslationDTO languageTranslationDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save LanguageTranslation : {}", languageTranslationDTO);
        if (languageTranslationDTO.getId() != null) {
            throw new BadRequestAlertException("A new languageTranslation cannot already have an ID", ENTITY_NAME, "idexists");
        }
        languageTranslationDTO = languageTranslationService.save(languageTranslationDTO);
        return ResponseEntity.created(new URI("/api/language-translations/" + languageTranslationDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, languageTranslationDTO.getId().toString()))
            .body(languageTranslationDTO);
    }

    /**
     * {@code PUT  /language-translations/:id} : Updates an existing languageTranslation.
     *
     * @param id the id of the languageTranslationDTO to save.
     * @param languageTranslationDTO the languageTranslationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated languageTranslationDTO,
     * or with status {@code 400 (Bad Request)} if the languageTranslationDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the languageTranslationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<LanguageTranslationDTO> updateLanguageTranslation(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody LanguageTranslationDTO languageTranslationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update LanguageTranslation : {}, {}", id, languageTranslationDTO);
        if (languageTranslationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, languageTranslationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!languageTranslationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        languageTranslationDTO = languageTranslationService.update(languageTranslationDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, languageTranslationDTO.getId().toString()))
            .body(languageTranslationDTO);
    }

    /**
     * {@code PATCH  /language-translations/:id} : Partial updates given fields of an existing languageTranslation, field will ignore if it is null
     *
     * @param id the id of the languageTranslationDTO to save.
     * @param languageTranslationDTO the languageTranslationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated languageTranslationDTO,
     * or with status {@code 400 (Bad Request)} if the languageTranslationDTO is not valid,
     * or with status {@code 404 (Not Found)} if the languageTranslationDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the languageTranslationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<LanguageTranslationDTO> partialUpdateLanguageTranslation(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody LanguageTranslationDTO languageTranslationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update LanguageTranslation : {}, {}", id, languageTranslationDTO);
        if (languageTranslationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, languageTranslationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!languageTranslationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<LanguageTranslationDTO> result = languageTranslationService.partialUpdate(languageTranslationDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, languageTranslationDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /language-translations} : get all the Language Translations.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Language Translations in body.
     */
    @GetMapping("")
    public ResponseEntity<List<LanguageTranslationDTO>> getAllLanguageTranslations(
        LanguageTranslationCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get LanguageTranslations by criteria: {}", criteria);

        Page<LanguageTranslationDTO> page = languageTranslationQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /language-translations/count} : count all the languageTranslations.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countLanguageTranslations(LanguageTranslationCriteria criteria) {
        LOG.debug("REST request to count LanguageTranslations by criteria: {}", criteria);
        return ResponseEntity.ok().body(languageTranslationQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /language-translations/:id} : get the "id" languageTranslation.
     *
     * @param id the id of the languageTranslationDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the languageTranslationDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<LanguageTranslationDTO> getLanguageTranslation(@PathVariable("id") Long id) {
        LOG.debug("REST request to get LanguageTranslation : {}", id);
        Optional<LanguageTranslationDTO> languageTranslationDTO = languageTranslationService.findOne(id);
        return ResponseUtil.wrapOrNotFound(languageTranslationDTO);
    }

    /**
     * {@code DELETE  /language-translations/:id} : delete the "id" languageTranslation.
     *
     * @param id the id of the languageTranslationDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLanguageTranslation(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete LanguageTranslation : {}", id);
        languageTranslationService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
