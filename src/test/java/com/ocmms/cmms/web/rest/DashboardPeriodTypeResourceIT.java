package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.DashboardPeriodTypeAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.DashboardPeriodType;
import com.ocmms.cmms.repository.DashboardPeriodTypeRepository;
import com.ocmms.cmms.service.dto.DashboardPeriodTypeDTO;
import com.ocmms.cmms.service.mapper.DashboardPeriodTypeMapper;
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
 * Integration tests for the {@link DashboardPeriodTypeResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class DashboardPeriodTypeResourceIT {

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

    private static final String ENTITY_API_URL = "/api/dashboard-period-types";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private DashboardPeriodTypeRepository dashboardPeriodTypeRepository;

    @Autowired
    private DashboardPeriodTypeMapper dashboardPeriodTypeMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restDashboardPeriodTypeMockMvc;

    private DashboardPeriodType dashboardPeriodType;

    private DashboardPeriodType insertedDashboardPeriodType;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DashboardPeriodType createEntity() {
        return new DashboardPeriodType()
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
    public static DashboardPeriodType createUpdatedEntity() {
        return new DashboardPeriodType()
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        dashboardPeriodType = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedDashboardPeriodType != null) {
            dashboardPeriodTypeRepository.delete(insertedDashboardPeriodType);
            insertedDashboardPeriodType = null;
        }
    }

    @Test
    @Transactional
    void createDashboardPeriodType() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the DashboardPeriodType
        DashboardPeriodTypeDTO dashboardPeriodTypeDTO = dashboardPeriodTypeMapper.toDto(dashboardPeriodType);
        var returnedDashboardPeriodTypeDTO = om.readValue(
            restDashboardPeriodTypeMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(dashboardPeriodTypeDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            DashboardPeriodTypeDTO.class
        );

        // Validate the DashboardPeriodType in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedDashboardPeriodType = dashboardPeriodTypeMapper.toEntity(returnedDashboardPeriodTypeDTO);
        assertDashboardPeriodTypeUpdatableFieldsEquals(
            returnedDashboardPeriodType,
            getPersistedDashboardPeriodType(returnedDashboardPeriodType)
        );

        insertedDashboardPeriodType = returnedDashboardPeriodType;
    }

    @Test
    @Transactional
    void createDashboardPeriodTypeWithExistingId() throws Exception {
        // Create the DashboardPeriodType with an existing ID
        dashboardPeriodType.setId(1L);
        DashboardPeriodTypeDTO dashboardPeriodTypeDTO = dashboardPeriodTypeMapper.toDto(dashboardPeriodType);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restDashboardPeriodTypeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(dashboardPeriodTypeDTO)))
            .andExpect(status().isBadRequest());

        // Validate the DashboardPeriodType in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllDashboardPeriodTypes() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        // Get all the dashboardPeriodTypeList
        restDashboardPeriodTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(dashboardPeriodType.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getDashboardPeriodType() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        // Get the dashboardPeriodType
        restDashboardPeriodTypeMockMvc
            .perform(get(ENTITY_API_URL_ID, dashboardPeriodType.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(dashboardPeriodType.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getDashboardPeriodTypesByIdFiltering() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        Long id = dashboardPeriodType.getId();

        defaultDashboardPeriodTypeFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultDashboardPeriodTypeFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultDashboardPeriodTypeFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllDashboardPeriodTypesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        // Get all the dashboardPeriodTypeList where code equals to
        defaultDashboardPeriodTypeFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllDashboardPeriodTypesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        // Get all the dashboardPeriodTypeList where code in
        defaultDashboardPeriodTypeFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllDashboardPeriodTypesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        // Get all the dashboardPeriodTypeList where code is not null
        defaultDashboardPeriodTypeFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardPeriodTypesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        // Get all the dashboardPeriodTypeList where code contains
        defaultDashboardPeriodTypeFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllDashboardPeriodTypesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        // Get all the dashboardPeriodTypeList where code does not contain
        defaultDashboardPeriodTypeFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllDashboardPeriodTypesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        // Get all the dashboardPeriodTypeList where description equals to
        defaultDashboardPeriodTypeFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllDashboardPeriodTypesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        // Get all the dashboardPeriodTypeList where description in
        defaultDashboardPeriodTypeFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllDashboardPeriodTypesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        // Get all the dashboardPeriodTypeList where description is not null
        defaultDashboardPeriodTypeFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardPeriodTypesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        // Get all the dashboardPeriodTypeList where description contains
        defaultDashboardPeriodTypeFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllDashboardPeriodTypesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        // Get all the dashboardPeriodTypeList where description does not contain
        defaultDashboardPeriodTypeFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllDashboardPeriodTypesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        // Get all the dashboardPeriodTypeList where createdBy equals to
        defaultDashboardPeriodTypeFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllDashboardPeriodTypesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        // Get all the dashboardPeriodTypeList where createdBy in
        defaultDashboardPeriodTypeFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllDashboardPeriodTypesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        // Get all the dashboardPeriodTypeList where createdBy is not null
        defaultDashboardPeriodTypeFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardPeriodTypesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        // Get all the dashboardPeriodTypeList where createdBy contains
        defaultDashboardPeriodTypeFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllDashboardPeriodTypesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        // Get all the dashboardPeriodTypeList where createdBy does not contain
        defaultDashboardPeriodTypeFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllDashboardPeriodTypesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        // Get all the dashboardPeriodTypeList where createdDate equals to
        defaultDashboardPeriodTypeFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllDashboardPeriodTypesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        // Get all the dashboardPeriodTypeList where createdDate in
        defaultDashboardPeriodTypeFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllDashboardPeriodTypesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        // Get all the dashboardPeriodTypeList where createdDate is not null
        defaultDashboardPeriodTypeFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardPeriodTypesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        // Get all the dashboardPeriodTypeList where lastModifiedBy equals to
        defaultDashboardPeriodTypeFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllDashboardPeriodTypesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        // Get all the dashboardPeriodTypeList where lastModifiedBy in
        defaultDashboardPeriodTypeFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllDashboardPeriodTypesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        // Get all the dashboardPeriodTypeList where lastModifiedBy is not null
        defaultDashboardPeriodTypeFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardPeriodTypesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        // Get all the dashboardPeriodTypeList where lastModifiedBy contains
        defaultDashboardPeriodTypeFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllDashboardPeriodTypesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        // Get all the dashboardPeriodTypeList where lastModifiedBy does not contain
        defaultDashboardPeriodTypeFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllDashboardPeriodTypesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        // Get all the dashboardPeriodTypeList where lastModifiedDate equals to
        defaultDashboardPeriodTypeFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllDashboardPeriodTypesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        // Get all the dashboardPeriodTypeList where lastModifiedDate in
        defaultDashboardPeriodTypeFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllDashboardPeriodTypesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        // Get all the dashboardPeriodTypeList where lastModifiedDate is not null
        defaultDashboardPeriodTypeFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultDashboardPeriodTypeFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultDashboardPeriodTypeShouldBeFound(shouldBeFound);
        defaultDashboardPeriodTypeShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultDashboardPeriodTypeShouldBeFound(String filter) throws Exception {
        restDashboardPeriodTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(dashboardPeriodType.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restDashboardPeriodTypeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultDashboardPeriodTypeShouldNotBeFound(String filter) throws Exception {
        restDashboardPeriodTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restDashboardPeriodTypeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingDashboardPeriodType() throws Exception {
        // Get the dashboardPeriodType
        restDashboardPeriodTypeMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingDashboardPeriodType() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the dashboardPeriodType
        DashboardPeriodType updatedDashboardPeriodType = dashboardPeriodTypeRepository.findById(dashboardPeriodType.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedDashboardPeriodType are not directly saved in db
        em.detach(updatedDashboardPeriodType);
        updatedDashboardPeriodType
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        DashboardPeriodTypeDTO dashboardPeriodTypeDTO = dashboardPeriodTypeMapper.toDto(updatedDashboardPeriodType);

        restDashboardPeriodTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, dashboardPeriodTypeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(dashboardPeriodTypeDTO))
            )
            .andExpect(status().isOk());

        // Validate the DashboardPeriodType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedDashboardPeriodTypeToMatchAllProperties(updatedDashboardPeriodType);
    }

    @Test
    @Transactional
    void putNonExistingDashboardPeriodType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardPeriodType.setId(longCount.incrementAndGet());

        // Create the DashboardPeriodType
        DashboardPeriodTypeDTO dashboardPeriodTypeDTO = dashboardPeriodTypeMapper.toDto(dashboardPeriodType);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDashboardPeriodTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, dashboardPeriodTypeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(dashboardPeriodTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DashboardPeriodType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchDashboardPeriodType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardPeriodType.setId(longCount.incrementAndGet());

        // Create the DashboardPeriodType
        DashboardPeriodTypeDTO dashboardPeriodTypeDTO = dashboardPeriodTypeMapper.toDto(dashboardPeriodType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDashboardPeriodTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(dashboardPeriodTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DashboardPeriodType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamDashboardPeriodType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardPeriodType.setId(longCount.incrementAndGet());

        // Create the DashboardPeriodType
        DashboardPeriodTypeDTO dashboardPeriodTypeDTO = dashboardPeriodTypeMapper.toDto(dashboardPeriodType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDashboardPeriodTypeMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(dashboardPeriodTypeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DashboardPeriodType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateDashboardPeriodTypeWithPatch() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the dashboardPeriodType using partial update
        DashboardPeriodType partialUpdatedDashboardPeriodType = new DashboardPeriodType();
        partialUpdatedDashboardPeriodType.setId(dashboardPeriodType.getId());

        partialUpdatedDashboardPeriodType
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restDashboardPeriodTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDashboardPeriodType.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDashboardPeriodType))
            )
            .andExpect(status().isOk());

        // Validate the DashboardPeriodType in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDashboardPeriodTypeUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedDashboardPeriodType, dashboardPeriodType),
            getPersistedDashboardPeriodType(dashboardPeriodType)
        );
    }

    @Test
    @Transactional
    void fullUpdateDashboardPeriodTypeWithPatch() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the dashboardPeriodType using partial update
        DashboardPeriodType partialUpdatedDashboardPeriodType = new DashboardPeriodType();
        partialUpdatedDashboardPeriodType.setId(dashboardPeriodType.getId());

        partialUpdatedDashboardPeriodType
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restDashboardPeriodTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDashboardPeriodType.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDashboardPeriodType))
            )
            .andExpect(status().isOk());

        // Validate the DashboardPeriodType in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDashboardPeriodTypeUpdatableFieldsEquals(
            partialUpdatedDashboardPeriodType,
            getPersistedDashboardPeriodType(partialUpdatedDashboardPeriodType)
        );
    }

    @Test
    @Transactional
    void patchNonExistingDashboardPeriodType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardPeriodType.setId(longCount.incrementAndGet());

        // Create the DashboardPeriodType
        DashboardPeriodTypeDTO dashboardPeriodTypeDTO = dashboardPeriodTypeMapper.toDto(dashboardPeriodType);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDashboardPeriodTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, dashboardPeriodTypeDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(dashboardPeriodTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DashboardPeriodType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchDashboardPeriodType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardPeriodType.setId(longCount.incrementAndGet());

        // Create the DashboardPeriodType
        DashboardPeriodTypeDTO dashboardPeriodTypeDTO = dashboardPeriodTypeMapper.toDto(dashboardPeriodType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDashboardPeriodTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(dashboardPeriodTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DashboardPeriodType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamDashboardPeriodType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardPeriodType.setId(longCount.incrementAndGet());

        // Create the DashboardPeriodType
        DashboardPeriodTypeDTO dashboardPeriodTypeDTO = dashboardPeriodTypeMapper.toDto(dashboardPeriodType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDashboardPeriodTypeMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(dashboardPeriodTypeDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the DashboardPeriodType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteDashboardPeriodType() throws Exception {
        // Initialize the database
        insertedDashboardPeriodType = dashboardPeriodTypeRepository.saveAndFlush(dashboardPeriodType);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the dashboardPeriodType
        restDashboardPeriodTypeMockMvc
            .perform(delete(ENTITY_API_URL_ID, dashboardPeriodType.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return dashboardPeriodTypeRepository.count();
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

    protected DashboardPeriodType getPersistedDashboardPeriodType(DashboardPeriodType dashboardPeriodType) {
        return dashboardPeriodTypeRepository.findById(dashboardPeriodType.getId()).orElseThrow();
    }

    protected void assertPersistedDashboardPeriodTypeToMatchAllProperties(DashboardPeriodType expectedDashboardPeriodType) {
        assertDashboardPeriodTypeAllPropertiesEquals(
            expectedDashboardPeriodType,
            getPersistedDashboardPeriodType(expectedDashboardPeriodType)
        );
    }

    protected void assertPersistedDashboardPeriodTypeToMatchUpdatableProperties(DashboardPeriodType expectedDashboardPeriodType) {
        assertDashboardPeriodTypeAllUpdatablePropertiesEquals(
            expectedDashboardPeriodType,
            getPersistedDashboardPeriodType(expectedDashboardPeriodType)
        );
    }
}
