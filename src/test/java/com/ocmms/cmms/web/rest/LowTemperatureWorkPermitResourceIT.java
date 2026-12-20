package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.LowTemperatureWorkPermitAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.LowTemperatureWorkPermit;
import com.ocmms.cmms.domain.WorkPermit;
import com.ocmms.cmms.repository.LowTemperatureWorkPermitRepository;
import com.ocmms.cmms.service.LowTemperatureWorkPermitService;
import com.ocmms.cmms.service.dto.LowTemperatureWorkPermitDTO;
import com.ocmms.cmms.service.mapper.LowTemperatureWorkPermitMapper;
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
 * Integration tests for the {@link LowTemperatureWorkPermitResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class LowTemperatureWorkPermitResourceIT {

    private static final BigDecimal DEFAULT_WORK_TEMPERATURE_CELSIUS = new BigDecimal(1);
    private static final BigDecimal UPDATED_WORK_TEMPERATURE_CELSIUS = new BigDecimal(2);

    private static final Integer DEFAULT_EXPOSURE_DURATION_MINUTES = 1;
    private static final Integer UPDATED_EXPOSURE_DURATION_MINUTES = 2;

    private static final Boolean DEFAULT_THERMAL_PROTECTION_AVAILABLE = false;
    private static final Boolean UPDATED_THERMAL_PROTECTION_AVAILABLE = true;

    private static final String DEFAULT_WARM_UP_BREAK_PLAN = "AAAAAAAAAA";
    private static final String UPDATED_WARM_UP_BREAK_PLAN = "BBBBBBBBBB";

    private static final String DEFAULT_EMERGENCY_WARMING_PLAN = "AAAAAAAAAA";
    private static final String UPDATED_EMERGENCY_WARMING_PLAN = "BBBBBBBBBB";

    private static final Boolean DEFAULT_BUDDY_SYSTEM_REQUIRED = false;
    private static final Boolean UPDATED_BUDDY_SYSTEM_REQUIRED = true;

    private static final Boolean DEFAULT_BUDDY_ASSIGNED = false;
    private static final Boolean UPDATED_BUDDY_ASSIGNED = true;

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/low-temperature-work-permits";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private LowTemperatureWorkPermitRepository lowTemperatureWorkPermitRepository;

    @Mock
    private LowTemperatureWorkPermitRepository lowTemperatureWorkPermitRepositoryMock;

    @Autowired
    private LowTemperatureWorkPermitMapper lowTemperatureWorkPermitMapper;

    @Mock
    private LowTemperatureWorkPermitService lowTemperatureWorkPermitServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restLowTemperatureWorkPermitMockMvc;

    private LowTemperatureWorkPermit lowTemperatureWorkPermit;

    private LowTemperatureWorkPermit insertedLowTemperatureWorkPermit;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static LowTemperatureWorkPermit createEntity(EntityManager em) {
        LowTemperatureWorkPermit lowTemperatureWorkPermit = new LowTemperatureWorkPermit()
            .workTemperatureCelsius(DEFAULT_WORK_TEMPERATURE_CELSIUS)
            .exposureDurationMinutes(DEFAULT_EXPOSURE_DURATION_MINUTES)
            .thermalProtectionAvailable(DEFAULT_THERMAL_PROTECTION_AVAILABLE)
            .warmUpBreakPlan(DEFAULT_WARM_UP_BREAK_PLAN)
            .emergencyWarmingPlan(DEFAULT_EMERGENCY_WARMING_PLAN)
            .buddySystemRequired(DEFAULT_BUDDY_SYSTEM_REQUIRED)
            .buddyAssigned(DEFAULT_BUDDY_ASSIGNED)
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
        lowTemperatureWorkPermit.setWorkPermit(workPermit);
        return lowTemperatureWorkPermit;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static LowTemperatureWorkPermit createUpdatedEntity(EntityManager em) {
        LowTemperatureWorkPermit updatedLowTemperatureWorkPermit = new LowTemperatureWorkPermit()
            .workTemperatureCelsius(UPDATED_WORK_TEMPERATURE_CELSIUS)
            .exposureDurationMinutes(UPDATED_EXPOSURE_DURATION_MINUTES)
            .thermalProtectionAvailable(UPDATED_THERMAL_PROTECTION_AVAILABLE)
            .warmUpBreakPlan(UPDATED_WARM_UP_BREAK_PLAN)
            .emergencyWarmingPlan(UPDATED_EMERGENCY_WARMING_PLAN)
            .buddySystemRequired(UPDATED_BUDDY_SYSTEM_REQUIRED)
            .buddyAssigned(UPDATED_BUDDY_ASSIGNED)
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
        updatedLowTemperatureWorkPermit.setWorkPermit(workPermit);
        return updatedLowTemperatureWorkPermit;
    }

    @BeforeEach
    void initTest() {
        lowTemperatureWorkPermit = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedLowTemperatureWorkPermit != null) {
            lowTemperatureWorkPermitRepository.delete(insertedLowTemperatureWorkPermit);
            insertedLowTemperatureWorkPermit = null;
        }
    }

    @Test
    @Transactional
    void createLowTemperatureWorkPermit() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the LowTemperatureWorkPermit
        LowTemperatureWorkPermitDTO lowTemperatureWorkPermitDTO = lowTemperatureWorkPermitMapper.toDto(lowTemperatureWorkPermit);
        var returnedLowTemperatureWorkPermitDTO = om.readValue(
            restLowTemperatureWorkPermitMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(lowTemperatureWorkPermitDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            LowTemperatureWorkPermitDTO.class
        );

        // Validate the LowTemperatureWorkPermit in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedLowTemperatureWorkPermit = lowTemperatureWorkPermitMapper.toEntity(returnedLowTemperatureWorkPermitDTO);
        assertLowTemperatureWorkPermitUpdatableFieldsEquals(
            returnedLowTemperatureWorkPermit,
            getPersistedLowTemperatureWorkPermit(returnedLowTemperatureWorkPermit)
        );

        insertedLowTemperatureWorkPermit = returnedLowTemperatureWorkPermit;
    }

    @Test
    @Transactional
    void createLowTemperatureWorkPermitWithExistingId() throws Exception {
        // Create the LowTemperatureWorkPermit with an existing ID
        lowTemperatureWorkPermit.setId(1L);
        LowTemperatureWorkPermitDTO lowTemperatureWorkPermitDTO = lowTemperatureWorkPermitMapper.toDto(lowTemperatureWorkPermit);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restLowTemperatureWorkPermitMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(lowTemperatureWorkPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LowTemperatureWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkWorkTemperatureCelsiusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        lowTemperatureWorkPermit.setWorkTemperatureCelsius(null);

        // Create the LowTemperatureWorkPermit, which fails.
        LowTemperatureWorkPermitDTO lowTemperatureWorkPermitDTO = lowTemperatureWorkPermitMapper.toDto(lowTemperatureWorkPermit);

        restLowTemperatureWorkPermitMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(lowTemperatureWorkPermitDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkExposureDurationMinutesIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        lowTemperatureWorkPermit.setExposureDurationMinutes(null);

        // Create the LowTemperatureWorkPermit, which fails.
        LowTemperatureWorkPermitDTO lowTemperatureWorkPermitDTO = lowTemperatureWorkPermitMapper.toDto(lowTemperatureWorkPermit);

        restLowTemperatureWorkPermitMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(lowTemperatureWorkPermitDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkThermalProtectionAvailableIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        lowTemperatureWorkPermit.setThermalProtectionAvailable(null);

        // Create the LowTemperatureWorkPermit, which fails.
        LowTemperatureWorkPermitDTO lowTemperatureWorkPermitDTO = lowTemperatureWorkPermitMapper.toDto(lowTemperatureWorkPermit);

        restLowTemperatureWorkPermitMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(lowTemperatureWorkPermitDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkWarmUpBreakPlanIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        lowTemperatureWorkPermit.setWarmUpBreakPlan(null);

        // Create the LowTemperatureWorkPermit, which fails.
        LowTemperatureWorkPermitDTO lowTemperatureWorkPermitDTO = lowTemperatureWorkPermitMapper.toDto(lowTemperatureWorkPermit);

        restLowTemperatureWorkPermitMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(lowTemperatureWorkPermitDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEmergencyWarmingPlanIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        lowTemperatureWorkPermit.setEmergencyWarmingPlan(null);

        // Create the LowTemperatureWorkPermit, which fails.
        LowTemperatureWorkPermitDTO lowTemperatureWorkPermitDTO = lowTemperatureWorkPermitMapper.toDto(lowTemperatureWorkPermit);

        restLowTemperatureWorkPermitMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(lowTemperatureWorkPermitDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkBuddySystemRequiredIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        lowTemperatureWorkPermit.setBuddySystemRequired(null);

        // Create the LowTemperatureWorkPermit, which fails.
        LowTemperatureWorkPermitDTO lowTemperatureWorkPermitDTO = lowTemperatureWorkPermitMapper.toDto(lowTemperatureWorkPermit);

        restLowTemperatureWorkPermitMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(lowTemperatureWorkPermitDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkBuddyAssignedIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        lowTemperatureWorkPermit.setBuddyAssigned(null);

        // Create the LowTemperatureWorkPermit, which fails.
        LowTemperatureWorkPermitDTO lowTemperatureWorkPermitDTO = lowTemperatureWorkPermitMapper.toDto(lowTemperatureWorkPermit);

        restLowTemperatureWorkPermitMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(lowTemperatureWorkPermitDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllLowTemperatureWorkPermits() throws Exception {
        // Initialize the database
        insertedLowTemperatureWorkPermit = lowTemperatureWorkPermitRepository.saveAndFlush(lowTemperatureWorkPermit);

        // Get all the lowTemperatureWorkPermitList
        restLowTemperatureWorkPermitMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(lowTemperatureWorkPermit.getId().intValue())))
            .andExpect(jsonPath("$.[*].workTemperatureCelsius").value(hasItem(sameNumber(DEFAULT_WORK_TEMPERATURE_CELSIUS))))
            .andExpect(jsonPath("$.[*].exposureDurationMinutes").value(hasItem(DEFAULT_EXPOSURE_DURATION_MINUTES)))
            .andExpect(jsonPath("$.[*].thermalProtectionAvailable").value(hasItem(DEFAULT_THERMAL_PROTECTION_AVAILABLE)))
            .andExpect(jsonPath("$.[*].warmUpBreakPlan").value(hasItem(DEFAULT_WARM_UP_BREAK_PLAN)))
            .andExpect(jsonPath("$.[*].emergencyWarmingPlan").value(hasItem(DEFAULT_EMERGENCY_WARMING_PLAN)))
            .andExpect(jsonPath("$.[*].buddySystemRequired").value(hasItem(DEFAULT_BUDDY_SYSTEM_REQUIRED)))
            .andExpect(jsonPath("$.[*].buddyAssigned").value(hasItem(DEFAULT_BUDDY_ASSIGNED)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllLowTemperatureWorkPermitsWithEagerRelationshipsIsEnabled() throws Exception {
        when(lowTemperatureWorkPermitServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restLowTemperatureWorkPermitMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(lowTemperatureWorkPermitServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllLowTemperatureWorkPermitsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(lowTemperatureWorkPermitServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restLowTemperatureWorkPermitMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(lowTemperatureWorkPermitRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getLowTemperatureWorkPermit() throws Exception {
        // Initialize the database
        insertedLowTemperatureWorkPermit = lowTemperatureWorkPermitRepository.saveAndFlush(lowTemperatureWorkPermit);

        // Get the lowTemperatureWorkPermit
        restLowTemperatureWorkPermitMockMvc
            .perform(get(ENTITY_API_URL_ID, lowTemperatureWorkPermit.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(lowTemperatureWorkPermit.getId().intValue()))
            .andExpect(jsonPath("$.workTemperatureCelsius").value(sameNumber(DEFAULT_WORK_TEMPERATURE_CELSIUS)))
            .andExpect(jsonPath("$.exposureDurationMinutes").value(DEFAULT_EXPOSURE_DURATION_MINUTES))
            .andExpect(jsonPath("$.thermalProtectionAvailable").value(DEFAULT_THERMAL_PROTECTION_AVAILABLE))
            .andExpect(jsonPath("$.warmUpBreakPlan").value(DEFAULT_WARM_UP_BREAK_PLAN))
            .andExpect(jsonPath("$.emergencyWarmingPlan").value(DEFAULT_EMERGENCY_WARMING_PLAN))
            .andExpect(jsonPath("$.buddySystemRequired").value(DEFAULT_BUDDY_SYSTEM_REQUIRED))
            .andExpect(jsonPath("$.buddyAssigned").value(DEFAULT_BUDDY_ASSIGNED))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getNonExistingLowTemperatureWorkPermit() throws Exception {
        // Get the lowTemperatureWorkPermit
        restLowTemperatureWorkPermitMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingLowTemperatureWorkPermit() throws Exception {
        // Initialize the database
        insertedLowTemperatureWorkPermit = lowTemperatureWorkPermitRepository.saveAndFlush(lowTemperatureWorkPermit);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the lowTemperatureWorkPermit
        LowTemperatureWorkPermit updatedLowTemperatureWorkPermit = lowTemperatureWorkPermitRepository
            .findById(lowTemperatureWorkPermit.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedLowTemperatureWorkPermit are not directly saved in db
        em.detach(updatedLowTemperatureWorkPermit);
        updatedLowTemperatureWorkPermit
            .workTemperatureCelsius(UPDATED_WORK_TEMPERATURE_CELSIUS)
            .exposureDurationMinutes(UPDATED_EXPOSURE_DURATION_MINUTES)
            .thermalProtectionAvailable(UPDATED_THERMAL_PROTECTION_AVAILABLE)
            .warmUpBreakPlan(UPDATED_WARM_UP_BREAK_PLAN)
            .emergencyWarmingPlan(UPDATED_EMERGENCY_WARMING_PLAN)
            .buddySystemRequired(UPDATED_BUDDY_SYSTEM_REQUIRED)
            .buddyAssigned(UPDATED_BUDDY_ASSIGNED)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        LowTemperatureWorkPermitDTO lowTemperatureWorkPermitDTO = lowTemperatureWorkPermitMapper.toDto(updatedLowTemperatureWorkPermit);

        restLowTemperatureWorkPermitMockMvc
            .perform(
                put(ENTITY_API_URL_ID, lowTemperatureWorkPermitDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(lowTemperatureWorkPermitDTO))
            )
            .andExpect(status().isOk());

        // Validate the LowTemperatureWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedLowTemperatureWorkPermitToMatchAllProperties(updatedLowTemperatureWorkPermit);
    }

    @Test
    @Transactional
    void putNonExistingLowTemperatureWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lowTemperatureWorkPermit.setId(longCount.incrementAndGet());

        // Create the LowTemperatureWorkPermit
        LowTemperatureWorkPermitDTO lowTemperatureWorkPermitDTO = lowTemperatureWorkPermitMapper.toDto(lowTemperatureWorkPermit);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restLowTemperatureWorkPermitMockMvc
            .perform(
                put(ENTITY_API_URL_ID, lowTemperatureWorkPermitDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(lowTemperatureWorkPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LowTemperatureWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchLowTemperatureWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lowTemperatureWorkPermit.setId(longCount.incrementAndGet());

        // Create the LowTemperatureWorkPermit
        LowTemperatureWorkPermitDTO lowTemperatureWorkPermitDTO = lowTemperatureWorkPermitMapper.toDto(lowTemperatureWorkPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLowTemperatureWorkPermitMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(lowTemperatureWorkPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LowTemperatureWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamLowTemperatureWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lowTemperatureWorkPermit.setId(longCount.incrementAndGet());

        // Create the LowTemperatureWorkPermit
        LowTemperatureWorkPermitDTO lowTemperatureWorkPermitDTO = lowTemperatureWorkPermitMapper.toDto(lowTemperatureWorkPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLowTemperatureWorkPermitMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(lowTemperatureWorkPermitDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the LowTemperatureWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateLowTemperatureWorkPermitWithPatch() throws Exception {
        // Initialize the database
        insertedLowTemperatureWorkPermit = lowTemperatureWorkPermitRepository.saveAndFlush(lowTemperatureWorkPermit);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the lowTemperatureWorkPermit using partial update
        LowTemperatureWorkPermit partialUpdatedLowTemperatureWorkPermit = new LowTemperatureWorkPermit();
        partialUpdatedLowTemperatureWorkPermit.setId(lowTemperatureWorkPermit.getId());

        partialUpdatedLowTemperatureWorkPermit
            .exposureDurationMinutes(UPDATED_EXPOSURE_DURATION_MINUTES)
            .thermalProtectionAvailable(UPDATED_THERMAL_PROTECTION_AVAILABLE)
            .warmUpBreakPlan(UPDATED_WARM_UP_BREAK_PLAN)
            .buddySystemRequired(UPDATED_BUDDY_SYSTEM_REQUIRED)
            .buddyAssigned(UPDATED_BUDDY_ASSIGNED)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restLowTemperatureWorkPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedLowTemperatureWorkPermit.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedLowTemperatureWorkPermit))
            )
            .andExpect(status().isOk());

        // Validate the LowTemperatureWorkPermit in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertLowTemperatureWorkPermitUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedLowTemperatureWorkPermit, lowTemperatureWorkPermit),
            getPersistedLowTemperatureWorkPermit(lowTemperatureWorkPermit)
        );
    }

    @Test
    @Transactional
    void fullUpdateLowTemperatureWorkPermitWithPatch() throws Exception {
        // Initialize the database
        insertedLowTemperatureWorkPermit = lowTemperatureWorkPermitRepository.saveAndFlush(lowTemperatureWorkPermit);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the lowTemperatureWorkPermit using partial update
        LowTemperatureWorkPermit partialUpdatedLowTemperatureWorkPermit = new LowTemperatureWorkPermit();
        partialUpdatedLowTemperatureWorkPermit.setId(lowTemperatureWorkPermit.getId());

        partialUpdatedLowTemperatureWorkPermit
            .workTemperatureCelsius(UPDATED_WORK_TEMPERATURE_CELSIUS)
            .exposureDurationMinutes(UPDATED_EXPOSURE_DURATION_MINUTES)
            .thermalProtectionAvailable(UPDATED_THERMAL_PROTECTION_AVAILABLE)
            .warmUpBreakPlan(UPDATED_WARM_UP_BREAK_PLAN)
            .emergencyWarmingPlan(UPDATED_EMERGENCY_WARMING_PLAN)
            .buddySystemRequired(UPDATED_BUDDY_SYSTEM_REQUIRED)
            .buddyAssigned(UPDATED_BUDDY_ASSIGNED)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restLowTemperatureWorkPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedLowTemperatureWorkPermit.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedLowTemperatureWorkPermit))
            )
            .andExpect(status().isOk());

        // Validate the LowTemperatureWorkPermit in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertLowTemperatureWorkPermitUpdatableFieldsEquals(
            partialUpdatedLowTemperatureWorkPermit,
            getPersistedLowTemperatureWorkPermit(partialUpdatedLowTemperatureWorkPermit)
        );
    }

    @Test
    @Transactional
    void patchNonExistingLowTemperatureWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lowTemperatureWorkPermit.setId(longCount.incrementAndGet());

        // Create the LowTemperatureWorkPermit
        LowTemperatureWorkPermitDTO lowTemperatureWorkPermitDTO = lowTemperatureWorkPermitMapper.toDto(lowTemperatureWorkPermit);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restLowTemperatureWorkPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, lowTemperatureWorkPermitDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(lowTemperatureWorkPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LowTemperatureWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchLowTemperatureWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lowTemperatureWorkPermit.setId(longCount.incrementAndGet());

        // Create the LowTemperatureWorkPermit
        LowTemperatureWorkPermitDTO lowTemperatureWorkPermitDTO = lowTemperatureWorkPermitMapper.toDto(lowTemperatureWorkPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLowTemperatureWorkPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(lowTemperatureWorkPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LowTemperatureWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamLowTemperatureWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lowTemperatureWorkPermit.setId(longCount.incrementAndGet());

        // Create the LowTemperatureWorkPermit
        LowTemperatureWorkPermitDTO lowTemperatureWorkPermitDTO = lowTemperatureWorkPermitMapper.toDto(lowTemperatureWorkPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLowTemperatureWorkPermitMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(lowTemperatureWorkPermitDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the LowTemperatureWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteLowTemperatureWorkPermit() throws Exception {
        // Initialize the database
        insertedLowTemperatureWorkPermit = lowTemperatureWorkPermitRepository.saveAndFlush(lowTemperatureWorkPermit);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the lowTemperatureWorkPermit
        restLowTemperatureWorkPermitMockMvc
            .perform(delete(ENTITY_API_URL_ID, lowTemperatureWorkPermit.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return lowTemperatureWorkPermitRepository.count();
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

    protected LowTemperatureWorkPermit getPersistedLowTemperatureWorkPermit(LowTemperatureWorkPermit lowTemperatureWorkPermit) {
        return lowTemperatureWorkPermitRepository.findById(lowTemperatureWorkPermit.getId()).orElseThrow();
    }

    protected void assertPersistedLowTemperatureWorkPermitToMatchAllProperties(LowTemperatureWorkPermit expectedLowTemperatureWorkPermit) {
        assertLowTemperatureWorkPermitAllPropertiesEquals(
            expectedLowTemperatureWorkPermit,
            getPersistedLowTemperatureWorkPermit(expectedLowTemperatureWorkPermit)
        );
    }

    protected void assertPersistedLowTemperatureWorkPermitToMatchUpdatableProperties(
        LowTemperatureWorkPermit expectedLowTemperatureWorkPermit
    ) {
        assertLowTemperatureWorkPermitAllUpdatablePropertiesEquals(
            expectedLowTemperatureWorkPermit,
            getPersistedLowTemperatureWorkPermit(expectedLowTemperatureWorkPermit)
        );
    }
}
