package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.AbcIndicatorAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.AbcIndicator;
import com.ocmms.cmms.repository.AbcIndicatorRepository;
import com.ocmms.cmms.service.dto.AbcIndicatorDTO;
import com.ocmms.cmms.service.mapper.AbcIndicatorMapper;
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
 * Integration tests for the {@link AbcIndicatorResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class AbcIndicatorResourceIT {

    private static final String DEFAULT_RISK_LEVEL = "AAAAAAAAAA";
    private static final String UPDATED_RISK_LEVEL = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_STATUS = "AAAAAAAAAA";
    private static final String UPDATED_STATUS = "BBBBBBBBBB";

    private static final String DEFAULT_INDICATOR = "AAAAAAAAAA";
    private static final String UPDATED_INDICATOR = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/abc-indicators";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private AbcIndicatorRepository abcIndicatorRepository;

    @Autowired
    private AbcIndicatorMapper abcIndicatorMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAbcIndicatorMockMvc;

    private AbcIndicator abcIndicator;

    private AbcIndicator insertedAbcIndicator;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AbcIndicator createEntity() {
        return new AbcIndicator()
            .riskLevel(DEFAULT_RISK_LEVEL)
            .description(DEFAULT_DESCRIPTION)
            .status(DEFAULT_STATUS)
            .indicator(DEFAULT_INDICATOR)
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
    public static AbcIndicator createUpdatedEntity() {
        return new AbcIndicator()
            .riskLevel(UPDATED_RISK_LEVEL)
            .description(UPDATED_DESCRIPTION)
            .status(UPDATED_STATUS)
            .indicator(UPDATED_INDICATOR)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        abcIndicator = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedAbcIndicator != null) {
            abcIndicatorRepository.delete(insertedAbcIndicator);
            insertedAbcIndicator = null;
        }
    }

    @Test
    @Transactional
    void createAbcIndicator() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the AbcIndicator
        AbcIndicatorDTO abcIndicatorDTO = abcIndicatorMapper.toDto(abcIndicator);
        var returnedAbcIndicatorDTO = om.readValue(
            restAbcIndicatorMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(abcIndicatorDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            AbcIndicatorDTO.class
        );

        // Validate the AbcIndicator in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedAbcIndicator = abcIndicatorMapper.toEntity(returnedAbcIndicatorDTO);
        assertAbcIndicatorUpdatableFieldsEquals(returnedAbcIndicator, getPersistedAbcIndicator(returnedAbcIndicator));

        insertedAbcIndicator = returnedAbcIndicator;
    }

    @Test
    @Transactional
    void createAbcIndicatorWithExistingId() throws Exception {
        // Create the AbcIndicator with an existing ID
        abcIndicator.setId(1L);
        AbcIndicatorDTO abcIndicatorDTO = abcIndicatorMapper.toDto(abcIndicator);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAbcIndicatorMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(abcIndicatorDTO)))
            .andExpect(status().isBadRequest());

        // Validate the AbcIndicator in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllAbcIndicators() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList
        restAbcIndicatorMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(abcIndicator.getId().intValue())))
            .andExpect(jsonPath("$.[*].riskLevel").value(hasItem(DEFAULT_RISK_LEVEL)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS)))
            .andExpect(jsonPath("$.[*].indicator").value(hasItem(DEFAULT_INDICATOR)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getAbcIndicator() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get the abcIndicator
        restAbcIndicatorMockMvc
            .perform(get(ENTITY_API_URL_ID, abcIndicator.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(abcIndicator.getId().intValue()))
            .andExpect(jsonPath("$.riskLevel").value(DEFAULT_RISK_LEVEL))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS))
            .andExpect(jsonPath("$.indicator").value(DEFAULT_INDICATOR))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getAbcIndicatorsByIdFiltering() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        Long id = abcIndicator.getId();

        defaultAbcIndicatorFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultAbcIndicatorFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultAbcIndicatorFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByRiskLevelIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where riskLevel equals to
        defaultAbcIndicatorFiltering("riskLevel.equals=" + DEFAULT_RISK_LEVEL, "riskLevel.equals=" + UPDATED_RISK_LEVEL);
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByRiskLevelIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where riskLevel in
        defaultAbcIndicatorFiltering("riskLevel.in=" + DEFAULT_RISK_LEVEL + "," + UPDATED_RISK_LEVEL, "riskLevel.in=" + UPDATED_RISK_LEVEL);
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByRiskLevelIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where riskLevel is not null
        defaultAbcIndicatorFiltering("riskLevel.specified=true", "riskLevel.specified=false");
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByRiskLevelContainsSomething() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where riskLevel contains
        defaultAbcIndicatorFiltering("riskLevel.contains=" + DEFAULT_RISK_LEVEL, "riskLevel.contains=" + UPDATED_RISK_LEVEL);
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByRiskLevelNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where riskLevel does not contain
        defaultAbcIndicatorFiltering("riskLevel.doesNotContain=" + UPDATED_RISK_LEVEL, "riskLevel.doesNotContain=" + DEFAULT_RISK_LEVEL);
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where description equals to
        defaultAbcIndicatorFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where description in
        defaultAbcIndicatorFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where description is not null
        defaultAbcIndicatorFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where description contains
        defaultAbcIndicatorFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where description does not contain
        defaultAbcIndicatorFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where status equals to
        defaultAbcIndicatorFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where status in
        defaultAbcIndicatorFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where status is not null
        defaultAbcIndicatorFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByStatusContainsSomething() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where status contains
        defaultAbcIndicatorFiltering("status.contains=" + DEFAULT_STATUS, "status.contains=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByStatusNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where status does not contain
        defaultAbcIndicatorFiltering("status.doesNotContain=" + UPDATED_STATUS, "status.doesNotContain=" + DEFAULT_STATUS);
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByIndicatorIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where indicator equals to
        defaultAbcIndicatorFiltering("indicator.equals=" + DEFAULT_INDICATOR, "indicator.equals=" + UPDATED_INDICATOR);
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByIndicatorIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where indicator in
        defaultAbcIndicatorFiltering("indicator.in=" + DEFAULT_INDICATOR + "," + UPDATED_INDICATOR, "indicator.in=" + UPDATED_INDICATOR);
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByIndicatorIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where indicator is not null
        defaultAbcIndicatorFiltering("indicator.specified=true", "indicator.specified=false");
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByIndicatorContainsSomething() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where indicator contains
        defaultAbcIndicatorFiltering("indicator.contains=" + DEFAULT_INDICATOR, "indicator.contains=" + UPDATED_INDICATOR);
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByIndicatorNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where indicator does not contain
        defaultAbcIndicatorFiltering("indicator.doesNotContain=" + UPDATED_INDICATOR, "indicator.doesNotContain=" + DEFAULT_INDICATOR);
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where createdBy equals to
        defaultAbcIndicatorFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where createdBy in
        defaultAbcIndicatorFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where createdBy is not null
        defaultAbcIndicatorFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where createdBy contains
        defaultAbcIndicatorFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where createdBy does not contain
        defaultAbcIndicatorFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where createdDate equals to
        defaultAbcIndicatorFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where createdDate in
        defaultAbcIndicatorFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where createdDate is not null
        defaultAbcIndicatorFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where lastModifiedBy equals to
        defaultAbcIndicatorFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where lastModifiedBy in
        defaultAbcIndicatorFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where lastModifiedBy is not null
        defaultAbcIndicatorFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where lastModifiedBy contains
        defaultAbcIndicatorFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where lastModifiedBy does not contain
        defaultAbcIndicatorFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where lastModifiedDate equals to
        defaultAbcIndicatorFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where lastModifiedDate in
        defaultAbcIndicatorFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllAbcIndicatorsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        // Get all the abcIndicatorList where lastModifiedDate is not null
        defaultAbcIndicatorFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultAbcIndicatorFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultAbcIndicatorShouldBeFound(shouldBeFound);
        defaultAbcIndicatorShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultAbcIndicatorShouldBeFound(String filter) throws Exception {
        restAbcIndicatorMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(abcIndicator.getId().intValue())))
            .andExpect(jsonPath("$.[*].riskLevel").value(hasItem(DEFAULT_RISK_LEVEL)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS)))
            .andExpect(jsonPath("$.[*].indicator").value(hasItem(DEFAULT_INDICATOR)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restAbcIndicatorMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultAbcIndicatorShouldNotBeFound(String filter) throws Exception {
        restAbcIndicatorMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restAbcIndicatorMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingAbcIndicator() throws Exception {
        // Get the abcIndicator
        restAbcIndicatorMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingAbcIndicator() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the abcIndicator
        AbcIndicator updatedAbcIndicator = abcIndicatorRepository.findById(abcIndicator.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAbcIndicator are not directly saved in db
        em.detach(updatedAbcIndicator);
        updatedAbcIndicator
            .riskLevel(UPDATED_RISK_LEVEL)
            .description(UPDATED_DESCRIPTION)
            .status(UPDATED_STATUS)
            .indicator(UPDATED_INDICATOR)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        AbcIndicatorDTO abcIndicatorDTO = abcIndicatorMapper.toDto(updatedAbcIndicator);

        restAbcIndicatorMockMvc
            .perform(
                put(ENTITY_API_URL_ID, abcIndicatorDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(abcIndicatorDTO))
            )
            .andExpect(status().isOk());

        // Validate the AbcIndicator in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedAbcIndicatorToMatchAllProperties(updatedAbcIndicator);
    }

    @Test
    @Transactional
    void putNonExistingAbcIndicator() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        abcIndicator.setId(longCount.incrementAndGet());

        // Create the AbcIndicator
        AbcIndicatorDTO abcIndicatorDTO = abcIndicatorMapper.toDto(abcIndicator);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAbcIndicatorMockMvc
            .perform(
                put(ENTITY_API_URL_ID, abcIndicatorDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(abcIndicatorDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AbcIndicator in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAbcIndicator() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        abcIndicator.setId(longCount.incrementAndGet());

        // Create the AbcIndicator
        AbcIndicatorDTO abcIndicatorDTO = abcIndicatorMapper.toDto(abcIndicator);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAbcIndicatorMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(abcIndicatorDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AbcIndicator in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAbcIndicator() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        abcIndicator.setId(longCount.incrementAndGet());

        // Create the AbcIndicator
        AbcIndicatorDTO abcIndicatorDTO = abcIndicatorMapper.toDto(abcIndicator);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAbcIndicatorMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(abcIndicatorDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AbcIndicator in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAbcIndicatorWithPatch() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the abcIndicator using partial update
        AbcIndicator partialUpdatedAbcIndicator = new AbcIndicator();
        partialUpdatedAbcIndicator.setId(abcIndicator.getId());

        partialUpdatedAbcIndicator
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restAbcIndicatorMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAbcIndicator.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAbcIndicator))
            )
            .andExpect(status().isOk());

        // Validate the AbcIndicator in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAbcIndicatorUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedAbcIndicator, abcIndicator),
            getPersistedAbcIndicator(abcIndicator)
        );
    }

    @Test
    @Transactional
    void fullUpdateAbcIndicatorWithPatch() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the abcIndicator using partial update
        AbcIndicator partialUpdatedAbcIndicator = new AbcIndicator();
        partialUpdatedAbcIndicator.setId(abcIndicator.getId());

        partialUpdatedAbcIndicator
            .riskLevel(UPDATED_RISK_LEVEL)
            .description(UPDATED_DESCRIPTION)
            .status(UPDATED_STATUS)
            .indicator(UPDATED_INDICATOR)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restAbcIndicatorMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAbcIndicator.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAbcIndicator))
            )
            .andExpect(status().isOk());

        // Validate the AbcIndicator in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAbcIndicatorUpdatableFieldsEquals(partialUpdatedAbcIndicator, getPersistedAbcIndicator(partialUpdatedAbcIndicator));
    }

    @Test
    @Transactional
    void patchNonExistingAbcIndicator() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        abcIndicator.setId(longCount.incrementAndGet());

        // Create the AbcIndicator
        AbcIndicatorDTO abcIndicatorDTO = abcIndicatorMapper.toDto(abcIndicator);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAbcIndicatorMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, abcIndicatorDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(abcIndicatorDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AbcIndicator in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAbcIndicator() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        abcIndicator.setId(longCount.incrementAndGet());

        // Create the AbcIndicator
        AbcIndicatorDTO abcIndicatorDTO = abcIndicatorMapper.toDto(abcIndicator);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAbcIndicatorMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(abcIndicatorDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AbcIndicator in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAbcIndicator() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        abcIndicator.setId(longCount.incrementAndGet());

        // Create the AbcIndicator
        AbcIndicatorDTO abcIndicatorDTO = abcIndicatorMapper.toDto(abcIndicator);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAbcIndicatorMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(abcIndicatorDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AbcIndicator in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAbcIndicator() throws Exception {
        // Initialize the database
        insertedAbcIndicator = abcIndicatorRepository.saveAndFlush(abcIndicator);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the abcIndicator
        restAbcIndicatorMockMvc
            .perform(delete(ENTITY_API_URL_ID, abcIndicator.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return abcIndicatorRepository.count();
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

    protected AbcIndicator getPersistedAbcIndicator(AbcIndicator abcIndicator) {
        return abcIndicatorRepository.findById(abcIndicator.getId()).orElseThrow();
    }

    protected void assertPersistedAbcIndicatorToMatchAllProperties(AbcIndicator expectedAbcIndicator) {
        assertAbcIndicatorAllPropertiesEquals(expectedAbcIndicator, getPersistedAbcIndicator(expectedAbcIndicator));
    }

    protected void assertPersistedAbcIndicatorToMatchUpdatableProperties(AbcIndicator expectedAbcIndicator) {
        assertAbcIndicatorAllUpdatablePropertiesEquals(expectedAbcIndicator, getPersistedAbcIndicator(expectedAbcIndicator));
    }
}
