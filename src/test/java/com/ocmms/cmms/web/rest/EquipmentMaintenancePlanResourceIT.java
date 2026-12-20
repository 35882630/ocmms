package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.EquipmentMaintenancePlanAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.Equipment;
import com.ocmms.cmms.domain.EquipmentMaintenancePlan;
import com.ocmms.cmms.domain.enumeration.EquipmentMaintenanceType;
import com.ocmms.cmms.domain.enumeration.MaintenanceIntervalUnit;
import com.ocmms.cmms.domain.enumeration.MaintenancePlanStatus;
import com.ocmms.cmms.domain.enumeration.MaintenanceTriggerSource;
import com.ocmms.cmms.domain.enumeration.ProjectPriority;
import com.ocmms.cmms.repository.EquipmentMaintenancePlanRepository;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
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
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link EquipmentMaintenancePlanResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class EquipmentMaintenancePlanResourceIT {

    private static final String DEFAULT_PLAN_CODE = "AAAAAAAAAA";
    private static final String UPDATED_PLAN_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_TITLE = "AAAAAAAAAA";
    private static final String UPDATED_TITLE = "BBBBBBBBBB";

    private static final EquipmentMaintenanceType DEFAULT_PLAN_TYPE = EquipmentMaintenanceType.INSPECTION;
    private static final EquipmentMaintenanceType UPDATED_PLAN_TYPE = EquipmentMaintenanceType.PREVENTIVE;

    private static final MaintenancePlanStatus DEFAULT_STATUS = MaintenancePlanStatus.DRAFT;
    private static final MaintenancePlanStatus UPDATED_STATUS = MaintenancePlanStatus.PLANNED;

    private static final MaintenanceTriggerSource DEFAULT_TRIGGER_SOURCE = MaintenanceTriggerSource.SCHEDULED;
    private static final MaintenanceTriggerSource UPDATED_TRIGGER_SOURCE = MaintenanceTriggerSource.MANUAL;

    private static final ProjectPriority DEFAULT_PRIORITY = ProjectPriority.LOW;
    private static final ProjectPriority UPDATED_PRIORITY = ProjectPriority.MEDIUM;

    private static final ZonedDateTime DEFAULT_PLANNED_START = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_PLANNED_START = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );

    private static final ZonedDateTime DEFAULT_PLANNED_FINISH = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_PLANNED_FINISH = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );

    private static final ZonedDateTime DEFAULT_TRIGGERED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_TRIGGERED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);

    private static final String DEFAULT_TRIGGER_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_TRIGGER_DESCRIPTION = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_TRIGGER_VALUE = new BigDecimal(1);
    private static final BigDecimal UPDATED_TRIGGER_VALUE = new BigDecimal(2);

    private static final BigDecimal DEFAULT_ESTIMATED_DURATION_HOURS = new BigDecimal(1);
    private static final BigDecimal UPDATED_ESTIMATED_DURATION_HOURS = new BigDecimal(2);

    private static final Integer DEFAULT_RECURRENCE_VALUE = 1;
    private static final Integer UPDATED_RECURRENCE_VALUE = 2;

    private static final MaintenanceIntervalUnit DEFAULT_RECURRENCE_UNIT = MaintenanceIntervalUnit.HOURS;
    private static final MaintenanceIntervalUnit UPDATED_RECURRENCE_UNIT = MaintenanceIntervalUnit.DAYS;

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

    private static final String ENTITY_API_URL = "/api/equipment-maintenance-plans";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private EquipmentMaintenancePlanRepository equipmentMaintenancePlanRepository;

    @Mock
    private EquipmentMaintenancePlanRepository equipmentMaintenancePlanRepositoryMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restEquipmentMaintenancePlanMockMvc;

    private EquipmentMaintenancePlan equipmentMaintenancePlan;

    private EquipmentMaintenancePlan insertedEquipmentMaintenancePlan;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EquipmentMaintenancePlan createEntity(EntityManager em) {
        EquipmentMaintenancePlan equipmentMaintenancePlan = new EquipmentMaintenancePlan()
            .planCode(DEFAULT_PLAN_CODE)
            .title(DEFAULT_TITLE)
            .planType(DEFAULT_PLAN_TYPE)
            .status(DEFAULT_STATUS)
            .triggerSource(DEFAULT_TRIGGER_SOURCE)
            .priority(DEFAULT_PRIORITY)
            .plannedStart(DEFAULT_PLANNED_START)
            .plannedFinish(DEFAULT_PLANNED_FINISH)
            .triggeredAt(DEFAULT_TRIGGERED_AT)
            .triggerDescription(DEFAULT_TRIGGER_DESCRIPTION)
            .triggerValue(DEFAULT_TRIGGER_VALUE)
            .estimatedDurationHours(DEFAULT_ESTIMATED_DURATION_HOURS)
            .recurrenceValue(DEFAULT_RECURRENCE_VALUE)
            .recurrenceUnit(DEFAULT_RECURRENCE_UNIT)
            .memo(DEFAULT_MEMO)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
        // Add required entity
        Equipment equipment;
        if (TestUtil.findAll(em, Equipment.class).isEmpty()) {
            equipment = EquipmentResourceIT.createEntity();
            em.persist(equipment);
            em.flush();
        } else {
            equipment = TestUtil.findAll(em, Equipment.class).getFirst();
        }
        equipmentMaintenancePlan.setEquipment(equipment);
        return equipmentMaintenancePlan;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EquipmentMaintenancePlan createUpdatedEntity(EntityManager em) {
        EquipmentMaintenancePlan updatedEquipmentMaintenancePlan = new EquipmentMaintenancePlan()
            .planCode(UPDATED_PLAN_CODE)
            .title(UPDATED_TITLE)
            .planType(UPDATED_PLAN_TYPE)
            .status(UPDATED_STATUS)
            .triggerSource(UPDATED_TRIGGER_SOURCE)
            .priority(UPDATED_PRIORITY)
            .plannedStart(UPDATED_PLANNED_START)
            .plannedFinish(UPDATED_PLANNED_FINISH)
            .triggeredAt(UPDATED_TRIGGERED_AT)
            .triggerDescription(UPDATED_TRIGGER_DESCRIPTION)
            .triggerValue(UPDATED_TRIGGER_VALUE)
            .estimatedDurationHours(UPDATED_ESTIMATED_DURATION_HOURS)
            .recurrenceValue(UPDATED_RECURRENCE_VALUE)
            .recurrenceUnit(UPDATED_RECURRENCE_UNIT)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        // Add required entity
        Equipment equipment;
        if (TestUtil.findAll(em, Equipment.class).isEmpty()) {
            equipment = EquipmentResourceIT.createUpdatedEntity();
            em.persist(equipment);
            em.flush();
        } else {
            equipment = TestUtil.findAll(em, Equipment.class).getFirst();
        }
        updatedEquipmentMaintenancePlan.setEquipment(equipment);
        return updatedEquipmentMaintenancePlan;
    }

    @BeforeEach
    void initTest() {
        equipmentMaintenancePlan = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedEquipmentMaintenancePlan != null) {
            equipmentMaintenancePlanRepository.delete(insertedEquipmentMaintenancePlan);
            insertedEquipmentMaintenancePlan = null;
        }
    }

    @Test
    @Transactional
    void createEquipmentMaintenancePlan() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the EquipmentMaintenancePlan
        var returnedEquipmentMaintenancePlan = om.readValue(
            restEquipmentMaintenancePlanMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(equipmentMaintenancePlan))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            EquipmentMaintenancePlan.class
        );

        // Validate the EquipmentMaintenancePlan in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertEquipmentMaintenancePlanUpdatableFieldsEquals(
            returnedEquipmentMaintenancePlan,
            getPersistedEquipmentMaintenancePlan(returnedEquipmentMaintenancePlan)
        );

        insertedEquipmentMaintenancePlan = returnedEquipmentMaintenancePlan;
    }

    @Test
    @Transactional
    void createEquipmentMaintenancePlanWithExistingId() throws Exception {
        // Create the EquipmentMaintenancePlan with an existing ID
        equipmentMaintenancePlan.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restEquipmentMaintenancePlanMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(equipmentMaintenancePlan)))
            .andExpect(status().isBadRequest());

        // Validate the EquipmentMaintenancePlan in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkPlanCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        equipmentMaintenancePlan.setPlanCode(null);

        // Create the EquipmentMaintenancePlan, which fails.

        restEquipmentMaintenancePlanMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(equipmentMaintenancePlan)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTitleIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        equipmentMaintenancePlan.setTitle(null);

        // Create the EquipmentMaintenancePlan, which fails.

        restEquipmentMaintenancePlanMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(equipmentMaintenancePlan)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPlanTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        equipmentMaintenancePlan.setPlanType(null);

        // Create the EquipmentMaintenancePlan, which fails.

        restEquipmentMaintenancePlanMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(equipmentMaintenancePlan)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        equipmentMaintenancePlan.setStatus(null);

        // Create the EquipmentMaintenancePlan, which fails.

        restEquipmentMaintenancePlanMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(equipmentMaintenancePlan)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTriggerSourceIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        equipmentMaintenancePlan.setTriggerSource(null);

        // Create the EquipmentMaintenancePlan, which fails.

        restEquipmentMaintenancePlanMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(equipmentMaintenancePlan)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPriorityIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        equipmentMaintenancePlan.setPriority(null);

        // Create the EquipmentMaintenancePlan, which fails.

        restEquipmentMaintenancePlanMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(equipmentMaintenancePlan)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPlannedStartIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        equipmentMaintenancePlan.setPlannedStart(null);

        // Create the EquipmentMaintenancePlan, which fails.

        restEquipmentMaintenancePlanMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(equipmentMaintenancePlan)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllEquipmentMaintenancePlans() throws Exception {
        // Initialize the database
        insertedEquipmentMaintenancePlan = equipmentMaintenancePlanRepository.saveAndFlush(equipmentMaintenancePlan);

        // Get all the equipmentMaintenancePlanList
        restEquipmentMaintenancePlanMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(equipmentMaintenancePlan.getId().intValue())))
            .andExpect(jsonPath("$.[*].planCode").value(hasItem(DEFAULT_PLAN_CODE)))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].planType").value(hasItem(DEFAULT_PLAN_TYPE.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].triggerSource").value(hasItem(DEFAULT_TRIGGER_SOURCE.toString())))
            .andExpect(jsonPath("$.[*].priority").value(hasItem(DEFAULT_PRIORITY.toString())))
            .andExpect(jsonPath("$.[*].plannedStart").value(hasItem(sameInstant(DEFAULT_PLANNED_START))))
            .andExpect(jsonPath("$.[*].plannedFinish").value(hasItem(sameInstant(DEFAULT_PLANNED_FINISH))))
            .andExpect(jsonPath("$.[*].triggeredAt").value(hasItem(sameInstant(DEFAULT_TRIGGERED_AT))))
            .andExpect(jsonPath("$.[*].triggerDescription").value(hasItem(DEFAULT_TRIGGER_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].triggerValue").value(hasItem(sameNumber(DEFAULT_TRIGGER_VALUE))))
            .andExpect(jsonPath("$.[*].estimatedDurationHours").value(hasItem(sameNumber(DEFAULT_ESTIMATED_DURATION_HOURS))))
            .andExpect(jsonPath("$.[*].recurrenceValue").value(hasItem(DEFAULT_RECURRENCE_VALUE)))
            .andExpect(jsonPath("$.[*].recurrenceUnit").value(hasItem(DEFAULT_RECURRENCE_UNIT.toString())))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllEquipmentMaintenancePlansWithEagerRelationshipsIsEnabled() throws Exception {
        when(equipmentMaintenancePlanRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restEquipmentMaintenancePlanMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(equipmentMaintenancePlanRepositoryMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllEquipmentMaintenancePlansWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(equipmentMaintenancePlanRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restEquipmentMaintenancePlanMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(equipmentMaintenancePlanRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getEquipmentMaintenancePlan() throws Exception {
        // Initialize the database
        insertedEquipmentMaintenancePlan = equipmentMaintenancePlanRepository.saveAndFlush(equipmentMaintenancePlan);

        // Get the equipmentMaintenancePlan
        restEquipmentMaintenancePlanMockMvc
            .perform(get(ENTITY_API_URL_ID, equipmentMaintenancePlan.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(equipmentMaintenancePlan.getId().intValue()))
            .andExpect(jsonPath("$.planCode").value(DEFAULT_PLAN_CODE))
            .andExpect(jsonPath("$.title").value(DEFAULT_TITLE))
            .andExpect(jsonPath("$.planType").value(DEFAULT_PLAN_TYPE.toString()))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.triggerSource").value(DEFAULT_TRIGGER_SOURCE.toString()))
            .andExpect(jsonPath("$.priority").value(DEFAULT_PRIORITY.toString()))
            .andExpect(jsonPath("$.plannedStart").value(sameInstant(DEFAULT_PLANNED_START)))
            .andExpect(jsonPath("$.plannedFinish").value(sameInstant(DEFAULT_PLANNED_FINISH)))
            .andExpect(jsonPath("$.triggeredAt").value(sameInstant(DEFAULT_TRIGGERED_AT)))
            .andExpect(jsonPath("$.triggerDescription").value(DEFAULT_TRIGGER_DESCRIPTION))
            .andExpect(jsonPath("$.triggerValue").value(sameNumber(DEFAULT_TRIGGER_VALUE)))
            .andExpect(jsonPath("$.estimatedDurationHours").value(sameNumber(DEFAULT_ESTIMATED_DURATION_HOURS)))
            .andExpect(jsonPath("$.recurrenceValue").value(DEFAULT_RECURRENCE_VALUE))
            .andExpect(jsonPath("$.recurrenceUnit").value(DEFAULT_RECURRENCE_UNIT.toString()))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getNonExistingEquipmentMaintenancePlan() throws Exception {
        // Get the equipmentMaintenancePlan
        restEquipmentMaintenancePlanMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingEquipmentMaintenancePlan() throws Exception {
        // Initialize the database
        insertedEquipmentMaintenancePlan = equipmentMaintenancePlanRepository.saveAndFlush(equipmentMaintenancePlan);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the equipmentMaintenancePlan
        EquipmentMaintenancePlan updatedEquipmentMaintenancePlan = equipmentMaintenancePlanRepository
            .findById(equipmentMaintenancePlan.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedEquipmentMaintenancePlan are not directly saved in db
        em.detach(updatedEquipmentMaintenancePlan);
        updatedEquipmentMaintenancePlan
            .planCode(UPDATED_PLAN_CODE)
            .title(UPDATED_TITLE)
            .planType(UPDATED_PLAN_TYPE)
            .status(UPDATED_STATUS)
            .triggerSource(UPDATED_TRIGGER_SOURCE)
            .priority(UPDATED_PRIORITY)
            .plannedStart(UPDATED_PLANNED_START)
            .plannedFinish(UPDATED_PLANNED_FINISH)
            .triggeredAt(UPDATED_TRIGGERED_AT)
            .triggerDescription(UPDATED_TRIGGER_DESCRIPTION)
            .triggerValue(UPDATED_TRIGGER_VALUE)
            .estimatedDurationHours(UPDATED_ESTIMATED_DURATION_HOURS)
            .recurrenceValue(UPDATED_RECURRENCE_VALUE)
            .recurrenceUnit(UPDATED_RECURRENCE_UNIT)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restEquipmentMaintenancePlanMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedEquipmentMaintenancePlan.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedEquipmentMaintenancePlan))
            )
            .andExpect(status().isOk());

        // Validate the EquipmentMaintenancePlan in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedEquipmentMaintenancePlanToMatchAllProperties(updatedEquipmentMaintenancePlan);
    }

    @Test
    @Transactional
    void putNonExistingEquipmentMaintenancePlan() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipmentMaintenancePlan.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEquipmentMaintenancePlanMockMvc
            .perform(
                put(ENTITY_API_URL_ID, equipmentMaintenancePlan.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(equipmentMaintenancePlan))
            )
            .andExpect(status().isBadRequest());

        // Validate the EquipmentMaintenancePlan in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchEquipmentMaintenancePlan() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipmentMaintenancePlan.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEquipmentMaintenancePlanMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(equipmentMaintenancePlan))
            )
            .andExpect(status().isBadRequest());

        // Validate the EquipmentMaintenancePlan in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamEquipmentMaintenancePlan() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipmentMaintenancePlan.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEquipmentMaintenancePlanMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(equipmentMaintenancePlan)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the EquipmentMaintenancePlan in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateEquipmentMaintenancePlanWithPatch() throws Exception {
        // Initialize the database
        insertedEquipmentMaintenancePlan = equipmentMaintenancePlanRepository.saveAndFlush(equipmentMaintenancePlan);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the equipmentMaintenancePlan using partial update
        EquipmentMaintenancePlan partialUpdatedEquipmentMaintenancePlan = new EquipmentMaintenancePlan();
        partialUpdatedEquipmentMaintenancePlan.setId(equipmentMaintenancePlan.getId());

        partialUpdatedEquipmentMaintenancePlan
            .planCode(UPDATED_PLAN_CODE)
            .triggerSource(UPDATED_TRIGGER_SOURCE)
            .triggeredAt(UPDATED_TRIGGERED_AT)
            .recurrenceUnit(UPDATED_RECURRENCE_UNIT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restEquipmentMaintenancePlanMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEquipmentMaintenancePlan.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEquipmentMaintenancePlan))
            )
            .andExpect(status().isOk());

        // Validate the EquipmentMaintenancePlan in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEquipmentMaintenancePlanUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedEquipmentMaintenancePlan, equipmentMaintenancePlan),
            getPersistedEquipmentMaintenancePlan(equipmentMaintenancePlan)
        );
    }

    @Test
    @Transactional
    void fullUpdateEquipmentMaintenancePlanWithPatch() throws Exception {
        // Initialize the database
        insertedEquipmentMaintenancePlan = equipmentMaintenancePlanRepository.saveAndFlush(equipmentMaintenancePlan);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the equipmentMaintenancePlan using partial update
        EquipmentMaintenancePlan partialUpdatedEquipmentMaintenancePlan = new EquipmentMaintenancePlan();
        partialUpdatedEquipmentMaintenancePlan.setId(equipmentMaintenancePlan.getId());

        partialUpdatedEquipmentMaintenancePlan
            .planCode(UPDATED_PLAN_CODE)
            .title(UPDATED_TITLE)
            .planType(UPDATED_PLAN_TYPE)
            .status(UPDATED_STATUS)
            .triggerSource(UPDATED_TRIGGER_SOURCE)
            .priority(UPDATED_PRIORITY)
            .plannedStart(UPDATED_PLANNED_START)
            .plannedFinish(UPDATED_PLANNED_FINISH)
            .triggeredAt(UPDATED_TRIGGERED_AT)
            .triggerDescription(UPDATED_TRIGGER_DESCRIPTION)
            .triggerValue(UPDATED_TRIGGER_VALUE)
            .estimatedDurationHours(UPDATED_ESTIMATED_DURATION_HOURS)
            .recurrenceValue(UPDATED_RECURRENCE_VALUE)
            .recurrenceUnit(UPDATED_RECURRENCE_UNIT)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restEquipmentMaintenancePlanMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEquipmentMaintenancePlan.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEquipmentMaintenancePlan))
            )
            .andExpect(status().isOk());

        // Validate the EquipmentMaintenancePlan in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEquipmentMaintenancePlanUpdatableFieldsEquals(
            partialUpdatedEquipmentMaintenancePlan,
            getPersistedEquipmentMaintenancePlan(partialUpdatedEquipmentMaintenancePlan)
        );
    }

    @Test
    @Transactional
    void patchNonExistingEquipmentMaintenancePlan() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipmentMaintenancePlan.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEquipmentMaintenancePlanMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, equipmentMaintenancePlan.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(equipmentMaintenancePlan))
            )
            .andExpect(status().isBadRequest());

        // Validate the EquipmentMaintenancePlan in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchEquipmentMaintenancePlan() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipmentMaintenancePlan.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEquipmentMaintenancePlanMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(equipmentMaintenancePlan))
            )
            .andExpect(status().isBadRequest());

        // Validate the EquipmentMaintenancePlan in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamEquipmentMaintenancePlan() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipmentMaintenancePlan.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEquipmentMaintenancePlanMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(equipmentMaintenancePlan))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the EquipmentMaintenancePlan in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteEquipmentMaintenancePlan() throws Exception {
        // Initialize the database
        insertedEquipmentMaintenancePlan = equipmentMaintenancePlanRepository.saveAndFlush(equipmentMaintenancePlan);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the equipmentMaintenancePlan
        restEquipmentMaintenancePlanMockMvc
            .perform(delete(ENTITY_API_URL_ID, equipmentMaintenancePlan.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return equipmentMaintenancePlanRepository.count();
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

    protected EquipmentMaintenancePlan getPersistedEquipmentMaintenancePlan(EquipmentMaintenancePlan equipmentMaintenancePlan) {
        return equipmentMaintenancePlanRepository.findById(equipmentMaintenancePlan.getId()).orElseThrow();
    }

    protected void assertPersistedEquipmentMaintenancePlanToMatchAllProperties(EquipmentMaintenancePlan expectedEquipmentMaintenancePlan) {
        assertEquipmentMaintenancePlanAllPropertiesEquals(
            expectedEquipmentMaintenancePlan,
            getPersistedEquipmentMaintenancePlan(expectedEquipmentMaintenancePlan)
        );
    }

    protected void assertPersistedEquipmentMaintenancePlanToMatchUpdatableProperties(
        EquipmentMaintenancePlan expectedEquipmentMaintenancePlan
    ) {
        assertEquipmentMaintenancePlanAllUpdatablePropertiesEquals(
            expectedEquipmentMaintenancePlan,
            getPersistedEquipmentMaintenancePlan(expectedEquipmentMaintenancePlan)
        );
    }
}
