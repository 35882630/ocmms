package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.QualityRateAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.DashboardSubTopic;
import com.ocmms.cmms.domain.QualityRate;
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.repository.QualityRateRepository;
import com.ocmms.cmms.service.QualityRateService;
import com.ocmms.cmms.service.dto.QualityRateDTO;
import com.ocmms.cmms.service.mapper.QualityRateMapper;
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
 * Integration tests for the {@link QualityRateResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class QualityRateResourceIT {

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

    private static final String ENTITY_API_URL = "/api/quality-rates";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private QualityRateRepository qualityRateRepository;

    @Mock
    private QualityRateRepository qualityRateRepositoryMock;

    @Autowired
    private QualityRateMapper qualityRateMapper;

    @Mock
    private QualityRateService qualityRateServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restQualityRateMockMvc;

    private QualityRate qualityRate;

    private QualityRate insertedQualityRate;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static QualityRate createEntity() {
        return new QualityRate().dataRecordTime(DEFAULT_DATA_RECORD_TIME).resultValue(DEFAULT_RESULT_VALUE).memo(DEFAULT_MEMO);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static QualityRate createUpdatedEntity() {
        return new QualityRate().dataRecordTime(UPDATED_DATA_RECORD_TIME).resultValue(UPDATED_RESULT_VALUE).memo(UPDATED_MEMO);
    }

    @BeforeEach
    void initTest() {
        qualityRate = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedQualityRate != null) {
            qualityRateRepository.delete(insertedQualityRate);
            insertedQualityRate = null;
        }
    }

    @Test
    @Transactional
    void createQualityRate() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the QualityRate
        QualityRateDTO qualityRateDTO = qualityRateMapper.toDto(qualityRate);
        var returnedQualityRateDTO = om.readValue(
            restQualityRateMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(qualityRateDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            QualityRateDTO.class
        );

        // Validate the QualityRate in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedQualityRate = qualityRateMapper.toEntity(returnedQualityRateDTO);
        assertQualityRateUpdatableFieldsEquals(returnedQualityRate, getPersistedQualityRate(returnedQualityRate));

        insertedQualityRate = returnedQualityRate;
    }

    @Test
    @Transactional
    void createQualityRateWithExistingId() throws Exception {
        // Create the QualityRate with an existing ID
        qualityRate.setId(1L);
        QualityRateDTO qualityRateDTO = qualityRateMapper.toDto(qualityRate);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restQualityRateMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(qualityRateDTO)))
            .andExpect(status().isBadRequest());

        // Validate the QualityRate in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllQualityRates() throws Exception {
        // Initialize the database
        insertedQualityRate = qualityRateRepository.saveAndFlush(qualityRate);

        // Get all the qualityRateList
        restQualityRateMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(qualityRate.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataRecordTime").value(hasItem(sameInstant(DEFAULT_DATA_RECORD_TIME))))
            .andExpect(jsonPath("$.[*].resultValue").value(hasItem(sameNumber(DEFAULT_RESULT_VALUE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllQualityRatesWithEagerRelationshipsIsEnabled() throws Exception {
        when(qualityRateServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restQualityRateMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(qualityRateServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllQualityRatesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(qualityRateServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restQualityRateMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(qualityRateRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getQualityRate() throws Exception {
        // Initialize the database
        insertedQualityRate = qualityRateRepository.saveAndFlush(qualityRate);

        // Get the qualityRate
        restQualityRateMockMvc
            .perform(get(ENTITY_API_URL_ID, qualityRate.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(qualityRate.getId().intValue()))
            .andExpect(jsonPath("$.dataRecordTime").value(sameInstant(DEFAULT_DATA_RECORD_TIME)))
            .andExpect(jsonPath("$.resultValue").value(sameNumber(DEFAULT_RESULT_VALUE)))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO));
    }

    @Test
    @Transactional
    void getQualityRatesByIdFiltering() throws Exception {
        // Initialize the database
        insertedQualityRate = qualityRateRepository.saveAndFlush(qualityRate);

        Long id = qualityRate.getId();

        defaultQualityRateFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultQualityRateFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultQualityRateFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllQualityRatesByDataRecordTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedQualityRate = qualityRateRepository.saveAndFlush(qualityRate);

        // Get all the qualityRateList where dataRecordTime equals to
        defaultQualityRateFiltering(
            "dataRecordTime.equals=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.equals=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllQualityRatesByDataRecordTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedQualityRate = qualityRateRepository.saveAndFlush(qualityRate);

        // Get all the qualityRateList where dataRecordTime in
        defaultQualityRateFiltering(
            "dataRecordTime.in=" + DEFAULT_DATA_RECORD_TIME + "," + UPDATED_DATA_RECORD_TIME,
            "dataRecordTime.in=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllQualityRatesByDataRecordTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedQualityRate = qualityRateRepository.saveAndFlush(qualityRate);

        // Get all the qualityRateList where dataRecordTime is not null
        defaultQualityRateFiltering("dataRecordTime.specified=true", "dataRecordTime.specified=false");
    }

    @Test
    @Transactional
    void getAllQualityRatesByDataRecordTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedQualityRate = qualityRateRepository.saveAndFlush(qualityRate);

        // Get all the qualityRateList where dataRecordTime is greater than or equal to
        defaultQualityRateFiltering(
            "dataRecordTime.greaterThanOrEqual=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.greaterThanOrEqual=" + UPDATED_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllQualityRatesByDataRecordTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedQualityRate = qualityRateRepository.saveAndFlush(qualityRate);

        // Get all the qualityRateList where dataRecordTime is less than or equal to
        defaultQualityRateFiltering(
            "dataRecordTime.lessThanOrEqual=" + DEFAULT_DATA_RECORD_TIME,
            "dataRecordTime.lessThanOrEqual=" + SMALLER_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllQualityRatesByDataRecordTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedQualityRate = qualityRateRepository.saveAndFlush(qualityRate);

        // Get all the qualityRateList where dataRecordTime is less than
        defaultQualityRateFiltering(
            "dataRecordTime.lessThan=" + UPDATED_DATA_RECORD_TIME,
            "dataRecordTime.lessThan=" + DEFAULT_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllQualityRatesByDataRecordTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedQualityRate = qualityRateRepository.saveAndFlush(qualityRate);

        // Get all the qualityRateList where dataRecordTime is greater than
        defaultQualityRateFiltering(
            "dataRecordTime.greaterThan=" + SMALLER_DATA_RECORD_TIME,
            "dataRecordTime.greaterThan=" + DEFAULT_DATA_RECORD_TIME
        );
    }

    @Test
    @Transactional
    void getAllQualityRatesByResultValueIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedQualityRate = qualityRateRepository.saveAndFlush(qualityRate);

        // Get all the qualityRateList where resultValue equals to
        defaultQualityRateFiltering("resultValue.equals=" + DEFAULT_RESULT_VALUE, "resultValue.equals=" + UPDATED_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllQualityRatesByResultValueIsInShouldWork() throws Exception {
        // Initialize the database
        insertedQualityRate = qualityRateRepository.saveAndFlush(qualityRate);

        // Get all the qualityRateList where resultValue in
        defaultQualityRateFiltering(
            "resultValue.in=" + DEFAULT_RESULT_VALUE + "," + UPDATED_RESULT_VALUE,
            "resultValue.in=" + UPDATED_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllQualityRatesByResultValueIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedQualityRate = qualityRateRepository.saveAndFlush(qualityRate);

        // Get all the qualityRateList where resultValue is not null
        defaultQualityRateFiltering("resultValue.specified=true", "resultValue.specified=false");
    }

    @Test
    @Transactional
    void getAllQualityRatesByResultValueIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedQualityRate = qualityRateRepository.saveAndFlush(qualityRate);

        // Get all the qualityRateList where resultValue is greater than or equal to
        defaultQualityRateFiltering(
            "resultValue.greaterThanOrEqual=" + DEFAULT_RESULT_VALUE,
            "resultValue.greaterThanOrEqual=" + UPDATED_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllQualityRatesByResultValueIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedQualityRate = qualityRateRepository.saveAndFlush(qualityRate);

        // Get all the qualityRateList where resultValue is less than or equal to
        defaultQualityRateFiltering(
            "resultValue.lessThanOrEqual=" + DEFAULT_RESULT_VALUE,
            "resultValue.lessThanOrEqual=" + SMALLER_RESULT_VALUE
        );
    }

    @Test
    @Transactional
    void getAllQualityRatesByResultValueIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedQualityRate = qualityRateRepository.saveAndFlush(qualityRate);

        // Get all the qualityRateList where resultValue is less than
        defaultQualityRateFiltering("resultValue.lessThan=" + UPDATED_RESULT_VALUE, "resultValue.lessThan=" + DEFAULT_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllQualityRatesByResultValueIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedQualityRate = qualityRateRepository.saveAndFlush(qualityRate);

        // Get all the qualityRateList where resultValue is greater than
        defaultQualityRateFiltering("resultValue.greaterThan=" + SMALLER_RESULT_VALUE, "resultValue.greaterThan=" + DEFAULT_RESULT_VALUE);
    }

    @Test
    @Transactional
    void getAllQualityRatesByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedQualityRate = qualityRateRepository.saveAndFlush(qualityRate);

        // Get all the qualityRateList where memo equals to
        defaultQualityRateFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllQualityRatesByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedQualityRate = qualityRateRepository.saveAndFlush(qualityRate);

        // Get all the qualityRateList where memo in
        defaultQualityRateFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllQualityRatesByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedQualityRate = qualityRateRepository.saveAndFlush(qualityRate);

        // Get all the qualityRateList where memo is not null
        defaultQualityRateFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllQualityRatesByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedQualityRate = qualityRateRepository.saveAndFlush(qualityRate);

        // Get all the qualityRateList where memo contains
        defaultQualityRateFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllQualityRatesByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedQualityRate = qualityRateRepository.saveAndFlush(qualityRate);

        // Get all the qualityRateList where memo does not contain
        defaultQualityRateFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllQualityRatesByUomIsEqualToSomething() throws Exception {
        UnitOfMeasure uom;
        if (TestUtil.findAll(em, UnitOfMeasure.class).isEmpty()) {
            qualityRateRepository.saveAndFlush(qualityRate);
            uom = UnitOfMeasureResourceIT.createEntity();
        } else {
            uom = TestUtil.findAll(em, UnitOfMeasure.class).getFirst();
        }
        em.persist(uom);
        em.flush();
        qualityRate.setUom(uom);
        qualityRateRepository.saveAndFlush(qualityRate);
        Long uomId = uom.getId();
        // Get all the qualityRateList where uom equals to uomId
        defaultQualityRateShouldBeFound("uomId.equals=" + uomId);

        // Get all the qualityRateList where uom equals to (uomId + 1)
        defaultQualityRateShouldNotBeFound("uomId.equals=" + (uomId + 1));
    }

    @Test
    @Transactional
    void getAllQualityRatesByDashboardSubTopicIsEqualToSomething() throws Exception {
        DashboardSubTopic dashboardSubTopic;
        if (TestUtil.findAll(em, DashboardSubTopic.class).isEmpty()) {
            qualityRateRepository.saveAndFlush(qualityRate);
            dashboardSubTopic = DashboardSubTopicResourceIT.createEntity();
        } else {
            dashboardSubTopic = TestUtil.findAll(em, DashboardSubTopic.class).getFirst();
        }
        em.persist(dashboardSubTopic);
        em.flush();
        qualityRate.setDashboardSubTopic(dashboardSubTopic);
        qualityRateRepository.saveAndFlush(qualityRate);
        Long dashboardSubTopicId = dashboardSubTopic.getId();
        // Get all the qualityRateList where dashboardSubTopic equals to dashboardSubTopicId
        defaultQualityRateShouldBeFound("dashboardSubTopicId.equals=" + dashboardSubTopicId);

        // Get all the qualityRateList where dashboardSubTopic equals to (dashboardSubTopicId + 1)
        defaultQualityRateShouldNotBeFound("dashboardSubTopicId.equals=" + (dashboardSubTopicId + 1));
    }

    private void defaultQualityRateFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultQualityRateShouldBeFound(shouldBeFound);
        defaultQualityRateShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultQualityRateShouldBeFound(String filter) throws Exception {
        restQualityRateMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(qualityRate.getId().intValue())))
            .andExpect(jsonPath("$.[*].dataRecordTime").value(hasItem(sameInstant(DEFAULT_DATA_RECORD_TIME))))
            .andExpect(jsonPath("$.[*].resultValue").value(hasItem(sameNumber(DEFAULT_RESULT_VALUE))))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)));

        // Check, that the count call also returns 1
        restQualityRateMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultQualityRateShouldNotBeFound(String filter) throws Exception {
        restQualityRateMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restQualityRateMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingQualityRate() throws Exception {
        // Get the qualityRate
        restQualityRateMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingQualityRate() throws Exception {
        // Initialize the database
        insertedQualityRate = qualityRateRepository.saveAndFlush(qualityRate);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the qualityRate
        QualityRate updatedQualityRate = qualityRateRepository.findById(qualityRate.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedQualityRate are not directly saved in db
        em.detach(updatedQualityRate);
        updatedQualityRate.dataRecordTime(UPDATED_DATA_RECORD_TIME).resultValue(UPDATED_RESULT_VALUE).memo(UPDATED_MEMO);
        QualityRateDTO qualityRateDTO = qualityRateMapper.toDto(updatedQualityRate);

        restQualityRateMockMvc
            .perform(
                put(ENTITY_API_URL_ID, qualityRateDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(qualityRateDTO))
            )
            .andExpect(status().isOk());

        // Validate the QualityRate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedQualityRateToMatchAllProperties(updatedQualityRate);
    }

    @Test
    @Transactional
    void putNonExistingQualityRate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        qualityRate.setId(longCount.incrementAndGet());

        // Create the QualityRate
        QualityRateDTO qualityRateDTO = qualityRateMapper.toDto(qualityRate);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restQualityRateMockMvc
            .perform(
                put(ENTITY_API_URL_ID, qualityRateDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(qualityRateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the QualityRate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchQualityRate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        qualityRate.setId(longCount.incrementAndGet());

        // Create the QualityRate
        QualityRateDTO qualityRateDTO = qualityRateMapper.toDto(qualityRate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restQualityRateMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(qualityRateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the QualityRate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamQualityRate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        qualityRate.setId(longCount.incrementAndGet());

        // Create the QualityRate
        QualityRateDTO qualityRateDTO = qualityRateMapper.toDto(qualityRate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restQualityRateMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(qualityRateDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the QualityRate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateQualityRateWithPatch() throws Exception {
        // Initialize the database
        insertedQualityRate = qualityRateRepository.saveAndFlush(qualityRate);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the qualityRate using partial update
        QualityRate partialUpdatedQualityRate = new QualityRate();
        partialUpdatedQualityRate.setId(qualityRate.getId());

        partialUpdatedQualityRate.resultValue(UPDATED_RESULT_VALUE);

        restQualityRateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedQualityRate.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedQualityRate))
            )
            .andExpect(status().isOk());

        // Validate the QualityRate in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertQualityRateUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedQualityRate, qualityRate),
            getPersistedQualityRate(qualityRate)
        );
    }

    @Test
    @Transactional
    void fullUpdateQualityRateWithPatch() throws Exception {
        // Initialize the database
        insertedQualityRate = qualityRateRepository.saveAndFlush(qualityRate);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the qualityRate using partial update
        QualityRate partialUpdatedQualityRate = new QualityRate();
        partialUpdatedQualityRate.setId(qualityRate.getId());

        partialUpdatedQualityRate.dataRecordTime(UPDATED_DATA_RECORD_TIME).resultValue(UPDATED_RESULT_VALUE).memo(UPDATED_MEMO);

        restQualityRateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedQualityRate.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedQualityRate))
            )
            .andExpect(status().isOk());

        // Validate the QualityRate in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertQualityRateUpdatableFieldsEquals(partialUpdatedQualityRate, getPersistedQualityRate(partialUpdatedQualityRate));
    }

    @Test
    @Transactional
    void patchNonExistingQualityRate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        qualityRate.setId(longCount.incrementAndGet());

        // Create the QualityRate
        QualityRateDTO qualityRateDTO = qualityRateMapper.toDto(qualityRate);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restQualityRateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, qualityRateDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(qualityRateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the QualityRate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchQualityRate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        qualityRate.setId(longCount.incrementAndGet());

        // Create the QualityRate
        QualityRateDTO qualityRateDTO = qualityRateMapper.toDto(qualityRate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restQualityRateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(qualityRateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the QualityRate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamQualityRate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        qualityRate.setId(longCount.incrementAndGet());

        // Create the QualityRate
        QualityRateDTO qualityRateDTO = qualityRateMapper.toDto(qualityRate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restQualityRateMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(qualityRateDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the QualityRate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteQualityRate() throws Exception {
        // Initialize the database
        insertedQualityRate = qualityRateRepository.saveAndFlush(qualityRate);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the qualityRate
        restQualityRateMockMvc
            .perform(delete(ENTITY_API_URL_ID, qualityRate.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return qualityRateRepository.count();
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

    protected QualityRate getPersistedQualityRate(QualityRate qualityRate) {
        return qualityRateRepository.findById(qualityRate.getId()).orElseThrow();
    }

    protected void assertPersistedQualityRateToMatchAllProperties(QualityRate expectedQualityRate) {
        assertQualityRateAllPropertiesEquals(expectedQualityRate, getPersistedQualityRate(expectedQualityRate));
    }

    protected void assertPersistedQualityRateToMatchUpdatableProperties(QualityRate expectedQualityRate) {
        assertQualityRateAllUpdatablePropertiesEquals(expectedQualityRate, getPersistedQualityRate(expectedQualityRate));
    }
}
