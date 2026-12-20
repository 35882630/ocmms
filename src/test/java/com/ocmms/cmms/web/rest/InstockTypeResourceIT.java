package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.InstockTypeAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.InstockType;
import com.ocmms.cmms.repository.InstockTypeRepository;
import com.ocmms.cmms.service.dto.InstockTypeDTO;
import com.ocmms.cmms.service.mapper.InstockTypeMapper;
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
 * Integration tests for the {@link InstockTypeResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class InstockTypeResourceIT {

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

    private static final String ENTITY_API_URL = "/api/instock-types";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private InstockTypeRepository instockTypeRepository;

    @Autowired
    private InstockTypeMapper instockTypeMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restInstockTypeMockMvc;

    private InstockType instockType;

    private InstockType insertedInstockType;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static InstockType createEntity() {
        return new InstockType()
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
    public static InstockType createUpdatedEntity() {
        return new InstockType()
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        instockType = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedInstockType != null) {
            instockTypeRepository.delete(insertedInstockType);
            insertedInstockType = null;
        }
    }

    @Test
    @Transactional
    void createInstockType() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the InstockType
        InstockTypeDTO instockTypeDTO = instockTypeMapper.toDto(instockType);
        var returnedInstockTypeDTO = om.readValue(
            restInstockTypeMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(instockTypeDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            InstockTypeDTO.class
        );

        // Validate the InstockType in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedInstockType = instockTypeMapper.toEntity(returnedInstockTypeDTO);
        assertInstockTypeUpdatableFieldsEquals(returnedInstockType, getPersistedInstockType(returnedInstockType));

        insertedInstockType = returnedInstockType;
    }

    @Test
    @Transactional
    void createInstockTypeWithExistingId() throws Exception {
        // Create the InstockType with an existing ID
        instockType.setId(1L);
        InstockTypeDTO instockTypeDTO = instockTypeMapper.toDto(instockType);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restInstockTypeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(instockTypeDTO)))
            .andExpect(status().isBadRequest());

        // Validate the InstockType in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllInstockTypes() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        // Get all the instockTypeList
        restInstockTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(instockType.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getInstockType() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        // Get the instockType
        restInstockTypeMockMvc
            .perform(get(ENTITY_API_URL_ID, instockType.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(instockType.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getInstockTypesByIdFiltering() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        Long id = instockType.getId();

        defaultInstockTypeFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultInstockTypeFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultInstockTypeFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllInstockTypesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        // Get all the instockTypeList where code equals to
        defaultInstockTypeFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllInstockTypesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        // Get all the instockTypeList where code in
        defaultInstockTypeFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllInstockTypesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        // Get all the instockTypeList where code is not null
        defaultInstockTypeFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllInstockTypesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        // Get all the instockTypeList where code contains
        defaultInstockTypeFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllInstockTypesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        // Get all the instockTypeList where code does not contain
        defaultInstockTypeFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllInstockTypesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        // Get all the instockTypeList where description equals to
        defaultInstockTypeFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllInstockTypesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        // Get all the instockTypeList where description in
        defaultInstockTypeFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllInstockTypesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        // Get all the instockTypeList where description is not null
        defaultInstockTypeFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllInstockTypesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        // Get all the instockTypeList where description contains
        defaultInstockTypeFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllInstockTypesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        // Get all the instockTypeList where description does not contain
        defaultInstockTypeFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllInstockTypesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        // Get all the instockTypeList where createdBy equals to
        defaultInstockTypeFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllInstockTypesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        // Get all the instockTypeList where createdBy in
        defaultInstockTypeFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllInstockTypesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        // Get all the instockTypeList where createdBy is not null
        defaultInstockTypeFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllInstockTypesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        // Get all the instockTypeList where createdBy contains
        defaultInstockTypeFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllInstockTypesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        // Get all the instockTypeList where createdBy does not contain
        defaultInstockTypeFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllInstockTypesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        // Get all the instockTypeList where createdDate equals to
        defaultInstockTypeFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllInstockTypesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        // Get all the instockTypeList where createdDate in
        defaultInstockTypeFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllInstockTypesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        // Get all the instockTypeList where createdDate is not null
        defaultInstockTypeFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllInstockTypesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        // Get all the instockTypeList where lastModifiedBy equals to
        defaultInstockTypeFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllInstockTypesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        // Get all the instockTypeList where lastModifiedBy in
        defaultInstockTypeFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllInstockTypesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        // Get all the instockTypeList where lastModifiedBy is not null
        defaultInstockTypeFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllInstockTypesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        // Get all the instockTypeList where lastModifiedBy contains
        defaultInstockTypeFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllInstockTypesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        // Get all the instockTypeList where lastModifiedBy does not contain
        defaultInstockTypeFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllInstockTypesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        // Get all the instockTypeList where lastModifiedDate equals to
        defaultInstockTypeFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllInstockTypesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        // Get all the instockTypeList where lastModifiedDate in
        defaultInstockTypeFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllInstockTypesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        // Get all the instockTypeList where lastModifiedDate is not null
        defaultInstockTypeFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultInstockTypeFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultInstockTypeShouldBeFound(shouldBeFound);
        defaultInstockTypeShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultInstockTypeShouldBeFound(String filter) throws Exception {
        restInstockTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(instockType.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restInstockTypeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultInstockTypeShouldNotBeFound(String filter) throws Exception {
        restInstockTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restInstockTypeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingInstockType() throws Exception {
        // Get the instockType
        restInstockTypeMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingInstockType() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the instockType
        InstockType updatedInstockType = instockTypeRepository.findById(instockType.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedInstockType are not directly saved in db
        em.detach(updatedInstockType);
        updatedInstockType
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        InstockTypeDTO instockTypeDTO = instockTypeMapper.toDto(updatedInstockType);

        restInstockTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, instockTypeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(instockTypeDTO))
            )
            .andExpect(status().isOk());

        // Validate the InstockType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedInstockTypeToMatchAllProperties(updatedInstockType);
    }

    @Test
    @Transactional
    void putNonExistingInstockType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        instockType.setId(longCount.incrementAndGet());

        // Create the InstockType
        InstockTypeDTO instockTypeDTO = instockTypeMapper.toDto(instockType);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restInstockTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, instockTypeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(instockTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the InstockType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchInstockType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        instockType.setId(longCount.incrementAndGet());

        // Create the InstockType
        InstockTypeDTO instockTypeDTO = instockTypeMapper.toDto(instockType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInstockTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(instockTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the InstockType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamInstockType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        instockType.setId(longCount.incrementAndGet());

        // Create the InstockType
        InstockTypeDTO instockTypeDTO = instockTypeMapper.toDto(instockType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInstockTypeMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(instockTypeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the InstockType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateInstockTypeWithPatch() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the instockType using partial update
        InstockType partialUpdatedInstockType = new InstockType();
        partialUpdatedInstockType.setId(instockType.getId());

        partialUpdatedInstockType
            .code(UPDATED_CODE)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restInstockTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedInstockType.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedInstockType))
            )
            .andExpect(status().isOk());

        // Validate the InstockType in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertInstockTypeUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedInstockType, instockType),
            getPersistedInstockType(instockType)
        );
    }

    @Test
    @Transactional
    void fullUpdateInstockTypeWithPatch() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the instockType using partial update
        InstockType partialUpdatedInstockType = new InstockType();
        partialUpdatedInstockType.setId(instockType.getId());

        partialUpdatedInstockType
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restInstockTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedInstockType.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedInstockType))
            )
            .andExpect(status().isOk());

        // Validate the InstockType in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertInstockTypeUpdatableFieldsEquals(partialUpdatedInstockType, getPersistedInstockType(partialUpdatedInstockType));
    }

    @Test
    @Transactional
    void patchNonExistingInstockType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        instockType.setId(longCount.incrementAndGet());

        // Create the InstockType
        InstockTypeDTO instockTypeDTO = instockTypeMapper.toDto(instockType);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restInstockTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, instockTypeDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(instockTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the InstockType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchInstockType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        instockType.setId(longCount.incrementAndGet());

        // Create the InstockType
        InstockTypeDTO instockTypeDTO = instockTypeMapper.toDto(instockType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInstockTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(instockTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the InstockType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamInstockType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        instockType.setId(longCount.incrementAndGet());

        // Create the InstockType
        InstockTypeDTO instockTypeDTO = instockTypeMapper.toDto(instockType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInstockTypeMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(instockTypeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the InstockType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteInstockType() throws Exception {
        // Initialize the database
        insertedInstockType = instockTypeRepository.saveAndFlush(instockType);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the instockType
        restInstockTypeMockMvc
            .perform(delete(ENTITY_API_URL_ID, instockType.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return instockTypeRepository.count();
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

    protected InstockType getPersistedInstockType(InstockType instockType) {
        return instockTypeRepository.findById(instockType.getId()).orElseThrow();
    }

    protected void assertPersistedInstockTypeToMatchAllProperties(InstockType expectedInstockType) {
        assertInstockTypeAllPropertiesEquals(expectedInstockType, getPersistedInstockType(expectedInstockType));
    }

    protected void assertPersistedInstockTypeToMatchUpdatableProperties(InstockType expectedInstockType) {
        assertInstockTypeAllUpdatablePropertiesEquals(expectedInstockType, getPersistedInstockType(expectedInstockType));
    }
}
