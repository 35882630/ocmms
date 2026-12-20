package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.SolarDcArrayAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.SolarDcArray;
import com.ocmms.cmms.domain.SolarInverter;
import com.ocmms.cmms.domain.SolarPanelModel;
import com.ocmms.cmms.repository.SolarDcArrayRepository;
import com.ocmms.cmms.service.SolarDcArrayService;
import com.ocmms.cmms.service.dto.SolarDcArrayDTO;
import com.ocmms.cmms.service.mapper.SolarDcArrayMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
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
 * Integration tests for the {@link SolarDcArrayResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class SolarDcArrayResourceIT {

    private static final String DEFAULT_ARRAY_CODE = "AAAAAAAAAA";
    private static final String UPDATED_ARRAY_CODE = "BBBBBBBBBB";

    private static final Integer DEFAULT_STRING_COUNT = 1;
    private static final Integer UPDATED_STRING_COUNT = 2;

    private static final Integer DEFAULT_MODULES_PER_STRING = 1;
    private static final Integer UPDATED_MODULES_PER_STRING = 2;

    private static final BigDecimal DEFAULT_RATED_DC_CAPACITY_KW = new BigDecimal(1);
    private static final BigDecimal UPDATED_RATED_DC_CAPACITY_KW = new BigDecimal(2);

    private static final BigDecimal DEFAULT_AZIMUTH_DEGREES = new BigDecimal(1);
    private static final BigDecimal UPDATED_AZIMUTH_DEGREES = new BigDecimal(2);

    private static final BigDecimal DEFAULT_TILT_DEGREES = new BigDecimal(1);
    private static final BigDecimal UPDATED_TILT_DEGREES = new BigDecimal(2);

    private static final LocalDate DEFAULT_VALID_FROM = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_VALID_FROM = LocalDate.parse("2026-12-02");

    private static final LocalDate DEFAULT_VALID_TO = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_VALID_TO = LocalDate.parse("2026-12-02");

    private static final Boolean DEFAULT_ACTIVE = false;
    private static final Boolean UPDATED_ACTIVE = true;

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/solar-dc-arrays";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private SolarDcArrayRepository solarDcArrayRepository;

    @Mock
    private SolarDcArrayRepository solarDcArrayRepositoryMock;

    @Autowired
    private SolarDcArrayMapper solarDcArrayMapper;

    @Mock
    private SolarDcArrayService solarDcArrayServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restSolarDcArrayMockMvc;

    private SolarDcArray solarDcArray;

    private SolarDcArray insertedSolarDcArray;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static SolarDcArray createEntity(EntityManager em) {
        SolarDcArray solarDcArray = new SolarDcArray()
            .arrayCode(DEFAULT_ARRAY_CODE)
            .stringCount(DEFAULT_STRING_COUNT)
            .modulesPerString(DEFAULT_MODULES_PER_STRING)
            .ratedDcCapacityKw(DEFAULT_RATED_DC_CAPACITY_KW)
            .azimuthDegrees(DEFAULT_AZIMUTH_DEGREES)
            .tiltDegrees(DEFAULT_TILT_DEGREES)
            .validFrom(DEFAULT_VALID_FROM)
            .validTo(DEFAULT_VALID_TO)
            .active(DEFAULT_ACTIVE)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
        // Add required entity
        SolarInverter solarInverter;
        if (TestUtil.findAll(em, SolarInverter.class).isEmpty()) {
            solarInverter = SolarInverterResourceIT.createEntity(em);
            em.persist(solarInverter);
            em.flush();
        } else {
            solarInverter = TestUtil.findAll(em, SolarInverter.class).getFirst();
        }
        solarDcArray.setInverter(solarInverter);
        // Add required entity
        SolarPanelModel solarPanelModel;
        if (TestUtil.findAll(em, SolarPanelModel.class).isEmpty()) {
            solarPanelModel = SolarPanelModelResourceIT.createEntity();
            em.persist(solarPanelModel);
            em.flush();
        } else {
            solarPanelModel = TestUtil.findAll(em, SolarPanelModel.class).getFirst();
        }
        solarDcArray.setPanelModel(solarPanelModel);
        return solarDcArray;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static SolarDcArray createUpdatedEntity(EntityManager em) {
        SolarDcArray updatedSolarDcArray = new SolarDcArray()
            .arrayCode(UPDATED_ARRAY_CODE)
            .stringCount(UPDATED_STRING_COUNT)
            .modulesPerString(UPDATED_MODULES_PER_STRING)
            .ratedDcCapacityKw(UPDATED_RATED_DC_CAPACITY_KW)
            .azimuthDegrees(UPDATED_AZIMUTH_DEGREES)
            .tiltDegrees(UPDATED_TILT_DEGREES)
            .validFrom(UPDATED_VALID_FROM)
            .validTo(UPDATED_VALID_TO)
            .active(UPDATED_ACTIVE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        // Add required entity
        SolarInverter solarInverter;
        if (TestUtil.findAll(em, SolarInverter.class).isEmpty()) {
            solarInverter = SolarInverterResourceIT.createUpdatedEntity(em);
            em.persist(solarInverter);
            em.flush();
        } else {
            solarInverter = TestUtil.findAll(em, SolarInverter.class).getFirst();
        }
        updatedSolarDcArray.setInverter(solarInverter);
        // Add required entity
        SolarPanelModel solarPanelModel;
        if (TestUtil.findAll(em, SolarPanelModel.class).isEmpty()) {
            solarPanelModel = SolarPanelModelResourceIT.createUpdatedEntity();
            em.persist(solarPanelModel);
            em.flush();
        } else {
            solarPanelModel = TestUtil.findAll(em, SolarPanelModel.class).getFirst();
        }
        updatedSolarDcArray.setPanelModel(solarPanelModel);
        return updatedSolarDcArray;
    }

    @BeforeEach
    void initTest() {
        solarDcArray = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedSolarDcArray != null) {
            solarDcArrayRepository.delete(insertedSolarDcArray);
            insertedSolarDcArray = null;
        }
    }

    @Test
    @Transactional
    void createSolarDcArray() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the SolarDcArray
        SolarDcArrayDTO solarDcArrayDTO = solarDcArrayMapper.toDto(solarDcArray);
        var returnedSolarDcArrayDTO = om.readValue(
            restSolarDcArrayMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarDcArrayDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            SolarDcArrayDTO.class
        );

        // Validate the SolarDcArray in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedSolarDcArray = solarDcArrayMapper.toEntity(returnedSolarDcArrayDTO);
        assertSolarDcArrayUpdatableFieldsEquals(returnedSolarDcArray, getPersistedSolarDcArray(returnedSolarDcArray));

        insertedSolarDcArray = returnedSolarDcArray;
    }

    @Test
    @Transactional
    void createSolarDcArrayWithExistingId() throws Exception {
        // Create the SolarDcArray with an existing ID
        solarDcArray.setId(1L);
        SolarDcArrayDTO solarDcArrayDTO = solarDcArrayMapper.toDto(solarDcArray);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restSolarDcArrayMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarDcArrayDTO)))
            .andExpect(status().isBadRequest());

        // Validate the SolarDcArray in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkArrayCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarDcArray.setArrayCode(null);

        // Create the SolarDcArray, which fails.
        SolarDcArrayDTO solarDcArrayDTO = solarDcArrayMapper.toDto(solarDcArray);

        restSolarDcArrayMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarDcArrayDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStringCountIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarDcArray.setStringCount(null);

        // Create the SolarDcArray, which fails.
        SolarDcArrayDTO solarDcArrayDTO = solarDcArrayMapper.toDto(solarDcArray);

        restSolarDcArrayMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarDcArrayDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkModulesPerStringIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarDcArray.setModulesPerString(null);

        // Create the SolarDcArray, which fails.
        SolarDcArrayDTO solarDcArrayDTO = solarDcArrayMapper.toDto(solarDcArray);

        restSolarDcArrayMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarDcArrayDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkRatedDcCapacityKwIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarDcArray.setRatedDcCapacityKw(null);

        // Create the SolarDcArray, which fails.
        SolarDcArrayDTO solarDcArrayDTO = solarDcArrayMapper.toDto(solarDcArray);

        restSolarDcArrayMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarDcArrayDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkValidFromIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarDcArray.setValidFrom(null);

        // Create the SolarDcArray, which fails.
        SolarDcArrayDTO solarDcArrayDTO = solarDcArrayMapper.toDto(solarDcArray);

        restSolarDcArrayMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarDcArrayDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkActiveIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarDcArray.setActive(null);

        // Create the SolarDcArray, which fails.
        SolarDcArrayDTO solarDcArrayDTO = solarDcArrayMapper.toDto(solarDcArray);

        restSolarDcArrayMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarDcArrayDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllSolarDcArrays() throws Exception {
        // Initialize the database
        insertedSolarDcArray = solarDcArrayRepository.saveAndFlush(solarDcArray);

        // Get all the solarDcArrayList
        restSolarDcArrayMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(solarDcArray.getId().intValue())))
            .andExpect(jsonPath("$.[*].arrayCode").value(hasItem(DEFAULT_ARRAY_CODE)))
            .andExpect(jsonPath("$.[*].stringCount").value(hasItem(DEFAULT_STRING_COUNT)))
            .andExpect(jsonPath("$.[*].modulesPerString").value(hasItem(DEFAULT_MODULES_PER_STRING)))
            .andExpect(jsonPath("$.[*].ratedDcCapacityKw").value(hasItem(sameNumber(DEFAULT_RATED_DC_CAPACITY_KW))))
            .andExpect(jsonPath("$.[*].azimuthDegrees").value(hasItem(sameNumber(DEFAULT_AZIMUTH_DEGREES))))
            .andExpect(jsonPath("$.[*].tiltDegrees").value(hasItem(sameNumber(DEFAULT_TILT_DEGREES))))
            .andExpect(jsonPath("$.[*].validFrom").value(hasItem(DEFAULT_VALID_FROM.toString())))
            .andExpect(jsonPath("$.[*].validTo").value(hasItem(DEFAULT_VALID_TO.toString())))
            .andExpect(jsonPath("$.[*].active").value(hasItem(DEFAULT_ACTIVE)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllSolarDcArraysWithEagerRelationshipsIsEnabled() throws Exception {
        when(solarDcArrayServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restSolarDcArrayMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(solarDcArrayServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllSolarDcArraysWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(solarDcArrayServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restSolarDcArrayMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(solarDcArrayRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getSolarDcArray() throws Exception {
        // Initialize the database
        insertedSolarDcArray = solarDcArrayRepository.saveAndFlush(solarDcArray);

        // Get the solarDcArray
        restSolarDcArrayMockMvc
            .perform(get(ENTITY_API_URL_ID, solarDcArray.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(solarDcArray.getId().intValue()))
            .andExpect(jsonPath("$.arrayCode").value(DEFAULT_ARRAY_CODE))
            .andExpect(jsonPath("$.stringCount").value(DEFAULT_STRING_COUNT))
            .andExpect(jsonPath("$.modulesPerString").value(DEFAULT_MODULES_PER_STRING))
            .andExpect(jsonPath("$.ratedDcCapacityKw").value(sameNumber(DEFAULT_RATED_DC_CAPACITY_KW)))
            .andExpect(jsonPath("$.azimuthDegrees").value(sameNumber(DEFAULT_AZIMUTH_DEGREES)))
            .andExpect(jsonPath("$.tiltDegrees").value(sameNumber(DEFAULT_TILT_DEGREES)))
            .andExpect(jsonPath("$.validFrom").value(DEFAULT_VALID_FROM.toString()))
            .andExpect(jsonPath("$.validTo").value(DEFAULT_VALID_TO.toString()))
            .andExpect(jsonPath("$.active").value(DEFAULT_ACTIVE))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getNonExistingSolarDcArray() throws Exception {
        // Get the solarDcArray
        restSolarDcArrayMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingSolarDcArray() throws Exception {
        // Initialize the database
        insertedSolarDcArray = solarDcArrayRepository.saveAndFlush(solarDcArray);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the solarDcArray
        SolarDcArray updatedSolarDcArray = solarDcArrayRepository.findById(solarDcArray.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedSolarDcArray are not directly saved in db
        em.detach(updatedSolarDcArray);
        updatedSolarDcArray
            .arrayCode(UPDATED_ARRAY_CODE)
            .stringCount(UPDATED_STRING_COUNT)
            .modulesPerString(UPDATED_MODULES_PER_STRING)
            .ratedDcCapacityKw(UPDATED_RATED_DC_CAPACITY_KW)
            .azimuthDegrees(UPDATED_AZIMUTH_DEGREES)
            .tiltDegrees(UPDATED_TILT_DEGREES)
            .validFrom(UPDATED_VALID_FROM)
            .validTo(UPDATED_VALID_TO)
            .active(UPDATED_ACTIVE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        SolarDcArrayDTO solarDcArrayDTO = solarDcArrayMapper.toDto(updatedSolarDcArray);

        restSolarDcArrayMockMvc
            .perform(
                put(ENTITY_API_URL_ID, solarDcArrayDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(solarDcArrayDTO))
            )
            .andExpect(status().isOk());

        // Validate the SolarDcArray in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedSolarDcArrayToMatchAllProperties(updatedSolarDcArray);
    }

    @Test
    @Transactional
    void putNonExistingSolarDcArray() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarDcArray.setId(longCount.incrementAndGet());

        // Create the SolarDcArray
        SolarDcArrayDTO solarDcArrayDTO = solarDcArrayMapper.toDto(solarDcArray);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSolarDcArrayMockMvc
            .perform(
                put(ENTITY_API_URL_ID, solarDcArrayDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(solarDcArrayDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarDcArray in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchSolarDcArray() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarDcArray.setId(longCount.incrementAndGet());

        // Create the SolarDcArray
        SolarDcArrayDTO solarDcArrayDTO = solarDcArrayMapper.toDto(solarDcArray);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarDcArrayMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(solarDcArrayDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarDcArray in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamSolarDcArray() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarDcArray.setId(longCount.incrementAndGet());

        // Create the SolarDcArray
        SolarDcArrayDTO solarDcArrayDTO = solarDcArrayMapper.toDto(solarDcArray);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarDcArrayMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarDcArrayDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the SolarDcArray in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateSolarDcArrayWithPatch() throws Exception {
        // Initialize the database
        insertedSolarDcArray = solarDcArrayRepository.saveAndFlush(solarDcArray);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the solarDcArray using partial update
        SolarDcArray partialUpdatedSolarDcArray = new SolarDcArray();
        partialUpdatedSolarDcArray.setId(solarDcArray.getId());

        partialUpdatedSolarDcArray
            .arrayCode(UPDATED_ARRAY_CODE)
            .azimuthDegrees(UPDATED_AZIMUTH_DEGREES)
            .validFrom(UPDATED_VALID_FROM)
            .validTo(UPDATED_VALID_TO)
            .active(UPDATED_ACTIVE)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restSolarDcArrayMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSolarDcArray.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSolarDcArray))
            )
            .andExpect(status().isOk());

        // Validate the SolarDcArray in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSolarDcArrayUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedSolarDcArray, solarDcArray),
            getPersistedSolarDcArray(solarDcArray)
        );
    }

    @Test
    @Transactional
    void fullUpdateSolarDcArrayWithPatch() throws Exception {
        // Initialize the database
        insertedSolarDcArray = solarDcArrayRepository.saveAndFlush(solarDcArray);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the solarDcArray using partial update
        SolarDcArray partialUpdatedSolarDcArray = new SolarDcArray();
        partialUpdatedSolarDcArray.setId(solarDcArray.getId());

        partialUpdatedSolarDcArray
            .arrayCode(UPDATED_ARRAY_CODE)
            .stringCount(UPDATED_STRING_COUNT)
            .modulesPerString(UPDATED_MODULES_PER_STRING)
            .ratedDcCapacityKw(UPDATED_RATED_DC_CAPACITY_KW)
            .azimuthDegrees(UPDATED_AZIMUTH_DEGREES)
            .tiltDegrees(UPDATED_TILT_DEGREES)
            .validFrom(UPDATED_VALID_FROM)
            .validTo(UPDATED_VALID_TO)
            .active(UPDATED_ACTIVE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restSolarDcArrayMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSolarDcArray.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSolarDcArray))
            )
            .andExpect(status().isOk());

        // Validate the SolarDcArray in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSolarDcArrayUpdatableFieldsEquals(partialUpdatedSolarDcArray, getPersistedSolarDcArray(partialUpdatedSolarDcArray));
    }

    @Test
    @Transactional
    void patchNonExistingSolarDcArray() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarDcArray.setId(longCount.incrementAndGet());

        // Create the SolarDcArray
        SolarDcArrayDTO solarDcArrayDTO = solarDcArrayMapper.toDto(solarDcArray);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSolarDcArrayMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, solarDcArrayDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(solarDcArrayDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarDcArray in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchSolarDcArray() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarDcArray.setId(longCount.incrementAndGet());

        // Create the SolarDcArray
        SolarDcArrayDTO solarDcArrayDTO = solarDcArrayMapper.toDto(solarDcArray);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarDcArrayMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(solarDcArrayDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarDcArray in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamSolarDcArray() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarDcArray.setId(longCount.incrementAndGet());

        // Create the SolarDcArray
        SolarDcArrayDTO solarDcArrayDTO = solarDcArrayMapper.toDto(solarDcArray);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarDcArrayMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(solarDcArrayDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the SolarDcArray in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteSolarDcArray() throws Exception {
        // Initialize the database
        insertedSolarDcArray = solarDcArrayRepository.saveAndFlush(solarDcArray);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the solarDcArray
        restSolarDcArrayMockMvc
            .perform(delete(ENTITY_API_URL_ID, solarDcArray.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return solarDcArrayRepository.count();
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

    protected SolarDcArray getPersistedSolarDcArray(SolarDcArray solarDcArray) {
        return solarDcArrayRepository.findById(solarDcArray.getId()).orElseThrow();
    }

    protected void assertPersistedSolarDcArrayToMatchAllProperties(SolarDcArray expectedSolarDcArray) {
        assertSolarDcArrayAllPropertiesEquals(expectedSolarDcArray, getPersistedSolarDcArray(expectedSolarDcArray));
    }

    protected void assertPersistedSolarDcArrayToMatchUpdatableProperties(SolarDcArray expectedSolarDcArray) {
        assertSolarDcArrayAllUpdatablePropertiesEquals(expectedSolarDcArray, getPersistedSolarDcArray(expectedSolarDcArray));
    }
}
