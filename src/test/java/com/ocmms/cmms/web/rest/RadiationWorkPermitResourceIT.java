package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.RadiationWorkPermitAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.RadiationWorkPermit;
import com.ocmms.cmms.domain.WorkPermit;
import com.ocmms.cmms.domain.enumeration.RadiationType;
import com.ocmms.cmms.repository.RadiationWorkPermitRepository;
import com.ocmms.cmms.service.RadiationWorkPermitService;
import com.ocmms.cmms.service.dto.RadiationWorkPermitDTO;
import com.ocmms.cmms.service.mapper.RadiationWorkPermitMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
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
 * Integration tests for the {@link RadiationWorkPermitResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class RadiationWorkPermitResourceIT {

    private static final String DEFAULT_RADIATION_SOURCE = "AAAAAAAAAA";
    private static final String UPDATED_RADIATION_SOURCE = "BBBBBBBBBB";

    private static final RadiationType DEFAULT_RADIATION_TYPE = RadiationType.IONIZING;
    private static final RadiationType UPDATED_RADIATION_TYPE = RadiationType.NON_IONIZING;

    private static final BigDecimal DEFAULT_DOSE_RATE_MICROSIEVERT_PER_HOUR = new BigDecimal(1);
    private static final BigDecimal UPDATED_DOSE_RATE_MICROSIEVERT_PER_HOUR = new BigDecimal(2);

    private static final Boolean DEFAULT_DOSIMETER_REQUIRED = false;
    private static final Boolean UPDATED_DOSIMETER_REQUIRED = true;

    private static final Boolean DEFAULT_DOSIMETER_AVAILABLE = false;
    private static final Boolean UPDATED_DOSIMETER_AVAILABLE = true;

    private static final Boolean DEFAULT_RADIATION_SURVEY_COMPLETED = false;
    private static final Boolean UPDATED_RADIATION_SURVEY_COMPLETED = true;

    private static final Boolean DEFAULT_CONTROLLED_AREA_ESTABLISHED = false;
    private static final Boolean UPDATED_CONTROLLED_AREA_ESTABLISHED = true;

    private static final String DEFAULT_RADIATION_SAFETY_OFFICER = "AAAAAAAAAA";
    private static final String UPDATED_RADIATION_SAFETY_OFFICER = "BBBBBBBBBB";

    private static final String DEFAULT_EMERGENCY_PLAN = "AAAAAAAAAA";
    private static final String UPDATED_EMERGENCY_PLAN = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/radiation-work-permits";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private RadiationWorkPermitRepository radiationWorkPermitRepository;

    @Mock
    private RadiationWorkPermitRepository radiationWorkPermitRepositoryMock;

    @Autowired
    private RadiationWorkPermitMapper radiationWorkPermitMapper;

    @Mock
    private RadiationWorkPermitService radiationWorkPermitServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restRadiationWorkPermitMockMvc;

    private RadiationWorkPermit radiationWorkPermit;

    private RadiationWorkPermit insertedRadiationWorkPermit;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static RadiationWorkPermit createEntity(EntityManager em) {
        RadiationWorkPermit radiationWorkPermit = new RadiationWorkPermit()
            .radiationSource(DEFAULT_RADIATION_SOURCE)
            .radiationType(DEFAULT_RADIATION_TYPE)
            .doseRateMicrosievertPerHour(DEFAULT_DOSE_RATE_MICROSIEVERT_PER_HOUR)
            .dosimeterRequired(DEFAULT_DOSIMETER_REQUIRED)
            .dosimeterAvailable(DEFAULT_DOSIMETER_AVAILABLE)
            .radiationSurveyCompleted(DEFAULT_RADIATION_SURVEY_COMPLETED)
            .controlledAreaEstablished(DEFAULT_CONTROLLED_AREA_ESTABLISHED)
            .radiationSafetyOfficer(DEFAULT_RADIATION_SAFETY_OFFICER)
            .emergencyPlan(DEFAULT_EMERGENCY_PLAN)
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
        radiationWorkPermit.setWorkPermit(workPermit);
        return radiationWorkPermit;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static RadiationWorkPermit createUpdatedEntity(EntityManager em) {
        RadiationWorkPermit updatedRadiationWorkPermit = new RadiationWorkPermit()
            .radiationSource(UPDATED_RADIATION_SOURCE)
            .radiationType(UPDATED_RADIATION_TYPE)
            .doseRateMicrosievertPerHour(UPDATED_DOSE_RATE_MICROSIEVERT_PER_HOUR)
            .dosimeterRequired(UPDATED_DOSIMETER_REQUIRED)
            .dosimeterAvailable(UPDATED_DOSIMETER_AVAILABLE)
            .radiationSurveyCompleted(UPDATED_RADIATION_SURVEY_COMPLETED)
            .controlledAreaEstablished(UPDATED_CONTROLLED_AREA_ESTABLISHED)
            .radiationSafetyOfficer(UPDATED_RADIATION_SAFETY_OFFICER)
            .emergencyPlan(UPDATED_EMERGENCY_PLAN)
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
        updatedRadiationWorkPermit.setWorkPermit(workPermit);
        return updatedRadiationWorkPermit;
    }

    @BeforeEach
    void initTest() {
        radiationWorkPermit = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedRadiationWorkPermit != null) {
            radiationWorkPermitRepository.delete(insertedRadiationWorkPermit);
            insertedRadiationWorkPermit = null;
        }
    }

    @Test
    @Transactional
    void createRadiationWorkPermit() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the RadiationWorkPermit
        RadiationWorkPermitDTO radiationWorkPermitDTO = radiationWorkPermitMapper.toDto(radiationWorkPermit);
        var returnedRadiationWorkPermitDTO = om.readValue(
            restRadiationWorkPermitMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(radiationWorkPermitDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            RadiationWorkPermitDTO.class
        );

        // Validate the RadiationWorkPermit in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedRadiationWorkPermit = radiationWorkPermitMapper.toEntity(returnedRadiationWorkPermitDTO);
        assertRadiationWorkPermitUpdatableFieldsEquals(
            returnedRadiationWorkPermit,
            getPersistedRadiationWorkPermit(returnedRadiationWorkPermit)
        );

        insertedRadiationWorkPermit = returnedRadiationWorkPermit;
    }

    @Test
    @Transactional
    void createRadiationWorkPermitWithExistingId() throws Exception {
        // Create the RadiationWorkPermit with an existing ID
        radiationWorkPermit.setId(1L);
        RadiationWorkPermitDTO radiationWorkPermitDTO = radiationWorkPermitMapper.toDto(radiationWorkPermit);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restRadiationWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(radiationWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        // Validate the RadiationWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkRadiationSourceIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        radiationWorkPermit.setRadiationSource(null);

        // Create the RadiationWorkPermit, which fails.
        RadiationWorkPermitDTO radiationWorkPermitDTO = radiationWorkPermitMapper.toDto(radiationWorkPermit);

        restRadiationWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(radiationWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkRadiationTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        radiationWorkPermit.setRadiationType(null);

        // Create the RadiationWorkPermit, which fails.
        RadiationWorkPermitDTO radiationWorkPermitDTO = radiationWorkPermitMapper.toDto(radiationWorkPermit);

        restRadiationWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(radiationWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDoseRateMicrosievertPerHourIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        radiationWorkPermit.setDoseRateMicrosievertPerHour(null);

        // Create the RadiationWorkPermit, which fails.
        RadiationWorkPermitDTO radiationWorkPermitDTO = radiationWorkPermitMapper.toDto(radiationWorkPermit);

        restRadiationWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(radiationWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDosimeterRequiredIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        radiationWorkPermit.setDosimeterRequired(null);

        // Create the RadiationWorkPermit, which fails.
        RadiationWorkPermitDTO radiationWorkPermitDTO = radiationWorkPermitMapper.toDto(radiationWorkPermit);

        restRadiationWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(radiationWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDosimeterAvailableIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        radiationWorkPermit.setDosimeterAvailable(null);

        // Create the RadiationWorkPermit, which fails.
        RadiationWorkPermitDTO radiationWorkPermitDTO = radiationWorkPermitMapper.toDto(radiationWorkPermit);

        restRadiationWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(radiationWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkRadiationSurveyCompletedIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        radiationWorkPermit.setRadiationSurveyCompleted(null);

        // Create the RadiationWorkPermit, which fails.
        RadiationWorkPermitDTO radiationWorkPermitDTO = radiationWorkPermitMapper.toDto(radiationWorkPermit);

        restRadiationWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(radiationWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkControlledAreaEstablishedIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        radiationWorkPermit.setControlledAreaEstablished(null);

        // Create the RadiationWorkPermit, which fails.
        RadiationWorkPermitDTO radiationWorkPermitDTO = radiationWorkPermitMapper.toDto(radiationWorkPermit);

        restRadiationWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(radiationWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkRadiationSafetyOfficerIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        radiationWorkPermit.setRadiationSafetyOfficer(null);

        // Create the RadiationWorkPermit, which fails.
        RadiationWorkPermitDTO radiationWorkPermitDTO = radiationWorkPermitMapper.toDto(radiationWorkPermit);

        restRadiationWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(radiationWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEmergencyPlanIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        radiationWorkPermit.setEmergencyPlan(null);

        // Create the RadiationWorkPermit, which fails.
        RadiationWorkPermitDTO radiationWorkPermitDTO = radiationWorkPermitMapper.toDto(radiationWorkPermit);

        restRadiationWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(radiationWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllRadiationWorkPermits() throws Exception {
        // Initialize the database
        insertedRadiationWorkPermit = radiationWorkPermitRepository.saveAndFlush(radiationWorkPermit);

        // Get all the radiationWorkPermitList
        restRadiationWorkPermitMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(radiationWorkPermit.getId().intValue())))
            .andExpect(jsonPath("$.[*].radiationSource").value(hasItem(DEFAULT_RADIATION_SOURCE)))
            .andExpect(jsonPath("$.[*].radiationType").value(hasItem(DEFAULT_RADIATION_TYPE.toString())))
            .andExpect(jsonPath("$.[*].doseRateMicrosievertPerHour").value(hasItem(sameNumber(DEFAULT_DOSE_RATE_MICROSIEVERT_PER_HOUR))))
            .andExpect(jsonPath("$.[*].dosimeterRequired").value(hasItem(DEFAULT_DOSIMETER_REQUIRED)))
            .andExpect(jsonPath("$.[*].dosimeterAvailable").value(hasItem(DEFAULT_DOSIMETER_AVAILABLE)))
            .andExpect(jsonPath("$.[*].radiationSurveyCompleted").value(hasItem(DEFAULT_RADIATION_SURVEY_COMPLETED)))
            .andExpect(jsonPath("$.[*].controlledAreaEstablished").value(hasItem(DEFAULT_CONTROLLED_AREA_ESTABLISHED)))
            .andExpect(jsonPath("$.[*].radiationSafetyOfficer").value(hasItem(DEFAULT_RADIATION_SAFETY_OFFICER)))
            .andExpect(jsonPath("$.[*].emergencyPlan").value(hasItem(DEFAULT_EMERGENCY_PLAN)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllRadiationWorkPermitsWithEagerRelationshipsIsEnabled() throws Exception {
        when(radiationWorkPermitServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restRadiationWorkPermitMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(radiationWorkPermitServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllRadiationWorkPermitsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(radiationWorkPermitServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restRadiationWorkPermitMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(radiationWorkPermitRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getRadiationWorkPermit() throws Exception {
        // Initialize the database
        insertedRadiationWorkPermit = radiationWorkPermitRepository.saveAndFlush(radiationWorkPermit);

        // Get the radiationWorkPermit
        restRadiationWorkPermitMockMvc
            .perform(get(ENTITY_API_URL_ID, radiationWorkPermit.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(radiationWorkPermit.getId().intValue()))
            .andExpect(jsonPath("$.radiationSource").value(DEFAULT_RADIATION_SOURCE))
            .andExpect(jsonPath("$.radiationType").value(DEFAULT_RADIATION_TYPE.toString()))
            .andExpect(jsonPath("$.doseRateMicrosievertPerHour").value(sameNumber(DEFAULT_DOSE_RATE_MICROSIEVERT_PER_HOUR)))
            .andExpect(jsonPath("$.dosimeterRequired").value(DEFAULT_DOSIMETER_REQUIRED))
            .andExpect(jsonPath("$.dosimeterAvailable").value(DEFAULT_DOSIMETER_AVAILABLE))
            .andExpect(jsonPath("$.radiationSurveyCompleted").value(DEFAULT_RADIATION_SURVEY_COMPLETED))
            .andExpect(jsonPath("$.controlledAreaEstablished").value(DEFAULT_CONTROLLED_AREA_ESTABLISHED))
            .andExpect(jsonPath("$.radiationSafetyOfficer").value(DEFAULT_RADIATION_SAFETY_OFFICER))
            .andExpect(jsonPath("$.emergencyPlan").value(DEFAULT_EMERGENCY_PLAN))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getNonExistingRadiationWorkPermit() throws Exception {
        // Get the radiationWorkPermit
        restRadiationWorkPermitMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingRadiationWorkPermit() throws Exception {
        // Initialize the database
        insertedRadiationWorkPermit = radiationWorkPermitRepository.saveAndFlush(radiationWorkPermit);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the radiationWorkPermit
        RadiationWorkPermit updatedRadiationWorkPermit = radiationWorkPermitRepository.findById(radiationWorkPermit.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedRadiationWorkPermit are not directly saved in db
        em.detach(updatedRadiationWorkPermit);
        updatedRadiationWorkPermit
            .radiationSource(UPDATED_RADIATION_SOURCE)
            .radiationType(UPDATED_RADIATION_TYPE)
            .doseRateMicrosievertPerHour(UPDATED_DOSE_RATE_MICROSIEVERT_PER_HOUR)
            .dosimeterRequired(UPDATED_DOSIMETER_REQUIRED)
            .dosimeterAvailable(UPDATED_DOSIMETER_AVAILABLE)
            .radiationSurveyCompleted(UPDATED_RADIATION_SURVEY_COMPLETED)
            .controlledAreaEstablished(UPDATED_CONTROLLED_AREA_ESTABLISHED)
            .radiationSafetyOfficer(UPDATED_RADIATION_SAFETY_OFFICER)
            .emergencyPlan(UPDATED_EMERGENCY_PLAN)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        RadiationWorkPermitDTO radiationWorkPermitDTO = radiationWorkPermitMapper.toDto(updatedRadiationWorkPermit);

        restRadiationWorkPermitMockMvc
            .perform(
                put(ENTITY_API_URL_ID, radiationWorkPermitDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(radiationWorkPermitDTO))
            )
            .andExpect(status().isOk());

        // Validate the RadiationWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedRadiationWorkPermitToMatchAllProperties(updatedRadiationWorkPermit);
    }

    @Test
    @Transactional
    void putNonExistingRadiationWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        radiationWorkPermit.setId(longCount.incrementAndGet());

        // Create the RadiationWorkPermit
        RadiationWorkPermitDTO radiationWorkPermitDTO = radiationWorkPermitMapper.toDto(radiationWorkPermit);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRadiationWorkPermitMockMvc
            .perform(
                put(ENTITY_API_URL_ID, radiationWorkPermitDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(radiationWorkPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RadiationWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchRadiationWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        radiationWorkPermit.setId(longCount.incrementAndGet());

        // Create the RadiationWorkPermit
        RadiationWorkPermitDTO radiationWorkPermitDTO = radiationWorkPermitMapper.toDto(radiationWorkPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRadiationWorkPermitMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(radiationWorkPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RadiationWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamRadiationWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        radiationWorkPermit.setId(longCount.incrementAndGet());

        // Create the RadiationWorkPermit
        RadiationWorkPermitDTO radiationWorkPermitDTO = radiationWorkPermitMapper.toDto(radiationWorkPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRadiationWorkPermitMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(radiationWorkPermitDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the RadiationWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateRadiationWorkPermitWithPatch() throws Exception {
        // Initialize the database
        insertedRadiationWorkPermit = radiationWorkPermitRepository.saveAndFlush(radiationWorkPermit);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the radiationWorkPermit using partial update
        RadiationWorkPermit partialUpdatedRadiationWorkPermit = new RadiationWorkPermit();
        partialUpdatedRadiationWorkPermit.setId(radiationWorkPermit.getId());

        partialUpdatedRadiationWorkPermit
            .radiationSurveyCompleted(UPDATED_RADIATION_SURVEY_COMPLETED)
            .controlledAreaEstablished(UPDATED_CONTROLLED_AREA_ESTABLISHED)
            .radiationSafetyOfficer(UPDATED_RADIATION_SAFETY_OFFICER)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restRadiationWorkPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRadiationWorkPermit.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedRadiationWorkPermit))
            )
            .andExpect(status().isOk());

        // Validate the RadiationWorkPermit in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertRadiationWorkPermitUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedRadiationWorkPermit, radiationWorkPermit),
            getPersistedRadiationWorkPermit(radiationWorkPermit)
        );
    }

    @Test
    @Transactional
    void fullUpdateRadiationWorkPermitWithPatch() throws Exception {
        // Initialize the database
        insertedRadiationWorkPermit = radiationWorkPermitRepository.saveAndFlush(radiationWorkPermit);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the radiationWorkPermit using partial update
        RadiationWorkPermit partialUpdatedRadiationWorkPermit = new RadiationWorkPermit();
        partialUpdatedRadiationWorkPermit.setId(radiationWorkPermit.getId());

        partialUpdatedRadiationWorkPermit
            .radiationSource(UPDATED_RADIATION_SOURCE)
            .radiationType(UPDATED_RADIATION_TYPE)
            .doseRateMicrosievertPerHour(UPDATED_DOSE_RATE_MICROSIEVERT_PER_HOUR)
            .dosimeterRequired(UPDATED_DOSIMETER_REQUIRED)
            .dosimeterAvailable(UPDATED_DOSIMETER_AVAILABLE)
            .radiationSurveyCompleted(UPDATED_RADIATION_SURVEY_COMPLETED)
            .controlledAreaEstablished(UPDATED_CONTROLLED_AREA_ESTABLISHED)
            .radiationSafetyOfficer(UPDATED_RADIATION_SAFETY_OFFICER)
            .emergencyPlan(UPDATED_EMERGENCY_PLAN)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restRadiationWorkPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRadiationWorkPermit.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedRadiationWorkPermit))
            )
            .andExpect(status().isOk());

        // Validate the RadiationWorkPermit in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertRadiationWorkPermitUpdatableFieldsEquals(
            partialUpdatedRadiationWorkPermit,
            getPersistedRadiationWorkPermit(partialUpdatedRadiationWorkPermit)
        );
    }

    @Test
    @Transactional
    void patchNonExistingRadiationWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        radiationWorkPermit.setId(longCount.incrementAndGet());

        // Create the RadiationWorkPermit
        RadiationWorkPermitDTO radiationWorkPermitDTO = radiationWorkPermitMapper.toDto(radiationWorkPermit);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRadiationWorkPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, radiationWorkPermitDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(radiationWorkPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RadiationWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchRadiationWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        radiationWorkPermit.setId(longCount.incrementAndGet());

        // Create the RadiationWorkPermit
        RadiationWorkPermitDTO radiationWorkPermitDTO = radiationWorkPermitMapper.toDto(radiationWorkPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRadiationWorkPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(radiationWorkPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RadiationWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamRadiationWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        radiationWorkPermit.setId(longCount.incrementAndGet());

        // Create the RadiationWorkPermit
        RadiationWorkPermitDTO radiationWorkPermitDTO = radiationWorkPermitMapper.toDto(radiationWorkPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRadiationWorkPermitMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(radiationWorkPermitDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the RadiationWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteRadiationWorkPermit() throws Exception {
        // Initialize the database
        insertedRadiationWorkPermit = radiationWorkPermitRepository.saveAndFlush(radiationWorkPermit);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the radiationWorkPermit
        restRadiationWorkPermitMockMvc
            .perform(delete(ENTITY_API_URL_ID, radiationWorkPermit.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return radiationWorkPermitRepository.count();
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

    protected RadiationWorkPermit getPersistedRadiationWorkPermit(RadiationWorkPermit radiationWorkPermit) {
        return radiationWorkPermitRepository.findById(radiationWorkPermit.getId()).orElseThrow();
    }

    protected void assertPersistedRadiationWorkPermitToMatchAllProperties(RadiationWorkPermit expectedRadiationWorkPermit) {
        assertRadiationWorkPermitAllPropertiesEquals(
            expectedRadiationWorkPermit,
            getPersistedRadiationWorkPermit(expectedRadiationWorkPermit)
        );
    }

    protected void assertPersistedRadiationWorkPermitToMatchUpdatableProperties(RadiationWorkPermit expectedRadiationWorkPermit) {
        assertRadiationWorkPermitAllUpdatablePropertiesEquals(
            expectedRadiationWorkPermit,
            getPersistedRadiationWorkPermit(expectedRadiationWorkPermit)
        );
    }
}
