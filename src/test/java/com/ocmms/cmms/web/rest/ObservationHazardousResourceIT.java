package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ObservationHazardousAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.AbcIndicator;
import com.ocmms.cmms.domain.Equipment;
import com.ocmms.cmms.domain.FunctionalLocation;
import com.ocmms.cmms.domain.ObservationHazardous;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.enumeration.IncidentCategory;
import com.ocmms.cmms.domain.enumeration.IncidentSeverity;
import com.ocmms.cmms.domain.enumeration.IncidentType;
import com.ocmms.cmms.domain.enumeration.ObservationStatus;
import com.ocmms.cmms.repository.ObservationHazardousRepository;
import com.ocmms.cmms.service.ObservationHazardousService;
import com.ocmms.cmms.service.dto.ObservationHazardousDTO;
import com.ocmms.cmms.service.mapper.ObservationHazardousMapper;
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
 * Integration tests for the {@link ObservationHazardousResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ObservationHazardousResourceIT {

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_SUBMIT_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_SUBMIT_DATE = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_SUBMIT_DATE = LocalDate.ofEpochDay(-1L);

    private static final ZonedDateTime DEFAULT_OBSERVATION_DATE_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_OBSERVATION_DATE_TIME = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_OBSERVATION_DATE_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final Boolean DEFAULT_HIGH_POTENTIAL = false;
    private static final Boolean UPDATED_HIGH_POTENTIAL = true;

    private static final String DEFAULT_MEMO = "AAAAAAAAAA";
    private static final String UPDATED_MEMO = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_REWARD_POINT = new BigDecimal(1);
    private static final BigDecimal UPDATED_REWARD_POINT = new BigDecimal(2);
    private static final BigDecimal SMALLER_REWARD_POINT = new BigDecimal(1 - 1);

    private static final ZonedDateTime DEFAULT_PLANNED_COMPLETION_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_PLANNED_COMPLETION_TIME = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_PLANNED_COMPLETION_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final Boolean DEFAULT_OVER_DUE = false;
    private static final Boolean UPDATED_OVER_DUE = true;

    private static final ZonedDateTime DEFAULT_ACTUAL_COMPLETION_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_ACTUAL_COMPLETION_TIME = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_ACTUAL_COMPLETION_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final IncidentSeverity DEFAULT_SEVERITY = IncidentSeverity.A;
    private static final IncidentSeverity UPDATED_SEVERITY = IncidentSeverity.B;

    private static final IncidentCategory DEFAULT_CATEGORY = IncidentCategory.SAFETYOBSERVATION;
    private static final IncidentCategory UPDATED_CATEGORY = IncidentCategory.INCIDENT;

    private static final IncidentType DEFAULT_TYPE = IncidentType.SAFETY;
    private static final IncidentType UPDATED_TYPE = IncidentType.PROCESS_SAFETY;

    private static final ObservationStatus DEFAULT_STATUS = ObservationStatus.NEW;
    private static final ObservationStatus UPDATED_STATUS = ObservationStatus.PENDING;

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/observation-hazardous";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ObservationHazardousRepository observationHazardousRepository;

    @Mock
    private ObservationHazardousRepository observationHazardousRepositoryMock;

    @Autowired
    private ObservationHazardousMapper observationHazardousMapper;

    @Mock
    private ObservationHazardousService observationHazardousServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restObservationHazardousMockMvc;

    private ObservationHazardous observationHazardous;

    private ObservationHazardous insertedObservationHazardous;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ObservationHazardous createEntity() {
        return new ObservationHazardous()
            .description(DEFAULT_DESCRIPTION)
            .submitDate(DEFAULT_SUBMIT_DATE)
            .observationDateTime(DEFAULT_OBSERVATION_DATE_TIME)
            .highPotential(DEFAULT_HIGH_POTENTIAL)
            .memo(DEFAULT_MEMO)
            .rewardPoint(DEFAULT_REWARD_POINT)
            .plannedCompletionTime(DEFAULT_PLANNED_COMPLETION_TIME)
            .overDue(DEFAULT_OVER_DUE)
            .actualCompletionTime(DEFAULT_ACTUAL_COMPLETION_TIME)
            .code(DEFAULT_CODE)
            .severity(DEFAULT_SEVERITY)
            .category(DEFAULT_CATEGORY)
            .type(DEFAULT_TYPE)
            .status(DEFAULT_STATUS)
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
    public static ObservationHazardous createUpdatedEntity() {
        return new ObservationHazardous()
            .description(UPDATED_DESCRIPTION)
            .submitDate(UPDATED_SUBMIT_DATE)
            .observationDateTime(UPDATED_OBSERVATION_DATE_TIME)
            .highPotential(UPDATED_HIGH_POTENTIAL)
            .memo(UPDATED_MEMO)
            .rewardPoint(UPDATED_REWARD_POINT)
            .plannedCompletionTime(UPDATED_PLANNED_COMPLETION_TIME)
            .overDue(UPDATED_OVER_DUE)
            .actualCompletionTime(UPDATED_ACTUAL_COMPLETION_TIME)
            .code(UPDATED_CODE)
            .severity(UPDATED_SEVERITY)
            .category(UPDATED_CATEGORY)
            .type(UPDATED_TYPE)
            .status(UPDATED_STATUS)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        observationHazardous = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedObservationHazardous != null) {
            observationHazardousRepository.delete(insertedObservationHazardous);
            insertedObservationHazardous = null;
        }
    }

    @Test
    @Transactional
    void createObservationHazardous() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ObservationHazardous
        ObservationHazardousDTO observationHazardousDTO = observationHazardousMapper.toDto(observationHazardous);
        var returnedObservationHazardousDTO = om.readValue(
            restObservationHazardousMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(observationHazardousDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ObservationHazardousDTO.class
        );

        // Validate the ObservationHazardous in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedObservationHazardous = observationHazardousMapper.toEntity(returnedObservationHazardousDTO);
        assertObservationHazardousUpdatableFieldsEquals(
            returnedObservationHazardous,
            getPersistedObservationHazardous(returnedObservationHazardous)
        );

        insertedObservationHazardous = returnedObservationHazardous;
    }

    @Test
    @Transactional
    void createObservationHazardousWithExistingId() throws Exception {
        // Create the ObservationHazardous with an existing ID
        observationHazardous.setId(1L);
        ObservationHazardousDTO observationHazardousDTO = observationHazardousMapper.toDto(observationHazardous);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restObservationHazardousMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(observationHazardousDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ObservationHazardous in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllObservationHazardouses() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList
        restObservationHazardousMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(observationHazardous.getId().intValue())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].submitDate").value(hasItem(DEFAULT_SUBMIT_DATE.toString())))
            .andExpect(jsonPath("$.[*].observationDateTime").value(hasItem(sameInstant(DEFAULT_OBSERVATION_DATE_TIME))))
            .andExpect(jsonPath("$.[*].highPotential").value(hasItem(DEFAULT_HIGH_POTENTIAL)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].rewardPoint").value(hasItem(sameNumber(DEFAULT_REWARD_POINT))))
            .andExpect(jsonPath("$.[*].plannedCompletionTime").value(hasItem(sameInstant(DEFAULT_PLANNED_COMPLETION_TIME))))
            .andExpect(jsonPath("$.[*].overDue").value(hasItem(DEFAULT_OVER_DUE)))
            .andExpect(jsonPath("$.[*].actualCompletionTime").value(hasItem(sameInstant(DEFAULT_ACTUAL_COMPLETION_TIME))))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].severity").value(hasItem(DEFAULT_SEVERITY.toString())))
            .andExpect(jsonPath("$.[*].category").value(hasItem(DEFAULT_CATEGORY.toString())))
            .andExpect(jsonPath("$.[*].type").value(hasItem(DEFAULT_TYPE.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllObservationHazardousesWithEagerRelationshipsIsEnabled() throws Exception {
        when(observationHazardousServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restObservationHazardousMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(observationHazardousServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllObservationHazardousesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(observationHazardousServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restObservationHazardousMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(observationHazardousRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getObservationHazardous() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get the observationHazardous
        restObservationHazardousMockMvc
            .perform(get(ENTITY_API_URL_ID, observationHazardous.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(observationHazardous.getId().intValue()))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.submitDate").value(DEFAULT_SUBMIT_DATE.toString()))
            .andExpect(jsonPath("$.observationDateTime").value(sameInstant(DEFAULT_OBSERVATION_DATE_TIME)))
            .andExpect(jsonPath("$.highPotential").value(DEFAULT_HIGH_POTENTIAL))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.rewardPoint").value(sameNumber(DEFAULT_REWARD_POINT)))
            .andExpect(jsonPath("$.plannedCompletionTime").value(sameInstant(DEFAULT_PLANNED_COMPLETION_TIME)))
            .andExpect(jsonPath("$.overDue").value(DEFAULT_OVER_DUE))
            .andExpect(jsonPath("$.actualCompletionTime").value(sameInstant(DEFAULT_ACTUAL_COMPLETION_TIME)))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.severity").value(DEFAULT_SEVERITY.toString()))
            .andExpect(jsonPath("$.category").value(DEFAULT_CATEGORY.toString()))
            .andExpect(jsonPath("$.type").value(DEFAULT_TYPE.toString()))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getObservationHazardousesByIdFiltering() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        Long id = observationHazardous.getId();

        defaultObservationHazardousFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultObservationHazardousFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultObservationHazardousFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where description equals to
        defaultObservationHazardousFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where description in
        defaultObservationHazardousFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where description is not null
        defaultObservationHazardousFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where description contains
        defaultObservationHazardousFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where description does not contain
        defaultObservationHazardousFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesBySubmitDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where submitDate equals to
        defaultObservationHazardousFiltering("submitDate.equals=" + DEFAULT_SUBMIT_DATE, "submitDate.equals=" + UPDATED_SUBMIT_DATE);
    }

    @Test
    @Transactional
    void getAllObservationHazardousesBySubmitDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where submitDate in
        defaultObservationHazardousFiltering(
            "submitDate.in=" + DEFAULT_SUBMIT_DATE + "," + UPDATED_SUBMIT_DATE,
            "submitDate.in=" + UPDATED_SUBMIT_DATE
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesBySubmitDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where submitDate is not null
        defaultObservationHazardousFiltering("submitDate.specified=true", "submitDate.specified=false");
    }

    @Test
    @Transactional
    void getAllObservationHazardousesBySubmitDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where submitDate is greater than or equal to
        defaultObservationHazardousFiltering(
            "submitDate.greaterThanOrEqual=" + DEFAULT_SUBMIT_DATE,
            "submitDate.greaterThanOrEqual=" + UPDATED_SUBMIT_DATE
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesBySubmitDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where submitDate is less than or equal to
        defaultObservationHazardousFiltering(
            "submitDate.lessThanOrEqual=" + DEFAULT_SUBMIT_DATE,
            "submitDate.lessThanOrEqual=" + SMALLER_SUBMIT_DATE
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesBySubmitDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where submitDate is less than
        defaultObservationHazardousFiltering("submitDate.lessThan=" + UPDATED_SUBMIT_DATE, "submitDate.lessThan=" + DEFAULT_SUBMIT_DATE);
    }

    @Test
    @Transactional
    void getAllObservationHazardousesBySubmitDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where submitDate is greater than
        defaultObservationHazardousFiltering(
            "submitDate.greaterThan=" + SMALLER_SUBMIT_DATE,
            "submitDate.greaterThan=" + DEFAULT_SUBMIT_DATE
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByObservationDateTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where observationDateTime equals to
        defaultObservationHazardousFiltering(
            "observationDateTime.equals=" + DEFAULT_OBSERVATION_DATE_TIME,
            "observationDateTime.equals=" + UPDATED_OBSERVATION_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByObservationDateTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where observationDateTime in
        defaultObservationHazardousFiltering(
            "observationDateTime.in=" + DEFAULT_OBSERVATION_DATE_TIME + "," + UPDATED_OBSERVATION_DATE_TIME,
            "observationDateTime.in=" + UPDATED_OBSERVATION_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByObservationDateTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where observationDateTime is not null
        defaultObservationHazardousFiltering("observationDateTime.specified=true", "observationDateTime.specified=false");
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByObservationDateTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where observationDateTime is greater than or equal to
        defaultObservationHazardousFiltering(
            "observationDateTime.greaterThanOrEqual=" + DEFAULT_OBSERVATION_DATE_TIME,
            "observationDateTime.greaterThanOrEqual=" + UPDATED_OBSERVATION_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByObservationDateTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where observationDateTime is less than or equal to
        defaultObservationHazardousFiltering(
            "observationDateTime.lessThanOrEqual=" + DEFAULT_OBSERVATION_DATE_TIME,
            "observationDateTime.lessThanOrEqual=" + SMALLER_OBSERVATION_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByObservationDateTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where observationDateTime is less than
        defaultObservationHazardousFiltering(
            "observationDateTime.lessThan=" + UPDATED_OBSERVATION_DATE_TIME,
            "observationDateTime.lessThan=" + DEFAULT_OBSERVATION_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByObservationDateTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where observationDateTime is greater than
        defaultObservationHazardousFiltering(
            "observationDateTime.greaterThan=" + SMALLER_OBSERVATION_DATE_TIME,
            "observationDateTime.greaterThan=" + DEFAULT_OBSERVATION_DATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByHighPotentialIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where highPotential equals to
        defaultObservationHazardousFiltering(
            "highPotential.equals=" + DEFAULT_HIGH_POTENTIAL,
            "highPotential.equals=" + UPDATED_HIGH_POTENTIAL
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByHighPotentialIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where highPotential in
        defaultObservationHazardousFiltering(
            "highPotential.in=" + DEFAULT_HIGH_POTENTIAL + "," + UPDATED_HIGH_POTENTIAL,
            "highPotential.in=" + UPDATED_HIGH_POTENTIAL
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByHighPotentialIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where highPotential is not null
        defaultObservationHazardousFiltering("highPotential.specified=true", "highPotential.specified=false");
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where memo equals to
        defaultObservationHazardousFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where memo in
        defaultObservationHazardousFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where memo is not null
        defaultObservationHazardousFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where memo contains
        defaultObservationHazardousFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where memo does not contain
        defaultObservationHazardousFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByRewardPointIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where rewardPoint equals to
        defaultObservationHazardousFiltering("rewardPoint.equals=" + DEFAULT_REWARD_POINT, "rewardPoint.equals=" + UPDATED_REWARD_POINT);
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByRewardPointIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where rewardPoint in
        defaultObservationHazardousFiltering(
            "rewardPoint.in=" + DEFAULT_REWARD_POINT + "," + UPDATED_REWARD_POINT,
            "rewardPoint.in=" + UPDATED_REWARD_POINT
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByRewardPointIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where rewardPoint is not null
        defaultObservationHazardousFiltering("rewardPoint.specified=true", "rewardPoint.specified=false");
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByRewardPointIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where rewardPoint is greater than or equal to
        defaultObservationHazardousFiltering(
            "rewardPoint.greaterThanOrEqual=" + DEFAULT_REWARD_POINT,
            "rewardPoint.greaterThanOrEqual=" + UPDATED_REWARD_POINT
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByRewardPointIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where rewardPoint is less than or equal to
        defaultObservationHazardousFiltering(
            "rewardPoint.lessThanOrEqual=" + DEFAULT_REWARD_POINT,
            "rewardPoint.lessThanOrEqual=" + SMALLER_REWARD_POINT
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByRewardPointIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where rewardPoint is less than
        defaultObservationHazardousFiltering(
            "rewardPoint.lessThan=" + UPDATED_REWARD_POINT,
            "rewardPoint.lessThan=" + DEFAULT_REWARD_POINT
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByRewardPointIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where rewardPoint is greater than
        defaultObservationHazardousFiltering(
            "rewardPoint.greaterThan=" + SMALLER_REWARD_POINT,
            "rewardPoint.greaterThan=" + DEFAULT_REWARD_POINT
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByPlannedCompletionTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where plannedCompletionTime equals to
        defaultObservationHazardousFiltering(
            "plannedCompletionTime.equals=" + DEFAULT_PLANNED_COMPLETION_TIME,
            "plannedCompletionTime.equals=" + UPDATED_PLANNED_COMPLETION_TIME
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByPlannedCompletionTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where plannedCompletionTime in
        defaultObservationHazardousFiltering(
            "plannedCompletionTime.in=" + DEFAULT_PLANNED_COMPLETION_TIME + "," + UPDATED_PLANNED_COMPLETION_TIME,
            "plannedCompletionTime.in=" + UPDATED_PLANNED_COMPLETION_TIME
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByPlannedCompletionTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where plannedCompletionTime is not null
        defaultObservationHazardousFiltering("plannedCompletionTime.specified=true", "plannedCompletionTime.specified=false");
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByPlannedCompletionTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where plannedCompletionTime is greater than or equal to
        defaultObservationHazardousFiltering(
            "plannedCompletionTime.greaterThanOrEqual=" + DEFAULT_PLANNED_COMPLETION_TIME,
            "plannedCompletionTime.greaterThanOrEqual=" + UPDATED_PLANNED_COMPLETION_TIME
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByPlannedCompletionTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where plannedCompletionTime is less than or equal to
        defaultObservationHazardousFiltering(
            "plannedCompletionTime.lessThanOrEqual=" + DEFAULT_PLANNED_COMPLETION_TIME,
            "plannedCompletionTime.lessThanOrEqual=" + SMALLER_PLANNED_COMPLETION_TIME
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByPlannedCompletionTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where plannedCompletionTime is less than
        defaultObservationHazardousFiltering(
            "plannedCompletionTime.lessThan=" + UPDATED_PLANNED_COMPLETION_TIME,
            "plannedCompletionTime.lessThan=" + DEFAULT_PLANNED_COMPLETION_TIME
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByPlannedCompletionTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where plannedCompletionTime is greater than
        defaultObservationHazardousFiltering(
            "plannedCompletionTime.greaterThan=" + SMALLER_PLANNED_COMPLETION_TIME,
            "plannedCompletionTime.greaterThan=" + DEFAULT_PLANNED_COMPLETION_TIME
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByOverDueIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where overDue equals to
        defaultObservationHazardousFiltering("overDue.equals=" + DEFAULT_OVER_DUE, "overDue.equals=" + UPDATED_OVER_DUE);
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByOverDueIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where overDue in
        defaultObservationHazardousFiltering("overDue.in=" + DEFAULT_OVER_DUE + "," + UPDATED_OVER_DUE, "overDue.in=" + UPDATED_OVER_DUE);
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByOverDueIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where overDue is not null
        defaultObservationHazardousFiltering("overDue.specified=true", "overDue.specified=false");
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByActualCompletionTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where actualCompletionTime equals to
        defaultObservationHazardousFiltering(
            "actualCompletionTime.equals=" + DEFAULT_ACTUAL_COMPLETION_TIME,
            "actualCompletionTime.equals=" + UPDATED_ACTUAL_COMPLETION_TIME
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByActualCompletionTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where actualCompletionTime in
        defaultObservationHazardousFiltering(
            "actualCompletionTime.in=" + DEFAULT_ACTUAL_COMPLETION_TIME + "," + UPDATED_ACTUAL_COMPLETION_TIME,
            "actualCompletionTime.in=" + UPDATED_ACTUAL_COMPLETION_TIME
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByActualCompletionTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where actualCompletionTime is not null
        defaultObservationHazardousFiltering("actualCompletionTime.specified=true", "actualCompletionTime.specified=false");
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByActualCompletionTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where actualCompletionTime is greater than or equal to
        defaultObservationHazardousFiltering(
            "actualCompletionTime.greaterThanOrEqual=" + DEFAULT_ACTUAL_COMPLETION_TIME,
            "actualCompletionTime.greaterThanOrEqual=" + UPDATED_ACTUAL_COMPLETION_TIME
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByActualCompletionTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where actualCompletionTime is less than or equal to
        defaultObservationHazardousFiltering(
            "actualCompletionTime.lessThanOrEqual=" + DEFAULT_ACTUAL_COMPLETION_TIME,
            "actualCompletionTime.lessThanOrEqual=" + SMALLER_ACTUAL_COMPLETION_TIME
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByActualCompletionTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where actualCompletionTime is less than
        defaultObservationHazardousFiltering(
            "actualCompletionTime.lessThan=" + UPDATED_ACTUAL_COMPLETION_TIME,
            "actualCompletionTime.lessThan=" + DEFAULT_ACTUAL_COMPLETION_TIME
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByActualCompletionTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where actualCompletionTime is greater than
        defaultObservationHazardousFiltering(
            "actualCompletionTime.greaterThan=" + SMALLER_ACTUAL_COMPLETION_TIME,
            "actualCompletionTime.greaterThan=" + DEFAULT_ACTUAL_COMPLETION_TIME
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where code equals to
        defaultObservationHazardousFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where code in
        defaultObservationHazardousFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where code is not null
        defaultObservationHazardousFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where code contains
        defaultObservationHazardousFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where code does not contain
        defaultObservationHazardousFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllObservationHazardousesBySeverityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where severity equals to
        defaultObservationHazardousFiltering("severity.equals=" + DEFAULT_SEVERITY, "severity.equals=" + UPDATED_SEVERITY);
    }

    @Test
    @Transactional
    void getAllObservationHazardousesBySeverityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where severity in
        defaultObservationHazardousFiltering("severity.in=" + DEFAULT_SEVERITY + "," + UPDATED_SEVERITY, "severity.in=" + UPDATED_SEVERITY);
    }

    @Test
    @Transactional
    void getAllObservationHazardousesBySeverityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where severity is not null
        defaultObservationHazardousFiltering("severity.specified=true", "severity.specified=false");
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByCategoryIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where category equals to
        defaultObservationHazardousFiltering("category.equals=" + DEFAULT_CATEGORY, "category.equals=" + UPDATED_CATEGORY);
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByCategoryIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where category in
        defaultObservationHazardousFiltering("category.in=" + DEFAULT_CATEGORY + "," + UPDATED_CATEGORY, "category.in=" + UPDATED_CATEGORY);
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByCategoryIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where category is not null
        defaultObservationHazardousFiltering("category.specified=true", "category.specified=false");
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where type equals to
        defaultObservationHazardousFiltering("type.equals=" + DEFAULT_TYPE, "type.equals=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where type in
        defaultObservationHazardousFiltering("type.in=" + DEFAULT_TYPE + "," + UPDATED_TYPE, "type.in=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where type is not null
        defaultObservationHazardousFiltering("type.specified=true", "type.specified=false");
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where status equals to
        defaultObservationHazardousFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where status in
        defaultObservationHazardousFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where status is not null
        defaultObservationHazardousFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where createdBy equals to
        defaultObservationHazardousFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where createdBy in
        defaultObservationHazardousFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where createdBy is not null
        defaultObservationHazardousFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where createdBy contains
        defaultObservationHazardousFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where createdBy does not contain
        defaultObservationHazardousFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where createdDate equals to
        defaultObservationHazardousFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where createdDate in
        defaultObservationHazardousFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where createdDate is not null
        defaultObservationHazardousFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where lastModifiedBy equals to
        defaultObservationHazardousFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where lastModifiedBy in
        defaultObservationHazardousFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where lastModifiedBy is not null
        defaultObservationHazardousFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where lastModifiedBy contains
        defaultObservationHazardousFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where lastModifiedBy does not contain
        defaultObservationHazardousFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where lastModifiedDate equals to
        defaultObservationHazardousFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where lastModifiedDate in
        defaultObservationHazardousFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        // Get all the observationHazardousList where lastModifiedDate is not null
        defaultObservationHazardousFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllObservationHazardousesBySubmitterIsEqualToSomething() throws Exception {
        OrganizationMember submitter;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            observationHazardousRepository.saveAndFlush(observationHazardous);
            submitter = OrganizationMemberResourceIT.createEntity();
        } else {
            submitter = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(submitter);
        em.flush();
        observationHazardous.setSubmitter(submitter);
        observationHazardousRepository.saveAndFlush(observationHazardous);
        Long submitterId = submitter.getId();
        // Get all the observationHazardousList where submitter equals to submitterId
        defaultObservationHazardousShouldBeFound("submitterId.equals=" + submitterId);

        // Get all the observationHazardousList where submitter equals to (submitterId + 1)
        defaultObservationHazardousShouldNotBeFound("submitterId.equals=" + (submitterId + 1));
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByOwnerIsEqualToSomething() throws Exception {
        OrganizationMember owner;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            observationHazardousRepository.saveAndFlush(observationHazardous);
            owner = OrganizationMemberResourceIT.createEntity();
        } else {
            owner = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(owner);
        em.flush();
        observationHazardous.setOwner(owner);
        observationHazardousRepository.saveAndFlush(observationHazardous);
        Long ownerId = owner.getId();
        // Get all the observationHazardousList where owner equals to ownerId
        defaultObservationHazardousShouldBeFound("ownerId.equals=" + ownerId);

        // Get all the observationHazardousList where owner equals to (ownerId + 1)
        defaultObservationHazardousShouldNotBeFound("ownerId.equals=" + (ownerId + 1));
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByFunctionalLocationIsEqualToSomething() throws Exception {
        FunctionalLocation functionalLocation;
        if (TestUtil.findAll(em, FunctionalLocation.class).isEmpty()) {
            observationHazardousRepository.saveAndFlush(observationHazardous);
            functionalLocation = FunctionalLocationResourceIT.createEntity();
        } else {
            functionalLocation = TestUtil.findAll(em, FunctionalLocation.class).getFirst();
        }
        em.persist(functionalLocation);
        em.flush();
        observationHazardous.setFunctionalLocation(functionalLocation);
        observationHazardousRepository.saveAndFlush(observationHazardous);
        Long functionalLocationId = functionalLocation.getId();
        // Get all the observationHazardousList where functionalLocation equals to functionalLocationId
        defaultObservationHazardousShouldBeFound("functionalLocationId.equals=" + functionalLocationId);

        // Get all the observationHazardousList where functionalLocation equals to (functionalLocationId + 1)
        defaultObservationHazardousShouldNotBeFound("functionalLocationId.equals=" + (functionalLocationId + 1));
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByEquipmentIsEqualToSomething() throws Exception {
        Equipment equipment;
        if (TestUtil.findAll(em, Equipment.class).isEmpty()) {
            observationHazardousRepository.saveAndFlush(observationHazardous);
            equipment = EquipmentResourceIT.createEntity();
        } else {
            equipment = TestUtil.findAll(em, Equipment.class).getFirst();
        }
        em.persist(equipment);
        em.flush();
        observationHazardous.setEquipment(equipment);
        observationHazardousRepository.saveAndFlush(observationHazardous);
        Long equipmentId = equipment.getId();
        // Get all the observationHazardousList where equipment equals to equipmentId
        defaultObservationHazardousShouldBeFound("equipmentId.equals=" + equipmentId);

        // Get all the observationHazardousList where equipment equals to (equipmentId + 1)
        defaultObservationHazardousShouldNotBeFound("equipmentId.equals=" + (equipmentId + 1));
    }

    @Test
    @Transactional
    void getAllObservationHazardousesByAbcIndicatorIsEqualToSomething() throws Exception {
        AbcIndicator abcIndicator;
        if (TestUtil.findAll(em, AbcIndicator.class).isEmpty()) {
            observationHazardousRepository.saveAndFlush(observationHazardous);
            abcIndicator = AbcIndicatorResourceIT.createEntity();
        } else {
            abcIndicator = TestUtil.findAll(em, AbcIndicator.class).getFirst();
        }
        em.persist(abcIndicator);
        em.flush();
        observationHazardous.setAbcIndicator(abcIndicator);
        observationHazardousRepository.saveAndFlush(observationHazardous);
        Long abcIndicatorId = abcIndicator.getId();
        // Get all the observationHazardousList where abcIndicator equals to abcIndicatorId
        defaultObservationHazardousShouldBeFound("abcIndicatorId.equals=" + abcIndicatorId);

        // Get all the observationHazardousList where abcIndicator equals to (abcIndicatorId + 1)
        defaultObservationHazardousShouldNotBeFound("abcIndicatorId.equals=" + (abcIndicatorId + 1));
    }

    private void defaultObservationHazardousFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultObservationHazardousShouldBeFound(shouldBeFound);
        defaultObservationHazardousShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultObservationHazardousShouldBeFound(String filter) throws Exception {
        restObservationHazardousMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(observationHazardous.getId().intValue())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].submitDate").value(hasItem(DEFAULT_SUBMIT_DATE.toString())))
            .andExpect(jsonPath("$.[*].observationDateTime").value(hasItem(sameInstant(DEFAULT_OBSERVATION_DATE_TIME))))
            .andExpect(jsonPath("$.[*].highPotential").value(hasItem(DEFAULT_HIGH_POTENTIAL)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].rewardPoint").value(hasItem(sameNumber(DEFAULT_REWARD_POINT))))
            .andExpect(jsonPath("$.[*].plannedCompletionTime").value(hasItem(sameInstant(DEFAULT_PLANNED_COMPLETION_TIME))))
            .andExpect(jsonPath("$.[*].overDue").value(hasItem(DEFAULT_OVER_DUE)))
            .andExpect(jsonPath("$.[*].actualCompletionTime").value(hasItem(sameInstant(DEFAULT_ACTUAL_COMPLETION_TIME))))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].severity").value(hasItem(DEFAULT_SEVERITY.toString())))
            .andExpect(jsonPath("$.[*].category").value(hasItem(DEFAULT_CATEGORY.toString())))
            .andExpect(jsonPath("$.[*].type").value(hasItem(DEFAULT_TYPE.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restObservationHazardousMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultObservationHazardousShouldNotBeFound(String filter) throws Exception {
        restObservationHazardousMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restObservationHazardousMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingObservationHazardous() throws Exception {
        // Get the observationHazardous
        restObservationHazardousMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingObservationHazardous() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the observationHazardous
        ObservationHazardous updatedObservationHazardous = observationHazardousRepository
            .findById(observationHazardous.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedObservationHazardous are not directly saved in db
        em.detach(updatedObservationHazardous);
        updatedObservationHazardous
            .description(UPDATED_DESCRIPTION)
            .submitDate(UPDATED_SUBMIT_DATE)
            .observationDateTime(UPDATED_OBSERVATION_DATE_TIME)
            .highPotential(UPDATED_HIGH_POTENTIAL)
            .memo(UPDATED_MEMO)
            .rewardPoint(UPDATED_REWARD_POINT)
            .plannedCompletionTime(UPDATED_PLANNED_COMPLETION_TIME)
            .overDue(UPDATED_OVER_DUE)
            .actualCompletionTime(UPDATED_ACTUAL_COMPLETION_TIME)
            .code(UPDATED_CODE)
            .severity(UPDATED_SEVERITY)
            .category(UPDATED_CATEGORY)
            .type(UPDATED_TYPE)
            .status(UPDATED_STATUS)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        ObservationHazardousDTO observationHazardousDTO = observationHazardousMapper.toDto(updatedObservationHazardous);

        restObservationHazardousMockMvc
            .perform(
                put(ENTITY_API_URL_ID, observationHazardousDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(observationHazardousDTO))
            )
            .andExpect(status().isOk());

        // Validate the ObservationHazardous in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedObservationHazardousToMatchAllProperties(updatedObservationHazardous);
    }

    @Test
    @Transactional
    void putNonExistingObservationHazardous() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        observationHazardous.setId(longCount.incrementAndGet());

        // Create the ObservationHazardous
        ObservationHazardousDTO observationHazardousDTO = observationHazardousMapper.toDto(observationHazardous);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restObservationHazardousMockMvc
            .perform(
                put(ENTITY_API_URL_ID, observationHazardousDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(observationHazardousDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ObservationHazardous in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchObservationHazardous() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        observationHazardous.setId(longCount.incrementAndGet());

        // Create the ObservationHazardous
        ObservationHazardousDTO observationHazardousDTO = observationHazardousMapper.toDto(observationHazardous);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restObservationHazardousMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(observationHazardousDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ObservationHazardous in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamObservationHazardous() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        observationHazardous.setId(longCount.incrementAndGet());

        // Create the ObservationHazardous
        ObservationHazardousDTO observationHazardousDTO = observationHazardousMapper.toDto(observationHazardous);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restObservationHazardousMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(observationHazardousDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ObservationHazardous in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateObservationHazardousWithPatch() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the observationHazardous using partial update
        ObservationHazardous partialUpdatedObservationHazardous = new ObservationHazardous();
        partialUpdatedObservationHazardous.setId(observationHazardous.getId());

        partialUpdatedObservationHazardous.code(UPDATED_CODE).category(UPDATED_CATEGORY);

        restObservationHazardousMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedObservationHazardous.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedObservationHazardous))
            )
            .andExpect(status().isOk());

        // Validate the ObservationHazardous in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertObservationHazardousUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedObservationHazardous, observationHazardous),
            getPersistedObservationHazardous(observationHazardous)
        );
    }

    @Test
    @Transactional
    void fullUpdateObservationHazardousWithPatch() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the observationHazardous using partial update
        ObservationHazardous partialUpdatedObservationHazardous = new ObservationHazardous();
        partialUpdatedObservationHazardous.setId(observationHazardous.getId());

        partialUpdatedObservationHazardous
            .description(UPDATED_DESCRIPTION)
            .submitDate(UPDATED_SUBMIT_DATE)
            .observationDateTime(UPDATED_OBSERVATION_DATE_TIME)
            .highPotential(UPDATED_HIGH_POTENTIAL)
            .memo(UPDATED_MEMO)
            .rewardPoint(UPDATED_REWARD_POINT)
            .plannedCompletionTime(UPDATED_PLANNED_COMPLETION_TIME)
            .overDue(UPDATED_OVER_DUE)
            .actualCompletionTime(UPDATED_ACTUAL_COMPLETION_TIME)
            .code(UPDATED_CODE)
            .severity(UPDATED_SEVERITY)
            .category(UPDATED_CATEGORY)
            .type(UPDATED_TYPE)
            .status(UPDATED_STATUS)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restObservationHazardousMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedObservationHazardous.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedObservationHazardous))
            )
            .andExpect(status().isOk());

        // Validate the ObservationHazardous in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertObservationHazardousUpdatableFieldsEquals(
            partialUpdatedObservationHazardous,
            getPersistedObservationHazardous(partialUpdatedObservationHazardous)
        );
    }

    @Test
    @Transactional
    void patchNonExistingObservationHazardous() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        observationHazardous.setId(longCount.incrementAndGet());

        // Create the ObservationHazardous
        ObservationHazardousDTO observationHazardousDTO = observationHazardousMapper.toDto(observationHazardous);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restObservationHazardousMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, observationHazardousDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(observationHazardousDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ObservationHazardous in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchObservationHazardous() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        observationHazardous.setId(longCount.incrementAndGet());

        // Create the ObservationHazardous
        ObservationHazardousDTO observationHazardousDTO = observationHazardousMapper.toDto(observationHazardous);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restObservationHazardousMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(observationHazardousDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ObservationHazardous in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamObservationHazardous() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        observationHazardous.setId(longCount.incrementAndGet());

        // Create the ObservationHazardous
        ObservationHazardousDTO observationHazardousDTO = observationHazardousMapper.toDto(observationHazardous);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restObservationHazardousMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(observationHazardousDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ObservationHazardous in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteObservationHazardous() throws Exception {
        // Initialize the database
        insertedObservationHazardous = observationHazardousRepository.saveAndFlush(observationHazardous);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the observationHazardous
        restObservationHazardousMockMvc
            .perform(delete(ENTITY_API_URL_ID, observationHazardous.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return observationHazardousRepository.count();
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

    protected ObservationHazardous getPersistedObservationHazardous(ObservationHazardous observationHazardous) {
        return observationHazardousRepository.findById(observationHazardous.getId()).orElseThrow();
    }

    protected void assertPersistedObservationHazardousToMatchAllProperties(ObservationHazardous expectedObservationHazardous) {
        assertObservationHazardousAllPropertiesEquals(
            expectedObservationHazardous,
            getPersistedObservationHazardous(expectedObservationHazardous)
        );
    }

    protected void assertPersistedObservationHazardousToMatchUpdatableProperties(ObservationHazardous expectedObservationHazardous) {
        assertObservationHazardousAllUpdatablePropertiesEquals(
            expectedObservationHazardous,
            getPersistedObservationHazardous(expectedObservationHazardous)
        );
    }
}
