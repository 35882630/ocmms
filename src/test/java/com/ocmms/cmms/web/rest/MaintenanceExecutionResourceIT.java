package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.MaintenanceExecutionAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.EquipmentMaintenancePlan;
import com.ocmms.cmms.domain.MaintenanceExecution;
import com.ocmms.cmms.domain.enumeration.MaintenanceExecutionStatus;
import com.ocmms.cmms.domain.enumeration.MaintenanceResultStatus;
import com.ocmms.cmms.repository.MaintenanceExecutionRepository;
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
 * Integration tests for the {@link MaintenanceExecutionResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class MaintenanceExecutionResourceIT {

    private static final String DEFAULT_EXECUTION_CODE = "AAAAAAAAAA";
    private static final String UPDATED_EXECUTION_CODE = "BBBBBBBBBB";

    private static final MaintenanceExecutionStatus DEFAULT_STATUS = MaintenanceExecutionStatus.NOT_STARTED;
    private static final MaintenanceExecutionStatus UPDATED_STATUS = MaintenanceExecutionStatus.IN_PROGRESS;

    private static final MaintenanceResultStatus DEFAULT_RESULT = MaintenanceResultStatus.PASS;
    private static final MaintenanceResultStatus UPDATED_RESULT = MaintenanceResultStatus.FAIL;

    private static final ZonedDateTime DEFAULT_ACTUAL_START = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_ACTUAL_START = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_ACTUAL_FINISH = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_ACTUAL_FINISH = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );

    private static final String DEFAULT_FINDINGS = "AAAAAAAAAA";
    private static final String UPDATED_FINDINGS = "BBBBBBBBBB";

    private static final String DEFAULT_WORK_PERFORMED = "AAAAAAAAAA";
    private static final String UPDATED_WORK_PERFORMED = "BBBBBBBBBB";

    private static final Integer DEFAULT_DOWNTIME_MINUTES = 1;
    private static final Integer UPDATED_DOWNTIME_MINUTES = 2;

    private static final BigDecimal DEFAULT_LABOR_HOURS = new BigDecimal(1);
    private static final BigDecimal UPDATED_LABOR_HOURS = new BigDecimal(2);

    private static final BigDecimal DEFAULT_TOTAL_COST = new BigDecimal(1);
    private static final BigDecimal UPDATED_TOTAL_COST = new BigDecimal(2);

    private static final Boolean DEFAULT_FOLLOW_UP_REQUIRED = false;
    private static final Boolean UPDATED_FOLLOW_UP_REQUIRED = true;

    private static final String DEFAULT_FOLLOW_UP_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_FOLLOW_UP_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_SIGNOFF_NOTES = "AAAAAAAAAA";
    private static final String UPDATED_SIGNOFF_NOTES = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/maintenance-executions";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MaintenanceExecutionRepository maintenanceExecutionRepository;

    @Mock
    private MaintenanceExecutionRepository maintenanceExecutionRepositoryMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMaintenanceExecutionMockMvc;

    private MaintenanceExecution maintenanceExecution;

    private MaintenanceExecution insertedMaintenanceExecution;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaintenanceExecution createEntity(EntityManager em) {
        MaintenanceExecution maintenanceExecution = new MaintenanceExecution()
            .executionCode(DEFAULT_EXECUTION_CODE)
            .status(DEFAULT_STATUS)
            .result(DEFAULT_RESULT)
            .actualStart(DEFAULT_ACTUAL_START)
            .actualFinish(DEFAULT_ACTUAL_FINISH)
            .findings(DEFAULT_FINDINGS)
            .workPerformed(DEFAULT_WORK_PERFORMED)
            .downtimeMinutes(DEFAULT_DOWNTIME_MINUTES)
            .laborHours(DEFAULT_LABOR_HOURS)
            .totalCost(DEFAULT_TOTAL_COST)
            .followUpRequired(DEFAULT_FOLLOW_UP_REQUIRED)
            .followUpDescription(DEFAULT_FOLLOW_UP_DESCRIPTION)
            .signoffNotes(DEFAULT_SIGNOFF_NOTES)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
        // Add required entity
        EquipmentMaintenancePlan equipmentMaintenancePlan;
        if (TestUtil.findAll(em, EquipmentMaintenancePlan.class).isEmpty()) {
            equipmentMaintenancePlan = EquipmentMaintenancePlanResourceIT.createEntity(em);
            em.persist(equipmentMaintenancePlan);
            em.flush();
        } else {
            equipmentMaintenancePlan = TestUtil.findAll(em, EquipmentMaintenancePlan.class).getFirst();
        }
        maintenanceExecution.setPlan(equipmentMaintenancePlan);
        return maintenanceExecution;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaintenanceExecution createUpdatedEntity(EntityManager em) {
        MaintenanceExecution updatedMaintenanceExecution = new MaintenanceExecution()
            .executionCode(UPDATED_EXECUTION_CODE)
            .status(UPDATED_STATUS)
            .result(UPDATED_RESULT)
            .actualStart(UPDATED_ACTUAL_START)
            .actualFinish(UPDATED_ACTUAL_FINISH)
            .findings(UPDATED_FINDINGS)
            .workPerformed(UPDATED_WORK_PERFORMED)
            .downtimeMinutes(UPDATED_DOWNTIME_MINUTES)
            .laborHours(UPDATED_LABOR_HOURS)
            .totalCost(UPDATED_TOTAL_COST)
            .followUpRequired(UPDATED_FOLLOW_UP_REQUIRED)
            .followUpDescription(UPDATED_FOLLOW_UP_DESCRIPTION)
            .signoffNotes(UPDATED_SIGNOFF_NOTES)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        // Add required entity
        EquipmentMaintenancePlan equipmentMaintenancePlan;
        if (TestUtil.findAll(em, EquipmentMaintenancePlan.class).isEmpty()) {
            equipmentMaintenancePlan = EquipmentMaintenancePlanResourceIT.createUpdatedEntity(em);
            em.persist(equipmentMaintenancePlan);
            em.flush();
        } else {
            equipmentMaintenancePlan = TestUtil.findAll(em, EquipmentMaintenancePlan.class).getFirst();
        }
        updatedMaintenanceExecution.setPlan(equipmentMaintenancePlan);
        return updatedMaintenanceExecution;
    }

    @BeforeEach
    void initTest() {
        maintenanceExecution = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedMaintenanceExecution != null) {
            maintenanceExecutionRepository.delete(insertedMaintenanceExecution);
            insertedMaintenanceExecution = null;
        }
    }

    @Test
    @Transactional
    void createMaintenanceExecution() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MaintenanceExecution
        var returnedMaintenanceExecution = om.readValue(
            restMaintenanceExecutionMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceExecution)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MaintenanceExecution.class
        );

        // Validate the MaintenanceExecution in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertMaintenanceExecutionUpdatableFieldsEquals(
            returnedMaintenanceExecution,
            getPersistedMaintenanceExecution(returnedMaintenanceExecution)
        );

        insertedMaintenanceExecution = returnedMaintenanceExecution;
    }

    @Test
    @Transactional
    void createMaintenanceExecutionWithExistingId() throws Exception {
        // Create the MaintenanceExecution with an existing ID
        maintenanceExecution.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMaintenanceExecutionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceExecution)))
            .andExpect(status().isBadRequest());

        // Validate the MaintenanceExecution in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkExecutionCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        maintenanceExecution.setExecutionCode(null);

        // Create the MaintenanceExecution, which fails.

        restMaintenanceExecutionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceExecution)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        maintenanceExecution.setStatus(null);

        // Create the MaintenanceExecution, which fails.

        restMaintenanceExecutionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceExecution)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFollowUpRequiredIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        maintenanceExecution.setFollowUpRequired(null);

        // Create the MaintenanceExecution, which fails.

        restMaintenanceExecutionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceExecution)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllMaintenanceExecutions() throws Exception {
        // Initialize the database
        insertedMaintenanceExecution = maintenanceExecutionRepository.saveAndFlush(maintenanceExecution);

        // Get all the maintenanceExecutionList
        restMaintenanceExecutionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(maintenanceExecution.getId().intValue())))
            .andExpect(jsonPath("$.[*].executionCode").value(hasItem(DEFAULT_EXECUTION_CODE)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].result").value(hasItem(DEFAULT_RESULT.toString())))
            .andExpect(jsonPath("$.[*].actualStart").value(hasItem(sameInstant(DEFAULT_ACTUAL_START))))
            .andExpect(jsonPath("$.[*].actualFinish").value(hasItem(sameInstant(DEFAULT_ACTUAL_FINISH))))
            .andExpect(jsonPath("$.[*].findings").value(hasItem(DEFAULT_FINDINGS)))
            .andExpect(jsonPath("$.[*].workPerformed").value(hasItem(DEFAULT_WORK_PERFORMED)))
            .andExpect(jsonPath("$.[*].downtimeMinutes").value(hasItem(DEFAULT_DOWNTIME_MINUTES)))
            .andExpect(jsonPath("$.[*].laborHours").value(hasItem(sameNumber(DEFAULT_LABOR_HOURS))))
            .andExpect(jsonPath("$.[*].totalCost").value(hasItem(sameNumber(DEFAULT_TOTAL_COST))))
            .andExpect(jsonPath("$.[*].followUpRequired").value(hasItem(DEFAULT_FOLLOW_UP_REQUIRED)))
            .andExpect(jsonPath("$.[*].followUpDescription").value(hasItem(DEFAULT_FOLLOW_UP_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].signoffNotes").value(hasItem(DEFAULT_SIGNOFF_NOTES)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMaintenanceExecutionsWithEagerRelationshipsIsEnabled() throws Exception {
        when(maintenanceExecutionRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restMaintenanceExecutionMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(maintenanceExecutionRepositoryMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMaintenanceExecutionsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(maintenanceExecutionRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restMaintenanceExecutionMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(maintenanceExecutionRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getMaintenanceExecution() throws Exception {
        // Initialize the database
        insertedMaintenanceExecution = maintenanceExecutionRepository.saveAndFlush(maintenanceExecution);

        // Get the maintenanceExecution
        restMaintenanceExecutionMockMvc
            .perform(get(ENTITY_API_URL_ID, maintenanceExecution.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(maintenanceExecution.getId().intValue()))
            .andExpect(jsonPath("$.executionCode").value(DEFAULT_EXECUTION_CODE))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.result").value(DEFAULT_RESULT.toString()))
            .andExpect(jsonPath("$.actualStart").value(sameInstant(DEFAULT_ACTUAL_START)))
            .andExpect(jsonPath("$.actualFinish").value(sameInstant(DEFAULT_ACTUAL_FINISH)))
            .andExpect(jsonPath("$.findings").value(DEFAULT_FINDINGS))
            .andExpect(jsonPath("$.workPerformed").value(DEFAULT_WORK_PERFORMED))
            .andExpect(jsonPath("$.downtimeMinutes").value(DEFAULT_DOWNTIME_MINUTES))
            .andExpect(jsonPath("$.laborHours").value(sameNumber(DEFAULT_LABOR_HOURS)))
            .andExpect(jsonPath("$.totalCost").value(sameNumber(DEFAULT_TOTAL_COST)))
            .andExpect(jsonPath("$.followUpRequired").value(DEFAULT_FOLLOW_UP_REQUIRED))
            .andExpect(jsonPath("$.followUpDescription").value(DEFAULT_FOLLOW_UP_DESCRIPTION))
            .andExpect(jsonPath("$.signoffNotes").value(DEFAULT_SIGNOFF_NOTES))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getNonExistingMaintenanceExecution() throws Exception {
        // Get the maintenanceExecution
        restMaintenanceExecutionMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMaintenanceExecution() throws Exception {
        // Initialize the database
        insertedMaintenanceExecution = maintenanceExecutionRepository.saveAndFlush(maintenanceExecution);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the maintenanceExecution
        MaintenanceExecution updatedMaintenanceExecution = maintenanceExecutionRepository
            .findById(maintenanceExecution.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedMaintenanceExecution are not directly saved in db
        em.detach(updatedMaintenanceExecution);
        updatedMaintenanceExecution
            .executionCode(UPDATED_EXECUTION_CODE)
            .status(UPDATED_STATUS)
            .result(UPDATED_RESULT)
            .actualStart(UPDATED_ACTUAL_START)
            .actualFinish(UPDATED_ACTUAL_FINISH)
            .findings(UPDATED_FINDINGS)
            .workPerformed(UPDATED_WORK_PERFORMED)
            .downtimeMinutes(UPDATED_DOWNTIME_MINUTES)
            .laborHours(UPDATED_LABOR_HOURS)
            .totalCost(UPDATED_TOTAL_COST)
            .followUpRequired(UPDATED_FOLLOW_UP_REQUIRED)
            .followUpDescription(UPDATED_FOLLOW_UP_DESCRIPTION)
            .signoffNotes(UPDATED_SIGNOFF_NOTES)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restMaintenanceExecutionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedMaintenanceExecution.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedMaintenanceExecution))
            )
            .andExpect(status().isOk());

        // Validate the MaintenanceExecution in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMaintenanceExecutionToMatchAllProperties(updatedMaintenanceExecution);
    }

    @Test
    @Transactional
    void putNonExistingMaintenanceExecution() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceExecution.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaintenanceExecutionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, maintenanceExecution.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(maintenanceExecution))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaintenanceExecution in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMaintenanceExecution() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceExecution.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaintenanceExecutionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(maintenanceExecution))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaintenanceExecution in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMaintenanceExecution() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceExecution.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaintenanceExecutionMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceExecution)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaintenanceExecution in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMaintenanceExecutionWithPatch() throws Exception {
        // Initialize the database
        insertedMaintenanceExecution = maintenanceExecutionRepository.saveAndFlush(maintenanceExecution);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the maintenanceExecution using partial update
        MaintenanceExecution partialUpdatedMaintenanceExecution = new MaintenanceExecution();
        partialUpdatedMaintenanceExecution.setId(maintenanceExecution.getId());

        partialUpdatedMaintenanceExecution
            .status(UPDATED_STATUS)
            .result(UPDATED_RESULT)
            .actualFinish(UPDATED_ACTUAL_FINISH)
            .findings(UPDATED_FINDINGS)
            .workPerformed(UPDATED_WORK_PERFORMED)
            .downtimeMinutes(UPDATED_DOWNTIME_MINUTES)
            .laborHours(UPDATED_LABOR_HOURS)
            .totalCost(UPDATED_TOTAL_COST)
            .followUpRequired(UPDATED_FOLLOW_UP_REQUIRED)
            .followUpDescription(UPDATED_FOLLOW_UP_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restMaintenanceExecutionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaintenanceExecution.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaintenanceExecution))
            )
            .andExpect(status().isOk());

        // Validate the MaintenanceExecution in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaintenanceExecutionUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMaintenanceExecution, maintenanceExecution),
            getPersistedMaintenanceExecution(maintenanceExecution)
        );
    }

    @Test
    @Transactional
    void fullUpdateMaintenanceExecutionWithPatch() throws Exception {
        // Initialize the database
        insertedMaintenanceExecution = maintenanceExecutionRepository.saveAndFlush(maintenanceExecution);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the maintenanceExecution using partial update
        MaintenanceExecution partialUpdatedMaintenanceExecution = new MaintenanceExecution();
        partialUpdatedMaintenanceExecution.setId(maintenanceExecution.getId());

        partialUpdatedMaintenanceExecution
            .executionCode(UPDATED_EXECUTION_CODE)
            .status(UPDATED_STATUS)
            .result(UPDATED_RESULT)
            .actualStart(UPDATED_ACTUAL_START)
            .actualFinish(UPDATED_ACTUAL_FINISH)
            .findings(UPDATED_FINDINGS)
            .workPerformed(UPDATED_WORK_PERFORMED)
            .downtimeMinutes(UPDATED_DOWNTIME_MINUTES)
            .laborHours(UPDATED_LABOR_HOURS)
            .totalCost(UPDATED_TOTAL_COST)
            .followUpRequired(UPDATED_FOLLOW_UP_REQUIRED)
            .followUpDescription(UPDATED_FOLLOW_UP_DESCRIPTION)
            .signoffNotes(UPDATED_SIGNOFF_NOTES)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restMaintenanceExecutionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaintenanceExecution.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaintenanceExecution))
            )
            .andExpect(status().isOk());

        // Validate the MaintenanceExecution in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaintenanceExecutionUpdatableFieldsEquals(
            partialUpdatedMaintenanceExecution,
            getPersistedMaintenanceExecution(partialUpdatedMaintenanceExecution)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMaintenanceExecution() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceExecution.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaintenanceExecutionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, maintenanceExecution.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(maintenanceExecution))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaintenanceExecution in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMaintenanceExecution() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceExecution.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaintenanceExecutionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(maintenanceExecution))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaintenanceExecution in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMaintenanceExecution() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceExecution.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaintenanceExecutionMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(maintenanceExecution)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaintenanceExecution in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMaintenanceExecution() throws Exception {
        // Initialize the database
        insertedMaintenanceExecution = maintenanceExecutionRepository.saveAndFlush(maintenanceExecution);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the maintenanceExecution
        restMaintenanceExecutionMockMvc
            .perform(delete(ENTITY_API_URL_ID, maintenanceExecution.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return maintenanceExecutionRepository.count();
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

    protected MaintenanceExecution getPersistedMaintenanceExecution(MaintenanceExecution maintenanceExecution) {
        return maintenanceExecutionRepository.findById(maintenanceExecution.getId()).orElseThrow();
    }

    protected void assertPersistedMaintenanceExecutionToMatchAllProperties(MaintenanceExecution expectedMaintenanceExecution) {
        assertMaintenanceExecutionAllPropertiesEquals(
            expectedMaintenanceExecution,
            getPersistedMaintenanceExecution(expectedMaintenanceExecution)
        );
    }

    protected void assertPersistedMaintenanceExecutionToMatchUpdatableProperties(MaintenanceExecution expectedMaintenanceExecution) {
        assertMaintenanceExecutionAllUpdatablePropertiesEquals(
            expectedMaintenanceExecution,
            getPersistedMaintenanceExecution(expectedMaintenanceExecution)
        );
    }
}
