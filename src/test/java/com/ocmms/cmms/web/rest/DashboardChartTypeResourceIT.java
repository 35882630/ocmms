package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.DashboardChartTypeAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.DashboardChartType;
import com.ocmms.cmms.repository.DashboardChartTypeRepository;
import com.ocmms.cmms.service.dto.DashboardChartTypeDTO;
import com.ocmms.cmms.service.mapper.DashboardChartTypeMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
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
 * Integration tests for the {@link DashboardChartTypeResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class DashboardChartTypeResourceIT {

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/dashboard-chart-types";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private DashboardChartTypeRepository dashboardChartTypeRepository;

    @Autowired
    private DashboardChartTypeMapper dashboardChartTypeMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restDashboardChartTypeMockMvc;

    private DashboardChartType dashboardChartType;

    private DashboardChartType insertedDashboardChartType;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DashboardChartType createEntity() {
        return new DashboardChartType()
            .code(DEFAULT_CODE)
            .description(DEFAULT_DESCRIPTION)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DashboardChartType createUpdatedEntity() {
        return new DashboardChartType()
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        dashboardChartType = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedDashboardChartType != null) {
            dashboardChartTypeRepository.delete(insertedDashboardChartType);
            insertedDashboardChartType = null;
        }
    }

    @Test
    @Transactional
    void createDashboardChartType() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the DashboardChartType
        DashboardChartTypeDTO dashboardChartTypeDTO = dashboardChartTypeMapper.toDto(dashboardChartType);
        var returnedDashboardChartTypeDTO = om.readValue(
            restDashboardChartTypeMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(dashboardChartTypeDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            DashboardChartTypeDTO.class
        );

        // Validate the DashboardChartType in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedDashboardChartType = dashboardChartTypeMapper.toEntity(returnedDashboardChartTypeDTO);
        assertDashboardChartTypeUpdatableFieldsEquals(
            returnedDashboardChartType,
            getPersistedDashboardChartType(returnedDashboardChartType)
        );

        insertedDashboardChartType = returnedDashboardChartType;
    }

    @Test
    @Transactional
    void createDashboardChartTypeWithExistingId() throws Exception {
        // Create the DashboardChartType with an existing ID
        dashboardChartType.setId(1L);
        DashboardChartTypeDTO dashboardChartTypeDTO = dashboardChartTypeMapper.toDto(dashboardChartType);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restDashboardChartTypeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(dashboardChartTypeDTO)))
            .andExpect(status().isBadRequest());

        // Validate the DashboardChartType in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllDashboardChartTypes() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        // Get all the dashboardChartTypeList
        restDashboardChartTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(dashboardChartType.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getDashboardChartType() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        // Get the dashboardChartType
        restDashboardChartTypeMockMvc
            .perform(get(ENTITY_API_URL_ID, dashboardChartType.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(dashboardChartType.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getDashboardChartTypesByIdFiltering() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        Long id = dashboardChartType.getId();

        defaultDashboardChartTypeFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultDashboardChartTypeFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultDashboardChartTypeFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllDashboardChartTypesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        // Get all the dashboardChartTypeList where code equals to
        defaultDashboardChartTypeFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllDashboardChartTypesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        // Get all the dashboardChartTypeList where code in
        defaultDashboardChartTypeFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllDashboardChartTypesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        // Get all the dashboardChartTypeList where code is not null
        defaultDashboardChartTypeFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardChartTypesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        // Get all the dashboardChartTypeList where code contains
        defaultDashboardChartTypeFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllDashboardChartTypesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        // Get all the dashboardChartTypeList where code does not contain
        defaultDashboardChartTypeFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllDashboardChartTypesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        // Get all the dashboardChartTypeList where description equals to
        defaultDashboardChartTypeFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllDashboardChartTypesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        // Get all the dashboardChartTypeList where description in
        defaultDashboardChartTypeFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllDashboardChartTypesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        // Get all the dashboardChartTypeList where description is not null
        defaultDashboardChartTypeFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardChartTypesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        // Get all the dashboardChartTypeList where description contains
        defaultDashboardChartTypeFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllDashboardChartTypesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        // Get all the dashboardChartTypeList where description does not contain
        defaultDashboardChartTypeFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllDashboardChartTypesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        // Get all the dashboardChartTypeList where createdBy equals to
        defaultDashboardChartTypeFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllDashboardChartTypesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        // Get all the dashboardChartTypeList where createdBy in
        defaultDashboardChartTypeFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllDashboardChartTypesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        // Get all the dashboardChartTypeList where createdBy is not null
        defaultDashboardChartTypeFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardChartTypesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        // Get all the dashboardChartTypeList where createdBy contains
        defaultDashboardChartTypeFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllDashboardChartTypesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        // Get all the dashboardChartTypeList where createdBy does not contain
        defaultDashboardChartTypeFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllDashboardChartTypesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        // Get all the dashboardChartTypeList where createdDate equals to
        defaultDashboardChartTypeFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllDashboardChartTypesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        // Get all the dashboardChartTypeList where createdDate in
        defaultDashboardChartTypeFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllDashboardChartTypesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        // Get all the dashboardChartTypeList where createdDate is not null
        defaultDashboardChartTypeFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardChartTypesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        // Get all the dashboardChartTypeList where lastModifiedBy equals to
        defaultDashboardChartTypeFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllDashboardChartTypesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        // Get all the dashboardChartTypeList where lastModifiedBy in
        defaultDashboardChartTypeFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllDashboardChartTypesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        // Get all the dashboardChartTypeList where lastModifiedBy is not null
        defaultDashboardChartTypeFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardChartTypesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        // Get all the dashboardChartTypeList where lastModifiedBy contains
        defaultDashboardChartTypeFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllDashboardChartTypesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        // Get all the dashboardChartTypeList where lastModifiedBy does not contain
        defaultDashboardChartTypeFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllDashboardChartTypesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        // Get all the dashboardChartTypeList where lastModifiedDate equals to
        defaultDashboardChartTypeFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllDashboardChartTypesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        // Get all the dashboardChartTypeList where lastModifiedDate in
        defaultDashboardChartTypeFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllDashboardChartTypesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        // Get all the dashboardChartTypeList where lastModifiedDate is not null
        defaultDashboardChartTypeFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultDashboardChartTypeFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultDashboardChartTypeShouldBeFound(shouldBeFound);
        defaultDashboardChartTypeShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultDashboardChartTypeShouldBeFound(String filter) throws Exception {
        restDashboardChartTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(dashboardChartType.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restDashboardChartTypeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultDashboardChartTypeShouldNotBeFound(String filter) throws Exception {
        restDashboardChartTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restDashboardChartTypeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingDashboardChartType() throws Exception {
        // Get the dashboardChartType
        restDashboardChartTypeMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingDashboardChartType() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the dashboardChartType
        DashboardChartType updatedDashboardChartType = dashboardChartTypeRepository.findById(dashboardChartType.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedDashboardChartType are not directly saved in db
        em.detach(updatedDashboardChartType);
        updatedDashboardChartType
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        DashboardChartTypeDTO dashboardChartTypeDTO = dashboardChartTypeMapper.toDto(updatedDashboardChartType);

        restDashboardChartTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, dashboardChartTypeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(dashboardChartTypeDTO))
            )
            .andExpect(status().isOk());

        // Validate the DashboardChartType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedDashboardChartTypeToMatchAllProperties(updatedDashboardChartType);
    }

    @Test
    @Transactional
    void putNonExistingDashboardChartType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardChartType.setId(longCount.incrementAndGet());

        // Create the DashboardChartType
        DashboardChartTypeDTO dashboardChartTypeDTO = dashboardChartTypeMapper.toDto(dashboardChartType);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDashboardChartTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, dashboardChartTypeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(dashboardChartTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DashboardChartType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchDashboardChartType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardChartType.setId(longCount.incrementAndGet());

        // Create the DashboardChartType
        DashboardChartTypeDTO dashboardChartTypeDTO = dashboardChartTypeMapper.toDto(dashboardChartType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDashboardChartTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(dashboardChartTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DashboardChartType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamDashboardChartType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardChartType.setId(longCount.incrementAndGet());

        // Create the DashboardChartType
        DashboardChartTypeDTO dashboardChartTypeDTO = dashboardChartTypeMapper.toDto(dashboardChartType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDashboardChartTypeMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(dashboardChartTypeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DashboardChartType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateDashboardChartTypeWithPatch() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the dashboardChartType using partial update
        DashboardChartType partialUpdatedDashboardChartType = new DashboardChartType();
        partialUpdatedDashboardChartType.setId(dashboardChartType.getId());

        partialUpdatedDashboardChartType.code(UPDATED_CODE).lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restDashboardChartTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDashboardChartType.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDashboardChartType))
            )
            .andExpect(status().isOk());

        // Validate the DashboardChartType in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDashboardChartTypeUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedDashboardChartType, dashboardChartType),
            getPersistedDashboardChartType(dashboardChartType)
        );
    }

    @Test
    @Transactional
    void fullUpdateDashboardChartTypeWithPatch() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the dashboardChartType using partial update
        DashboardChartType partialUpdatedDashboardChartType = new DashboardChartType();
        partialUpdatedDashboardChartType.setId(dashboardChartType.getId());

        partialUpdatedDashboardChartType
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restDashboardChartTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDashboardChartType.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDashboardChartType))
            )
            .andExpect(status().isOk());

        // Validate the DashboardChartType in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDashboardChartTypeUpdatableFieldsEquals(
            partialUpdatedDashboardChartType,
            getPersistedDashboardChartType(partialUpdatedDashboardChartType)
        );
    }

    @Test
    @Transactional
    void patchNonExistingDashboardChartType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardChartType.setId(longCount.incrementAndGet());

        // Create the DashboardChartType
        DashboardChartTypeDTO dashboardChartTypeDTO = dashboardChartTypeMapper.toDto(dashboardChartType);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDashboardChartTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, dashboardChartTypeDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(dashboardChartTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DashboardChartType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchDashboardChartType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardChartType.setId(longCount.incrementAndGet());

        // Create the DashboardChartType
        DashboardChartTypeDTO dashboardChartTypeDTO = dashboardChartTypeMapper.toDto(dashboardChartType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDashboardChartTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(dashboardChartTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DashboardChartType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamDashboardChartType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardChartType.setId(longCount.incrementAndGet());

        // Create the DashboardChartType
        DashboardChartTypeDTO dashboardChartTypeDTO = dashboardChartTypeMapper.toDto(dashboardChartType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDashboardChartTypeMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(dashboardChartTypeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DashboardChartType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteDashboardChartType() throws Exception {
        // Initialize the database
        insertedDashboardChartType = dashboardChartTypeRepository.saveAndFlush(dashboardChartType);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the dashboardChartType
        restDashboardChartTypeMockMvc
            .perform(delete(ENTITY_API_URL_ID, dashboardChartType.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return dashboardChartTypeRepository.count();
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

    protected DashboardChartType getPersistedDashboardChartType(DashboardChartType dashboardChartType) {
        return dashboardChartTypeRepository.findById(dashboardChartType.getId()).orElseThrow();
    }

    protected void assertPersistedDashboardChartTypeToMatchAllProperties(DashboardChartType expectedDashboardChartType) {
        assertDashboardChartTypeAllPropertiesEquals(expectedDashboardChartType, getPersistedDashboardChartType(expectedDashboardChartType));
    }

    protected void assertPersistedDashboardChartTypeToMatchUpdatableProperties(DashboardChartType expectedDashboardChartType) {
        assertDashboardChartTypeAllUpdatablePropertiesEquals(
            expectedDashboardChartType,
            getPersistedDashboardChartType(expectedDashboardChartType)
        );
    }
}
