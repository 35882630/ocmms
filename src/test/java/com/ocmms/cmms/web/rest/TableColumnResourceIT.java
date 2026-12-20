package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.TableColumnAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.TableColumn;
import com.ocmms.cmms.repository.TableColumnRepository;
import com.ocmms.cmms.service.dto.TableColumnDTO;
import com.ocmms.cmms.service.mapper.TableColumnMapper;
import jakarta.persistence.EntityManager;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link TableColumnResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class TableColumnResourceIT {

    private static final String DEFAULT_ENTITY_ROUTE = "AAAAAAAAAA";
    private static final String UPDATED_ENTITY_ROUTE = "BBBBBBBBBB";

    private static final String DEFAULT_TABLE_NAME = "AAAAAAAAAA";
    private static final String UPDATED_TABLE_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_FIELD_NAME = "AAAAAAAAAA";
    private static final String UPDATED_FIELD_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_DISPLAY_FIELD = "AAAAAAAAAA";
    private static final String UPDATED_DISPLAY_FIELD = "BBBBBBBBBB";

    private static final String DEFAULT_SORT_FIELD = "AAAAAAAAAA";
    private static final String UPDATED_SORT_FIELD = "BBBBBBBBBB";

    private static final String DEFAULT_LABEL_KEY = "AAAAAAAAAA";
    private static final String UPDATED_LABEL_KEY = "BBBBBBBBBB";

    private static final Boolean DEFAULT_SORTABLE = false;
    private static final Boolean UPDATED_SORTABLE = true;

    private static final Boolean DEFAULT_DEFAULT_VISIBLE = false;
    private static final Boolean UPDATED_DEFAULT_VISIBLE = true;

    private static final Integer DEFAULT_WIDTH = 1;
    private static final Integer UPDATED_WIDTH = 2;
    private static final Integer SMALLER_WIDTH = 1 - 1;

    private static final Integer DEFAULT_DISPLAY_ORDER = 1;
    private static final Integer UPDATED_DISPLAY_ORDER = 2;
    private static final Integer SMALLER_DISPLAY_ORDER = 1 - 1;

    private static final String ENTITY_API_URL = "/api/table-columns";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TableColumnRepository tableColumnRepository;

    @Autowired
    private TableColumnMapper tableColumnMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTableColumnMockMvc;

    private TableColumn tableColumn;

    private TableColumn insertedTableColumn;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TableColumn createEntity() {
        return new TableColumn()
            .entityRoute(DEFAULT_ENTITY_ROUTE)
            .tableName(DEFAULT_TABLE_NAME)
            .fieldName(DEFAULT_FIELD_NAME)
            .displayField(DEFAULT_DISPLAY_FIELD)
            .sortField(DEFAULT_SORT_FIELD)
            .labelKey(DEFAULT_LABEL_KEY)
            .sortable(DEFAULT_SORTABLE)
            .defaultVisible(DEFAULT_DEFAULT_VISIBLE)
            .width(DEFAULT_WIDTH)
            .displayOrder(DEFAULT_DISPLAY_ORDER);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TableColumn createUpdatedEntity() {
        return new TableColumn()
            .entityRoute(UPDATED_ENTITY_ROUTE)
            .tableName(UPDATED_TABLE_NAME)
            .fieldName(UPDATED_FIELD_NAME)
            .displayField(UPDATED_DISPLAY_FIELD)
            .sortField(UPDATED_SORT_FIELD)
            .labelKey(UPDATED_LABEL_KEY)
            .sortable(UPDATED_SORTABLE)
            .defaultVisible(UPDATED_DEFAULT_VISIBLE)
            .width(UPDATED_WIDTH)
            .displayOrder(UPDATED_DISPLAY_ORDER);
    }

    @BeforeEach
    void initTest() {
        tableColumn = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedTableColumn != null) {
            tableColumnRepository.delete(insertedTableColumn);
            insertedTableColumn = null;
        }
    }

    @Test
    @Transactional
    void createTableColumn() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TableColumn
        TableColumnDTO tableColumnDTO = tableColumnMapper.toDto(tableColumn);
        var returnedTableColumnDTO = om.readValue(
            restTableColumnMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tableColumnDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TableColumnDTO.class
        );

        // Validate the TableColumn in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedTableColumn = tableColumnMapper.toEntity(returnedTableColumnDTO);
        assertTableColumnUpdatableFieldsEquals(returnedTableColumn, getPersistedTableColumn(returnedTableColumn));

        insertedTableColumn = returnedTableColumn;
    }

    @Test
    @Transactional
    void createTableColumnWithExistingId() throws Exception {
        // Create the TableColumn with an existing ID
        tableColumn.setId(1L);
        TableColumnDTO tableColumnDTO = tableColumnMapper.toDto(tableColumn);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTableColumnMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tableColumnDTO)))
            .andExpect(status().isBadRequest());

        // Validate the TableColumn in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllTableColumns() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList
        restTableColumnMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(tableColumn.getId().intValue())))
            .andExpect(jsonPath("$.[*].entityRoute").value(hasItem(DEFAULT_ENTITY_ROUTE)))
            .andExpect(jsonPath("$.[*].tableName").value(hasItem(DEFAULT_TABLE_NAME)))
            .andExpect(jsonPath("$.[*].fieldName").value(hasItem(DEFAULT_FIELD_NAME)))
            .andExpect(jsonPath("$.[*].displayField").value(hasItem(DEFAULT_DISPLAY_FIELD)))
            .andExpect(jsonPath("$.[*].sortField").value(hasItem(DEFAULT_SORT_FIELD)))
            .andExpect(jsonPath("$.[*].labelKey").value(hasItem(DEFAULT_LABEL_KEY)))
            .andExpect(jsonPath("$.[*].sortable").value(hasItem(DEFAULT_SORTABLE)))
            .andExpect(jsonPath("$.[*].defaultVisible").value(hasItem(DEFAULT_DEFAULT_VISIBLE)))
            .andExpect(jsonPath("$.[*].width").value(hasItem(DEFAULT_WIDTH)))
            .andExpect(jsonPath("$.[*].displayOrder").value(hasItem(DEFAULT_DISPLAY_ORDER)));
    }

    @Test
    @Transactional
    void getTableColumn() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get the tableColumn
        restTableColumnMockMvc
            .perform(get(ENTITY_API_URL_ID, tableColumn.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(tableColumn.getId().intValue()))
            .andExpect(jsonPath("$.entityRoute").value(DEFAULT_ENTITY_ROUTE))
            .andExpect(jsonPath("$.tableName").value(DEFAULT_TABLE_NAME))
            .andExpect(jsonPath("$.fieldName").value(DEFAULT_FIELD_NAME))
            .andExpect(jsonPath("$.displayField").value(DEFAULT_DISPLAY_FIELD))
            .andExpect(jsonPath("$.sortField").value(DEFAULT_SORT_FIELD))
            .andExpect(jsonPath("$.labelKey").value(DEFAULT_LABEL_KEY))
            .andExpect(jsonPath("$.sortable").value(DEFAULT_SORTABLE))
            .andExpect(jsonPath("$.defaultVisible").value(DEFAULT_DEFAULT_VISIBLE))
            .andExpect(jsonPath("$.width").value(DEFAULT_WIDTH))
            .andExpect(jsonPath("$.displayOrder").value(DEFAULT_DISPLAY_ORDER));
    }

    @Test
    @Transactional
    void getTableColumnsByIdFiltering() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        Long id = tableColumn.getId();

        defaultTableColumnFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultTableColumnFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultTableColumnFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllTableColumnsByEntityRouteIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where entityRoute equals to
        defaultTableColumnFiltering("entityRoute.equals=" + DEFAULT_ENTITY_ROUTE, "entityRoute.equals=" + UPDATED_ENTITY_ROUTE);
    }

    @Test
    @Transactional
    void getAllTableColumnsByEntityRouteIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where entityRoute in
        defaultTableColumnFiltering(
            "entityRoute.in=" + DEFAULT_ENTITY_ROUTE + "," + UPDATED_ENTITY_ROUTE,
            "entityRoute.in=" + UPDATED_ENTITY_ROUTE
        );
    }

    @Test
    @Transactional
    void getAllTableColumnsByEntityRouteIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where entityRoute is not null
        defaultTableColumnFiltering("entityRoute.specified=true", "entityRoute.specified=false");
    }

    @Test
    @Transactional
    void getAllTableColumnsByEntityRouteContainsSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where entityRoute contains
        defaultTableColumnFiltering("entityRoute.contains=" + DEFAULT_ENTITY_ROUTE, "entityRoute.contains=" + UPDATED_ENTITY_ROUTE);
    }

    @Test
    @Transactional
    void getAllTableColumnsByEntityRouteNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where entityRoute does not contain
        defaultTableColumnFiltering(
            "entityRoute.doesNotContain=" + UPDATED_ENTITY_ROUTE,
            "entityRoute.doesNotContain=" + DEFAULT_ENTITY_ROUTE
        );
    }

    @Test
    @Transactional
    void getAllTableColumnsByTableNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where tableName equals to
        defaultTableColumnFiltering("tableName.equals=" + DEFAULT_TABLE_NAME, "tableName.equals=" + UPDATED_TABLE_NAME);
    }

    @Test
    @Transactional
    void getAllTableColumnsByTableNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where tableName in
        defaultTableColumnFiltering("tableName.in=" + DEFAULT_TABLE_NAME + "," + UPDATED_TABLE_NAME, "tableName.in=" + UPDATED_TABLE_NAME);
    }

    @Test
    @Transactional
    void getAllTableColumnsByTableNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where tableName is not null
        defaultTableColumnFiltering("tableName.specified=true", "tableName.specified=false");
    }

    @Test
    @Transactional
    void getAllTableColumnsByTableNameContainsSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where tableName contains
        defaultTableColumnFiltering("tableName.contains=" + DEFAULT_TABLE_NAME, "tableName.contains=" + UPDATED_TABLE_NAME);
    }

    @Test
    @Transactional
    void getAllTableColumnsByTableNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where tableName does not contain
        defaultTableColumnFiltering("tableName.doesNotContain=" + UPDATED_TABLE_NAME, "tableName.doesNotContain=" + DEFAULT_TABLE_NAME);
    }

    @Test
    @Transactional
    void getAllTableColumnsByFieldNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where fieldName equals to
        defaultTableColumnFiltering("fieldName.equals=" + DEFAULT_FIELD_NAME, "fieldName.equals=" + UPDATED_FIELD_NAME);
    }

    @Test
    @Transactional
    void getAllTableColumnsByFieldNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where fieldName in
        defaultTableColumnFiltering("fieldName.in=" + DEFAULT_FIELD_NAME + "," + UPDATED_FIELD_NAME, "fieldName.in=" + UPDATED_FIELD_NAME);
    }

    @Test
    @Transactional
    void getAllTableColumnsByFieldNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where fieldName is not null
        defaultTableColumnFiltering("fieldName.specified=true", "fieldName.specified=false");
    }

    @Test
    @Transactional
    void getAllTableColumnsByFieldNameContainsSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where fieldName contains
        defaultTableColumnFiltering("fieldName.contains=" + DEFAULT_FIELD_NAME, "fieldName.contains=" + UPDATED_FIELD_NAME);
    }

    @Test
    @Transactional
    void getAllTableColumnsByFieldNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where fieldName does not contain
        defaultTableColumnFiltering("fieldName.doesNotContain=" + UPDATED_FIELD_NAME, "fieldName.doesNotContain=" + DEFAULT_FIELD_NAME);
    }

    @Test
    @Transactional
    void getAllTableColumnsByDisplayFieldIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where displayField equals to
        defaultTableColumnFiltering("displayField.equals=" + DEFAULT_DISPLAY_FIELD, "displayField.equals=" + UPDATED_DISPLAY_FIELD);
    }

    @Test
    @Transactional
    void getAllTableColumnsByDisplayFieldIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where displayField in
        defaultTableColumnFiltering(
            "displayField.in=" + DEFAULT_DISPLAY_FIELD + "," + UPDATED_DISPLAY_FIELD,
            "displayField.in=" + UPDATED_DISPLAY_FIELD
        );
    }

    @Test
    @Transactional
    void getAllTableColumnsByDisplayFieldIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where displayField is not null
        defaultTableColumnFiltering("displayField.specified=true", "displayField.specified=false");
    }

    @Test
    @Transactional
    void getAllTableColumnsByDisplayFieldContainsSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where displayField contains
        defaultTableColumnFiltering("displayField.contains=" + DEFAULT_DISPLAY_FIELD, "displayField.contains=" + UPDATED_DISPLAY_FIELD);
    }

    @Test
    @Transactional
    void getAllTableColumnsByDisplayFieldNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where displayField does not contain
        defaultTableColumnFiltering(
            "displayField.doesNotContain=" + UPDATED_DISPLAY_FIELD,
            "displayField.doesNotContain=" + DEFAULT_DISPLAY_FIELD
        );
    }

    @Test
    @Transactional
    void getAllTableColumnsBySortFieldIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where sortField equals to
        defaultTableColumnFiltering("sortField.equals=" + DEFAULT_SORT_FIELD, "sortField.equals=" + UPDATED_SORT_FIELD);
    }

    @Test
    @Transactional
    void getAllTableColumnsBySortFieldIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where sortField in
        defaultTableColumnFiltering("sortField.in=" + DEFAULT_SORT_FIELD + "," + UPDATED_SORT_FIELD, "sortField.in=" + UPDATED_SORT_FIELD);
    }

    @Test
    @Transactional
    void getAllTableColumnsBySortFieldIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where sortField is not null
        defaultTableColumnFiltering("sortField.specified=true", "sortField.specified=false");
    }

    @Test
    @Transactional
    void getAllTableColumnsBySortFieldContainsSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where sortField contains
        defaultTableColumnFiltering("sortField.contains=" + DEFAULT_SORT_FIELD, "sortField.contains=" + UPDATED_SORT_FIELD);
    }

    @Test
    @Transactional
    void getAllTableColumnsBySortFieldNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where sortField does not contain
        defaultTableColumnFiltering("sortField.doesNotContain=" + UPDATED_SORT_FIELD, "sortField.doesNotContain=" + DEFAULT_SORT_FIELD);
    }

    @Test
    @Transactional
    void getAllTableColumnsByLabelKeyIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where labelKey equals to
        defaultTableColumnFiltering("labelKey.equals=" + DEFAULT_LABEL_KEY, "labelKey.equals=" + UPDATED_LABEL_KEY);
    }

    @Test
    @Transactional
    void getAllTableColumnsByLabelKeyIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where labelKey in
        defaultTableColumnFiltering("labelKey.in=" + DEFAULT_LABEL_KEY + "," + UPDATED_LABEL_KEY, "labelKey.in=" + UPDATED_LABEL_KEY);
    }

    @Test
    @Transactional
    void getAllTableColumnsByLabelKeyIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where labelKey is not null
        defaultTableColumnFiltering("labelKey.specified=true", "labelKey.specified=false");
    }

    @Test
    @Transactional
    void getAllTableColumnsByLabelKeyContainsSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where labelKey contains
        defaultTableColumnFiltering("labelKey.contains=" + DEFAULT_LABEL_KEY, "labelKey.contains=" + UPDATED_LABEL_KEY);
    }

    @Test
    @Transactional
    void getAllTableColumnsByLabelKeyNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where labelKey does not contain
        defaultTableColumnFiltering("labelKey.doesNotContain=" + UPDATED_LABEL_KEY, "labelKey.doesNotContain=" + DEFAULT_LABEL_KEY);
    }

    @Test
    @Transactional
    void getAllTableColumnsBySortableIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where sortable equals to
        defaultTableColumnFiltering("sortable.equals=" + DEFAULT_SORTABLE, "sortable.equals=" + UPDATED_SORTABLE);
    }

    @Test
    @Transactional
    void getAllTableColumnsBySortableIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where sortable in
        defaultTableColumnFiltering("sortable.in=" + DEFAULT_SORTABLE + "," + UPDATED_SORTABLE, "sortable.in=" + UPDATED_SORTABLE);
    }

    @Test
    @Transactional
    void getAllTableColumnsBySortableIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where sortable is not null
        defaultTableColumnFiltering("sortable.specified=true", "sortable.specified=false");
    }

    @Test
    @Transactional
    void getAllTableColumnsByDefaultVisibleIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where defaultVisible equals to
        defaultTableColumnFiltering("defaultVisible.equals=" + DEFAULT_DEFAULT_VISIBLE, "defaultVisible.equals=" + UPDATED_DEFAULT_VISIBLE);
    }

    @Test
    @Transactional
    void getAllTableColumnsByDefaultVisibleIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where defaultVisible in
        defaultTableColumnFiltering(
            "defaultVisible.in=" + DEFAULT_DEFAULT_VISIBLE + "," + UPDATED_DEFAULT_VISIBLE,
            "defaultVisible.in=" + UPDATED_DEFAULT_VISIBLE
        );
    }

    @Test
    @Transactional
    void getAllTableColumnsByDefaultVisibleIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where defaultVisible is not null
        defaultTableColumnFiltering("defaultVisible.specified=true", "defaultVisible.specified=false");
    }

    @Test
    @Transactional
    void getAllTableColumnsByWidthIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where width equals to
        defaultTableColumnFiltering("width.equals=" + DEFAULT_WIDTH, "width.equals=" + UPDATED_WIDTH);
    }

    @Test
    @Transactional
    void getAllTableColumnsByWidthIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where width in
        defaultTableColumnFiltering("width.in=" + DEFAULT_WIDTH + "," + UPDATED_WIDTH, "width.in=" + UPDATED_WIDTH);
    }

    @Test
    @Transactional
    void getAllTableColumnsByWidthIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where width is not null
        defaultTableColumnFiltering("width.specified=true", "width.specified=false");
    }

    @Test
    @Transactional
    void getAllTableColumnsByWidthIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where width is greater than or equal to
        defaultTableColumnFiltering("width.greaterThanOrEqual=" + DEFAULT_WIDTH, "width.greaterThanOrEqual=" + UPDATED_WIDTH);
    }

    @Test
    @Transactional
    void getAllTableColumnsByWidthIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where width is less than or equal to
        defaultTableColumnFiltering("width.lessThanOrEqual=" + DEFAULT_WIDTH, "width.lessThanOrEqual=" + SMALLER_WIDTH);
    }

    @Test
    @Transactional
    void getAllTableColumnsByWidthIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where width is less than
        defaultTableColumnFiltering("width.lessThan=" + UPDATED_WIDTH, "width.lessThan=" + DEFAULT_WIDTH);
    }

    @Test
    @Transactional
    void getAllTableColumnsByWidthIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where width is greater than
        defaultTableColumnFiltering("width.greaterThan=" + SMALLER_WIDTH, "width.greaterThan=" + DEFAULT_WIDTH);
    }

    @Test
    @Transactional
    void getAllTableColumnsByDisplayOrderIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where displayOrder equals to
        defaultTableColumnFiltering("displayOrder.equals=" + DEFAULT_DISPLAY_ORDER, "displayOrder.equals=" + UPDATED_DISPLAY_ORDER);
    }

    @Test
    @Transactional
    void getAllTableColumnsByDisplayOrderIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where displayOrder in
        defaultTableColumnFiltering(
            "displayOrder.in=" + DEFAULT_DISPLAY_ORDER + "," + UPDATED_DISPLAY_ORDER,
            "displayOrder.in=" + UPDATED_DISPLAY_ORDER
        );
    }

    @Test
    @Transactional
    void getAllTableColumnsByDisplayOrderIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where displayOrder is not null
        defaultTableColumnFiltering("displayOrder.specified=true", "displayOrder.specified=false");
    }

    @Test
    @Transactional
    void getAllTableColumnsByDisplayOrderIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where displayOrder is greater than or equal to
        defaultTableColumnFiltering(
            "displayOrder.greaterThanOrEqual=" + DEFAULT_DISPLAY_ORDER,
            "displayOrder.greaterThanOrEqual=" + UPDATED_DISPLAY_ORDER
        );
    }

    @Test
    @Transactional
    void getAllTableColumnsByDisplayOrderIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where displayOrder is less than or equal to
        defaultTableColumnFiltering(
            "displayOrder.lessThanOrEqual=" + DEFAULT_DISPLAY_ORDER,
            "displayOrder.lessThanOrEqual=" + SMALLER_DISPLAY_ORDER
        );
    }

    @Test
    @Transactional
    void getAllTableColumnsByDisplayOrderIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where displayOrder is less than
        defaultTableColumnFiltering("displayOrder.lessThan=" + UPDATED_DISPLAY_ORDER, "displayOrder.lessThan=" + DEFAULT_DISPLAY_ORDER);
    }

    @Test
    @Transactional
    void getAllTableColumnsByDisplayOrderIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        // Get all the tableColumnList where displayOrder is greater than
        defaultTableColumnFiltering(
            "displayOrder.greaterThan=" + SMALLER_DISPLAY_ORDER,
            "displayOrder.greaterThan=" + DEFAULT_DISPLAY_ORDER
        );
    }

    private void defaultTableColumnFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultTableColumnShouldBeFound(shouldBeFound);
        defaultTableColumnShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultTableColumnShouldBeFound(String filter) throws Exception {
        restTableColumnMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(tableColumn.getId().intValue())))
            .andExpect(jsonPath("$.[*].entityRoute").value(hasItem(DEFAULT_ENTITY_ROUTE)))
            .andExpect(jsonPath("$.[*].tableName").value(hasItem(DEFAULT_TABLE_NAME)))
            .andExpect(jsonPath("$.[*].fieldName").value(hasItem(DEFAULT_FIELD_NAME)))
            .andExpect(jsonPath("$.[*].displayField").value(hasItem(DEFAULT_DISPLAY_FIELD)))
            .andExpect(jsonPath("$.[*].sortField").value(hasItem(DEFAULT_SORT_FIELD)))
            .andExpect(jsonPath("$.[*].labelKey").value(hasItem(DEFAULT_LABEL_KEY)))
            .andExpect(jsonPath("$.[*].sortable").value(hasItem(DEFAULT_SORTABLE)))
            .andExpect(jsonPath("$.[*].defaultVisible").value(hasItem(DEFAULT_DEFAULT_VISIBLE)))
            .andExpect(jsonPath("$.[*].width").value(hasItem(DEFAULT_WIDTH)))
            .andExpect(jsonPath("$.[*].displayOrder").value(hasItem(DEFAULT_DISPLAY_ORDER)));

        // Check, that the count call also returns 1
        restTableColumnMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultTableColumnShouldNotBeFound(String filter) throws Exception {
        restTableColumnMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restTableColumnMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingTableColumn() throws Exception {
        // Get the tableColumn
        restTableColumnMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTableColumn() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tableColumn
        TableColumn updatedTableColumn = tableColumnRepository.findById(tableColumn.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTableColumn are not directly saved in db
        em.detach(updatedTableColumn);
        updatedTableColumn
            .entityRoute(UPDATED_ENTITY_ROUTE)
            .tableName(UPDATED_TABLE_NAME)
            .fieldName(UPDATED_FIELD_NAME)
            .displayField(UPDATED_DISPLAY_FIELD)
            .sortField(UPDATED_SORT_FIELD)
            .labelKey(UPDATED_LABEL_KEY)
            .sortable(UPDATED_SORTABLE)
            .defaultVisible(UPDATED_DEFAULT_VISIBLE)
            .width(UPDATED_WIDTH)
            .displayOrder(UPDATED_DISPLAY_ORDER);
        TableColumnDTO tableColumnDTO = tableColumnMapper.toDto(updatedTableColumn);

        restTableColumnMockMvc
            .perform(
                put(ENTITY_API_URL_ID, tableColumnDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tableColumnDTO))
            )
            .andExpect(status().isOk());

        // Validate the TableColumn in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTableColumnToMatchAllProperties(updatedTableColumn);
    }

    @Test
    @Transactional
    void putNonExistingTableColumn() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tableColumn.setId(longCount.incrementAndGet());

        // Create the TableColumn
        TableColumnDTO tableColumnDTO = tableColumnMapper.toDto(tableColumn);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTableColumnMockMvc
            .perform(
                put(ENTITY_API_URL_ID, tableColumnDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tableColumnDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TableColumn in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTableColumn() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tableColumn.setId(longCount.incrementAndGet());

        // Create the TableColumn
        TableColumnDTO tableColumnDTO = tableColumnMapper.toDto(tableColumn);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTableColumnMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tableColumnDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TableColumn in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTableColumn() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tableColumn.setId(longCount.incrementAndGet());

        // Create the TableColumn
        TableColumnDTO tableColumnDTO = tableColumnMapper.toDto(tableColumn);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTableColumnMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tableColumnDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TableColumn in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTableColumnWithPatch() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tableColumn using partial update
        TableColumn partialUpdatedTableColumn = new TableColumn();
        partialUpdatedTableColumn.setId(tableColumn.getId());

        partialUpdatedTableColumn.fieldName(UPDATED_FIELD_NAME).labelKey(UPDATED_LABEL_KEY).sortable(UPDATED_SORTABLE).width(UPDATED_WIDTH);

        restTableColumnMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTableColumn.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTableColumn))
            )
            .andExpect(status().isOk());

        // Validate the TableColumn in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTableColumnUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTableColumn, tableColumn),
            getPersistedTableColumn(tableColumn)
        );
    }

    @Test
    @Transactional
    void fullUpdateTableColumnWithPatch() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tableColumn using partial update
        TableColumn partialUpdatedTableColumn = new TableColumn();
        partialUpdatedTableColumn.setId(tableColumn.getId());

        partialUpdatedTableColumn
            .entityRoute(UPDATED_ENTITY_ROUTE)
            .tableName(UPDATED_TABLE_NAME)
            .fieldName(UPDATED_FIELD_NAME)
            .displayField(UPDATED_DISPLAY_FIELD)
            .sortField(UPDATED_SORT_FIELD)
            .labelKey(UPDATED_LABEL_KEY)
            .sortable(UPDATED_SORTABLE)
            .defaultVisible(UPDATED_DEFAULT_VISIBLE)
            .width(UPDATED_WIDTH)
            .displayOrder(UPDATED_DISPLAY_ORDER);

        restTableColumnMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTableColumn.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTableColumn))
            )
            .andExpect(status().isOk());

        // Validate the TableColumn in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTableColumnUpdatableFieldsEquals(partialUpdatedTableColumn, getPersistedTableColumn(partialUpdatedTableColumn));
    }

    @Test
    @Transactional
    void patchNonExistingTableColumn() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tableColumn.setId(longCount.incrementAndGet());

        // Create the TableColumn
        TableColumnDTO tableColumnDTO = tableColumnMapper.toDto(tableColumn);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTableColumnMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, tableColumnDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(tableColumnDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TableColumn in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTableColumn() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tableColumn.setId(longCount.incrementAndGet());

        // Create the TableColumn
        TableColumnDTO tableColumnDTO = tableColumnMapper.toDto(tableColumn);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTableColumnMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(tableColumnDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TableColumn in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTableColumn() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tableColumn.setId(longCount.incrementAndGet());

        // Create the TableColumn
        TableColumnDTO tableColumnDTO = tableColumnMapper.toDto(tableColumn);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTableColumnMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(tableColumnDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TableColumn in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTableColumn() throws Exception {
        // Initialize the database
        insertedTableColumn = tableColumnRepository.saveAndFlush(tableColumn);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the tableColumn
        restTableColumnMockMvc
            .perform(delete(ENTITY_API_URL_ID, tableColumn.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return tableColumnRepository.count();
    }

    protected void assertIncrementedRepositoryCount(long countBefore) {
        assertThat(countBefore + 1).isEqualTo(getRepositoryCount());
    }

    protected void assertDecrementedRepositoryCount(long countBefore) {
        assertThat(countBefore - 1).isEqualTo(getRepositoryCount());
    }

    protected void assertSameRepositoryCount(long countBefore) {
        assertThat(countBefore).isEqualTo(getRepositoryCount());
    }

    protected TableColumn getPersistedTableColumn(TableColumn tableColumn) {
        return tableColumnRepository.findById(tableColumn.getId()).orElseThrow();
    }

    protected void assertPersistedTableColumnToMatchAllProperties(TableColumn expectedTableColumn) {
        assertTableColumnAllPropertiesEquals(expectedTableColumn, getPersistedTableColumn(expectedTableColumn));
    }

    protected void assertPersistedTableColumnToMatchUpdatableProperties(TableColumn expectedTableColumn) {
        assertTableColumnAllUpdatablePropertiesEquals(expectedTableColumn, getPersistedTableColumn(expectedTableColumn));
    }
}
