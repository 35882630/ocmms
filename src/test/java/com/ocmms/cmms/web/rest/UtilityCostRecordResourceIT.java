package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.UtilityCostRecordAsserts.*;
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
import com.ocmms.cmms.domain.UtilityCostRecord;
import com.ocmms.cmms.domain.UtilityMeter;
import com.ocmms.cmms.domain.enumeration.UtilityCostType;
import com.ocmms.cmms.domain.enumeration.UtilityType;
import com.ocmms.cmms.repository.UtilityCostRecordRepository;
import com.ocmms.cmms.service.UtilityCostRecordService;
import com.ocmms.cmms.service.dto.UtilityCostRecordDTO;
import com.ocmms.cmms.service.mapper.UtilityCostRecordMapper;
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
 * Integration tests for the {@link UtilityCostRecordResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class UtilityCostRecordResourceIT {

    private static final String DEFAULT_COST_RECORD_CODE = "AAAAAAAAAA";
    private static final String UPDATED_COST_RECORD_CODE = "BBBBBBBBBB";

    private static final UtilityType DEFAULT_UTILITY_TYPE = UtilityType.ELECTRICITY;
    private static final UtilityType UPDATED_UTILITY_TYPE = UtilityType.WATER;

    private static final UtilityCostType DEFAULT_COST_TYPE = UtilityCostType.CONSUMPTION;
    private static final UtilityCostType UPDATED_COST_TYPE = UtilityCostType.DEMAND;

    private static final ZonedDateTime DEFAULT_PERIOD_START = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_PERIOD_START = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_PERIOD_START = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_PERIOD_END = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_PERIOD_END = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_PERIOD_END = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final BigDecimal DEFAULT_USAGE_QUANTITY = new BigDecimal(1);
    private static final BigDecimal UPDATED_USAGE_QUANTITY = new BigDecimal(2);
    private static final BigDecimal SMALLER_USAGE_QUANTITY = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_UNIT_PRICE = new BigDecimal(1);
    private static final BigDecimal UPDATED_UNIT_PRICE = new BigDecimal(2);
    private static final BigDecimal SMALLER_UNIT_PRICE = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_FIXED_CHARGE = new BigDecimal(1);
    private static final BigDecimal UPDATED_FIXED_CHARGE = new BigDecimal(2);
    private static final BigDecimal SMALLER_FIXED_CHARGE = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_TAX_AMOUNT = new BigDecimal(1);
    private static final BigDecimal UPDATED_TAX_AMOUNT = new BigDecimal(2);
    private static final BigDecimal SMALLER_TAX_AMOUNT = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_TOTAL_AMOUNT = new BigDecimal(1);
    private static final BigDecimal UPDATED_TOTAL_AMOUNT = new BigDecimal(2);
    private static final BigDecimal SMALLER_TOTAL_AMOUNT = new BigDecimal(1 - 1);

    private static final String DEFAULT_INVOICE_NUMBER = "AAAAAAAAAA";
    private static final String UPDATED_INVOICE_NUMBER = "BBBBBBBBBB";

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

    private static final String ENTITY_API_URL = "/api/utility-cost-records";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private UtilityCostRecordRepository utilityCostRecordRepository;

    @Mock
    private UtilityCostRecordRepository utilityCostRecordRepositoryMock;

    @Autowired
    private UtilityCostRecordMapper utilityCostRecordMapper;

    @Mock
    private UtilityCostRecordService utilityCostRecordServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restUtilityCostRecordMockMvc;

    private UtilityCostRecord utilityCostRecord;

    private UtilityCostRecord insertedUtilityCostRecord;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static UtilityCostRecord createEntity(EntityManager em) {
        UtilityCostRecord utilityCostRecord = new UtilityCostRecord()
            .costRecordCode(DEFAULT_COST_RECORD_CODE)
            .utilityType(DEFAULT_UTILITY_TYPE)
            .costType(DEFAULT_COST_TYPE)
            .periodStart(DEFAULT_PERIOD_START)
            .periodEnd(DEFAULT_PERIOD_END)
            .usageQuantity(DEFAULT_USAGE_QUANTITY)
            .unitPrice(DEFAULT_UNIT_PRICE)
            .fixedCharge(DEFAULT_FIXED_CHARGE)
            .taxAmount(DEFAULT_TAX_AMOUNT)
            .totalAmount(DEFAULT_TOTAL_AMOUNT)
            .invoiceNumber(DEFAULT_INVOICE_NUMBER)
            .recordedAt(DEFAULT_RECORDED_AT)
            .memo(DEFAULT_MEMO)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
        // Add required entity
        UtilityMeter utilityMeter;
        if (TestUtil.findAll(em, UtilityMeter.class).isEmpty()) {
            utilityMeter = UtilityMeterResourceIT.createEntity(em);
            em.persist(utilityMeter);
            em.flush();
        } else {
            utilityMeter = TestUtil.findAll(em, UtilityMeter.class).getFirst();
        }
        utilityCostRecord.setMeter(utilityMeter);
        // Add required entity
        Currency currency;
        if (TestUtil.findAll(em, Currency.class).isEmpty()) {
            currency = CurrencyResourceIT.createEntity();
            em.persist(currency);
            em.flush();
        } else {
            currency = TestUtil.findAll(em, Currency.class).getFirst();
        }
        utilityCostRecord.setCurrency(currency);
        return utilityCostRecord;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static UtilityCostRecord createUpdatedEntity(EntityManager em) {
        UtilityCostRecord updatedUtilityCostRecord = new UtilityCostRecord()
            .costRecordCode(UPDATED_COST_RECORD_CODE)
            .utilityType(UPDATED_UTILITY_TYPE)
            .costType(UPDATED_COST_TYPE)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .usageQuantity(UPDATED_USAGE_QUANTITY)
            .unitPrice(UPDATED_UNIT_PRICE)
            .fixedCharge(UPDATED_FIXED_CHARGE)
            .taxAmount(UPDATED_TAX_AMOUNT)
            .totalAmount(UPDATED_TOTAL_AMOUNT)
            .invoiceNumber(UPDATED_INVOICE_NUMBER)
            .recordedAt(UPDATED_RECORDED_AT)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        // Add required entity
        UtilityMeter utilityMeter;
        if (TestUtil.findAll(em, UtilityMeter.class).isEmpty()) {
            utilityMeter = UtilityMeterResourceIT.createUpdatedEntity(em);
            em.persist(utilityMeter);
            em.flush();
        } else {
            utilityMeter = TestUtil.findAll(em, UtilityMeter.class).getFirst();
        }
        updatedUtilityCostRecord.setMeter(utilityMeter);
        // Add required entity
        Currency currency;
        if (TestUtil.findAll(em, Currency.class).isEmpty()) {
            currency = CurrencyResourceIT.createUpdatedEntity();
            em.persist(currency);
            em.flush();
        } else {
            currency = TestUtil.findAll(em, Currency.class).getFirst();
        }
        updatedUtilityCostRecord.setCurrency(currency);
        return updatedUtilityCostRecord;
    }

    @BeforeEach
    void initTest() {
        utilityCostRecord = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedUtilityCostRecord != null) {
            utilityCostRecordRepository.delete(insertedUtilityCostRecord);
            insertedUtilityCostRecord = null;
        }
    }

    @Test
    @Transactional
    void createUtilityCostRecord() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the UtilityCostRecord
        UtilityCostRecordDTO utilityCostRecordDTO = utilityCostRecordMapper.toDto(utilityCostRecord);
        var returnedUtilityCostRecordDTO = om.readValue(
            restUtilityCostRecordMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(utilityCostRecordDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            UtilityCostRecordDTO.class
        );

        // Validate the UtilityCostRecord in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedUtilityCostRecord = utilityCostRecordMapper.toEntity(returnedUtilityCostRecordDTO);
        assertUtilityCostRecordUpdatableFieldsEquals(returnedUtilityCostRecord, getPersistedUtilityCostRecord(returnedUtilityCostRecord));

        insertedUtilityCostRecord = returnedUtilityCostRecord;
    }

    @Test
    @Transactional
    void createUtilityCostRecordWithExistingId() throws Exception {
        // Create the UtilityCostRecord with an existing ID
        utilityCostRecord.setId(1L);
        UtilityCostRecordDTO utilityCostRecordDTO = utilityCostRecordMapper.toDto(utilityCostRecord);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restUtilityCostRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(utilityCostRecordDTO)))
            .andExpect(status().isBadRequest());

        // Validate the UtilityCostRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCostRecordCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        utilityCostRecord.setCostRecordCode(null);

        // Create the UtilityCostRecord, which fails.
        UtilityCostRecordDTO utilityCostRecordDTO = utilityCostRecordMapper.toDto(utilityCostRecord);

        restUtilityCostRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(utilityCostRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkUtilityTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        utilityCostRecord.setUtilityType(null);

        // Create the UtilityCostRecord, which fails.
        UtilityCostRecordDTO utilityCostRecordDTO = utilityCostRecordMapper.toDto(utilityCostRecord);

        restUtilityCostRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(utilityCostRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCostTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        utilityCostRecord.setCostType(null);

        // Create the UtilityCostRecord, which fails.
        UtilityCostRecordDTO utilityCostRecordDTO = utilityCostRecordMapper.toDto(utilityCostRecord);

        restUtilityCostRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(utilityCostRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPeriodStartIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        utilityCostRecord.setPeriodStart(null);

        // Create the UtilityCostRecord, which fails.
        UtilityCostRecordDTO utilityCostRecordDTO = utilityCostRecordMapper.toDto(utilityCostRecord);

        restUtilityCostRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(utilityCostRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPeriodEndIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        utilityCostRecord.setPeriodEnd(null);

        // Create the UtilityCostRecord, which fails.
        UtilityCostRecordDTO utilityCostRecordDTO = utilityCostRecordMapper.toDto(utilityCostRecord);

        restUtilityCostRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(utilityCostRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTotalAmountIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        utilityCostRecord.setTotalAmount(null);

        // Create the UtilityCostRecord, which fails.
        UtilityCostRecordDTO utilityCostRecordDTO = utilityCostRecordMapper.toDto(utilityCostRecord);

        restUtilityCostRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(utilityCostRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkRecordedAtIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        utilityCostRecord.setRecordedAt(null);

        // Create the UtilityCostRecord, which fails.
        UtilityCostRecordDTO utilityCostRecordDTO = utilityCostRecordMapper.toDto(utilityCostRecord);

        restUtilityCostRecordMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(utilityCostRecordDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecords() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList
        restUtilityCostRecordMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(utilityCostRecord.getId().intValue())))
            .andExpect(jsonPath("$.[*].costRecordCode").value(hasItem(DEFAULT_COST_RECORD_CODE)))
            .andExpect(jsonPath("$.[*].utilityType").value(hasItem(DEFAULT_UTILITY_TYPE.toString())))
            .andExpect(jsonPath("$.[*].costType").value(hasItem(DEFAULT_COST_TYPE.toString())))
            .andExpect(jsonPath("$.[*].periodStart").value(hasItem(sameInstant(DEFAULT_PERIOD_START))))
            .andExpect(jsonPath("$.[*].periodEnd").value(hasItem(sameInstant(DEFAULT_PERIOD_END))))
            .andExpect(jsonPath("$.[*].usageQuantity").value(hasItem(sameNumber(DEFAULT_USAGE_QUANTITY))))
            .andExpect(jsonPath("$.[*].unitPrice").value(hasItem(sameNumber(DEFAULT_UNIT_PRICE))))
            .andExpect(jsonPath("$.[*].fixedCharge").value(hasItem(sameNumber(DEFAULT_FIXED_CHARGE))))
            .andExpect(jsonPath("$.[*].taxAmount").value(hasItem(sameNumber(DEFAULT_TAX_AMOUNT))))
            .andExpect(jsonPath("$.[*].totalAmount").value(hasItem(sameNumber(DEFAULT_TOTAL_AMOUNT))))
            .andExpect(jsonPath("$.[*].invoiceNumber").value(hasItem(DEFAULT_INVOICE_NUMBER)))
            .andExpect(jsonPath("$.[*].recordedAt").value(hasItem(sameInstant(DEFAULT_RECORDED_AT))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllUtilityCostRecordsWithEagerRelationshipsIsEnabled() throws Exception {
        when(utilityCostRecordServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restUtilityCostRecordMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(utilityCostRecordServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllUtilityCostRecordsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(utilityCostRecordServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restUtilityCostRecordMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(utilityCostRecordRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getUtilityCostRecord() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get the utilityCostRecord
        restUtilityCostRecordMockMvc
            .perform(get(ENTITY_API_URL_ID, utilityCostRecord.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(utilityCostRecord.getId().intValue()))
            .andExpect(jsonPath("$.costRecordCode").value(DEFAULT_COST_RECORD_CODE))
            .andExpect(jsonPath("$.utilityType").value(DEFAULT_UTILITY_TYPE.toString()))
            .andExpect(jsonPath("$.costType").value(DEFAULT_COST_TYPE.toString()))
            .andExpect(jsonPath("$.periodStart").value(sameInstant(DEFAULT_PERIOD_START)))
            .andExpect(jsonPath("$.periodEnd").value(sameInstant(DEFAULT_PERIOD_END)))
            .andExpect(jsonPath("$.usageQuantity").value(sameNumber(DEFAULT_USAGE_QUANTITY)))
            .andExpect(jsonPath("$.unitPrice").value(sameNumber(DEFAULT_UNIT_PRICE)))
            .andExpect(jsonPath("$.fixedCharge").value(sameNumber(DEFAULT_FIXED_CHARGE)))
            .andExpect(jsonPath("$.taxAmount").value(sameNumber(DEFAULT_TAX_AMOUNT)))
            .andExpect(jsonPath("$.totalAmount").value(sameNumber(DEFAULT_TOTAL_AMOUNT)))
            .andExpect(jsonPath("$.invoiceNumber").value(DEFAULT_INVOICE_NUMBER))
            .andExpect(jsonPath("$.recordedAt").value(sameInstant(DEFAULT_RECORDED_AT)))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getUtilityCostRecordsByIdFiltering() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        Long id = utilityCostRecord.getId();

        defaultUtilityCostRecordFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultUtilityCostRecordFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultUtilityCostRecordFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByCostRecordCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where costRecordCode equals to
        defaultUtilityCostRecordFiltering(
            "costRecordCode.equals=" + DEFAULT_COST_RECORD_CODE,
            "costRecordCode.equals=" + UPDATED_COST_RECORD_CODE
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByCostRecordCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where costRecordCode in
        defaultUtilityCostRecordFiltering(
            "costRecordCode.in=" + DEFAULT_COST_RECORD_CODE + "," + UPDATED_COST_RECORD_CODE,
            "costRecordCode.in=" + UPDATED_COST_RECORD_CODE
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByCostRecordCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where costRecordCode is not null
        defaultUtilityCostRecordFiltering("costRecordCode.specified=true", "costRecordCode.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByCostRecordCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where costRecordCode contains
        defaultUtilityCostRecordFiltering(
            "costRecordCode.contains=" + DEFAULT_COST_RECORD_CODE,
            "costRecordCode.contains=" + UPDATED_COST_RECORD_CODE
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByCostRecordCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where costRecordCode does not contain
        defaultUtilityCostRecordFiltering(
            "costRecordCode.doesNotContain=" + UPDATED_COST_RECORD_CODE,
            "costRecordCode.doesNotContain=" + DEFAULT_COST_RECORD_CODE
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByUtilityTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where utilityType equals to
        defaultUtilityCostRecordFiltering("utilityType.equals=" + DEFAULT_UTILITY_TYPE, "utilityType.equals=" + UPDATED_UTILITY_TYPE);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByUtilityTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where utilityType in
        defaultUtilityCostRecordFiltering(
            "utilityType.in=" + DEFAULT_UTILITY_TYPE + "," + UPDATED_UTILITY_TYPE,
            "utilityType.in=" + UPDATED_UTILITY_TYPE
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByUtilityTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where utilityType is not null
        defaultUtilityCostRecordFiltering("utilityType.specified=true", "utilityType.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByCostTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where costType equals to
        defaultUtilityCostRecordFiltering("costType.equals=" + DEFAULT_COST_TYPE, "costType.equals=" + UPDATED_COST_TYPE);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByCostTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where costType in
        defaultUtilityCostRecordFiltering("costType.in=" + DEFAULT_COST_TYPE + "," + UPDATED_COST_TYPE, "costType.in=" + UPDATED_COST_TYPE);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByCostTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where costType is not null
        defaultUtilityCostRecordFiltering("costType.specified=true", "costType.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByPeriodStartIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where periodStart equals to
        defaultUtilityCostRecordFiltering("periodStart.equals=" + DEFAULT_PERIOD_START, "periodStart.equals=" + UPDATED_PERIOD_START);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByPeriodStartIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where periodStart in
        defaultUtilityCostRecordFiltering(
            "periodStart.in=" + DEFAULT_PERIOD_START + "," + UPDATED_PERIOD_START,
            "periodStart.in=" + UPDATED_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByPeriodStartIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where periodStart is not null
        defaultUtilityCostRecordFiltering("periodStart.specified=true", "periodStart.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByPeriodStartIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where periodStart is greater than or equal to
        defaultUtilityCostRecordFiltering(
            "periodStart.greaterThanOrEqual=" + DEFAULT_PERIOD_START,
            "periodStart.greaterThanOrEqual=" + UPDATED_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByPeriodStartIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where periodStart is less than or equal to
        defaultUtilityCostRecordFiltering(
            "periodStart.lessThanOrEqual=" + DEFAULT_PERIOD_START,
            "periodStart.lessThanOrEqual=" + SMALLER_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByPeriodStartIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where periodStart is less than
        defaultUtilityCostRecordFiltering("periodStart.lessThan=" + UPDATED_PERIOD_START, "periodStart.lessThan=" + DEFAULT_PERIOD_START);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByPeriodStartIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where periodStart is greater than
        defaultUtilityCostRecordFiltering(
            "periodStart.greaterThan=" + SMALLER_PERIOD_START,
            "periodStart.greaterThan=" + DEFAULT_PERIOD_START
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByPeriodEndIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where periodEnd equals to
        defaultUtilityCostRecordFiltering("periodEnd.equals=" + DEFAULT_PERIOD_END, "periodEnd.equals=" + UPDATED_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByPeriodEndIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where periodEnd in
        defaultUtilityCostRecordFiltering(
            "periodEnd.in=" + DEFAULT_PERIOD_END + "," + UPDATED_PERIOD_END,
            "periodEnd.in=" + UPDATED_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByPeriodEndIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where periodEnd is not null
        defaultUtilityCostRecordFiltering("periodEnd.specified=true", "periodEnd.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByPeriodEndIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where periodEnd is greater than or equal to
        defaultUtilityCostRecordFiltering(
            "periodEnd.greaterThanOrEqual=" + DEFAULT_PERIOD_END,
            "periodEnd.greaterThanOrEqual=" + UPDATED_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByPeriodEndIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where periodEnd is less than or equal to
        defaultUtilityCostRecordFiltering(
            "periodEnd.lessThanOrEqual=" + DEFAULT_PERIOD_END,
            "periodEnd.lessThanOrEqual=" + SMALLER_PERIOD_END
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByPeriodEndIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where periodEnd is less than
        defaultUtilityCostRecordFiltering("periodEnd.lessThan=" + UPDATED_PERIOD_END, "periodEnd.lessThan=" + DEFAULT_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByPeriodEndIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where periodEnd is greater than
        defaultUtilityCostRecordFiltering("periodEnd.greaterThan=" + SMALLER_PERIOD_END, "periodEnd.greaterThan=" + DEFAULT_PERIOD_END);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByUsageQuantityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where usageQuantity equals to
        defaultUtilityCostRecordFiltering(
            "usageQuantity.equals=" + DEFAULT_USAGE_QUANTITY,
            "usageQuantity.equals=" + UPDATED_USAGE_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByUsageQuantityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where usageQuantity in
        defaultUtilityCostRecordFiltering(
            "usageQuantity.in=" + DEFAULT_USAGE_QUANTITY + "," + UPDATED_USAGE_QUANTITY,
            "usageQuantity.in=" + UPDATED_USAGE_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByUsageQuantityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where usageQuantity is not null
        defaultUtilityCostRecordFiltering("usageQuantity.specified=true", "usageQuantity.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByUsageQuantityIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where usageQuantity is greater than or equal to
        defaultUtilityCostRecordFiltering(
            "usageQuantity.greaterThanOrEqual=" + DEFAULT_USAGE_QUANTITY,
            "usageQuantity.greaterThanOrEqual=" + UPDATED_USAGE_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByUsageQuantityIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where usageQuantity is less than or equal to
        defaultUtilityCostRecordFiltering(
            "usageQuantity.lessThanOrEqual=" + DEFAULT_USAGE_QUANTITY,
            "usageQuantity.lessThanOrEqual=" + SMALLER_USAGE_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByUsageQuantityIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where usageQuantity is less than
        defaultUtilityCostRecordFiltering(
            "usageQuantity.lessThan=" + UPDATED_USAGE_QUANTITY,
            "usageQuantity.lessThan=" + DEFAULT_USAGE_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByUsageQuantityIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where usageQuantity is greater than
        defaultUtilityCostRecordFiltering(
            "usageQuantity.greaterThan=" + SMALLER_USAGE_QUANTITY,
            "usageQuantity.greaterThan=" + DEFAULT_USAGE_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByUnitPriceIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where unitPrice equals to
        defaultUtilityCostRecordFiltering("unitPrice.equals=" + DEFAULT_UNIT_PRICE, "unitPrice.equals=" + UPDATED_UNIT_PRICE);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByUnitPriceIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where unitPrice in
        defaultUtilityCostRecordFiltering(
            "unitPrice.in=" + DEFAULT_UNIT_PRICE + "," + UPDATED_UNIT_PRICE,
            "unitPrice.in=" + UPDATED_UNIT_PRICE
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByUnitPriceIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where unitPrice is not null
        defaultUtilityCostRecordFiltering("unitPrice.specified=true", "unitPrice.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByUnitPriceIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where unitPrice is greater than or equal to
        defaultUtilityCostRecordFiltering(
            "unitPrice.greaterThanOrEqual=" + DEFAULT_UNIT_PRICE,
            "unitPrice.greaterThanOrEqual=" + UPDATED_UNIT_PRICE
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByUnitPriceIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where unitPrice is less than or equal to
        defaultUtilityCostRecordFiltering(
            "unitPrice.lessThanOrEqual=" + DEFAULT_UNIT_PRICE,
            "unitPrice.lessThanOrEqual=" + SMALLER_UNIT_PRICE
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByUnitPriceIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where unitPrice is less than
        defaultUtilityCostRecordFiltering("unitPrice.lessThan=" + UPDATED_UNIT_PRICE, "unitPrice.lessThan=" + DEFAULT_UNIT_PRICE);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByUnitPriceIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where unitPrice is greater than
        defaultUtilityCostRecordFiltering("unitPrice.greaterThan=" + SMALLER_UNIT_PRICE, "unitPrice.greaterThan=" + DEFAULT_UNIT_PRICE);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByFixedChargeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where fixedCharge equals to
        defaultUtilityCostRecordFiltering("fixedCharge.equals=" + DEFAULT_FIXED_CHARGE, "fixedCharge.equals=" + UPDATED_FIXED_CHARGE);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByFixedChargeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where fixedCharge in
        defaultUtilityCostRecordFiltering(
            "fixedCharge.in=" + DEFAULT_FIXED_CHARGE + "," + UPDATED_FIXED_CHARGE,
            "fixedCharge.in=" + UPDATED_FIXED_CHARGE
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByFixedChargeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where fixedCharge is not null
        defaultUtilityCostRecordFiltering("fixedCharge.specified=true", "fixedCharge.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByFixedChargeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where fixedCharge is greater than or equal to
        defaultUtilityCostRecordFiltering(
            "fixedCharge.greaterThanOrEqual=" + DEFAULT_FIXED_CHARGE,
            "fixedCharge.greaterThanOrEqual=" + UPDATED_FIXED_CHARGE
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByFixedChargeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where fixedCharge is less than or equal to
        defaultUtilityCostRecordFiltering(
            "fixedCharge.lessThanOrEqual=" + DEFAULT_FIXED_CHARGE,
            "fixedCharge.lessThanOrEqual=" + SMALLER_FIXED_CHARGE
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByFixedChargeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where fixedCharge is less than
        defaultUtilityCostRecordFiltering("fixedCharge.lessThan=" + UPDATED_FIXED_CHARGE, "fixedCharge.lessThan=" + DEFAULT_FIXED_CHARGE);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByFixedChargeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where fixedCharge is greater than
        defaultUtilityCostRecordFiltering(
            "fixedCharge.greaterThan=" + SMALLER_FIXED_CHARGE,
            "fixedCharge.greaterThan=" + DEFAULT_FIXED_CHARGE
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByTaxAmountIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where taxAmount equals to
        defaultUtilityCostRecordFiltering("taxAmount.equals=" + DEFAULT_TAX_AMOUNT, "taxAmount.equals=" + UPDATED_TAX_AMOUNT);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByTaxAmountIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where taxAmount in
        defaultUtilityCostRecordFiltering(
            "taxAmount.in=" + DEFAULT_TAX_AMOUNT + "," + UPDATED_TAX_AMOUNT,
            "taxAmount.in=" + UPDATED_TAX_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByTaxAmountIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where taxAmount is not null
        defaultUtilityCostRecordFiltering("taxAmount.specified=true", "taxAmount.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByTaxAmountIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where taxAmount is greater than or equal to
        defaultUtilityCostRecordFiltering(
            "taxAmount.greaterThanOrEqual=" + DEFAULT_TAX_AMOUNT,
            "taxAmount.greaterThanOrEqual=" + UPDATED_TAX_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByTaxAmountIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where taxAmount is less than or equal to
        defaultUtilityCostRecordFiltering(
            "taxAmount.lessThanOrEqual=" + DEFAULT_TAX_AMOUNT,
            "taxAmount.lessThanOrEqual=" + SMALLER_TAX_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByTaxAmountIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where taxAmount is less than
        defaultUtilityCostRecordFiltering("taxAmount.lessThan=" + UPDATED_TAX_AMOUNT, "taxAmount.lessThan=" + DEFAULT_TAX_AMOUNT);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByTaxAmountIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where taxAmount is greater than
        defaultUtilityCostRecordFiltering("taxAmount.greaterThan=" + SMALLER_TAX_AMOUNT, "taxAmount.greaterThan=" + DEFAULT_TAX_AMOUNT);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByTotalAmountIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where totalAmount equals to
        defaultUtilityCostRecordFiltering("totalAmount.equals=" + DEFAULT_TOTAL_AMOUNT, "totalAmount.equals=" + UPDATED_TOTAL_AMOUNT);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByTotalAmountIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where totalAmount in
        defaultUtilityCostRecordFiltering(
            "totalAmount.in=" + DEFAULT_TOTAL_AMOUNT + "," + UPDATED_TOTAL_AMOUNT,
            "totalAmount.in=" + UPDATED_TOTAL_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByTotalAmountIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where totalAmount is not null
        defaultUtilityCostRecordFiltering("totalAmount.specified=true", "totalAmount.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByTotalAmountIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where totalAmount is greater than or equal to
        defaultUtilityCostRecordFiltering(
            "totalAmount.greaterThanOrEqual=" + DEFAULT_TOTAL_AMOUNT,
            "totalAmount.greaterThanOrEqual=" + UPDATED_TOTAL_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByTotalAmountIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where totalAmount is less than or equal to
        defaultUtilityCostRecordFiltering(
            "totalAmount.lessThanOrEqual=" + DEFAULT_TOTAL_AMOUNT,
            "totalAmount.lessThanOrEqual=" + SMALLER_TOTAL_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByTotalAmountIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where totalAmount is less than
        defaultUtilityCostRecordFiltering("totalAmount.lessThan=" + UPDATED_TOTAL_AMOUNT, "totalAmount.lessThan=" + DEFAULT_TOTAL_AMOUNT);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByTotalAmountIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where totalAmount is greater than
        defaultUtilityCostRecordFiltering(
            "totalAmount.greaterThan=" + SMALLER_TOTAL_AMOUNT,
            "totalAmount.greaterThan=" + DEFAULT_TOTAL_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByInvoiceNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where invoiceNumber equals to
        defaultUtilityCostRecordFiltering(
            "invoiceNumber.equals=" + DEFAULT_INVOICE_NUMBER,
            "invoiceNumber.equals=" + UPDATED_INVOICE_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByInvoiceNumberIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where invoiceNumber in
        defaultUtilityCostRecordFiltering(
            "invoiceNumber.in=" + DEFAULT_INVOICE_NUMBER + "," + UPDATED_INVOICE_NUMBER,
            "invoiceNumber.in=" + UPDATED_INVOICE_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByInvoiceNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where invoiceNumber is not null
        defaultUtilityCostRecordFiltering("invoiceNumber.specified=true", "invoiceNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByInvoiceNumberContainsSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where invoiceNumber contains
        defaultUtilityCostRecordFiltering(
            "invoiceNumber.contains=" + DEFAULT_INVOICE_NUMBER,
            "invoiceNumber.contains=" + UPDATED_INVOICE_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByInvoiceNumberNotContainsSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where invoiceNumber does not contain
        defaultUtilityCostRecordFiltering(
            "invoiceNumber.doesNotContain=" + UPDATED_INVOICE_NUMBER,
            "invoiceNumber.doesNotContain=" + DEFAULT_INVOICE_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByRecordedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where recordedAt equals to
        defaultUtilityCostRecordFiltering("recordedAt.equals=" + DEFAULT_RECORDED_AT, "recordedAt.equals=" + UPDATED_RECORDED_AT);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByRecordedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where recordedAt in
        defaultUtilityCostRecordFiltering(
            "recordedAt.in=" + DEFAULT_RECORDED_AT + "," + UPDATED_RECORDED_AT,
            "recordedAt.in=" + UPDATED_RECORDED_AT
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByRecordedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where recordedAt is not null
        defaultUtilityCostRecordFiltering("recordedAt.specified=true", "recordedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByRecordedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where recordedAt is greater than or equal to
        defaultUtilityCostRecordFiltering(
            "recordedAt.greaterThanOrEqual=" + DEFAULT_RECORDED_AT,
            "recordedAt.greaterThanOrEqual=" + UPDATED_RECORDED_AT
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByRecordedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where recordedAt is less than or equal to
        defaultUtilityCostRecordFiltering(
            "recordedAt.lessThanOrEqual=" + DEFAULT_RECORDED_AT,
            "recordedAt.lessThanOrEqual=" + SMALLER_RECORDED_AT
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByRecordedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where recordedAt is less than
        defaultUtilityCostRecordFiltering("recordedAt.lessThan=" + UPDATED_RECORDED_AT, "recordedAt.lessThan=" + DEFAULT_RECORDED_AT);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByRecordedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where recordedAt is greater than
        defaultUtilityCostRecordFiltering("recordedAt.greaterThan=" + SMALLER_RECORDED_AT, "recordedAt.greaterThan=" + DEFAULT_RECORDED_AT);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where memo equals to
        defaultUtilityCostRecordFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where memo in
        defaultUtilityCostRecordFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where memo is not null
        defaultUtilityCostRecordFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where memo contains
        defaultUtilityCostRecordFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where memo does not contain
        defaultUtilityCostRecordFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where createdBy equals to
        defaultUtilityCostRecordFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where createdBy in
        defaultUtilityCostRecordFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where createdBy is not null
        defaultUtilityCostRecordFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where createdBy contains
        defaultUtilityCostRecordFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where createdBy does not contain
        defaultUtilityCostRecordFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where createdDate equals to
        defaultUtilityCostRecordFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where createdDate in
        defaultUtilityCostRecordFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where createdDate is not null
        defaultUtilityCostRecordFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where lastModifiedBy equals to
        defaultUtilityCostRecordFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where lastModifiedBy in
        defaultUtilityCostRecordFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where lastModifiedBy is not null
        defaultUtilityCostRecordFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where lastModifiedBy contains
        defaultUtilityCostRecordFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where lastModifiedBy does not contain
        defaultUtilityCostRecordFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where lastModifiedDate equals to
        defaultUtilityCostRecordFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where lastModifiedDate in
        defaultUtilityCostRecordFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        // Get all the utilityCostRecordList where lastModifiedDate is not null
        defaultUtilityCostRecordFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByMeterIsEqualToSomething() throws Exception {
        UtilityMeter meter;
        if (TestUtil.findAll(em, UtilityMeter.class).isEmpty()) {
            utilityCostRecordRepository.saveAndFlush(utilityCostRecord);
            meter = UtilityMeterResourceIT.createEntity(em);
        } else {
            meter = TestUtil.findAll(em, UtilityMeter.class).getFirst();
        }
        em.persist(meter);
        em.flush();
        utilityCostRecord.setMeter(meter);
        utilityCostRecordRepository.saveAndFlush(utilityCostRecord);
        Long meterId = meter.getId();
        // Get all the utilityCostRecordList where meter equals to meterId
        defaultUtilityCostRecordShouldBeFound("meterId.equals=" + meterId);

        // Get all the utilityCostRecordList where meter equals to (meterId + 1)
        defaultUtilityCostRecordShouldNotBeFound("meterId.equals=" + (meterId + 1));
    }

    @Test
    @Transactional
    void getAllUtilityCostRecordsByCurrencyIsEqualToSomething() throws Exception {
        Currency currency;
        if (TestUtil.findAll(em, Currency.class).isEmpty()) {
            utilityCostRecordRepository.saveAndFlush(utilityCostRecord);
            currency = CurrencyResourceIT.createEntity();
        } else {
            currency = TestUtil.findAll(em, Currency.class).getFirst();
        }
        em.persist(currency);
        em.flush();
        utilityCostRecord.setCurrency(currency);
        utilityCostRecordRepository.saveAndFlush(utilityCostRecord);
        Long currencyId = currency.getId();
        // Get all the utilityCostRecordList where currency equals to currencyId
        defaultUtilityCostRecordShouldBeFound("currencyId.equals=" + currencyId);

        // Get all the utilityCostRecordList where currency equals to (currencyId + 1)
        defaultUtilityCostRecordShouldNotBeFound("currencyId.equals=" + (currencyId + 1));
    }

    private void defaultUtilityCostRecordFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultUtilityCostRecordShouldBeFound(shouldBeFound);
        defaultUtilityCostRecordShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultUtilityCostRecordShouldBeFound(String filter) throws Exception {
        restUtilityCostRecordMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(utilityCostRecord.getId().intValue())))
            .andExpect(jsonPath("$.[*].costRecordCode").value(hasItem(DEFAULT_COST_RECORD_CODE)))
            .andExpect(jsonPath("$.[*].utilityType").value(hasItem(DEFAULT_UTILITY_TYPE.toString())))
            .andExpect(jsonPath("$.[*].costType").value(hasItem(DEFAULT_COST_TYPE.toString())))
            .andExpect(jsonPath("$.[*].periodStart").value(hasItem(sameInstant(DEFAULT_PERIOD_START))))
            .andExpect(jsonPath("$.[*].periodEnd").value(hasItem(sameInstant(DEFAULT_PERIOD_END))))
            .andExpect(jsonPath("$.[*].usageQuantity").value(hasItem(sameNumber(DEFAULT_USAGE_QUANTITY))))
            .andExpect(jsonPath("$.[*].unitPrice").value(hasItem(sameNumber(DEFAULT_UNIT_PRICE))))
            .andExpect(jsonPath("$.[*].fixedCharge").value(hasItem(sameNumber(DEFAULT_FIXED_CHARGE))))
            .andExpect(jsonPath("$.[*].taxAmount").value(hasItem(sameNumber(DEFAULT_TAX_AMOUNT))))
            .andExpect(jsonPath("$.[*].totalAmount").value(hasItem(sameNumber(DEFAULT_TOTAL_AMOUNT))))
            .andExpect(jsonPath("$.[*].invoiceNumber").value(hasItem(DEFAULT_INVOICE_NUMBER)))
            .andExpect(jsonPath("$.[*].recordedAt").value(hasItem(sameInstant(DEFAULT_RECORDED_AT))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restUtilityCostRecordMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultUtilityCostRecordShouldNotBeFound(String filter) throws Exception {
        restUtilityCostRecordMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restUtilityCostRecordMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingUtilityCostRecord() throws Exception {
        // Get the utilityCostRecord
        restUtilityCostRecordMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingUtilityCostRecord() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the utilityCostRecord
        UtilityCostRecord updatedUtilityCostRecord = utilityCostRecordRepository.findById(utilityCostRecord.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedUtilityCostRecord are not directly saved in db
        em.detach(updatedUtilityCostRecord);
        updatedUtilityCostRecord
            .costRecordCode(UPDATED_COST_RECORD_CODE)
            .utilityType(UPDATED_UTILITY_TYPE)
            .costType(UPDATED_COST_TYPE)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .usageQuantity(UPDATED_USAGE_QUANTITY)
            .unitPrice(UPDATED_UNIT_PRICE)
            .fixedCharge(UPDATED_FIXED_CHARGE)
            .taxAmount(UPDATED_TAX_AMOUNT)
            .totalAmount(UPDATED_TOTAL_AMOUNT)
            .invoiceNumber(UPDATED_INVOICE_NUMBER)
            .recordedAt(UPDATED_RECORDED_AT)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        UtilityCostRecordDTO utilityCostRecordDTO = utilityCostRecordMapper.toDto(updatedUtilityCostRecord);

        restUtilityCostRecordMockMvc
            .perform(
                put(ENTITY_API_URL_ID, utilityCostRecordDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(utilityCostRecordDTO))
            )
            .andExpect(status().isOk());

        // Validate the UtilityCostRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedUtilityCostRecordToMatchAllProperties(updatedUtilityCostRecord);
    }

    @Test
    @Transactional
    void putNonExistingUtilityCostRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        utilityCostRecord.setId(longCount.incrementAndGet());

        // Create the UtilityCostRecord
        UtilityCostRecordDTO utilityCostRecordDTO = utilityCostRecordMapper.toDto(utilityCostRecord);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restUtilityCostRecordMockMvc
            .perform(
                put(ENTITY_API_URL_ID, utilityCostRecordDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(utilityCostRecordDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the UtilityCostRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchUtilityCostRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        utilityCostRecord.setId(longCount.incrementAndGet());

        // Create the UtilityCostRecord
        UtilityCostRecordDTO utilityCostRecordDTO = utilityCostRecordMapper.toDto(utilityCostRecord);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restUtilityCostRecordMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(utilityCostRecordDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the UtilityCostRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamUtilityCostRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        utilityCostRecord.setId(longCount.incrementAndGet());

        // Create the UtilityCostRecord
        UtilityCostRecordDTO utilityCostRecordDTO = utilityCostRecordMapper.toDto(utilityCostRecord);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restUtilityCostRecordMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(utilityCostRecordDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the UtilityCostRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateUtilityCostRecordWithPatch() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the utilityCostRecord using partial update
        UtilityCostRecord partialUpdatedUtilityCostRecord = new UtilityCostRecord();
        partialUpdatedUtilityCostRecord.setId(utilityCostRecord.getId());

        partialUpdatedUtilityCostRecord
            .costRecordCode(UPDATED_COST_RECORD_CODE)
            .utilityType(UPDATED_UTILITY_TYPE)
            .periodStart(UPDATED_PERIOD_START)
            .usageQuantity(UPDATED_USAGE_QUANTITY)
            .fixedCharge(UPDATED_FIXED_CHARGE)
            .taxAmount(UPDATED_TAX_AMOUNT)
            .totalAmount(UPDATED_TOTAL_AMOUNT)
            .invoiceNumber(UPDATED_INVOICE_NUMBER)
            .recordedAt(UPDATED_RECORDED_AT)
            .memo(UPDATED_MEMO)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restUtilityCostRecordMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedUtilityCostRecord.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedUtilityCostRecord))
            )
            .andExpect(status().isOk());

        // Validate the UtilityCostRecord in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertUtilityCostRecordUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedUtilityCostRecord, utilityCostRecord),
            getPersistedUtilityCostRecord(utilityCostRecord)
        );
    }

    @Test
    @Transactional
    void fullUpdateUtilityCostRecordWithPatch() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the utilityCostRecord using partial update
        UtilityCostRecord partialUpdatedUtilityCostRecord = new UtilityCostRecord();
        partialUpdatedUtilityCostRecord.setId(utilityCostRecord.getId());

        partialUpdatedUtilityCostRecord
            .costRecordCode(UPDATED_COST_RECORD_CODE)
            .utilityType(UPDATED_UTILITY_TYPE)
            .costType(UPDATED_COST_TYPE)
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .usageQuantity(UPDATED_USAGE_QUANTITY)
            .unitPrice(UPDATED_UNIT_PRICE)
            .fixedCharge(UPDATED_FIXED_CHARGE)
            .taxAmount(UPDATED_TAX_AMOUNT)
            .totalAmount(UPDATED_TOTAL_AMOUNT)
            .invoiceNumber(UPDATED_INVOICE_NUMBER)
            .recordedAt(UPDATED_RECORDED_AT)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restUtilityCostRecordMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedUtilityCostRecord.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedUtilityCostRecord))
            )
            .andExpect(status().isOk());

        // Validate the UtilityCostRecord in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertUtilityCostRecordUpdatableFieldsEquals(
            partialUpdatedUtilityCostRecord,
            getPersistedUtilityCostRecord(partialUpdatedUtilityCostRecord)
        );
    }

    @Test
    @Transactional
    void patchNonExistingUtilityCostRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        utilityCostRecord.setId(longCount.incrementAndGet());

        // Create the UtilityCostRecord
        UtilityCostRecordDTO utilityCostRecordDTO = utilityCostRecordMapper.toDto(utilityCostRecord);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restUtilityCostRecordMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, utilityCostRecordDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(utilityCostRecordDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the UtilityCostRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchUtilityCostRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        utilityCostRecord.setId(longCount.incrementAndGet());

        // Create the UtilityCostRecord
        UtilityCostRecordDTO utilityCostRecordDTO = utilityCostRecordMapper.toDto(utilityCostRecord);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restUtilityCostRecordMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(utilityCostRecordDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the UtilityCostRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamUtilityCostRecord() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        utilityCostRecord.setId(longCount.incrementAndGet());

        // Create the UtilityCostRecord
        UtilityCostRecordDTO utilityCostRecordDTO = utilityCostRecordMapper.toDto(utilityCostRecord);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restUtilityCostRecordMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(utilityCostRecordDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the UtilityCostRecord in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteUtilityCostRecord() throws Exception {
        // Initialize the database
        insertedUtilityCostRecord = utilityCostRecordRepository.saveAndFlush(utilityCostRecord);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the utilityCostRecord
        restUtilityCostRecordMockMvc
            .perform(delete(ENTITY_API_URL_ID, utilityCostRecord.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return utilityCostRecordRepository.count();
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

    protected UtilityCostRecord getPersistedUtilityCostRecord(UtilityCostRecord utilityCostRecord) {
        return utilityCostRecordRepository.findById(utilityCostRecord.getId()).orElseThrow();
    }

    protected void assertPersistedUtilityCostRecordToMatchAllProperties(UtilityCostRecord expectedUtilityCostRecord) {
        assertUtilityCostRecordAllPropertiesEquals(expectedUtilityCostRecord, getPersistedUtilityCostRecord(expectedUtilityCostRecord));
    }

    protected void assertPersistedUtilityCostRecordToMatchUpdatableProperties(UtilityCostRecord expectedUtilityCostRecord) {
        assertUtilityCostRecordAllUpdatablePropertiesEquals(
            expectedUtilityCostRecord,
            getPersistedUtilityCostRecord(expectedUtilityCostRecord)
        );
    }
}
