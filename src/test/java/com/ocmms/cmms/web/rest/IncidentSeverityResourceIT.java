package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.IncidentSeverityAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.IncidentSeverity;
import com.ocmms.cmms.repository.IncidentSeverityRepository;
import com.ocmms.cmms.service.dto.IncidentSeverityDTO;
import com.ocmms.cmms.service.mapper.IncidentSeverityMapper;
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
 * Integration tests for the {@link IncidentSeverityResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class IncidentSeverityResourceIT {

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

    private static final String ENTITY_API_URL = "/api/incident-severities";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private IncidentSeverityRepository incidentSeverityRepository;

    @Autowired
    private IncidentSeverityMapper incidentSeverityMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restIncidentSeverityMockMvc;

    private IncidentSeverity incidentSeverity;

    private IncidentSeverity insertedIncidentSeverity;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static IncidentSeverity createEntity() {
        return new IncidentSeverity()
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
    public static IncidentSeverity createUpdatedEntity() {
        return new IncidentSeverity()
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        incidentSeverity = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedIncidentSeverity != null) {
            incidentSeverityRepository.delete(insertedIncidentSeverity);
            insertedIncidentSeverity = null;
        }
    }

    @Test
    @Transactional
    void createIncidentSeverity() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the IncidentSeverity
        IncidentSeverityDTO incidentSeverityDTO = incidentSeverityMapper.toDto(incidentSeverity);
        var returnedIncidentSeverityDTO = om.readValue(
            restIncidentSeverityMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(incidentSeverityDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            IncidentSeverityDTO.class
        );

        // Validate the IncidentSeverity in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedIncidentSeverity = incidentSeverityMapper.toEntity(returnedIncidentSeverityDTO);
        assertIncidentSeverityUpdatableFieldsEquals(returnedIncidentSeverity, getPersistedIncidentSeverity(returnedIncidentSeverity));

        insertedIncidentSeverity = returnedIncidentSeverity;
    }

    @Test
    @Transactional
    void createIncidentSeverityWithExistingId() throws Exception {
        // Create the IncidentSeverity with an existing ID
        incidentSeverity.setId(1L);
        IncidentSeverityDTO incidentSeverityDTO = incidentSeverityMapper.toDto(incidentSeverity);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restIncidentSeverityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(incidentSeverityDTO)))
            .andExpect(status().isBadRequest());

        // Validate the IncidentSeverity in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllIncidentSeverities() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        // Get all the incidentSeverityList
        restIncidentSeverityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(incidentSeverity.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getIncidentSeverity() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        // Get the incidentSeverity
        restIncidentSeverityMockMvc
            .perform(get(ENTITY_API_URL_ID, incidentSeverity.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(incidentSeverity.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getIncidentSeveritiesByIdFiltering() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        Long id = incidentSeverity.getId();

        defaultIncidentSeverityFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultIncidentSeverityFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultIncidentSeverityFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllIncidentSeveritiesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        // Get all the incidentSeverityList where code equals to
        defaultIncidentSeverityFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllIncidentSeveritiesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        // Get all the incidentSeverityList where code in
        defaultIncidentSeverityFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllIncidentSeveritiesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        // Get all the incidentSeverityList where code is not null
        defaultIncidentSeverityFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllIncidentSeveritiesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        // Get all the incidentSeverityList where code contains
        defaultIncidentSeverityFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllIncidentSeveritiesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        // Get all the incidentSeverityList where code does not contain
        defaultIncidentSeverityFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllIncidentSeveritiesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        // Get all the incidentSeverityList where description equals to
        defaultIncidentSeverityFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllIncidentSeveritiesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        // Get all the incidentSeverityList where description in
        defaultIncidentSeverityFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllIncidentSeveritiesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        // Get all the incidentSeverityList where description is not null
        defaultIncidentSeverityFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllIncidentSeveritiesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        // Get all the incidentSeverityList where description contains
        defaultIncidentSeverityFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllIncidentSeveritiesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        // Get all the incidentSeverityList where description does not contain
        defaultIncidentSeverityFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllIncidentSeveritiesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        // Get all the incidentSeverityList where createdBy equals to
        defaultIncidentSeverityFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllIncidentSeveritiesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        // Get all the incidentSeverityList where createdBy in
        defaultIncidentSeverityFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllIncidentSeveritiesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        // Get all the incidentSeverityList where createdBy is not null
        defaultIncidentSeverityFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllIncidentSeveritiesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        // Get all the incidentSeverityList where createdBy contains
        defaultIncidentSeverityFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllIncidentSeveritiesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        // Get all the incidentSeverityList where createdBy does not contain
        defaultIncidentSeverityFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllIncidentSeveritiesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        // Get all the incidentSeverityList where createdDate equals to
        defaultIncidentSeverityFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllIncidentSeveritiesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        // Get all the incidentSeverityList where createdDate in
        defaultIncidentSeverityFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllIncidentSeveritiesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        // Get all the incidentSeverityList where createdDate is not null
        defaultIncidentSeverityFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllIncidentSeveritiesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        // Get all the incidentSeverityList where lastModifiedBy equals to
        defaultIncidentSeverityFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllIncidentSeveritiesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        // Get all the incidentSeverityList where lastModifiedBy in
        defaultIncidentSeverityFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllIncidentSeveritiesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        // Get all the incidentSeverityList where lastModifiedBy is not null
        defaultIncidentSeverityFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllIncidentSeveritiesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        // Get all the incidentSeverityList where lastModifiedBy contains
        defaultIncidentSeverityFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllIncidentSeveritiesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        // Get all the incidentSeverityList where lastModifiedBy does not contain
        defaultIncidentSeverityFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllIncidentSeveritiesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        // Get all the incidentSeverityList where lastModifiedDate equals to
        defaultIncidentSeverityFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllIncidentSeveritiesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        // Get all the incidentSeverityList where lastModifiedDate in
        defaultIncidentSeverityFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllIncidentSeveritiesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        // Get all the incidentSeverityList where lastModifiedDate is not null
        defaultIncidentSeverityFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultIncidentSeverityFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultIncidentSeverityShouldBeFound(shouldBeFound);
        defaultIncidentSeverityShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultIncidentSeverityShouldBeFound(String filter) throws Exception {
        restIncidentSeverityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(incidentSeverity.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restIncidentSeverityMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultIncidentSeverityShouldNotBeFound(String filter) throws Exception {
        restIncidentSeverityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restIncidentSeverityMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingIncidentSeverity() throws Exception {
        // Get the incidentSeverity
        restIncidentSeverityMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingIncidentSeverity() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the incidentSeverity
        IncidentSeverity updatedIncidentSeverity = incidentSeverityRepository.findById(incidentSeverity.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedIncidentSeverity are not directly saved in db
        em.detach(updatedIncidentSeverity);
        updatedIncidentSeverity
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        IncidentSeverityDTO incidentSeverityDTO = incidentSeverityMapper.toDto(updatedIncidentSeverity);

        restIncidentSeverityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, incidentSeverityDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(incidentSeverityDTO))
            )
            .andExpect(status().isOk());

        // Validate the IncidentSeverity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedIncidentSeverityToMatchAllProperties(updatedIncidentSeverity);
    }

    @Test
    @Transactional
    void putNonExistingIncidentSeverity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        incidentSeverity.setId(longCount.incrementAndGet());

        // Create the IncidentSeverity
        IncidentSeverityDTO incidentSeverityDTO = incidentSeverityMapper.toDto(incidentSeverity);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restIncidentSeverityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, incidentSeverityDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(incidentSeverityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the IncidentSeverity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchIncidentSeverity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        incidentSeverity.setId(longCount.incrementAndGet());

        // Create the IncidentSeverity
        IncidentSeverityDTO incidentSeverityDTO = incidentSeverityMapper.toDto(incidentSeverity);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restIncidentSeverityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(incidentSeverityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the IncidentSeverity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamIncidentSeverity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        incidentSeverity.setId(longCount.incrementAndGet());

        // Create the IncidentSeverity
        IncidentSeverityDTO incidentSeverityDTO = incidentSeverityMapper.toDto(incidentSeverity);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restIncidentSeverityMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(incidentSeverityDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the IncidentSeverity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateIncidentSeverityWithPatch() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the incidentSeverity using partial update
        IncidentSeverity partialUpdatedIncidentSeverity = new IncidentSeverity();
        partialUpdatedIncidentSeverity.setId(incidentSeverity.getId());

        partialUpdatedIncidentSeverity
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restIncidentSeverityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedIncidentSeverity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedIncidentSeverity))
            )
            .andExpect(status().isOk());

        // Validate the IncidentSeverity in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertIncidentSeverityUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedIncidentSeverity, incidentSeverity),
            getPersistedIncidentSeverity(incidentSeverity)
        );
    }

    @Test
    @Transactional
    void fullUpdateIncidentSeverityWithPatch() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the incidentSeverity using partial update
        IncidentSeverity partialUpdatedIncidentSeverity = new IncidentSeverity();
        partialUpdatedIncidentSeverity.setId(incidentSeverity.getId());

        partialUpdatedIncidentSeverity
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restIncidentSeverityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedIncidentSeverity.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedIncidentSeverity))
            )
            .andExpect(status().isOk());

        // Validate the IncidentSeverity in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertIncidentSeverityUpdatableFieldsEquals(
            partialUpdatedIncidentSeverity,
            getPersistedIncidentSeverity(partialUpdatedIncidentSeverity)
        );
    }

    @Test
    @Transactional
    void patchNonExistingIncidentSeverity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        incidentSeverity.setId(longCount.incrementAndGet());

        // Create the IncidentSeverity
        IncidentSeverityDTO incidentSeverityDTO = incidentSeverityMapper.toDto(incidentSeverity);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restIncidentSeverityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, incidentSeverityDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(incidentSeverityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the IncidentSeverity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchIncidentSeverity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        incidentSeverity.setId(longCount.incrementAndGet());

        // Create the IncidentSeverity
        IncidentSeverityDTO incidentSeverityDTO = incidentSeverityMapper.toDto(incidentSeverity);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restIncidentSeverityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(incidentSeverityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the IncidentSeverity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamIncidentSeverity() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        incidentSeverity.setId(longCount.incrementAndGet());

        // Create the IncidentSeverity
        IncidentSeverityDTO incidentSeverityDTO = incidentSeverityMapper.toDto(incidentSeverity);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restIncidentSeverityMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(incidentSeverityDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the IncidentSeverity in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteIncidentSeverity() throws Exception {
        // Initialize the database
        insertedIncidentSeverity = incidentSeverityRepository.saveAndFlush(incidentSeverity);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the incidentSeverity
        restIncidentSeverityMockMvc
            .perform(delete(ENTITY_API_URL_ID, incidentSeverity.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return incidentSeverityRepository.count();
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

    protected IncidentSeverity getPersistedIncidentSeverity(IncidentSeverity incidentSeverity) {
        return incidentSeverityRepository.findById(incidentSeverity.getId()).orElseThrow();
    }

    protected void assertPersistedIncidentSeverityToMatchAllProperties(IncidentSeverity expectedIncidentSeverity) {
        assertIncidentSeverityAllPropertiesEquals(expectedIncidentSeverity, getPersistedIncidentSeverity(expectedIncidentSeverity));
    }

    protected void assertPersistedIncidentSeverityToMatchUpdatableProperties(IncidentSeverity expectedIncidentSeverity) {
        assertIncidentSeverityAllUpdatablePropertiesEquals(
            expectedIncidentSeverity,
            getPersistedIncidentSeverity(expectedIncidentSeverity)
        );
    }
}
