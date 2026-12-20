package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.DashboardSubTopicAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.DashboardSubTopic;
import com.ocmms.cmms.domain.DashboardTopic;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.OtTagConfiguration;
import com.ocmms.cmms.domain.enumeration.ChartType;
import com.ocmms.cmms.domain.enumeration.PeriodType;
import com.ocmms.cmms.repository.DashboardSubTopicRepository;
import com.ocmms.cmms.service.DashboardSubTopicService;
import com.ocmms.cmms.service.dto.DashboardSubTopicDTO;
import com.ocmms.cmms.service.mapper.DashboardSubTopicMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link DashboardSubTopicResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class DashboardSubTopicResourceIT {

    private static final String DEFAULT_DEPARTMENT = "AAAAAAAAAA";
    private static final String UPDATED_DEPARTMENT = "BBBBBBBBBB";

    private static final String DEFAULT_TITLE = "AAAAAAAAAA";
    private static final String UPDATED_TITLE = "BBBBBBBBBB";

    private static final String DEFAULT_SUB_TOPIC = "AAAAAAAAAA";
    private static final String UPDATED_SUB_TOPIC = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final Integer DEFAULT_SEQUENCE = 1;
    private static final Integer UPDATED_SEQUENCE = 2;
    private static final Integer SMALLER_SEQUENCE = 1 - 1;

    private static final Integer DEFAULT_PERIOD_COUNT = 1;
    private static final Integer UPDATED_PERIOD_COUNT = 2;
    private static final Integer SMALLER_PERIOD_COUNT = 1 - 1;

    private static final String DEFAULT_UOM = "AAAAAAAAAA";
    private static final String UPDATED_UOM = "BBBBBBBBBB";

    private static final String DEFAULT_FORMAT = "AAAAAAAAAA";
    private static final String UPDATED_FORMAT = "BBBBBBBBBB";

    private static final String DEFAULT_LEGEND = "AAAAAAAAAA";
    private static final String UPDATED_LEGEND = "BBBBBBBBBB";

    private static final Boolean DEFAULT_ENABLED = false;
    private static final Boolean UPDATED_ENABLED = true;

    private static final String DEFAULT_SERVICE_CLASS = "AAAAAAAAAA";
    private static final String UPDATED_SERVICE_CLASS = "BBBBBBBBBB";

    private static final PeriodType DEFAULT_PERIOD_TYPE = PeriodType.LATEST;
    private static final PeriodType UPDATED_PERIOD_TYPE = PeriodType.DAY;

    private static final ChartType DEFAULT_CHART_TYPE = ChartType.LINE;
    private static final ChartType UPDATED_CHART_TYPE = ChartType.BAR;

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/dashboard-sub-topics";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private DashboardSubTopicRepository dashboardSubTopicRepository;

    @Mock
    private DashboardSubTopicRepository dashboardSubTopicRepositoryMock;

    @Autowired
    private DashboardSubTopicMapper dashboardSubTopicMapper;

    @Mock
    private DashboardSubTopicService dashboardSubTopicServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restDashboardSubTopicMockMvc;

    private DashboardSubTopic dashboardSubTopic;

    private DashboardSubTopic insertedDashboardSubTopic;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DashboardSubTopic createEntity() {
        return new DashboardSubTopic()
            .department(DEFAULT_DEPARTMENT)
            .title(DEFAULT_TITLE)
            .subTopic(DEFAULT_SUB_TOPIC)
            .description(DEFAULT_DESCRIPTION)
            .sequence(DEFAULT_SEQUENCE)
            .periodCount(DEFAULT_PERIOD_COUNT)
            .uom(DEFAULT_UOM)
            .format(DEFAULT_FORMAT)
            .legend(DEFAULT_LEGEND)
            .enabled(DEFAULT_ENABLED)
            .serviceClass(DEFAULT_SERVICE_CLASS)
            .periodType(DEFAULT_PERIOD_TYPE)
            .chartType(DEFAULT_CHART_TYPE)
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
    public static DashboardSubTopic createUpdatedEntity() {
        return new DashboardSubTopic()
            .department(UPDATED_DEPARTMENT)
            .title(UPDATED_TITLE)
            .subTopic(UPDATED_SUB_TOPIC)
            .description(UPDATED_DESCRIPTION)
            .sequence(UPDATED_SEQUENCE)
            .periodCount(UPDATED_PERIOD_COUNT)
            .uom(UPDATED_UOM)
            .format(UPDATED_FORMAT)
            .legend(UPDATED_LEGEND)
            .enabled(UPDATED_ENABLED)
            .serviceClass(UPDATED_SERVICE_CLASS)
            .periodType(UPDATED_PERIOD_TYPE)
            .chartType(UPDATED_CHART_TYPE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        dashboardSubTopic = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedDashboardSubTopic != null) {
            dashboardSubTopicRepository.delete(insertedDashboardSubTopic);
            insertedDashboardSubTopic = null;
        }
    }

    @Test
    @Transactional
    void createDashboardSubTopic() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the DashboardSubTopic
        DashboardSubTopicDTO dashboardSubTopicDTO = dashboardSubTopicMapper.toDto(dashboardSubTopic);
        var returnedDashboardSubTopicDTO = om.readValue(
            restDashboardSubTopicMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(dashboardSubTopicDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            DashboardSubTopicDTO.class
        );

        // Validate the DashboardSubTopic in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedDashboardSubTopic = dashboardSubTopicMapper.toEntity(returnedDashboardSubTopicDTO);
        assertDashboardSubTopicUpdatableFieldsEquals(returnedDashboardSubTopic, getPersistedDashboardSubTopic(returnedDashboardSubTopic));

        insertedDashboardSubTopic = returnedDashboardSubTopic;
    }

    @Test
    @Transactional
    void createDashboardSubTopicWithExistingId() throws Exception {
        // Create the DashboardSubTopic with an existing ID
        dashboardSubTopic.setId(1L);
        DashboardSubTopicDTO dashboardSubTopicDTO = dashboardSubTopicMapper.toDto(dashboardSubTopic);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restDashboardSubTopicMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(dashboardSubTopicDTO)))
            .andExpect(status().isBadRequest());

        // Validate the DashboardSubTopic in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopics() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList
        restDashboardSubTopicMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(dashboardSubTopic.getId().intValue())))
            .andExpect(jsonPath("$.[*].department").value(hasItem(DEFAULT_DEPARTMENT)))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].subTopic").value(hasItem(DEFAULT_SUB_TOPIC)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].sequence").value(hasItem(DEFAULT_SEQUENCE)))
            .andExpect(jsonPath("$.[*].periodCount").value(hasItem(DEFAULT_PERIOD_COUNT)))
            .andExpect(jsonPath("$.[*].uom").value(hasItem(DEFAULT_UOM)))
            .andExpect(jsonPath("$.[*].format").value(hasItem(DEFAULT_FORMAT)))
            .andExpect(jsonPath("$.[*].legend").value(hasItem(DEFAULT_LEGEND)))
            .andExpect(jsonPath("$.[*].enabled").value(hasItem(DEFAULT_ENABLED)))
            .andExpect(jsonPath("$.[*].serviceClass").value(hasItem(DEFAULT_SERVICE_CLASS)))
            .andExpect(jsonPath("$.[*].periodType").value(hasItem(DEFAULT_PERIOD_TYPE.toString())))
            .andExpect(jsonPath("$.[*].chartType").value(hasItem(DEFAULT_CHART_TYPE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllDashboardSubTopicsWithEagerRelationshipsIsEnabled() throws Exception {
        when(dashboardSubTopicServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restDashboardSubTopicMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(dashboardSubTopicServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllDashboardSubTopicsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(dashboardSubTopicServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restDashboardSubTopicMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(dashboardSubTopicRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getDashboardSubTopic() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get the dashboardSubTopic
        restDashboardSubTopicMockMvc
            .perform(get(ENTITY_API_URL_ID, dashboardSubTopic.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(dashboardSubTopic.getId().intValue()))
            .andExpect(jsonPath("$.department").value(DEFAULT_DEPARTMENT))
            .andExpect(jsonPath("$.title").value(DEFAULT_TITLE))
            .andExpect(jsonPath("$.subTopic").value(DEFAULT_SUB_TOPIC))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.sequence").value(DEFAULT_SEQUENCE))
            .andExpect(jsonPath("$.periodCount").value(DEFAULT_PERIOD_COUNT))
            .andExpect(jsonPath("$.uom").value(DEFAULT_UOM))
            .andExpect(jsonPath("$.format").value(DEFAULT_FORMAT))
            .andExpect(jsonPath("$.legend").value(DEFAULT_LEGEND))
            .andExpect(jsonPath("$.enabled").value(DEFAULT_ENABLED))
            .andExpect(jsonPath("$.serviceClass").value(DEFAULT_SERVICE_CLASS))
            .andExpect(jsonPath("$.periodType").value(DEFAULT_PERIOD_TYPE.toString()))
            .andExpect(jsonPath("$.chartType").value(DEFAULT_CHART_TYPE.toString()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getDashboardSubTopicsByIdFiltering() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        Long id = dashboardSubTopic.getId();

        defaultDashboardSubTopicFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultDashboardSubTopicFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultDashboardSubTopicFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByDepartmentIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where department equals to
        defaultDashboardSubTopicFiltering("department.equals=" + DEFAULT_DEPARTMENT, "department.equals=" + UPDATED_DEPARTMENT);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByDepartmentIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where department in
        defaultDashboardSubTopicFiltering(
            "department.in=" + DEFAULT_DEPARTMENT + "," + UPDATED_DEPARTMENT,
            "department.in=" + UPDATED_DEPARTMENT
        );
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByDepartmentIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where department is not null
        defaultDashboardSubTopicFiltering("department.specified=true", "department.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByDepartmentContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where department contains
        defaultDashboardSubTopicFiltering("department.contains=" + DEFAULT_DEPARTMENT, "department.contains=" + UPDATED_DEPARTMENT);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByDepartmentNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where department does not contain
        defaultDashboardSubTopicFiltering(
            "department.doesNotContain=" + UPDATED_DEPARTMENT,
            "department.doesNotContain=" + DEFAULT_DEPARTMENT
        );
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByTitleIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where title equals to
        defaultDashboardSubTopicFiltering("title.equals=" + DEFAULT_TITLE, "title.equals=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByTitleIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where title in
        defaultDashboardSubTopicFiltering("title.in=" + DEFAULT_TITLE + "," + UPDATED_TITLE, "title.in=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByTitleIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where title is not null
        defaultDashboardSubTopicFiltering("title.specified=true", "title.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByTitleContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where title contains
        defaultDashboardSubTopicFiltering("title.contains=" + DEFAULT_TITLE, "title.contains=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByTitleNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where title does not contain
        defaultDashboardSubTopicFiltering("title.doesNotContain=" + UPDATED_TITLE, "title.doesNotContain=" + DEFAULT_TITLE);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsBySubTopicIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where subTopic equals to
        defaultDashboardSubTopicFiltering("subTopic.equals=" + DEFAULT_SUB_TOPIC, "subTopic.equals=" + UPDATED_SUB_TOPIC);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsBySubTopicIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where subTopic in
        defaultDashboardSubTopicFiltering("subTopic.in=" + DEFAULT_SUB_TOPIC + "," + UPDATED_SUB_TOPIC, "subTopic.in=" + UPDATED_SUB_TOPIC);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsBySubTopicIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where subTopic is not null
        defaultDashboardSubTopicFiltering("subTopic.specified=true", "subTopic.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsBySubTopicContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where subTopic contains
        defaultDashboardSubTopicFiltering("subTopic.contains=" + DEFAULT_SUB_TOPIC, "subTopic.contains=" + UPDATED_SUB_TOPIC);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsBySubTopicNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where subTopic does not contain
        defaultDashboardSubTopicFiltering("subTopic.doesNotContain=" + UPDATED_SUB_TOPIC, "subTopic.doesNotContain=" + DEFAULT_SUB_TOPIC);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where description equals to
        defaultDashboardSubTopicFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where description in
        defaultDashboardSubTopicFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where description is not null
        defaultDashboardSubTopicFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where description contains
        defaultDashboardSubTopicFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where description does not contain
        defaultDashboardSubTopicFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsBySequenceIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where sequence equals to
        defaultDashboardSubTopicFiltering("sequence.equals=" + DEFAULT_SEQUENCE, "sequence.equals=" + UPDATED_SEQUENCE);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsBySequenceIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where sequence in
        defaultDashboardSubTopicFiltering("sequence.in=" + DEFAULT_SEQUENCE + "," + UPDATED_SEQUENCE, "sequence.in=" + UPDATED_SEQUENCE);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsBySequenceIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where sequence is not null
        defaultDashboardSubTopicFiltering("sequence.specified=true", "sequence.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsBySequenceIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where sequence is greater than or equal to
        defaultDashboardSubTopicFiltering(
            "sequence.greaterThanOrEqual=" + DEFAULT_SEQUENCE,
            "sequence.greaterThanOrEqual=" + UPDATED_SEQUENCE
        );
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsBySequenceIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where sequence is less than or equal to
        defaultDashboardSubTopicFiltering("sequence.lessThanOrEqual=" + DEFAULT_SEQUENCE, "sequence.lessThanOrEqual=" + SMALLER_SEQUENCE);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsBySequenceIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where sequence is less than
        defaultDashboardSubTopicFiltering("sequence.lessThan=" + UPDATED_SEQUENCE, "sequence.lessThan=" + DEFAULT_SEQUENCE);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsBySequenceIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where sequence is greater than
        defaultDashboardSubTopicFiltering("sequence.greaterThan=" + SMALLER_SEQUENCE, "sequence.greaterThan=" + DEFAULT_SEQUENCE);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByPeriodCountIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where periodCount equals to
        defaultDashboardSubTopicFiltering("periodCount.equals=" + DEFAULT_PERIOD_COUNT, "periodCount.equals=" + UPDATED_PERIOD_COUNT);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByPeriodCountIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where periodCount in
        defaultDashboardSubTopicFiltering(
            "periodCount.in=" + DEFAULT_PERIOD_COUNT + "," + UPDATED_PERIOD_COUNT,
            "periodCount.in=" + UPDATED_PERIOD_COUNT
        );
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByPeriodCountIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where periodCount is not null
        defaultDashboardSubTopicFiltering("periodCount.specified=true", "periodCount.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByPeriodCountIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where periodCount is greater than or equal to
        defaultDashboardSubTopicFiltering(
            "periodCount.greaterThanOrEqual=" + DEFAULT_PERIOD_COUNT,
            "periodCount.greaterThanOrEqual=" + UPDATED_PERIOD_COUNT
        );
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByPeriodCountIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where periodCount is less than or equal to
        defaultDashboardSubTopicFiltering(
            "periodCount.lessThanOrEqual=" + DEFAULT_PERIOD_COUNT,
            "periodCount.lessThanOrEqual=" + SMALLER_PERIOD_COUNT
        );
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByPeriodCountIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where periodCount is less than
        defaultDashboardSubTopicFiltering("periodCount.lessThan=" + UPDATED_PERIOD_COUNT, "periodCount.lessThan=" + DEFAULT_PERIOD_COUNT);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByPeriodCountIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where periodCount is greater than
        defaultDashboardSubTopicFiltering(
            "periodCount.greaterThan=" + SMALLER_PERIOD_COUNT,
            "periodCount.greaterThan=" + DEFAULT_PERIOD_COUNT
        );
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByUomIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where uom equals to
        defaultDashboardSubTopicFiltering("uom.equals=" + DEFAULT_UOM, "uom.equals=" + UPDATED_UOM);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByUomIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where uom in
        defaultDashboardSubTopicFiltering("uom.in=" + DEFAULT_UOM + "," + UPDATED_UOM, "uom.in=" + UPDATED_UOM);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByUomIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where uom is not null
        defaultDashboardSubTopicFiltering("uom.specified=true", "uom.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByUomContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where uom contains
        defaultDashboardSubTopicFiltering("uom.contains=" + DEFAULT_UOM, "uom.contains=" + UPDATED_UOM);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByUomNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where uom does not contain
        defaultDashboardSubTopicFiltering("uom.doesNotContain=" + UPDATED_UOM, "uom.doesNotContain=" + DEFAULT_UOM);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByFormatIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where format equals to
        defaultDashboardSubTopicFiltering("format.equals=" + DEFAULT_FORMAT, "format.equals=" + UPDATED_FORMAT);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByFormatIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where format in
        defaultDashboardSubTopicFiltering("format.in=" + DEFAULT_FORMAT + "," + UPDATED_FORMAT, "format.in=" + UPDATED_FORMAT);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByFormatIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where format is not null
        defaultDashboardSubTopicFiltering("format.specified=true", "format.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByFormatContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where format contains
        defaultDashboardSubTopicFiltering("format.contains=" + DEFAULT_FORMAT, "format.contains=" + UPDATED_FORMAT);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByFormatNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where format does not contain
        defaultDashboardSubTopicFiltering("format.doesNotContain=" + UPDATED_FORMAT, "format.doesNotContain=" + DEFAULT_FORMAT);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByLegendIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where legend equals to
        defaultDashboardSubTopicFiltering("legend.equals=" + DEFAULT_LEGEND, "legend.equals=" + UPDATED_LEGEND);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByLegendIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where legend in
        defaultDashboardSubTopicFiltering("legend.in=" + DEFAULT_LEGEND + "," + UPDATED_LEGEND, "legend.in=" + UPDATED_LEGEND);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByLegendIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where legend is not null
        defaultDashboardSubTopicFiltering("legend.specified=true", "legend.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByLegendContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where legend contains
        defaultDashboardSubTopicFiltering("legend.contains=" + DEFAULT_LEGEND, "legend.contains=" + UPDATED_LEGEND);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByLegendNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where legend does not contain
        defaultDashboardSubTopicFiltering("legend.doesNotContain=" + UPDATED_LEGEND, "legend.doesNotContain=" + DEFAULT_LEGEND);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByEnabledIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where enabled equals to
        defaultDashboardSubTopicFiltering("enabled.equals=" + DEFAULT_ENABLED, "enabled.equals=" + UPDATED_ENABLED);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByEnabledIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where enabled in
        defaultDashboardSubTopicFiltering("enabled.in=" + DEFAULT_ENABLED + "," + UPDATED_ENABLED, "enabled.in=" + UPDATED_ENABLED);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByEnabledIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where enabled is not null
        defaultDashboardSubTopicFiltering("enabled.specified=true", "enabled.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByServiceClassIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where serviceClass equals to
        defaultDashboardSubTopicFiltering("serviceClass.equals=" + DEFAULT_SERVICE_CLASS, "serviceClass.equals=" + UPDATED_SERVICE_CLASS);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByServiceClassIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where serviceClass in
        defaultDashboardSubTopicFiltering(
            "serviceClass.in=" + DEFAULT_SERVICE_CLASS + "," + UPDATED_SERVICE_CLASS,
            "serviceClass.in=" + UPDATED_SERVICE_CLASS
        );
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByServiceClassIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where serviceClass is not null
        defaultDashboardSubTopicFiltering("serviceClass.specified=true", "serviceClass.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByServiceClassContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where serviceClass contains
        defaultDashboardSubTopicFiltering(
            "serviceClass.contains=" + DEFAULT_SERVICE_CLASS,
            "serviceClass.contains=" + UPDATED_SERVICE_CLASS
        );
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByServiceClassNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where serviceClass does not contain
        defaultDashboardSubTopicFiltering(
            "serviceClass.doesNotContain=" + UPDATED_SERVICE_CLASS,
            "serviceClass.doesNotContain=" + DEFAULT_SERVICE_CLASS
        );
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByPeriodTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where periodType equals to
        defaultDashboardSubTopicFiltering("periodType.equals=" + DEFAULT_PERIOD_TYPE, "periodType.equals=" + UPDATED_PERIOD_TYPE);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByPeriodTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where periodType in
        defaultDashboardSubTopicFiltering(
            "periodType.in=" + DEFAULT_PERIOD_TYPE + "," + UPDATED_PERIOD_TYPE,
            "periodType.in=" + UPDATED_PERIOD_TYPE
        );
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByPeriodTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where periodType is not null
        defaultDashboardSubTopicFiltering("periodType.specified=true", "periodType.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByChartTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where chartType equals to
        defaultDashboardSubTopicFiltering("chartType.equals=" + DEFAULT_CHART_TYPE, "chartType.equals=" + UPDATED_CHART_TYPE);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByChartTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where chartType in
        defaultDashboardSubTopicFiltering(
            "chartType.in=" + DEFAULT_CHART_TYPE + "," + UPDATED_CHART_TYPE,
            "chartType.in=" + UPDATED_CHART_TYPE
        );
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByChartTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where chartType is not null
        defaultDashboardSubTopicFiltering("chartType.specified=true", "chartType.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where createdBy equals to
        defaultDashboardSubTopicFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where createdBy in
        defaultDashboardSubTopicFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where createdBy is not null
        defaultDashboardSubTopicFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where createdBy contains
        defaultDashboardSubTopicFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where createdBy does not contain
        defaultDashboardSubTopicFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where createdDate equals to
        defaultDashboardSubTopicFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where createdDate in
        defaultDashboardSubTopicFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where createdDate is not null
        defaultDashboardSubTopicFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where lastModifiedBy equals to
        defaultDashboardSubTopicFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where lastModifiedBy in
        defaultDashboardSubTopicFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where lastModifiedBy is not null
        defaultDashboardSubTopicFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where lastModifiedBy contains
        defaultDashboardSubTopicFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where lastModifiedBy does not contain
        defaultDashboardSubTopicFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where lastModifiedDate equals to
        defaultDashboardSubTopicFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where lastModifiedDate in
        defaultDashboardSubTopicFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        // Get all the dashboardSubTopicList where lastModifiedDate is not null
        defaultDashboardSubTopicFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByDashboardTopicIsEqualToSomething() throws Exception {
        DashboardTopic dashboardTopic;
        if (TestUtil.findAll(em, DashboardTopic.class).isEmpty()) {
            dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);
            dashboardTopic = DashboardTopicResourceIT.createEntity();
        } else {
            dashboardTopic = TestUtil.findAll(em, DashboardTopic.class).getFirst();
        }
        em.persist(dashboardTopic);
        em.flush();
        dashboardSubTopic.setDashboardTopic(dashboardTopic);
        dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);
        Long dashboardTopicId = dashboardTopic.getId();
        // Get all the dashboardSubTopicList where dashboardTopic equals to dashboardTopicId
        defaultDashboardSubTopicShouldBeFound("dashboardTopicId.equals=" + dashboardTopicId);

        // Get all the dashboardSubTopicList where dashboardTopic equals to (dashboardTopicId + 1)
        defaultDashboardSubTopicShouldNotBeFound("dashboardTopicId.equals=" + (dashboardTopicId + 1));
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByOwnerIsEqualToSomething() throws Exception {
        OrganizationMember owner;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);
            owner = OrganizationMemberResourceIT.createEntity();
        } else {
            owner = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(owner);
        em.flush();
        dashboardSubTopic.setOwner(owner);
        dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);
        Long ownerId = owner.getId();
        // Get all the dashboardSubTopicList where owner equals to ownerId
        defaultDashboardSubTopicShouldBeFound("ownerId.equals=" + ownerId);

        // Get all the dashboardSubTopicList where owner equals to (ownerId + 1)
        defaultDashboardSubTopicShouldNotBeFound("ownerId.equals=" + (ownerId + 1));
    }

    @Test
    @Transactional
    void getAllDashboardSubTopicsByOtTagNameIsEqualToSomething() throws Exception {
        OtTagConfiguration otTagName;
        if (TestUtil.findAll(em, OtTagConfiguration.class).isEmpty()) {
            dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);
            otTagName = OtTagConfigurationResourceIT.createEntity();
        } else {
            otTagName = TestUtil.findAll(em, OtTagConfiguration.class).getFirst();
        }
        em.persist(otTagName);
        em.flush();
        dashboardSubTopic.setOtTagName(otTagName);
        dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);
        Long otTagNameId = otTagName.getId();
        // Get all the dashboardSubTopicList where otTagName equals to otTagNameId
        defaultDashboardSubTopicShouldBeFound("otTagNameId.equals=" + otTagNameId);

        // Get all the dashboardSubTopicList where otTagName equals to (otTagNameId + 1)
        defaultDashboardSubTopicShouldNotBeFound("otTagNameId.equals=" + (otTagNameId + 1));
    }

    private void defaultDashboardSubTopicFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultDashboardSubTopicShouldBeFound(shouldBeFound);
        defaultDashboardSubTopicShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultDashboardSubTopicShouldBeFound(String filter) throws Exception {
        restDashboardSubTopicMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(dashboardSubTopic.getId().intValue())))
            .andExpect(jsonPath("$.[*].department").value(hasItem(DEFAULT_DEPARTMENT)))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].subTopic").value(hasItem(DEFAULT_SUB_TOPIC)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].sequence").value(hasItem(DEFAULT_SEQUENCE)))
            .andExpect(jsonPath("$.[*].periodCount").value(hasItem(DEFAULT_PERIOD_COUNT)))
            .andExpect(jsonPath("$.[*].uom").value(hasItem(DEFAULT_UOM)))
            .andExpect(jsonPath("$.[*].format").value(hasItem(DEFAULT_FORMAT)))
            .andExpect(jsonPath("$.[*].legend").value(hasItem(DEFAULT_LEGEND)))
            .andExpect(jsonPath("$.[*].enabled").value(hasItem(DEFAULT_ENABLED)))
            .andExpect(jsonPath("$.[*].serviceClass").value(hasItem(DEFAULT_SERVICE_CLASS)))
            .andExpect(jsonPath("$.[*].periodType").value(hasItem(DEFAULT_PERIOD_TYPE.toString())))
            .andExpect(jsonPath("$.[*].chartType").value(hasItem(DEFAULT_CHART_TYPE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restDashboardSubTopicMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultDashboardSubTopicShouldNotBeFound(String filter) throws Exception {
        restDashboardSubTopicMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restDashboardSubTopicMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingDashboardSubTopic() throws Exception {
        // Get the dashboardSubTopic
        restDashboardSubTopicMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingDashboardSubTopic() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the dashboardSubTopic
        DashboardSubTopic updatedDashboardSubTopic = dashboardSubTopicRepository.findById(dashboardSubTopic.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedDashboardSubTopic are not directly saved in db
        em.detach(updatedDashboardSubTopic);
        updatedDashboardSubTopic
            .department(UPDATED_DEPARTMENT)
            .title(UPDATED_TITLE)
            .subTopic(UPDATED_SUB_TOPIC)
            .description(UPDATED_DESCRIPTION)
            .sequence(UPDATED_SEQUENCE)
            .periodCount(UPDATED_PERIOD_COUNT)
            .uom(UPDATED_UOM)
            .format(UPDATED_FORMAT)
            .legend(UPDATED_LEGEND)
            .enabled(UPDATED_ENABLED)
            .serviceClass(UPDATED_SERVICE_CLASS)
            .periodType(UPDATED_PERIOD_TYPE)
            .chartType(UPDATED_CHART_TYPE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        DashboardSubTopicDTO dashboardSubTopicDTO = dashboardSubTopicMapper.toDto(updatedDashboardSubTopic);

        restDashboardSubTopicMockMvc
            .perform(
                put(ENTITY_API_URL_ID, dashboardSubTopicDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(dashboardSubTopicDTO))
            )
            .andExpect(status().isOk());

        // Validate the DashboardSubTopic in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedDashboardSubTopicToMatchAllProperties(updatedDashboardSubTopic);
    }

    @Test
    @Transactional
    void putNonExistingDashboardSubTopic() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardSubTopic.setId(longCount.incrementAndGet());

        // Create the DashboardSubTopic
        DashboardSubTopicDTO dashboardSubTopicDTO = dashboardSubTopicMapper.toDto(dashboardSubTopic);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDashboardSubTopicMockMvc
            .perform(
                put(ENTITY_API_URL_ID, dashboardSubTopicDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(dashboardSubTopicDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DashboardSubTopic in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchDashboardSubTopic() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardSubTopic.setId(longCount.incrementAndGet());

        // Create the DashboardSubTopic
        DashboardSubTopicDTO dashboardSubTopicDTO = dashboardSubTopicMapper.toDto(dashboardSubTopic);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDashboardSubTopicMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(dashboardSubTopicDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DashboardSubTopic in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamDashboardSubTopic() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardSubTopic.setId(longCount.incrementAndGet());

        // Create the DashboardSubTopic
        DashboardSubTopicDTO dashboardSubTopicDTO = dashboardSubTopicMapper.toDto(dashboardSubTopic);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDashboardSubTopicMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(dashboardSubTopicDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DashboardSubTopic in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateDashboardSubTopicWithPatch() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the dashboardSubTopic using partial update
        DashboardSubTopic partialUpdatedDashboardSubTopic = new DashboardSubTopic();
        partialUpdatedDashboardSubTopic.setId(dashboardSubTopic.getId());

        partialUpdatedDashboardSubTopic
            .department(UPDATED_DEPARTMENT)
            .title(UPDATED_TITLE)
            .subTopic(UPDATED_SUB_TOPIC)
            .description(UPDATED_DESCRIPTION)
            .legend(UPDATED_LEGEND)
            .enabled(UPDATED_ENABLED)
            .serviceClass(UPDATED_SERVICE_CLASS)
            .chartType(UPDATED_CHART_TYPE)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restDashboardSubTopicMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDashboardSubTopic.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDashboardSubTopic))
            )
            .andExpect(status().isOk());

        // Validate the DashboardSubTopic in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDashboardSubTopicUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedDashboardSubTopic, dashboardSubTopic),
            getPersistedDashboardSubTopic(dashboardSubTopic)
        );
    }

    @Test
    @Transactional
    void fullUpdateDashboardSubTopicWithPatch() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the dashboardSubTopic using partial update
        DashboardSubTopic partialUpdatedDashboardSubTopic = new DashboardSubTopic();
        partialUpdatedDashboardSubTopic.setId(dashboardSubTopic.getId());

        partialUpdatedDashboardSubTopic
            .department(UPDATED_DEPARTMENT)
            .title(UPDATED_TITLE)
            .subTopic(UPDATED_SUB_TOPIC)
            .description(UPDATED_DESCRIPTION)
            .sequence(UPDATED_SEQUENCE)
            .periodCount(UPDATED_PERIOD_COUNT)
            .uom(UPDATED_UOM)
            .format(UPDATED_FORMAT)
            .legend(UPDATED_LEGEND)
            .enabled(UPDATED_ENABLED)
            .serviceClass(UPDATED_SERVICE_CLASS)
            .periodType(UPDATED_PERIOD_TYPE)
            .chartType(UPDATED_CHART_TYPE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restDashboardSubTopicMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDashboardSubTopic.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDashboardSubTopic))
            )
            .andExpect(status().isOk());

        // Validate the DashboardSubTopic in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDashboardSubTopicUpdatableFieldsEquals(
            partialUpdatedDashboardSubTopic,
            getPersistedDashboardSubTopic(partialUpdatedDashboardSubTopic)
        );
    }

    @Test
    @Transactional
    void patchNonExistingDashboardSubTopic() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardSubTopic.setId(longCount.incrementAndGet());

        // Create the DashboardSubTopic
        DashboardSubTopicDTO dashboardSubTopicDTO = dashboardSubTopicMapper.toDto(dashboardSubTopic);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDashboardSubTopicMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, dashboardSubTopicDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(dashboardSubTopicDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DashboardSubTopic in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchDashboardSubTopic() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardSubTopic.setId(longCount.incrementAndGet());

        // Create the DashboardSubTopic
        DashboardSubTopicDTO dashboardSubTopicDTO = dashboardSubTopicMapper.toDto(dashboardSubTopic);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDashboardSubTopicMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(dashboardSubTopicDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DashboardSubTopic in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamDashboardSubTopic() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardSubTopic.setId(longCount.incrementAndGet());

        // Create the DashboardSubTopic
        DashboardSubTopicDTO dashboardSubTopicDTO = dashboardSubTopicMapper.toDto(dashboardSubTopic);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDashboardSubTopicMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(dashboardSubTopicDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DashboardSubTopic in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteDashboardSubTopic() throws Exception {
        // Initialize the database
        insertedDashboardSubTopic = dashboardSubTopicRepository.saveAndFlush(dashboardSubTopic);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the dashboardSubTopic
        restDashboardSubTopicMockMvc
            .perform(delete(ENTITY_API_URL_ID, dashboardSubTopic.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return dashboardSubTopicRepository.count();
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

    protected DashboardSubTopic getPersistedDashboardSubTopic(DashboardSubTopic dashboardSubTopic) {
        return dashboardSubTopicRepository.findById(dashboardSubTopic.getId()).orElseThrow();
    }

    protected void assertPersistedDashboardSubTopicToMatchAllProperties(DashboardSubTopic expectedDashboardSubTopic) {
        assertDashboardSubTopicAllPropertiesEquals(expectedDashboardSubTopic, getPersistedDashboardSubTopic(expectedDashboardSubTopic));
    }

    protected void assertPersistedDashboardSubTopicToMatchUpdatableProperties(DashboardSubTopic expectedDashboardSubTopic) {
        assertDashboardSubTopicAllUpdatablePropertiesEquals(
            expectedDashboardSubTopic,
            getPersistedDashboardSubTopic(expectedDashboardSubTopic)
        );
    }
}
