package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.WorkPermitRiskAnalysisAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.WorkPermit;
import com.ocmms.cmms.domain.WorkPermitRiskAnalysis;
import com.ocmms.cmms.domain.enumeration.RiskLevel;
import com.ocmms.cmms.domain.enumeration.RiskLevel;
import com.ocmms.cmms.domain.enumeration.RiskLikelihood;
import com.ocmms.cmms.domain.enumeration.RiskSeverity;
import com.ocmms.cmms.repository.WorkPermitRiskAnalysisRepository;
import com.ocmms.cmms.service.WorkPermitRiskAnalysisService;
import com.ocmms.cmms.service.dto.WorkPermitRiskAnalysisDTO;
import com.ocmms.cmms.service.mapper.WorkPermitRiskAnalysisMapper;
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
 * Integration tests for the {@link WorkPermitRiskAnalysisResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class WorkPermitRiskAnalysisResourceIT {

    private static final Integer DEFAULT_RISK_NUMBER = 1;
    private static final Integer UPDATED_RISK_NUMBER = 2;
    private static final Integer SMALLER_RISK_NUMBER = 1 - 1;

    private static final String DEFAULT_HAZARD = "AAAAAAAAAA";
    private static final String UPDATED_HAZARD = "BBBBBBBBBB";

    private static final String DEFAULT_POTENTIAL_CONSEQUENCE = "AAAAAAAAAA";
    private static final String UPDATED_POTENTIAL_CONSEQUENCE = "BBBBBBBBBB";

    private static final RiskLikelihood DEFAULT_LIKELIHOOD = RiskLikelihood.RARE;
    private static final RiskLikelihood UPDATED_LIKELIHOOD = RiskLikelihood.UNLIKELY;

    private static final RiskSeverity DEFAULT_SEVERITY = RiskSeverity.NEGLIGIBLE;
    private static final RiskSeverity UPDATED_SEVERITY = RiskSeverity.MINOR;

    private static final RiskLevel DEFAULT_INITIAL_RISK_LEVEL = RiskLevel.LOW;
    private static final RiskLevel UPDATED_INITIAL_RISK_LEVEL = RiskLevel.MEDIUM;

    private static final String DEFAULT_CONTROL_MEASURES = "AAAAAAAAAA";
    private static final String UPDATED_CONTROL_MEASURES = "BBBBBBBBBB";

    private static final RiskLevel DEFAULT_RESIDUAL_RISK_LEVEL = RiskLevel.LOW;
    private static final RiskLevel UPDATED_RESIDUAL_RISK_LEVEL = RiskLevel.MEDIUM;

    private static final String DEFAULT_RESPONSIBLE_PERSON = "AAAAAAAAAA";
    private static final String UPDATED_RESPONSIBLE_PERSON = "BBBBBBBBBB";

    private static final Boolean DEFAULT_CONTROL_VERIFIED = false;
    private static final Boolean UPDATED_CONTROL_VERIFIED = true;

    private static final ZonedDateTime DEFAULT_REVIEWED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_REVIEWED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_REVIEWED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/work-permit-risk-analyses";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private WorkPermitRiskAnalysisRepository workPermitRiskAnalysisRepository;

    @Mock
    private WorkPermitRiskAnalysisRepository workPermitRiskAnalysisRepositoryMock;

    @Autowired
    private WorkPermitRiskAnalysisMapper workPermitRiskAnalysisMapper;

    @Mock
    private WorkPermitRiskAnalysisService workPermitRiskAnalysisServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restWorkPermitRiskAnalysisMockMvc;

    private WorkPermitRiskAnalysis workPermitRiskAnalysis;

    private WorkPermitRiskAnalysis insertedWorkPermitRiskAnalysis;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static WorkPermitRiskAnalysis createEntity(EntityManager em) {
        WorkPermitRiskAnalysis workPermitRiskAnalysis = new WorkPermitRiskAnalysis()
            .riskNumber(DEFAULT_RISK_NUMBER)
            .hazard(DEFAULT_HAZARD)
            .potentialConsequence(DEFAULT_POTENTIAL_CONSEQUENCE)
            .likelihood(DEFAULT_LIKELIHOOD)
            .severity(DEFAULT_SEVERITY)
            .initialRiskLevel(DEFAULT_INITIAL_RISK_LEVEL)
            .controlMeasures(DEFAULT_CONTROL_MEASURES)
            .residualRiskLevel(DEFAULT_RESIDUAL_RISK_LEVEL)
            .responsiblePerson(DEFAULT_RESPONSIBLE_PERSON)
            .controlVerified(DEFAULT_CONTROL_VERIFIED)
            .reviewedAt(DEFAULT_REVIEWED_AT)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
        // Add required entity
        WorkPermit workPermit;
        if (TestUtil.findAll(em, WorkPermit.class).isEmpty()) {
            workPermit = WorkPermitResourceIT.createEntity(em);
            em.persist(workPermit);
            em.flush();
        } else {
            workPermit = TestUtil.findAll(em, WorkPermit.class).getFirst();
        }
        workPermitRiskAnalysis.setWorkPermit(workPermit);
        return workPermitRiskAnalysis;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static WorkPermitRiskAnalysis createUpdatedEntity(EntityManager em) {
        WorkPermitRiskAnalysis updatedWorkPermitRiskAnalysis = new WorkPermitRiskAnalysis()
            .riskNumber(UPDATED_RISK_NUMBER)
            .hazard(UPDATED_HAZARD)
            .potentialConsequence(UPDATED_POTENTIAL_CONSEQUENCE)
            .likelihood(UPDATED_LIKELIHOOD)
            .severity(UPDATED_SEVERITY)
            .initialRiskLevel(UPDATED_INITIAL_RISK_LEVEL)
            .controlMeasures(UPDATED_CONTROL_MEASURES)
            .residualRiskLevel(UPDATED_RESIDUAL_RISK_LEVEL)
            .responsiblePerson(UPDATED_RESPONSIBLE_PERSON)
            .controlVerified(UPDATED_CONTROL_VERIFIED)
            .reviewedAt(UPDATED_REVIEWED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        // Add required entity
        WorkPermit workPermit;
        if (TestUtil.findAll(em, WorkPermit.class).isEmpty()) {
            workPermit = WorkPermitResourceIT.createUpdatedEntity(em);
            em.persist(workPermit);
            em.flush();
        } else {
            workPermit = TestUtil.findAll(em, WorkPermit.class).getFirst();
        }
        updatedWorkPermitRiskAnalysis.setWorkPermit(workPermit);
        return updatedWorkPermitRiskAnalysis;
    }

    @BeforeEach
    void initTest() {
        workPermitRiskAnalysis = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedWorkPermitRiskAnalysis != null) {
            workPermitRiskAnalysisRepository.delete(insertedWorkPermitRiskAnalysis);
            insertedWorkPermitRiskAnalysis = null;
        }
    }

    @Test
    @Transactional
    void createWorkPermitRiskAnalysis() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the WorkPermitRiskAnalysis
        WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO = workPermitRiskAnalysisMapper.toDto(workPermitRiskAnalysis);
        var returnedWorkPermitRiskAnalysisDTO = om.readValue(
            restWorkPermitRiskAnalysisMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitRiskAnalysisDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            WorkPermitRiskAnalysisDTO.class
        );

        // Validate the WorkPermitRiskAnalysis in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedWorkPermitRiskAnalysis = workPermitRiskAnalysisMapper.toEntity(returnedWorkPermitRiskAnalysisDTO);
        assertWorkPermitRiskAnalysisUpdatableFieldsEquals(
            returnedWorkPermitRiskAnalysis,
            getPersistedWorkPermitRiskAnalysis(returnedWorkPermitRiskAnalysis)
        );

        insertedWorkPermitRiskAnalysis = returnedWorkPermitRiskAnalysis;
    }

    @Test
    @Transactional
    void createWorkPermitRiskAnalysisWithExistingId() throws Exception {
        // Create the WorkPermitRiskAnalysis with an existing ID
        workPermitRiskAnalysis.setId(1L);
        WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO = workPermitRiskAnalysisMapper.toDto(workPermitRiskAnalysis);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restWorkPermitRiskAnalysisMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitRiskAnalysisDTO)))
            .andExpect(status().isBadRequest());

        // Validate the WorkPermitRiskAnalysis in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkRiskNumberIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workPermitRiskAnalysis.setRiskNumber(null);

        // Create the WorkPermitRiskAnalysis, which fails.
        WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO = workPermitRiskAnalysisMapper.toDto(workPermitRiskAnalysis);

        restWorkPermitRiskAnalysisMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitRiskAnalysisDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkHazardIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workPermitRiskAnalysis.setHazard(null);

        // Create the WorkPermitRiskAnalysis, which fails.
        WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO = workPermitRiskAnalysisMapper.toDto(workPermitRiskAnalysis);

        restWorkPermitRiskAnalysisMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitRiskAnalysisDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPotentialConsequenceIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workPermitRiskAnalysis.setPotentialConsequence(null);

        // Create the WorkPermitRiskAnalysis, which fails.
        WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO = workPermitRiskAnalysisMapper.toDto(workPermitRiskAnalysis);

        restWorkPermitRiskAnalysisMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitRiskAnalysisDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLikelihoodIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workPermitRiskAnalysis.setLikelihood(null);

        // Create the WorkPermitRiskAnalysis, which fails.
        WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO = workPermitRiskAnalysisMapper.toDto(workPermitRiskAnalysis);

        restWorkPermitRiskAnalysisMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitRiskAnalysisDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkSeverityIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workPermitRiskAnalysis.setSeverity(null);

        // Create the WorkPermitRiskAnalysis, which fails.
        WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO = workPermitRiskAnalysisMapper.toDto(workPermitRiskAnalysis);

        restWorkPermitRiskAnalysisMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitRiskAnalysisDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkInitialRiskLevelIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workPermitRiskAnalysis.setInitialRiskLevel(null);

        // Create the WorkPermitRiskAnalysis, which fails.
        WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO = workPermitRiskAnalysisMapper.toDto(workPermitRiskAnalysis);

        restWorkPermitRiskAnalysisMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitRiskAnalysisDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkControlMeasuresIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workPermitRiskAnalysis.setControlMeasures(null);

        // Create the WorkPermitRiskAnalysis, which fails.
        WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO = workPermitRiskAnalysisMapper.toDto(workPermitRiskAnalysis);

        restWorkPermitRiskAnalysisMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitRiskAnalysisDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkResidualRiskLevelIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workPermitRiskAnalysis.setResidualRiskLevel(null);

        // Create the WorkPermitRiskAnalysis, which fails.
        WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO = workPermitRiskAnalysisMapper.toDto(workPermitRiskAnalysis);

        restWorkPermitRiskAnalysisMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitRiskAnalysisDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkControlVerifiedIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workPermitRiskAnalysis.setControlVerified(null);

        // Create the WorkPermitRiskAnalysis, which fails.
        WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO = workPermitRiskAnalysisMapper.toDto(workPermitRiskAnalysis);

        restWorkPermitRiskAnalysisMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitRiskAnalysisDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalyses() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList
        restWorkPermitRiskAnalysisMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(workPermitRiskAnalysis.getId().intValue())))
            .andExpect(jsonPath("$.[*].riskNumber").value(hasItem(DEFAULT_RISK_NUMBER)))
            .andExpect(jsonPath("$.[*].hazard").value(hasItem(DEFAULT_HAZARD)))
            .andExpect(jsonPath("$.[*].potentialConsequence").value(hasItem(DEFAULT_POTENTIAL_CONSEQUENCE)))
            .andExpect(jsonPath("$.[*].likelihood").value(hasItem(DEFAULT_LIKELIHOOD.toString())))
            .andExpect(jsonPath("$.[*].severity").value(hasItem(DEFAULT_SEVERITY.toString())))
            .andExpect(jsonPath("$.[*].initialRiskLevel").value(hasItem(DEFAULT_INITIAL_RISK_LEVEL.toString())))
            .andExpect(jsonPath("$.[*].controlMeasures").value(hasItem(DEFAULT_CONTROL_MEASURES)))
            .andExpect(jsonPath("$.[*].residualRiskLevel").value(hasItem(DEFAULT_RESIDUAL_RISK_LEVEL.toString())))
            .andExpect(jsonPath("$.[*].responsiblePerson").value(hasItem(DEFAULT_RESPONSIBLE_PERSON)))
            .andExpect(jsonPath("$.[*].controlVerified").value(hasItem(DEFAULT_CONTROL_VERIFIED)))
            .andExpect(jsonPath("$.[*].reviewedAt").value(hasItem(sameInstant(DEFAULT_REVIEWED_AT))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllWorkPermitRiskAnalysesWithEagerRelationshipsIsEnabled() throws Exception {
        when(workPermitRiskAnalysisServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restWorkPermitRiskAnalysisMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(workPermitRiskAnalysisServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllWorkPermitRiskAnalysesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(workPermitRiskAnalysisServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restWorkPermitRiskAnalysisMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(workPermitRiskAnalysisRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getWorkPermitRiskAnalysis() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get the workPermitRiskAnalysis
        restWorkPermitRiskAnalysisMockMvc
            .perform(get(ENTITY_API_URL_ID, workPermitRiskAnalysis.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(workPermitRiskAnalysis.getId().intValue()))
            .andExpect(jsonPath("$.riskNumber").value(DEFAULT_RISK_NUMBER))
            .andExpect(jsonPath("$.hazard").value(DEFAULT_HAZARD))
            .andExpect(jsonPath("$.potentialConsequence").value(DEFAULT_POTENTIAL_CONSEQUENCE))
            .andExpect(jsonPath("$.likelihood").value(DEFAULT_LIKELIHOOD.toString()))
            .andExpect(jsonPath("$.severity").value(DEFAULT_SEVERITY.toString()))
            .andExpect(jsonPath("$.initialRiskLevel").value(DEFAULT_INITIAL_RISK_LEVEL.toString()))
            .andExpect(jsonPath("$.controlMeasures").value(DEFAULT_CONTROL_MEASURES))
            .andExpect(jsonPath("$.residualRiskLevel").value(DEFAULT_RESIDUAL_RISK_LEVEL.toString()))
            .andExpect(jsonPath("$.responsiblePerson").value(DEFAULT_RESPONSIBLE_PERSON))
            .andExpect(jsonPath("$.controlVerified").value(DEFAULT_CONTROL_VERIFIED))
            .andExpect(jsonPath("$.reviewedAt").value(sameInstant(DEFAULT_REVIEWED_AT)))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getWorkPermitRiskAnalysesByIdFiltering() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        Long id = workPermitRiskAnalysis.getId();

        defaultWorkPermitRiskAnalysisFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultWorkPermitRiskAnalysisFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultWorkPermitRiskAnalysisFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByRiskNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where riskNumber equals to
        defaultWorkPermitRiskAnalysisFiltering("riskNumber.equals=" + DEFAULT_RISK_NUMBER, "riskNumber.equals=" + UPDATED_RISK_NUMBER);
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByRiskNumberIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where riskNumber in
        defaultWorkPermitRiskAnalysisFiltering(
            "riskNumber.in=" + DEFAULT_RISK_NUMBER + "," + UPDATED_RISK_NUMBER,
            "riskNumber.in=" + UPDATED_RISK_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByRiskNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where riskNumber is not null
        defaultWorkPermitRiskAnalysisFiltering("riskNumber.specified=true", "riskNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByRiskNumberIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where riskNumber is greater than or equal to
        defaultWorkPermitRiskAnalysisFiltering(
            "riskNumber.greaterThanOrEqual=" + DEFAULT_RISK_NUMBER,
            "riskNumber.greaterThanOrEqual=" + UPDATED_RISK_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByRiskNumberIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where riskNumber is less than or equal to
        defaultWorkPermitRiskAnalysisFiltering(
            "riskNumber.lessThanOrEqual=" + DEFAULT_RISK_NUMBER,
            "riskNumber.lessThanOrEqual=" + SMALLER_RISK_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByRiskNumberIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where riskNumber is less than
        defaultWorkPermitRiskAnalysisFiltering("riskNumber.lessThan=" + UPDATED_RISK_NUMBER, "riskNumber.lessThan=" + DEFAULT_RISK_NUMBER);
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByRiskNumberIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where riskNumber is greater than
        defaultWorkPermitRiskAnalysisFiltering(
            "riskNumber.greaterThan=" + SMALLER_RISK_NUMBER,
            "riskNumber.greaterThan=" + DEFAULT_RISK_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByHazardIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where hazard equals to
        defaultWorkPermitRiskAnalysisFiltering("hazard.equals=" + DEFAULT_HAZARD, "hazard.equals=" + UPDATED_HAZARD);
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByHazardIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where hazard in
        defaultWorkPermitRiskAnalysisFiltering("hazard.in=" + DEFAULT_HAZARD + "," + UPDATED_HAZARD, "hazard.in=" + UPDATED_HAZARD);
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByHazardIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where hazard is not null
        defaultWorkPermitRiskAnalysisFiltering("hazard.specified=true", "hazard.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByHazardContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where hazard contains
        defaultWorkPermitRiskAnalysisFiltering("hazard.contains=" + DEFAULT_HAZARD, "hazard.contains=" + UPDATED_HAZARD);
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByHazardNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where hazard does not contain
        defaultWorkPermitRiskAnalysisFiltering("hazard.doesNotContain=" + UPDATED_HAZARD, "hazard.doesNotContain=" + DEFAULT_HAZARD);
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByPotentialConsequenceIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where potentialConsequence equals to
        defaultWorkPermitRiskAnalysisFiltering(
            "potentialConsequence.equals=" + DEFAULT_POTENTIAL_CONSEQUENCE,
            "potentialConsequence.equals=" + UPDATED_POTENTIAL_CONSEQUENCE
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByPotentialConsequenceIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where potentialConsequence in
        defaultWorkPermitRiskAnalysisFiltering(
            "potentialConsequence.in=" + DEFAULT_POTENTIAL_CONSEQUENCE + "," + UPDATED_POTENTIAL_CONSEQUENCE,
            "potentialConsequence.in=" + UPDATED_POTENTIAL_CONSEQUENCE
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByPotentialConsequenceIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where potentialConsequence is not null
        defaultWorkPermitRiskAnalysisFiltering("potentialConsequence.specified=true", "potentialConsequence.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByPotentialConsequenceContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where potentialConsequence contains
        defaultWorkPermitRiskAnalysisFiltering(
            "potentialConsequence.contains=" + DEFAULT_POTENTIAL_CONSEQUENCE,
            "potentialConsequence.contains=" + UPDATED_POTENTIAL_CONSEQUENCE
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByPotentialConsequenceNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where potentialConsequence does not contain
        defaultWorkPermitRiskAnalysisFiltering(
            "potentialConsequence.doesNotContain=" + UPDATED_POTENTIAL_CONSEQUENCE,
            "potentialConsequence.doesNotContain=" + DEFAULT_POTENTIAL_CONSEQUENCE
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByLikelihoodIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where likelihood equals to
        defaultWorkPermitRiskAnalysisFiltering("likelihood.equals=" + DEFAULT_LIKELIHOOD, "likelihood.equals=" + UPDATED_LIKELIHOOD);
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByLikelihoodIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where likelihood in
        defaultWorkPermitRiskAnalysisFiltering(
            "likelihood.in=" + DEFAULT_LIKELIHOOD + "," + UPDATED_LIKELIHOOD,
            "likelihood.in=" + UPDATED_LIKELIHOOD
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByLikelihoodIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where likelihood is not null
        defaultWorkPermitRiskAnalysisFiltering("likelihood.specified=true", "likelihood.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesBySeverityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where severity equals to
        defaultWorkPermitRiskAnalysisFiltering("severity.equals=" + DEFAULT_SEVERITY, "severity.equals=" + UPDATED_SEVERITY);
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesBySeverityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where severity in
        defaultWorkPermitRiskAnalysisFiltering(
            "severity.in=" + DEFAULT_SEVERITY + "," + UPDATED_SEVERITY,
            "severity.in=" + UPDATED_SEVERITY
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesBySeverityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where severity is not null
        defaultWorkPermitRiskAnalysisFiltering("severity.specified=true", "severity.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByInitialRiskLevelIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where initialRiskLevel equals to
        defaultWorkPermitRiskAnalysisFiltering(
            "initialRiskLevel.equals=" + DEFAULT_INITIAL_RISK_LEVEL,
            "initialRiskLevel.equals=" + UPDATED_INITIAL_RISK_LEVEL
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByInitialRiskLevelIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where initialRiskLevel in
        defaultWorkPermitRiskAnalysisFiltering(
            "initialRiskLevel.in=" + DEFAULT_INITIAL_RISK_LEVEL + "," + UPDATED_INITIAL_RISK_LEVEL,
            "initialRiskLevel.in=" + UPDATED_INITIAL_RISK_LEVEL
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByInitialRiskLevelIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where initialRiskLevel is not null
        defaultWorkPermitRiskAnalysisFiltering("initialRiskLevel.specified=true", "initialRiskLevel.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByControlMeasuresIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where controlMeasures equals to
        defaultWorkPermitRiskAnalysisFiltering(
            "controlMeasures.equals=" + DEFAULT_CONTROL_MEASURES,
            "controlMeasures.equals=" + UPDATED_CONTROL_MEASURES
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByControlMeasuresIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where controlMeasures in
        defaultWorkPermitRiskAnalysisFiltering(
            "controlMeasures.in=" + DEFAULT_CONTROL_MEASURES + "," + UPDATED_CONTROL_MEASURES,
            "controlMeasures.in=" + UPDATED_CONTROL_MEASURES
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByControlMeasuresIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where controlMeasures is not null
        defaultWorkPermitRiskAnalysisFiltering("controlMeasures.specified=true", "controlMeasures.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByControlMeasuresContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where controlMeasures contains
        defaultWorkPermitRiskAnalysisFiltering(
            "controlMeasures.contains=" + DEFAULT_CONTROL_MEASURES,
            "controlMeasures.contains=" + UPDATED_CONTROL_MEASURES
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByControlMeasuresNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where controlMeasures does not contain
        defaultWorkPermitRiskAnalysisFiltering(
            "controlMeasures.doesNotContain=" + UPDATED_CONTROL_MEASURES,
            "controlMeasures.doesNotContain=" + DEFAULT_CONTROL_MEASURES
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByResidualRiskLevelIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where residualRiskLevel equals to
        defaultWorkPermitRiskAnalysisFiltering(
            "residualRiskLevel.equals=" + DEFAULT_RESIDUAL_RISK_LEVEL,
            "residualRiskLevel.equals=" + UPDATED_RESIDUAL_RISK_LEVEL
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByResidualRiskLevelIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where residualRiskLevel in
        defaultWorkPermitRiskAnalysisFiltering(
            "residualRiskLevel.in=" + DEFAULT_RESIDUAL_RISK_LEVEL + "," + UPDATED_RESIDUAL_RISK_LEVEL,
            "residualRiskLevel.in=" + UPDATED_RESIDUAL_RISK_LEVEL
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByResidualRiskLevelIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where residualRiskLevel is not null
        defaultWorkPermitRiskAnalysisFiltering("residualRiskLevel.specified=true", "residualRiskLevel.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByResponsiblePersonIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where responsiblePerson equals to
        defaultWorkPermitRiskAnalysisFiltering(
            "responsiblePerson.equals=" + DEFAULT_RESPONSIBLE_PERSON,
            "responsiblePerson.equals=" + UPDATED_RESPONSIBLE_PERSON
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByResponsiblePersonIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where responsiblePerson in
        defaultWorkPermitRiskAnalysisFiltering(
            "responsiblePerson.in=" + DEFAULT_RESPONSIBLE_PERSON + "," + UPDATED_RESPONSIBLE_PERSON,
            "responsiblePerson.in=" + UPDATED_RESPONSIBLE_PERSON
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByResponsiblePersonIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where responsiblePerson is not null
        defaultWorkPermitRiskAnalysisFiltering("responsiblePerson.specified=true", "responsiblePerson.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByResponsiblePersonContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where responsiblePerson contains
        defaultWorkPermitRiskAnalysisFiltering(
            "responsiblePerson.contains=" + DEFAULT_RESPONSIBLE_PERSON,
            "responsiblePerson.contains=" + UPDATED_RESPONSIBLE_PERSON
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByResponsiblePersonNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where responsiblePerson does not contain
        defaultWorkPermitRiskAnalysisFiltering(
            "responsiblePerson.doesNotContain=" + UPDATED_RESPONSIBLE_PERSON,
            "responsiblePerson.doesNotContain=" + DEFAULT_RESPONSIBLE_PERSON
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByControlVerifiedIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where controlVerified equals to
        defaultWorkPermitRiskAnalysisFiltering(
            "controlVerified.equals=" + DEFAULT_CONTROL_VERIFIED,
            "controlVerified.equals=" + UPDATED_CONTROL_VERIFIED
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByControlVerifiedIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where controlVerified in
        defaultWorkPermitRiskAnalysisFiltering(
            "controlVerified.in=" + DEFAULT_CONTROL_VERIFIED + "," + UPDATED_CONTROL_VERIFIED,
            "controlVerified.in=" + UPDATED_CONTROL_VERIFIED
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByControlVerifiedIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where controlVerified is not null
        defaultWorkPermitRiskAnalysisFiltering("controlVerified.specified=true", "controlVerified.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByReviewedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where reviewedAt equals to
        defaultWorkPermitRiskAnalysisFiltering("reviewedAt.equals=" + DEFAULT_REVIEWED_AT, "reviewedAt.equals=" + UPDATED_REVIEWED_AT);
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByReviewedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where reviewedAt in
        defaultWorkPermitRiskAnalysisFiltering(
            "reviewedAt.in=" + DEFAULT_REVIEWED_AT + "," + UPDATED_REVIEWED_AT,
            "reviewedAt.in=" + UPDATED_REVIEWED_AT
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByReviewedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where reviewedAt is not null
        defaultWorkPermitRiskAnalysisFiltering("reviewedAt.specified=true", "reviewedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByReviewedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where reviewedAt is greater than or equal to
        defaultWorkPermitRiskAnalysisFiltering(
            "reviewedAt.greaterThanOrEqual=" + DEFAULT_REVIEWED_AT,
            "reviewedAt.greaterThanOrEqual=" + UPDATED_REVIEWED_AT
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByReviewedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where reviewedAt is less than or equal to
        defaultWorkPermitRiskAnalysisFiltering(
            "reviewedAt.lessThanOrEqual=" + DEFAULT_REVIEWED_AT,
            "reviewedAt.lessThanOrEqual=" + SMALLER_REVIEWED_AT
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByReviewedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where reviewedAt is less than
        defaultWorkPermitRiskAnalysisFiltering("reviewedAt.lessThan=" + UPDATED_REVIEWED_AT, "reviewedAt.lessThan=" + DEFAULT_REVIEWED_AT);
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByReviewedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where reviewedAt is greater than
        defaultWorkPermitRiskAnalysisFiltering(
            "reviewedAt.greaterThan=" + SMALLER_REVIEWED_AT,
            "reviewedAt.greaterThan=" + DEFAULT_REVIEWED_AT
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where createdBy equals to
        defaultWorkPermitRiskAnalysisFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where createdBy in
        defaultWorkPermitRiskAnalysisFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where createdBy is not null
        defaultWorkPermitRiskAnalysisFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where createdBy contains
        defaultWorkPermitRiskAnalysisFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where createdBy does not contain
        defaultWorkPermitRiskAnalysisFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where createdDate equals to
        defaultWorkPermitRiskAnalysisFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where createdDate in
        defaultWorkPermitRiskAnalysisFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where createdDate is not null
        defaultWorkPermitRiskAnalysisFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where lastModifiedBy equals to
        defaultWorkPermitRiskAnalysisFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where lastModifiedBy in
        defaultWorkPermitRiskAnalysisFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where lastModifiedBy is not null
        defaultWorkPermitRiskAnalysisFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where lastModifiedBy contains
        defaultWorkPermitRiskAnalysisFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where lastModifiedBy does not contain
        defaultWorkPermitRiskAnalysisFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where lastModifiedDate equals to
        defaultWorkPermitRiskAnalysisFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where lastModifiedDate in
        defaultWorkPermitRiskAnalysisFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        // Get all the workPermitRiskAnalysisList where lastModifiedDate is not null
        defaultWorkPermitRiskAnalysisFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByWorkPermitIsEqualToSomething() throws Exception {
        WorkPermit workPermit;
        if (TestUtil.findAll(em, WorkPermit.class).isEmpty()) {
            workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);
            workPermit = WorkPermitResourceIT.createEntity(em);
        } else {
            workPermit = TestUtil.findAll(em, WorkPermit.class).getFirst();
        }
        em.persist(workPermit);
        em.flush();
        workPermitRiskAnalysis.setWorkPermit(workPermit);
        workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);
        Long workPermitId = workPermit.getId();
        // Get all the workPermitRiskAnalysisList where workPermit equals to workPermitId
        defaultWorkPermitRiskAnalysisShouldBeFound("workPermitId.equals=" + workPermitId);

        // Get all the workPermitRiskAnalysisList where workPermit equals to (workPermitId + 1)
        defaultWorkPermitRiskAnalysisShouldNotBeFound("workPermitId.equals=" + (workPermitId + 1));
    }

    @Test
    @Transactional
    void getAllWorkPermitRiskAnalysesByAssessedByIsEqualToSomething() throws Exception {
        OrganizationMember assessedBy;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);
            assessedBy = OrganizationMemberResourceIT.createEntity();
        } else {
            assessedBy = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(assessedBy);
        em.flush();
        workPermitRiskAnalysis.setAssessedBy(assessedBy);
        workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);
        Long assessedById = assessedBy.getId();
        // Get all the workPermitRiskAnalysisList where assessedBy equals to assessedById
        defaultWorkPermitRiskAnalysisShouldBeFound("assessedById.equals=" + assessedById);

        // Get all the workPermitRiskAnalysisList where assessedBy equals to (assessedById + 1)
        defaultWorkPermitRiskAnalysisShouldNotBeFound("assessedById.equals=" + (assessedById + 1));
    }

    private void defaultWorkPermitRiskAnalysisFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultWorkPermitRiskAnalysisShouldBeFound(shouldBeFound);
        defaultWorkPermitRiskAnalysisShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultWorkPermitRiskAnalysisShouldBeFound(String filter) throws Exception {
        restWorkPermitRiskAnalysisMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(workPermitRiskAnalysis.getId().intValue())))
            .andExpect(jsonPath("$.[*].riskNumber").value(hasItem(DEFAULT_RISK_NUMBER)))
            .andExpect(jsonPath("$.[*].hazard").value(hasItem(DEFAULT_HAZARD)))
            .andExpect(jsonPath("$.[*].potentialConsequence").value(hasItem(DEFAULT_POTENTIAL_CONSEQUENCE)))
            .andExpect(jsonPath("$.[*].likelihood").value(hasItem(DEFAULT_LIKELIHOOD.toString())))
            .andExpect(jsonPath("$.[*].severity").value(hasItem(DEFAULT_SEVERITY.toString())))
            .andExpect(jsonPath("$.[*].initialRiskLevel").value(hasItem(DEFAULT_INITIAL_RISK_LEVEL.toString())))
            .andExpect(jsonPath("$.[*].controlMeasures").value(hasItem(DEFAULT_CONTROL_MEASURES)))
            .andExpect(jsonPath("$.[*].residualRiskLevel").value(hasItem(DEFAULT_RESIDUAL_RISK_LEVEL.toString())))
            .andExpect(jsonPath("$.[*].responsiblePerson").value(hasItem(DEFAULT_RESPONSIBLE_PERSON)))
            .andExpect(jsonPath("$.[*].controlVerified").value(hasItem(DEFAULT_CONTROL_VERIFIED)))
            .andExpect(jsonPath("$.[*].reviewedAt").value(hasItem(sameInstant(DEFAULT_REVIEWED_AT))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restWorkPermitRiskAnalysisMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultWorkPermitRiskAnalysisShouldNotBeFound(String filter) throws Exception {
        restWorkPermitRiskAnalysisMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restWorkPermitRiskAnalysisMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingWorkPermitRiskAnalysis() throws Exception {
        // Get the workPermitRiskAnalysis
        restWorkPermitRiskAnalysisMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingWorkPermitRiskAnalysis() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workPermitRiskAnalysis
        WorkPermitRiskAnalysis updatedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository
            .findById(workPermitRiskAnalysis.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedWorkPermitRiskAnalysis are not directly saved in db
        em.detach(updatedWorkPermitRiskAnalysis);
        updatedWorkPermitRiskAnalysis
            .riskNumber(UPDATED_RISK_NUMBER)
            .hazard(UPDATED_HAZARD)
            .potentialConsequence(UPDATED_POTENTIAL_CONSEQUENCE)
            .likelihood(UPDATED_LIKELIHOOD)
            .severity(UPDATED_SEVERITY)
            .initialRiskLevel(UPDATED_INITIAL_RISK_LEVEL)
            .controlMeasures(UPDATED_CONTROL_MEASURES)
            .residualRiskLevel(UPDATED_RESIDUAL_RISK_LEVEL)
            .responsiblePerson(UPDATED_RESPONSIBLE_PERSON)
            .controlVerified(UPDATED_CONTROL_VERIFIED)
            .reviewedAt(UPDATED_REVIEWED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO = workPermitRiskAnalysisMapper.toDto(updatedWorkPermitRiskAnalysis);

        restWorkPermitRiskAnalysisMockMvc
            .perform(
                put(ENTITY_API_URL_ID, workPermitRiskAnalysisDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workPermitRiskAnalysisDTO))
            )
            .andExpect(status().isOk());

        // Validate the WorkPermitRiskAnalysis in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedWorkPermitRiskAnalysisToMatchAllProperties(updatedWorkPermitRiskAnalysis);
    }

    @Test
    @Transactional
    void putNonExistingWorkPermitRiskAnalysis() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workPermitRiskAnalysis.setId(longCount.incrementAndGet());

        // Create the WorkPermitRiskAnalysis
        WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO = workPermitRiskAnalysisMapper.toDto(workPermitRiskAnalysis);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restWorkPermitRiskAnalysisMockMvc
            .perform(
                put(ENTITY_API_URL_ID, workPermitRiskAnalysisDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workPermitRiskAnalysisDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkPermitRiskAnalysis in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchWorkPermitRiskAnalysis() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workPermitRiskAnalysis.setId(longCount.incrementAndGet());

        // Create the WorkPermitRiskAnalysis
        WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO = workPermitRiskAnalysisMapper.toDto(workPermitRiskAnalysis);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkPermitRiskAnalysisMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workPermitRiskAnalysisDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkPermitRiskAnalysis in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamWorkPermitRiskAnalysis() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workPermitRiskAnalysis.setId(longCount.incrementAndGet());

        // Create the WorkPermitRiskAnalysis
        WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO = workPermitRiskAnalysisMapper.toDto(workPermitRiskAnalysis);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkPermitRiskAnalysisMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitRiskAnalysisDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the WorkPermitRiskAnalysis in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateWorkPermitRiskAnalysisWithPatch() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workPermitRiskAnalysis using partial update
        WorkPermitRiskAnalysis partialUpdatedWorkPermitRiskAnalysis = new WorkPermitRiskAnalysis();
        partialUpdatedWorkPermitRiskAnalysis.setId(workPermitRiskAnalysis.getId());

        partialUpdatedWorkPermitRiskAnalysis
            .initialRiskLevel(UPDATED_INITIAL_RISK_LEVEL)
            .controlMeasures(UPDATED_CONTROL_MEASURES)
            .residualRiskLevel(UPDATED_RESIDUAL_RISK_LEVEL)
            .controlVerified(UPDATED_CONTROL_VERIFIED)
            .reviewedAt(UPDATED_REVIEWED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restWorkPermitRiskAnalysisMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedWorkPermitRiskAnalysis.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedWorkPermitRiskAnalysis))
            )
            .andExpect(status().isOk());

        // Validate the WorkPermitRiskAnalysis in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertWorkPermitRiskAnalysisUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedWorkPermitRiskAnalysis, workPermitRiskAnalysis),
            getPersistedWorkPermitRiskAnalysis(workPermitRiskAnalysis)
        );
    }

    @Test
    @Transactional
    void fullUpdateWorkPermitRiskAnalysisWithPatch() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workPermitRiskAnalysis using partial update
        WorkPermitRiskAnalysis partialUpdatedWorkPermitRiskAnalysis = new WorkPermitRiskAnalysis();
        partialUpdatedWorkPermitRiskAnalysis.setId(workPermitRiskAnalysis.getId());

        partialUpdatedWorkPermitRiskAnalysis
            .riskNumber(UPDATED_RISK_NUMBER)
            .hazard(UPDATED_HAZARD)
            .potentialConsequence(UPDATED_POTENTIAL_CONSEQUENCE)
            .likelihood(UPDATED_LIKELIHOOD)
            .severity(UPDATED_SEVERITY)
            .initialRiskLevel(UPDATED_INITIAL_RISK_LEVEL)
            .controlMeasures(UPDATED_CONTROL_MEASURES)
            .residualRiskLevel(UPDATED_RESIDUAL_RISK_LEVEL)
            .responsiblePerson(UPDATED_RESPONSIBLE_PERSON)
            .controlVerified(UPDATED_CONTROL_VERIFIED)
            .reviewedAt(UPDATED_REVIEWED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restWorkPermitRiskAnalysisMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedWorkPermitRiskAnalysis.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedWorkPermitRiskAnalysis))
            )
            .andExpect(status().isOk());

        // Validate the WorkPermitRiskAnalysis in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertWorkPermitRiskAnalysisUpdatableFieldsEquals(
            partialUpdatedWorkPermitRiskAnalysis,
            getPersistedWorkPermitRiskAnalysis(partialUpdatedWorkPermitRiskAnalysis)
        );
    }

    @Test
    @Transactional
    void patchNonExistingWorkPermitRiskAnalysis() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workPermitRiskAnalysis.setId(longCount.incrementAndGet());

        // Create the WorkPermitRiskAnalysis
        WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO = workPermitRiskAnalysisMapper.toDto(workPermitRiskAnalysis);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restWorkPermitRiskAnalysisMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, workPermitRiskAnalysisDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(workPermitRiskAnalysisDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkPermitRiskAnalysis in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchWorkPermitRiskAnalysis() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workPermitRiskAnalysis.setId(longCount.incrementAndGet());

        // Create the WorkPermitRiskAnalysis
        WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO = workPermitRiskAnalysisMapper.toDto(workPermitRiskAnalysis);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkPermitRiskAnalysisMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(workPermitRiskAnalysisDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkPermitRiskAnalysis in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamWorkPermitRiskAnalysis() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workPermitRiskAnalysis.setId(longCount.incrementAndGet());

        // Create the WorkPermitRiskAnalysis
        WorkPermitRiskAnalysisDTO workPermitRiskAnalysisDTO = workPermitRiskAnalysisMapper.toDto(workPermitRiskAnalysis);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkPermitRiskAnalysisMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(workPermitRiskAnalysisDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the WorkPermitRiskAnalysis in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteWorkPermitRiskAnalysis() throws Exception {
        // Initialize the database
        insertedWorkPermitRiskAnalysis = workPermitRiskAnalysisRepository.saveAndFlush(workPermitRiskAnalysis);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the workPermitRiskAnalysis
        restWorkPermitRiskAnalysisMockMvc
            .perform(delete(ENTITY_API_URL_ID, workPermitRiskAnalysis.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return workPermitRiskAnalysisRepository.count();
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

    protected WorkPermitRiskAnalysis getPersistedWorkPermitRiskAnalysis(WorkPermitRiskAnalysis workPermitRiskAnalysis) {
        return workPermitRiskAnalysisRepository.findById(workPermitRiskAnalysis.getId()).orElseThrow();
    }

    protected void assertPersistedWorkPermitRiskAnalysisToMatchAllProperties(WorkPermitRiskAnalysis expectedWorkPermitRiskAnalysis) {
        assertWorkPermitRiskAnalysisAllPropertiesEquals(
            expectedWorkPermitRiskAnalysis,
            getPersistedWorkPermitRiskAnalysis(expectedWorkPermitRiskAnalysis)
        );
    }

    protected void assertPersistedWorkPermitRiskAnalysisToMatchUpdatableProperties(WorkPermitRiskAnalysis expectedWorkPermitRiskAnalysis) {
        assertWorkPermitRiskAnalysisAllUpdatablePropertiesEquals(
            expectedWorkPermitRiskAnalysis,
            getPersistedWorkPermitRiskAnalysis(expectedWorkPermitRiskAnalysis)
        );
    }
}
