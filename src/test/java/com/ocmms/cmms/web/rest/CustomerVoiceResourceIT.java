package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.CustomerVoiceAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.CustomerVoice;
import com.ocmms.cmms.domain.DashboardSubTopic;
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.repository.CustomerVoiceRepository;
import com.ocmms.cmms.service.CustomerVoiceService;
import com.ocmms.cmms.service.dto.CustomerVoiceDTO;
import com.ocmms.cmms.service.mapper.CustomerVoiceMapper;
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
 * Integration tests for the {@link CustomerVoiceResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class CustomerVoiceResourceIT {

    private static final ZonedDateTime DEFAULT_DATA_RECORD_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_DATA_RECORD_TIME = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_DATA_RECORD_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final BigDecimal DEFAULT_RESULT_VALUE = new BigDecimal(1);
    private static final BigDecimal UPDATED_RESULT_VALUE = new BigDecimal(2);
    private static final BigDecimal SMALLER_RESULT_VALUE = new BigDecimal(1 - 1);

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

    private static final String ENTITY_API_URL = "/api/customer-voices";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private CustomerVoiceRepository customerVoiceRepository;

    @Mock
    private CustomerVoiceRepository customerVoiceRepositoryMock;

    @Autowired
    private CustomerVoiceMapper customerVoiceMapper;

    @Mock
    private CustomerVoiceService customerVoiceServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restCustomerVoiceMockMvc;

    private CustomerVoice customerVoice;

    private CustomerVoice insertedCustomerVoice;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static CustomerVoice createEntity() {
        return new CustomerVoice()
            .dataRecordTime(DEFAULT_DATA_RECORD_TIME)
            .resultValue(DEFAULT_RESULT_VALUE)
            .memo(DEFAULT_MEMO)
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
    public static CustomerVoice createUpdatedEntity() {
        return new CustomerVoice()
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        customerVoice = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedCustomerVoice != null) {
            customerVoiceRepository.delete(insertedCustomerVoice);
            insertedCustomerVoice = null;
        }
    }

    @Test
    @Transactional
    void createCustomerVoice() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the CustomerVoice
        CustomerVoiceDTO customerVoiceDTO = customerVoiceMapper.toDto(customerVoice);
        var returnedCustomerVoiceDTO = om.readValue(
            restCustomerVoiceMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(customerVoiceDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            CustomerVoiceDTO.class
        );

        // Validate the CustomerVoice in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedCustomerVoice = customerVoiceMapper.toEntity(returnedCustomerVoiceDTO);
        assertCustomerVoiceUpdatableFieldsEquals(returnedCustomerVoice, getPersistedCustomerVoice(returnedCustomerVoice));

        insertedCustomerVoice = returnedCustomerVoice;
    }

    @Test
    @Transactional
    void createCustomerVoiceWithExistingId() throws Exception {
        // Create the CustomerVoice with an existing ID
        customerVoice.setId(1L);
        CustomerVoiceDTO customerVoiceDTO = customerVoiceMapper.toDto(customerVoice);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restCustomerVoiceMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(customerVoiceDTO)))
            .andExpect(status().isBadRequest());

        // Validate the CustomerVoice in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllCustomerVoices() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList
        restCustomerVoiceMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(customerVoice.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataRecordTime").value(hasItem(sameInstant(DEFAULT_DATA_RECORD_TIME))))
            .andExpect(jsonPath("$.[*].resultValue").value(hasItem(sameNumber(DEFAULT_RESULT_VALUE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllCustomerVoicesWithEagerRelationshipsIsEnabled() throws Exception {
        when(customerVoiceServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restCustomerVoiceMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(customerVoiceServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllCustomerVoicesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(customerVoiceServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restCustomerVoiceMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(customerVoiceRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getCustomerVoice() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get the customerVoice
        restCustomerVoiceMockMvc
            .perform(get(ENTITY_API_URL_ID, customerVoice.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(customerVoice.getId().intValue()))
            .andExpect(jsonPath("$.dataRecordTime").value(sameInstant(DEFAULT_DATA_RECORD_TIME)))
            .andExpect(jsonPath("$.resultValue").value(sameNumber(DEFAULT_RESULT_VALUE)))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getCustomerVoicesByIdFiltering() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        Long id = customerVoice.getId();

        defaultCustomerVoiceFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultCustomerVoiceFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultCustomerVoiceFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByDataRecordTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where dataRecordTime equals to
        defaultCustomerVoiceFiltering(
            "dataRecordTime.equals=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.equals=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByDataRecordTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where dataRecordTime in
        defaultCustomerVoiceFiltering(
            "dataRecordTime.in=" + DEFAULT_DATA_RECORD_TIME + "," + UPDATED_DATA_RECORD_TIME,
            "dataRecordTime.in=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByDataRecordTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where dataRecordTime is not null
        defaultCustomerVoiceFiltering("dataRecordTime.specified=true", "dataRecordTime.specified=false");
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByDataRecordTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where dataRecordTime is greater than or equal to
        defaultCustomerVoiceFiltering(
            "dataRecordTime.greaterThanOrEqual=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.greaterThanOrEqual=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByDataRecordTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where dataRecordTime is less than or equal to
        defaultCustomerVoiceFiltering(
            "dataRecordTime.lessThanOrEqual=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.lessThanOrEqual=" + SMALLER_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByDataRecordTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where dataRecordTime is less than
        defaultCustomerVoiceFiltering(
            "dataRecordTime.lessThan=" + UPDATED_DATA_RECORD_TIME,
            "dataRecordTime.lessThan=" + DEFAULT_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByDataRecordTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where dataRecordTime is greater than
        defaultCustomerVoiceFiltering(
            "dataRecordTime.greaterThan=" + SMALLER_DATA_RECORD_TIME,
            "dataRecordTime.greaterThan=" + DEFAULT_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByResultValueIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where resultValue equals to
        defaultCustomerVoiceFiltering("resultValue.equals=" + DEFAULT_RESULT_VALUE, "resultValue.equals=" + UPDATED_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByResultValueIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where resultValue in
        defaultCustomerVoiceFiltering(
            "resultValue.in=" + DEFAULT_RESULT_VALUE + "," + UPDATED_RESULT_VALUE,
            "resultValue.in=" + UPDATED_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByResultValueIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where resultValue is not null
        defaultCustomerVoiceFiltering("resultValue.specified=true", "resultValue.specified=false");
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByResultValueIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where resultValue is greater than or equal to
        defaultCustomerVoiceFiltering(
            "resultValue.greaterThanOrEqual=" + DEFAULT_RESULT_VALUE,
            "resultValue.greaterThanOrEqual=" + UPDATED_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByResultValueIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where resultValue is less than or equal to
        defaultCustomerVoiceFiltering(
            "resultValue.lessThanOrEqual=" + DEFAULT_RESULT_VALUE,
            "resultValue.lessThanOrEqual=" + SMALLER_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByResultValueIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where resultValue is less than
        defaultCustomerVoiceFiltering("resultValue.lessThan=" + UPDATED_RESULT_VALUE, "resultValue.lessThan=" + DEFAULT_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByResultValueIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where resultValue is greater than
        defaultCustomerVoiceFiltering("resultValue.greaterThan=" + SMALLER_RESULT_VALUE, "resultValue.greaterThan=" + DEFAULT_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where memo equals to
        defaultCustomerVoiceFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where memo in
        defaultCustomerVoiceFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where memo is not null
        defaultCustomerVoiceFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where memo contains
        defaultCustomerVoiceFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where memo does not contain
        defaultCustomerVoiceFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where createdBy equals to
        defaultCustomerVoiceFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where createdBy in
        defaultCustomerVoiceFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where createdBy is not null
        defaultCustomerVoiceFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where createdBy contains
        defaultCustomerVoiceFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where createdBy does not contain
        defaultCustomerVoiceFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where createdDate equals to
        defaultCustomerVoiceFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where createdDate in
        defaultCustomerVoiceFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where createdDate is not null
        defaultCustomerVoiceFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where lastModifiedBy equals to
        defaultCustomerVoiceFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where lastModifiedBy in
        defaultCustomerVoiceFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where lastModifiedBy is not null
        defaultCustomerVoiceFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where lastModifiedBy contains
        defaultCustomerVoiceFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where lastModifiedBy does not contain
        defaultCustomerVoiceFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where lastModifiedDate equals to
        defaultCustomerVoiceFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where lastModifiedDate in
        defaultCustomerVoiceFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        // Get all the customerVoiceList where lastModifiedDate is not null
        defaultCustomerVoiceFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByUomIsEqualToSomething() throws Exception {
        UnitOfMeasure uom;
        if (TestUtil.findAll(em, UnitOfMeasure.class).isEmpty()) {
            customerVoiceRepository.saveAndFlush(customerVoice);
            uom = UnitOfMeasureResourceIT.createEntity();
        } else {
            uom = TestUtil.findAll(em, UnitOfMeasure.class).getFirst();
        }
        em.persist(uom);
        em.flush();
        customerVoice.setUom(uom);
        customerVoiceRepository.saveAndFlush(customerVoice);
        Long uomId = uom.getId();
        // Get all the customerVoiceList where uom equals to uomId
        defaultCustomerVoiceShouldBeFound("uomId.equals=" + uomId);

        // Get all the customerVoiceList where uom equals to (uomId + 1)
        defaultCustomerVoiceShouldNotBeFound("uomId.equals=" + (uomId + 1));
    }

    @Test
    @Transactional
    void getAllCustomerVoicesByDashboardSubTopicIsEqualToSomething() throws Exception {
        DashboardSubTopic dashboardSubTopic;
        if (TestUtil.findAll(em, DashboardSubTopic.class).isEmpty()) {
            customerVoiceRepository.saveAndFlush(customerVoice);
            dashboardSubTopic = DashboardSubTopicResourceIT.createEntity();
        } else {
            dashboardSubTopic = TestUtil.findAll(em, DashboardSubTopic.class).getFirst();
        }
        em.persist(dashboardSubTopic);
        em.flush();
        customerVoice.setDashboardSubTopic(dashboardSubTopic);
        customerVoiceRepository.saveAndFlush(customerVoice);
        Long dashboardSubTopicId = dashboardSubTopic.getId();
        // Get all the customerVoiceList where dashboardSubTopic equals to dashboardSubTopicId
        defaultCustomerVoiceShouldBeFound("dashboardSubTopicId.equals=" + dashboardSubTopicId);

        // Get all the customerVoiceList where dashboardSubTopic equals to (dashboardSubTopicId + 1)
        defaultCustomerVoiceShouldNotBeFound("dashboardSubTopicId.equals=" + (dashboardSubTopicId + 1));
    }

    private void defaultCustomerVoiceFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultCustomerVoiceShouldBeFound(shouldBeFound);
        defaultCustomerVoiceShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultCustomerVoiceShouldBeFound(String filter) throws Exception {
        restCustomerVoiceMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(customerVoice.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataRecordTime").value(hasItem(sameInstant(DEFAULT_DATA_RECORD_TIME))))
            .andExpect(jsonPath("$.[*].resultValue").value(hasItem(sameNumber(DEFAULT_RESULT_VALUE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restCustomerVoiceMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultCustomerVoiceShouldNotBeFound(String filter) throws Exception {
        restCustomerVoiceMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restCustomerVoiceMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingCustomerVoice() throws Exception {
        // Get the customerVoice
        restCustomerVoiceMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingCustomerVoice() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the customerVoice
        CustomerVoice updatedCustomerVoice = customerVoiceRepository.findById(customerVoice.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedCustomerVoice are not directly saved in db
        em.detach(updatedCustomerVoice);
        updatedCustomerVoice
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        CustomerVoiceDTO customerVoiceDTO = customerVoiceMapper.toDto(updatedCustomerVoice);

        restCustomerVoiceMockMvc
            .perform(
                put(ENTITY_API_URL_ID, customerVoiceDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(customerVoiceDTO))
            )
            .andExpect(status().isOk());

        // Validate the CustomerVoice in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedCustomerVoiceToMatchAllProperties(updatedCustomerVoice);
    }

    @Test
    @Transactional
    void putNonExistingCustomerVoice() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        customerVoice.setId(longCount.incrementAndGet());

        // Create the CustomerVoice
        CustomerVoiceDTO customerVoiceDTO = customerVoiceMapper.toDto(customerVoice);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCustomerVoiceMockMvc
            .perform(
                put(ENTITY_API_URL_ID, customerVoiceDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(customerVoiceDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CustomerVoice in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchCustomerVoice() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        customerVoice.setId(longCount.incrementAndGet());

        // Create the CustomerVoice
        CustomerVoiceDTO customerVoiceDTO = customerVoiceMapper.toDto(customerVoice);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCustomerVoiceMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(customerVoiceDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CustomerVoice in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamCustomerVoice() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        customerVoice.setId(longCount.incrementAndGet());

        // Create the CustomerVoice
        CustomerVoiceDTO customerVoiceDTO = customerVoiceMapper.toDto(customerVoice);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCustomerVoiceMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(customerVoiceDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the CustomerVoice in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateCustomerVoiceWithPatch() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the customerVoice using partial update
        CustomerVoice partialUpdatedCustomerVoice = new CustomerVoice();
        partialUpdatedCustomerVoice.setId(customerVoice.getId());

        partialUpdatedCustomerVoice
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restCustomerVoiceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCustomerVoice.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCustomerVoice))
            )
            .andExpect(status().isOk());

        // Validate the CustomerVoice in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCustomerVoiceUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedCustomerVoice, customerVoice),
            getPersistedCustomerVoice(customerVoice)
        );
    }

    @Test
    @Transactional
    void fullUpdateCustomerVoiceWithPatch() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the customerVoice using partial update
        CustomerVoice partialUpdatedCustomerVoice = new CustomerVoice();
        partialUpdatedCustomerVoice.setId(customerVoice.getId());

        partialUpdatedCustomerVoice
            .dataRecordTime(UPDATED_DATA_RECORD_TIME)
            .resultValue(UPDATED_RESULT_VALUE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restCustomerVoiceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCustomerVoice.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCustomerVoice))
            )
            .andExpect(status().isOk());

        // Validate the CustomerVoice in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCustomerVoiceUpdatableFieldsEquals(partialUpdatedCustomerVoice, getPersistedCustomerVoice(partialUpdatedCustomerVoice));
    }

    @Test
    @Transactional
    void patchNonExistingCustomerVoice() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        customerVoice.setId(longCount.incrementAndGet());

        // Create the CustomerVoice
        CustomerVoiceDTO customerVoiceDTO = customerVoiceMapper.toDto(customerVoice);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCustomerVoiceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, customerVoiceDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(customerVoiceDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CustomerVoice in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchCustomerVoice() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        customerVoice.setId(longCount.incrementAndGet());

        // Create the CustomerVoice
        CustomerVoiceDTO customerVoiceDTO = customerVoiceMapper.toDto(customerVoice);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCustomerVoiceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(customerVoiceDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CustomerVoice in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamCustomerVoice() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        customerVoice.setId(longCount.incrementAndGet());

        // Create the CustomerVoice
        CustomerVoiceDTO customerVoiceDTO = customerVoiceMapper.toDto(customerVoice);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCustomerVoiceMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(customerVoiceDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the CustomerVoice in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteCustomerVoice() throws Exception {
        // Initialize the database
        insertedCustomerVoice = customerVoiceRepository.saveAndFlush(customerVoice);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the customerVoice
        restCustomerVoiceMockMvc
            .perform(delete(ENTITY_API_URL_ID, customerVoice.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return customerVoiceRepository.count();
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

    protected CustomerVoice getPersistedCustomerVoice(CustomerVoice customerVoice) {
        return customerVoiceRepository.findById(customerVoice.getId()).orElseThrow();
    }

    protected void assertPersistedCustomerVoiceToMatchAllProperties(CustomerVoice expectedCustomerVoice) {
        assertCustomerVoiceAllPropertiesEquals(expectedCustomerVoice, getPersistedCustomerVoice(expectedCustomerVoice));
    }

    protected void assertPersistedCustomerVoiceToMatchUpdatableProperties(CustomerVoice expectedCustomerVoice) {
        assertCustomerVoiceAllUpdatablePropertiesEquals(expectedCustomerVoice, getPersistedCustomerVoice(expectedCustomerVoice));
    }
}
