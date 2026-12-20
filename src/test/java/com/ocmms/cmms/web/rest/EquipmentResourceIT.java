package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.EquipmentAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.EhssCriticalType;
import com.ocmms.cmms.domain.Equipment;
import com.ocmms.cmms.domain.EquipmentCategory;
import com.ocmms.cmms.domain.EquipmentStatus;
import com.ocmms.cmms.domain.EquipmentType;
import com.ocmms.cmms.domain.FixedAsset;
import com.ocmms.cmms.domain.MaterialInventory;
import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.PlantLocation;
import com.ocmms.cmms.domain.PlantSection;
import com.ocmms.cmms.domain.ProcurementInformation;
import com.ocmms.cmms.domain.RegulatoryType;
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.domain.WorkTask;
import com.ocmms.cmms.repository.EquipmentRepository;
import com.ocmms.cmms.service.EquipmentService;
import com.ocmms.cmms.service.dto.EquipmentDTO;
import com.ocmms.cmms.service.mapper.EquipmentMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.LocalDate;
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
 * Integration tests for the {@link EquipmentResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class EquipmentResourceIT {

    private static final String DEFAULT_TAG = "AAAAAAAAAA";
    private static final String UPDATED_TAG = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_MODEL_NUMBER = "AAAAAAAAAA";
    private static final String UPDATED_MODEL_NUMBER = "BBBBBBBBBB";

    private static final String DEFAULT_SERIAL_NUMBER = "AAAAAAAAAA";
    private static final String UPDATED_SERIAL_NUMBER = "BBBBBBBBBB";

    private static final String DEFAULT_MEMO = "AAAAAAAAAA";
    private static final String UPDATED_MEMO = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_MANUFACTURE_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_MANUFACTURE_DATE = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_MANUFACTURE_DATE = LocalDate.ofEpochDay(-1L);

    private static final String DEFAULT_DIMENSION = "AAAAAAAAAA";
    private static final String UPDATED_DIMENSION = "BBBBBBBBBB";

    private static final String DEFAULT_GROSS_WEIGHT = "AAAAAAAAAA";
    private static final String UPDATED_GROSS_WEIGHT = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_ON_SERVICE_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_ON_SERVICE_DATE = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_ON_SERVICE_DATE = LocalDate.ofEpochDay(-1L);

    private static final Boolean DEFAULT_EHSS_CRITICAL = false;
    private static final Boolean UPDATED_EHSS_CRITICAL = true;

    private static final Boolean DEFAULT_REGULATORY = false;
    private static final Boolean UPDATED_REGULATORY = true;

    private static final LocalDate DEFAULT_WARRANTY_START_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_WARRANTY_START_DATE = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_WARRANTY_START_DATE = LocalDate.ofEpochDay(-1L);

    private static final LocalDate DEFAULT_WARRANTY_END_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_WARRANTY_END_DATE = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_WARRANTY_END_DATE = LocalDate.ofEpochDay(-1L);

    private static final LocalDate DEFAULT_DISPOSED_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DISPOSED_DATE = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_DISPOSED_DATE = LocalDate.ofEpochDay(-1L);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/equipment";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private EquipmentRepository equipmentRepository;

    @Mock
    private EquipmentRepository equipmentRepositoryMock;

    @Autowired
    private EquipmentMapper equipmentMapper;

    @Mock
    private EquipmentService equipmentServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restEquipmentMockMvc;

    private Equipment equipment;

    private Equipment insertedEquipment;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Equipment createEntity() {
        return new Equipment()
            .tag(DEFAULT_TAG)
            .description(DEFAULT_DESCRIPTION)
            .modelNumber(DEFAULT_MODEL_NUMBER)
            .serialNumber(DEFAULT_SERIAL_NUMBER)
            .memo(DEFAULT_MEMO)
            .manufactureDate(DEFAULT_MANUFACTURE_DATE)
            .dimension(DEFAULT_DIMENSION)
            .grossWeight(DEFAULT_GROSS_WEIGHT)
            .onServiceDate(DEFAULT_ON_SERVICE_DATE)
            .ehssCritical(DEFAULT_EHSS_CRITICAL)
            .regulatory(DEFAULT_REGULATORY)
            .warrantyStartDate(DEFAULT_WARRANTY_START_DATE)
            .warrantyEndDate(DEFAULT_WARRANTY_END_DATE)
            .disposedDate(DEFAULT_DISPOSED_DATE)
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
    public static Equipment createUpdatedEntity() {
        return new Equipment()
            .tag(UPDATED_TAG)
            .description(UPDATED_DESCRIPTION)
            .modelNumber(UPDATED_MODEL_NUMBER)
            .serialNumber(UPDATED_SERIAL_NUMBER)
            .memo(UPDATED_MEMO)
            .manufactureDate(UPDATED_MANUFACTURE_DATE)
            .dimension(UPDATED_DIMENSION)
            .grossWeight(UPDATED_GROSS_WEIGHT)
            .onServiceDate(UPDATED_ON_SERVICE_DATE)
            .ehssCritical(UPDATED_EHSS_CRITICAL)
            .regulatory(UPDATED_REGULATORY)
            .warrantyStartDate(UPDATED_WARRANTY_START_DATE)
            .warrantyEndDate(UPDATED_WARRANTY_END_DATE)
            .disposedDate(UPDATED_DISPOSED_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        equipment = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedEquipment != null) {
            equipmentRepository.delete(insertedEquipment);
            insertedEquipment = null;
        }
    }

    @Test
    @Transactional
    void createEquipment() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Equipment
        EquipmentDTO equipmentDTO = equipmentMapper.toDto(equipment);
        var returnedEquipmentDTO = om.readValue(
            restEquipmentMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(equipmentDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            EquipmentDTO.class
        );

        // Validate the Equipment in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedEquipment = equipmentMapper.toEntity(returnedEquipmentDTO);
        assertEquipmentUpdatableFieldsEquals(returnedEquipment, getPersistedEquipment(returnedEquipment));

        insertedEquipment = returnedEquipment;
    }

    @Test
    @Transactional
    void createEquipmentWithExistingId() throws Exception {
        // Create the Equipment with an existing ID
        equipment.setId(1L);
        EquipmentDTO equipmentDTO = equipmentMapper.toDto(equipment);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restEquipmentMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(equipmentDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Equipment in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllEquipments() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList
        restEquipmentMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(equipment.getId().intValue())))
            .andExpect(jsonPath("$.[*].tag").value(hasItem(DEFAULT_TAG)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].modelNumber").value(hasItem(DEFAULT_MODEL_NUMBER)))
            .andExpect(jsonPath("$.[*].serialNumber").value(hasItem(DEFAULT_SERIAL_NUMBER)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].manufactureDate").value(hasItem(DEFAULT_MANUFACTURE_DATE.toString())))
            .andExpect(jsonPath("$.[*].dimension").value(hasItem(DEFAULT_DIMENSION)))
            .andExpect(jsonPath("$.[*].grossWeight").value(hasItem(DEFAULT_GROSS_WEIGHT)))
            .andExpect(jsonPath("$.[*].onServiceDate").value(hasItem(DEFAULT_ON_SERVICE_DATE.toString())))
            .andExpect(jsonPath("$.[*].ehssCritical").value(hasItem(DEFAULT_EHSS_CRITICAL)))
            .andExpect(jsonPath("$.[*].regulatory").value(hasItem(DEFAULT_REGULATORY)))
            .andExpect(jsonPath("$.[*].warrantyStartDate").value(hasItem(DEFAULT_WARRANTY_START_DATE.toString())))
            .andExpect(jsonPath("$.[*].warrantyEndDate").value(hasItem(DEFAULT_WARRANTY_END_DATE.toString())))
            .andExpect(jsonPath("$.[*].disposedDate").value(hasItem(DEFAULT_DISPOSED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllEquipmentsWithEagerRelationshipsIsEnabled() throws Exception {
        when(equipmentServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restEquipmentMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(equipmentServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllEquipmentsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(equipmentServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restEquipmentMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(equipmentRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getEquipment() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get the equipment
        restEquipmentMockMvc
            .perform(get(ENTITY_API_URL_ID, equipment.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(equipment.getId().intValue()))
            .andExpect(jsonPath("$.tag").value(DEFAULT_TAG))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.modelNumber").value(DEFAULT_MODEL_NUMBER))
            .andExpect(jsonPath("$.serialNumber").value(DEFAULT_SERIAL_NUMBER))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.manufactureDate").value(DEFAULT_MANUFACTURE_DATE.toString()))
            .andExpect(jsonPath("$.dimension").value(DEFAULT_DIMENSION))
            .andExpect(jsonPath("$.grossWeight").value(DEFAULT_GROSS_WEIGHT))
            .andExpect(jsonPath("$.onServiceDate").value(DEFAULT_ON_SERVICE_DATE.toString()))
            .andExpect(jsonPath("$.ehssCritical").value(DEFAULT_EHSS_CRITICAL))
            .andExpect(jsonPath("$.regulatory").value(DEFAULT_REGULATORY))
            .andExpect(jsonPath("$.warrantyStartDate").value(DEFAULT_WARRANTY_START_DATE.toString()))
            .andExpect(jsonPath("$.warrantyEndDate").value(DEFAULT_WARRANTY_END_DATE.toString()))
            .andExpect(jsonPath("$.disposedDate").value(DEFAULT_DISPOSED_DATE.toString()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getEquipmentsByIdFiltering() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        Long id = equipment.getId();

        defaultEquipmentFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultEquipmentFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultEquipmentFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllEquipmentsByTagIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where tag equals to
        defaultEquipmentFiltering("tag.equals=" + DEFAULT_TAG, "tag.equals=" + UPDATED_TAG);
    }

    @Test
    @Transactional
    void getAllEquipmentsByTagIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where tag in
        defaultEquipmentFiltering("tag.in=" + DEFAULT_TAG + "," + UPDATED_TAG, "tag.in=" + UPDATED_TAG);
    }

    @Test
    @Transactional
    void getAllEquipmentsByTagIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where tag is not null
        defaultEquipmentFiltering("tag.specified=true", "tag.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentsByTagContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where tag contains
        defaultEquipmentFiltering("tag.contains=" + DEFAULT_TAG, "tag.contains=" + UPDATED_TAG);
    }

    @Test
    @Transactional
    void getAllEquipmentsByTagNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where tag does not contain
        defaultEquipmentFiltering("tag.doesNotContain=" + UPDATED_TAG, "tag.doesNotContain=" + DEFAULT_TAG);
    }

    @Test
    @Transactional
    void getAllEquipmentsByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where description equals to
        defaultEquipmentFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllEquipmentsByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where description in
        defaultEquipmentFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where description is not null
        defaultEquipmentFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentsByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where description contains
        defaultEquipmentFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllEquipmentsByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where description does not contain
        defaultEquipmentFiltering("description.doesNotContain=" + UPDATED_DESCRIPTION, "description.doesNotContain=" + DEFAULT_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllEquipmentsByModelNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where modelNumber equals to
        defaultEquipmentFiltering("modelNumber.equals=" + DEFAULT_MODEL_NUMBER, "modelNumber.equals=" + UPDATED_MODEL_NUMBER);
    }

    @Test
    @Transactional
    void getAllEquipmentsByModelNumberIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where modelNumber in
        defaultEquipmentFiltering(
            "modelNumber.in=" + DEFAULT_MODEL_NUMBER + "," + UPDATED_MODEL_NUMBER,
            "modelNumber.in=" + UPDATED_MODEL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByModelNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where modelNumber is not null
        defaultEquipmentFiltering("modelNumber.specified=true", "modelNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentsByModelNumberContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where modelNumber contains
        defaultEquipmentFiltering("modelNumber.contains=" + DEFAULT_MODEL_NUMBER, "modelNumber.contains=" + UPDATED_MODEL_NUMBER);
    }

    @Test
    @Transactional
    void getAllEquipmentsByModelNumberNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where modelNumber does not contain
        defaultEquipmentFiltering(
            "modelNumber.doesNotContain=" + UPDATED_MODEL_NUMBER,
            "modelNumber.doesNotContain=" + DEFAULT_MODEL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsBySerialNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where serialNumber equals to
        defaultEquipmentFiltering("serialNumber.equals=" + DEFAULT_SERIAL_NUMBER, "serialNumber.equals=" + UPDATED_SERIAL_NUMBER);
    }

    @Test
    @Transactional
    void getAllEquipmentsBySerialNumberIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where serialNumber in
        defaultEquipmentFiltering(
            "serialNumber.in=" + DEFAULT_SERIAL_NUMBER + "," + UPDATED_SERIAL_NUMBER,
            "serialNumber.in=" + UPDATED_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsBySerialNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where serialNumber is not null
        defaultEquipmentFiltering("serialNumber.specified=true", "serialNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentsBySerialNumberContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where serialNumber contains
        defaultEquipmentFiltering("serialNumber.contains=" + DEFAULT_SERIAL_NUMBER, "serialNumber.contains=" + UPDATED_SERIAL_NUMBER);
    }

    @Test
    @Transactional
    void getAllEquipmentsBySerialNumberNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where serialNumber does not contain
        defaultEquipmentFiltering(
            "serialNumber.doesNotContain=" + UPDATED_SERIAL_NUMBER,
            "serialNumber.doesNotContain=" + DEFAULT_SERIAL_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where memo equals to
        defaultEquipmentFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllEquipmentsByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where memo in
        defaultEquipmentFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllEquipmentsByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where memo is not null
        defaultEquipmentFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentsByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where memo contains
        defaultEquipmentFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllEquipmentsByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where memo does not contain
        defaultEquipmentFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllEquipmentsByManufactureDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where manufactureDate equals to
        defaultEquipmentFiltering(
            "manufactureDate.equals=" + DEFAULT_MANUFACTURE_DATE,
            "manufactureDate.equals=" + UPDATED_MANUFACTURE_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByManufactureDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where manufactureDate in
        defaultEquipmentFiltering(
            "manufactureDate.in=" + DEFAULT_MANUFACTURE_DATE + "," + UPDATED_MANUFACTURE_DATE,
            "manufactureDate.in=" + UPDATED_MANUFACTURE_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByManufactureDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where manufactureDate is not null
        defaultEquipmentFiltering("manufactureDate.specified=true", "manufactureDate.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentsByManufactureDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where manufactureDate is greater than or equal to
        defaultEquipmentFiltering(
            "manufactureDate.greaterThanOrEqual=" + DEFAULT_MANUFACTURE_DATE,
            "manufactureDate.greaterThanOrEqual=" + UPDATED_MANUFACTURE_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByManufactureDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where manufactureDate is less than or equal to
        defaultEquipmentFiltering(
            "manufactureDate.lessThanOrEqual=" + DEFAULT_MANUFACTURE_DATE,
            "manufactureDate.lessThanOrEqual=" + SMALLER_MANUFACTURE_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByManufactureDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where manufactureDate is less than
        defaultEquipmentFiltering(
            "manufactureDate.lessThan=" + UPDATED_MANUFACTURE_DATE,
            "manufactureDate.lessThan=" + DEFAULT_MANUFACTURE_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByManufactureDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where manufactureDate is greater than
        defaultEquipmentFiltering(
            "manufactureDate.greaterThan=" + SMALLER_MANUFACTURE_DATE,
            "manufactureDate.greaterThan=" + DEFAULT_MANUFACTURE_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByDimensionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where dimension equals to
        defaultEquipmentFiltering("dimension.equals=" + DEFAULT_DIMENSION, "dimension.equals=" + UPDATED_DIMENSION);
    }

    @Test
    @Transactional
    void getAllEquipmentsByDimensionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where dimension in
        defaultEquipmentFiltering("dimension.in=" + DEFAULT_DIMENSION + "," + UPDATED_DIMENSION, "dimension.in=" + UPDATED_DIMENSION);
    }

    @Test
    @Transactional
    void getAllEquipmentsByDimensionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where dimension is not null
        defaultEquipmentFiltering("dimension.specified=true", "dimension.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentsByDimensionContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where dimension contains
        defaultEquipmentFiltering("dimension.contains=" + DEFAULT_DIMENSION, "dimension.contains=" + UPDATED_DIMENSION);
    }

    @Test
    @Transactional
    void getAllEquipmentsByDimensionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where dimension does not contain
        defaultEquipmentFiltering("dimension.doesNotContain=" + UPDATED_DIMENSION, "dimension.doesNotContain=" + DEFAULT_DIMENSION);
    }

    @Test
    @Transactional
    void getAllEquipmentsByGrossWeightIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where grossWeight equals to
        defaultEquipmentFiltering("grossWeight.equals=" + DEFAULT_GROSS_WEIGHT, "grossWeight.equals=" + UPDATED_GROSS_WEIGHT);
    }

    @Test
    @Transactional
    void getAllEquipmentsByGrossWeightIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where grossWeight in
        defaultEquipmentFiltering(
            "grossWeight.in=" + DEFAULT_GROSS_WEIGHT + "," + UPDATED_GROSS_WEIGHT,
            "grossWeight.in=" + UPDATED_GROSS_WEIGHT
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByGrossWeightIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where grossWeight is not null
        defaultEquipmentFiltering("grossWeight.specified=true", "grossWeight.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentsByGrossWeightContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where grossWeight contains
        defaultEquipmentFiltering("grossWeight.contains=" + DEFAULT_GROSS_WEIGHT, "grossWeight.contains=" + UPDATED_GROSS_WEIGHT);
    }

    @Test
    @Transactional
    void getAllEquipmentsByGrossWeightNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where grossWeight does not contain
        defaultEquipmentFiltering(
            "grossWeight.doesNotContain=" + UPDATED_GROSS_WEIGHT,
            "grossWeight.doesNotContain=" + DEFAULT_GROSS_WEIGHT
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByOnServiceDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where onServiceDate equals to
        defaultEquipmentFiltering("onServiceDate.equals=" + DEFAULT_ON_SERVICE_DATE, "onServiceDate.equals=" + UPDATED_ON_SERVICE_DATE);
    }

    @Test
    @Transactional
    void getAllEquipmentsByOnServiceDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where onServiceDate in
        defaultEquipmentFiltering(
            "onServiceDate.in=" + DEFAULT_ON_SERVICE_DATE + "," + UPDATED_ON_SERVICE_DATE,
            "onServiceDate.in=" + UPDATED_ON_SERVICE_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByOnServiceDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where onServiceDate is not null
        defaultEquipmentFiltering("onServiceDate.specified=true", "onServiceDate.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentsByOnServiceDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where onServiceDate is greater than or equal to
        defaultEquipmentFiltering(
            "onServiceDate.greaterThanOrEqual=" + DEFAULT_ON_SERVICE_DATE,
            "onServiceDate.greaterThanOrEqual=" + UPDATED_ON_SERVICE_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByOnServiceDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where onServiceDate is less than or equal to
        defaultEquipmentFiltering(
            "onServiceDate.lessThanOrEqual=" + DEFAULT_ON_SERVICE_DATE,
            "onServiceDate.lessThanOrEqual=" + SMALLER_ON_SERVICE_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByOnServiceDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where onServiceDate is less than
        defaultEquipmentFiltering("onServiceDate.lessThan=" + UPDATED_ON_SERVICE_DATE, "onServiceDate.lessThan=" + DEFAULT_ON_SERVICE_DATE);
    }

    @Test
    @Transactional
    void getAllEquipmentsByOnServiceDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where onServiceDate is greater than
        defaultEquipmentFiltering(
            "onServiceDate.greaterThan=" + SMALLER_ON_SERVICE_DATE,
            "onServiceDate.greaterThan=" + DEFAULT_ON_SERVICE_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByEhssCriticalIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where ehssCritical equals to
        defaultEquipmentFiltering("ehssCritical.equals=" + DEFAULT_EHSS_CRITICAL, "ehssCritical.equals=" + UPDATED_EHSS_CRITICAL);
    }

    @Test
    @Transactional
    void getAllEquipmentsByEhssCriticalIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where ehssCritical in
        defaultEquipmentFiltering(
            "ehssCritical.in=" + DEFAULT_EHSS_CRITICAL + "," + UPDATED_EHSS_CRITICAL,
            "ehssCritical.in=" + UPDATED_EHSS_CRITICAL
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByEhssCriticalIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where ehssCritical is not null
        defaultEquipmentFiltering("ehssCritical.specified=true", "ehssCritical.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentsByRegulatoryIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where regulatory equals to
        defaultEquipmentFiltering("regulatory.equals=" + DEFAULT_REGULATORY, "regulatory.equals=" + UPDATED_REGULATORY);
    }

    @Test
    @Transactional
    void getAllEquipmentsByRegulatoryIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where regulatory in
        defaultEquipmentFiltering("regulatory.in=" + DEFAULT_REGULATORY + "," + UPDATED_REGULATORY, "regulatory.in=" + UPDATED_REGULATORY);
    }

    @Test
    @Transactional
    void getAllEquipmentsByRegulatoryIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where regulatory is not null
        defaultEquipmentFiltering("regulatory.specified=true", "regulatory.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentsByWarrantyStartDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where warrantyStartDate equals to
        defaultEquipmentFiltering(
            "warrantyStartDate.equals=" + DEFAULT_WARRANTY_START_DATE,
            "warrantyStartDate.equals=" + UPDATED_WARRANTY_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByWarrantyStartDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where warrantyStartDate in
        defaultEquipmentFiltering(
            "warrantyStartDate.in=" + DEFAULT_WARRANTY_START_DATE + "," + UPDATED_WARRANTY_START_DATE,
            "warrantyStartDate.in=" + UPDATED_WARRANTY_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByWarrantyStartDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where warrantyStartDate is not null
        defaultEquipmentFiltering("warrantyStartDate.specified=true", "warrantyStartDate.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentsByWarrantyStartDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where warrantyStartDate is greater than or equal to
        defaultEquipmentFiltering(
            "warrantyStartDate.greaterThanOrEqual=" + DEFAULT_WARRANTY_START_DATE,
            "warrantyStartDate.greaterThanOrEqual=" + UPDATED_WARRANTY_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByWarrantyStartDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where warrantyStartDate is less than or equal to
        defaultEquipmentFiltering(
            "warrantyStartDate.lessThanOrEqual=" + DEFAULT_WARRANTY_START_DATE,
            "warrantyStartDate.lessThanOrEqual=" + SMALLER_WARRANTY_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByWarrantyStartDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where warrantyStartDate is less than
        defaultEquipmentFiltering(
            "warrantyStartDate.lessThan=" + UPDATED_WARRANTY_START_DATE,
            "warrantyStartDate.lessThan=" + DEFAULT_WARRANTY_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByWarrantyStartDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where warrantyStartDate is greater than
        defaultEquipmentFiltering(
            "warrantyStartDate.greaterThan=" + SMALLER_WARRANTY_START_DATE,
            "warrantyStartDate.greaterThan=" + DEFAULT_WARRANTY_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByWarrantyEndDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where warrantyEndDate equals to
        defaultEquipmentFiltering(
            "warrantyEndDate.equals=" + DEFAULT_WARRANTY_END_DATE,
            "warrantyEndDate.equals=" + UPDATED_WARRANTY_END_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByWarrantyEndDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where warrantyEndDate in
        defaultEquipmentFiltering(
            "warrantyEndDate.in=" + DEFAULT_WARRANTY_END_DATE + "," + UPDATED_WARRANTY_END_DATE,
            "warrantyEndDate.in=" + UPDATED_WARRANTY_END_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByWarrantyEndDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where warrantyEndDate is not null
        defaultEquipmentFiltering("warrantyEndDate.specified=true", "warrantyEndDate.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentsByWarrantyEndDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where warrantyEndDate is greater than or equal to
        defaultEquipmentFiltering(
            "warrantyEndDate.greaterThanOrEqual=" + DEFAULT_WARRANTY_END_DATE,
            "warrantyEndDate.greaterThanOrEqual=" + UPDATED_WARRANTY_END_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByWarrantyEndDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where warrantyEndDate is less than or equal to
        defaultEquipmentFiltering(
            "warrantyEndDate.lessThanOrEqual=" + DEFAULT_WARRANTY_END_DATE,
            "warrantyEndDate.lessThanOrEqual=" + SMALLER_WARRANTY_END_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByWarrantyEndDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where warrantyEndDate is less than
        defaultEquipmentFiltering(
            "warrantyEndDate.lessThan=" + UPDATED_WARRANTY_END_DATE,
            "warrantyEndDate.lessThan=" + DEFAULT_WARRANTY_END_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByWarrantyEndDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where warrantyEndDate is greater than
        defaultEquipmentFiltering(
            "warrantyEndDate.greaterThan=" + SMALLER_WARRANTY_END_DATE,
            "warrantyEndDate.greaterThan=" + DEFAULT_WARRANTY_END_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByDisposedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where disposedDate equals to
        defaultEquipmentFiltering("disposedDate.equals=" + DEFAULT_DISPOSED_DATE, "disposedDate.equals=" + UPDATED_DISPOSED_DATE);
    }

    @Test
    @Transactional
    void getAllEquipmentsByDisposedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where disposedDate in
        defaultEquipmentFiltering(
            "disposedDate.in=" + DEFAULT_DISPOSED_DATE + "," + UPDATED_DISPOSED_DATE,
            "disposedDate.in=" + UPDATED_DISPOSED_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByDisposedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where disposedDate is not null
        defaultEquipmentFiltering("disposedDate.specified=true", "disposedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentsByDisposedDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where disposedDate is greater than or equal to
        defaultEquipmentFiltering(
            "disposedDate.greaterThanOrEqual=" + DEFAULT_DISPOSED_DATE,
            "disposedDate.greaterThanOrEqual=" + UPDATED_DISPOSED_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByDisposedDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where disposedDate is less than or equal to
        defaultEquipmentFiltering(
            "disposedDate.lessThanOrEqual=" + DEFAULT_DISPOSED_DATE,
            "disposedDate.lessThanOrEqual=" + SMALLER_DISPOSED_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByDisposedDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where disposedDate is less than
        defaultEquipmentFiltering("disposedDate.lessThan=" + UPDATED_DISPOSED_DATE, "disposedDate.lessThan=" + DEFAULT_DISPOSED_DATE);
    }

    @Test
    @Transactional
    void getAllEquipmentsByDisposedDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where disposedDate is greater than
        defaultEquipmentFiltering("disposedDate.greaterThan=" + SMALLER_DISPOSED_DATE, "disposedDate.greaterThan=" + DEFAULT_DISPOSED_DATE);
    }

    @Test
    @Transactional
    void getAllEquipmentsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where createdBy equals to
        defaultEquipmentFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllEquipmentsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where createdBy in
        defaultEquipmentFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllEquipmentsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where createdBy is not null
        defaultEquipmentFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where createdBy contains
        defaultEquipmentFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllEquipmentsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where createdBy does not contain
        defaultEquipmentFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllEquipmentsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where createdDate equals to
        defaultEquipmentFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllEquipmentsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where createdDate in
        defaultEquipmentFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where createdDate is not null
        defaultEquipmentFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where lastModifiedBy equals to
        defaultEquipmentFiltering("lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY, "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY);
    }

    @Test
    @Transactional
    void getAllEquipmentsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where lastModifiedBy in
        defaultEquipmentFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where lastModifiedBy is not null
        defaultEquipmentFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where lastModifiedBy contains
        defaultEquipmentFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where lastModifiedBy does not contain
        defaultEquipmentFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where lastModifiedDate equals to
        defaultEquipmentFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where lastModifiedDate in
        defaultEquipmentFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        // Get all the equipmentList where lastModifiedDate is not null
        defaultEquipmentFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentsByManufacturerIsEqualToSomething() throws Exception {
        Organization manufacturer;
        if (TestUtil.findAll(em, Organization.class).isEmpty()) {
            equipmentRepository.saveAndFlush(equipment);
            manufacturer = OrganizationResourceIT.createEntity();
        } else {
            manufacturer = TestUtil.findAll(em, Organization.class).getFirst();
        }
        em.persist(manufacturer);
        em.flush();
        equipment.setManufacturer(manufacturer);
        equipmentRepository.saveAndFlush(equipment);
        Long manufacturerId = manufacturer.getId();
        // Get all the equipmentList where manufacturer equals to manufacturerId
        defaultEquipmentShouldBeFound("manufacturerId.equals=" + manufacturerId);

        // Get all the equipmentList where manufacturer equals to (manufacturerId + 1)
        defaultEquipmentShouldNotBeFound("manufacturerId.equals=" + (manufacturerId + 1));
    }

    @Test
    @Transactional
    void getAllEquipmentsByPlantSectionIsEqualToSomething() throws Exception {
        PlantSection plantSection;
        if (TestUtil.findAll(em, PlantSection.class).isEmpty()) {
            equipmentRepository.saveAndFlush(equipment);
            plantSection = PlantSectionResourceIT.createEntity();
        } else {
            plantSection = TestUtil.findAll(em, PlantSection.class).getFirst();
        }
        em.persist(plantSection);
        em.flush();
        equipment.setPlantSection(plantSection);
        equipmentRepository.saveAndFlush(equipment);
        Long plantSectionId = plantSection.getId();
        // Get all the equipmentList where plantSection equals to plantSectionId
        defaultEquipmentShouldBeFound("plantSectionId.equals=" + plantSectionId);

        // Get all the equipmentList where plantSection equals to (plantSectionId + 1)
        defaultEquipmentShouldNotBeFound("plantSectionId.equals=" + (plantSectionId + 1));
    }

    @Test
    @Transactional
    void getAllEquipmentsByEquipmentCategoryIsEqualToSomething() throws Exception {
        EquipmentCategory equipmentCategory;
        if (TestUtil.findAll(em, EquipmentCategory.class).isEmpty()) {
            equipmentRepository.saveAndFlush(equipment);
            equipmentCategory = EquipmentCategoryResourceIT.createEntity();
        } else {
            equipmentCategory = TestUtil.findAll(em, EquipmentCategory.class).getFirst();
        }
        em.persist(equipmentCategory);
        em.flush();
        equipment.setEquipmentCategory(equipmentCategory);
        equipmentRepository.saveAndFlush(equipment);
        Long equipmentCategoryId = equipmentCategory.getId();
        // Get all the equipmentList where equipmentCategory equals to equipmentCategoryId
        defaultEquipmentShouldBeFound("equipmentCategoryId.equals=" + equipmentCategoryId);

        // Get all the equipmentList where equipmentCategory equals to (equipmentCategoryId + 1)
        defaultEquipmentShouldNotBeFound("equipmentCategoryId.equals=" + (equipmentCategoryId + 1));
    }

    @Test
    @Transactional
    void getAllEquipmentsByEquipmentTypeIsEqualToSomething() throws Exception {
        EquipmentType equipmentType;
        if (TestUtil.findAll(em, EquipmentType.class).isEmpty()) {
            equipmentRepository.saveAndFlush(equipment);
            equipmentType = EquipmentTypeResourceIT.createEntity();
        } else {
            equipmentType = TestUtil.findAll(em, EquipmentType.class).getFirst();
        }
        em.persist(equipmentType);
        em.flush();
        equipment.setEquipmentType(equipmentType);
        equipmentRepository.saveAndFlush(equipment);
        Long equipmentTypeId = equipmentType.getId();
        // Get all the equipmentList where equipmentType equals to equipmentTypeId
        defaultEquipmentShouldBeFound("equipmentTypeId.equals=" + equipmentTypeId);

        // Get all the equipmentList where equipmentType equals to (equipmentTypeId + 1)
        defaultEquipmentShouldNotBeFound("equipmentTypeId.equals=" + (equipmentTypeId + 1));
    }

    @Test
    @Transactional
    void getAllEquipmentsByPlantLocationIsEqualToSomething() throws Exception {
        PlantLocation plantLocation;
        if (TestUtil.findAll(em, PlantLocation.class).isEmpty()) {
            equipmentRepository.saveAndFlush(equipment);
            plantLocation = PlantLocationResourceIT.createEntity();
        } else {
            plantLocation = TestUtil.findAll(em, PlantLocation.class).getFirst();
        }
        em.persist(plantLocation);
        em.flush();
        equipment.setPlantLocation(plantLocation);
        equipmentRepository.saveAndFlush(equipment);
        Long plantLocationId = plantLocation.getId();
        // Get all the equipmentList where plantLocation equals to plantLocationId
        defaultEquipmentShouldBeFound("plantLocationId.equals=" + plantLocationId);

        // Get all the equipmentList where plantLocation equals to (plantLocationId + 1)
        defaultEquipmentShouldNotBeFound("plantLocationId.equals=" + (plantLocationId + 1));
    }

    @Test
    @Transactional
    void getAllEquipmentsByWeightUomIsEqualToSomething() throws Exception {
        UnitOfMeasure weightUom;
        if (TestUtil.findAll(em, UnitOfMeasure.class).isEmpty()) {
            equipmentRepository.saveAndFlush(equipment);
            weightUom = UnitOfMeasureResourceIT.createEntity();
        } else {
            weightUom = TestUtil.findAll(em, UnitOfMeasure.class).getFirst();
        }
        em.persist(weightUom);
        em.flush();
        equipment.setWeightUom(weightUom);
        equipmentRepository.saveAndFlush(equipment);
        Long weightUomId = weightUom.getId();
        // Get all the equipmentList where weightUom equals to weightUomId
        defaultEquipmentShouldBeFound("weightUomId.equals=" + weightUomId);

        // Get all the equipmentList where weightUom equals to (weightUomId + 1)
        defaultEquipmentShouldNotBeFound("weightUomId.equals=" + (weightUomId + 1));
    }

    @Test
    @Transactional
    void getAllEquipmentsByProcurementInformationIsEqualToSomething() throws Exception {
        ProcurementInformation procurementInformation;
        if (TestUtil.findAll(em, ProcurementInformation.class).isEmpty()) {
            equipmentRepository.saveAndFlush(equipment);
            procurementInformation = ProcurementInformationResourceIT.createEntity();
        } else {
            procurementInformation = TestUtil.findAll(em, ProcurementInformation.class).getFirst();
        }
        em.persist(procurementInformation);
        em.flush();
        equipment.setProcurementInformation(procurementInformation);
        equipmentRepository.saveAndFlush(equipment);
        Long procurementInformationId = procurementInformation.getId();
        // Get all the equipmentList where procurementInformation equals to procurementInformationId
        defaultEquipmentShouldBeFound("procurementInformationId.equals=" + procurementInformationId);

        // Get all the equipmentList where procurementInformation equals to (procurementInformationId + 1)
        defaultEquipmentShouldNotBeFound("procurementInformationId.equals=" + (procurementInformationId + 1));
    }

    @Test
    @Transactional
    void getAllEquipmentsByEhssCriticalTypeIsEqualToSomething() throws Exception {
        EhssCriticalType ehssCriticalType;
        if (TestUtil.findAll(em, EhssCriticalType.class).isEmpty()) {
            equipmentRepository.saveAndFlush(equipment);
            ehssCriticalType = EhssCriticalTypeResourceIT.createEntity();
        } else {
            ehssCriticalType = TestUtil.findAll(em, EhssCriticalType.class).getFirst();
        }
        em.persist(ehssCriticalType);
        em.flush();
        equipment.setEhssCriticalType(ehssCriticalType);
        equipmentRepository.saveAndFlush(equipment);
        Long ehssCriticalTypeId = ehssCriticalType.getId();
        // Get all the equipmentList where ehssCriticalType equals to ehssCriticalTypeId
        defaultEquipmentShouldBeFound("ehssCriticalTypeId.equals=" + ehssCriticalTypeId);

        // Get all the equipmentList where ehssCriticalType equals to (ehssCriticalTypeId + 1)
        defaultEquipmentShouldNotBeFound("ehssCriticalTypeId.equals=" + (ehssCriticalTypeId + 1));
    }

    @Test
    @Transactional
    void getAllEquipmentsByRegulatoryTypeIsEqualToSomething() throws Exception {
        RegulatoryType regulatoryType;
        if (TestUtil.findAll(em, RegulatoryType.class).isEmpty()) {
            equipmentRepository.saveAndFlush(equipment);
            regulatoryType = RegulatoryTypeResourceIT.createEntity();
        } else {
            regulatoryType = TestUtil.findAll(em, RegulatoryType.class).getFirst();
        }
        em.persist(regulatoryType);
        em.flush();
        equipment.setRegulatoryType(regulatoryType);
        equipmentRepository.saveAndFlush(equipment);
        Long regulatoryTypeId = regulatoryType.getId();
        // Get all the equipmentList where regulatoryType equals to regulatoryTypeId
        defaultEquipmentShouldBeFound("regulatoryTypeId.equals=" + regulatoryTypeId);

        // Get all the equipmentList where regulatoryType equals to (regulatoryTypeId + 1)
        defaultEquipmentShouldNotBeFound("regulatoryTypeId.equals=" + (regulatoryTypeId + 1));
    }

    @Test
    @Transactional
    void getAllEquipmentsByEquipmentStatusIsEqualToSomething() throws Exception {
        EquipmentStatus equipmentStatus;
        if (TestUtil.findAll(em, EquipmentStatus.class).isEmpty()) {
            equipmentRepository.saveAndFlush(equipment);
            equipmentStatus = EquipmentStatusResourceIT.createEntity();
        } else {
            equipmentStatus = TestUtil.findAll(em, EquipmentStatus.class).getFirst();
        }
        em.persist(equipmentStatus);
        em.flush();
        equipment.setEquipmentStatus(equipmentStatus);
        equipmentRepository.saveAndFlush(equipment);
        Long equipmentStatusId = equipmentStatus.getId();
        // Get all the equipmentList where equipmentStatus equals to equipmentStatusId
        defaultEquipmentShouldBeFound("equipmentStatusId.equals=" + equipmentStatusId);

        // Get all the equipmentList where equipmentStatus equals to (equipmentStatusId + 1)
        defaultEquipmentShouldNotBeFound("equipmentStatusId.equals=" + (equipmentStatusId + 1));
    }

    @Test
    @Transactional
    void getAllEquipmentsByOwnerIsEqualToSomething() throws Exception {
        OrganizationMember owner;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            equipmentRepository.saveAndFlush(equipment);
            owner = OrganizationMemberResourceIT.createEntity();
        } else {
            owner = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(owner);
        em.flush();
        equipment.setOwner(owner);
        equipmentRepository.saveAndFlush(equipment);
        Long ownerId = owner.getId();
        // Get all the equipmentList where owner equals to ownerId
        defaultEquipmentShouldBeFound("ownerId.equals=" + ownerId);

        // Get all the equipmentList where owner equals to (ownerId + 1)
        defaultEquipmentShouldNotBeFound("ownerId.equals=" + (ownerId + 1));
    }

    @Test
    @Transactional
    void getAllEquipmentsByFixedAssetIsEqualToSomething() throws Exception {
        FixedAsset fixedAsset;
        if (TestUtil.findAll(em, FixedAsset.class).isEmpty()) {
            equipmentRepository.saveAndFlush(equipment);
            fixedAsset = FixedAssetResourceIT.createEntity();
        } else {
            fixedAsset = TestUtil.findAll(em, FixedAsset.class).getFirst();
        }
        em.persist(fixedAsset);
        em.flush();
        equipment.setFixedAsset(fixedAsset);
        equipmentRepository.saveAndFlush(equipment);
        Long fixedAssetId = fixedAsset.getId();
        // Get all the equipmentList where fixedAsset equals to fixedAssetId
        defaultEquipmentShouldBeFound("fixedAssetId.equals=" + fixedAssetId);

        // Get all the equipmentList where fixedAsset equals to (fixedAssetId + 1)
        defaultEquipmentShouldNotBeFound("fixedAssetId.equals=" + (fixedAssetId + 1));
    }

    @Test
    @Transactional
    void getAllEquipmentsByMaterialInventoryIsEqualToSomething() throws Exception {
        MaterialInventory materialInventory;
        if (TestUtil.findAll(em, MaterialInventory.class).isEmpty()) {
            equipmentRepository.saveAndFlush(equipment);
            materialInventory = MaterialInventoryResourceIT.createEntity();
        } else {
            materialInventory = TestUtil.findAll(em, MaterialInventory.class).getFirst();
        }
        em.persist(materialInventory);
        em.flush();
        equipment.setMaterialInventory(materialInventory);
        equipmentRepository.saveAndFlush(equipment);
        Long materialInventoryId = materialInventory.getId();
        // Get all the equipmentList where materialInventory equals to materialInventoryId
        defaultEquipmentShouldBeFound("materialInventoryId.equals=" + materialInventoryId);

        // Get all the equipmentList where materialInventory equals to (materialInventoryId + 1)
        defaultEquipmentShouldNotBeFound("materialInventoryId.equals=" + (materialInventoryId + 1));
    }

    @Test
    @Transactional
    void getAllEquipmentsByWorkTaskIsEqualToSomething() throws Exception {
        WorkTask workTask;
        if (TestUtil.findAll(em, WorkTask.class).isEmpty()) {
            equipmentRepository.saveAndFlush(equipment);
            workTask = WorkTaskResourceIT.createEntity();
        } else {
            workTask = TestUtil.findAll(em, WorkTask.class).getFirst();
        }
        em.persist(workTask);
        em.flush();
        equipment.addWorkTask(workTask);
        equipmentRepository.saveAndFlush(equipment);
        Long workTaskId = workTask.getId();
        // Get all the equipmentList where workTask equals to workTaskId
        defaultEquipmentShouldBeFound("workTaskId.equals=" + workTaskId);

        // Get all the equipmentList where workTask equals to (workTaskId + 1)
        defaultEquipmentShouldNotBeFound("workTaskId.equals=" + (workTaskId + 1));
    }

    private void defaultEquipmentFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultEquipmentShouldBeFound(shouldBeFound);
        defaultEquipmentShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultEquipmentShouldBeFound(String filter) throws Exception {
        restEquipmentMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(equipment.getId().intValue())))
            .andExpect(jsonPath("$.[*].tag").value(hasItem(DEFAULT_TAG)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].modelNumber").value(hasItem(DEFAULT_MODEL_NUMBER)))
            .andExpect(jsonPath("$.[*].serialNumber").value(hasItem(DEFAULT_SERIAL_NUMBER)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].manufactureDate").value(hasItem(DEFAULT_MANUFACTURE_DATE.toString())))
            .andExpect(jsonPath("$.[*].dimension").value(hasItem(DEFAULT_DIMENSION)))
            .andExpect(jsonPath("$.[*].grossWeight").value(hasItem(DEFAULT_GROSS_WEIGHT)))
            .andExpect(jsonPath("$.[*].onServiceDate").value(hasItem(DEFAULT_ON_SERVICE_DATE.toString())))
            .andExpect(jsonPath("$.[*].ehssCritical").value(hasItem(DEFAULT_EHSS_CRITICAL)))
            .andExpect(jsonPath("$.[*].regulatory").value(hasItem(DEFAULT_REGULATORY)))
            .andExpect(jsonPath("$.[*].warrantyStartDate").value(hasItem(DEFAULT_WARRANTY_START_DATE.toString())))
            .andExpect(jsonPath("$.[*].warrantyEndDate").value(hasItem(DEFAULT_WARRANTY_END_DATE.toString())))
            .andExpect(jsonPath("$.[*].disposedDate").value(hasItem(DEFAULT_DISPOSED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restEquipmentMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultEquipmentShouldNotBeFound(String filter) throws Exception {
        restEquipmentMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restEquipmentMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingEquipment() throws Exception {
        // Get the equipment
        restEquipmentMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingEquipment() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the equipment
        Equipment updatedEquipment = equipmentRepository.findById(equipment.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedEquipment are not directly saved in db
        em.detach(updatedEquipment);
        updatedEquipment
            .tag(UPDATED_TAG)
            .description(UPDATED_DESCRIPTION)
            .modelNumber(UPDATED_MODEL_NUMBER)
            .serialNumber(UPDATED_SERIAL_NUMBER)
            .memo(UPDATED_MEMO)
            .manufactureDate(UPDATED_MANUFACTURE_DATE)
            .dimension(UPDATED_DIMENSION)
            .grossWeight(UPDATED_GROSS_WEIGHT)
            .onServiceDate(UPDATED_ON_SERVICE_DATE)
            .ehssCritical(UPDATED_EHSS_CRITICAL)
            .regulatory(UPDATED_REGULATORY)
            .warrantyStartDate(UPDATED_WARRANTY_START_DATE)
            .warrantyEndDate(UPDATED_WARRANTY_END_DATE)
            .disposedDate(UPDATED_DISPOSED_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        EquipmentDTO equipmentDTO = equipmentMapper.toDto(updatedEquipment);

        restEquipmentMockMvc
            .perform(
                put(ENTITY_API_URL_ID, equipmentDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(equipmentDTO))
            )
            .andExpect(status().isOk());

        // Validate the Equipment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedEquipmentToMatchAllProperties(updatedEquipment);
    }

    @Test
    @Transactional
    void putNonExistingEquipment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipment.setId(longCount.incrementAndGet());

        // Create the Equipment
        EquipmentDTO equipmentDTO = equipmentMapper.toDto(equipment);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEquipmentMockMvc
            .perform(
                put(ENTITY_API_URL_ID, equipmentDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(equipmentDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Equipment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchEquipment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipment.setId(longCount.incrementAndGet());

        // Create the Equipment
        EquipmentDTO equipmentDTO = equipmentMapper.toDto(equipment);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEquipmentMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(equipmentDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Equipment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamEquipment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipment.setId(longCount.incrementAndGet());

        // Create the Equipment
        EquipmentDTO equipmentDTO = equipmentMapper.toDto(equipment);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEquipmentMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(equipmentDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Equipment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateEquipmentWithPatch() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the equipment using partial update
        Equipment partialUpdatedEquipment = new Equipment();
        partialUpdatedEquipment.setId(equipment.getId());

        partialUpdatedEquipment
            .description(UPDATED_DESCRIPTION)
            .serialNumber(UPDATED_SERIAL_NUMBER)
            .dimension(UPDATED_DIMENSION)
            .grossWeight(UPDATED_GROSS_WEIGHT)
            .onServiceDate(UPDATED_ON_SERVICE_DATE)
            .ehssCritical(UPDATED_EHSS_CRITICAL)
            .regulatory(UPDATED_REGULATORY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restEquipmentMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEquipment.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEquipment))
            )
            .andExpect(status().isOk());

        // Validate the Equipment in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEquipmentUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedEquipment, equipment),
            getPersistedEquipment(equipment)
        );
    }

    @Test
    @Transactional
    void fullUpdateEquipmentWithPatch() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the equipment using partial update
        Equipment partialUpdatedEquipment = new Equipment();
        partialUpdatedEquipment.setId(equipment.getId());

        partialUpdatedEquipment
            .tag(UPDATED_TAG)
            .description(UPDATED_DESCRIPTION)
            .modelNumber(UPDATED_MODEL_NUMBER)
            .serialNumber(UPDATED_SERIAL_NUMBER)
            .memo(UPDATED_MEMO)
            .manufactureDate(UPDATED_MANUFACTURE_DATE)
            .dimension(UPDATED_DIMENSION)
            .grossWeight(UPDATED_GROSS_WEIGHT)
            .onServiceDate(UPDATED_ON_SERVICE_DATE)
            .ehssCritical(UPDATED_EHSS_CRITICAL)
            .regulatory(UPDATED_REGULATORY)
            .warrantyStartDate(UPDATED_WARRANTY_START_DATE)
            .warrantyEndDate(UPDATED_WARRANTY_END_DATE)
            .disposedDate(UPDATED_DISPOSED_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restEquipmentMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEquipment.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEquipment))
            )
            .andExpect(status().isOk());

        // Validate the Equipment in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEquipmentUpdatableFieldsEquals(partialUpdatedEquipment, getPersistedEquipment(partialUpdatedEquipment));
    }

    @Test
    @Transactional
    void patchNonExistingEquipment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipment.setId(longCount.incrementAndGet());

        // Create the Equipment
        EquipmentDTO equipmentDTO = equipmentMapper.toDto(equipment);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEquipmentMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, equipmentDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(equipmentDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Equipment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchEquipment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipment.setId(longCount.incrementAndGet());

        // Create the Equipment
        EquipmentDTO equipmentDTO = equipmentMapper.toDto(equipment);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEquipmentMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(equipmentDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Equipment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamEquipment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipment.setId(longCount.incrementAndGet());

        // Create the Equipment
        EquipmentDTO equipmentDTO = equipmentMapper.toDto(equipment);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEquipmentMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(equipmentDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Equipment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteEquipment() throws Exception {
        // Initialize the database
        insertedEquipment = equipmentRepository.saveAndFlush(equipment);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the equipment
        restEquipmentMockMvc
            .perform(delete(ENTITY_API_URL_ID, equipment.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return equipmentRepository.count();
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

    protected Equipment getPersistedEquipment(Equipment equipment) {
        return equipmentRepository.findById(equipment.getId()).orElseThrow();
    }

    protected void assertPersistedEquipmentToMatchAllProperties(Equipment expectedEquipment) {
        assertEquipmentAllPropertiesEquals(expectedEquipment, getPersistedEquipment(expectedEquipment));
    }

    protected void assertPersistedEquipmentToMatchUpdatableProperties(Equipment expectedEquipment) {
        assertEquipmentAllUpdatablePropertiesEquals(expectedEquipment, getPersistedEquipment(expectedEquipment));
    }
}
