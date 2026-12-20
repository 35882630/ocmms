package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.DashboardTopicAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.DashboardTopic;
import com.ocmms.cmms.domain.enumeration.Topic;
import com.ocmms.cmms.repository.DashboardTopicRepository;
import com.ocmms.cmms.service.dto.DashboardTopicDTO;
import com.ocmms.cmms.service.mapper.DashboardTopicMapper;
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
 * Integration tests for the {@link DashboardTopicResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class DashboardTopicResourceIT {

    private static final String DEFAULT_TITLE = "AAAAAAAAAA";
    private static final String UPDATED_TITLE = "BBBBBBBBBB";

    private static final String DEFAULT_DEPARTMENT = "AAAAAAAAAA";
    private static final String UPDATED_DEPARTMENT = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final Topic DEFAULT_TOPIC = Topic.SHER;
    private static final Topic UPDATED_TOPIC = Topic.PLANT_STATUS;

    private static final Boolean DEFAULT_ENABLED = false;
    private static final Boolean UPDATED_ENABLED = true;

    private static final String DEFAULT_CRON_EXPRESSION = "AAAAAAAAAA";
    private static final String UPDATED_CRON_EXPRESSION = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/dashboard-topics";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private DashboardTopicRepository dashboardTopicRepository;

    @Autowired
    private DashboardTopicMapper dashboardTopicMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restDashboardTopicMockMvc;

    private DashboardTopic dashboardTopic;

    private DashboardTopic insertedDashboardTopic;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DashboardTopic createEntity() {
        return new DashboardTopic()
            .title(DEFAULT_TITLE)
            .department(DEFAULT_DEPARTMENT)
            .description(DEFAULT_DESCRIPTION)
            .topic(DEFAULT_TOPIC)
            .enabled(DEFAULT_ENABLED)
            .cronExpression(DEFAULT_CRON_EXPRESSION)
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
    public static DashboardTopic createUpdatedEntity() {
        return new DashboardTopic()
            .title(UPDATED_TITLE)
            .department(UPDATED_DEPARTMENT)
            .description(UPDATED_DESCRIPTION)
            .topic(UPDATED_TOPIC)
            .enabled(UPDATED_ENABLED)
            .cronExpression(UPDATED_CRON_EXPRESSION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        dashboardTopic = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedDashboardTopic != null) {
            dashboardTopicRepository.delete(insertedDashboardTopic);
            insertedDashboardTopic = null;
        }
    }

    @Test
    @Transactional
    void createDashboardTopic() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the DashboardTopic
        DashboardTopicDTO dashboardTopicDTO = dashboardTopicMapper.toDto(dashboardTopic);
        var returnedDashboardTopicDTO = om.readValue(
            restDashboardTopicMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(dashboardTopicDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            DashboardTopicDTO.class
        );

        // Validate the DashboardTopic in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedDashboardTopic = dashboardTopicMapper.toEntity(returnedDashboardTopicDTO);
        assertDashboardTopicUpdatableFieldsEquals(returnedDashboardTopic, getPersistedDashboardTopic(returnedDashboardTopic));

        insertedDashboardTopic = returnedDashboardTopic;
    }

    @Test
    @Transactional
    void createDashboardTopicWithExistingId() throws Exception {
        // Create the DashboardTopic with an existing ID
        dashboardTopic.setId(1L);
        DashboardTopicDTO dashboardTopicDTO = dashboardTopicMapper.toDto(dashboardTopic);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restDashboardTopicMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(dashboardTopicDTO)))
            .andExpect(status().isBadRequest());

        // Validate the DashboardTopic in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllDashboardTopics() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList
        restDashboardTopicMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(dashboardTopic.getId().intValue())))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].department").value(hasItem(DEFAULT_DEPARTMENT)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].topic").value(hasItem(DEFAULT_TOPIC.toString())))
            .andExpect(jsonPath("$.[*].enabled").value(hasItem(DEFAULT_ENABLED)))
            .andExpect(jsonPath("$.[*].cronExpression").value(hasItem(DEFAULT_CRON_EXPRESSION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getDashboardTopic() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get the dashboardTopic
        restDashboardTopicMockMvc
            .perform(get(ENTITY_API_URL_ID, dashboardTopic.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(dashboardTopic.getId().intValue()))
            .andExpect(jsonPath("$.title").value(DEFAULT_TITLE))
            .andExpect(jsonPath("$.department").value(DEFAULT_DEPARTMENT))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.topic").value(DEFAULT_TOPIC.toString()))
            .andExpect(jsonPath("$.enabled").value(DEFAULT_ENABLED))
            .andExpect(jsonPath("$.cronExpression").value(DEFAULT_CRON_EXPRESSION))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getDashboardTopicsByIdFiltering() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        Long id = dashboardTopic.getId();

        defaultDashboardTopicFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultDashboardTopicFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultDashboardTopicFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByTitleIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where title equals to
        defaultDashboardTopicFiltering("title.equals=" + DEFAULT_TITLE, "title.equals=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByTitleIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where title in
        defaultDashboardTopicFiltering("title.in=" + DEFAULT_TITLE + "," + UPDATED_TITLE, "title.in=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByTitleIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where title is not null
        defaultDashboardTopicFiltering("title.specified=true", "title.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByTitleContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where title contains
        defaultDashboardTopicFiltering("title.contains=" + DEFAULT_TITLE, "title.contains=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByTitleNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where title does not contain
        defaultDashboardTopicFiltering("title.doesNotContain=" + UPDATED_TITLE, "title.doesNotContain=" + DEFAULT_TITLE);
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByDepartmentIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where department equals to
        defaultDashboardTopicFiltering("department.equals=" + DEFAULT_DEPARTMENT, "department.equals=" + UPDATED_DEPARTMENT);
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByDepartmentIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where department in
        defaultDashboardTopicFiltering(
            "department.in=" + DEFAULT_DEPARTMENT + "," + UPDATED_DEPARTMENT,
            "department.in=" + UPDATED_DEPARTMENT
        );
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByDepartmentIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where department is not null
        defaultDashboardTopicFiltering("department.specified=true", "department.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByDepartmentContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where department contains
        defaultDashboardTopicFiltering("department.contains=" + DEFAULT_DEPARTMENT, "department.contains=" + UPDATED_DEPARTMENT);
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByDepartmentNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where department does not contain
        defaultDashboardTopicFiltering(
            "department.doesNotContain=" + UPDATED_DEPARTMENT,
            "department.doesNotContain=" + DEFAULT_DEPARTMENT
        );
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where description equals to
        defaultDashboardTopicFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where description in
        defaultDashboardTopicFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where description is not null
        defaultDashboardTopicFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where description contains
        defaultDashboardTopicFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where description does not contain
        defaultDashboardTopicFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByTopicIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where topic equals to
        defaultDashboardTopicFiltering("topic.equals=" + DEFAULT_TOPIC, "topic.equals=" + UPDATED_TOPIC);
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByTopicIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where topic in
        defaultDashboardTopicFiltering("topic.in=" + DEFAULT_TOPIC + "," + UPDATED_TOPIC, "topic.in=" + UPDATED_TOPIC);
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByTopicIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where topic is not null
        defaultDashboardTopicFiltering("topic.specified=true", "topic.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByEnabledIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where enabled equals to
        defaultDashboardTopicFiltering("enabled.equals=" + DEFAULT_ENABLED, "enabled.equals=" + UPDATED_ENABLED);
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByEnabledIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where enabled in
        defaultDashboardTopicFiltering("enabled.in=" + DEFAULT_ENABLED + "," + UPDATED_ENABLED, "enabled.in=" + UPDATED_ENABLED);
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByEnabledIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where enabled is not null
        defaultDashboardTopicFiltering("enabled.specified=true", "enabled.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByCronExpressionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where cronExpression equals to
        defaultDashboardTopicFiltering(
            "cronExpression.equals=" + DEFAULT_CRON_EXPRESSION,
            "cronExpression.equals=" + UPDATED_CRON_EXPRESSION
        );
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByCronExpressionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where cronExpression in
        defaultDashboardTopicFiltering(
            "cronExpression.in=" + DEFAULT_CRON_EXPRESSION + "," + UPDATED_CRON_EXPRESSION,
            "cronExpression.in=" + UPDATED_CRON_EXPRESSION
        );
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByCronExpressionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where cronExpression is not null
        defaultDashboardTopicFiltering("cronExpression.specified=true", "cronExpression.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByCronExpressionContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where cronExpression contains
        defaultDashboardTopicFiltering(
            "cronExpression.contains=" + DEFAULT_CRON_EXPRESSION,
            "cronExpression.contains=" + UPDATED_CRON_EXPRESSION
        );
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByCronExpressionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where cronExpression does not contain
        defaultDashboardTopicFiltering(
            "cronExpression.doesNotContain=" + UPDATED_CRON_EXPRESSION,
            "cronExpression.doesNotContain=" + DEFAULT_CRON_EXPRESSION
        );
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where createdBy equals to
        defaultDashboardTopicFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where createdBy in
        defaultDashboardTopicFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where createdBy is not null
        defaultDashboardTopicFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where createdBy contains
        defaultDashboardTopicFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where createdBy does not contain
        defaultDashboardTopicFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where createdDate equals to
        defaultDashboardTopicFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where createdDate in
        defaultDashboardTopicFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where createdDate is not null
        defaultDashboardTopicFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where lastModifiedBy equals to
        defaultDashboardTopicFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where lastModifiedBy in
        defaultDashboardTopicFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where lastModifiedBy is not null
        defaultDashboardTopicFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where lastModifiedBy contains
        defaultDashboardTopicFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where lastModifiedBy does not contain
        defaultDashboardTopicFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where lastModifiedDate equals to
        defaultDashboardTopicFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where lastModifiedDate in
        defaultDashboardTopicFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllDashboardTopicsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        // Get all the dashboardTopicList where lastModifiedDate is not null
        defaultDashboardTopicFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultDashboardTopicFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultDashboardTopicShouldBeFound(shouldBeFound);
        defaultDashboardTopicShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultDashboardTopicShouldBeFound(String filter) throws Exception {
        restDashboardTopicMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(dashboardTopic.getId().intValue())))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].department").value(hasItem(DEFAULT_DEPARTMENT)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].topic").value(hasItem(DEFAULT_TOPIC.toString())))
            .andExpect(jsonPath("$.[*].enabled").value(hasItem(DEFAULT_ENABLED)))
            .andExpect(jsonPath("$.[*].cronExpression").value(hasItem(DEFAULT_CRON_EXPRESSION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restDashboardTopicMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultDashboardTopicShouldNotBeFound(String filter) throws Exception {
        restDashboardTopicMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restDashboardTopicMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingDashboardTopic() throws Exception {
        // Get the dashboardTopic
        restDashboardTopicMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingDashboardTopic() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the dashboardTopic
        DashboardTopic updatedDashboardTopic = dashboardTopicRepository.findById(dashboardTopic.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedDashboardTopic are not directly saved in db
        em.detach(updatedDashboardTopic);
        updatedDashboardTopic
            .title(UPDATED_TITLE)
            .department(UPDATED_DEPARTMENT)
            .description(UPDATED_DESCRIPTION)
            .topic(UPDATED_TOPIC)
            .enabled(UPDATED_ENABLED)
            .cronExpression(UPDATED_CRON_EXPRESSION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        DashboardTopicDTO dashboardTopicDTO = dashboardTopicMapper.toDto(updatedDashboardTopic);

        restDashboardTopicMockMvc
            .perform(
                put(ENTITY_API_URL_ID, dashboardTopicDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(dashboardTopicDTO))
            )
            .andExpect(status().isOk());

        // Validate the DashboardTopic in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedDashboardTopicToMatchAllProperties(updatedDashboardTopic);
    }

    @Test
    @Transactional
    void putNonExistingDashboardTopic() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardTopic.setId(longCount.incrementAndGet());

        // Create the DashboardTopic
        DashboardTopicDTO dashboardTopicDTO = dashboardTopicMapper.toDto(dashboardTopic);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDashboardTopicMockMvc
            .perform(
                put(ENTITY_API_URL_ID, dashboardTopicDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(dashboardTopicDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DashboardTopic in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchDashboardTopic() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardTopic.setId(longCount.incrementAndGet());

        // Create the DashboardTopic
        DashboardTopicDTO dashboardTopicDTO = dashboardTopicMapper.toDto(dashboardTopic);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDashboardTopicMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(dashboardTopicDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DashboardTopic in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamDashboardTopic() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardTopic.setId(longCount.incrementAndGet());

        // Create the DashboardTopic
        DashboardTopicDTO dashboardTopicDTO = dashboardTopicMapper.toDto(dashboardTopic);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDashboardTopicMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(dashboardTopicDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DashboardTopic in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateDashboardTopicWithPatch() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the dashboardTopic using partial update
        DashboardTopic partialUpdatedDashboardTopic = new DashboardTopic();
        partialUpdatedDashboardTopic.setId(dashboardTopic.getId());

        partialUpdatedDashboardTopic
            .description(UPDATED_DESCRIPTION)
            .topic(UPDATED_TOPIC)
            .enabled(UPDATED_ENABLED)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restDashboardTopicMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDashboardTopic.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDashboardTopic))
            )
            .andExpect(status().isOk());

        // Validate the DashboardTopic in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDashboardTopicUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedDashboardTopic, dashboardTopic),
            getPersistedDashboardTopic(dashboardTopic)
        );
    }

    @Test
    @Transactional
    void fullUpdateDashboardTopicWithPatch() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the dashboardTopic using partial update
        DashboardTopic partialUpdatedDashboardTopic = new DashboardTopic();
        partialUpdatedDashboardTopic.setId(dashboardTopic.getId());

        partialUpdatedDashboardTopic
            .title(UPDATED_TITLE)
            .department(UPDATED_DEPARTMENT)
            .description(UPDATED_DESCRIPTION)
            .topic(UPDATED_TOPIC)
            .enabled(UPDATED_ENABLED)
            .cronExpression(UPDATED_CRON_EXPRESSION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restDashboardTopicMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDashboardTopic.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDashboardTopic))
            )
            .andExpect(status().isOk());

        // Validate the DashboardTopic in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDashboardTopicUpdatableFieldsEquals(partialUpdatedDashboardTopic, getPersistedDashboardTopic(partialUpdatedDashboardTopic));
    }

    @Test
    @Transactional
    void patchNonExistingDashboardTopic() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardTopic.setId(longCount.incrementAndGet());

        // Create the DashboardTopic
        DashboardTopicDTO dashboardTopicDTO = dashboardTopicMapper.toDto(dashboardTopic);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDashboardTopicMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, dashboardTopicDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(dashboardTopicDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DashboardTopic in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchDashboardTopic() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardTopic.setId(longCount.incrementAndGet());

        // Create the DashboardTopic
        DashboardTopicDTO dashboardTopicDTO = dashboardTopicMapper.toDto(dashboardTopic);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDashboardTopicMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(dashboardTopicDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DashboardTopic in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamDashboardTopic() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardTopic.setId(longCount.incrementAndGet());

        // Create the DashboardTopic
        DashboardTopicDTO dashboardTopicDTO = dashboardTopicMapper.toDto(dashboardTopic);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDashboardTopicMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(dashboardTopicDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DashboardTopic in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteDashboardTopic() throws Exception {
        // Initialize the database
        insertedDashboardTopic = dashboardTopicRepository.saveAndFlush(dashboardTopic);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the dashboardTopic
        restDashboardTopicMockMvc
            .perform(delete(ENTITY_API_URL_ID, dashboardTopic.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return dashboardTopicRepository.count();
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

    protected DashboardTopic getPersistedDashboardTopic(DashboardTopic dashboardTopic) {
        return dashboardTopicRepository.findById(dashboardTopic.getId()).orElseThrow();
    }

    protected void assertPersistedDashboardTopicToMatchAllProperties(DashboardTopic expectedDashboardTopic) {
        assertDashboardTopicAllPropertiesEquals(expectedDashboardTopic, getPersistedDashboardTopic(expectedDashboardTopic));
    }

    protected void assertPersistedDashboardTopicToMatchUpdatableProperties(DashboardTopic expectedDashboardTopic) {
        assertDashboardTopicAllUpdatablePropertiesEquals(expectedDashboardTopic, getPersistedDashboardTopic(expectedDashboardTopic));
    }
}
