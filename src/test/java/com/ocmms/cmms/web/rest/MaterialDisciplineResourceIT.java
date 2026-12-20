package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.MaterialDisciplineAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.MaterialDiscipline;
import com.ocmms.cmms.repository.MaterialDisciplineRepository;
import com.ocmms.cmms.service.dto.MaterialDisciplineDTO;
import com.ocmms.cmms.service.mapper.MaterialDisciplineMapper;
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
 * Integration tests for the {@link MaterialDisciplineResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class MaterialDisciplineResourceIT {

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

    private static final String ENTITY_API_URL = "/api/material-disciplines";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MaterialDisciplineRepository materialDisciplineRepository;

    @Autowired
    private MaterialDisciplineMapper materialDisciplineMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMaterialDisciplineMockMvc;

    private MaterialDiscipline materialDiscipline;

    private MaterialDiscipline insertedMaterialDiscipline;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialDiscipline createEntity() {
        return new MaterialDiscipline()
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
    public static MaterialDiscipline createUpdatedEntity() {
        return new MaterialDiscipline()
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        materialDiscipline = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMaterialDiscipline != null) {
            materialDisciplineRepository.delete(insertedMaterialDiscipline);
            insertedMaterialDiscipline = null;
        }
    }

    @Test
    @Transactional
    void createMaterialDiscipline() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MaterialDiscipline
        MaterialDisciplineDTO materialDisciplineDTO = materialDisciplineMapper.toDto(materialDiscipline);
        var returnedMaterialDisciplineDTO = om.readValue(
            restMaterialDisciplineMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialDisciplineDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MaterialDisciplineDTO.class
        );

        // Validate the MaterialDiscipline in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMaterialDiscipline = materialDisciplineMapper.toEntity(returnedMaterialDisciplineDTO);
        assertMaterialDisciplineUpdatableFieldsEquals(
            returnedMaterialDiscipline,
            getPersistedMaterialDiscipline(returnedMaterialDiscipline)
        );

        insertedMaterialDiscipline = returnedMaterialDiscipline;
    }

    @Test
    @Transactional
    void createMaterialDisciplineWithExistingId() throws Exception {
        // Create the MaterialDiscipline with an existing ID
        materialDiscipline.setId(1L);
        MaterialDisciplineDTO materialDisciplineDTO = materialDisciplineMapper.toDto(materialDiscipline);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMaterialDisciplineMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialDisciplineDTO)))
            .andExpect(status().isBadRequest());

        // Validate the MaterialDiscipline in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllMaterialDisciplines() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        // Get all the materialDisciplineList
        restMaterialDisciplineMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialDiscipline.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getMaterialDiscipline() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        // Get the materialDiscipline
        restMaterialDisciplineMockMvc
            .perform(get(ENTITY_API_URL_ID, materialDiscipline.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(materialDiscipline.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getMaterialDisciplinesByIdFiltering() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        Long id = materialDiscipline.getId();

        defaultMaterialDisciplineFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultMaterialDisciplineFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultMaterialDisciplineFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllMaterialDisciplinesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        // Get all the materialDisciplineList where code equals to
        defaultMaterialDisciplineFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllMaterialDisciplinesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        // Get all the materialDisciplineList where code in
        defaultMaterialDisciplineFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllMaterialDisciplinesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        // Get all the materialDisciplineList where code is not null
        defaultMaterialDisciplineFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialDisciplinesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        // Get all the materialDisciplineList where code contains
        defaultMaterialDisciplineFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllMaterialDisciplinesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        // Get all the materialDisciplineList where code does not contain
        defaultMaterialDisciplineFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllMaterialDisciplinesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        // Get all the materialDisciplineList where description equals to
        defaultMaterialDisciplineFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllMaterialDisciplinesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        // Get all the materialDisciplineList where description in
        defaultMaterialDisciplineFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialDisciplinesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        // Get all the materialDisciplineList where description is not null
        defaultMaterialDisciplineFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialDisciplinesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        // Get all the materialDisciplineList where description contains
        defaultMaterialDisciplineFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllMaterialDisciplinesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        // Get all the materialDisciplineList where description does not contain
        defaultMaterialDisciplineFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllMaterialDisciplinesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        // Get all the materialDisciplineList where createdBy equals to
        defaultMaterialDisciplineFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllMaterialDisciplinesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        // Get all the materialDisciplineList where createdBy in
        defaultMaterialDisciplineFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllMaterialDisciplinesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        // Get all the materialDisciplineList where createdBy is not null
        defaultMaterialDisciplineFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialDisciplinesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        // Get all the materialDisciplineList where createdBy contains
        defaultMaterialDisciplineFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllMaterialDisciplinesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        // Get all the materialDisciplineList where createdBy does not contain
        defaultMaterialDisciplineFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllMaterialDisciplinesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        // Get all the materialDisciplineList where createdDate equals to
        defaultMaterialDisciplineFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllMaterialDisciplinesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        // Get all the materialDisciplineList where createdDate in
        defaultMaterialDisciplineFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialDisciplinesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        // Get all the materialDisciplineList where createdDate is not null
        defaultMaterialDisciplineFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialDisciplinesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        // Get all the materialDisciplineList where lastModifiedBy equals to
        defaultMaterialDisciplineFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllMaterialDisciplinesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        // Get all the materialDisciplineList where lastModifiedBy in
        defaultMaterialDisciplineFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllMaterialDisciplinesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        // Get all the materialDisciplineList where lastModifiedBy is not null
        defaultMaterialDisciplineFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllMaterialDisciplinesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        // Get all the materialDisciplineList where lastModifiedBy contains
        defaultMaterialDisciplineFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllMaterialDisciplinesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        // Get all the materialDisciplineList where lastModifiedBy does not contain
        defaultMaterialDisciplineFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllMaterialDisciplinesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        // Get all the materialDisciplineList where lastModifiedDate equals to
        defaultMaterialDisciplineFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialDisciplinesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        // Get all the materialDisciplineList where lastModifiedDate in
        defaultMaterialDisciplineFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllMaterialDisciplinesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        // Get all the materialDisciplineList where lastModifiedDate is not null
        defaultMaterialDisciplineFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultMaterialDisciplineFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultMaterialDisciplineShouldBeFound(shouldBeFound);
        defaultMaterialDisciplineShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultMaterialDisciplineShouldBeFound(String filter) throws Exception {
        restMaterialDisciplineMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialDiscipline.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restMaterialDisciplineMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultMaterialDisciplineShouldNotBeFound(String filter) throws Exception {
        restMaterialDisciplineMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restMaterialDisciplineMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingMaterialDiscipline() throws Exception {
        // Get the materialDiscipline
        restMaterialDisciplineMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMaterialDiscipline() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialDiscipline
        MaterialDiscipline updatedMaterialDiscipline = materialDisciplineRepository.findById(materialDiscipline.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedMaterialDiscipline are not directly saved in db
        em.detach(updatedMaterialDiscipline);
        updatedMaterialDiscipline
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        MaterialDisciplineDTO materialDisciplineDTO = materialDisciplineMapper.toDto(updatedMaterialDiscipline);

        restMaterialDisciplineMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialDisciplineDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialDisciplineDTO))
            )
            .andExpect(status().isOk());

        // Validate the MaterialDiscipline in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMaterialDisciplineToMatchAllProperties(updatedMaterialDiscipline);
    }

    @Test
    @Transactional
    void putNonExistingMaterialDiscipline() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialDiscipline.setId(longCount.incrementAndGet());

        // Create the MaterialDiscipline
        MaterialDisciplineDTO materialDisciplineDTO = materialDisciplineMapper.toDto(materialDiscipline);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialDisciplineMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialDisciplineDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialDisciplineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialDiscipline in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMaterialDiscipline() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialDiscipline.setId(longCount.incrementAndGet());

        // Create the MaterialDiscipline
        MaterialDisciplineDTO materialDisciplineDTO = materialDisciplineMapper.toDto(materialDiscipline);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialDisciplineMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialDisciplineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialDiscipline in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMaterialDiscipline() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialDiscipline.setId(longCount.incrementAndGet());

        // Create the MaterialDiscipline
        MaterialDisciplineDTO materialDisciplineDTO = materialDisciplineMapper.toDto(materialDiscipline);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialDisciplineMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialDisciplineDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialDiscipline in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMaterialDisciplineWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialDiscipline using partial update
        MaterialDiscipline partialUpdatedMaterialDiscipline = new MaterialDiscipline();
        partialUpdatedMaterialDiscipline.setId(materialDiscipline.getId());

        partialUpdatedMaterialDiscipline.code(UPDATED_CODE).lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restMaterialDisciplineMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialDiscipline.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialDiscipline))
            )
            .andExpect(status().isOk());

        // Validate the MaterialDiscipline in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialDisciplineUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMaterialDiscipline, materialDiscipline),
            getPersistedMaterialDiscipline(materialDiscipline)
        );
    }

    @Test
    @Transactional
    void fullUpdateMaterialDisciplineWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialDiscipline using partial update
        MaterialDiscipline partialUpdatedMaterialDiscipline = new MaterialDiscipline();
        partialUpdatedMaterialDiscipline.setId(materialDiscipline.getId());

        partialUpdatedMaterialDiscipline
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restMaterialDisciplineMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialDiscipline.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialDiscipline))
            )
            .andExpect(status().isOk());

        // Validate the MaterialDiscipline in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialDisciplineUpdatableFieldsEquals(
            partialUpdatedMaterialDiscipline,
            getPersistedMaterialDiscipline(partialUpdatedMaterialDiscipline)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMaterialDiscipline() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialDiscipline.setId(longCount.incrementAndGet());

        // Create the MaterialDiscipline
        MaterialDisciplineDTO materialDisciplineDTO = materialDisciplineMapper.toDto(materialDiscipline);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialDisciplineMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, materialDisciplineDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialDisciplineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialDiscipline in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMaterialDiscipline() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialDiscipline.setId(longCount.incrementAndGet());

        // Create the MaterialDiscipline
        MaterialDisciplineDTO materialDisciplineDTO = materialDisciplineMapper.toDto(materialDiscipline);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialDisciplineMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialDisciplineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialDiscipline in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMaterialDiscipline() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialDiscipline.setId(longCount.incrementAndGet());

        // Create the MaterialDiscipline
        MaterialDisciplineDTO materialDisciplineDTO = materialDisciplineMapper.toDto(materialDiscipline);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialDisciplineMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(materialDisciplineDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialDiscipline in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMaterialDiscipline() throws Exception {
        // Initialize the database
        insertedMaterialDiscipline = materialDisciplineRepository.saveAndFlush(materialDiscipline);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the materialDiscipline
        restMaterialDisciplineMockMvc
            .perform(delete(ENTITY_API_URL_ID, materialDiscipline.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return materialDisciplineRepository.count();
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

    protected MaterialDiscipline getPersistedMaterialDiscipline(MaterialDiscipline materialDiscipline) {
        return materialDisciplineRepository.findById(materialDiscipline.getId()).orElseThrow();
    }

    protected void assertPersistedMaterialDisciplineToMatchAllProperties(MaterialDiscipline expectedMaterialDiscipline) {
        assertMaterialDisciplineAllPropertiesEquals(expectedMaterialDiscipline, getPersistedMaterialDiscipline(expectedMaterialDiscipline));
    }

    protected void assertPersistedMaterialDisciplineToMatchUpdatableProperties(MaterialDiscipline expectedMaterialDiscipline) {
        assertMaterialDisciplineAllUpdatablePropertiesEquals(
            expectedMaterialDiscipline,
            getPersistedMaterialDiscipline(expectedMaterialDiscipline)
        );
    }
}
