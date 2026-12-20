package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ObservationStatusAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.ObservationStatus;
import com.ocmms.cmms.repository.ObservationStatusRepository;
import com.ocmms.cmms.service.dto.ObservationStatusDTO;
import com.ocmms.cmms.service.mapper.ObservationStatusMapper;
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
 * Integration tests for the {@link ObservationStatusResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ObservationStatusResourceIT {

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

    private static final String ENTITY_API_URL = "/api/observation-statuses";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ObservationStatusRepository observationStatusRepository;

    @Autowired
    private ObservationStatusMapper observationStatusMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restObservationStatusMockMvc;

    private ObservationStatus observationStatus;

    private ObservationStatus insertedObservationStatus;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ObservationStatus createEntity() {
        return new ObservationStatus()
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
    public static ObservationStatus createUpdatedEntity() {
        return new ObservationStatus()
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        observationStatus = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedObservationStatus != null) {
            observationStatusRepository.delete(insertedObservationStatus);
            insertedObservationStatus = null;
        }
    }

    @Test
    @Transactional
    void createObservationStatus() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ObservationStatus
        ObservationStatusDTO observationStatusDTO = observationStatusMapper.toDto(observationStatus);
        var returnedObservationStatusDTO = om.readValue(
            restObservationStatusMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(observationStatusDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ObservationStatusDTO.class
        );

        // Validate the ObservationStatus in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedObservationStatus = observationStatusMapper.toEntity(returnedObservationStatusDTO);
        assertObservationStatusUpdatableFieldsEquals(returnedObservationStatus, getPersistedObservationStatus(returnedObservationStatus));

        insertedObservationStatus = returnedObservationStatus;
    }

    @Test
    @Transactional
    void createObservationStatusWithExistingId() throws Exception {
        // Create the ObservationStatus with an existing ID
        observationStatus.setId(1L);
        ObservationStatusDTO observationStatusDTO = observationStatusMapper.toDto(observationStatus);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restObservationStatusMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(observationStatusDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ObservationStatus in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllObservationStatuses() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        // Get all the observationStatusList
        restObservationStatusMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(observationStatus.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getObservationStatus() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        // Get the observationStatus
        restObservationStatusMockMvc
            .perform(get(ENTITY_API_URL_ID, observationStatus.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(observationStatus.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getObservationStatusesByIdFiltering() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        Long id = observationStatus.getId();

        defaultObservationStatusFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultObservationStatusFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultObservationStatusFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllObservationStatusesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        // Get all the observationStatusList where code equals to
        defaultObservationStatusFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllObservationStatusesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        // Get all the observationStatusList where code in
        defaultObservationStatusFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllObservationStatusesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        // Get all the observationStatusList where code is not null
        defaultObservationStatusFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllObservationStatusesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        // Get all the observationStatusList where code contains
        defaultObservationStatusFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllObservationStatusesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        // Get all the observationStatusList where code does not contain
        defaultObservationStatusFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllObservationStatusesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        // Get all the observationStatusList where description equals to
        defaultObservationStatusFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllObservationStatusesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        // Get all the observationStatusList where description in
        defaultObservationStatusFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllObservationStatusesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        // Get all the observationStatusList where description is not null
        defaultObservationStatusFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllObservationStatusesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        // Get all the observationStatusList where description contains
        defaultObservationStatusFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllObservationStatusesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        // Get all the observationStatusList where description does not contain
        defaultObservationStatusFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllObservationStatusesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        // Get all the observationStatusList where createdBy equals to
        defaultObservationStatusFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllObservationStatusesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        // Get all the observationStatusList where createdBy in
        defaultObservationStatusFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllObservationStatusesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        // Get all the observationStatusList where createdBy is not null
        defaultObservationStatusFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllObservationStatusesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        // Get all the observationStatusList where createdBy contains
        defaultObservationStatusFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllObservationStatusesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        // Get all the observationStatusList where createdBy does not contain
        defaultObservationStatusFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllObservationStatusesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        // Get all the observationStatusList where createdDate equals to
        defaultObservationStatusFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllObservationStatusesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        // Get all the observationStatusList where createdDate in
        defaultObservationStatusFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllObservationStatusesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        // Get all the observationStatusList where createdDate is not null
        defaultObservationStatusFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllObservationStatusesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        // Get all the observationStatusList where lastModifiedBy equals to
        defaultObservationStatusFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllObservationStatusesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        // Get all the observationStatusList where lastModifiedBy in
        defaultObservationStatusFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllObservationStatusesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        // Get all the observationStatusList where lastModifiedBy is not null
        defaultObservationStatusFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllObservationStatusesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        // Get all the observationStatusList where lastModifiedBy contains
        defaultObservationStatusFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllObservationStatusesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        // Get all the observationStatusList where lastModifiedBy does not contain
        defaultObservationStatusFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllObservationStatusesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        // Get all the observationStatusList where lastModifiedDate equals to
        defaultObservationStatusFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllObservationStatusesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        // Get all the observationStatusList where lastModifiedDate in
        defaultObservationStatusFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllObservationStatusesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        // Get all the observationStatusList where lastModifiedDate is not null
        defaultObservationStatusFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultObservationStatusFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultObservationStatusShouldBeFound(shouldBeFound);
        defaultObservationStatusShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultObservationStatusShouldBeFound(String filter) throws Exception {
        restObservationStatusMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(observationStatus.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restObservationStatusMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultObservationStatusShouldNotBeFound(String filter) throws Exception {
        restObservationStatusMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restObservationStatusMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingObservationStatus() throws Exception {
        // Get the observationStatus
        restObservationStatusMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingObservationStatus() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the observationStatus
        ObservationStatus updatedObservationStatus = observationStatusRepository.findById(observationStatus.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedObservationStatus are not directly saved in db
        em.detach(updatedObservationStatus);
        updatedObservationStatus
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        ObservationStatusDTO observationStatusDTO = observationStatusMapper.toDto(updatedObservationStatus);

        restObservationStatusMockMvc
            .perform(
                put(ENTITY_API_URL_ID, observationStatusDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(observationStatusDTO))
            )
            .andExpect(status().isOk());

        // Validate the ObservationStatus in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedObservationStatusToMatchAllProperties(updatedObservationStatus);
    }

    @Test
    @Transactional
    void putNonExistingObservationStatus() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        observationStatus.setId(longCount.incrementAndGet());

        // Create the ObservationStatus
        ObservationStatusDTO observationStatusDTO = observationStatusMapper.toDto(observationStatus);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restObservationStatusMockMvc
            .perform(
                put(ENTITY_API_URL_ID, observationStatusDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(observationStatusDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ObservationStatus in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchObservationStatus() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        observationStatus.setId(longCount.incrementAndGet());

        // Create the ObservationStatus
        ObservationStatusDTO observationStatusDTO = observationStatusMapper.toDto(observationStatus);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restObservationStatusMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(observationStatusDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ObservationStatus in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamObservationStatus() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        observationStatus.setId(longCount.incrementAndGet());

        // Create the ObservationStatus
        ObservationStatusDTO observationStatusDTO = observationStatusMapper.toDto(observationStatus);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restObservationStatusMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(observationStatusDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ObservationStatus in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateObservationStatusWithPatch() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the observationStatus using partial update
        ObservationStatus partialUpdatedObservationStatus = new ObservationStatus();
        partialUpdatedObservationStatus.setId(observationStatus.getId());

        partialUpdatedObservationStatus
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restObservationStatusMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedObservationStatus.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedObservationStatus))
            )
            .andExpect(status().isOk());

        // Validate the ObservationStatus in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertObservationStatusUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedObservationStatus, observationStatus),
            getPersistedObservationStatus(observationStatus)
        );
    }

    @Test
    @Transactional
    void fullUpdateObservationStatusWithPatch() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the observationStatus using partial update
        ObservationStatus partialUpdatedObservationStatus = new ObservationStatus();
        partialUpdatedObservationStatus.setId(observationStatus.getId());

        partialUpdatedObservationStatus
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restObservationStatusMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedObservationStatus.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedObservationStatus))
            )
            .andExpect(status().isOk());

        // Validate the ObservationStatus in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertObservationStatusUpdatableFieldsEquals(
            partialUpdatedObservationStatus,
            getPersistedObservationStatus(partialUpdatedObservationStatus)
        );
    }

    @Test
    @Transactional
    void patchNonExistingObservationStatus() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        observationStatus.setId(longCount.incrementAndGet());

        // Create the ObservationStatus
        ObservationStatusDTO observationStatusDTO = observationStatusMapper.toDto(observationStatus);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restObservationStatusMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, observationStatusDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(observationStatusDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ObservationStatus in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchObservationStatus() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        observationStatus.setId(longCount.incrementAndGet());

        // Create the ObservationStatus
        ObservationStatusDTO observationStatusDTO = observationStatusMapper.toDto(observationStatus);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restObservationStatusMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(observationStatusDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ObservationStatus in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamObservationStatus() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        observationStatus.setId(longCount.incrementAndGet());

        // Create the ObservationStatus
        ObservationStatusDTO observationStatusDTO = observationStatusMapper.toDto(observationStatus);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restObservationStatusMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(observationStatusDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ObservationStatus in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteObservationStatus() throws Exception {
        // Initialize the database
        insertedObservationStatus = observationStatusRepository.saveAndFlush(observationStatus);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the observationStatus
        restObservationStatusMockMvc
            .perform(delete(ENTITY_API_URL_ID, observationStatus.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return observationStatusRepository.count();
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

    protected ObservationStatus getPersistedObservationStatus(ObservationStatus observationStatus) {
        return observationStatusRepository.findById(observationStatus.getId()).orElseThrow();
    }

    protected void assertPersistedObservationStatusToMatchAllProperties(ObservationStatus expectedObservationStatus) {
        assertObservationStatusAllPropertiesEquals(expectedObservationStatus, getPersistedObservationStatus(expectedObservationStatus));
    }

    protected void assertPersistedObservationStatusToMatchUpdatableProperties(ObservationStatus expectedObservationStatus) {
        assertObservationStatusAllUpdatablePropertiesEquals(
            expectedObservationStatus,
            getPersistedObservationStatus(expectedObservationStatus)
        );
    }
}
