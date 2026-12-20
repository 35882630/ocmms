package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ProductionShiftScheduleAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.PlantSection;
import com.ocmms.cmms.domain.ProcessOrder;
import com.ocmms.cmms.domain.ProductionShiftSchedule;
import com.ocmms.cmms.domain.WorkShift;
import com.ocmms.cmms.domain.enumeration.ShiftScheduleStatus;
import com.ocmms.cmms.repository.ProductionShiftScheduleRepository;
import com.ocmms.cmms.service.ProductionShiftScheduleService;
import com.ocmms.cmms.service.dto.ProductionShiftScheduleDTO;
import com.ocmms.cmms.service.mapper.ProductionShiftScheduleMapper;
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
 * Integration tests for the {@link ProductionShiftScheduleResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ProductionShiftScheduleResourceIT {

    private static final String DEFAULT_SCHEDULE_CODE = "AAAAAAAAAA";
    private static final String UPDATED_SCHEDULE_CODE = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_WORK_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_WORK_DATE = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_WORK_DATE = LocalDate.ofEpochDay(-1L);

    private static final ZonedDateTime DEFAULT_PLANNED_START = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_PLANNED_START = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_PLANNED_START = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_PLANNED_END = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_PLANNED_END = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_PLANNED_END = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final BigDecimal DEFAULT_PLANNED_QUANTITY = new BigDecimal(1);
    private static final BigDecimal UPDATED_PLANNED_QUANTITY = new BigDecimal(2);
    private static final BigDecimal SMALLER_PLANNED_QUANTITY = new BigDecimal(1 - 1);

    private static final ShiftScheduleStatus DEFAULT_STATUS = ShiftScheduleStatus.PLANNED;
    private static final ShiftScheduleStatus UPDATED_STATUS = ShiftScheduleStatus.PUBLISHED;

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

    private static final String ENTITY_API_URL = "/api/production-shift-schedules";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ProductionShiftScheduleRepository productionShiftScheduleRepository;

    @Mock
    private ProductionShiftScheduleRepository productionShiftScheduleRepositoryMock;

    @Autowired
    private ProductionShiftScheduleMapper productionShiftScheduleMapper;

    @Mock
    private ProductionShiftScheduleService productionShiftScheduleServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restProductionShiftScheduleMockMvc;

    private ProductionShiftSchedule productionShiftSchedule;

    private ProductionShiftSchedule insertedProductionShiftSchedule;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProductionShiftSchedule createEntity(EntityManager em) {
        ProductionShiftSchedule productionShiftSchedule = new ProductionShiftSchedule()
            .scheduleCode(DEFAULT_SCHEDULE_CODE)
            .workDate(DEFAULT_WORK_DATE)
            .plannedStart(DEFAULT_PLANNED_START)
            .plannedEnd(DEFAULT_PLANNED_END)
            .plannedQuantity(DEFAULT_PLANNED_QUANTITY)
            .status(DEFAULT_STATUS)
            .memo(DEFAULT_MEMO)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
        // Add required entity
        WorkShift workShift;
        if (TestUtil.findAll(em, WorkShift.class).isEmpty()) {
            workShift = WorkShiftResourceIT.createEntity();
            em.persist(workShift);
            em.flush();
        } else {
            workShift = TestUtil.findAll(em, WorkShift.class).getFirst();
        }
        productionShiftSchedule.setWorkShift(workShift);
        // Add required entity
        PlantSection plantSection;
        if (TestUtil.findAll(em, PlantSection.class).isEmpty()) {
            plantSection = PlantSectionResourceIT.createEntity();
            em.persist(plantSection);
            em.flush();
        } else {
            plantSection = TestUtil.findAll(em, PlantSection.class).getFirst();
        }
        productionShiftSchedule.setPlantSection(plantSection);
        return productionShiftSchedule;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProductionShiftSchedule createUpdatedEntity(EntityManager em) {
        ProductionShiftSchedule updatedProductionShiftSchedule = new ProductionShiftSchedule()
            .scheduleCode(UPDATED_SCHEDULE_CODE)
            .workDate(UPDATED_WORK_DATE)
            .plannedStart(UPDATED_PLANNED_START)
            .plannedEnd(UPDATED_PLANNED_END)
            .plannedQuantity(UPDATED_PLANNED_QUANTITY)
            .status(UPDATED_STATUS)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        // Add required entity
        WorkShift workShift;
        if (TestUtil.findAll(em, WorkShift.class).isEmpty()) {
            workShift = WorkShiftResourceIT.createUpdatedEntity();
            em.persist(workShift);
            em.flush();
        } else {
            workShift = TestUtil.findAll(em, WorkShift.class).getFirst();
        }
        updatedProductionShiftSchedule.setWorkShift(workShift);
        // Add required entity
        PlantSection plantSection;
        if (TestUtil.findAll(em, PlantSection.class).isEmpty()) {
            plantSection = PlantSectionResourceIT.createUpdatedEntity();
            em.persist(plantSection);
            em.flush();
        } else {
            plantSection = TestUtil.findAll(em, PlantSection.class).getFirst();
        }
        updatedProductionShiftSchedule.setPlantSection(plantSection);
        return updatedProductionShiftSchedule;
    }

    @BeforeEach
    void initTest() {
        productionShiftSchedule = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedProductionShiftSchedule != null) {
            productionShiftScheduleRepository.delete(insertedProductionShiftSchedule);
            insertedProductionShiftSchedule = null;
        }
    }

    @Test
    @Transactional
    void createProductionShiftSchedule() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ProductionShiftSchedule
        ProductionShiftScheduleDTO productionShiftScheduleDTO = productionShiftScheduleMapper.toDto(productionShiftSchedule);
        var returnedProductionShiftScheduleDTO = om.readValue(
            restProductionShiftScheduleMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productionShiftScheduleDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ProductionShiftScheduleDTO.class
        );

        // Validate the ProductionShiftSchedule in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedProductionShiftSchedule = productionShiftScheduleMapper.toEntity(returnedProductionShiftScheduleDTO);
        assertProductionShiftScheduleUpdatableFieldsEquals(
            returnedProductionShiftSchedule,
            getPersistedProductionShiftSchedule(returnedProductionShiftSchedule)
        );

        insertedProductionShiftSchedule = returnedProductionShiftSchedule;
    }

    @Test
    @Transactional
    void createProductionShiftScheduleWithExistingId() throws Exception {
        // Create the ProductionShiftSchedule with an existing ID
        productionShiftSchedule.setId(1L);
        ProductionShiftScheduleDTO productionShiftScheduleDTO = productionShiftScheduleMapper.toDto(productionShiftSchedule);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restProductionShiftScheduleMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productionShiftScheduleDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ProductionShiftSchedule in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkScheduleCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        productionShiftSchedule.setScheduleCode(null);

        // Create the ProductionShiftSchedule, which fails.
        ProductionShiftScheduleDTO productionShiftScheduleDTO = productionShiftScheduleMapper.toDto(productionShiftSchedule);

        restProductionShiftScheduleMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productionShiftScheduleDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkWorkDateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        productionShiftSchedule.setWorkDate(null);

        // Create the ProductionShiftSchedule, which fails.
        ProductionShiftScheduleDTO productionShiftScheduleDTO = productionShiftScheduleMapper.toDto(productionShiftSchedule);

        restProductionShiftScheduleMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productionShiftScheduleDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPlannedStartIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        productionShiftSchedule.setPlannedStart(null);

        // Create the ProductionShiftSchedule, which fails.
        ProductionShiftScheduleDTO productionShiftScheduleDTO = productionShiftScheduleMapper.toDto(productionShiftSchedule);

        restProductionShiftScheduleMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productionShiftScheduleDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPlannedEndIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        productionShiftSchedule.setPlannedEnd(null);

        // Create the ProductionShiftSchedule, which fails.
        ProductionShiftScheduleDTO productionShiftScheduleDTO = productionShiftScheduleMapper.toDto(productionShiftSchedule);

        restProductionShiftScheduleMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productionShiftScheduleDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        productionShiftSchedule.setStatus(null);

        // Create the ProductionShiftSchedule, which fails.
        ProductionShiftScheduleDTO productionShiftScheduleDTO = productionShiftScheduleMapper.toDto(productionShiftSchedule);

        restProductionShiftScheduleMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productionShiftScheduleDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedules() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList
        restProductionShiftScheduleMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(productionShiftSchedule.getId().intValue())))
            .andExpect(jsonPath("$.[*].scheduleCode").value(hasItem(DEFAULT_SCHEDULE_CODE)))
            .andExpect(jsonPath("$.[*].workDate").value(hasItem(DEFAULT_WORK_DATE.toString())))
            .andExpect(jsonPath("$.[*].plannedStart").value(hasItem(sameInstant(DEFAULT_PLANNED_START))))
            .andExpect(jsonPath("$.[*].plannedEnd").value(hasItem(sameInstant(DEFAULT_PLANNED_END))))
            .andExpect(jsonPath("$.[*].plannedQuantity").value(hasItem(sameNumber(DEFAULT_PLANNED_QUANTITY))))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProductionShiftSchedulesWithEagerRelationshipsIsEnabled() throws Exception {
        when(productionShiftScheduleServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProductionShiftScheduleMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(productionShiftScheduleServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProductionShiftSchedulesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(productionShiftScheduleServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProductionShiftScheduleMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(productionShiftScheduleRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getProductionShiftSchedule() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get the productionShiftSchedule
        restProductionShiftScheduleMockMvc
            .perform(get(ENTITY_API_URL_ID, productionShiftSchedule.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(productionShiftSchedule.getId().intValue()))
            .andExpect(jsonPath("$.scheduleCode").value(DEFAULT_SCHEDULE_CODE))
            .andExpect(jsonPath("$.workDate").value(DEFAULT_WORK_DATE.toString()))
            .andExpect(jsonPath("$.plannedStart").value(sameInstant(DEFAULT_PLANNED_START)))
            .andExpect(jsonPath("$.plannedEnd").value(sameInstant(DEFAULT_PLANNED_END)))
            .andExpect(jsonPath("$.plannedQuantity").value(sameNumber(DEFAULT_PLANNED_QUANTITY)))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getProductionShiftSchedulesByIdFiltering() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        Long id = productionShiftSchedule.getId();

        defaultProductionShiftScheduleFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultProductionShiftScheduleFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultProductionShiftScheduleFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByScheduleCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where scheduleCode equals to
        defaultProductionShiftScheduleFiltering(
            "scheduleCode.equals=" + DEFAULT_SCHEDULE_CODE,
            "scheduleCode.equals=" + UPDATED_SCHEDULE_CODE
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByScheduleCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where scheduleCode in
        defaultProductionShiftScheduleFiltering(
            "scheduleCode.in=" + DEFAULT_SCHEDULE_CODE + "," + UPDATED_SCHEDULE_CODE,
            "scheduleCode.in=" + UPDATED_SCHEDULE_CODE
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByScheduleCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where scheduleCode is not null
        defaultProductionShiftScheduleFiltering("scheduleCode.specified=true", "scheduleCode.specified=false");
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByScheduleCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where scheduleCode contains
        defaultProductionShiftScheduleFiltering(
            "scheduleCode.contains=" + DEFAULT_SCHEDULE_CODE,
            "scheduleCode.contains=" + UPDATED_SCHEDULE_CODE
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByScheduleCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where scheduleCode does not contain
        defaultProductionShiftScheduleFiltering(
            "scheduleCode.doesNotContain=" + UPDATED_SCHEDULE_CODE,
            "scheduleCode.doesNotContain=" + DEFAULT_SCHEDULE_CODE
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByWorkDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where workDate equals to
        defaultProductionShiftScheduleFiltering("workDate.equals=" + DEFAULT_WORK_DATE, "workDate.equals=" + UPDATED_WORK_DATE);
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByWorkDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where workDate in
        defaultProductionShiftScheduleFiltering(
            "workDate.in=" + DEFAULT_WORK_DATE + "," + UPDATED_WORK_DATE,
            "workDate.in=" + UPDATED_WORK_DATE
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByWorkDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where workDate is not null
        defaultProductionShiftScheduleFiltering("workDate.specified=true", "workDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByWorkDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where workDate is greater than or equal to
        defaultProductionShiftScheduleFiltering(
            "workDate.greaterThanOrEqual=" + DEFAULT_WORK_DATE,
            "workDate.greaterThanOrEqual=" + UPDATED_WORK_DATE
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByWorkDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where workDate is less than or equal to
        defaultProductionShiftScheduleFiltering(
            "workDate.lessThanOrEqual=" + DEFAULT_WORK_DATE,
            "workDate.lessThanOrEqual=" + SMALLER_WORK_DATE
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByWorkDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where workDate is less than
        defaultProductionShiftScheduleFiltering("workDate.lessThan=" + UPDATED_WORK_DATE, "workDate.lessThan=" + DEFAULT_WORK_DATE);
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByWorkDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where workDate is greater than
        defaultProductionShiftScheduleFiltering("workDate.greaterThan=" + SMALLER_WORK_DATE, "workDate.greaterThan=" + DEFAULT_WORK_DATE);
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByPlannedStartIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where plannedStart equals to
        defaultProductionShiftScheduleFiltering(
            "plannedStart.equals=" + DEFAULT_PLANNED_START,
            "plannedStart.equals=" + UPDATED_PLANNED_START
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByPlannedStartIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where plannedStart in
        defaultProductionShiftScheduleFiltering(
            "plannedStart.in=" + DEFAULT_PLANNED_START + "," + UPDATED_PLANNED_START,
            "plannedStart.in=" + UPDATED_PLANNED_START
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByPlannedStartIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where plannedStart is not null
        defaultProductionShiftScheduleFiltering("plannedStart.specified=true", "plannedStart.specified=false");
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByPlannedStartIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where plannedStart is greater than or equal to
        defaultProductionShiftScheduleFiltering(
            "plannedStart.greaterThanOrEqual=" + DEFAULT_PLANNED_START,
            "plannedStart.greaterThanOrEqual=" + UPDATED_PLANNED_START
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByPlannedStartIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where plannedStart is less than or equal to
        defaultProductionShiftScheduleFiltering(
            "plannedStart.lessThanOrEqual=" + DEFAULT_PLANNED_START,
            "plannedStart.lessThanOrEqual=" + SMALLER_PLANNED_START
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByPlannedStartIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where plannedStart is less than
        defaultProductionShiftScheduleFiltering(
            "plannedStart.lessThan=" + UPDATED_PLANNED_START,
            "plannedStart.lessThan=" + DEFAULT_PLANNED_START
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByPlannedStartIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where plannedStart is greater than
        defaultProductionShiftScheduleFiltering(
            "plannedStart.greaterThan=" + SMALLER_PLANNED_START,
            "plannedStart.greaterThan=" + DEFAULT_PLANNED_START
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByPlannedEndIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where plannedEnd equals to
        defaultProductionShiftScheduleFiltering("plannedEnd.equals=" + DEFAULT_PLANNED_END, "plannedEnd.equals=" + UPDATED_PLANNED_END);
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByPlannedEndIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where plannedEnd in
        defaultProductionShiftScheduleFiltering(
            "plannedEnd.in=" + DEFAULT_PLANNED_END + "," + UPDATED_PLANNED_END,
            "plannedEnd.in=" + UPDATED_PLANNED_END
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByPlannedEndIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where plannedEnd is not null
        defaultProductionShiftScheduleFiltering("plannedEnd.specified=true", "plannedEnd.specified=false");
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByPlannedEndIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where plannedEnd is greater than or equal to
        defaultProductionShiftScheduleFiltering(
            "plannedEnd.greaterThanOrEqual=" + DEFAULT_PLANNED_END,
            "plannedEnd.greaterThanOrEqual=" + UPDATED_PLANNED_END
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByPlannedEndIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where plannedEnd is less than or equal to
        defaultProductionShiftScheduleFiltering(
            "plannedEnd.lessThanOrEqual=" + DEFAULT_PLANNED_END,
            "plannedEnd.lessThanOrEqual=" + SMALLER_PLANNED_END
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByPlannedEndIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where plannedEnd is less than
        defaultProductionShiftScheduleFiltering("plannedEnd.lessThan=" + UPDATED_PLANNED_END, "plannedEnd.lessThan=" + DEFAULT_PLANNED_END);
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByPlannedEndIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where plannedEnd is greater than
        defaultProductionShiftScheduleFiltering(
            "plannedEnd.greaterThan=" + SMALLER_PLANNED_END,
            "plannedEnd.greaterThan=" + DEFAULT_PLANNED_END
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByPlannedQuantityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where plannedQuantity equals to
        defaultProductionShiftScheduleFiltering(
            "plannedQuantity.equals=" + DEFAULT_PLANNED_QUANTITY,
            "plannedQuantity.equals=" + UPDATED_PLANNED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByPlannedQuantityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where plannedQuantity in
        defaultProductionShiftScheduleFiltering(
            "plannedQuantity.in=" + DEFAULT_PLANNED_QUANTITY + "," + UPDATED_PLANNED_QUANTITY,
            "plannedQuantity.in=" + UPDATED_PLANNED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByPlannedQuantityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where plannedQuantity is not null
        defaultProductionShiftScheduleFiltering("plannedQuantity.specified=true", "plannedQuantity.specified=false");
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByPlannedQuantityIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where plannedQuantity is greater than or equal to
        defaultProductionShiftScheduleFiltering(
            "plannedQuantity.greaterThanOrEqual=" + DEFAULT_PLANNED_QUANTITY,
            "plannedQuantity.greaterThanOrEqual=" + UPDATED_PLANNED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByPlannedQuantityIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where plannedQuantity is less than or equal to
        defaultProductionShiftScheduleFiltering(
            "plannedQuantity.lessThanOrEqual=" + DEFAULT_PLANNED_QUANTITY,
            "plannedQuantity.lessThanOrEqual=" + SMALLER_PLANNED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByPlannedQuantityIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where plannedQuantity is less than
        defaultProductionShiftScheduleFiltering(
            "plannedQuantity.lessThan=" + UPDATED_PLANNED_QUANTITY,
            "plannedQuantity.lessThan=" + DEFAULT_PLANNED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByPlannedQuantityIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where plannedQuantity is greater than
        defaultProductionShiftScheduleFiltering(
            "plannedQuantity.greaterThan=" + SMALLER_PLANNED_QUANTITY,
            "plannedQuantity.greaterThan=" + DEFAULT_PLANNED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where status equals to
        defaultProductionShiftScheduleFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where status in
        defaultProductionShiftScheduleFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where status is not null
        defaultProductionShiftScheduleFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where memo equals to
        defaultProductionShiftScheduleFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where memo in
        defaultProductionShiftScheduleFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where memo is not null
        defaultProductionShiftScheduleFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where memo contains
        defaultProductionShiftScheduleFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where memo does not contain
        defaultProductionShiftScheduleFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where createdBy equals to
        defaultProductionShiftScheduleFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where createdBy in
        defaultProductionShiftScheduleFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where createdBy is not null
        defaultProductionShiftScheduleFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where createdBy contains
        defaultProductionShiftScheduleFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where createdBy does not contain
        defaultProductionShiftScheduleFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where createdDate equals to
        defaultProductionShiftScheduleFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where createdDate in
        defaultProductionShiftScheduleFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where createdDate is not null
        defaultProductionShiftScheduleFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where lastModifiedBy equals to
        defaultProductionShiftScheduleFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where lastModifiedBy in
        defaultProductionShiftScheduleFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where lastModifiedBy is not null
        defaultProductionShiftScheduleFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where lastModifiedBy contains
        defaultProductionShiftScheduleFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where lastModifiedBy does not contain
        defaultProductionShiftScheduleFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where lastModifiedDate equals to
        defaultProductionShiftScheduleFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where lastModifiedDate in
        defaultProductionShiftScheduleFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        // Get all the productionShiftScheduleList where lastModifiedDate is not null
        defaultProductionShiftScheduleFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByWorkShiftIsEqualToSomething() throws Exception {
        WorkShift workShift;
        if (TestUtil.findAll(em, WorkShift.class).isEmpty()) {
            productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);
            workShift = WorkShiftResourceIT.createEntity();
        } else {
            workShift = TestUtil.findAll(em, WorkShift.class).getFirst();
        }
        em.persist(workShift);
        em.flush();
        productionShiftSchedule.setWorkShift(workShift);
        productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);
        Long workShiftId = workShift.getId();
        // Get all the productionShiftScheduleList where workShift equals to workShiftId
        defaultProductionShiftScheduleShouldBeFound("workShiftId.equals=" + workShiftId);

        // Get all the productionShiftScheduleList where workShift equals to (workShiftId + 1)
        defaultProductionShiftScheduleShouldNotBeFound("workShiftId.equals=" + (workShiftId + 1));
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByPlantSectionIsEqualToSomething() throws Exception {
        PlantSection plantSection;
        if (TestUtil.findAll(em, PlantSection.class).isEmpty()) {
            productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);
            plantSection = PlantSectionResourceIT.createEntity();
        } else {
            plantSection = TestUtil.findAll(em, PlantSection.class).getFirst();
        }
        em.persist(plantSection);
        em.flush();
        productionShiftSchedule.setPlantSection(plantSection);
        productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);
        Long plantSectionId = plantSection.getId();
        // Get all the productionShiftScheduleList where plantSection equals to plantSectionId
        defaultProductionShiftScheduleShouldBeFound("plantSectionId.equals=" + plantSectionId);

        // Get all the productionShiftScheduleList where plantSection equals to (plantSectionId + 1)
        defaultProductionShiftScheduleShouldNotBeFound("plantSectionId.equals=" + (plantSectionId + 1));
    }

    @Test
    @Transactional
    void getAllProductionShiftSchedulesByProcessOrderIsEqualToSomething() throws Exception {
        ProcessOrder processOrder;
        if (TestUtil.findAll(em, ProcessOrder.class).isEmpty()) {
            productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);
            processOrder = ProcessOrderResourceIT.createEntity();
        } else {
            processOrder = TestUtil.findAll(em, ProcessOrder.class).getFirst();
        }
        em.persist(processOrder);
        em.flush();
        productionShiftSchedule.setProcessOrder(processOrder);
        productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);
        Long processOrderId = processOrder.getId();
        // Get all the productionShiftScheduleList where processOrder equals to processOrderId
        defaultProductionShiftScheduleShouldBeFound("processOrderId.equals=" + processOrderId);

        // Get all the productionShiftScheduleList where processOrder equals to (processOrderId + 1)
        defaultProductionShiftScheduleShouldNotBeFound("processOrderId.equals=" + (processOrderId + 1));
    }

    private void defaultProductionShiftScheduleFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultProductionShiftScheduleShouldBeFound(shouldBeFound);
        defaultProductionShiftScheduleShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultProductionShiftScheduleShouldBeFound(String filter) throws Exception {
        restProductionShiftScheduleMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(productionShiftSchedule.getId().intValue())))
            .andExpect(jsonPath("$.[*].scheduleCode").value(hasItem(DEFAULT_SCHEDULE_CODE)))
            .andExpect(jsonPath("$.[*].workDate").value(hasItem(DEFAULT_WORK_DATE.toString())))
            .andExpect(jsonPath("$.[*].plannedStart").value(hasItem(sameInstant(DEFAULT_PLANNED_START))))
            .andExpect(jsonPath("$.[*].plannedEnd").value(hasItem(sameInstant(DEFAULT_PLANNED_END))))
            .andExpect(jsonPath("$.[*].plannedQuantity").value(hasItem(sameNumber(DEFAULT_PLANNED_QUANTITY))))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restProductionShiftScheduleMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultProductionShiftScheduleShouldNotBeFound(String filter) throws Exception {
        restProductionShiftScheduleMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restProductionShiftScheduleMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingProductionShiftSchedule() throws Exception {
        // Get the productionShiftSchedule
        restProductionShiftScheduleMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingProductionShiftSchedule() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the productionShiftSchedule
        ProductionShiftSchedule updatedProductionShiftSchedule = productionShiftScheduleRepository
            .findById(productionShiftSchedule.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedProductionShiftSchedule are not directly saved in db
        em.detach(updatedProductionShiftSchedule);
        updatedProductionShiftSchedule
            .scheduleCode(UPDATED_SCHEDULE_CODE)
            .workDate(UPDATED_WORK_DATE)
            .plannedStart(UPDATED_PLANNED_START)
            .plannedEnd(UPDATED_PLANNED_END)
            .plannedQuantity(UPDATED_PLANNED_QUANTITY)
            .status(UPDATED_STATUS)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        ProductionShiftScheduleDTO productionShiftScheduleDTO = productionShiftScheduleMapper.toDto(updatedProductionShiftSchedule);

        restProductionShiftScheduleMockMvc
            .perform(
                put(ENTITY_API_URL_ID, productionShiftScheduleDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(productionShiftScheduleDTO))
            )
            .andExpect(status().isOk());

        // Validate the ProductionShiftSchedule in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedProductionShiftScheduleToMatchAllProperties(updatedProductionShiftSchedule);
    }

    @Test
    @Transactional
    void putNonExistingProductionShiftSchedule() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productionShiftSchedule.setId(longCount.incrementAndGet());

        // Create the ProductionShiftSchedule
        ProductionShiftScheduleDTO productionShiftScheduleDTO = productionShiftScheduleMapper.toDto(productionShiftSchedule);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProductionShiftScheduleMockMvc
            .perform(
                put(ENTITY_API_URL_ID, productionShiftScheduleDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(productionShiftScheduleDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProductionShiftSchedule in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchProductionShiftSchedule() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productionShiftSchedule.setId(longCount.incrementAndGet());

        // Create the ProductionShiftSchedule
        ProductionShiftScheduleDTO productionShiftScheduleDTO = productionShiftScheduleMapper.toDto(productionShiftSchedule);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProductionShiftScheduleMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(productionShiftScheduleDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProductionShiftSchedule in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamProductionShiftSchedule() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productionShiftSchedule.setId(longCount.incrementAndGet());

        // Create the ProductionShiftSchedule
        ProductionShiftScheduleDTO productionShiftScheduleDTO = productionShiftScheduleMapper.toDto(productionShiftSchedule);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProductionShiftScheduleMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productionShiftScheduleDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProductionShiftSchedule in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateProductionShiftScheduleWithPatch() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the productionShiftSchedule using partial update
        ProductionShiftSchedule partialUpdatedProductionShiftSchedule = new ProductionShiftSchedule();
        partialUpdatedProductionShiftSchedule.setId(productionShiftSchedule.getId());

        partialUpdatedProductionShiftSchedule
            .scheduleCode(UPDATED_SCHEDULE_CODE)
            .plannedStart(UPDATED_PLANNED_START)
            .plannedEnd(UPDATED_PLANNED_END)
            .status(UPDATED_STATUS)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restProductionShiftScheduleMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProductionShiftSchedule.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProductionShiftSchedule))
            )
            .andExpect(status().isOk());

        // Validate the ProductionShiftSchedule in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProductionShiftScheduleUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedProductionShiftSchedule, productionShiftSchedule),
            getPersistedProductionShiftSchedule(productionShiftSchedule)
        );
    }

    @Test
    @Transactional
    void fullUpdateProductionShiftScheduleWithPatch() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the productionShiftSchedule using partial update
        ProductionShiftSchedule partialUpdatedProductionShiftSchedule = new ProductionShiftSchedule();
        partialUpdatedProductionShiftSchedule.setId(productionShiftSchedule.getId());

        partialUpdatedProductionShiftSchedule
            .scheduleCode(UPDATED_SCHEDULE_CODE)
            .workDate(UPDATED_WORK_DATE)
            .plannedStart(UPDATED_PLANNED_START)
            .plannedEnd(UPDATED_PLANNED_END)
            .plannedQuantity(UPDATED_PLANNED_QUANTITY)
            .status(UPDATED_STATUS)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restProductionShiftScheduleMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProductionShiftSchedule.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProductionShiftSchedule))
            )
            .andExpect(status().isOk());

        // Validate the ProductionShiftSchedule in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProductionShiftScheduleUpdatableFieldsEquals(
            partialUpdatedProductionShiftSchedule,
            getPersistedProductionShiftSchedule(partialUpdatedProductionShiftSchedule)
        );
    }

    @Test
    @Transactional
    void patchNonExistingProductionShiftSchedule() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productionShiftSchedule.setId(longCount.incrementAndGet());

        // Create the ProductionShiftSchedule
        ProductionShiftScheduleDTO productionShiftScheduleDTO = productionShiftScheduleMapper.toDto(productionShiftSchedule);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProductionShiftScheduleMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, productionShiftScheduleDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(productionShiftScheduleDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProductionShiftSchedule in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchProductionShiftSchedule() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productionShiftSchedule.setId(longCount.incrementAndGet());

        // Create the ProductionShiftSchedule
        ProductionShiftScheduleDTO productionShiftScheduleDTO = productionShiftScheduleMapper.toDto(productionShiftSchedule);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProductionShiftScheduleMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(productionShiftScheduleDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProductionShiftSchedule in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamProductionShiftSchedule() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productionShiftSchedule.setId(longCount.incrementAndGet());

        // Create the ProductionShiftSchedule
        ProductionShiftScheduleDTO productionShiftScheduleDTO = productionShiftScheduleMapper.toDto(productionShiftSchedule);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProductionShiftScheduleMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(productionShiftScheduleDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProductionShiftSchedule in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteProductionShiftSchedule() throws Exception {
        // Initialize the database
        insertedProductionShiftSchedule = productionShiftScheduleRepository.saveAndFlush(productionShiftSchedule);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the productionShiftSchedule
        restProductionShiftScheduleMockMvc
            .perform(delete(ENTITY_API_URL_ID, productionShiftSchedule.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return productionShiftScheduleRepository.count();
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

    protected ProductionShiftSchedule getPersistedProductionShiftSchedule(ProductionShiftSchedule productionShiftSchedule) {
        return productionShiftScheduleRepository.findById(productionShiftSchedule.getId()).orElseThrow();
    }

    protected void assertPersistedProductionShiftScheduleToMatchAllProperties(ProductionShiftSchedule expectedProductionShiftSchedule) {
        assertProductionShiftScheduleAllPropertiesEquals(
            expectedProductionShiftSchedule,
            getPersistedProductionShiftSchedule(expectedProductionShiftSchedule)
        );
    }

    protected void assertPersistedProductionShiftScheduleToMatchUpdatableProperties(
        ProductionShiftSchedule expectedProductionShiftSchedule
    ) {
        assertProductionShiftScheduleAllUpdatablePropertiesEquals(
            expectedProductionShiftSchedule,
            getPersistedProductionShiftSchedule(expectedProductionShiftSchedule)
        );
    }
}
