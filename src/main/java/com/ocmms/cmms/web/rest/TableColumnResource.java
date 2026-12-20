package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.repository.TableColumnRepository;
import com.ocmms.cmms.service.TableColumnQueryService;
import com.ocmms.cmms.service.TableColumnService;
import com.ocmms.cmms.service.criteria.TableColumnCriteria;
import com.ocmms.cmms.service.dto.TableColumnDTO;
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
 * REST controller for managing {@link com.ocmms.cmms.domain.TableColumn}.
 */
@RestController
@RequestMapping("/api/table-columns")
public class TableColumnResource {

    private static final Logger LOG = LoggerFactory.getLogger(TableColumnResource.class);

    private static final String ENTITY_NAME = "tableColumn";

    @Value("${jhipster.clientApp.name:oCMMS}")
    private String applicationName;

    private final TableColumnService tableColumnService;

    private final TableColumnRepository tableColumnRepository;

    private final TableColumnQueryService tableColumnQueryService;

    public TableColumnResource(
        TableColumnService tableColumnService,
        TableColumnRepository tableColumnRepository,
        TableColumnQueryService tableColumnQueryService
    ) {
        this.tableColumnService = tableColumnService;
        this.tableColumnRepository = tableColumnRepository;
        this.tableColumnQueryService = tableColumnQueryService;
    }

    /**
     * {@code POST  /table-columns} : Create a new tableColumn.
     *
     * @param tableColumnDTO the tableColumnDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new tableColumnDTO, or with status {@code 400 (Bad Request)} if the tableColumn already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<TableColumnDTO> createTableColumn(@RequestBody TableColumnDTO tableColumnDTO) throws URISyntaxException {
        LOG.debug("REST request to save TableColumn : {}", tableColumnDTO);
        if (tableColumnDTO.getId() != null) {
            throw new BadRequestAlertException("A new tableColumn cannot already have an ID", ENTITY_NAME, "idexists");
        }
        tableColumnDTO = tableColumnService.save(tableColumnDTO);
        return ResponseEntity.created(new URI("/api/table-columns/" + tableColumnDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, tableColumnDTO.getId().toString()))
            .body(tableColumnDTO);
    }

    /**
     * {@code PUT  /table-columns/:id} : Updates an existing tableColumn.
     *
     * @param id the id of the tableColumnDTO to save.
     * @param tableColumnDTO the tableColumnDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated tableColumnDTO,
     * or with status {@code 400 (Bad Request)} if the tableColumnDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the tableColumnDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TableColumnDTO> updateTableColumn(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TableColumnDTO tableColumnDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update TableColumn : {}, {}", id, tableColumnDTO);
        if (tableColumnDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, tableColumnDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!tableColumnRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        tableColumnDTO = tableColumnService.update(tableColumnDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, tableColumnDTO.getId().toString()))
            .body(tableColumnDTO);
    }

    /**
     * {@code PATCH  /table-columns/:id} : Partial updates given fields of an existing tableColumn, field will ignore if it is null
     *
     * @param id the id of the tableColumnDTO to save.
     * @param tableColumnDTO the tableColumnDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated tableColumnDTO,
     * or with status {@code 400 (Bad Request)} if the tableColumnDTO is not valid,
     * or with status {@code 404 (Not Found)} if the tableColumnDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the tableColumnDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<TableColumnDTO> partialUpdateTableColumn(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TableColumnDTO tableColumnDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update TableColumn : {}, {}", id, tableColumnDTO);
        if (tableColumnDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, tableColumnDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!tableColumnRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TableColumnDTO> result = tableColumnService.partialUpdate(tableColumnDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, tableColumnDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /table-columns} : get all the Table Columns.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Table Columns in body.
     */
    @GetMapping("")
    public ResponseEntity<List<TableColumnDTO>> getAllTableColumns(
        TableColumnCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get TableColumns by criteria: {}", criteria);

        Page<TableColumnDTO> page = tableColumnQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /table-columns/count} : count all the tableColumns.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countTableColumns(TableColumnCriteria criteria) {
        LOG.debug("REST request to count TableColumns by criteria: {}", criteria);
        return ResponseEntity.ok().body(tableColumnQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /table-columns/:id} : get the "id" tableColumn.
     *
     * @param id the id of the tableColumnDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the tableColumnDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TableColumnDTO> getTableColumn(@PathVariable("id") Long id) {
        LOG.debug("REST request to get TableColumn : {}", id);
        Optional<TableColumnDTO> tableColumnDTO = tableColumnService.findOne(id);
        return ResponseUtil.wrapOrNotFound(tableColumnDTO);
    }

    /**
     * {@code DELETE  /table-columns/:id} : delete the "id" tableColumn.
     *
     * @param id the id of the tableColumnDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTableColumn(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete TableColumn : {}", id);
        tableColumnService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
