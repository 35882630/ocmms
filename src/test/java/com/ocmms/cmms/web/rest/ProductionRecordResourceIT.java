package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ProductionRecordAsserts.*;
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
import com.ocmms.cmms.domain.ProductionRecord;
import com.ocmms.cmms.domain.ProductionShiftSchedule;
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.domain.enumeration.ProductionRecordType;
import com.ocmms.cmms.repository.ProductionRecordRepository;
import com.ocmms.cmms.service.ProductionRecordService;
import com.ocmms.cmms.service.dto.ProductionRecordDTO;
import com.ocmms.cmms.service.mapper.ProductionRecordMapper;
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
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link ProductionRecordResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ProductionRecordResourceIT {

    private static final String DEFAULT_RECORD_CODE = "AAAAAAAAAA";
    private static final String UPDATED_RECORD_CODE = "BBBBBBBBBB";

    private static final ZonedDateTime DEFAULT_PERIOD_START = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_PERIOD_START = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_PERIOD_START = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_PERIOD_END = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_PERIOD_END = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_PERIOD_END = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ProductionRecordType DEFAULT_PRODUCTION_TYPE = ProductionRecordType.ACTUAL;
    private static final ProductionRecordType UPDATED_PRODUCTION_TYPE = ProductionRecordType.PLANNED;

    private static final String DEFAULT_PRODUCT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_PRODUCT_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_PRODUCT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_PRODUCT_NAME = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_PRODUCED_QUANTITY = new BigDecimal(1);
    private static final BigDecimal UPDATED_PRODUCED_QUANTITY = new BigDecimal(2);
    private static final BigDecimal SMALLER_PRODUCED_QUANTITY = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_GOOD_QUANTITY = new BigDecimal(1);
    private static final BigDecimal UPDATED_GOOD_QUANTITY = new BigDecimal(2);
    private static final BigDecimal SMALLER_GOOD_QUANTITY = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_SCRAP_QUANTITY = new BigDecimal(1);
    private static final BigDecimal UPDATED_SCRAP_QUANTITY = new BigDecimal(2);
    private static final BigDecimal SMALLER_SCRAP_QUANTITY = new BigDecimal(1 - 1);

    private static final ZonedDateTime DEFAULT_RECORDED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_RECORDED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_RECORDED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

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

    private static final String ENTITY_API_URL = "/api/production-records";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ProductionRecordRepository productionRecordRepository;

    @Mock
    private ProductionRecordRepository productionRecordRepositoryMock;

    @Autowired
    private ProductionRecordMapper productionRecordMapper;

    @Mock
    private ProductionRecordService productionRecordServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restProductionRecordMockMvc;

    private ProductionRecord productionRecord;

    private ProductionRecord insertedProductionRecord;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProductionRecord createEntity(EntityManager em) {
        ProductionRecord productionRecord = new ProductionRecord()
            .recordCode(DEFAULT_RECORD_CODE)
            .periodStart(DEFAULT_PERIOD_START)
            .periodEnd(DEFAULT_PERIOD_END)
            .productionType(DEFAULT_PRODUCTION_TYPE)
            .productCode(DEFAULT_PRODUCT_CODE)
            .productName(DEFAULT_PRODUCT_NAME)
            .producedQuantity(DEFAULT_PRODUCED_QUANTITY)
            .goodQuantity(DEFAULT_GOOD_QUANTITY)
            .scrapQuantity(DEFAULT_SCRAP_QUANTITY)
            .recordedAt(DEFAULT_RECORDED_AT)
            .memo(DEFAULT_MEMO)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
        // Add required entity
        PlantSection plantSection;
        if (TestUtil.findAll(em, PlantSection.class).isEmpty()) {
            plantSection = PlantSectionResourceIT.createEntity();
            em.persist(plantSection);
            em.flush();
        } else {
            plantSection = TestUtil.findAll(em, PlantSection.class).getFirst();
        }
        productionRecord.setPlantSection(plantSection);
        // Add required entity
        UnitOfMeasure unitOfMeasure;
        if (TestUtil.findAll(em, UnitOfMeasure.class).isEmpty()) {
            unitOfMeasure = UnitOfMeasureResourceIT.createEntity();
            em.persist(unitOfMeasure);
            em.flush();
        } else {
            unitOfMeasure = TestUtil.findAll(em, UnitOfMeasure.class).getFirst();
        }
        productionRecord.setUnit(unitOfMeasure);
        return productionRecord;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProductionRecord createUpdatedEntity(EntityManager em) {
        ProductionRecord updatedProductionRecord = new ProductionRecord()
            .recordCode(UPDATED_RECORD_CODE)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .productionType(UPDATED_PRODUCTION_TYPE)
            .productCode(UPDATED_PRODUCT_CODE)
            .productName(UPDATED_PRODUCT_NAME)
            .producedQuantity(UPDATED_PRODUCED_QUANTITY)
            .goodQuantity(UPDATED_GOOD_QUANTITY)
            .scrapQuantity(UPDATED_SCRAP_QUANTITY)
            .recordedAt(UPDATED_RECORDED_AT)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        // Add required entity
        PlantSection plantSection;
        if (TestUtil.findAll(em, PlantSection.class).isEmpty()) {
            plantSection = PlantSectionResourceIT.createUpdatedEntity();
            em.persist(plantSection);
            em.flush();
        } else {
            plantSection = TestUtil.findAll(em, PlantSection.class).getFirst();
        }
        updatedProductionRecord.setPlantSection(plantSection);
        // Add required entity
        UnitOfMeasure unitOfMeasure;
        if (TestUtil.findAll(em, UnitOfMeasure.class).isEmpty()) {
            unitOfMeasure = UnitOfMeasureResourceIT.createUpdatedEntity();
            em.persist(unitOfMeasure);
            em.flush();
        } else {
            unitOfMeasure = TestUtil.findAll(em, UnitOfMeasure.class).getFirst();
        }
        updatedProductionRecord.setUnit(unitOfMeasure);
        return updatedProductionRecord;
    }

    @BeforeEach
    void initTest() {
        productionRecord = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedProductionRecord != null) {
            productionRecordRepository.delete(insertedProductionRecord);
            insertedProductionRecord = null;
        }
    }

    @Test
    @Transactional
    void createProductionRecord() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ProductionRecord
        ProductionRecordDTO productionRecordDTO = productionRecordMapper.toDto(productionRecord);
        var returnedProductionRecordDTO = om.readValue(
            restProductionRecordMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productionRecordDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ProductionRecordDTO.class
        );

        // Validate the ProductionRecord in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedProductionRecord = productionRecordMapper.toEntity(returnedProductionRecordDTO);
        assertProductionRecordUpdatableFieldsEquals(returnedProductionRecord, getPersistedProductionRecord(returnedProductionRecord));

        insertedProductionRecord = returnedProductionRecord;
    }

    @Test
    @Transactional
    void createProductionRecordWithExistingId() throws Exception {
        // Create the ProductionRecord with an existing ID
        productionRecord.setId(1L);
        ProductionRecordDTO productionRecordDTO = productionRecordMapper.toDto(productionRecord);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restProductionRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productionRecordDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ProductionRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkRecordCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        productionRecord.setRecordCode(null);

        // Create the ProductionRecord, which fails.
        ProductionRecordDTO productionRecordDTO = productionRecordMapper.toDto(productionRecord);

        restProductionRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productionRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPeriodStartIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        productionRecord.setPeriodStart(null);

        // Create the ProductionRecord, which fails.
        ProductionRecordDTO productionRecordDTO = productionRecordMapper.toDto(productionRecord);

        restProductionRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productionRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPeriodEndIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        productionRecord.setPeriodEnd(null);

        // Create the ProductionRecord, which fails.
        ProductionRecordDTO productionRecordDTO = productionRecordMapper.toDto(productionRecord);

        restProductionRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productionRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkProductionTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        productionRecord.setProductionType(null);

        // Create the ProductionRecord, which fails.
        ProductionRecordDTO productionRecordDTO = productionRecordMapper.toDto(productionRecord);

        restProductionRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productionRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkProducedQuantityIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        productionRecord.setProducedQuantity(null);

        // Create the ProductionRecord, which fails.
        ProductionRecordDTO productionRecordDTO = productionRecordMapper.toDto(productionRecord);

        restProductionRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productionRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkRecordedAtIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        productionRecord.setRecordedAt(null);

        // Create the ProductionRecord, which fails.
        ProductionRecordDTO productionRecordDTO = productionRecordMapper.toDto(productionRecord);

        restProductionRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productionRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllProductionRecords() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList
        restProductionRecordMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(productionRecord.getId().intValue())))
            .andExpect(jsonPath("$.[*].recordCode").value(hasItem(DEFAULT_RECORD_CODE)))
            .andExpect(jsonPath("$.[*].periodStart").value(hasItem(sameInstant(DEFAULT_PERIOD_START))))
            .andExpect(jsonPath("$.[*].periodEnd").value(hasItem(sameInstant(DEFAULT_PERIOD_END))))
            .andExpect(jsonPath("$.[*].productionType").value(hasItem(DEFAULT_PRODUCTION_TYPE.toString())))
            .andExpect(jsonPath("$.[*].productCode").value(hasItem(DEFAULT_PRODUCT_CODE)))
            .andExpect(jsonPath("$.[*].productName").value(hasItem(DEFAULT_PRODUCT_NAME)))
            .andExpect(jsonPath("$.[*].producedQuantity").value(hasItem(sameNumber(DEFAULT_PRODUCED_QUANTITY))))
            .andExpect(jsonPath("$.[*].goodQuantity").value(hasItem(sameNumber(DEFAULT_GOOD_QUANTITY))))
            .andExpect(jsonPath("$.[*].scrapQuantity").value(hasItem(sameNumber(DEFAULT_SCRAP_QUANTITY))))
            .andExpect(jsonPath("$.[*].recordedAt").value(hasItem(sameInstant(DEFAULT_RECORDED_AT))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProductionRecordsWithEagerRelationshipsIsEnabled() throws Exception {
        when(productionRecordServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProductionRecordMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(productionRecordServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProductionRecordsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(productionRecordServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProductionRecordMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(productionRecordRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getProductionRecord() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get the productionRecord
        restProductionRecordMockMvc
            .perform(get(ENTITY_API_URL_ID, productionRecord.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(productionRecord.getId().intValue()))
            .andExpect(jsonPath("$.recordCode").value(DEFAULT_RECORD_CODE))
            .andExpect(jsonPath("$.periodStart").value(sameInstant(DEFAULT_PERIOD_START)))
            .andExpect(jsonPath("$.periodEnd").value(sameInstant(DEFAULT_PERIOD_END)))
            .andExpect(jsonPath("$.productionType").value(DEFAULT_PRODUCTION_TYPE.toString()))
            .andExpect(jsonPath("$.productCode").value(DEFAULT_PRODUCT_CODE))
            .andExpect(jsonPath("$.productName").value(DEFAULT_PRODUCT_NAME))
            .andExpect(jsonPath("$.producedQuantity").value(sameNumber(DEFAULT_PRODUCED_QUANTITY)))
            .andExpect(jsonPath("$.goodQuantity").value(sameNumber(DEFAULT_GOOD_QUANTITY)))
            .andExpect(jsonPath("$.scrapQuantity").value(sameNumber(DEFAULT_SCRAP_QUANTITY)))
            .andExpect(jsonPath("$.recordedAt").value(sameInstant(DEFAULT_RECORDED_AT)))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getProductionRecordsByIdFiltering() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        Long id = productionRecord.getId();

        defaultProductionRecordFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultProductionRecordFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultProductionRecordFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllProductionRecordsByRecordCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where recordCode equals to
        defaultProductionRecordFiltering("recordCode.equals=" + DEFAULT_RECORD_CODE, "recordCode.equals=" + UPDATED_RECORD_CODE);
    }

    @Test
    @Transactional
    void getAllProductionRecordsByRecordCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where recordCode in
        defaultProductionRecordFiltering(
            "recordCode.in=" + DEFAULT_RECORD_CODE + "," + UPDATED_RECORD_CODE,
            "recordCode.in=" + UPDATED_RECORD_CODE
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByRecordCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where recordCode is not null
        defaultProductionRecordFiltering("recordCode.specified=true", "recordCode.specified=false");
    }

    @Test
    @Transactional
    void getAllProductionRecordsByRecordCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where recordCode contains
        defaultProductionRecordFiltering("recordCode.contains=" + DEFAULT_RECORD_CODE, "recordCode.contains=" + UPDATED_RECORD_CODE);
    }

    @Test
    @Transactional
    void getAllProductionRecordsByRecordCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where recordCode does not contain
        defaultProductionRecordFiltering(
            "recordCode.doesNotContain=" + UPDATED_RECORD_CODE,
            "recordCode.doesNotContain=" + DEFAULT_RECORD_CODE
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByPeriodStartIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where periodStart equals to
        defaultProductionRecordFiltering("periodStart.equals=" + DEFAULT_PERIOD_START, "periodStart.equals=" + UPDATED_PERIOD_START);
    }

    @Test
    @Transactional
    void getAllProductionRecordsByPeriodStartIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where periodStart in
        defaultProductionRecordFiltering(
            "periodStart.in=" + DEFAULT_PERIOD_START + "," + UPDATED_PERIOD_START,
            "periodStart.in=" + UPDATED_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByPeriodStartIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where periodStart is not null
        defaultProductionRecordFiltering("periodStart.specified=true", "periodStart.specified=false");
    }

    @Test
    @Transactional
    void getAllProductionRecordsByPeriodStartIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where periodStart is greater than or equal to
        defaultProductionRecordFiltering(
            "periodStart.greaterThanOrEqual=" + DEFAULT_PERIOD_START,
            "periodStart.greaterThanOrEqual=" + UPDATED_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByPeriodStartIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where periodStart is less than or equal to
        defaultProductionRecordFiltering(
            "periodStart.lessThanOrEqual=" + DEFAULT_PERIOD_START,
            "periodStart.lessThanOrEqual=" + SMALLER_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByPeriodStartIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where periodStart is less than
        defaultProductionRecordFiltering("periodStart.lessThan=" + UPDATED_PERIOD_START, "periodStart.lessThan=" + DEFAULT_PERIOD_START);
    }

    @Test
    @Transactional
    void getAllProductionRecordsByPeriodStartIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where periodStart is greater than
        defaultProductionRecordFiltering(
            "periodStart.greaterThan=" + SMALLER_PERIOD_START,
            "periodStart.greaterThan=" + DEFAULT_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByPeriodEndIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where periodEnd equals to
        defaultProductionRecordFiltering("periodEnd.equals=" + DEFAULT_PERIOD_END, "periodEnd.equals=" + UPDATED_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllProductionRecordsByPeriodEndIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where periodEnd in
        defaultProductionRecordFiltering(
            "periodEnd.in=" + DEFAULT_PERIOD_END + "," + UPDATED_PERIOD_END,
            "periodEnd.in=" + UPDATED_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByPeriodEndIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where periodEnd is not null
        defaultProductionRecordFiltering("periodEnd.specified=true", "periodEnd.specified=false");
    }

    @Test
    @Transactional
    void getAllProductionRecordsByPeriodEndIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where periodEnd is greater than or equal to
        defaultProductionRecordFiltering(
            "periodEnd.greaterThanOrEqual=" + DEFAULT_PERIOD_END,
            "periodEnd.greaterThanOrEqual=" + UPDATED_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByPeriodEndIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where periodEnd is less than or equal to
        defaultProductionRecordFiltering(
            "periodEnd.lessThanOrEqual=" + DEFAULT_PERIOD_END,
            "periodEnd.lessThanOrEqual=" + SMALLER_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByPeriodEndIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where periodEnd is less than
        defaultProductionRecordFiltering("periodEnd.lessThan=" + UPDATED_PERIOD_END, "periodEnd.lessThan=" + DEFAULT_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllProductionRecordsByPeriodEndIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where periodEnd is greater than
        defaultProductionRecordFiltering("periodEnd.greaterThan=" + SMALLER_PERIOD_END, "periodEnd.greaterThan=" + DEFAULT_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllProductionRecordsByProductionTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where productionType equals to
        defaultProductionRecordFiltering(
            "productionType.equals=" + DEFAULT_PRODUCTION_TYPE,
            "productionType.equals=" + UPDATED_PRODUCTION_TYPE
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByProductionTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where productionType in
        defaultProductionRecordFiltering(
            "productionType.in=" + DEFAULT_PRODUCTION_TYPE + "," + UPDATED_PRODUCTION_TYPE,
            "productionType.in=" + UPDATED_PRODUCTION_TYPE
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByProductionTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where productionType is not null
        defaultProductionRecordFiltering("productionType.specified=true", "productionType.specified=false");
    }

    @Test
    @Transactional
    void getAllProductionRecordsByProductCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where productCode equals to
        defaultProductionRecordFiltering("productCode.equals=" + DEFAULT_PRODUCT_CODE, "productCode.equals=" + UPDATED_PRODUCT_CODE);
    }

    @Test
    @Transactional
    void getAllProductionRecordsByProductCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where productCode in
        defaultProductionRecordFiltering(
            "productCode.in=" + DEFAULT_PRODUCT_CODE + "," + UPDATED_PRODUCT_CODE,
            "productCode.in=" + UPDATED_PRODUCT_CODE
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByProductCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where productCode is not null
        defaultProductionRecordFiltering("productCode.specified=true", "productCode.specified=false");
    }

    @Test
    @Transactional
    void getAllProductionRecordsByProductCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where productCode contains
        defaultProductionRecordFiltering("productCode.contains=" + DEFAULT_PRODUCT_CODE, "productCode.contains=" + UPDATED_PRODUCT_CODE);
    }

    @Test
    @Transactional
    void getAllProductionRecordsByProductCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where productCode does not contain
        defaultProductionRecordFiltering(
            "productCode.doesNotContain=" + UPDATED_PRODUCT_CODE,
            "productCode.doesNotContain=" + DEFAULT_PRODUCT_CODE
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByProductNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where productName equals to
        defaultProductionRecordFiltering("productName.equals=" + DEFAULT_PRODUCT_NAME, "productName.equals=" + UPDATED_PRODUCT_NAME);
    }

    @Test
    @Transactional
    void getAllProductionRecordsByProductNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where productName in
        defaultProductionRecordFiltering(
            "productName.in=" + DEFAULT_PRODUCT_NAME + "," + UPDATED_PRODUCT_NAME,
            "productName.in=" + UPDATED_PRODUCT_NAME
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByProductNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where productName is not null
        defaultProductionRecordFiltering("productName.specified=true", "productName.specified=false");
    }

    @Test
    @Transactional
    void getAllProductionRecordsByProductNameContainsSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where productName contains
        defaultProductionRecordFiltering("productName.contains=" + DEFAULT_PRODUCT_NAME, "productName.contains=" + UPDATED_PRODUCT_NAME);
    }

    @Test
    @Transactional
    void getAllProductionRecordsByProductNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where productName does not contain
        defaultProductionRecordFiltering(
            "productName.doesNotContain=" + UPDATED_PRODUCT_NAME,
            "productName.doesNotContain=" + DEFAULT_PRODUCT_NAME
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByProducedQuantityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where producedQuantity equals to
        defaultProductionRecordFiltering(
            "producedQuantity.equals=" + DEFAULT_PRODUCED_QUANTITY,
            "producedQuantity.equals=" + UPDATED_PRODUCED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByProducedQuantityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where producedQuantity in
        defaultProductionRecordFiltering(
            "producedQuantity.in=" + DEFAULT_PRODUCED_QUANTITY + "," + UPDATED_PRODUCED_QUANTITY,
            "producedQuantity.in=" + UPDATED_PRODUCED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByProducedQuantityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where producedQuantity is not null
        defaultProductionRecordFiltering("producedQuantity.specified=true", "producedQuantity.specified=false");
    }

    @Test
    @Transactional
    void getAllProductionRecordsByProducedQuantityIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where producedQuantity is greater than or equal to
        defaultProductionRecordFiltering(
            "producedQuantity.greaterThanOrEqual=" + DEFAULT_PRODUCED_QUANTITY,
            "producedQuantity.greaterThanOrEqual=" + UPDATED_PRODUCED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByProducedQuantityIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where producedQuantity is less than or equal to
        defaultProductionRecordFiltering(
            "producedQuantity.lessThanOrEqual=" + DEFAULT_PRODUCED_QUANTITY,
            "producedQuantity.lessThanOrEqual=" + SMALLER_PRODUCED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByProducedQuantityIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where producedQuantity is less than
        defaultProductionRecordFiltering(
            "producedQuantity.lessThan=" + UPDATED_PRODUCED_QUANTITY,
            "producedQuantity.lessThan=" + DEFAULT_PRODUCED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByProducedQuantityIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where producedQuantity is greater than
        defaultProductionRecordFiltering(
            "producedQuantity.greaterThan=" + SMALLER_PRODUCED_QUANTITY,
            "producedQuantity.greaterThan=" + DEFAULT_PRODUCED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByGoodQuantityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where goodQuantity equals to
        defaultProductionRecordFiltering("goodQuantity.equals=" + DEFAULT_GOOD_QUANTITY, "goodQuantity.equals=" + UPDATED_GOOD_QUANTITY);
    }

    @Test
    @Transactional
    void getAllProductionRecordsByGoodQuantityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where goodQuantity in
        defaultProductionRecordFiltering(
            "goodQuantity.in=" + DEFAULT_GOOD_QUANTITY + "," + UPDATED_GOOD_QUANTITY,
            "goodQuantity.in=" + UPDATED_GOOD_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByGoodQuantityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where goodQuantity is not null
        defaultProductionRecordFiltering("goodQuantity.specified=true", "goodQuantity.specified=false");
    }

    @Test
    @Transactional
    void getAllProductionRecordsByGoodQuantityIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where goodQuantity is greater than or equal to
        defaultProductionRecordFiltering(
            "goodQuantity.greaterThanOrEqual=" + DEFAULT_GOOD_QUANTITY,
            "goodQuantity.greaterThanOrEqual=" + UPDATED_GOOD_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByGoodQuantityIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where goodQuantity is less than or equal to
        defaultProductionRecordFiltering(
            "goodQuantity.lessThanOrEqual=" + DEFAULT_GOOD_QUANTITY,
            "goodQuantity.lessThanOrEqual=" + SMALLER_GOOD_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByGoodQuantityIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where goodQuantity is less than
        defaultProductionRecordFiltering(
            "goodQuantity.lessThan=" + UPDATED_GOOD_QUANTITY,
            "goodQuantity.lessThan=" + DEFAULT_GOOD_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByGoodQuantityIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where goodQuantity is greater than
        defaultProductionRecordFiltering(
            "goodQuantity.greaterThan=" + SMALLER_GOOD_QUANTITY,
            "goodQuantity.greaterThan=" + DEFAULT_GOOD_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByScrapQuantityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where scrapQuantity equals to
        defaultProductionRecordFiltering(
            "scrapQuantity.equals=" + DEFAULT_SCRAP_QUANTITY,
            "scrapQuantity.equals=" + UPDATED_SCRAP_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByScrapQuantityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where scrapQuantity in
        defaultProductionRecordFiltering(
            "scrapQuantity.in=" + DEFAULT_SCRAP_QUANTITY + "," + UPDATED_SCRAP_QUANTITY,
            "scrapQuantity.in=" + UPDATED_SCRAP_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByScrapQuantityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where scrapQuantity is not null
        defaultProductionRecordFiltering("scrapQuantity.specified=true", "scrapQuantity.specified=false");
    }

    @Test
    @Transactional
    void getAllProductionRecordsByScrapQuantityIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where scrapQuantity is greater than or equal to
        defaultProductionRecordFiltering(
            "scrapQuantity.greaterThanOrEqual=" + DEFAULT_SCRAP_QUANTITY,
            "scrapQuantity.greaterThanOrEqual=" + UPDATED_SCRAP_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByScrapQuantityIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where scrapQuantity is less than or equal to
        defaultProductionRecordFiltering(
            "scrapQuantity.lessThanOrEqual=" + DEFAULT_SCRAP_QUANTITY,
            "scrapQuantity.lessThanOrEqual=" + SMALLER_SCRAP_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByScrapQuantityIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where scrapQuantity is less than
        defaultProductionRecordFiltering(
            "scrapQuantity.lessThan=" + UPDATED_SCRAP_QUANTITY,
            "scrapQuantity.lessThan=" + DEFAULT_SCRAP_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByScrapQuantityIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where scrapQuantity is greater than
        defaultProductionRecordFiltering(
            "scrapQuantity.greaterThan=" + SMALLER_SCRAP_QUANTITY,
            "scrapQuantity.greaterThan=" + DEFAULT_SCRAP_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByRecordedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where recordedAt equals to
        defaultProductionRecordFiltering("recordedAt.equals=" + DEFAULT_RECORDED_AT, "recordedAt.equals=" + UPDATED_RECORDED_AT);
    }

    @Test
    @Transactional
    void getAllProductionRecordsByRecordedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where recordedAt in
        defaultProductionRecordFiltering(
            "recordedAt.in=" + DEFAULT_RECORDED_AT + "," + UPDATED_RECORDED_AT,
            "recordedAt.in=" + UPDATED_RECORDED_AT
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByRecordedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where recordedAt is not null
        defaultProductionRecordFiltering("recordedAt.specified=true", "recordedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllProductionRecordsByRecordedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where recordedAt is greater than or equal to
        defaultProductionRecordFiltering(
            "recordedAt.greaterThanOrEqual=" + DEFAULT_RECORDED_AT,
            "recordedAt.greaterThanOrEqual=" + UPDATED_RECORDED_AT
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByRecordedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where recordedAt is less than or equal to
        defaultProductionRecordFiltering(
            "recordedAt.lessThanOrEqual=" + DEFAULT_RECORDED_AT,
            "recordedAt.lessThanOrEqual=" + SMALLER_RECORDED_AT
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByRecordedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where recordedAt is less than
        defaultProductionRecordFiltering("recordedAt.lessThan=" + UPDATED_RECORDED_AT, "recordedAt.lessThan=" + DEFAULT_RECORDED_AT);
    }

    @Test
    @Transactional
    void getAllProductionRecordsByRecordedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where recordedAt is greater than
        defaultProductionRecordFiltering("recordedAt.greaterThan=" + SMALLER_RECORDED_AT, "recordedAt.greaterThan=" + DEFAULT_RECORDED_AT);
    }

    @Test
    @Transactional
    void getAllProductionRecordsByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where memo equals to
        defaultProductionRecordFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllProductionRecordsByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where memo in
        defaultProductionRecordFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllProductionRecordsByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where memo is not null
        defaultProductionRecordFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllProductionRecordsByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where memo contains
        defaultProductionRecordFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllProductionRecordsByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where memo does not contain
        defaultProductionRecordFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllProductionRecordsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where createdBy equals to
        defaultProductionRecordFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProductionRecordsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where createdBy in
        defaultProductionRecordFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where createdBy is not null
        defaultProductionRecordFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProductionRecordsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where createdBy contains
        defaultProductionRecordFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProductionRecordsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where createdBy does not contain
        defaultProductionRecordFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where createdDate equals to
        defaultProductionRecordFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllProductionRecordsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where createdDate in
        defaultProductionRecordFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where createdDate is not null
        defaultProductionRecordFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProductionRecordsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where lastModifiedBy equals to
        defaultProductionRecordFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where lastModifiedBy in
        defaultProductionRecordFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where lastModifiedBy is not null
        defaultProductionRecordFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProductionRecordsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where lastModifiedBy contains
        defaultProductionRecordFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where lastModifiedBy does not contain
        defaultProductionRecordFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where lastModifiedDate equals to
        defaultProductionRecordFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where lastModifiedDate in
        defaultProductionRecordFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProductionRecordsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        // Get all the productionRecordList where lastModifiedDate is not null
        defaultProductionRecordFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProductionRecordsByProductionShiftScheduleIsEqualToSomething() throws Exception {
        ProductionShiftSchedule productionShiftSchedule;
        if (TestUtil.findAll(em, ProductionShiftSchedule.class).isEmpty()) {
            productionRecordRepository.saveAndFlush(productionRecord);
            productionShiftSchedule = ProductionShiftScheduleResourceIT.createEntity(em);
        } else {
            productionShiftSchedule = TestUtil.findAll(em, ProductionShiftSchedule.class).getFirst();
        }
        em.persist(productionShiftSchedule);
        em.flush();
        productionRecord.setProductionShiftSchedule(productionShiftSchedule);
        productionRecordRepository.saveAndFlush(productionRecord);
        Long productionShiftScheduleId = productionShiftSchedule.getId();
        // Get all the productionRecordList where productionShiftSchedule equals to productionShiftScheduleId
        defaultProductionRecordShouldBeFound("productionShiftScheduleId.equals=" + productionShiftScheduleId);

        // Get all the productionRecordList where productionShiftSchedule equals to (productionShiftScheduleId + 1)
        defaultProductionRecordShouldNotBeFound("productionShiftScheduleId.equals=" + (productionShiftScheduleId + 1));
    }

    @Test
    @Transactional
    void getAllProductionRecordsByPlantSectionIsEqualToSomething() throws Exception {
        PlantSection plantSection;
        if (TestUtil.findAll(em, PlantSection.class).isEmpty()) {
            productionRecordRepository.saveAndFlush(productionRecord);
            plantSection = PlantSectionResourceIT.createEntity();
        } else {
            plantSection = TestUtil.findAll(em, PlantSection.class).getFirst();
        }
        em.persist(plantSection);
        em.flush();
        productionRecord.setPlantSection(plantSection);
        productionRecordRepository.saveAndFlush(productionRecord);
        Long plantSectionId = plantSection.getId();
        // Get all the productionRecordList where plantSection equals to plantSectionId
        defaultProductionRecordShouldBeFound("plantSectionId.equals=" + plantSectionId);

        // Get all the productionRecordList where plantSection equals to (plantSectionId + 1)
        defaultProductionRecordShouldNotBeFound("plantSectionId.equals=" + (plantSectionId + 1));
    }

    @Test
    @Transactional
    void getAllProductionRecordsByUnitIsEqualToSomething() throws Exception {
        UnitOfMeasure unit;
        if (TestUtil.findAll(em, UnitOfMeasure.class).isEmpty()) {
            productionRecordRepository.saveAndFlush(productionRecord);
            unit = UnitOfMeasureResourceIT.createEntity();
        } else {
            unit = TestUtil.findAll(em, UnitOfMeasure.class).getFirst();
        }
        em.persist(unit);
        em.flush();
        productionRecord.setUnit(unit);
        productionRecordRepository.saveAndFlush(productionRecord);
        Long unitId = unit.getId();
        // Get all the productionRecordList where unit equals to unitId
        defaultProductionRecordShouldBeFound("unitId.equals=" + unitId);

        // Get all the productionRecordList where unit equals to (unitId + 1)
        defaultProductionRecordShouldNotBeFound("unitId.equals=" + (unitId + 1));
    }

    @Test
    @Transactional
    void getAllProductionRecordsByProcessOrderIsEqualToSomething() throws Exception {
        ProcessOrder processOrder;
        if (TestUtil.findAll(em, ProcessOrder.class).isEmpty()) {
            productionRecordRepository.saveAndFlush(productionRecord);
            processOrder = ProcessOrderResourceIT.createEntity();
        } else {
            processOrder = TestUtil.findAll(em, ProcessOrder.class).getFirst();
        }
        em.persist(processOrder);
        em.flush();
        productionRecord.setProcessOrder(processOrder);
        productionRecordRepository.saveAndFlush(productionRecord);
        Long processOrderId = processOrder.getId();
        // Get all the productionRecordList where processOrder equals to processOrderId
        defaultProductionRecordShouldBeFound("processOrderId.equals=" + processOrderId);

        // Get all the productionRecordList where processOrder equals to (processOrderId + 1)
        defaultProductionRecordShouldNotBeFound("processOrderId.equals=" + (processOrderId + 1));
    }

    private void defaultProductionRecordFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultProductionRecordShouldBeFound(shouldBeFound);
        defaultProductionRecordShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultProductionRecordShouldBeFound(String filter) throws Exception {
        restProductionRecordMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(productionRecord.getId().intValue())))
            .andExpect(jsonPath("$.[*].recordCode").value(hasItem(DEFAULT_RECORD_CODE)))
            .andExpect(jsonPath("$.[*].periodStart").value(hasItem(sameInstant(DEFAULT_PERIOD_START))))
            .andExpect(jsonPath("$.[*].periodEnd").value(hasItem(sameInstant(DEFAULT_PERIOD_END))))
            .andExpect(jsonPath("$.[*].productionType").value(hasItem(DEFAULT_PRODUCTION_TYPE.toString())))
            .andExpect(jsonPath("$.[*].productCode").value(hasItem(DEFAULT_PRODUCT_CODE)))
            .andExpect(jsonPath("$.[*].productName").value(hasItem(DEFAULT_PRODUCT_NAME)))
            .andExpect(jsonPath("$.[*].producedQuantity").value(hasItem(sameNumber(DEFAULT_PRODUCED_QUANTITY))))
            .andExpect(jsonPath("$.[*].goodQuantity").value(hasItem(sameNumber(DEFAULT_GOOD_QUANTITY))))
            .andExpect(jsonPath("$.[*].scrapQuantity").value(hasItem(sameNumber(DEFAULT_SCRAP_QUANTITY))))
            .andExpect(jsonPath("$.[*].recordedAt").value(hasItem(sameInstant(DEFAULT_RECORDED_AT))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restProductionRecordMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultProductionRecordShouldNotBeFound(String filter) throws Exception {
        restProductionRecordMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restProductionRecordMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingProductionRecord() throws Exception {
        // Get the productionRecord
        restProductionRecordMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingProductionRecord() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the productionRecord
        ProductionRecord updatedProductionRecord = productionRecordRepository.findById(productionRecord.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedProductionRecord are not directly saved in db
        em.detach(updatedProductionRecord);
        updatedProductionRecord
            .recordCode(UPDATED_RECORD_CODE)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .productionType(UPDATED_PRODUCTION_TYPE)
            .productCode(UPDATED_PRODUCT_CODE)
            .productName(UPDATED_PRODUCT_NAME)
            .producedQuantity(UPDATED_PRODUCED_QUANTITY)
            .goodQuantity(UPDATED_GOOD_QUANTITY)
            .scrapQuantity(UPDATED_SCRAP_QUANTITY)
            .recordedAt(UPDATED_RECORDED_AT)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        ProductionRecordDTO productionRecordDTO = productionRecordMapper.toDto(updatedProductionRecord);

        restProductionRecordMockMvc
            .perform(
                put(ENTITY_API_URL_ID, productionRecordDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(productionRecordDTO))
            )
            .andExpect(status().isOk());

        // Validate the ProductionRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedProductionRecordToMatchAllProperties(updatedProductionRecord);
    }

    @Test
    @Transactional
    void putNonExistingProductionRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productionRecord.setId(longCount.incrementAndGet());

        // Create the ProductionRecord
        ProductionRecordDTO productionRecordDTO = productionRecordMapper.toDto(productionRecord);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProductionRecordMockMvc
            .perform(
                put(ENTITY_API_URL_ID, productionRecordDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(productionRecordDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProductionRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchProductionRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productionRecord.setId(longCount.incrementAndGet());

        // Create the ProductionRecord
        ProductionRecordDTO productionRecordDTO = productionRecordMapper.toDto(productionRecord);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProductionRecordMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(productionRecordDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProductionRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamProductionRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productionRecord.setId(longCount.incrementAndGet());

        // Create the ProductionRecord
        ProductionRecordDTO productionRecordDTO = productionRecordMapper.toDto(productionRecord);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProductionRecordMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productionRecordDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProductionRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateProductionRecordWithPatch() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the productionRecord using partial update
        ProductionRecord partialUpdatedProductionRecord = new ProductionRecord();
        partialUpdatedProductionRecord.setId(productionRecord.getId());

        partialUpdatedProductionRecord
            .recordCode(UPDATED_RECORD_CODE)
            .periodEnd(UPDATED_PERIOD_END)
            .productionType(UPDATED_PRODUCTION_TYPE)
            .productCode(UPDATED_PRODUCT_CODE)
            .productName(UPDATED_PRODUCT_NAME)
            .producedQuantity(UPDATED_PRODUCED_QUANTITY)
            .recordedAt(UPDATED_RECORDED_AT)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restProductionRecordMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProductionRecord.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProductionRecord))
            )
            .andExpect(status().isOk());

        // Validate the ProductionRecord in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProductionRecordUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedProductionRecord, productionRecord),
            getPersistedProductionRecord(productionRecord)
        );
    }

    @Test
    @Transactional
    void fullUpdateProductionRecordWithPatch() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the productionRecord using partial update
        ProductionRecord partialUpdatedProductionRecord = new ProductionRecord();
        partialUpdatedProductionRecord.setId(productionRecord.getId());

        partialUpdatedProductionRecord
            .recordCode(UPDATED_RECORD_CODE)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .productionType(UPDATED_PRODUCTION_TYPE)
            .productCode(UPDATED_PRODUCT_CODE)
            .productName(UPDATED_PRODUCT_NAME)
            .producedQuantity(UPDATED_PRODUCED_QUANTITY)
            .goodQuantity(UPDATED_GOOD_QUANTITY)
            .scrapQuantity(UPDATED_SCRAP_QUANTITY)
            .recordedAt(UPDATED_RECORDED_AT)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restProductionRecordMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProductionRecord.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProductionRecord))
            )
            .andExpect(status().isOk());

        // Validate the ProductionRecord in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProductionRecordUpdatableFieldsEquals(
            partialUpdatedProductionRecord,
            getPersistedProductionRecord(partialUpdatedProductionRecord)
        );
    }

    @Test
    @Transactional
    void patchNonExistingProductionRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productionRecord.setId(longCount.incrementAndGet());

        // Create the ProductionRecord
        ProductionRecordDTO productionRecordDTO = productionRecordMapper.toDto(productionRecord);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProductionRecordMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, productionRecordDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(productionRecordDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProductionRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchProductionRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productionRecord.setId(longCount.incrementAndGet());

        // Create the ProductionRecord
        ProductionRecordDTO productionRecordDTO = productionRecordMapper.toDto(productionRecord);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProductionRecordMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(productionRecordDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProductionRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamProductionRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productionRecord.setId(longCount.incrementAndGet());

        // Create the ProductionRecord
        ProductionRecordDTO productionRecordDTO = productionRecordMapper.toDto(productionRecord);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProductionRecordMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(productionRecordDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProductionRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteProductionRecord() throws Exception {
        // Initialize the database
        insertedProductionRecord = productionRecordRepository.saveAndFlush(productionRecord);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the productionRecord
        restProductionRecordMockMvc
            .perform(delete(ENTITY_API_URL_ID, productionRecord.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return productionRecordRepository.count();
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

    protected ProductionRecord getPersistedProductionRecord(ProductionRecord productionRecord) {
        return productionRecordRepository.findById(productionRecord.getId()).orElseThrow();
    }

    protected void assertPersistedProductionRecordToMatchAllProperties(ProductionRecord expectedProductionRecord) {
        assertProductionRecordAllPropertiesEquals(expectedProductionRecord, getPersistedProductionRecord(expectedProductionRecord));
    }

    protected void assertPersistedProductionRecordToMatchUpdatableProperties(ProductionRecord expectedProductionRecord) {
        assertProductionRecordAllUpdatablePropertiesEquals(
            expectedProductionRecord,
            getPersistedProductionRecord(expectedProductionRecord)
        );
    }
}
