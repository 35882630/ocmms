package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.WorkTaskCategoryAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.WorkTask;
import com.ocmms.cmms.domain.WorkTaskCategory;
import com.ocmms.cmms.repository.WorkTaskCategoryRepository;
import com.ocmms.cmms.service.dto.WorkTaskCategoryDTO;
import com.ocmms.cmms.service.mapper.WorkTaskCategoryMapper;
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
 * Integration tests for the {@link WorkTaskCategoryResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class WorkTaskCategoryResourceIT {

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final Boolean DEFAULT_SHOW_IN_DROPDOWN = false;
    private static final Boolean UPDATED_SHOW_IN_DROPDOWN = true;

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/work-task-categories";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private WorkTaskCategoryRepository workTaskCategoryRepository;

    @Autowired
    private WorkTaskCategoryMapper workTaskCategoryMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restWorkTaskCategoryMockMvc;

    private WorkTaskCategory workTaskCategory;

    private WorkTaskCategory insertedWorkTaskCategory;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static WorkTaskCategory createEntity() {
        return new WorkTaskCategory()
            .code(DEFAULT_CODE)
            .description(DEFAULT_DESCRIPTION)
            .showInDropdown(DEFAULT_SHOW_IN_DROPDOWN)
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
    public static WorkTaskCategory createUpdatedEntity() {
        return new WorkTaskCategory()
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .showInDropdown(UPDATED_SHOW_IN_DROPDOWN)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        workTaskCategory = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedWorkTaskCategory != null) {
            workTaskCategoryRepository.delete(insertedWorkTaskCategory);
            insertedWorkTaskCategory = null;
        }
    }

    @Test
    @Transactional
    void createWorkTaskCategory() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the WorkTaskCategory
        WorkTaskCategoryDTO workTaskCategoryDTO = workTaskCategoryMapper.toDto(workTaskCategory);
        var returnedWorkTaskCategoryDTO = om.readValue(
            restWorkTaskCategoryMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workTaskCategoryDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            WorkTaskCategoryDTO.class
        );

        // Validate the WorkTaskCategory in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedWorkTaskCategory = workTaskCategoryMapper.toEntity(returnedWorkTaskCategoryDTO);
        assertWorkTaskCategoryUpdatableFieldsEquals(returnedWorkTaskCategory, getPersistedWorkTaskCategory(returnedWorkTaskCategory));

        insertedWorkTaskCategory = returnedWorkTaskCategory;
    }

    @Test
    @Transactional
    void createWorkTaskCategoryWithExistingId() throws Exception {
        // Create the WorkTaskCategory with an existing ID
        workTaskCategory.setId(1L);
        WorkTaskCategoryDTO workTaskCategoryDTO = workTaskCategoryMapper.toDto(workTaskCategory);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restWorkTaskCategoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workTaskCategoryDTO)))
            .andExpect(status().isBadRequest());

        // Validate the WorkTaskCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllWorkTaskCategories() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList
        restWorkTaskCategoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(workTaskCategory.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].showInDropdown").value(hasItem(DEFAULT_SHOW_IN_DROPDOWN)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getWorkTaskCategory() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get the workTaskCategory
        restWorkTaskCategoryMockMvc
            .perform(get(ENTITY_API_URL_ID, workTaskCategory.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(workTaskCategory.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.showInDropdown").value(DEFAULT_SHOW_IN_DROPDOWN))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getWorkTaskCategoriesByIdFiltering() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        Long id = workTaskCategory.getId();

        defaultWorkTaskCategoryFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultWorkTaskCategoryFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultWorkTaskCategoryFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where code equals to
        defaultWorkTaskCategoryFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where code in
        defaultWorkTaskCategoryFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where code is not null
        defaultWorkTaskCategoryFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where code contains
        defaultWorkTaskCategoryFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where code does not contain
        defaultWorkTaskCategoryFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where description equals to
        defaultWorkTaskCategoryFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where description in
        defaultWorkTaskCategoryFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where description is not null
        defaultWorkTaskCategoryFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where description contains
        defaultWorkTaskCategoryFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where description does not contain
        defaultWorkTaskCategoryFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByShowInDropdownIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where showInDropdown equals to
        defaultWorkTaskCategoryFiltering(
            "showInDropdown.equals=" + DEFAULT_SHOW_IN_DROPDOWN,
            "showInDropdown.equals=" + UPDATED_SHOW_IN_DROPDOWN
        );
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByShowInDropdownIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where showInDropdown in
        defaultWorkTaskCategoryFiltering(
            "showInDropdown.in=" + DEFAULT_SHOW_IN_DROPDOWN + "," + UPDATED_SHOW_IN_DROPDOWN,
            "showInDropdown.in=" + UPDATED_SHOW_IN_DROPDOWN
        );
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByShowInDropdownIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where showInDropdown is not null
        defaultWorkTaskCategoryFiltering("showInDropdown.specified=true", "showInDropdown.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where createdBy equals to
        defaultWorkTaskCategoryFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where createdBy in
        defaultWorkTaskCategoryFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where createdBy is not null
        defaultWorkTaskCategoryFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where createdBy contains
        defaultWorkTaskCategoryFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where createdBy does not contain
        defaultWorkTaskCategoryFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where createdDate equals to
        defaultWorkTaskCategoryFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where createdDate in
        defaultWorkTaskCategoryFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where createdDate is not null
        defaultWorkTaskCategoryFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where lastModifiedBy equals to
        defaultWorkTaskCategoryFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where lastModifiedBy in
        defaultWorkTaskCategoryFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where lastModifiedBy is not null
        defaultWorkTaskCategoryFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where lastModifiedBy contains
        defaultWorkTaskCategoryFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where lastModifiedBy does not contain
        defaultWorkTaskCategoryFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where lastModifiedDate equals to
        defaultWorkTaskCategoryFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where lastModifiedDate in
        defaultWorkTaskCategoryFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        // Get all the workTaskCategoryList where lastModifiedDate is not null
        defaultWorkTaskCategoryFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkTaskCategoriesByWorkTaskIsEqualToSomething() throws Exception {
        WorkTask workTask;
        if (TestUtil.findAll(em, WorkTask.class).isEmpty()) {
            workTaskCategoryRepository.saveAndFlush(workTaskCategory);
            workTask = WorkTaskResourceIT.createEntity();
        } else {
            workTask = TestUtil.findAll(em, WorkTask.class).getFirst();
        }
        em.persist(workTask);
        em.flush();
        workTaskCategory.addWorkTask(workTask);
        workTaskCategoryRepository.saveAndFlush(workTaskCategory);
        Long workTaskId = workTask.getId();
        // Get all the workTaskCategoryList where workTask equals to workTaskId
        defaultWorkTaskCategoryShouldBeFound("workTaskId.equals=" + workTaskId);

        // Get all the workTaskCategoryList where workTask equals to (workTaskId + 1)
        defaultWorkTaskCategoryShouldNotBeFound("workTaskId.equals=" + (workTaskId + 1));
    }

    private void defaultWorkTaskCategoryFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultWorkTaskCategoryShouldBeFound(shouldBeFound);
        defaultWorkTaskCategoryShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultWorkTaskCategoryShouldBeFound(String filter) throws Exception {
        restWorkTaskCategoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(workTaskCategory.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].showInDropdown").value(hasItem(DEFAULT_SHOW_IN_DROPDOWN)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restWorkTaskCategoryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultWorkTaskCategoryShouldNotBeFound(String filter) throws Exception {
        restWorkTaskCategoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restWorkTaskCategoryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingWorkTaskCategory() throws Exception {
        // Get the workTaskCategory
        restWorkTaskCategoryMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingWorkTaskCategory() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workTaskCategory
        WorkTaskCategory updatedWorkTaskCategory = workTaskCategoryRepository.findById(workTaskCategory.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedWorkTaskCategory are not directly saved in db
        em.detach(updatedWorkTaskCategory);
        updatedWorkTaskCategory
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .showInDropdown(UPDATED_SHOW_IN_DROPDOWN)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        WorkTaskCategoryDTO workTaskCategoryDTO = workTaskCategoryMapper.toDto(updatedWorkTaskCategory);

        restWorkTaskCategoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, workTaskCategoryDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workTaskCategoryDTO))
            )
            .andExpect(status().isOk());

        // Validate the WorkTaskCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedWorkTaskCategoryToMatchAllProperties(updatedWorkTaskCategory);
    }

    @Test
    @Transactional
    void putNonExistingWorkTaskCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workTaskCategory.setId(longCount.incrementAndGet());

        // Create the WorkTaskCategory
        WorkTaskCategoryDTO workTaskCategoryDTO = workTaskCategoryMapper.toDto(workTaskCategory);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restWorkTaskCategoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, workTaskCategoryDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workTaskCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkTaskCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchWorkTaskCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workTaskCategory.setId(longCount.incrementAndGet());

        // Create the WorkTaskCategory
        WorkTaskCategoryDTO workTaskCategoryDTO = workTaskCategoryMapper.toDto(workTaskCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkTaskCategoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workTaskCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkTaskCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamWorkTaskCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workTaskCategory.setId(longCount.incrementAndGet());

        // Create the WorkTaskCategory
        WorkTaskCategoryDTO workTaskCategoryDTO = workTaskCategoryMapper.toDto(workTaskCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkTaskCategoryMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workTaskCategoryDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the WorkTaskCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateWorkTaskCategoryWithPatch() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workTaskCategory using partial update
        WorkTaskCategory partialUpdatedWorkTaskCategory = new WorkTaskCategory();
        partialUpdatedWorkTaskCategory.setId(workTaskCategory.getId());

        partialUpdatedWorkTaskCategory
            .code(UPDATED_CODE)
            .showInDropdown(UPDATED_SHOW_IN_DROPDOWN)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restWorkTaskCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedWorkTaskCategory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedWorkTaskCategory))
            )
            .andExpect(status().isOk());

        // Validate the WorkTaskCategory in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertWorkTaskCategoryUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedWorkTaskCategory, workTaskCategory),
            getPersistedWorkTaskCategory(workTaskCategory)
        );
    }

    @Test
    @Transactional
    void fullUpdateWorkTaskCategoryWithPatch() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workTaskCategory using partial update
        WorkTaskCategory partialUpdatedWorkTaskCategory = new WorkTaskCategory();
        partialUpdatedWorkTaskCategory.setId(workTaskCategory.getId());

        partialUpdatedWorkTaskCategory
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .showInDropdown(UPDATED_SHOW_IN_DROPDOWN)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restWorkTaskCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedWorkTaskCategory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedWorkTaskCategory))
            )
            .andExpect(status().isOk());

        // Validate the WorkTaskCategory in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertWorkTaskCategoryUpdatableFieldsEquals(
            partialUpdatedWorkTaskCategory,
            getPersistedWorkTaskCategory(partialUpdatedWorkTaskCategory)
        );
    }

    @Test
    @Transactional
    void patchNonExistingWorkTaskCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workTaskCategory.setId(longCount.incrementAndGet());

        // Create the WorkTaskCategory
        WorkTaskCategoryDTO workTaskCategoryDTO = workTaskCategoryMapper.toDto(workTaskCategory);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restWorkTaskCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, workTaskCategoryDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(workTaskCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkTaskCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchWorkTaskCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workTaskCategory.setId(longCount.incrementAndGet());

        // Create the WorkTaskCategory
        WorkTaskCategoryDTO workTaskCategoryDTO = workTaskCategoryMapper.toDto(workTaskCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkTaskCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(workTaskCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkTaskCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamWorkTaskCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workTaskCategory.setId(longCount.incrementAndGet());

        // Create the WorkTaskCategory
        WorkTaskCategoryDTO workTaskCategoryDTO = workTaskCategoryMapper.toDto(workTaskCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkTaskCategoryMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(workTaskCategoryDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the WorkTaskCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteWorkTaskCategory() throws Exception {
        // Initialize the database
        insertedWorkTaskCategory = workTaskCategoryRepository.saveAndFlush(workTaskCategory);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the workTaskCategory
        restWorkTaskCategoryMockMvc
            .perform(delete(ENTITY_API_URL_ID, workTaskCategory.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return workTaskCategoryRepository.count();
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

    protected WorkTaskCategory getPersistedWorkTaskCategory(WorkTaskCategory workTaskCategory) {
        return workTaskCategoryRepository.findById(workTaskCategory.getId()).orElseThrow();
    }

    protected void assertPersistedWorkTaskCategoryToMatchAllProperties(WorkTaskCategory expectedWorkTaskCategory) {
        assertWorkTaskCategoryAllPropertiesEquals(expectedWorkTaskCategory, getPersistedWorkTaskCategory(expectedWorkTaskCategory));
    }

    protected void assertPersistedWorkTaskCategoryToMatchUpdatableProperties(WorkTaskCategory expectedWorkTaskCategory) {
        assertWorkTaskCategoryAllUpdatablePropertiesEquals(
            expectedWorkTaskCategory,
            getPersistedWorkTaskCategory(expectedWorkTaskCategory)
        );
    }
}
