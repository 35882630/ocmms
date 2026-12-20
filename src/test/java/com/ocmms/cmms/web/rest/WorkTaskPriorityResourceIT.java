package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.WorkTaskPriorityAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.WorkTaskPriority;
import com.ocmms.cmms.repository.WorkTaskPriorityRepository;
import com.ocmms.cmms.service.dto.WorkTaskPriorityDTO;
import com.ocmms.cmms.service.mapper.WorkTaskPriorityMapper;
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
 * Integration tests for the {@link WorkTaskPriorityResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class WorkTaskPriorityResourceIT {

    private static final String DEFAULT_PRIORITY = "AAAAAAAAAA";
    private static final String UPDATED_PRIORITY = "BBBBBBBBBB";

    private static final String DEFAULT_SCHEDULE = "AAAAAAAAAA";
    private static final String UPDATED_SCHEDULE = "BBBBBBBBBB";

    private static final String DEFAULT_COMPLETE = "AAAAAAAAAA";
    private static final String UPDATED_COMPLETE = "BBBBBBBBBB";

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

    private static final String ENTITY_API_URL = "/api/work-task-priorities";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private WorkTaskPriorityRepository workTaskPriorityRepository;

    @Autowired
    private WorkTaskPriorityMapper workTaskPriorityMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restWorkTaskPriorityMockMvc;

    private WorkTaskPriority workTaskPriority;

    private WorkTaskPriority insertedWorkTaskPriority;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static WorkTaskPriority createEntity() {
        return new WorkTaskPriority()
            .priority(DEFAULT_PRIORITY)
            .schedule(DEFAULT_SCHEDULE)
            .complete(DEFAULT_COMPLETE)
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
    public static WorkTaskPriority createUpdatedEntity() {
        return new WorkTaskPriority()
            .priority(UPDATED_PRIORITY)
            .schedule(UPDATED_SCHEDULE)
            .complete(UPDATED_COMPLETE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        workTaskPriority = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedWorkTaskPriority != null) {
            workTaskPriorityRepository.delete(insertedWorkTaskPriority);
            insertedWorkTaskPriority = null;
        }
    }

    @Test
    @Transactional
    void createWorkTaskPriority() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the WorkTaskPriority
        WorkTaskPriorityDTO workTaskPriorityDTO = workTaskPriorityMapper.toDto(workTaskPriority);
        var returnedWorkTaskPriorityDTO = om.readValue(
            restWorkTaskPriorityMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workTaskPriorityDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            WorkTaskPriorityDTO.class
        );

        // Validate the WorkTaskPriority in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedWorkTaskPriority = workTaskPriorityMapper.toEntity(returnedWorkTaskPriorityDTO);
        assertWorkTaskPriorityUpdatableFieldsEquals(returnedWorkTaskPriority, getPersistedWorkTaskPriority(returnedWorkTaskPriority));

        insertedWorkTaskPriority = returnedWorkTaskPriority;
    }

    @Test
    @Transactional
    void createWorkTaskPriorityWithExistingId() throws Exception {
        // Create the WorkTaskPriority with an existing ID
        workTaskPriority.setId(1L);
        WorkTaskPriorityDTO workTaskPriorityDTO = workTaskPriorityMapper.toDto(workTaskPriority);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restWorkTaskPriorityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workTaskPriorityDTO)))
            .andExpect(status().isBadRequest());

        // Validate the WorkTaskPriority in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllWorkTaskPriorities() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList
        restWorkTaskPriorityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(workTaskPriority.getId().intValue())))
            .andExpect(jsonPath("$.[*].priority").value(hasItem(DEFAULT_PRIORITY)))
            .andExpect(jsonPath("$.[*].schedule").value(hasItem(DEFAULT_SCHEDULE)))
            .andExpect(jsonPath("$.[*].complete").value(hasItem(DEFAULT_COMPLETE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getWorkTaskPriority() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get the workTaskPriority
        restWorkTaskPriorityMockMvc
            .perform(get(ENTITY_API_URL_ID, workTaskPriority.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(workTaskPriority.getId().intValue()))
            .andExpect(jsonPath("$.priority").value(DEFAULT_PRIORITY))
            .andExpect(jsonPath("$.schedule").value(DEFAULT_SCHEDULE))
            .andExpect(jsonPath("$.complete").value(DEFAULT_COMPLETE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getWorkTaskPrioritiesByIdFiltering() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        Long id = workTaskPriority.getId();

        defaultWorkTaskPriorityFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultWorkTaskPriorityFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultWorkTaskPriorityFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByPriorityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where priority equals to
        defaultWorkTaskPriorityFiltering("priority.equals=" + DEFAULT_PRIORITY, "priority.equals=" + UPDATED_PRIORITY);
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByPriorityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where priority in
        defaultWorkTaskPriorityFiltering("priority.in=" + DEFAULT_PRIORITY + "," + UPDATED_PRIORITY, "priority.in=" + UPDATED_PRIORITY);
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByPriorityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where priority is not null
        defaultWorkTaskPriorityFiltering("priority.specified=true", "priority.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByPriorityContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where priority contains
        defaultWorkTaskPriorityFiltering("priority.contains=" + DEFAULT_PRIORITY, "priority.contains=" + UPDATED_PRIORITY);
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByPriorityNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where priority does not contain
        defaultWorkTaskPriorityFiltering("priority.doesNotContain=" + UPDATED_PRIORITY, "priority.doesNotContain=" + DEFAULT_PRIORITY);
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByScheduleIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where schedule equals to
        defaultWorkTaskPriorityFiltering("schedule.equals=" + DEFAULT_SCHEDULE, "schedule.equals=" + UPDATED_SCHEDULE);
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByScheduleIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where schedule in
        defaultWorkTaskPriorityFiltering("schedule.in=" + DEFAULT_SCHEDULE + "," + UPDATED_SCHEDULE, "schedule.in=" + UPDATED_SCHEDULE);
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByScheduleIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where schedule is not null
        defaultWorkTaskPriorityFiltering("schedule.specified=true", "schedule.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByScheduleContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where schedule contains
        defaultWorkTaskPriorityFiltering("schedule.contains=" + DEFAULT_SCHEDULE, "schedule.contains=" + UPDATED_SCHEDULE);
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByScheduleNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where schedule does not contain
        defaultWorkTaskPriorityFiltering("schedule.doesNotContain=" + UPDATED_SCHEDULE, "schedule.doesNotContain=" + DEFAULT_SCHEDULE);
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByCompleteIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where complete equals to
        defaultWorkTaskPriorityFiltering("complete.equals=" + DEFAULT_COMPLETE, "complete.equals=" + UPDATED_COMPLETE);
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByCompleteIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where complete in
        defaultWorkTaskPriorityFiltering("complete.in=" + DEFAULT_COMPLETE + "," + UPDATED_COMPLETE, "complete.in=" + UPDATED_COMPLETE);
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByCompleteIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where complete is not null
        defaultWorkTaskPriorityFiltering("complete.specified=true", "complete.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByCompleteContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where complete contains
        defaultWorkTaskPriorityFiltering("complete.contains=" + DEFAULT_COMPLETE, "complete.contains=" + UPDATED_COMPLETE);
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByCompleteNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where complete does not contain
        defaultWorkTaskPriorityFiltering("complete.doesNotContain=" + UPDATED_COMPLETE, "complete.doesNotContain=" + DEFAULT_COMPLETE);
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where description equals to
        defaultWorkTaskPriorityFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where description in
        defaultWorkTaskPriorityFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where description is not null
        defaultWorkTaskPriorityFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where description contains
        defaultWorkTaskPriorityFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where description does not contain
        defaultWorkTaskPriorityFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where createdBy equals to
        defaultWorkTaskPriorityFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where createdBy in
        defaultWorkTaskPriorityFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where createdBy is not null
        defaultWorkTaskPriorityFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where createdBy contains
        defaultWorkTaskPriorityFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where createdBy does not contain
        defaultWorkTaskPriorityFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where createdDate equals to
        defaultWorkTaskPriorityFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where createdDate in
        defaultWorkTaskPriorityFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where createdDate is not null
        defaultWorkTaskPriorityFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where lastModifiedBy equals to
        defaultWorkTaskPriorityFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where lastModifiedBy in
        defaultWorkTaskPriorityFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where lastModifiedBy is not null
        defaultWorkTaskPriorityFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where lastModifiedBy contains
        defaultWorkTaskPriorityFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where lastModifiedBy does not contain
        defaultWorkTaskPriorityFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where lastModifiedDate equals to
        defaultWorkTaskPriorityFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where lastModifiedDate in
        defaultWorkTaskPriorityFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkTaskPrioritiesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        // Get all the workTaskPriorityList where lastModifiedDate is not null
        defaultWorkTaskPriorityFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultWorkTaskPriorityFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultWorkTaskPriorityShouldBeFound(shouldBeFound);
        defaultWorkTaskPriorityShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultWorkTaskPriorityShouldBeFound(String filter) throws Exception {
        restWorkTaskPriorityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(workTaskPriority.getId().intValue())))
            .andExpect(jsonPath("$.[*].priority").value(hasItem(DEFAULT_PRIORITY)))
            .andExpect(jsonPath("$.[*].schedule").value(hasItem(DEFAULT_SCHEDULE)))
            .andExpect(jsonPath("$.[*].complete").value(hasItem(DEFAULT_COMPLETE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restWorkTaskPriorityMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultWorkTaskPriorityShouldNotBeFound(String filter) throws Exception {
        restWorkTaskPriorityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restWorkTaskPriorityMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingWorkTaskPriority() throws Exception {
        // Get the workTaskPriority
        restWorkTaskPriorityMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingWorkTaskPriority() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workTaskPriority
        WorkTaskPriority updatedWorkTaskPriority = workTaskPriorityRepository.findById(workTaskPriority.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedWorkTaskPriority are not directly saved in db
        em.detach(updatedWorkTaskPriority);
        updatedWorkTaskPriority
            .priority(UPDATED_PRIORITY)
            .schedule(UPDATED_SCHEDULE)
            .complete(UPDATED_COMPLETE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        WorkTaskPriorityDTO workTaskPriorityDTO = workTaskPriorityMapper.toDto(updatedWorkTaskPriority);

        restWorkTaskPriorityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, workTaskPriorityDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workTaskPriorityDTO))
            )
            .andExpect(status().isOk());

        // Validate the WorkTaskPriority in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedWorkTaskPriorityToMatchAllProperties(updatedWorkTaskPriority);
    }

    @Test
    @Transactional
    void putNonExistingWorkTaskPriority() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workTaskPriority.setId(longCount.incrementAndGet());

        // Create the WorkTaskPriority
        WorkTaskPriorityDTO workTaskPriorityDTO = workTaskPriorityMapper.toDto(workTaskPriority);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restWorkTaskPriorityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, workTaskPriorityDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workTaskPriorityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkTaskPriority in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchWorkTaskPriority() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workTaskPriority.setId(longCount.incrementAndGet());

        // Create the WorkTaskPriority
        WorkTaskPriorityDTO workTaskPriorityDTO = workTaskPriorityMapper.toDto(workTaskPriority);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkTaskPriorityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workTaskPriorityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkTaskPriority in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamWorkTaskPriority() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workTaskPriority.setId(longCount.incrementAndGet());

        // Create the WorkTaskPriority
        WorkTaskPriorityDTO workTaskPriorityDTO = workTaskPriorityMapper.toDto(workTaskPriority);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkTaskPriorityMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workTaskPriorityDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the WorkTaskPriority in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateWorkTaskPriorityWithPatch() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workTaskPriority using partial update
        WorkTaskPriority partialUpdatedWorkTaskPriority = new WorkTaskPriority();
        partialUpdatedWorkTaskPriority.setId(workTaskPriority.getId());

        partialUpdatedWorkTaskPriority
            .priority(UPDATED_PRIORITY)
            .complete(UPDATED_COMPLETE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restWorkTaskPriorityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedWorkTaskPriority.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedWorkTaskPriority))
            )
            .andExpect(status().isOk());

        // Validate the WorkTaskPriority in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertWorkTaskPriorityUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedWorkTaskPriority, workTaskPriority),
            getPersistedWorkTaskPriority(workTaskPriority)
        );
    }

    @Test
    @Transactional
    void fullUpdateWorkTaskPriorityWithPatch() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workTaskPriority using partial update
        WorkTaskPriority partialUpdatedWorkTaskPriority = new WorkTaskPriority();
        partialUpdatedWorkTaskPriority.setId(workTaskPriority.getId());

        partialUpdatedWorkTaskPriority
            .priority(UPDATED_PRIORITY)
            .schedule(UPDATED_SCHEDULE)
            .complete(UPDATED_COMPLETE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restWorkTaskPriorityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedWorkTaskPriority.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedWorkTaskPriority))
            )
            .andExpect(status().isOk());

        // Validate the WorkTaskPriority in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertWorkTaskPriorityUpdatableFieldsEquals(
            partialUpdatedWorkTaskPriority,
            getPersistedWorkTaskPriority(partialUpdatedWorkTaskPriority)
        );
    }

    @Test
    @Transactional
    void patchNonExistingWorkTaskPriority() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workTaskPriority.setId(longCount.incrementAndGet());

        // Create the WorkTaskPriority
        WorkTaskPriorityDTO workTaskPriorityDTO = workTaskPriorityMapper.toDto(workTaskPriority);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restWorkTaskPriorityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, workTaskPriorityDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(workTaskPriorityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkTaskPriority in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchWorkTaskPriority() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workTaskPriority.setId(longCount.incrementAndGet());

        // Create the WorkTaskPriority
        WorkTaskPriorityDTO workTaskPriorityDTO = workTaskPriorityMapper.toDto(workTaskPriority);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkTaskPriorityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(workTaskPriorityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkTaskPriority in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamWorkTaskPriority() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workTaskPriority.setId(longCount.incrementAndGet());

        // Create the WorkTaskPriority
        WorkTaskPriorityDTO workTaskPriorityDTO = workTaskPriorityMapper.toDto(workTaskPriority);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkTaskPriorityMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(workTaskPriorityDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the WorkTaskPriority in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteWorkTaskPriority() throws Exception {
        // Initialize the database
        insertedWorkTaskPriority = workTaskPriorityRepository.saveAndFlush(workTaskPriority);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the workTaskPriority
        restWorkTaskPriorityMockMvc
            .perform(delete(ENTITY_API_URL_ID, workTaskPriority.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return workTaskPriorityRepository.count();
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

    protected WorkTaskPriority getPersistedWorkTaskPriority(WorkTaskPriority workTaskPriority) {
        return workTaskPriorityRepository.findById(workTaskPriority.getId()).orElseThrow();
    }

    protected void assertPersistedWorkTaskPriorityToMatchAllProperties(WorkTaskPriority expectedWorkTaskPriority) {
        assertWorkTaskPriorityAllPropertiesEquals(expectedWorkTaskPriority, getPersistedWorkTaskPriority(expectedWorkTaskPriority));
    }

    protected void assertPersistedWorkTaskPriorityToMatchUpdatableProperties(WorkTaskPriority expectedWorkTaskPriority) {
        assertWorkTaskPriorityAllUpdatablePropertiesEquals(
            expectedWorkTaskPriority,
            getPersistedWorkTaskPriority(expectedWorkTaskPriority)
        );
    }
}
