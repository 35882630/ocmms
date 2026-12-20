package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.OrganizationMemberAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.User;
import com.ocmms.cmms.domain.enumeration.MemberType;
import com.ocmms.cmms.repository.OrganizationMemberRepository;
import com.ocmms.cmms.repository.UserRepository;
import com.ocmms.cmms.service.OrganizationMemberService;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.mapper.OrganizationMemberMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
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
 * Integration tests for the {@link OrganizationMemberResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class OrganizationMemberResourceIT {

    private static final String DEFAULT_PERSON_ID = "AAAAAAAAAA";
    private static final String UPDATED_PERSON_ID = "BBBBBBBBBB";

    private static final String DEFAULT_DEPARTMENT = "AAAAAAAAAA";
    private static final String UPDATED_DEPARTMENT = "BBBBBBBBBB";

    private static final String DEFAULT_FULL_NAME = "AAAAAAAAAA";
    private static final String UPDATED_FULL_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_PHONE = "AAAAAAAAAA";
    private static final String UPDATED_PHONE = "BBBBBBBBBB";

    private static final ZonedDateTime DEFAULT_ENROLLMENT_DATE = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_ENROLLMENT_DATE = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_ENROLLMENT_DATE = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_RESIGNATION_DATE = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_RESIGNATION_DATE = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_RESIGNATION_DATE = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final String DEFAULT_MEMO = "AAAAAAAAAA";
    private static final String UPDATED_MEMO = "BBBBBBBBBB";

    private static final MemberType DEFAULT_MEMBER_TYPE = MemberType.CUSTOMER;
    private static final MemberType UPDATED_MEMBER_TYPE = MemberType.EMPLOYEE;

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/organization-members";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private OrganizationMemberRepository organizationMemberRepository;

    @Autowired
    private UserRepository userRepository;

    @Mock
    private OrganizationMemberRepository organizationMemberRepositoryMock;

    @Autowired
    private OrganizationMemberMapper organizationMemberMapper;

    @Mock
    private OrganizationMemberService organizationMemberServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restOrganizationMemberMockMvc;

    private OrganizationMember organizationMember;

    private OrganizationMember insertedOrganizationMember;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static OrganizationMember createEntity() {
        return new OrganizationMember()
            .personId(DEFAULT_PERSON_ID)
            .department(DEFAULT_DEPARTMENT)
            .fullName(DEFAULT_FULL_NAME)
            .phone(DEFAULT_PHONE)
            .enrollmentDate(DEFAULT_ENROLLMENT_DATE)
            .resignationDate(DEFAULT_RESIGNATION_DATE)
            .memo(DEFAULT_MEMO)
            .memberType(DEFAULT_MEMBER_TYPE)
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
    public static OrganizationMember createUpdatedEntity() {
        return new OrganizationMember()
            .personId(UPDATED_PERSON_ID)
            .department(UPDATED_DEPARTMENT)
            .fullName(UPDATED_FULL_NAME)
            .phone(UPDATED_PHONE)
            .enrollmentDate(UPDATED_ENROLLMENT_DATE)
            .resignationDate(UPDATED_RESIGNATION_DATE)
            .memo(UPDATED_MEMO)
            .memberType(UPDATED_MEMBER_TYPE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        organizationMember = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedOrganizationMember != null) {
            organizationMemberRepository.delete(insertedOrganizationMember);
            insertedOrganizationMember = null;
        }
    }

    @Test
    @Transactional
    void createOrganizationMember() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the OrganizationMember
        OrganizationMemberDTO organizationMemberDTO = organizationMemberMapper.toDto(organizationMember);
        var returnedOrganizationMemberDTO = om.readValue(
            restOrganizationMemberMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(organizationMemberDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            OrganizationMemberDTO.class
        );

        // Validate the OrganizationMember in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedOrganizationMember = organizationMemberMapper.toEntity(returnedOrganizationMemberDTO);
        assertOrganizationMemberUpdatableFieldsEquals(
            returnedOrganizationMember,
            getPersistedOrganizationMember(returnedOrganizationMember)
        );

        insertedOrganizationMember = returnedOrganizationMember;
    }

    @Test
    @Transactional
    void createOrganizationMemberWithExistingId() throws Exception {
        // Create the OrganizationMember with an existing ID
        organizationMember.setId(1L);
        OrganizationMemberDTO organizationMemberDTO = organizationMemberMapper.toDto(organizationMember);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restOrganizationMemberMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(organizationMemberDTO)))
            .andExpect(status().isBadRequest());

        // Validate the OrganizationMember in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllOrganizationMembers() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList
        restOrganizationMemberMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(organizationMember.getId().intValue())))
            .andExpect(jsonPath("$.[*].personId").value(hasItem(DEFAULT_PERSON_ID)))
            .andExpect(jsonPath("$.[*].department").value(hasItem(DEFAULT_DEPARTMENT)))
            .andExpect(jsonPath("$.[*].fullName").value(hasItem(DEFAULT_FULL_NAME)))
            .andExpect(jsonPath("$.[*].phone").value(hasItem(DEFAULT_PHONE)))
            .andExpect(jsonPath("$.[*].enrollmentDate").value(hasItem(sameInstant(DEFAULT_ENROLLMENT_DATE))))
            .andExpect(jsonPath("$.[*].resignationDate").value(hasItem(sameInstant(DEFAULT_RESIGNATION_DATE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].memberType").value(hasItem(DEFAULT_MEMBER_TYPE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllOrganizationMembersWithEagerRelationshipsIsEnabled() throws Exception {
        when(organizationMemberServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restOrganizationMemberMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(organizationMemberServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllOrganizationMembersWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(organizationMemberServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restOrganizationMemberMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(organizationMemberRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getOrganizationMember() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get the organizationMember
        restOrganizationMemberMockMvc
            .perform(get(ENTITY_API_URL_ID, organizationMember.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(organizationMember.getId().intValue()))
            .andExpect(jsonPath("$.personId").value(DEFAULT_PERSON_ID))
            .andExpect(jsonPath("$.department").value(DEFAULT_DEPARTMENT))
            .andExpect(jsonPath("$.fullName").value(DEFAULT_FULL_NAME))
            .andExpect(jsonPath("$.phone").value(DEFAULT_PHONE))
            .andExpect(jsonPath("$.enrollmentDate").value(sameInstant(DEFAULT_ENROLLMENT_DATE)))
            .andExpect(jsonPath("$.resignationDate").value(sameInstant(DEFAULT_RESIGNATION_DATE)))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.memberType").value(DEFAULT_MEMBER_TYPE.toString()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getOrganizationMembersByIdFiltering() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        Long id = organizationMember.getId();

        defaultOrganizationMemberFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultOrganizationMemberFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultOrganizationMemberFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByPersonIdIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where personId equals to
        defaultOrganizationMemberFiltering("personId.equals=" + DEFAULT_PERSON_ID, "personId.equals=" + UPDATED_PERSON_ID);
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByPersonIdIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where personId in
        defaultOrganizationMemberFiltering(
            "personId.in=" + DEFAULT_PERSON_ID + "," + UPDATED_PERSON_ID,
            "personId.in=" + UPDATED_PERSON_ID
        );
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByPersonIdIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where personId is not null
        defaultOrganizationMemberFiltering("personId.specified=true", "personId.specified=false");
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByPersonIdContainsSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where personId contains
        defaultOrganizationMemberFiltering("personId.contains=" + DEFAULT_PERSON_ID, "personId.contains=" + UPDATED_PERSON_ID);
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByPersonIdNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where personId does not contain
        defaultOrganizationMemberFiltering("personId.doesNotContain=" + UPDATED_PERSON_ID, "personId.doesNotContain=" + DEFAULT_PERSON_ID);
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByDepartmentIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where department equals to
        defaultOrganizationMemberFiltering("department.equals=" + DEFAULT_DEPARTMENT, "department.equals=" + UPDATED_DEPARTMENT);
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByDepartmentIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where department in
        defaultOrganizationMemberFiltering(
            "department.in=" + DEFAULT_DEPARTMENT + "," + UPDATED_DEPARTMENT,
            "department.in=" + UPDATED_DEPARTMENT
        );
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByDepartmentIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where department is not null
        defaultOrganizationMemberFiltering("department.specified=true", "department.specified=false");
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByDepartmentContainsSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where department contains
        defaultOrganizationMemberFiltering("department.contains=" + DEFAULT_DEPARTMENT, "department.contains=" + UPDATED_DEPARTMENT);
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByDepartmentNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where department does not contain
        defaultOrganizationMemberFiltering(
            "department.doesNotContain=" + UPDATED_DEPARTMENT,
            "department.doesNotContain=" + DEFAULT_DEPARTMENT
        );
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByFullNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where fullName equals to
        defaultOrganizationMemberFiltering("fullName.equals=" + DEFAULT_FULL_NAME, "fullName.equals=" + UPDATED_FULL_NAME);
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByFullNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where fullName in
        defaultOrganizationMemberFiltering(
            "fullName.in=" + DEFAULT_FULL_NAME + "," + UPDATED_FULL_NAME,
            "fullName.in=" + UPDATED_FULL_NAME
        );
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByFullNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where fullName is not null
        defaultOrganizationMemberFiltering("fullName.specified=true", "fullName.specified=false");
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByFullNameContainsSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where fullName contains
        defaultOrganizationMemberFiltering("fullName.contains=" + DEFAULT_FULL_NAME, "fullName.contains=" + UPDATED_FULL_NAME);
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByFullNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where fullName does not contain
        defaultOrganizationMemberFiltering("fullName.doesNotContain=" + UPDATED_FULL_NAME, "fullName.doesNotContain=" + DEFAULT_FULL_NAME);
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByPhoneIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where phone equals to
        defaultOrganizationMemberFiltering("phone.equals=" + DEFAULT_PHONE, "phone.equals=" + UPDATED_PHONE);
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByPhoneIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where phone in
        defaultOrganizationMemberFiltering("phone.in=" + DEFAULT_PHONE + "," + UPDATED_PHONE, "phone.in=" + UPDATED_PHONE);
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByPhoneIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where phone is not null
        defaultOrganizationMemberFiltering("phone.specified=true", "phone.specified=false");
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByPhoneContainsSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where phone contains
        defaultOrganizationMemberFiltering("phone.contains=" + DEFAULT_PHONE, "phone.contains=" + UPDATED_PHONE);
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByPhoneNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where phone does not contain
        defaultOrganizationMemberFiltering("phone.doesNotContain=" + UPDATED_PHONE, "phone.doesNotContain=" + DEFAULT_PHONE);
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByEnrollmentDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where enrollmentDate equals to
        defaultOrganizationMemberFiltering(
            "enrollmentDate.equals=" + DEFAULT_ENROLLMENT_DATE,
            "enrollmentDate.equals=" + UPDATED_ENROLLMENT_DATE
        );
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByEnrollmentDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where enrollmentDate in
        defaultOrganizationMemberFiltering(
            "enrollmentDate.in=" + DEFAULT_ENROLLMENT_DATE + "," + UPDATED_ENROLLMENT_DATE,
            "enrollmentDate.in=" + UPDATED_ENROLLMENT_DATE
        );
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByEnrollmentDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where enrollmentDate is not null
        defaultOrganizationMemberFiltering("enrollmentDate.specified=true", "enrollmentDate.specified=false");
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByEnrollmentDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where enrollmentDate is greater than or equal to
        defaultOrganizationMemberFiltering(
            "enrollmentDate.greaterThanOrEqual=" + DEFAULT_ENROLLMENT_DATE,
            "enrollmentDate.greaterThanOrEqual=" + UPDATED_ENROLLMENT_DATE
        );
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByEnrollmentDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where enrollmentDate is less than or equal to
        defaultOrganizationMemberFiltering(
            "enrollmentDate.lessThanOrEqual=" + DEFAULT_ENROLLMENT_DATE,
            "enrollmentDate.lessThanOrEqual=" + SMALLER_ENROLLMENT_DATE
        );
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByEnrollmentDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where enrollmentDate is less than
        defaultOrganizationMemberFiltering(
            "enrollmentDate.lessThan=" + UPDATED_ENROLLMENT_DATE,
            "enrollmentDate.lessThan=" + DEFAULT_ENROLLMENT_DATE
        );
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByEnrollmentDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where enrollmentDate is greater than
        defaultOrganizationMemberFiltering(
            "enrollmentDate.greaterThan=" + SMALLER_ENROLLMENT_DATE,
            "enrollmentDate.greaterThan=" + DEFAULT_ENROLLMENT_DATE
        );
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByResignationDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where resignationDate equals to
        defaultOrganizationMemberFiltering(
            "resignationDate.equals=" + DEFAULT_RESIGNATION_DATE,
            "resignationDate.equals=" + UPDATED_RESIGNATION_DATE
        );
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByResignationDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where resignationDate in
        defaultOrganizationMemberFiltering(
            "resignationDate.in=" + DEFAULT_RESIGNATION_DATE + "," + UPDATED_RESIGNATION_DATE,
            "resignationDate.in=" + UPDATED_RESIGNATION_DATE
        );
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByResignationDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where resignationDate is not null
        defaultOrganizationMemberFiltering("resignationDate.specified=true", "resignationDate.specified=false");
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByResignationDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where resignationDate is greater than or equal to
        defaultOrganizationMemberFiltering(
            "resignationDate.greaterThanOrEqual=" + DEFAULT_RESIGNATION_DATE,
            "resignationDate.greaterThanOrEqual=" + UPDATED_RESIGNATION_DATE
        );
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByResignationDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where resignationDate is less than or equal to
        defaultOrganizationMemberFiltering(
            "resignationDate.lessThanOrEqual=" + DEFAULT_RESIGNATION_DATE,
            "resignationDate.lessThanOrEqual=" + SMALLER_RESIGNATION_DATE
        );
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByResignationDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where resignationDate is less than
        defaultOrganizationMemberFiltering(
            "resignationDate.lessThan=" + UPDATED_RESIGNATION_DATE,
            "resignationDate.lessThan=" + DEFAULT_RESIGNATION_DATE
        );
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByResignationDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where resignationDate is greater than
        defaultOrganizationMemberFiltering(
            "resignationDate.greaterThan=" + SMALLER_RESIGNATION_DATE,
            "resignationDate.greaterThan=" + DEFAULT_RESIGNATION_DATE
        );
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where memo equals to
        defaultOrganizationMemberFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where memo in
        defaultOrganizationMemberFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where memo is not null
        defaultOrganizationMemberFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where memo contains
        defaultOrganizationMemberFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where memo does not contain
        defaultOrganizationMemberFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByMemberTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where memberType equals to
        defaultOrganizationMemberFiltering("memberType.equals=" + DEFAULT_MEMBER_TYPE, "memberType.equals=" + UPDATED_MEMBER_TYPE);
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByMemberTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where memberType in
        defaultOrganizationMemberFiltering(
            "memberType.in=" + DEFAULT_MEMBER_TYPE + "," + UPDATED_MEMBER_TYPE,
            "memberType.in=" + UPDATED_MEMBER_TYPE
        );
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByMemberTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where memberType is not null
        defaultOrganizationMemberFiltering("memberType.specified=true", "memberType.specified=false");
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where createdBy equals to
        defaultOrganizationMemberFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where createdBy in
        defaultOrganizationMemberFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where createdBy is not null
        defaultOrganizationMemberFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where createdBy contains
        defaultOrganizationMemberFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where createdBy does not contain
        defaultOrganizationMemberFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where createdDate equals to
        defaultOrganizationMemberFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where createdDate in
        defaultOrganizationMemberFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where createdDate is not null
        defaultOrganizationMemberFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where lastModifiedBy equals to
        defaultOrganizationMemberFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where lastModifiedBy in
        defaultOrganizationMemberFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where lastModifiedBy is not null
        defaultOrganizationMemberFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where lastModifiedBy contains
        defaultOrganizationMemberFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where lastModifiedBy does not contain
        defaultOrganizationMemberFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where lastModifiedDate equals to
        defaultOrganizationMemberFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where lastModifiedDate in
        defaultOrganizationMemberFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        // Get all the organizationMemberList where lastModifiedDate is not null
        defaultOrganizationMemberFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByUserIsEqualToSomething() throws Exception {
        User user;
        if (TestUtil.findAll(em, User.class).isEmpty()) {
            organizationMemberRepository.saveAndFlush(organizationMember);
            user = UserResourceIT.createEntity();
        } else {
            user = TestUtil.findAll(em, User.class).getFirst();
        }
        em.persist(user);
        em.flush();
        organizationMember.setUser(user);
        organizationMemberRepository.saveAndFlush(organizationMember);
        Long userId = user.getId();
        // Get all the organizationMemberList where user equals to userId
        defaultOrganizationMemberShouldBeFound("userId.equals=" + userId);

        // Get all the organizationMemberList where user equals to (userId + 1)
        defaultOrganizationMemberShouldNotBeFound("userId.equals=" + (userId + 1));
    }

    @Test
    @Transactional
    void getAllOrganizationMembersByOrganizationIsEqualToSomething() throws Exception {
        Organization organization;
        if (TestUtil.findAll(em, Organization.class).isEmpty()) {
            organizationMemberRepository.saveAndFlush(organizationMember);
            organization = OrganizationResourceIT.createEntity();
        } else {
            organization = TestUtil.findAll(em, Organization.class).getFirst();
        }
        em.persist(organization);
        em.flush();
        organizationMember.setOrganization(organization);
        organizationMemberRepository.saveAndFlush(organizationMember);
        Long organizationId = organization.getId();
        // Get all the organizationMemberList where organization equals to organizationId
        defaultOrganizationMemberShouldBeFound("organizationId.equals=" + organizationId);

        // Get all the organizationMemberList where organization equals to (organizationId + 1)
        defaultOrganizationMemberShouldNotBeFound("organizationId.equals=" + (organizationId + 1));
    }

    private void defaultOrganizationMemberFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultOrganizationMemberShouldBeFound(shouldBeFound);
        defaultOrganizationMemberShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultOrganizationMemberShouldBeFound(String filter) throws Exception {
        restOrganizationMemberMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(organizationMember.getId().intValue())))
            .andExpect(jsonPath("$.[*].personId").value(hasItem(DEFAULT_PERSON_ID)))
            .andExpect(jsonPath("$.[*].department").value(hasItem(DEFAULT_DEPARTMENT)))
            .andExpect(jsonPath("$.[*].fullName").value(hasItem(DEFAULT_FULL_NAME)))
            .andExpect(jsonPath("$.[*].phone").value(hasItem(DEFAULT_PHONE)))
            .andExpect(jsonPath("$.[*].enrollmentDate").value(hasItem(sameInstant(DEFAULT_ENROLLMENT_DATE))))
            .andExpect(jsonPath("$.[*].resignationDate").value(hasItem(sameInstant(DEFAULT_RESIGNATION_DATE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].memberType").value(hasItem(DEFAULT_MEMBER_TYPE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restOrganizationMemberMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultOrganizationMemberShouldNotBeFound(String filter) throws Exception {
        restOrganizationMemberMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restOrganizationMemberMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingOrganizationMember() throws Exception {
        // Get the organizationMember
        restOrganizationMemberMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingOrganizationMember() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the organizationMember
        OrganizationMember updatedOrganizationMember = organizationMemberRepository.findById(organizationMember.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedOrganizationMember are not directly saved in db
        em.detach(updatedOrganizationMember);
        updatedOrganizationMember
            .personId(UPDATED_PERSON_ID)
            .department(UPDATED_DEPARTMENT)
            .fullName(UPDATED_FULL_NAME)
            .phone(UPDATED_PHONE)
            .enrollmentDate(UPDATED_ENROLLMENT_DATE)
            .resignationDate(UPDATED_RESIGNATION_DATE)
            .memo(UPDATED_MEMO)
            .memberType(UPDATED_MEMBER_TYPE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        OrganizationMemberDTO organizationMemberDTO = organizationMemberMapper.toDto(updatedOrganizationMember);

        restOrganizationMemberMockMvc
            .perform(
                put(ENTITY_API_URL_ID, organizationMemberDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(organizationMemberDTO))
            )
            .andExpect(status().isOk());

        // Validate the OrganizationMember in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedOrganizationMemberToMatchAllProperties(updatedOrganizationMember);
    }

    @Test
    @Transactional
    void putNonExistingOrganizationMember() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        organizationMember.setId(longCount.incrementAndGet());

        // Create the OrganizationMember
        OrganizationMemberDTO organizationMemberDTO = organizationMemberMapper.toDto(organizationMember);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOrganizationMemberMockMvc
            .perform(
                put(ENTITY_API_URL_ID, organizationMemberDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(organizationMemberDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OrganizationMember in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchOrganizationMember() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        organizationMember.setId(longCount.incrementAndGet());

        // Create the OrganizationMember
        OrganizationMemberDTO organizationMemberDTO = organizationMemberMapper.toDto(organizationMember);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOrganizationMemberMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(organizationMemberDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OrganizationMember in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamOrganizationMember() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        organizationMember.setId(longCount.incrementAndGet());

        // Create the OrganizationMember
        OrganizationMemberDTO organizationMemberDTO = organizationMemberMapper.toDto(organizationMember);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOrganizationMemberMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(organizationMemberDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the OrganizationMember in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateOrganizationMemberWithPatch() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the organizationMember using partial update
        OrganizationMember partialUpdatedOrganizationMember = new OrganizationMember();
        partialUpdatedOrganizationMember.setId(organizationMember.getId());

        partialUpdatedOrganizationMember
            .department(UPDATED_DEPARTMENT)
            .enrollmentDate(UPDATED_ENROLLMENT_DATE)
            .memberType(UPDATED_MEMBER_TYPE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restOrganizationMemberMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOrganizationMember.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOrganizationMember))
            )
            .andExpect(status().isOk());

        // Validate the OrganizationMember in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOrganizationMemberUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedOrganizationMember, organizationMember),
            getPersistedOrganizationMember(organizationMember)
        );
    }

    @Test
    @Transactional
    void fullUpdateOrganizationMemberWithPatch() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the organizationMember using partial update
        OrganizationMember partialUpdatedOrganizationMember = new OrganizationMember();
        partialUpdatedOrganizationMember.setId(organizationMember.getId());

        partialUpdatedOrganizationMember
            .personId(UPDATED_PERSON_ID)
            .department(UPDATED_DEPARTMENT)
            .fullName(UPDATED_FULL_NAME)
            .phone(UPDATED_PHONE)
            .enrollmentDate(UPDATED_ENROLLMENT_DATE)
            .resignationDate(UPDATED_RESIGNATION_DATE)
            .memo(UPDATED_MEMO)
            .memberType(UPDATED_MEMBER_TYPE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restOrganizationMemberMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOrganizationMember.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOrganizationMember))
            )
            .andExpect(status().isOk());

        // Validate the OrganizationMember in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOrganizationMemberUpdatableFieldsEquals(
            partialUpdatedOrganizationMember,
            getPersistedOrganizationMember(partialUpdatedOrganizationMember)
        );
    }

    @Test
    @Transactional
    void patchNonExistingOrganizationMember() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        organizationMember.setId(longCount.incrementAndGet());

        // Create the OrganizationMember
        OrganizationMemberDTO organizationMemberDTO = organizationMemberMapper.toDto(organizationMember);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOrganizationMemberMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, organizationMemberDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(organizationMemberDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OrganizationMember in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchOrganizationMember() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        organizationMember.setId(longCount.incrementAndGet());

        // Create the OrganizationMember
        OrganizationMemberDTO organizationMemberDTO = organizationMemberMapper.toDto(organizationMember);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOrganizationMemberMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(organizationMemberDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OrganizationMember in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamOrganizationMember() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        organizationMember.setId(longCount.incrementAndGet());

        // Create the OrganizationMember
        OrganizationMemberDTO organizationMemberDTO = organizationMemberMapper.toDto(organizationMember);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOrganizationMemberMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(organizationMemberDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the OrganizationMember in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteOrganizationMember() throws Exception {
        // Initialize the database
        insertedOrganizationMember = organizationMemberRepository.saveAndFlush(organizationMember);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the organizationMember
        restOrganizationMemberMockMvc
            .perform(delete(ENTITY_API_URL_ID, organizationMember.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return organizationMemberRepository.count();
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

    protected OrganizationMember getPersistedOrganizationMember(OrganizationMember organizationMember) {
        return organizationMemberRepository.findById(organizationMember.getId()).orElseThrow();
    }

    protected void assertPersistedOrganizationMemberToMatchAllProperties(OrganizationMember expectedOrganizationMember) {
        assertOrganizationMemberAllPropertiesEquals(expectedOrganizationMember, getPersistedOrganizationMember(expectedOrganizationMember));
    }

    protected void assertPersistedOrganizationMemberToMatchUpdatableProperties(OrganizationMember expectedOrganizationMember) {
        assertOrganizationMemberAllUpdatablePropertiesEquals(
            expectedOrganizationMember,
            getPersistedOrganizationMember(expectedOrganizationMember)
        );
    }
}
