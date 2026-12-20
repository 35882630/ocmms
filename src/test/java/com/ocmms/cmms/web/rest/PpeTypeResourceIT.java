package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.PpeTypeAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.PpeType;
import com.ocmms.cmms.domain.enumeration.PpeCategory;
import com.ocmms.cmms.repository.PpeTypeRepository;
import com.ocmms.cmms.service.dto.PpeTypeDTO;
import com.ocmms.cmms.service.mapper.PpeTypeMapper;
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
 * Integration tests for the {@link PpeTypeResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class PpeTypeResourceIT {

    private static final String DEFAULT_PPE_CODE = "AAAAAAAAAA";
    private static final String UPDATED_PPE_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final PpeCategory DEFAULT_CATEGORY = PpeCategory.HEAD;
    private static final PpeCategory UPDATED_CATEGORY = PpeCategory.EYE_FACE;

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_STANDARD = "AAAAAAAAAA";
    private static final String UPDATED_STANDARD = "BBBBBBBBBB";

    private static final Boolean DEFAULT_ACTIVE = false;
    private static final Boolean UPDATED_ACTIVE = true;

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/ppe-types";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private PpeTypeRepository ppeTypeRepository;

    @Autowired
    private PpeTypeMapper ppeTypeMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restPpeTypeMockMvc;

    private PpeType ppeType;

    private PpeType insertedPpeType;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static PpeType createEntity() {
        return new PpeType()
            .ppeCode(DEFAULT_PPE_CODE)
            .name(DEFAULT_NAME)
            .category(DEFAULT_CATEGORY)
            .description(DEFAULT_DESCRIPTION)
            .standard(DEFAULT_STANDARD)
            .active(DEFAULT_ACTIVE)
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
    public static PpeType createUpdatedEntity() {
        return new PpeType()
            .ppeCode(UPDATED_PPE_CODE)
            .name(UPDATED_NAME)
            .category(UPDATED_CATEGORY)
            .description(UPDATED_DESCRIPTION)
            .standard(UPDATED_STANDARD)
            .active(UPDATED_ACTIVE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        ppeType = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedPpeType != null) {
            ppeTypeRepository.delete(insertedPpeType);
            insertedPpeType = null;
        }
    }

    @Test
    @Transactional
    void createPpeType() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the PpeType
        PpeTypeDTO ppeTypeDTO = ppeTypeMapper.toDto(ppeType);
        var returnedPpeTypeDTO = om.readValue(
            restPpeTypeMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ppeTypeDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            PpeTypeDTO.class
        );

        // Validate the PpeType in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedPpeType = ppeTypeMapper.toEntity(returnedPpeTypeDTO);
        assertPpeTypeUpdatableFieldsEquals(returnedPpeType, getPersistedPpeType(returnedPpeType));

        insertedPpeType = returnedPpeType;
    }

    @Test
    @Transactional
    void createPpeTypeWithExistingId() throws Exception {
        // Create the PpeType with an existing ID
        ppeType.setId(1L);
        PpeTypeDTO ppeTypeDTO = ppeTypeMapper.toDto(ppeType);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restPpeTypeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ppeTypeDTO)))
            .andExpect(status().isBadRequest());

        // Validate the PpeType in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkPpeCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        ppeType.setPpeCode(null);

        // Create the PpeType, which fails.
        PpeTypeDTO ppeTypeDTO = ppeTypeMapper.toDto(ppeType);

        restPpeTypeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ppeTypeDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        ppeType.setName(null);

        // Create the PpeType, which fails.
        PpeTypeDTO ppeTypeDTO = ppeTypeMapper.toDto(ppeType);

        restPpeTypeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ppeTypeDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCategoryIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        ppeType.setCategory(null);

        // Create the PpeType, which fails.
        PpeTypeDTO ppeTypeDTO = ppeTypeMapper.toDto(ppeType);

        restPpeTypeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ppeTypeDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkActiveIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        ppeType.setActive(null);

        // Create the PpeType, which fails.
        PpeTypeDTO ppeTypeDTO = ppeTypeMapper.toDto(ppeType);

        restPpeTypeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ppeTypeDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllPpeTypes() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList
        restPpeTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(ppeType.getId().intValue())))
            .andExpect(jsonPath("$.[*].ppeCode").value(hasItem(DEFAULT_PPE_CODE)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].category").value(hasItem(DEFAULT_CATEGORY.toString())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].standard").value(hasItem(DEFAULT_STANDARD)))
            .andExpect(jsonPath("$.[*].active").value(hasItem(DEFAULT_ACTIVE)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getPpeType() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get the ppeType
        restPpeTypeMockMvc
            .perform(get(ENTITY_API_URL_ID, ppeType.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(ppeType.getId().intValue()))
            .andExpect(jsonPath("$.ppeCode").value(DEFAULT_PPE_CODE))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.category").value(DEFAULT_CATEGORY.toString()))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.standard").value(DEFAULT_STANDARD))
            .andExpect(jsonPath("$.active").value(DEFAULT_ACTIVE))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getPpeTypesByIdFiltering() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        Long id = ppeType.getId();

        defaultPpeTypeFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultPpeTypeFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultPpeTypeFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllPpeTypesByPpeCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where ppeCode equals to
        defaultPpeTypeFiltering("ppeCode.equals=" + DEFAULT_PPE_CODE, "ppeCode.equals=" + UPDATED_PPE_CODE);
    }

    @Test
    @Transactional
    void getAllPpeTypesByPpeCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where ppeCode in
        defaultPpeTypeFiltering("ppeCode.in=" + DEFAULT_PPE_CODE + "," + UPDATED_PPE_CODE, "ppeCode.in=" + UPDATED_PPE_CODE);
    }

    @Test
    @Transactional
    void getAllPpeTypesByPpeCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where ppeCode is not null
        defaultPpeTypeFiltering("ppeCode.specified=true", "ppeCode.specified=false");
    }

    @Test
    @Transactional
    void getAllPpeTypesByPpeCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where ppeCode contains
        defaultPpeTypeFiltering("ppeCode.contains=" + DEFAULT_PPE_CODE, "ppeCode.contains=" + UPDATED_PPE_CODE);
    }

    @Test
    @Transactional
    void getAllPpeTypesByPpeCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where ppeCode does not contain
        defaultPpeTypeFiltering("ppeCode.doesNotContain=" + UPDATED_PPE_CODE, "ppeCode.doesNotContain=" + DEFAULT_PPE_CODE);
    }

    @Test
    @Transactional
    void getAllPpeTypesByNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where name equals to
        defaultPpeTypeFiltering("name.equals=" + DEFAULT_NAME, "name.equals=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllPpeTypesByNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where name in
        defaultPpeTypeFiltering("name.in=" + DEFAULT_NAME + "," + UPDATED_NAME, "name.in=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllPpeTypesByNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where name is not null
        defaultPpeTypeFiltering("name.specified=true", "name.specified=false");
    }

    @Test
    @Transactional
    void getAllPpeTypesByNameContainsSomething() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where name contains
        defaultPpeTypeFiltering("name.contains=" + DEFAULT_NAME, "name.contains=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllPpeTypesByNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where name does not contain
        defaultPpeTypeFiltering("name.doesNotContain=" + UPDATED_NAME, "name.doesNotContain=" + DEFAULT_NAME);
    }

    @Test
    @Transactional
    void getAllPpeTypesByCategoryIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where category equals to
        defaultPpeTypeFiltering("category.equals=" + DEFAULT_CATEGORY, "category.equals=" + UPDATED_CATEGORY);
    }

    @Test
    @Transactional
    void getAllPpeTypesByCategoryIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where category in
        defaultPpeTypeFiltering("category.in=" + DEFAULT_CATEGORY + "," + UPDATED_CATEGORY, "category.in=" + UPDATED_CATEGORY);
    }

    @Test
    @Transactional
    void getAllPpeTypesByCategoryIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where category is not null
        defaultPpeTypeFiltering("category.specified=true", "category.specified=false");
    }

    @Test
    @Transactional
    void getAllPpeTypesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where description equals to
        defaultPpeTypeFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllPpeTypesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where description in
        defaultPpeTypeFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllPpeTypesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where description is not null
        defaultPpeTypeFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllPpeTypesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where description contains
        defaultPpeTypeFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllPpeTypesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where description does not contain
        defaultPpeTypeFiltering("description.doesNotContain=" + UPDATED_DESCRIPTION, "description.doesNotContain=" + DEFAULT_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllPpeTypesByStandardIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where standard equals to
        defaultPpeTypeFiltering("standard.equals=" + DEFAULT_STANDARD, "standard.equals=" + UPDATED_STANDARD);
    }

    @Test
    @Transactional
    void getAllPpeTypesByStandardIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where standard in
        defaultPpeTypeFiltering("standard.in=" + DEFAULT_STANDARD + "," + UPDATED_STANDARD, "standard.in=" + UPDATED_STANDARD);
    }

    @Test
    @Transactional
    void getAllPpeTypesByStandardIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where standard is not null
        defaultPpeTypeFiltering("standard.specified=true", "standard.specified=false");
    }

    @Test
    @Transactional
    void getAllPpeTypesByStandardContainsSomething() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where standard contains
        defaultPpeTypeFiltering("standard.contains=" + DEFAULT_STANDARD, "standard.contains=" + UPDATED_STANDARD);
    }

    @Test
    @Transactional
    void getAllPpeTypesByStandardNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where standard does not contain
        defaultPpeTypeFiltering("standard.doesNotContain=" + UPDATED_STANDARD, "standard.doesNotContain=" + DEFAULT_STANDARD);
    }

    @Test
    @Transactional
    void getAllPpeTypesByActiveIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where active equals to
        defaultPpeTypeFiltering("active.equals=" + DEFAULT_ACTIVE, "active.equals=" + UPDATED_ACTIVE);
    }

    @Test
    @Transactional
    void getAllPpeTypesByActiveIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where active in
        defaultPpeTypeFiltering("active.in=" + DEFAULT_ACTIVE + "," + UPDATED_ACTIVE, "active.in=" + UPDATED_ACTIVE);
    }

    @Test
    @Transactional
    void getAllPpeTypesByActiveIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where active is not null
        defaultPpeTypeFiltering("active.specified=true", "active.specified=false");
    }

    @Test
    @Transactional
    void getAllPpeTypesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where createdBy equals to
        defaultPpeTypeFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllPpeTypesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where createdBy in
        defaultPpeTypeFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllPpeTypesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where createdBy is not null
        defaultPpeTypeFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllPpeTypesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where createdBy contains
        defaultPpeTypeFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllPpeTypesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where createdBy does not contain
        defaultPpeTypeFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllPpeTypesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where createdDate equals to
        defaultPpeTypeFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllPpeTypesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where createdDate in
        defaultPpeTypeFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllPpeTypesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where createdDate is not null
        defaultPpeTypeFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllPpeTypesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where lastModifiedBy equals to
        defaultPpeTypeFiltering("lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY, "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY);
    }

    @Test
    @Transactional
    void getAllPpeTypesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where lastModifiedBy in
        defaultPpeTypeFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllPpeTypesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where lastModifiedBy is not null
        defaultPpeTypeFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllPpeTypesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where lastModifiedBy contains
        defaultPpeTypeFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllPpeTypesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where lastModifiedBy does not contain
        defaultPpeTypeFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllPpeTypesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where lastModifiedDate equals to
        defaultPpeTypeFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllPpeTypesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where lastModifiedDate in
        defaultPpeTypeFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllPpeTypesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        // Get all the ppeTypeList where lastModifiedDate is not null
        defaultPpeTypeFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultPpeTypeFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultPpeTypeShouldBeFound(shouldBeFound);
        defaultPpeTypeShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultPpeTypeShouldBeFound(String filter) throws Exception {
        restPpeTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(ppeType.getId().intValue())))
            .andExpect(jsonPath("$.[*].ppeCode").value(hasItem(DEFAULT_PPE_CODE)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].category").value(hasItem(DEFAULT_CATEGORY.toString())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].standard").value(hasItem(DEFAULT_STANDARD)))
            .andExpect(jsonPath("$.[*].active").value(hasItem(DEFAULT_ACTIVE)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restPpeTypeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultPpeTypeShouldNotBeFound(String filter) throws Exception {
        restPpeTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restPpeTypeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingPpeType() throws Exception {
        // Get the ppeType
        restPpeTypeMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingPpeType() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the ppeType
        PpeType updatedPpeType = ppeTypeRepository.findById(ppeType.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedPpeType are not directly saved in db
        em.detach(updatedPpeType);
        updatedPpeType
            .ppeCode(UPDATED_PPE_CODE)
            .name(UPDATED_NAME)
            .category(UPDATED_CATEGORY)
            .description(UPDATED_DESCRIPTION)
            .standard(UPDATED_STANDARD)
            .active(UPDATED_ACTIVE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        PpeTypeDTO ppeTypeDTO = ppeTypeMapper.toDto(updatedPpeType);

        restPpeTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, ppeTypeDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ppeTypeDTO))
            )
            .andExpect(status().isOk());

        // Validate the PpeType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedPpeTypeToMatchAllProperties(updatedPpeType);
    }

    @Test
    @Transactional
    void putNonExistingPpeType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ppeType.setId(longCount.incrementAndGet());

        // Create the PpeType
        PpeTypeDTO ppeTypeDTO = ppeTypeMapper.toDto(ppeType);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPpeTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, ppeTypeDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ppeTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PpeType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchPpeType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ppeType.setId(longCount.incrementAndGet());

        // Create the PpeType
        PpeTypeDTO ppeTypeDTO = ppeTypeMapper.toDto(ppeType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPpeTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(ppeTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PpeType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamPpeType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ppeType.setId(longCount.incrementAndGet());

        // Create the PpeType
        PpeTypeDTO ppeTypeDTO = ppeTypeMapper.toDto(ppeType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPpeTypeMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ppeTypeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the PpeType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdatePpeTypeWithPatch() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the ppeType using partial update
        PpeType partialUpdatedPpeType = new PpeType();
        partialUpdatedPpeType.setId(ppeType.getId());

        partialUpdatedPpeType
            .category(UPDATED_CATEGORY)
            .description(UPDATED_DESCRIPTION)
            .standard(UPDATED_STANDARD)
            .active(UPDATED_ACTIVE)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restPpeTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedPpeType.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedPpeType))
            )
            .andExpect(status().isOk());

        // Validate the PpeType in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPpeTypeUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedPpeType, ppeType), getPersistedPpeType(ppeType));
    }

    @Test
    @Transactional
    void fullUpdatePpeTypeWithPatch() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the ppeType using partial update
        PpeType partialUpdatedPpeType = new PpeType();
        partialUpdatedPpeType.setId(ppeType.getId());

        partialUpdatedPpeType
            .ppeCode(UPDATED_PPE_CODE)
            .name(UPDATED_NAME)
            .category(UPDATED_CATEGORY)
            .description(UPDATED_DESCRIPTION)
            .standard(UPDATED_STANDARD)
            .active(UPDATED_ACTIVE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restPpeTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedPpeType.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedPpeType))
            )
            .andExpect(status().isOk());

        // Validate the PpeType in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPpeTypeUpdatableFieldsEquals(partialUpdatedPpeType, getPersistedPpeType(partialUpdatedPpeType));
    }

    @Test
    @Transactional
    void patchNonExistingPpeType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ppeType.setId(longCount.incrementAndGet());

        // Create the PpeType
        PpeTypeDTO ppeTypeDTO = ppeTypeMapper.toDto(ppeType);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPpeTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, ppeTypeDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(ppeTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PpeType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchPpeType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ppeType.setId(longCount.incrementAndGet());

        // Create the PpeType
        PpeTypeDTO ppeTypeDTO = ppeTypeMapper.toDto(ppeType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPpeTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(ppeTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PpeType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamPpeType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ppeType.setId(longCount.incrementAndGet());

        // Create the PpeType
        PpeTypeDTO ppeTypeDTO = ppeTypeMapper.toDto(ppeType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPpeTypeMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(ppeTypeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the PpeType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deletePpeType() throws Exception {
        // Initialize the database
        insertedPpeType = ppeTypeRepository.saveAndFlush(ppeType);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the ppeType
        restPpeTypeMockMvc
            .perform(delete(ENTITY_API_URL_ID, ppeType.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return ppeTypeRepository.count();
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

    protected PpeType getPersistedPpeType(PpeType ppeType) {
        return ppeTypeRepository.findById(ppeType.getId()).orElseThrow();
    }

    protected void assertPersistedPpeTypeToMatchAllProperties(PpeType expectedPpeType) {
        assertPpeTypeAllPropertiesEquals(expectedPpeType, getPersistedPpeType(expectedPpeType));
    }

    protected void assertPersistedPpeTypeToMatchUpdatableProperties(PpeType expectedPpeType) {
        assertPpeTypeAllUpdatablePropertiesEquals(expectedPpeType, getPersistedPpeType(expectedPpeType));
    }
}
