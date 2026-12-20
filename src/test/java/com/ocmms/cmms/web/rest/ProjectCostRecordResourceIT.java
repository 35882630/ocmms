package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ProjectCostRecordAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.Currency;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.Project;
import com.ocmms.cmms.domain.ProjectCostRecord;
import com.ocmms.cmms.domain.ProjectResourceAllocation;
import com.ocmms.cmms.domain.ProjectTask;
import com.ocmms.cmms.domain.enumeration.ProjectCostStatus;
import com.ocmms.cmms.domain.enumeration.ProjectCostType;
import com.ocmms.cmms.repository.ProjectCostRecordRepository;
import com.ocmms.cmms.service.ProjectCostRecordService;
import com.ocmms.cmms.service.dto.ProjectCostRecordDTO;
import com.ocmms.cmms.service.mapper.ProjectCostRecordMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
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
 * Integration tests for the {@link ProjectCostRecordResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ProjectCostRecordResourceIT {

    private static final String DEFAULT_COST_CODE = "AAAAAAAAAA";
    private static final String UPDATED_COST_CODE = "BBBBBBBBBB";

    private static final ProjectCostType DEFAULT_COST_TYPE = ProjectCostType.LABOR;
    private static final ProjectCostType UPDATED_COST_TYPE = ProjectCostType.MATERIAL;

    private static final LocalDate DEFAULT_INCURRED_AT = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_INCURRED_AT = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_INCURRED_AT = LocalDate.ofEpochDay(-1L);

    private static final BigDecimal DEFAULT_AMOUNT = new BigDecimal(1);
    private static final BigDecimal UPDATED_AMOUNT = new BigDecimal(2);
    private static final BigDecimal SMALLER_AMOUNT = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_TAX_AMOUNT = new BigDecimal(1);
    private static final BigDecimal UPDATED_TAX_AMOUNT = new BigDecimal(2);
    private static final BigDecimal SMALLER_TAX_AMOUNT = new BigDecimal(1 - 1);

    private static final String DEFAULT_INVOICE_NUMBER = "AAAAAAAAAA";
    private static final String UPDATED_INVOICE_NUMBER = "BBBBBBBBBB";

    private static final String DEFAULT_VENDOR_NAME = "AAAAAAAAAA";
    private static final String UPDATED_VENDOR_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final ProjectCostStatus DEFAULT_STATUS = ProjectCostStatus.PENDING_APPROVAL;
    private static final ProjectCostStatus UPDATED_STATUS = ProjectCostStatus.APPROVED;

    private static final ZonedDateTime DEFAULT_RECORDED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_RECORDED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_RECORDED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/project-cost-records";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ProjectCostRecordRepository projectCostRecordRepository;

    @Mock
    private ProjectCostRecordRepository projectCostRecordRepositoryMock;

    @Autowired
    private ProjectCostRecordMapper projectCostRecordMapper;

    @Mock
    private ProjectCostRecordService projectCostRecordServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restProjectCostRecordMockMvc;

    private ProjectCostRecord projectCostRecord;

    private ProjectCostRecord insertedProjectCostRecord;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProjectCostRecord createEntity(EntityManager em) {
        ProjectCostRecord projectCostRecord = new ProjectCostRecord()
            .costCode(DEFAULT_COST_CODE)
            .costType(DEFAULT_COST_TYPE)
            .incurredAt(DEFAULT_INCURRED_AT)
            .amount(DEFAULT_AMOUNT)
            .taxAmount(DEFAULT_TAX_AMOUNT)
            .invoiceNumber(DEFAULT_INVOICE_NUMBER)
            .vendorName(DEFAULT_VENDOR_NAME)
            .description(DEFAULT_DESCRIPTION)
            .status(DEFAULT_STATUS)
            .recordedAt(DEFAULT_RECORDED_AT)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
        // Add required entity
        Project project;
        if (TestUtil.findAll(em, Project.class).isEmpty()) {
            project = ProjectResourceIT.createEntity(em);
            em.persist(project);
            em.flush();
        } else {
            project = TestUtil.findAll(em, Project.class).getFirst();
        }
        projectCostRecord.setProject(project);
        // Add required entity
        Currency currency;
        if (TestUtil.findAll(em, Currency.class).isEmpty()) {
            currency = CurrencyResourceIT.createEntity();
            em.persist(currency);
            em.flush();
        } else {
            currency = TestUtil.findAll(em, Currency.class).getFirst();
        }
        projectCostRecord.setCurrency(currency);
        return projectCostRecord;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProjectCostRecord createUpdatedEntity(EntityManager em) {
        ProjectCostRecord updatedProjectCostRecord = new ProjectCostRecord()
            .costCode(UPDATED_COST_CODE)
            .costType(UPDATED_COST_TYPE)
            .incurredAt(UPDATED_INCURRED_AT)
            .amount(UPDATED_AMOUNT)
            .taxAmount(UPDATED_TAX_AMOUNT)
            .invoiceNumber(UPDATED_INVOICE_NUMBER)
            .vendorName(UPDATED_VENDOR_NAME)
            .description(UPDATED_DESCRIPTION)
            .status(UPDATED_STATUS)
            .recordedAt(UPDATED_RECORDED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        // Add required entity
        Project project;
        if (TestUtil.findAll(em, Project.class).isEmpty()) {
            project = ProjectResourceIT.createUpdatedEntity(em);
            em.persist(project);
            em.flush();
        } else {
            project = TestUtil.findAll(em, Project.class).getFirst();
        }
        updatedProjectCostRecord.setProject(project);
        // Add required entity
        Currency currency;
        if (TestUtil.findAll(em, Currency.class).isEmpty()) {
            currency = CurrencyResourceIT.createUpdatedEntity();
            em.persist(currency);
            em.flush();
        } else {
            currency = TestUtil.findAll(em, Currency.class).getFirst();
        }
        updatedProjectCostRecord.setCurrency(currency);
        return updatedProjectCostRecord;
    }

    @BeforeEach
    void initTest() {
        projectCostRecord = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedProjectCostRecord != null) {
            projectCostRecordRepository.delete(insertedProjectCostRecord);
            insertedProjectCostRecord = null;
        }
    }

    @Test
    @Transactional
    void createProjectCostRecord() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ProjectCostRecord
        ProjectCostRecordDTO projectCostRecordDTO = projectCostRecordMapper.toDto(projectCostRecord);
        var returnedProjectCostRecordDTO = om.readValue(
            restProjectCostRecordMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectCostRecordDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ProjectCostRecordDTO.class
        );

        // Validate the ProjectCostRecord in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedProjectCostRecord = projectCostRecordMapper.toEntity(returnedProjectCostRecordDTO);
        assertProjectCostRecordUpdatableFieldsEquals(returnedProjectCostRecord, getPersistedProjectCostRecord(returnedProjectCostRecord));

        insertedProjectCostRecord = returnedProjectCostRecord;
    }

    @Test
    @Transactional
    void createProjectCostRecordWithExistingId() throws Exception {
        // Create the ProjectCostRecord with an existing ID
        projectCostRecord.setId(1L);
        ProjectCostRecordDTO projectCostRecordDTO = projectCostRecordMapper.toDto(projectCostRecord);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restProjectCostRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectCostRecordDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ProjectCostRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCostCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectCostRecord.setCostCode(null);

        // Create the ProjectCostRecord, which fails.
        ProjectCostRecordDTO projectCostRecordDTO = projectCostRecordMapper.toDto(projectCostRecord);

        restProjectCostRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectCostRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCostTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectCostRecord.setCostType(null);

        // Create the ProjectCostRecord, which fails.
        ProjectCostRecordDTO projectCostRecordDTO = projectCostRecordMapper.toDto(projectCostRecord);

        restProjectCostRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectCostRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkIncurredAtIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectCostRecord.setIncurredAt(null);

        // Create the ProjectCostRecord, which fails.
        ProjectCostRecordDTO projectCostRecordDTO = projectCostRecordMapper.toDto(projectCostRecord);

        restProjectCostRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectCostRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkAmountIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectCostRecord.setAmount(null);

        // Create the ProjectCostRecord, which fails.
        ProjectCostRecordDTO projectCostRecordDTO = projectCostRecordMapper.toDto(projectCostRecord);

        restProjectCostRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectCostRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectCostRecord.setStatus(null);

        // Create the ProjectCostRecord, which fails.
        ProjectCostRecordDTO projectCostRecordDTO = projectCostRecordMapper.toDto(projectCostRecord);

        restProjectCostRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectCostRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkRecordedAtIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        projectCostRecord.setRecordedAt(null);

        // Create the ProjectCostRecord, which fails.
        ProjectCostRecordDTO projectCostRecordDTO = projectCostRecordMapper.toDto(projectCostRecord);

        restProjectCostRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectCostRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllProjectCostRecords() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList
        restProjectCostRecordMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(projectCostRecord.getId().intValue())))
            .andExpect(jsonPath("$.[*].costCode").value(hasItem(DEFAULT_COST_CODE)))
            .andExpect(jsonPath("$.[*].costType").value(hasItem(DEFAULT_COST_TYPE.toString())))
            .andExpect(jsonPath("$.[*].incurredAt").value(hasItem(DEFAULT_INCURRED_AT.toString())))
            .andExpect(jsonPath("$.[*].amount").value(hasItem(sameNumber(DEFAULT_AMOUNT))))
            .andExpect(jsonPath("$.[*].taxAmount").value(hasItem(sameNumber(DEFAULT_TAX_AMOUNT))))
            .andExpect(jsonPath("$.[*].invoiceNumber").value(hasItem(DEFAULT_INVOICE_NUMBER)))
            .andExpect(jsonPath("$.[*].vendorName").value(hasItem(DEFAULT_VENDOR_NAME)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].recordedAt").value(hasItem(sameInstant(DEFAULT_RECORDED_AT))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProjectCostRecordsWithEagerRelationshipsIsEnabled() throws Exception {
        when(projectCostRecordServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProjectCostRecordMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(projectCostRecordServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProjectCostRecordsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(projectCostRecordServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProjectCostRecordMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(projectCostRecordRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getProjectCostRecord() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get the projectCostRecord
        restProjectCostRecordMockMvc
            .perform(get(ENTITY_API_URL_ID, projectCostRecord.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(projectCostRecord.getId().intValue()))
            .andExpect(jsonPath("$.costCode").value(DEFAULT_COST_CODE))
            .andExpect(jsonPath("$.costType").value(DEFAULT_COST_TYPE.toString()))
            .andExpect(jsonPath("$.incurredAt").value(DEFAULT_INCURRED_AT.toString()))
            .andExpect(jsonPath("$.amount").value(sameNumber(DEFAULT_AMOUNT)))
            .andExpect(jsonPath("$.taxAmount").value(sameNumber(DEFAULT_TAX_AMOUNT)))
            .andExpect(jsonPath("$.invoiceNumber").value(DEFAULT_INVOICE_NUMBER))
            .andExpect(jsonPath("$.vendorName").value(DEFAULT_VENDOR_NAME))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.recordedAt").value(sameInstant(DEFAULT_RECORDED_AT)))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getProjectCostRecordsByIdFiltering() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        Long id = projectCostRecord.getId();

        defaultProjectCostRecordFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultProjectCostRecordFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultProjectCostRecordFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByCostCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where costCode equals to
        defaultProjectCostRecordFiltering("costCode.equals=" + DEFAULT_COST_CODE, "costCode.equals=" + UPDATED_COST_CODE);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByCostCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where costCode in
        defaultProjectCostRecordFiltering("costCode.in=" + DEFAULT_COST_CODE + "," + UPDATED_COST_CODE, "costCode.in=" + UPDATED_COST_CODE);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByCostCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where costCode is not null
        defaultProjectCostRecordFiltering("costCode.specified=true", "costCode.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByCostCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where costCode contains
        defaultProjectCostRecordFiltering("costCode.contains=" + DEFAULT_COST_CODE, "costCode.contains=" + UPDATED_COST_CODE);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByCostCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where costCode does not contain
        defaultProjectCostRecordFiltering("costCode.doesNotContain=" + UPDATED_COST_CODE, "costCode.doesNotContain=" + DEFAULT_COST_CODE);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByCostTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where costType equals to
        defaultProjectCostRecordFiltering("costType.equals=" + DEFAULT_COST_TYPE, "costType.equals=" + UPDATED_COST_TYPE);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByCostTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where costType in
        defaultProjectCostRecordFiltering("costType.in=" + DEFAULT_COST_TYPE + "," + UPDATED_COST_TYPE, "costType.in=" + UPDATED_COST_TYPE);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByCostTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where costType is not null
        defaultProjectCostRecordFiltering("costType.specified=true", "costType.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByIncurredAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where incurredAt equals to
        defaultProjectCostRecordFiltering("incurredAt.equals=" + DEFAULT_INCURRED_AT, "incurredAt.equals=" + UPDATED_INCURRED_AT);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByIncurredAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where incurredAt in
        defaultProjectCostRecordFiltering(
            "incurredAt.in=" + DEFAULT_INCURRED_AT + "," + UPDATED_INCURRED_AT,
            "incurredAt.in=" + UPDATED_INCURRED_AT
        );
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByIncurredAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where incurredAt is not null
        defaultProjectCostRecordFiltering("incurredAt.specified=true", "incurredAt.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByIncurredAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where incurredAt is greater than or equal to
        defaultProjectCostRecordFiltering(
            "incurredAt.greaterThanOrEqual=" + DEFAULT_INCURRED_AT,
            "incurredAt.greaterThanOrEqual=" + UPDATED_INCURRED_AT
        );
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByIncurredAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where incurredAt is less than or equal to
        defaultProjectCostRecordFiltering(
            "incurredAt.lessThanOrEqual=" + DEFAULT_INCURRED_AT,
            "incurredAt.lessThanOrEqual=" + SMALLER_INCURRED_AT
        );
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByIncurredAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where incurredAt is less than
        defaultProjectCostRecordFiltering("incurredAt.lessThan=" + UPDATED_INCURRED_AT, "incurredAt.lessThan=" + DEFAULT_INCURRED_AT);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByIncurredAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where incurredAt is greater than
        defaultProjectCostRecordFiltering("incurredAt.greaterThan=" + SMALLER_INCURRED_AT, "incurredAt.greaterThan=" + DEFAULT_INCURRED_AT);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByAmountIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where amount equals to
        defaultProjectCostRecordFiltering("amount.equals=" + DEFAULT_AMOUNT, "amount.equals=" + UPDATED_AMOUNT);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByAmountIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where amount in
        defaultProjectCostRecordFiltering("amount.in=" + DEFAULT_AMOUNT + "," + UPDATED_AMOUNT, "amount.in=" + UPDATED_AMOUNT);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByAmountIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where amount is not null
        defaultProjectCostRecordFiltering("amount.specified=true", "amount.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByAmountIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where amount is greater than or equal to
        defaultProjectCostRecordFiltering("amount.greaterThanOrEqual=" + DEFAULT_AMOUNT, "amount.greaterThanOrEqual=" + UPDATED_AMOUNT);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByAmountIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where amount is less than or equal to
        defaultProjectCostRecordFiltering("amount.lessThanOrEqual=" + DEFAULT_AMOUNT, "amount.lessThanOrEqual=" + SMALLER_AMOUNT);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByAmountIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where amount is less than
        defaultProjectCostRecordFiltering("amount.lessThan=" + UPDATED_AMOUNT, "amount.lessThan=" + DEFAULT_AMOUNT);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByAmountIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where amount is greater than
        defaultProjectCostRecordFiltering("amount.greaterThan=" + SMALLER_AMOUNT, "amount.greaterThan=" + DEFAULT_AMOUNT);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByTaxAmountIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where taxAmount equals to
        defaultProjectCostRecordFiltering("taxAmount.equals=" + DEFAULT_TAX_AMOUNT, "taxAmount.equals=" + UPDATED_TAX_AMOUNT);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByTaxAmountIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where taxAmount in
        defaultProjectCostRecordFiltering(
            "taxAmount.in=" + DEFAULT_TAX_AMOUNT + "," + UPDATED_TAX_AMOUNT,
            "taxAmount.in=" + UPDATED_TAX_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByTaxAmountIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where taxAmount is not null
        defaultProjectCostRecordFiltering("taxAmount.specified=true", "taxAmount.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByTaxAmountIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where taxAmount is greater than or equal to
        defaultProjectCostRecordFiltering(
            "taxAmount.greaterThanOrEqual=" + DEFAULT_TAX_AMOUNT,
            "taxAmount.greaterThanOrEqual=" + UPDATED_TAX_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByTaxAmountIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where taxAmount is less than or equal to
        defaultProjectCostRecordFiltering(
            "taxAmount.lessThanOrEqual=" + DEFAULT_TAX_AMOUNT,
            "taxAmount.lessThanOrEqual=" + SMALLER_TAX_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByTaxAmountIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where taxAmount is less than
        defaultProjectCostRecordFiltering("taxAmount.lessThan=" + UPDATED_TAX_AMOUNT, "taxAmount.lessThan=" + DEFAULT_TAX_AMOUNT);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByTaxAmountIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where taxAmount is greater than
        defaultProjectCostRecordFiltering("taxAmount.greaterThan=" + SMALLER_TAX_AMOUNT, "taxAmount.greaterThan=" + DEFAULT_TAX_AMOUNT);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByInvoiceNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where invoiceNumber equals to
        defaultProjectCostRecordFiltering(
            "invoiceNumber.equals=" + DEFAULT_INVOICE_NUMBER,
            "invoiceNumber.equals=" + UPDATED_INVOICE_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByInvoiceNumberIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where invoiceNumber in
        defaultProjectCostRecordFiltering(
            "invoiceNumber.in=" + DEFAULT_INVOICE_NUMBER + "," + UPDATED_INVOICE_NUMBER,
            "invoiceNumber.in=" + UPDATED_INVOICE_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByInvoiceNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where invoiceNumber is not null
        defaultProjectCostRecordFiltering("invoiceNumber.specified=true", "invoiceNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByInvoiceNumberContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where invoiceNumber contains
        defaultProjectCostRecordFiltering(
            "invoiceNumber.contains=" + DEFAULT_INVOICE_NUMBER,
            "invoiceNumber.contains=" + UPDATED_INVOICE_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByInvoiceNumberNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where invoiceNumber does not contain
        defaultProjectCostRecordFiltering(
            "invoiceNumber.doesNotContain=" + UPDATED_INVOICE_NUMBER,
            "invoiceNumber.doesNotContain=" + DEFAULT_INVOICE_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByVendorNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where vendorName equals to
        defaultProjectCostRecordFiltering("vendorName.equals=" + DEFAULT_VENDOR_NAME, "vendorName.equals=" + UPDATED_VENDOR_NAME);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByVendorNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where vendorName in
        defaultProjectCostRecordFiltering(
            "vendorName.in=" + DEFAULT_VENDOR_NAME + "," + UPDATED_VENDOR_NAME,
            "vendorName.in=" + UPDATED_VENDOR_NAME
        );
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByVendorNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where vendorName is not null
        defaultProjectCostRecordFiltering("vendorName.specified=true", "vendorName.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByVendorNameContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where vendorName contains
        defaultProjectCostRecordFiltering("vendorName.contains=" + DEFAULT_VENDOR_NAME, "vendorName.contains=" + UPDATED_VENDOR_NAME);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByVendorNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where vendorName does not contain
        defaultProjectCostRecordFiltering(
            "vendorName.doesNotContain=" + UPDATED_VENDOR_NAME,
            "vendorName.doesNotContain=" + DEFAULT_VENDOR_NAME
        );
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where description equals to
        defaultProjectCostRecordFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where description in
        defaultProjectCostRecordFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where description is not null
        defaultProjectCostRecordFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where description contains
        defaultProjectCostRecordFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where description does not contain
        defaultProjectCostRecordFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where status equals to
        defaultProjectCostRecordFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where status in
        defaultProjectCostRecordFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where status is not null
        defaultProjectCostRecordFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByRecordedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where recordedAt equals to
        defaultProjectCostRecordFiltering("recordedAt.equals=" + DEFAULT_RECORDED_AT, "recordedAt.equals=" + UPDATED_RECORDED_AT);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByRecordedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where recordedAt in
        defaultProjectCostRecordFiltering(
            "recordedAt.in=" + DEFAULT_RECORDED_AT + "," + UPDATED_RECORDED_AT,
            "recordedAt.in=" + UPDATED_RECORDED_AT
        );
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByRecordedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where recordedAt is not null
        defaultProjectCostRecordFiltering("recordedAt.specified=true", "recordedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByRecordedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where recordedAt is greater than or equal to
        defaultProjectCostRecordFiltering(
            "recordedAt.greaterThanOrEqual=" + DEFAULT_RECORDED_AT,
            "recordedAt.greaterThanOrEqual=" + UPDATED_RECORDED_AT
        );
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByRecordedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where recordedAt is less than or equal to
        defaultProjectCostRecordFiltering(
            "recordedAt.lessThanOrEqual=" + DEFAULT_RECORDED_AT,
            "recordedAt.lessThanOrEqual=" + SMALLER_RECORDED_AT
        );
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByRecordedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where recordedAt is less than
        defaultProjectCostRecordFiltering("recordedAt.lessThan=" + UPDATED_RECORDED_AT, "recordedAt.lessThan=" + DEFAULT_RECORDED_AT);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByRecordedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where recordedAt is greater than
        defaultProjectCostRecordFiltering("recordedAt.greaterThan=" + SMALLER_RECORDED_AT, "recordedAt.greaterThan=" + DEFAULT_RECORDED_AT);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where createdBy equals to
        defaultProjectCostRecordFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where createdBy in
        defaultProjectCostRecordFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where createdBy is not null
        defaultProjectCostRecordFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where createdBy contains
        defaultProjectCostRecordFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where createdBy does not contain
        defaultProjectCostRecordFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where createdDate equals to
        defaultProjectCostRecordFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where createdDate in
        defaultProjectCostRecordFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where createdDate is not null
        defaultProjectCostRecordFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where lastModifiedBy equals to
        defaultProjectCostRecordFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where lastModifiedBy in
        defaultProjectCostRecordFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where lastModifiedBy is not null
        defaultProjectCostRecordFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where lastModifiedBy contains
        defaultProjectCostRecordFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where lastModifiedBy does not contain
        defaultProjectCostRecordFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where lastModifiedDate equals to
        defaultProjectCostRecordFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where lastModifiedDate in
        defaultProjectCostRecordFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        // Get all the projectCostRecordList where lastModifiedDate is not null
        defaultProjectCostRecordFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByProjectIsEqualToSomething() throws Exception {
        Project project;
        if (TestUtil.findAll(em, Project.class).isEmpty()) {
            projectCostRecordRepository.saveAndFlush(projectCostRecord);
            project = ProjectResourceIT.createEntity(em);
        } else {
            project = TestUtil.findAll(em, Project.class).getFirst();
        }
        em.persist(project);
        em.flush();
        projectCostRecord.setProject(project);
        projectCostRecordRepository.saveAndFlush(projectCostRecord);
        Long projectId = project.getId();
        // Get all the projectCostRecordList where project equals to projectId
        defaultProjectCostRecordShouldBeFound("projectId.equals=" + projectId);

        // Get all the projectCostRecordList where project equals to (projectId + 1)
        defaultProjectCostRecordShouldNotBeFound("projectId.equals=" + (projectId + 1));
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByProjectTaskIsEqualToSomething() throws Exception {
        ProjectTask projectTask;
        if (TestUtil.findAll(em, ProjectTask.class).isEmpty()) {
            projectCostRecordRepository.saveAndFlush(projectCostRecord);
            projectTask = ProjectTaskResourceIT.createEntity(em);
        } else {
            projectTask = TestUtil.findAll(em, ProjectTask.class).getFirst();
        }
        em.persist(projectTask);
        em.flush();
        projectCostRecord.setProjectTask(projectTask);
        projectCostRecordRepository.saveAndFlush(projectCostRecord);
        Long projectTaskId = projectTask.getId();
        // Get all the projectCostRecordList where projectTask equals to projectTaskId
        defaultProjectCostRecordShouldBeFound("projectTaskId.equals=" + projectTaskId);

        // Get all the projectCostRecordList where projectTask equals to (projectTaskId + 1)
        defaultProjectCostRecordShouldNotBeFound("projectTaskId.equals=" + (projectTaskId + 1));
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByResourceAllocationIsEqualToSomething() throws Exception {
        ProjectResourceAllocation resourceAllocation;
        if (TestUtil.findAll(em, ProjectResourceAllocation.class).isEmpty()) {
            projectCostRecordRepository.saveAndFlush(projectCostRecord);
            resourceAllocation = ProjectResourceAllocationResourceIT.createEntity(em);
        } else {
            resourceAllocation = TestUtil.findAll(em, ProjectResourceAllocation.class).getFirst();
        }
        em.persist(resourceAllocation);
        em.flush();
        projectCostRecord.setResourceAllocation(resourceAllocation);
        projectCostRecordRepository.saveAndFlush(projectCostRecord);
        Long resourceAllocationId = resourceAllocation.getId();
        // Get all the projectCostRecordList where resourceAllocation equals to resourceAllocationId
        defaultProjectCostRecordShouldBeFound("resourceAllocationId.equals=" + resourceAllocationId);

        // Get all the projectCostRecordList where resourceAllocation equals to (resourceAllocationId + 1)
        defaultProjectCostRecordShouldNotBeFound("resourceAllocationId.equals=" + (resourceAllocationId + 1));
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByCurrencyIsEqualToSomething() throws Exception {
        Currency currency;
        if (TestUtil.findAll(em, Currency.class).isEmpty()) {
            projectCostRecordRepository.saveAndFlush(projectCostRecord);
            currency = CurrencyResourceIT.createEntity();
        } else {
            currency = TestUtil.findAll(em, Currency.class).getFirst();
        }
        em.persist(currency);
        em.flush();
        projectCostRecord.setCurrency(currency);
        projectCostRecordRepository.saveAndFlush(projectCostRecord);
        Long currencyId = currency.getId();
        // Get all the projectCostRecordList where currency equals to currencyId
        defaultProjectCostRecordShouldBeFound("currencyId.equals=" + currencyId);

        // Get all the projectCostRecordList where currency equals to (currencyId + 1)
        defaultProjectCostRecordShouldNotBeFound("currencyId.equals=" + (currencyId + 1));
    }

    @Test
    @Transactional
    void getAllProjectCostRecordsByApprovedByIsEqualToSomething() throws Exception {
        OrganizationMember approvedBy;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            projectCostRecordRepository.saveAndFlush(projectCostRecord);
            approvedBy = OrganizationMemberResourceIT.createEntity();
        } else {
            approvedBy = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(approvedBy);
        em.flush();
        projectCostRecord.setApprovedBy(approvedBy);
        projectCostRecordRepository.saveAndFlush(projectCostRecord);
        Long approvedById = approvedBy.getId();
        // Get all the projectCostRecordList where approvedBy equals to approvedById
        defaultProjectCostRecordShouldBeFound("approvedById.equals=" + approvedById);

        // Get all the projectCostRecordList where approvedBy equals to (approvedById + 1)
        defaultProjectCostRecordShouldNotBeFound("approvedById.equals=" + (approvedById + 1));
    }

    private void defaultProjectCostRecordFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultProjectCostRecordShouldBeFound(shouldBeFound);
        defaultProjectCostRecordShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultProjectCostRecordShouldBeFound(String filter) throws Exception {
        restProjectCostRecordMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(projectCostRecord.getId().intValue())))
            .andExpect(jsonPath("$.[*].costCode").value(hasItem(DEFAULT_COST_CODE)))
            .andExpect(jsonPath("$.[*].costType").value(hasItem(DEFAULT_COST_TYPE.toString())))
            .andExpect(jsonPath("$.[*].incurredAt").value(hasItem(DEFAULT_INCURRED_AT.toString())))
            .andExpect(jsonPath("$.[*].amount").value(hasItem(sameNumber(DEFAULT_AMOUNT))))
            .andExpect(jsonPath("$.[*].taxAmount").value(hasItem(sameNumber(DEFAULT_TAX_AMOUNT))))
            .andExpect(jsonPath("$.[*].invoiceNumber").value(hasItem(DEFAULT_INVOICE_NUMBER)))
            .andExpect(jsonPath("$.[*].vendorName").value(hasItem(DEFAULT_VENDOR_NAME)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].recordedAt").value(hasItem(sameInstant(DEFAULT_RECORDED_AT))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restProjectCostRecordMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultProjectCostRecordShouldNotBeFound(String filter) throws Exception {
        restProjectCostRecordMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restProjectCostRecordMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingProjectCostRecord() throws Exception {
        // Get the projectCostRecord
        restProjectCostRecordMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingProjectCostRecord() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the projectCostRecord
        ProjectCostRecord updatedProjectCostRecord = projectCostRecordRepository.findById(projectCostRecord.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedProjectCostRecord are not directly saved in db
        em.detach(updatedProjectCostRecord);
        updatedProjectCostRecord
            .costCode(UPDATED_COST_CODE)
            .costType(UPDATED_COST_TYPE)
            .incurredAt(UPDATED_INCURRED_AT)
            .amount(UPDATED_AMOUNT)
            .taxAmount(UPDATED_TAX_AMOUNT)
            .invoiceNumber(UPDATED_INVOICE_NUMBER)
            .vendorName(UPDATED_VENDOR_NAME)
            .description(UPDATED_DESCRIPTION)
            .status(UPDATED_STATUS)
            .recordedAt(UPDATED_RECORDED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        ProjectCostRecordDTO projectCostRecordDTO = projectCostRecordMapper.toDto(updatedProjectCostRecord);

        restProjectCostRecordMockMvc
            .perform(
                put(ENTITY_API_URL_ID, projectCostRecordDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(projectCostRecordDTO))
            )
            .andExpect(status().isOk());

        // Validate the ProjectCostRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedProjectCostRecordToMatchAllProperties(updatedProjectCostRecord);
    }

    @Test
    @Transactional
    void putNonExistingProjectCostRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectCostRecord.setId(longCount.incrementAndGet());

        // Create the ProjectCostRecord
        ProjectCostRecordDTO projectCostRecordDTO = projectCostRecordMapper.toDto(projectCostRecord);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProjectCostRecordMockMvc
            .perform(
                put(ENTITY_API_URL_ID, projectCostRecordDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(projectCostRecordDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectCostRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchProjectCostRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectCostRecord.setId(longCount.incrementAndGet());

        // Create the ProjectCostRecord
        ProjectCostRecordDTO projectCostRecordDTO = projectCostRecordMapper.toDto(projectCostRecord);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectCostRecordMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(projectCostRecordDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectCostRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamProjectCostRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectCostRecord.setId(longCount.incrementAndGet());

        // Create the ProjectCostRecord
        ProjectCostRecordDTO projectCostRecordDTO = projectCostRecordMapper.toDto(projectCostRecord);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectCostRecordMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(projectCostRecordDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProjectCostRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateProjectCostRecordWithPatch() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the projectCostRecord using partial update
        ProjectCostRecord partialUpdatedProjectCostRecord = new ProjectCostRecord();
        partialUpdatedProjectCostRecord.setId(projectCostRecord.getId());

        partialUpdatedProjectCostRecord
            .costCode(UPDATED_COST_CODE)
            .costType(UPDATED_COST_TYPE)
            .amount(UPDATED_AMOUNT)
            .taxAmount(UPDATED_TAX_AMOUNT)
            .description(UPDATED_DESCRIPTION)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restProjectCostRecordMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProjectCostRecord.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProjectCostRecord))
            )
            .andExpect(status().isOk());

        // Validate the ProjectCostRecord in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProjectCostRecordUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedProjectCostRecord, projectCostRecord),
            getPersistedProjectCostRecord(projectCostRecord)
        );
    }

    @Test
    @Transactional
    void fullUpdateProjectCostRecordWithPatch() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the projectCostRecord using partial update
        ProjectCostRecord partialUpdatedProjectCostRecord = new ProjectCostRecord();
        partialUpdatedProjectCostRecord.setId(projectCostRecord.getId());

        partialUpdatedProjectCostRecord
            .costCode(UPDATED_COST_CODE)
            .costType(UPDATED_COST_TYPE)
            .incurredAt(UPDATED_INCURRED_AT)
            .amount(UPDATED_AMOUNT)
            .taxAmount(UPDATED_TAX_AMOUNT)
            .invoiceNumber(UPDATED_INVOICE_NUMBER)
            .vendorName(UPDATED_VENDOR_NAME)
            .description(UPDATED_DESCRIPTION)
            .status(UPDATED_STATUS)
            .recordedAt(UPDATED_RECORDED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restProjectCostRecordMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProjectCostRecord.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProjectCostRecord))
            )
            .andExpect(status().isOk());

        // Validate the ProjectCostRecord in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProjectCostRecordUpdatableFieldsEquals(
            partialUpdatedProjectCostRecord,
            getPersistedProjectCostRecord(partialUpdatedProjectCostRecord)
        );
    }

    @Test
    @Transactional
    void patchNonExistingProjectCostRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectCostRecord.setId(longCount.incrementAndGet());

        // Create the ProjectCostRecord
        ProjectCostRecordDTO projectCostRecordDTO = projectCostRecordMapper.toDto(projectCostRecord);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProjectCostRecordMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, projectCostRecordDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(projectCostRecordDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectCostRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchProjectCostRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectCostRecord.setId(longCount.incrementAndGet());

        // Create the ProjectCostRecord
        ProjectCostRecordDTO projectCostRecordDTO = projectCostRecordMapper.toDto(projectCostRecord);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectCostRecordMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(projectCostRecordDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProjectCostRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamProjectCostRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        projectCostRecord.setId(longCount.incrementAndGet());

        // Create the ProjectCostRecord
        ProjectCostRecordDTO projectCostRecordDTO = projectCostRecordMapper.toDto(projectCostRecord);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProjectCostRecordMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(projectCostRecordDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProjectCostRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteProjectCostRecord() throws Exception {
        // Initialize the database
        insertedProjectCostRecord = projectCostRecordRepository.saveAndFlush(projectCostRecord);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the projectCostRecord
        restProjectCostRecordMockMvc
            .perform(delete(ENTITY_API_URL_ID, projectCostRecord.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return projectCostRecordRepository.count();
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

    protected ProjectCostRecord getPersistedProjectCostRecord(ProjectCostRecord projectCostRecord) {
        return projectCostRecordRepository.findById(projectCostRecord.getId()).orElseThrow();
    }

    protected void assertPersistedProjectCostRecordToMatchAllProperties(ProjectCostRecord expectedProjectCostRecord) {
        assertProjectCostRecordAllPropertiesEquals(expectedProjectCostRecord, getPersistedProjectCostRecord(expectedProjectCostRecord));
    }

    protected void assertPersistedProjectCostRecordToMatchUpdatableProperties(ProjectCostRecord expectedProjectCostRecord) {
        assertProjectCostRecordAllUpdatablePropertiesEquals(
            expectedProjectCostRecord,
            getPersistedProjectCostRecord(expectedProjectCostRecord)
        );
    }
}
