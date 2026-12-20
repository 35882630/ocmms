package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.RewardRecognitionAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.RewardRecognition;
import com.ocmms.cmms.repository.RewardRecognitionRepository;
import com.ocmms.cmms.service.RewardRecognitionService;
import com.ocmms.cmms.service.dto.RewardRecognitionDTO;
import com.ocmms.cmms.service.mapper.RewardRecognitionMapper;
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
 * Integration tests for the {@link RewardRecognitionResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class RewardRecognitionResourceIT {

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_DEPARTMENT = "AAAAAAAAAA";
    private static final String UPDATED_DEPARTMENT = "BBBBBBBBBB";

    private static final String DEFAULT_AVATAR = "AAAAAAAAAA";
    private static final String UPDATED_AVATAR = "BBBBBBBBBB";

    private static final Boolean DEFAULT_ENABLED = false;
    private static final Boolean UPDATED_ENABLED = true;

    private static final String DEFAULT_MEMO = "AAAAAAAAAA";
    private static final String UPDATED_MEMO = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/reward-recognitions";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private RewardRecognitionRepository rewardRecognitionRepository;

    @Mock
    private RewardRecognitionRepository rewardRecognitionRepositoryMock;

    @Autowired
    private RewardRecognitionMapper rewardRecognitionMapper;

    @Mock
    private RewardRecognitionService rewardRecognitionServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restRewardRecognitionMockMvc;

    private RewardRecognition rewardRecognition;

    private RewardRecognition insertedRewardRecognition;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static RewardRecognition createEntity() {
        return new RewardRecognition()
            .description(DEFAULT_DESCRIPTION)
            .department(DEFAULT_DEPARTMENT)
            .avatar(DEFAULT_AVATAR)
            .enabled(DEFAULT_ENABLED)
            .memo(DEFAULT_MEMO)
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
    public static RewardRecognition createUpdatedEntity() {
        return new RewardRecognition()
            .description(UPDATED_DESCRIPTION)
            .department(UPDATED_DEPARTMENT)
            .avatar(UPDATED_AVATAR)
            .enabled(UPDATED_ENABLED)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        rewardRecognition = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedRewardRecognition != null) {
            rewardRecognitionRepository.delete(insertedRewardRecognition);
            insertedRewardRecognition = null;
        }
    }

    @Test
    @Transactional
    void createRewardRecognition() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the RewardRecognition
        RewardRecognitionDTO rewardRecognitionDTO = rewardRecognitionMapper.toDto(rewardRecognition);
        var returnedRewardRecognitionDTO = om.readValue(
            restRewardRecognitionMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rewardRecognitionDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            RewardRecognitionDTO.class
        );

        // Validate the RewardRecognition in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedRewardRecognition = rewardRecognitionMapper.toEntity(returnedRewardRecognitionDTO);
        assertRewardRecognitionUpdatableFieldsEquals(returnedRewardRecognition, getPersistedRewardRecognition(returnedRewardRecognition));

        insertedRewardRecognition = returnedRewardRecognition;
    }

    @Test
    @Transactional
    void createRewardRecognitionWithExistingId() throws Exception {
        // Create the RewardRecognition with an existing ID
        rewardRecognition.setId(1L);
        RewardRecognitionDTO rewardRecognitionDTO = rewardRecognitionMapper.toDto(rewardRecognition);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restRewardRecognitionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rewardRecognitionDTO)))
            .andExpect(status().isBadRequest());

        // Validate the RewardRecognition in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllRewardRecognitions() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList
        restRewardRecognitionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(rewardRecognition.getId().intValue())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].department").value(hasItem(DEFAULT_DEPARTMENT)))
            .andExpect(jsonPath("$.[*].avatar").value(hasItem(DEFAULT_AVATAR)))
            .andExpect(jsonPath("$.[*].enabled").value(hasItem(DEFAULT_ENABLED)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllRewardRecognitionsWithEagerRelationshipsIsEnabled() throws Exception {
        when(rewardRecognitionServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restRewardRecognitionMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(rewardRecognitionServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllRewardRecognitionsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(rewardRecognitionServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restRewardRecognitionMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(rewardRecognitionRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getRewardRecognition() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get the rewardRecognition
        restRewardRecognitionMockMvc
            .perform(get(ENTITY_API_URL_ID, rewardRecognition.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(rewardRecognition.getId().intValue()))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.department").value(DEFAULT_DEPARTMENT))
            .andExpect(jsonPath("$.avatar").value(DEFAULT_AVATAR))
            .andExpect(jsonPath("$.enabled").value(DEFAULT_ENABLED))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getRewardRecognitionsByIdFiltering() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        Long id = rewardRecognition.getId();

        defaultRewardRecognitionFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultRewardRecognitionFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultRewardRecognitionFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where description equals to
        defaultRewardRecognitionFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where description in
        defaultRewardRecognitionFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where description is not null
        defaultRewardRecognitionFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where description contains
        defaultRewardRecognitionFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where description does not contain
        defaultRewardRecognitionFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByDepartmentIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where department equals to
        defaultRewardRecognitionFiltering("department.equals=" + DEFAULT_DEPARTMENT, "department.equals=" + UPDATED_DEPARTMENT);
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByDepartmentIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where department in
        defaultRewardRecognitionFiltering(
            "department.in=" + DEFAULT_DEPARTMENT + "," + UPDATED_DEPARTMENT,
            "department.in=" + UPDATED_DEPARTMENT
        );
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByDepartmentIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where department is not null
        defaultRewardRecognitionFiltering("department.specified=true", "department.specified=false");
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByDepartmentContainsSomething() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where department contains
        defaultRewardRecognitionFiltering("department.contains=" + DEFAULT_DEPARTMENT, "department.contains=" + UPDATED_DEPARTMENT);
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByDepartmentNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where department does not contain
        defaultRewardRecognitionFiltering(
            "department.doesNotContain=" + UPDATED_DEPARTMENT,
            "department.doesNotContain=" + DEFAULT_DEPARTMENT
        );
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByAvatarIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where avatar equals to
        defaultRewardRecognitionFiltering("avatar.equals=" + DEFAULT_AVATAR, "avatar.equals=" + UPDATED_AVATAR);
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByAvatarIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where avatar in
        defaultRewardRecognitionFiltering("avatar.in=" + DEFAULT_AVATAR + "," + UPDATED_AVATAR, "avatar.in=" + UPDATED_AVATAR);
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByAvatarIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where avatar is not null
        defaultRewardRecognitionFiltering("avatar.specified=true", "avatar.specified=false");
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByAvatarContainsSomething() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where avatar contains
        defaultRewardRecognitionFiltering("avatar.contains=" + DEFAULT_AVATAR, "avatar.contains=" + UPDATED_AVATAR);
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByAvatarNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where avatar does not contain
        defaultRewardRecognitionFiltering("avatar.doesNotContain=" + UPDATED_AVATAR, "avatar.doesNotContain=" + DEFAULT_AVATAR);
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByEnabledIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where enabled equals to
        defaultRewardRecognitionFiltering("enabled.equals=" + DEFAULT_ENABLED, "enabled.equals=" + UPDATED_ENABLED);
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByEnabledIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where enabled in
        defaultRewardRecognitionFiltering("enabled.in=" + DEFAULT_ENABLED + "," + UPDATED_ENABLED, "enabled.in=" + UPDATED_ENABLED);
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByEnabledIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where enabled is not null
        defaultRewardRecognitionFiltering("enabled.specified=true", "enabled.specified=false");
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where memo equals to
        defaultRewardRecognitionFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where memo in
        defaultRewardRecognitionFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where memo is not null
        defaultRewardRecognitionFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where memo contains
        defaultRewardRecognitionFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where memo does not contain
        defaultRewardRecognitionFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where createdBy equals to
        defaultRewardRecognitionFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where createdBy in
        defaultRewardRecognitionFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where createdBy is not null
        defaultRewardRecognitionFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where createdBy contains
        defaultRewardRecognitionFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where createdBy does not contain
        defaultRewardRecognitionFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where createdDate equals to
        defaultRewardRecognitionFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where createdDate in
        defaultRewardRecognitionFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where createdDate is not null
        defaultRewardRecognitionFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where lastModifiedBy equals to
        defaultRewardRecognitionFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where lastModifiedBy in
        defaultRewardRecognitionFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where lastModifiedBy is not null
        defaultRewardRecognitionFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where lastModifiedBy contains
        defaultRewardRecognitionFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where lastModifiedBy does not contain
        defaultRewardRecognitionFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where lastModifiedDate equals to
        defaultRewardRecognitionFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where lastModifiedDate in
        defaultRewardRecognitionFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        // Get all the rewardRecognitionList where lastModifiedDate is not null
        defaultRewardRecognitionFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByMemberIsEqualToSomething() throws Exception {
        OrganizationMember member;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            rewardRecognitionRepository.saveAndFlush(rewardRecognition);
            member = OrganizationMemberResourceIT.createEntity();
        } else {
            member = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(member);
        em.flush();
        rewardRecognition.setMember(member);
        rewardRecognitionRepository.saveAndFlush(rewardRecognition);
        Long memberId = member.getId();
        // Get all the rewardRecognitionList where member equals to memberId
        defaultRewardRecognitionShouldBeFound("memberId.equals=" + memberId);

        // Get all the rewardRecognitionList where member equals to (memberId + 1)
        defaultRewardRecognitionShouldNotBeFound("memberId.equals=" + (memberId + 1));
    }

    @Test
    @Transactional
    void getAllRewardRecognitionsByReleaseIsEqualToSomething() throws Exception {
        Organization release;
        if (TestUtil.findAll(em, Organization.class).isEmpty()) {
            rewardRecognitionRepository.saveAndFlush(rewardRecognition);
            release = OrganizationResourceIT.createEntity();
        } else {
            release = TestUtil.findAll(em, Organization.class).getFirst();
        }
        em.persist(release);
        em.flush();
        rewardRecognition.setRelease(release);
        rewardRecognitionRepository.saveAndFlush(rewardRecognition);
        Long releaseId = release.getId();
        // Get all the rewardRecognitionList where release equals to releaseId
        defaultRewardRecognitionShouldBeFound("releaseId.equals=" + releaseId);

        // Get all the rewardRecognitionList where release equals to (releaseId + 1)
        defaultRewardRecognitionShouldNotBeFound("releaseId.equals=" + (releaseId + 1));
    }

    private void defaultRewardRecognitionFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultRewardRecognitionShouldBeFound(shouldBeFound);
        defaultRewardRecognitionShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultRewardRecognitionShouldBeFound(String filter) throws Exception {
        restRewardRecognitionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(rewardRecognition.getId().intValue())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].department").value(hasItem(DEFAULT_DEPARTMENT)))
            .andExpect(jsonPath("$.[*].avatar").value(hasItem(DEFAULT_AVATAR)))
            .andExpect(jsonPath("$.[*].enabled").value(hasItem(DEFAULT_ENABLED)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restRewardRecognitionMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultRewardRecognitionShouldNotBeFound(String filter) throws Exception {
        restRewardRecognitionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restRewardRecognitionMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingRewardRecognition() throws Exception {
        // Get the rewardRecognition
        restRewardRecognitionMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingRewardRecognition() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the rewardRecognition
        RewardRecognition updatedRewardRecognition = rewardRecognitionRepository.findById(rewardRecognition.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedRewardRecognition are not directly saved in db
        em.detach(updatedRewardRecognition);
        updatedRewardRecognition
            .description(UPDATED_DESCRIPTION)
            .department(UPDATED_DEPARTMENT)
            .avatar(UPDATED_AVATAR)
            .enabled(UPDATED_ENABLED)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        RewardRecognitionDTO rewardRecognitionDTO = rewardRecognitionMapper.toDto(updatedRewardRecognition);

        restRewardRecognitionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, rewardRecognitionDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(rewardRecognitionDTO))
            )
            .andExpect(status().isOk());

        // Validate the RewardRecognition in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedRewardRecognitionToMatchAllProperties(updatedRewardRecognition);
    }

    @Test
    @Transactional
    void putNonExistingRewardRecognition() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rewardRecognition.setId(longCount.incrementAndGet());

        // Create the RewardRecognition
        RewardRecognitionDTO rewardRecognitionDTO = rewardRecognitionMapper.toDto(rewardRecognition);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRewardRecognitionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, rewardRecognitionDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(rewardRecognitionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RewardRecognition in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchRewardRecognition() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rewardRecognition.setId(longCount.incrementAndGet());

        // Create the RewardRecognition
        RewardRecognitionDTO rewardRecognitionDTO = rewardRecognitionMapper.toDto(rewardRecognition);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRewardRecognitionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(rewardRecognitionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RewardRecognition in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamRewardRecognition() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rewardRecognition.setId(longCount.incrementAndGet());

        // Create the RewardRecognition
        RewardRecognitionDTO rewardRecognitionDTO = rewardRecognitionMapper.toDto(rewardRecognition);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRewardRecognitionMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(rewardRecognitionDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the RewardRecognition in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateRewardRecognitionWithPatch() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the rewardRecognition using partial update
        RewardRecognition partialUpdatedRewardRecognition = new RewardRecognition();
        partialUpdatedRewardRecognition.setId(rewardRecognition.getId());

        partialUpdatedRewardRecognition.memo(UPDATED_MEMO).createdDate(UPDATED_CREATED_DATE);

        restRewardRecognitionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRewardRecognition.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedRewardRecognition))
            )
            .andExpect(status().isOk());

        // Validate the RewardRecognition in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertRewardRecognitionUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedRewardRecognition, rewardRecognition),
            getPersistedRewardRecognition(rewardRecognition)
        );
    }

    @Test
    @Transactional
    void fullUpdateRewardRecognitionWithPatch() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the rewardRecognition using partial update
        RewardRecognition partialUpdatedRewardRecognition = new RewardRecognition();
        partialUpdatedRewardRecognition.setId(rewardRecognition.getId());

        partialUpdatedRewardRecognition
            .description(UPDATED_DESCRIPTION)
            .department(UPDATED_DEPARTMENT)
            .avatar(UPDATED_AVATAR)
            .enabled(UPDATED_ENABLED)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restRewardRecognitionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRewardRecognition.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedRewardRecognition))
            )
            .andExpect(status().isOk());

        // Validate the RewardRecognition in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertRewardRecognitionUpdatableFieldsEquals(
            partialUpdatedRewardRecognition,
            getPersistedRewardRecognition(partialUpdatedRewardRecognition)
        );
    }

    @Test
    @Transactional
    void patchNonExistingRewardRecognition() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rewardRecognition.setId(longCount.incrementAndGet());

        // Create the RewardRecognition
        RewardRecognitionDTO rewardRecognitionDTO = rewardRecognitionMapper.toDto(rewardRecognition);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRewardRecognitionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, rewardRecognitionDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(rewardRecognitionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RewardRecognition in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchRewardRecognition() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rewardRecognition.setId(longCount.incrementAndGet());

        // Create the RewardRecognition
        RewardRecognitionDTO rewardRecognitionDTO = rewardRecognitionMapper.toDto(rewardRecognition);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRewardRecognitionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(rewardRecognitionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RewardRecognition in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamRewardRecognition() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        rewardRecognition.setId(longCount.incrementAndGet());

        // Create the RewardRecognition
        RewardRecognitionDTO rewardRecognitionDTO = rewardRecognitionMapper.toDto(rewardRecognition);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRewardRecognitionMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(rewardRecognitionDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the RewardRecognition in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteRewardRecognition() throws Exception {
        // Initialize the database
        insertedRewardRecognition = rewardRecognitionRepository.saveAndFlush(rewardRecognition);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the rewardRecognition
        restRewardRecognitionMockMvc
            .perform(delete(ENTITY_API_URL_ID, rewardRecognition.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return rewardRecognitionRepository.count();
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

    protected RewardRecognition getPersistedRewardRecognition(RewardRecognition rewardRecognition) {
        return rewardRecognitionRepository.findById(rewardRecognition.getId()).orElseThrow();
    }

    protected void assertPersistedRewardRecognitionToMatchAllProperties(RewardRecognition expectedRewardRecognition) {
        assertRewardRecognitionAllPropertiesEquals(expectedRewardRecognition, getPersistedRewardRecognition(expectedRewardRecognition));
    }

    protected void assertPersistedRewardRecognitionToMatchUpdatableProperties(RewardRecognition expectedRewardRecognition) {
        assertRewardRecognitionAllUpdatablePropertiesEquals(
            expectedRewardRecognition,
            getPersistedRewardRecognition(expectedRewardRecognition)
        );
    }
}
