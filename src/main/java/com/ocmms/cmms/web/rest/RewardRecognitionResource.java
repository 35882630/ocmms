package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.RewardRecognitionRepository;
import com.ocmms.cmms.service.RewardRecognitionQueryService;
import com.ocmms.cmms.service.RewardRecognitionService;
import com.ocmms.cmms.service.criteria.RewardRecognitionCriteria;
import com.ocmms.cmms.service.dto.RewardRecognitionDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.RewardRecognition}.
 */
@RestController
@RequestMapping("/api/reward-recognitions")
public class RewardRecognitionResource {

    private static final Logger LOG = LoggerFactory.getLogger(RewardRecognitionResource.class);

    private static final String ENTITY_NAME = "rewardRecognition";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final RewardRecognitionService rewardRecognitionService;

    private final RewardRecognitionRepository rewardRecognitionRepository;

    private final RewardRecognitionQueryService rewardRecognitionQueryService;

    public RewardRecognitionResource(
        RewardRecognitionService rewardRecognitionService,
        RewardRecognitionRepository rewardRecognitionRepository,
        RewardRecognitionQueryService rewardRecognitionQueryService
    ) {
        this.rewardRecognitionService = rewardRecognitionService;
        this.rewardRecognitionRepository = rewardRecognitionRepository;
        this.rewardRecognitionQueryService = rewardRecognitionQueryService;
    }

    /**
     * {@code POST  /reward-recognitions} : Create a new rewardRecognition.
     *
     * @param rewardRecognitionDTO the rewardRecognitionDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new rewardRecognitionDTO, or with status {@code 400 (Bad Request)} if the rewardRecognition already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<RewardRecognitionDTO> createRewardRecognition(@RequestBody RewardRecognitionDTO rewardRecognitionDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save RewardRecognition : {}", rewardRecognitionDTO);
        if (rewardRecognitionDTO.getId() != null) {
            throw new BadRequestAlertException("A new rewardRecognition cannot already have an ID", ENTITY_NAME, "idexists");
        }
        rewardRecognitionDTO = rewardRecognitionService.save(rewardRecognitionDTO);
        return ResponseEntity.created(new URI("/api/reward-recognitions/" + rewardRecognitionDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, rewardRecognitionDTO.getId().toString()))
            .body(rewardRecognitionDTO);
    }

    /**
     * {@code PUT  /reward-recognitions/:id} : Updates an existing rewardRecognition.
     *
     * @param id the id of the rewardRecognitionDTO to save.
     * @param rewardRecognitionDTO the rewardRecognitionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated rewardRecognitionDTO,
     * or with status {@code 400 (Bad Request)} if the rewardRecognitionDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the rewardRecognitionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<RewardRecognitionDTO> updateRewardRecognition(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody RewardRecognitionDTO rewardRecognitionDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update RewardRecognition : {}, {}", id, rewardRecognitionDTO);
        if (rewardRecognitionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, rewardRecognitionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!rewardRecognitionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        rewardRecognitionDTO = rewardRecognitionService.update(rewardRecognitionDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, rewardRecognitionDTO.getId().toString()))
            .body(rewardRecognitionDTO);
    }

    /**
     * {@code PATCH  /reward-recognitions/:id} : Partial updates given fields of an existing rewardRecognition, field will ignore if it is null
     *
     * @param id the id of the rewardRecognitionDTO to save.
     * @param rewardRecognitionDTO the rewardRecognitionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated rewardRecognitionDTO,
     * or with status {@code 400 (Bad Request)} if the rewardRecognitionDTO is not valid,
     * or with status {@code 404 (Not Found)} if the rewardRecognitionDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the rewardRecognitionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<RewardRecognitionDTO> partialUpdateRewardRecognition(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody RewardRecognitionDTO rewardRecognitionDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update RewardRecognition : {}, {}", id, rewardRecognitionDTO);
        if (rewardRecognitionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, rewardRecognitionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!rewardRecognitionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<RewardRecognitionDTO> result = rewardRecognitionService.partialUpdate(rewardRecognitionDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, rewardRecognitionDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /reward-recognitions} : get all the Reward Recognitions.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Reward Recognitions in body.
     */
    @GetMapping("")
    public ResponseEntity<List<RewardRecognitionDTO>> getAllRewardRecognitions(
        RewardRecognitionCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get RewardRecognitions by criteria: {}", criteria);

        Page<RewardRecognitionDTO> page = rewardRecognitionQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /reward-recognitions/count} : count all the rewardRecognitions.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countRewardRecognitions(RewardRecognitionCriteria criteria) {
        LOG.debug("REST request to count RewardRecognitions by criteria: {}", criteria);
        return ResponseEntity.ok().body(rewardRecognitionQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /reward-recognitions/:id} : get the "id" rewardRecognition.
     *
     * @param id the id of the rewardRecognitionDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the rewardRecognitionDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<RewardRecognitionDTO> getRewardRecognition(@PathVariable("id") Long id) {
        LOG.debug("REST request to get RewardRecognition : {}", id);
        Optional<RewardRecognitionDTO> rewardRecognitionDTO = rewardRecognitionService.findOne(id);
        return ResponseUtil.wrapOrNotFound(rewardRecognitionDTO);
    }

    /**
     * {@code DELETE  /reward-recognitions/:id} : delete the "id" rewardRecognition.
     *
     * @param id the id of the rewardRecognitionDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRewardRecognition(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete RewardRecognition : {}", id);
        rewardRecognitionService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
