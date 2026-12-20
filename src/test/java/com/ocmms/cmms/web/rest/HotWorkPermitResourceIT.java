package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.HotWorkPermitAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.HotWorkPermit;
import com.ocmms.cmms.domain.WorkPermit;
import com.ocmms.cmms.repository.HotWorkPermitRepository;
import com.ocmms.cmms.service.HotWorkPermitService;
import com.ocmms.cmms.service.dto.HotWorkPermitDTO;
import com.ocmms.cmms.service.mapper.HotWorkPermitMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.time.Instant;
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
 * Integration tests for the {@link HotWorkPermitResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class HotWorkPermitResourceIT {

    private static final String DEFAULT_ACTIVITY_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_ACTIVITY_TYPE = "BBBBBBBBBB";

    private static final Boolean DEFAULT_FIRE_WATCH_REQUIRED = false;
    private static final Boolean UPDATED_FIRE_WATCH_REQUIRED = true;

    private static final String DEFAULT_FIRE_WATCH_NAME = "AAAAAAAAAA";
    private static final String UPDATED_FIRE_WATCH_NAME = "BBBBBBBBBB";

    private static final Boolean DEFAULT_FIRE_EXTINGUISHER_AVAILABLE = false;
    private static final Boolean UPDATED_FIRE_EXTINGUISHER_AVAILABLE = true;

    private static final Boolean DEFAULT_COMBUSTIBLE_MATERIALS_CLEARED = false;
    private static final Boolean UPDATED_COMBUSTIBLE_MATERIALS_CLEARED = true;

    private static final Boolean DEFAULT_GAS_TEST_REQUIRED = false;
    private static final Boolean UPDATED_GAS_TEST_REQUIRED = true;

    private static final BigDecimal DEFAULT_GAS_TEST_RESULT = new BigDecimal(1);
    private static final BigDecimal UPDATED_GAS_TEST_RESULT = new BigDecimal(2);

    private static final Boolean DEFAULT_FIRE_BLANKET_USED = false;
    private static final Boolean UPDATED_FIRE_BLANKET_USED = true;

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/hot-work-permits";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private HotWorkPermitRepository hotWorkPermitRepository;

    @Mock
    private HotWorkPermitRepository hotWorkPermitRepositoryMock;

    @Autowired
    private HotWorkPermitMapper hotWorkPermitMapper;

    @Mock
    private HotWorkPermitService hotWorkPermitServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restHotWorkPermitMockMvc;

    private HotWorkPermit hotWorkPermit;

    private HotWorkPermit insertedHotWorkPermit;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static HotWorkPermit createEntity(EntityManager em) {
        HotWorkPermit hotWorkPermit = new HotWorkPermit()
            .activityType(DEFAULT_ACTIVITY_TYPE)
            .fireWatchRequired(DEFAULT_FIRE_WATCH_REQUIRED)
            .fireWatchName(DEFAULT_FIRE_WATCH_NAME)
            .fireExtinguisherAvailable(DEFAULT_FIRE_EXTINGUISHER_AVAILABLE)
            .combustibleMaterialsCleared(DEFAULT_COMBUSTIBLE_MATERIALS_CLEARED)
            .gasTestRequired(DEFAULT_GAS_TEST_REQUIRED)
            .gasTestResult(DEFAULT_GAS_TEST_RESULT)
            .fireBlanketUsed(DEFAULT_FIRE_BLANKET_USED)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
        // Add required entity
        WorkPermit workPermit;
        if (TestUtil.findAll(em, WorkPermit.class).isEmpty()) {
            workPermit = WorkPermitResourceIT.createEntity(em);
            em.persist(workPermit);
            em.flush();
        } else {
            workPermit = TestUtil.findAll(em, WorkPermit.class).getFirst();
        }
        hotWorkPermit.setWorkPermit(workPermit);
        return hotWorkPermit;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static HotWorkPermit createUpdatedEntity(EntityManager em) {
        HotWorkPermit updatedHotWorkPermit = new HotWorkPermit()
            .activityType(UPDATED_ACTIVITY_TYPE)
            .fireWatchRequired(UPDATED_FIRE_WATCH_REQUIRED)
            .fireWatchName(UPDATED_FIRE_WATCH_NAME)
            .fireExtinguisherAvailable(UPDATED_FIRE_EXTINGUISHER_AVAILABLE)
            .combustibleMaterialsCleared(UPDATED_COMBUSTIBLE_MATERIALS_CLEARED)
            .gasTestRequired(UPDATED_GAS_TEST_REQUIRED)
            .gasTestResult(UPDATED_GAS_TEST_RESULT)
            .fireBlanketUsed(UPDATED_FIRE_BLANKET_USED)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        // Add required entity
        WorkPermit workPermit;
        if (TestUtil.findAll(em, WorkPermit.class).isEmpty()) {
            workPermit = WorkPermitResourceIT.createUpdatedEntity(em);
            em.persist(workPermit);
            em.flush();
        } else {
            workPermit = TestUtil.findAll(em, WorkPermit.class).getFirst();
        }
        updatedHotWorkPermit.setWorkPermit(workPermit);
        return updatedHotWorkPermit;
    }

    @BeforeEach
    void initTest() {
        hotWorkPermit = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedHotWorkPermit != null) {
            hotWorkPermitRepository.delete(insertedHotWorkPermit);
            insertedHotWorkPermit = null;
        }
    }

    @Test
    @Transactional
    void createHotWorkPermit() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the HotWorkPermit
        HotWorkPermitDTO hotWorkPermitDTO = hotWorkPermitMapper.toDto(hotWorkPermit);
        var returnedHotWorkPermitDTO = om.readValue(
            restHotWorkPermitMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotWorkPermitDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            HotWorkPermitDTO.class
        );

        // Validate the HotWorkPermit in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedHotWorkPermit = hotWorkPermitMapper.toEntity(returnedHotWorkPermitDTO);
        assertHotWorkPermitUpdatableFieldsEquals(returnedHotWorkPermit, getPersistedHotWorkPermit(returnedHotWorkPermit));

        insertedHotWorkPermit = returnedHotWorkPermit;
    }

    @Test
    @Transactional
    void createHotWorkPermitWithExistingId() throws Exception {
        // Create the HotWorkPermit with an existing ID
        hotWorkPermit.setId(1L);
        HotWorkPermitDTO hotWorkPermitDTO = hotWorkPermitMapper.toDto(hotWorkPermit);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restHotWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        // Validate the HotWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkActivityTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        hotWorkPermit.setActivityType(null);

        // Create the HotWorkPermit, which fails.
        HotWorkPermitDTO hotWorkPermitDTO = hotWorkPermitMapper.toDto(hotWorkPermit);

        restHotWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFireWatchRequiredIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        hotWorkPermit.setFireWatchRequired(null);

        // Create the HotWorkPermit, which fails.
        HotWorkPermitDTO hotWorkPermitDTO = hotWorkPermitMapper.toDto(hotWorkPermit);

        restHotWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFireExtinguisherAvailableIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        hotWorkPermit.setFireExtinguisherAvailable(null);

        // Create the HotWorkPermit, which fails.
        HotWorkPermitDTO hotWorkPermitDTO = hotWorkPermitMapper.toDto(hotWorkPermit);

        restHotWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCombustibleMaterialsClearedIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        hotWorkPermit.setCombustibleMaterialsCleared(null);

        // Create the HotWorkPermit, which fails.
        HotWorkPermitDTO hotWorkPermitDTO = hotWorkPermitMapper.toDto(hotWorkPermit);

        restHotWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkGasTestRequiredIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        hotWorkPermit.setGasTestRequired(null);

        // Create the HotWorkPermit, which fails.
        HotWorkPermitDTO hotWorkPermitDTO = hotWorkPermitMapper.toDto(hotWorkPermit);

        restHotWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFireBlanketUsedIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        hotWorkPermit.setFireBlanketUsed(null);

        // Create the HotWorkPermit, which fails.
        HotWorkPermitDTO hotWorkPermitDTO = hotWorkPermitMapper.toDto(hotWorkPermit);

        restHotWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllHotWorkPermits() throws Exception {
        // Initialize the database
        insertedHotWorkPermit = hotWorkPermitRepository.saveAndFlush(hotWorkPermit);

        // Get all the hotWorkPermitList
        restHotWorkPermitMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(hotWorkPermit.getId().intValue())))
            .andExpect(jsonPath("$.[*].activityType").value(hasItem(DEFAULT_ACTIVITY_TYPE)))
            .andExpect(jsonPath("$.[*].fireWatchRequired").value(hasItem(DEFAULT_FIRE_WATCH_REQUIRED)))
            .andExpect(jsonPath("$.[*].fireWatchName").value(hasItem(DEFAULT_FIRE_WATCH_NAME)))
            .andExpect(jsonPath("$.[*].fireExtinguisherAvailable").value(hasItem(DEFAULT_FIRE_EXTINGUISHER_AVAILABLE)))
            .andExpect(jsonPath("$.[*].combustibleMaterialsCleared").value(hasItem(DEFAULT_COMBUSTIBLE_MATERIALS_CLEARED)))
            .andExpect(jsonPath("$.[*].gasTestRequired").value(hasItem(DEFAULT_GAS_TEST_REQUIRED)))
            .andExpect(jsonPath("$.[*].gasTestResult").value(hasItem(sameNumber(DEFAULT_GAS_TEST_RESULT))))
            .andExpect(jsonPath("$.[*].fireBlanketUsed").value(hasItem(DEFAULT_FIRE_BLANKET_USED)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllHotWorkPermitsWithEagerRelationshipsIsEnabled() throws Exception {
        when(hotWorkPermitServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restHotWorkPermitMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(hotWorkPermitServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllHotWorkPermitsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(hotWorkPermitServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restHotWorkPermitMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(hotWorkPermitRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getHotWorkPermit() throws Exception {
        // Initialize the database
        insertedHotWorkPermit = hotWorkPermitRepository.saveAndFlush(hotWorkPermit);

        // Get the hotWorkPermit
        restHotWorkPermitMockMvc
            .perform(get(ENTITY_API_URL_ID, hotWorkPermit.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(hotWorkPermit.getId().intValue()))
            .andExpect(jsonPath("$.activityType").value(DEFAULT_ACTIVITY_TYPE))
            .andExpect(jsonPath("$.fireWatchRequired").value(DEFAULT_FIRE_WATCH_REQUIRED))
            .andExpect(jsonPath("$.fireWatchName").value(DEFAULT_FIRE_WATCH_NAME))
            .andExpect(jsonPath("$.fireExtinguisherAvailable").value(DEFAULT_FIRE_EXTINGUISHER_AVAILABLE))
            .andExpect(jsonPath("$.combustibleMaterialsCleared").value(DEFAULT_COMBUSTIBLE_MATERIALS_CLEARED))
            .andExpect(jsonPath("$.gasTestRequired").value(DEFAULT_GAS_TEST_REQUIRED))
            .andExpect(jsonPath("$.gasTestResult").value(sameNumber(DEFAULT_GAS_TEST_RESULT)))
            .andExpect(jsonPath("$.fireBlanketUsed").value(DEFAULT_FIRE_BLANKET_USED))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getNonExistingHotWorkPermit() throws Exception {
        // Get the hotWorkPermit
        restHotWorkPermitMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingHotWorkPermit() throws Exception {
        // Initialize the database
        insertedHotWorkPermit = hotWorkPermitRepository.saveAndFlush(hotWorkPermit);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the hotWorkPermit
        HotWorkPermit updatedHotWorkPermit = hotWorkPermitRepository.findById(hotWorkPermit.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedHotWorkPermit are not directly saved in db
        em.detach(updatedHotWorkPermit);
        updatedHotWorkPermit
            .activityType(UPDATED_ACTIVITY_TYPE)
            .fireWatchRequired(UPDATED_FIRE_WATCH_REQUIRED)
            .fireWatchName(UPDATED_FIRE_WATCH_NAME)
            .fireExtinguisherAvailable(UPDATED_FIRE_EXTINGUISHER_AVAILABLE)
            .combustibleMaterialsCleared(UPDATED_COMBUSTIBLE_MATERIALS_CLEARED)
            .gasTestRequired(UPDATED_GAS_TEST_REQUIRED)
            .gasTestResult(UPDATED_GAS_TEST_RESULT)
            .fireBlanketUsed(UPDATED_FIRE_BLANKET_USED)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        HotWorkPermitDTO hotWorkPermitDTO = hotWorkPermitMapper.toDto(updatedHotWorkPermit);

        restHotWorkPermitMockMvc
            .perform(
                put(ENTITY_API_URL_ID, hotWorkPermitDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(hotWorkPermitDTO))
            )
            .andExpect(status().isOk());

        // Validate the HotWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedHotWorkPermitToMatchAllProperties(updatedHotWorkPermit);
    }

    @Test
    @Transactional
    void putNonExistingHotWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        hotWorkPermit.setId(longCount.incrementAndGet());

        // Create the HotWorkPermit
        HotWorkPermitDTO hotWorkPermitDTO = hotWorkPermitMapper.toDto(hotWorkPermit);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restHotWorkPermitMockMvc
            .perform(
                put(ENTITY_API_URL_ID, hotWorkPermitDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(hotWorkPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the HotWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchHotWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        hotWorkPermit.setId(longCount.incrementAndGet());

        // Create the HotWorkPermit
        HotWorkPermitDTO hotWorkPermitDTO = hotWorkPermitMapper.toDto(hotWorkPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHotWorkPermitMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(hotWorkPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the HotWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamHotWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        hotWorkPermit.setId(longCount.incrementAndGet());

        // Create the HotWorkPermit
        HotWorkPermitDTO hotWorkPermitDTO = hotWorkPermitMapper.toDto(hotWorkPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHotWorkPermitMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotWorkPermitDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the HotWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateHotWorkPermitWithPatch() throws Exception {
        // Initialize the database
        insertedHotWorkPermit = hotWorkPermitRepository.saveAndFlush(hotWorkPermit);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the hotWorkPermit using partial update
        HotWorkPermit partialUpdatedHotWorkPermit = new HotWorkPermit();
        partialUpdatedHotWorkPermit.setId(hotWorkPermit.getId());

        partialUpdatedHotWorkPermit
            .activityType(UPDATED_ACTIVITY_TYPE)
            .fireExtinguisherAvailable(UPDATED_FIRE_EXTINGUISHER_AVAILABLE)
            .gasTestRequired(UPDATED_GAS_TEST_REQUIRED)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restHotWorkPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedHotWorkPermit.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedHotWorkPermit))
            )
            .andExpect(status().isOk());

        // Validate the HotWorkPermit in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertHotWorkPermitUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedHotWorkPermit, hotWorkPermit),
            getPersistedHotWorkPermit(hotWorkPermit)
        );
    }

    @Test
    @Transactional
    void fullUpdateHotWorkPermitWithPatch() throws Exception {
        // Initialize the database
        insertedHotWorkPermit = hotWorkPermitRepository.saveAndFlush(hotWorkPermit);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the hotWorkPermit using partial update
        HotWorkPermit partialUpdatedHotWorkPermit = new HotWorkPermit();
        partialUpdatedHotWorkPermit.setId(hotWorkPermit.getId());

        partialUpdatedHotWorkPermit
            .activityType(UPDATED_ACTIVITY_TYPE)
            .fireWatchRequired(UPDATED_FIRE_WATCH_REQUIRED)
            .fireWatchName(UPDATED_FIRE_WATCH_NAME)
            .fireExtinguisherAvailable(UPDATED_FIRE_EXTINGUISHER_AVAILABLE)
            .combustibleMaterialsCleared(UPDATED_COMBUSTIBLE_MATERIALS_CLEARED)
            .gasTestRequired(UPDATED_GAS_TEST_REQUIRED)
            .gasTestResult(UPDATED_GAS_TEST_RESULT)
            .fireBlanketUsed(UPDATED_FIRE_BLANKET_USED)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restHotWorkPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedHotWorkPermit.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedHotWorkPermit))
            )
            .andExpect(status().isOk());

        // Validate the HotWorkPermit in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertHotWorkPermitUpdatableFieldsEquals(partialUpdatedHotWorkPermit, getPersistedHotWorkPermit(partialUpdatedHotWorkPermit));
    }

    @Test
    @Transactional
    void patchNonExistingHotWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        hotWorkPermit.setId(longCount.incrementAndGet());

        // Create the HotWorkPermit
        HotWorkPermitDTO hotWorkPermitDTO = hotWorkPermitMapper.toDto(hotWorkPermit);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restHotWorkPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, hotWorkPermitDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(hotWorkPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the HotWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchHotWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        hotWorkPermit.setId(longCount.incrementAndGet());

        // Create the HotWorkPermit
        HotWorkPermitDTO hotWorkPermitDTO = hotWorkPermitMapper.toDto(hotWorkPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHotWorkPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(hotWorkPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the HotWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamHotWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        hotWorkPermit.setId(longCount.incrementAndGet());

        // Create the HotWorkPermit
        HotWorkPermitDTO hotWorkPermitDTO = hotWorkPermitMapper.toDto(hotWorkPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHotWorkPermitMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(hotWorkPermitDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the HotWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteHotWorkPermit() throws Exception {
        // Initialize the database
        insertedHotWorkPermit = hotWorkPermitRepository.saveAndFlush(hotWorkPermit);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the hotWorkPermit
        restHotWorkPermitMockMvc
            .perform(delete(ENTITY_API_URL_ID, hotWorkPermit.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return hotWorkPermitRepository.count();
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

    protected HotWorkPermit getPersistedHotWorkPermit(HotWorkPermit hotWorkPermit) {
        return hotWorkPermitRepository.findById(hotWorkPermit.getId()).orElseThrow();
    }

    protected void assertPersistedHotWorkPermitToMatchAllProperties(HotWorkPermit expectedHotWorkPermit) {
        assertHotWorkPermitAllPropertiesEquals(expectedHotWorkPermit, getPersistedHotWorkPermit(expectedHotWorkPermit));
    }

    protected void assertPersistedHotWorkPermitToMatchUpdatableProperties(HotWorkPermit expectedHotWorkPermit) {
        assertHotWorkPermitAllUpdatablePropertiesEquals(expectedHotWorkPermit, getPersistedHotWorkPermit(expectedHotWorkPermit));
    }
}
