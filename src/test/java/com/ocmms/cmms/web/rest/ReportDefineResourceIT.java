package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ReportDefineAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.ReportDefine;
import com.ocmms.cmms.domain.ReportTemplate;
import com.ocmms.cmms.repository.ReportDefineRepository;
import com.ocmms.cmms.service.dto.ReportDefineDTO;
import com.ocmms.cmms.service.mapper.ReportDefineMapper;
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
 * Integration tests for the {@link ReportDefineResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ReportDefineResourceIT {

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_PARAMETERS = "AAAAAAAAAA";
    private static final String UPDATED_PARAMETERS = "BBBBBBBBBB";

    private static final String DEFAULT_TITLE = "AAAAAAAAAA";
    private static final String UPDATED_TITLE = "BBBBBBBBBB";

    private static final String DEFAULT_ENTITY_NAME = "AAAAAAAAAA";
    private static final String UPDATED_ENTITY_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/report-defines";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ReportDefineRepository reportDefineRepository;

    @Autowired
    private ReportDefineMapper reportDefineMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restReportDefineMockMvc;

    private ReportDefine reportDefine;

    private ReportDefine insertedReportDefine;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ReportDefine createEntity() {
        return new ReportDefine()
            .name(DEFAULT_NAME)
            .parameters(DEFAULT_PARAMETERS)
            .title(DEFAULT_TITLE)
            .entityName(DEFAULT_ENTITY_NAME)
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
    public static ReportDefine createUpdatedEntity() {
        return new ReportDefine()
            .name(UPDATED_NAME)
            .parameters(UPDATED_PARAMETERS)
            .title(UPDATED_TITLE)
            .entityName(UPDATED_ENTITY_NAME)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        reportDefine = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedReportDefine != null) {
            reportDefineRepository.delete(insertedReportDefine);
            insertedReportDefine = null;
        }
    }

    @Test
    @Transactional
    void createReportDefine() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ReportDefine
        ReportDefineDTO reportDefineDTO = reportDefineMapper.toDto(reportDefine);
        var returnedReportDefineDTO = om.readValue(
            restReportDefineMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(reportDefineDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ReportDefineDTO.class
        );

        // Validate the ReportDefine in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedReportDefine = reportDefineMapper.toEntity(returnedReportDefineDTO);
        assertReportDefineUpdatableFieldsEquals(returnedReportDefine, getPersistedReportDefine(returnedReportDefine));

        insertedReportDefine = returnedReportDefine;
    }

    @Test
    @Transactional
    void createReportDefineWithExistingId() throws Exception {
        // Create the ReportDefine with an existing ID
        reportDefine.setId(1L);
        ReportDefineDTO reportDefineDTO = reportDefineMapper.toDto(reportDefine);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restReportDefineMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(reportDefineDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ReportDefine in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllReportDefines() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList
        restReportDefineMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(reportDefine.getId().intValue())))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].parameters").value(hasItem(DEFAULT_PARAMETERS)))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].entityName").value(hasItem(DEFAULT_ENTITY_NAME)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getReportDefine() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get the reportDefine
        restReportDefineMockMvc
            .perform(get(ENTITY_API_URL_ID, reportDefine.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(reportDefine.getId().intValue()))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.parameters").value(DEFAULT_PARAMETERS))
            .andExpect(jsonPath("$.title").value(DEFAULT_TITLE))
            .andExpect(jsonPath("$.entityName").value(DEFAULT_ENTITY_NAME))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getReportDefinesByIdFiltering() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        Long id = reportDefine.getId();

        defaultReportDefineFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultReportDefineFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultReportDefineFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllReportDefinesByNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where name equals to
        defaultReportDefineFiltering("name.equals=" + DEFAULT_NAME, "name.equals=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllReportDefinesByNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where name in
        defaultReportDefineFiltering("name.in=" + DEFAULT_NAME + "," + UPDATED_NAME, "name.in=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllReportDefinesByNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where name is not null
        defaultReportDefineFiltering("name.specified=true", "name.specified=false");
    }

    @Test
    @Transactional
    void getAllReportDefinesByNameContainsSomething() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where name contains
        defaultReportDefineFiltering("name.contains=" + DEFAULT_NAME, "name.contains=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllReportDefinesByNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where name does not contain
        defaultReportDefineFiltering("name.doesNotContain=" + UPDATED_NAME, "name.doesNotContain=" + DEFAULT_NAME);
    }

    @Test
    @Transactional
    void getAllReportDefinesByParametersIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where parameters equals to
        defaultReportDefineFiltering("parameters.equals=" + DEFAULT_PARAMETERS, "parameters.equals=" + UPDATED_PARAMETERS);
    }

    @Test
    @Transactional
    void getAllReportDefinesByParametersIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where parameters in
        defaultReportDefineFiltering(
            "parameters.in=" + DEFAULT_PARAMETERS + "," + UPDATED_PARAMETERS,
            "parameters.in=" + UPDATED_PARAMETERS
        );
    }

    @Test
    @Transactional
    void getAllReportDefinesByParametersIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where parameters is not null
        defaultReportDefineFiltering("parameters.specified=true", "parameters.specified=false");
    }

    @Test
    @Transactional
    void getAllReportDefinesByParametersContainsSomething() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where parameters contains
        defaultReportDefineFiltering("parameters.contains=" + DEFAULT_PARAMETERS, "parameters.contains=" + UPDATED_PARAMETERS);
    }

    @Test
    @Transactional
    void getAllReportDefinesByParametersNotContainsSomething() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where parameters does not contain
        defaultReportDefineFiltering("parameters.doesNotContain=" + UPDATED_PARAMETERS, "parameters.doesNotContain=" + DEFAULT_PARAMETERS);
    }

    @Test
    @Transactional
    void getAllReportDefinesByTitleIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where title equals to
        defaultReportDefineFiltering("title.equals=" + DEFAULT_TITLE, "title.equals=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllReportDefinesByTitleIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where title in
        defaultReportDefineFiltering("title.in=" + DEFAULT_TITLE + "," + UPDATED_TITLE, "title.in=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllReportDefinesByTitleIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where title is not null
        defaultReportDefineFiltering("title.specified=true", "title.specified=false");
    }

    @Test
    @Transactional
    void getAllReportDefinesByTitleContainsSomething() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where title contains
        defaultReportDefineFiltering("title.contains=" + DEFAULT_TITLE, "title.contains=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllReportDefinesByTitleNotContainsSomething() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where title does not contain
        defaultReportDefineFiltering("title.doesNotContain=" + UPDATED_TITLE, "title.doesNotContain=" + DEFAULT_TITLE);
    }

    @Test
    @Transactional
    void getAllReportDefinesByEntityNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where entityName equals to
        defaultReportDefineFiltering("entityName.equals=" + DEFAULT_ENTITY_NAME, "entityName.equals=" + UPDATED_ENTITY_NAME);
    }

    @Test
    @Transactional
    void getAllReportDefinesByEntityNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where entityName in
        defaultReportDefineFiltering(
            "entityName.in=" + DEFAULT_ENTITY_NAME + "," + UPDATED_ENTITY_NAME,
            "entityName.in=" + UPDATED_ENTITY_NAME
        );
    }

    @Test
    @Transactional
    void getAllReportDefinesByEntityNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where entityName is not null
        defaultReportDefineFiltering("entityName.specified=true", "entityName.specified=false");
    }

    @Test
    @Transactional
    void getAllReportDefinesByEntityNameContainsSomething() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where entityName contains
        defaultReportDefineFiltering("entityName.contains=" + DEFAULT_ENTITY_NAME, "entityName.contains=" + UPDATED_ENTITY_NAME);
    }

    @Test
    @Transactional
    void getAllReportDefinesByEntityNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where entityName does not contain
        defaultReportDefineFiltering(
            "entityName.doesNotContain=" + UPDATED_ENTITY_NAME,
            "entityName.doesNotContain=" + DEFAULT_ENTITY_NAME
        );
    }

    @Test
    @Transactional
    void getAllReportDefinesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where createdBy equals to
        defaultReportDefineFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllReportDefinesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where createdBy in
        defaultReportDefineFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllReportDefinesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where createdBy is not null
        defaultReportDefineFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllReportDefinesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where createdBy contains
        defaultReportDefineFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllReportDefinesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where createdBy does not contain
        defaultReportDefineFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllReportDefinesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where createdDate equals to
        defaultReportDefineFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllReportDefinesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where createdDate in
        defaultReportDefineFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllReportDefinesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where createdDate is not null
        defaultReportDefineFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllReportDefinesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where lastModifiedBy equals to
        defaultReportDefineFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllReportDefinesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where lastModifiedBy in
        defaultReportDefineFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllReportDefinesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where lastModifiedBy is not null
        defaultReportDefineFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllReportDefinesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where lastModifiedBy contains
        defaultReportDefineFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllReportDefinesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where lastModifiedBy does not contain
        defaultReportDefineFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllReportDefinesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where lastModifiedDate equals to
        defaultReportDefineFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllReportDefinesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where lastModifiedDate in
        defaultReportDefineFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllReportDefinesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        // Get all the reportDefineList where lastModifiedDate is not null
        defaultReportDefineFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllReportDefinesByReportTemplateIsEqualToSomething() throws Exception {
        ReportTemplate reportTemplate;
        if (TestUtil.findAll(em, ReportTemplate.class).isEmpty()) {
            reportDefineRepository.saveAndFlush(reportDefine);
            reportTemplate = ReportTemplateResourceIT.createEntity();
        } else {
            reportTemplate = TestUtil.findAll(em, ReportTemplate.class).getFirst();
        }
        em.persist(reportTemplate);
        em.flush();
        reportDefine.addReportTemplate(reportTemplate);
        reportDefineRepository.saveAndFlush(reportDefine);
        Long reportTemplateId = reportTemplate.getId();
        // Get all the reportDefineList where reportTemplate equals to reportTemplateId
        defaultReportDefineShouldBeFound("reportTemplateId.equals=" + reportTemplateId);

        // Get all the reportDefineList where reportTemplate equals to (reportTemplateId + 1)
        defaultReportDefineShouldNotBeFound("reportTemplateId.equals=" + (reportTemplateId + 1));
    }

    private void defaultReportDefineFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultReportDefineShouldBeFound(shouldBeFound);
        defaultReportDefineShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultReportDefineShouldBeFound(String filter) throws Exception {
        restReportDefineMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(reportDefine.getId().intValue())))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].parameters").value(hasItem(DEFAULT_PARAMETERS)))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].entityName").value(hasItem(DEFAULT_ENTITY_NAME)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restReportDefineMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultReportDefineShouldNotBeFound(String filter) throws Exception {
        restReportDefineMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restReportDefineMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingReportDefine() throws Exception {
        // Get the reportDefine
        restReportDefineMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingReportDefine() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the reportDefine
        ReportDefine updatedReportDefine = reportDefineRepository.findById(reportDefine.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedReportDefine are not directly saved in db
        em.detach(updatedReportDefine);
        updatedReportDefine
            .name(UPDATED_NAME)
            .parameters(UPDATED_PARAMETERS)
            .title(UPDATED_TITLE)
            .entityName(UPDATED_ENTITY_NAME)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        ReportDefineDTO reportDefineDTO = reportDefineMapper.toDto(updatedReportDefine);

        restReportDefineMockMvc
            .perform(
                put(ENTITY_API_URL_ID, reportDefineDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(reportDefineDTO))
            )
            .andExpect(status().isOk());

        // Validate the ReportDefine in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedReportDefineToMatchAllProperties(updatedReportDefine);
    }

    @Test
    @Transactional
    void putNonExistingReportDefine() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reportDefine.setId(longCount.incrementAndGet());

        // Create the ReportDefine
        ReportDefineDTO reportDefineDTO = reportDefineMapper.toDto(reportDefine);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restReportDefineMockMvc
            .perform(
                put(ENTITY_API_URL_ID, reportDefineDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(reportDefineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ReportDefine in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchReportDefine() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reportDefine.setId(longCount.incrementAndGet());

        // Create the ReportDefine
        ReportDefineDTO reportDefineDTO = reportDefineMapper.toDto(reportDefine);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restReportDefineMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(reportDefineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ReportDefine in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamReportDefine() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reportDefine.setId(longCount.incrementAndGet());

        // Create the ReportDefine
        ReportDefineDTO reportDefineDTO = reportDefineMapper.toDto(reportDefine);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restReportDefineMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(reportDefineDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ReportDefine in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateReportDefineWithPatch() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the reportDefine using partial update
        ReportDefine partialUpdatedReportDefine = new ReportDefine();
        partialUpdatedReportDefine.setId(reportDefine.getId());

        partialUpdatedReportDefine
            .name(UPDATED_NAME)
            .parameters(UPDATED_PARAMETERS)
            .entityName(UPDATED_ENTITY_NAME)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restReportDefineMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedReportDefine.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedReportDefine))
            )
            .andExpect(status().isOk());

        // Validate the ReportDefine in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertReportDefineUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedReportDefine, reportDefine),
            getPersistedReportDefine(reportDefine)
        );
    }

    @Test
    @Transactional
    void fullUpdateReportDefineWithPatch() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the reportDefine using partial update
        ReportDefine partialUpdatedReportDefine = new ReportDefine();
        partialUpdatedReportDefine.setId(reportDefine.getId());

        partialUpdatedReportDefine
            .name(UPDATED_NAME)
            .parameters(UPDATED_PARAMETERS)
            .title(UPDATED_TITLE)
            .entityName(UPDATED_ENTITY_NAME)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restReportDefineMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedReportDefine.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedReportDefine))
            )
            .andExpect(status().isOk());

        // Validate the ReportDefine in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertReportDefineUpdatableFieldsEquals(partialUpdatedReportDefine, getPersistedReportDefine(partialUpdatedReportDefine));
    }

    @Test
    @Transactional
    void patchNonExistingReportDefine() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reportDefine.setId(longCount.incrementAndGet());

        // Create the ReportDefine
        ReportDefineDTO reportDefineDTO = reportDefineMapper.toDto(reportDefine);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restReportDefineMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, reportDefineDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(reportDefineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ReportDefine in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchReportDefine() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reportDefine.setId(longCount.incrementAndGet());

        // Create the ReportDefine
        ReportDefineDTO reportDefineDTO = reportDefineMapper.toDto(reportDefine);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restReportDefineMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(reportDefineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ReportDefine in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamReportDefine() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reportDefine.setId(longCount.incrementAndGet());

        // Create the ReportDefine
        ReportDefineDTO reportDefineDTO = reportDefineMapper.toDto(reportDefine);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restReportDefineMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(reportDefineDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ReportDefine in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteReportDefine() throws Exception {
        // Initialize the database
        insertedReportDefine = reportDefineRepository.saveAndFlush(reportDefine);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the reportDefine
        restReportDefineMockMvc
            .perform(delete(ENTITY_API_URL_ID, reportDefine.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return reportDefineRepository.count();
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

    protected ReportDefine getPersistedReportDefine(ReportDefine reportDefine) {
        return reportDefineRepository.findById(reportDefine.getId()).orElseThrow();
    }

    protected void assertPersistedReportDefineToMatchAllProperties(ReportDefine expectedReportDefine) {
        assertReportDefineAllPropertiesEquals(expectedReportDefine, getPersistedReportDefine(expectedReportDefine));
    }

    protected void assertPersistedReportDefineToMatchUpdatableProperties(ReportDefine expectedReportDefine) {
        assertReportDefineAllUpdatablePropertiesEquals(expectedReportDefine, getPersistedReportDefine(expectedReportDefine));
    }
}
