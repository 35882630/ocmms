package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.AccessMemberRepository;
import com.ocmms.cmms.service.AccessMemberQueryService;
import com.ocmms.cmms.service.AccessMemberService;
import com.ocmms.cmms.service.criteria.AccessMemberCriteria;
import com.ocmms.cmms.service.dto.AccessMemberDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.AccessMember}.
 */
@RestController
@RequestMapping("/api/access-members")
public class AccessMemberResource {

    private static final Logger LOG = LoggerFactory.getLogger(AccessMemberResource.class);

    private static final String ENTITY_NAME = "accessMember";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final AccessMemberService accessMemberService;

    private final AccessMemberRepository accessMemberRepository;

    private final AccessMemberQueryService accessMemberQueryService;

    public AccessMemberResource(
        AccessMemberService accessMemberService,
        AccessMemberRepository accessMemberRepository,
        AccessMemberQueryService accessMemberQueryService
    ) {
        this.accessMemberService = accessMemberService;
        this.accessMemberRepository = accessMemberRepository;
        this.accessMemberQueryService = accessMemberQueryService;
    }

    /**
     * {@code POST  /access-members} : Create a new accessMember.
     *
     * @param accessMemberDTO the accessMemberDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new accessMemberDTO, or with status {@code 400 (Bad Request)} if the accessMember already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<AccessMemberDTO> createAccessMember(@RequestBody AccessMemberDTO accessMemberDTO) throws URISyntaxException {
        LOG.debug("REST request to save AccessMember : {}", accessMemberDTO);
        if (accessMemberDTO.getId() != null) {
            throw new BadRequestAlertException("A new accessMember cannot already have an ID", ENTITY_NAME, "idexists");
        }
        accessMemberDTO = accessMemberService.save(accessMemberDTO);
        return ResponseEntity.created(new URI("/api/access-members/" + accessMemberDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, accessMemberDTO.getId().toString()))
            .body(accessMemberDTO);
    }

    /**
     * {@code PUT  /access-members/:id} : Updates an existing accessMember.
     *
     * @param id the id of the accessMemberDTO to save.
     * @param accessMemberDTO the accessMemberDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated accessMemberDTO,
     * or with status {@code 400 (Bad Request)} if the accessMemberDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the accessMemberDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<AccessMemberDTO> updateAccessMember(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody AccessMemberDTO accessMemberDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update AccessMember : {}, {}", id, accessMemberDTO);
        if (accessMemberDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, accessMemberDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!accessMemberRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        accessMemberDTO = accessMemberService.update(accessMemberDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, accessMemberDTO.getId().toString()))
            .body(accessMemberDTO);
    }

    /**
     * {@code PATCH  /access-members/:id} : Partial updates given fields of an existing accessMember, field will ignore if it is null
     *
     * @param id the id of the accessMemberDTO to save.
     * @param accessMemberDTO the accessMemberDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated accessMemberDTO,
     * or with status {@code 400 (Bad Request)} if the accessMemberDTO is not valid,
     * or with status {@code 404 (Not Found)} if the accessMemberDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the accessMemberDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<AccessMemberDTO> partialUpdateAccessMember(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody AccessMemberDTO accessMemberDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update AccessMember : {}, {}", id, accessMemberDTO);
        if (accessMemberDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, accessMemberDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!accessMemberRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AccessMemberDTO> result = accessMemberService.partialUpdate(accessMemberDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, accessMemberDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /access-members} : get all the Access Members.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Access Members in body.
     */
    @GetMapping("")
    public ResponseEntity<List<AccessMemberDTO>> getAllAccessMembers(
        AccessMemberCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get AccessMembers by criteria: {}", criteria);

        Page<AccessMemberDTO> page = accessMemberQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /access-members/count} : count all the accessMembers.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countAccessMembers(AccessMemberCriteria criteria) {
        LOG.debug("REST request to count AccessMembers by criteria: {}", criteria);
        return ResponseEntity.ok().body(accessMemberQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /access-members/:id} : get the "id" accessMember.
     *
     * @param id the id of the accessMemberDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the accessMemberDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<AccessMemberDTO> getAccessMember(@PathVariable("id") Long id) {
        LOG.debug("REST request to get AccessMember : {}", id);
        Optional<AccessMemberDTO> accessMemberDTO = accessMemberService.findOne(id);
        return ResponseUtil.wrapOrNotFound(accessMemberDTO);
    }

    /**
     * {@code DELETE  /access-members/:id} : delete the "id" accessMember.
     *
     * @param id the id of the accessMemberDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccessMember(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete AccessMember : {}", id);
        accessMemberService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
