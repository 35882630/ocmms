package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.IncidentTypeAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.IncidentType;
import com.ocmms.cmms.repository.IncidentTypeRepository;
import com.ocmms.cmms.service.dto.IncidentTypeDTO;
import com.ocmms.cmms.service.mapper.IncidentTypeMapper;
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
 * Integration tests for the {@link IncidentTypeResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class IncidentTypeResourceIT {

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

    private static final String ENTITY_API_URL = "/api/incident-types";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private IncidentTypeRepository incidentTypeRepository;

    @Autowired
    private IncidentTypeMapper incidentTypeMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restIncidentTypeMockMvc;

    private IncidentType incidentType;

    private IncidentType insertedIncidentType;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static IncidentType createEntity() {
        return new IncidentType()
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
    public static IncidentType createUpdatedEntity() {
        return new IncidentType()
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        incidentType = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedIncidentType != null) {
            incidentTypeRepository.delete(insertedIncidentType);
            insertedIncidentType = null;
        }
    }

    @Test
    @Transactional
    void createIncidentType() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the IncidentType
        IncidentTypeDTO incidentTypeDTO = incidentTypeMapper.toDto(incidentType);
        var returnedIncidentTypeDTO = om.readValue(
            restIncidentTypeMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(incidentTypeDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            IncidentTypeDTO.class
        );

        // Validate the IncidentType in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedIncidentType = incidentTypeMapper.toEntity(returnedIncidentTypeDTO);
        assertIncidentTypeUpdatableFieldsEquals(returnedIncidentType, getPersistedIncidentType(returnedIncidentType));

        insertedIncidentType = returnedIncidentType;
    }

    @Test
    @Transactional
    void createIncidentTypeWithExistingId() throws Exception {
        // Create the IncidentType with an existing ID
        incidentType.setId(1L);
        IncidentTypeDTO incidentTypeDTO = incidentTypeMapper.toDto(incidentType);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restIncidentTypeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(incidentTypeDTO)))
            .andExpect(status().isBadRequest());

        // Validate the IncidentType in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllIncidentTypes() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        // Get all the incidentTypeList
        restIncidentTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(incidentType.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getIncidentType() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        // Get the incidentType
        restIncidentTypeMockMvc
            .perform(get(ENTITY_API_URL_ID, incidentType.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(incidentType.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getIncidentTypesByIdFiltering() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        Long id = incidentType.getId();

        defaultIncidentTypeFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultIncidentTypeFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultIncidentTypeFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllIncidentTypesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        // Get all the incidentTypeList where code equals to
        defaultIncidentTypeFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllIncidentTypesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        // Get all the incidentTypeList where code in
        defaultIncidentTypeFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllIncidentTypesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        // Get all the incidentTypeList where code is not null
        defaultIncidentTypeFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllIncidentTypesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        // Get all the incidentTypeList where code contains
        defaultIncidentTypeFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllIncidentTypesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        // Get all the incidentTypeList where code does not contain
        defaultIncidentTypeFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllIncidentTypesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        // Get all the incidentTypeList where description equals to
        defaultIncidentTypeFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllIncidentTypesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        // Get all the incidentTypeList where description in
        defaultIncidentTypeFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllIncidentTypesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        // Get all the incidentTypeList where description is not null
        defaultIncidentTypeFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllIncidentTypesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        // Get all the incidentTypeList where description contains
        defaultIncidentTypeFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllIncidentTypesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        // Get all the incidentTypeList where description does not contain
        defaultIncidentTypeFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllIncidentTypesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        // Get all the incidentTypeList where createdBy equals to
        defaultIncidentTypeFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllIncidentTypesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        // Get all the incidentTypeList where createdBy in
        defaultIncidentTypeFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllIncidentTypesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        // Get all the incidentTypeList where createdBy is not null
        defaultIncidentTypeFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllIncidentTypesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        // Get all the incidentTypeList where createdBy contains
        defaultIncidentTypeFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllIncidentTypesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        // Get all the incidentTypeList where createdBy does not contain
        defaultIncidentTypeFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllIncidentTypesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        // Get all the incidentTypeList where createdDate equals to
        defaultIncidentTypeFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllIncidentTypesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        // Get all the incidentTypeList where createdDate in
        defaultIncidentTypeFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllIncidentTypesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        // Get all the incidentTypeList where createdDate is not null
        defaultIncidentTypeFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllIncidentTypesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        // Get all the incidentTypeList where lastModifiedBy equals to
        defaultIncidentTypeFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllIncidentTypesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        // Get all the incidentTypeList where lastModifiedBy in
        defaultIncidentTypeFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllIncidentTypesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        // Get all the incidentTypeList where lastModifiedBy is not null
        defaultIncidentTypeFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllIncidentTypesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        // Get all the incidentTypeList where lastModifiedBy contains
        defaultIncidentTypeFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllIncidentTypesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        // Get all the incidentTypeList where lastModifiedBy does not contain
        defaultIncidentTypeFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllIncidentTypesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        // Get all the incidentTypeList where lastModifiedDate equals to
        defaultIncidentTypeFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllIncidentTypesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        // Get all the incidentTypeList where lastModifiedDate in
        defaultIncidentTypeFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllIncidentTypesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        // Get all the incidentTypeList where lastModifiedDate is not null
        defaultIncidentTypeFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultIncidentTypeFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultIncidentTypeShouldBeFound(shouldBeFound);
        defaultIncidentTypeShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultIncidentTypeShouldBeFound(String filter) throws Exception {
        restIncidentTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(incidentType.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restIncidentTypeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultIncidentTypeShouldNotBeFound(String filter) throws Exception {
        restIncidentTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restIncidentTypeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingIncidentType() throws Exception {
        // Get the incidentType
        restIncidentTypeMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingIncidentType() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the incidentType
        IncidentType updatedIncidentType = incidentTypeRepository.findById(incidentType.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedIncidentType are not directly saved in db
        em.detach(updatedIncidentType);
        updatedIncidentType
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        IncidentTypeDTO incidentTypeDTO = incidentTypeMapper.toDto(updatedIncidentType);

        restIncidentTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, incidentTypeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(incidentTypeDTO))
            )
            .andExpect(status().isOk());

        // Validate the IncidentType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedIncidentTypeToMatchAllProperties(updatedIncidentType);
    }

    @Test
    @Transactional
    void putNonExistingIncidentType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        incidentType.setId(longCount.incrementAndGet());

        // Create the IncidentType
        IncidentTypeDTO incidentTypeDTO = incidentTypeMapper.toDto(incidentType);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restIncidentTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, incidentTypeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(incidentTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the IncidentType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchIncidentType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        incidentType.setId(longCount.incrementAndGet());

        // Create the IncidentType
        IncidentTypeDTO incidentTypeDTO = incidentTypeMapper.toDto(incidentType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restIncidentTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(incidentTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the IncidentType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamIncidentType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        incidentType.setId(longCount.incrementAndGet());

        // Create the IncidentType
        IncidentTypeDTO incidentTypeDTO = incidentTypeMapper.toDto(incidentType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restIncidentTypeMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(incidentTypeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the IncidentType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateIncidentTypeWithPatch() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the incidentType using partial update
        IncidentType partialUpdatedIncidentType = new IncidentType();
        partialUpdatedIncidentType.setId(incidentType.getId());

        partialUpdatedIncidentType
            .description(UPDATED_DESCRIPTION)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restIncidentTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedIncidentType.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedIncidentType))
            )
            .andExpect(status().isOk());

        // Validate the IncidentType in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertIncidentTypeUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedIncidentType, incidentType),
            getPersistedIncidentType(incidentType)
        );
    }

    @Test
    @Transactional
    void fullUpdateIncidentTypeWithPatch() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the incidentType using partial update
        IncidentType partialUpdatedIncidentType = new IncidentType();
        partialUpdatedIncidentType.setId(incidentType.getId());

        partialUpdatedIncidentType
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restIncidentTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedIncidentType.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedIncidentType))
            )
            .andExpect(status().isOk());

        // Validate the IncidentType in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertIncidentTypeUpdatableFieldsEquals(partialUpdatedIncidentType, getPersistedIncidentType(partialUpdatedIncidentType));
    }

    @Test
    @Transactional
    void patchNonExistingIncidentType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        incidentType.setId(longCount.incrementAndGet());

        // Create the IncidentType
        IncidentTypeDTO incidentTypeDTO = incidentTypeMapper.toDto(incidentType);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restIncidentTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, incidentTypeDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(incidentTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the IncidentType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchIncidentType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        incidentType.setId(longCount.incrementAndGet());

        // Create the IncidentType
        IncidentTypeDTO incidentTypeDTO = incidentTypeMapper.toDto(incidentType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restIncidentTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(incidentTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the IncidentType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamIncidentType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        incidentType.setId(longCount.incrementAndGet());

        // Create the IncidentType
        IncidentTypeDTO incidentTypeDTO = incidentTypeMapper.toDto(incidentType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restIncidentTypeMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(incidentTypeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the IncidentType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteIncidentType() throws Exception {
        // Initialize the database
        insertedIncidentType = incidentTypeRepository.saveAndFlush(incidentType);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the incidentType
        restIncidentTypeMockMvc
            .perform(delete(ENTITY_API_URL_ID, incidentType.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return incidentTypeRepository.count();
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

    protected IncidentType getPersistedIncidentType(IncidentType incidentType) {
        return incidentTypeRepository.findById(incidentType.getId()).orElseThrow();
    }

    protected void assertPersistedIncidentTypeToMatchAllProperties(IncidentType expectedIncidentType) {
        assertIncidentTypeAllPropertiesEquals(expectedIncidentType, getPersistedIncidentType(expectedIncidentType));
    }

    protected void assertPersistedIncidentTypeToMatchUpdatableProperties(IncidentType expectedIncidentType) {
        assertIncidentTypeAllUpdatablePropertiesEquals(expectedIncidentType, getPersistedIncidentType(expectedIncidentType));
    }
}
