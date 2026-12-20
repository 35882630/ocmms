package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.SolarDcArrayRealtimeDataAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.SolarDcArray;
import com.ocmms.cmms.domain.SolarDcArrayRealtimeData;
import com.ocmms.cmms.repository.SolarDcArrayRealtimeDataRepository;
import com.ocmms.cmms.service.SolarDcArrayRealtimeDataService;
import com.ocmms.cmms.service.dto.SolarDcArrayRealtimeDataDTO;
import com.ocmms.cmms.service.mapper.SolarDcArrayRealtimeDataMapper;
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
 * Integration tests for the {@link SolarDcArrayRealtimeDataResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class SolarDcArrayRealtimeDataResourceIT {

    private static final ZonedDateTime DEFAULT_SAMPLED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_SAMPLED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);

    private static final BigDecimal DEFAULT_VOLTAGE_V = new BigDecimal(1);
    private static final BigDecimal UPDATED_VOLTAGE_V = new BigDecimal(2);

    private static final BigDecimal DEFAULT_CURRENT_A = new BigDecimal(1);
    private static final BigDecimal UPDATED_CURRENT_A = new BigDecimal(2);

    private static final BigDecimal DEFAULT_POWER_KW = new BigDecimal(1);
    private static final BigDecimal UPDATED_POWER_KW = new BigDecimal(2);

    private static final BigDecimal DEFAULT_NORMALIZED_OUTPUT_PCT = new BigDecimal(1);
    private static final BigDecimal UPDATED_NORMALIZED_OUTPUT_PCT = new BigDecimal(2);

    private static final String DEFAULT_ALARM_CODE = "AAAAAAAAAA";
    private static final String UPDATED_ALARM_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/solar-dc-array-realtime-data";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private SolarDcArrayRealtimeDataRepository solarDcArrayRealtimeDataRepository;

    @Mock
    private SolarDcArrayRealtimeDataRepository solarDcArrayRealtimeDataRepositoryMock;

    @Autowired
    private SolarDcArrayRealtimeDataMapper solarDcArrayRealtimeDataMapper;

    @Mock
    private SolarDcArrayRealtimeDataService solarDcArrayRealtimeDataServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restSolarDcArrayRealtimeDataMockMvc;

    private SolarDcArrayRealtimeData solarDcArrayRealtimeData;

    private SolarDcArrayRealtimeData insertedSolarDcArrayRealtimeData;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static SolarDcArrayRealtimeData createEntity(EntityManager em) {
        SolarDcArrayRealtimeData solarDcArrayRealtimeData = new SolarDcArrayRealtimeData()
            .sampledAt(DEFAULT_SAMPLED_AT)
            .voltageV(DEFAULT_VOLTAGE_V)
            .currentA(DEFAULT_CURRENT_A)
            .powerKw(DEFAULT_POWER_KW)
            .normalizedOutputPct(DEFAULT_NORMALIZED_OUTPUT_PCT)
            .alarmCode(DEFAULT_ALARM_CODE)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
        // Add required entity
        SolarDcArray solarDcArray;
        if (TestUtil.findAll(em, SolarDcArray.class).isEmpty()) {
            solarDcArray = SolarDcArrayResourceIT.createEntity(em);
            em.persist(solarDcArray);
            em.flush();
        } else {
            solarDcArray = TestUtil.findAll(em, SolarDcArray.class).getFirst();
        }
        solarDcArrayRealtimeData.setDcArray(solarDcArray);
        return solarDcArrayRealtimeData;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static SolarDcArrayRealtimeData createUpdatedEntity(EntityManager em) {
        SolarDcArrayRealtimeData updatedSolarDcArrayRealtimeData = new SolarDcArrayRealtimeData()
            .sampledAt(UPDATED_SAMPLED_AT)
            .voltageV(UPDATED_VOLTAGE_V)
            .currentA(UPDATED_CURRENT_A)
            .powerKw(UPDATED_POWER_KW)
            .normalizedOutputPct(UPDATED_NORMALIZED_OUTPUT_PCT)
            .alarmCode(UPDATED_ALARM_CODE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        // Add required entity
        SolarDcArray solarDcArray;
        if (TestUtil.findAll(em, SolarDcArray.class).isEmpty()) {
            solarDcArray = SolarDcArrayResourceIT.createUpdatedEntity(em);
            em.persist(solarDcArray);
            em.flush();
        } else {
            solarDcArray = TestUtil.findAll(em, SolarDcArray.class).getFirst();
        }
        updatedSolarDcArrayRealtimeData.setDcArray(solarDcArray);
        return updatedSolarDcArrayRealtimeData;
    }

    @BeforeEach
    void initTest() {
        solarDcArrayRealtimeData = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedSolarDcArrayRealtimeData != null) {
            solarDcArrayRealtimeDataRepository.delete(insertedSolarDcArrayRealtimeData);
            insertedSolarDcArrayRealtimeData = null;
        }
    }

    @Test
    @Transactional
    void createSolarDcArrayRealtimeData() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the SolarDcArrayRealtimeData
        SolarDcArrayRealtimeDataDTO solarDcArrayRealtimeDataDTO = solarDcArrayRealtimeDataMapper.toDto(solarDcArrayRealtimeData);
        var returnedSolarDcArrayRealtimeDataDTO = om.readValue(
            restSolarDcArrayRealtimeDataMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarDcArrayRealtimeDataDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            SolarDcArrayRealtimeDataDTO.class
        );

        // Validate the SolarDcArrayRealtimeData in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedSolarDcArrayRealtimeData = solarDcArrayRealtimeDataMapper.toEntity(returnedSolarDcArrayRealtimeDataDTO);
        assertSolarDcArrayRealtimeDataUpdatableFieldsEquals(
            returnedSolarDcArrayRealtimeData,
            getPersistedSolarDcArrayRealtimeData(returnedSolarDcArrayRealtimeData)
        );

        insertedSolarDcArrayRealtimeData = returnedSolarDcArrayRealtimeData;
    }

    @Test
    @Transactional
    void createSolarDcArrayRealtimeDataWithExistingId() throws Exception {
        // Create the SolarDcArrayRealtimeData with an existing ID
        solarDcArrayRealtimeData.setId(1L);
        SolarDcArrayRealtimeDataDTO solarDcArrayRealtimeDataDTO = solarDcArrayRealtimeDataMapper.toDto(solarDcArrayRealtimeData);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restSolarDcArrayRealtimeDataMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarDcArrayRealtimeDataDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarDcArrayRealtimeData in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkSampledAtIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarDcArrayRealtimeData.setSampledAt(null);

        // Create the SolarDcArrayRealtimeData, which fails.
        SolarDcArrayRealtimeDataDTO solarDcArrayRealtimeDataDTO = solarDcArrayRealtimeDataMapper.toDto(solarDcArrayRealtimeData);

        restSolarDcArrayRealtimeDataMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarDcArrayRealtimeDataDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllSolarDcArrayRealtimeDatas() throws Exception {
        // Initialize the database
        insertedSolarDcArrayRealtimeData = solarDcArrayRealtimeDataRepository.saveAndFlush(solarDcArrayRealtimeData);

        // Get all the solarDcArrayRealtimeDataList
        restSolarDcArrayRealtimeDataMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(solarDcArrayRealtimeData.getId().intValue())))
            .andExpect(jsonPath("$.[*].sampledAt").value(hasItem(sameInstant(DEFAULT_SAMPLED_AT))))
            .andExpect(jsonPath("$.[*].voltageV").value(hasItem(sameNumber(DEFAULT_VOLTAGE_V))))
            .andExpect(jsonPath("$.[*].currentA").value(hasItem(sameNumber(DEFAULT_CURRENT_A))))
            .andExpect(jsonPath("$.[*].powerKw").value(hasItem(sameNumber(DEFAULT_POWER_KW))))
            .andExpect(jsonPath("$.[*].normalizedOutputPct").value(hasItem(sameNumber(DEFAULT_NORMALIZED_OUTPUT_PCT))))
            .andExpect(jsonPath("$.[*].alarmCode").value(hasItem(DEFAULT_ALARM_CODE)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllSolarDcArrayRealtimeDatasWithEagerRelationshipsIsEnabled() throws Exception {
        when(solarDcArrayRealtimeDataServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restSolarDcArrayRealtimeDataMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(solarDcArrayRealtimeDataServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllSolarDcArrayRealtimeDatasWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(solarDcArrayRealtimeDataServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restSolarDcArrayRealtimeDataMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(solarDcArrayRealtimeDataRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getSolarDcArrayRealtimeData() throws Exception {
        // Initialize the database
        insertedSolarDcArrayRealtimeData = solarDcArrayRealtimeDataRepository.saveAndFlush(solarDcArrayRealtimeData);

        // Get the solarDcArrayRealtimeData
        restSolarDcArrayRealtimeDataMockMvc
            .perform(get(ENTITY_API_URL_ID, solarDcArrayRealtimeData.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(solarDcArrayRealtimeData.getId().intValue()))
            .andExpect(jsonPath("$.sampledAt").value(sameInstant(DEFAULT_SAMPLED_AT)))
            .andExpect(jsonPath("$.voltageV").value(sameNumber(DEFAULT_VOLTAGE_V)))
            .andExpect(jsonPath("$.currentA").value(sameNumber(DEFAULT_CURRENT_A)))
            .andExpect(jsonPath("$.powerKw").value(sameNumber(DEFAULT_POWER_KW)))
            .andExpect(jsonPath("$.normalizedOutputPct").value(sameNumber(DEFAULT_NORMALIZED_OUTPUT_PCT)))
            .andExpect(jsonPath("$.alarmCode").value(DEFAULT_ALARM_CODE))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getNonExistingSolarDcArrayRealtimeData() throws Exception {
        // Get the solarDcArrayRealtimeData
        restSolarDcArrayRealtimeDataMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingSolarDcArrayRealtimeData() throws Exception {
        // Initialize the database
        insertedSolarDcArrayRealtimeData = solarDcArrayRealtimeDataRepository.saveAndFlush(solarDcArrayRealtimeData);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the solarDcArrayRealtimeData
        SolarDcArrayRealtimeData updatedSolarDcArrayRealtimeData = solarDcArrayRealtimeDataRepository
            .findById(solarDcArrayRealtimeData.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedSolarDcArrayRealtimeData are not directly saved in db
        em.detach(updatedSolarDcArrayRealtimeData);
        updatedSolarDcArrayRealtimeData
            .sampledAt(UPDATED_SAMPLED_AT)
            .voltageV(UPDATED_VOLTAGE_V)
            .currentA(UPDATED_CURRENT_A)
            .powerKw(UPDATED_POWER_KW)
            .normalizedOutputPct(UPDATED_NORMALIZED_OUTPUT_PCT)
            .alarmCode(UPDATED_ALARM_CODE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        SolarDcArrayRealtimeDataDTO solarDcArrayRealtimeDataDTO = solarDcArrayRealtimeDataMapper.toDto(updatedSolarDcArrayRealtimeData);

        restSolarDcArrayRealtimeDataMockMvc
            .perform(
                put(ENTITY_API_URL_ID, solarDcArrayRealtimeDataDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(solarDcArrayRealtimeDataDTO))
            )
            .andExpect(status().isOk());

        // Validate the SolarDcArrayRealtimeData in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedSolarDcArrayRealtimeDataToMatchAllProperties(updatedSolarDcArrayRealtimeData);
    }

    @Test
    @Transactional
    void putNonExistingSolarDcArrayRealtimeData() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarDcArrayRealtimeData.setId(longCount.incrementAndGet());

        // Create the SolarDcArrayRealtimeData
        SolarDcArrayRealtimeDataDTO solarDcArrayRealtimeDataDTO = solarDcArrayRealtimeDataMapper.toDto(solarDcArrayRealtimeData);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSolarDcArrayRealtimeDataMockMvc
            .perform(
                put(ENTITY_API_URL_ID, solarDcArrayRealtimeDataDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(solarDcArrayRealtimeDataDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarDcArrayRealtimeData in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchSolarDcArrayRealtimeData() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarDcArrayRealtimeData.setId(longCount.incrementAndGet());

        // Create the SolarDcArrayRealtimeData
        SolarDcArrayRealtimeDataDTO solarDcArrayRealtimeDataDTO = solarDcArrayRealtimeDataMapper.toDto(solarDcArrayRealtimeData);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarDcArrayRealtimeDataMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(solarDcArrayRealtimeDataDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarDcArrayRealtimeData in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamSolarDcArrayRealtimeData() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarDcArrayRealtimeData.setId(longCount.incrementAndGet());

        // Create the SolarDcArrayRealtimeData
        SolarDcArrayRealtimeDataDTO solarDcArrayRealtimeDataDTO = solarDcArrayRealtimeDataMapper.toDto(solarDcArrayRealtimeData);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarDcArrayRealtimeDataMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarDcArrayRealtimeDataDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the SolarDcArrayRealtimeData in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateSolarDcArrayRealtimeDataWithPatch() throws Exception {
        // Initialize the database
        insertedSolarDcArrayRealtimeData = solarDcArrayRealtimeDataRepository.saveAndFlush(solarDcArrayRealtimeData);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the solarDcArrayRealtimeData using partial update
        SolarDcArrayRealtimeData partialUpdatedSolarDcArrayRealtimeData = new SolarDcArrayRealtimeData();
        partialUpdatedSolarDcArrayRealtimeData.setId(solarDcArrayRealtimeData.getId());

        partialUpdatedSolarDcArrayRealtimeData
            .sampledAt(UPDATED_SAMPLED_AT)
            .voltageV(UPDATED_VOLTAGE_V)
            .currentA(UPDATED_CURRENT_A)
            .normalizedOutputPct(UPDATED_NORMALIZED_OUTPUT_PCT)
            .alarmCode(UPDATED_ALARM_CODE)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restSolarDcArrayRealtimeDataMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSolarDcArrayRealtimeData.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSolarDcArrayRealtimeData))
            )
            .andExpect(status().isOk());

        // Validate the SolarDcArrayRealtimeData in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSolarDcArrayRealtimeDataUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedSolarDcArrayRealtimeData, solarDcArrayRealtimeData),
            getPersistedSolarDcArrayRealtimeData(solarDcArrayRealtimeData)
        );
    }

    @Test
    @Transactional
    void fullUpdateSolarDcArrayRealtimeDataWithPatch() throws Exception {
        // Initialize the database
        insertedSolarDcArrayRealtimeData = solarDcArrayRealtimeDataRepository.saveAndFlush(solarDcArrayRealtimeData);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the solarDcArrayRealtimeData using partial update
        SolarDcArrayRealtimeData partialUpdatedSolarDcArrayRealtimeData = new SolarDcArrayRealtimeData();
        partialUpdatedSolarDcArrayRealtimeData.setId(solarDcArrayRealtimeData.getId());

        partialUpdatedSolarDcArrayRealtimeData
            .sampledAt(UPDATED_SAMPLED_AT)
            .voltageV(UPDATED_VOLTAGE_V)
            .currentA(UPDATED_CURRENT_A)
            .powerKw(UPDATED_POWER_KW)
            .normalizedOutputPct(UPDATED_NORMALIZED_OUTPUT_PCT)
            .alarmCode(UPDATED_ALARM_CODE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restSolarDcArrayRealtimeDataMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSolarDcArrayRealtimeData.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSolarDcArrayRealtimeData))
            )
            .andExpect(status().isOk());

        // Validate the SolarDcArrayRealtimeData in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSolarDcArrayRealtimeDataUpdatableFieldsEquals(
            partialUpdatedSolarDcArrayRealtimeData,
            getPersistedSolarDcArrayRealtimeData(partialUpdatedSolarDcArrayRealtimeData)
        );
    }

    @Test
    @Transactional
    void patchNonExistingSolarDcArrayRealtimeData() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarDcArrayRealtimeData.setId(longCount.incrementAndGet());

        // Create the SolarDcArrayRealtimeData
        SolarDcArrayRealtimeDataDTO solarDcArrayRealtimeDataDTO = solarDcArrayRealtimeDataMapper.toDto(solarDcArrayRealtimeData);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSolarDcArrayRealtimeDataMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, solarDcArrayRealtimeDataDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(solarDcArrayRealtimeDataDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarDcArrayRealtimeData in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchSolarDcArrayRealtimeData() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarDcArrayRealtimeData.setId(longCount.incrementAndGet());

        // Create the SolarDcArrayRealtimeData
        SolarDcArrayRealtimeDataDTO solarDcArrayRealtimeDataDTO = solarDcArrayRealtimeDataMapper.toDto(solarDcArrayRealtimeData);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarDcArrayRealtimeDataMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(solarDcArrayRealtimeDataDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarDcArrayRealtimeData in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamSolarDcArrayRealtimeData() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarDcArrayRealtimeData.setId(longCount.incrementAndGet());

        // Create the SolarDcArrayRealtimeData
        SolarDcArrayRealtimeDataDTO solarDcArrayRealtimeDataDTO = solarDcArrayRealtimeDataMapper.toDto(solarDcArrayRealtimeData);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarDcArrayRealtimeDataMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(solarDcArrayRealtimeDataDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the SolarDcArrayRealtimeData in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteSolarDcArrayRealtimeData() throws Exception {
        // Initialize the database
        insertedSolarDcArrayRealtimeData = solarDcArrayRealtimeDataRepository.saveAndFlush(solarDcArrayRealtimeData);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the solarDcArrayRealtimeData
        restSolarDcArrayRealtimeDataMockMvc
            .perform(delete(ENTITY_API_URL_ID, solarDcArrayRealtimeData.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return solarDcArrayRealtimeDataRepository.count();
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

    protected SolarDcArrayRealtimeData getPersistedSolarDcArrayRealtimeData(SolarDcArrayRealtimeData solarDcArrayRealtimeData) {
        return solarDcArrayRealtimeDataRepository.findById(solarDcArrayRealtimeData.getId()).orElseThrow();
    }

    protected void assertPersistedSolarDcArrayRealtimeDataToMatchAllProperties(SolarDcArrayRealtimeData expectedSolarDcArrayRealtimeData) {
        assertSolarDcArrayRealtimeDataAllPropertiesEquals(
            expectedSolarDcArrayRealtimeData,
            getPersistedSolarDcArrayRealtimeData(expectedSolarDcArrayRealtimeData)
        );
    }

    protected void assertPersistedSolarDcArrayRealtimeDataToMatchUpdatableProperties(
        SolarDcArrayRealtimeData expectedSolarDcArrayRealtimeData
    ) {
        assertSolarDcArrayRealtimeDataAllUpdatablePropertiesEquals(
            expectedSolarDcArrayRealtimeData,
            getPersistedSolarDcArrayRealtimeData(expectedSolarDcArrayRealtimeData)
        );
    }
}
