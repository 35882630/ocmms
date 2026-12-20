package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ConfinedSpacePermitAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.ConfinedSpacePermit;
import com.ocmms.cmms.domain.WorkPermit;
import com.ocmms.cmms.repository.ConfinedSpacePermitRepository;
import com.ocmms.cmms.service.ConfinedSpacePermitService;
import com.ocmms.cmms.service.dto.ConfinedSpacePermitDTO;
import com.ocmms.cmms.service.mapper.ConfinedSpacePermitMapper;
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
 * Integration tests for the {@link ConfinedSpacePermitResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ConfinedSpacePermitResourceIT {

    private static final String DEFAULT_SPACE_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_SPACE_DESCRIPTION = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_OXYGEN_PERCENT = new BigDecimal(1);
    private static final BigDecimal UPDATED_OXYGEN_PERCENT = new BigDecimal(2);

    private static final BigDecimal DEFAULT_COMBUSTIBLE_GAS_PERCENT_LEL = new BigDecimal(1);
    private static final BigDecimal UPDATED_COMBUSTIBLE_GAS_PERCENT_LEL = new BigDecimal(2);

    private static final BigDecimal DEFAULT_TOXIC_GAS_PPM = new BigDecimal(1);
    private static final BigDecimal UPDATED_TOXIC_GAS_PPM = new BigDecimal(2);

    private static final Boolean DEFAULT_VENTILATION_PROVIDED = false;
    private static final Boolean UPDATED_VENTILATION_PROVIDED = true;

    private static final String DEFAULT_ATTENDANT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_ATTENDANT_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_RESCUE_PLAN = "AAAAAAAAAA";
    private static final String UPDATED_RESCUE_PLAN = "BBBBBBBBBB";

    private static final Boolean DEFAULT_ISOLATION_VERIFIED = false;
    private static final Boolean UPDATED_ISOLATION_VERIFIED = true;

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/confined-space-permits";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ConfinedSpacePermitRepository confinedSpacePermitRepository;

    @Mock
    private ConfinedSpacePermitRepository confinedSpacePermitRepositoryMock;

    @Autowired
    private ConfinedSpacePermitMapper confinedSpacePermitMapper;

    @Mock
    private ConfinedSpacePermitService confinedSpacePermitServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restConfinedSpacePermitMockMvc;

    private ConfinedSpacePermit confinedSpacePermit;

    private ConfinedSpacePermit insertedConfinedSpacePermit;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ConfinedSpacePermit createEntity(EntityManager em) {
        ConfinedSpacePermit confinedSpacePermit = new ConfinedSpacePermit()
            .spaceDescription(DEFAULT_SPACE_DESCRIPTION)
            .oxygenPercent(DEFAULT_OXYGEN_PERCENT)
            .combustibleGasPercentLEL(DEFAULT_COMBUSTIBLE_GAS_PERCENT_LEL)
            .toxicGasPpm(DEFAULT_TOXIC_GAS_PPM)
            .ventilationProvided(DEFAULT_VENTILATION_PROVIDED)
            .attendantName(DEFAULT_ATTENDANT_NAME)
            .rescuePlan(DEFAULT_RESCUE_PLAN)
            .isolationVerified(DEFAULT_ISOLATION_VERIFIED)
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
        confinedSpacePermit.setWorkPermit(workPermit);
        return confinedSpacePermit;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ConfinedSpacePermit createUpdatedEntity(EntityManager em) {
        ConfinedSpacePermit updatedConfinedSpacePermit = new ConfinedSpacePermit()
            .spaceDescription(UPDATED_SPACE_DESCRIPTION)
            .oxygenPercent(UPDATED_OXYGEN_PERCENT)
            .combustibleGasPercentLEL(UPDATED_COMBUSTIBLE_GAS_PERCENT_LEL)
            .toxicGasPpm(UPDATED_TOXIC_GAS_PPM)
            .ventilationProvided(UPDATED_VENTILATION_PROVIDED)
            .attendantName(UPDATED_ATTENDANT_NAME)
            .rescuePlan(UPDATED_RESCUE_PLAN)
            .isolationVerified(UPDATED_ISOLATION_VERIFIED)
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
        updatedConfinedSpacePermit.setWorkPermit(workPermit);
        return updatedConfinedSpacePermit;
    }

    @BeforeEach
    void initTest() {
        confinedSpacePermit = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedConfinedSpacePermit != null) {
            confinedSpacePermitRepository.delete(insertedConfinedSpacePermit);
            insertedConfinedSpacePermit = null;
        }
    }

    @Test
    @Transactional
    void createConfinedSpacePermit() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ConfinedSpacePermit
        ConfinedSpacePermitDTO confinedSpacePermitDTO = confinedSpacePermitMapper.toDto(confinedSpacePermit);
        var returnedConfinedSpacePermitDTO = om.readValue(
            restConfinedSpacePermitMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(confinedSpacePermitDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ConfinedSpacePermitDTO.class
        );

        // Validate the ConfinedSpacePermit in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedConfinedSpacePermit = confinedSpacePermitMapper.toEntity(returnedConfinedSpacePermitDTO);
        assertConfinedSpacePermitUpdatableFieldsEquals(
            returnedConfinedSpacePermit,
            getPersistedConfinedSpacePermit(returnedConfinedSpacePermit)
        );

        insertedConfinedSpacePermit = returnedConfinedSpacePermit;
    }

    @Test
    @Transactional
    void createConfinedSpacePermitWithExistingId() throws Exception {
        // Create the ConfinedSpacePermit with an existing ID
        confinedSpacePermit.setId(1L);
        ConfinedSpacePermitDTO confinedSpacePermitDTO = confinedSpacePermitMapper.toDto(confinedSpacePermit);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restConfinedSpacePermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(confinedSpacePermitDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ConfinedSpacePermit in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkSpaceDescriptionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        confinedSpacePermit.setSpaceDescription(null);

        // Create the ConfinedSpacePermit, which fails.
        ConfinedSpacePermitDTO confinedSpacePermitDTO = confinedSpacePermitMapper.toDto(confinedSpacePermit);

        restConfinedSpacePermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(confinedSpacePermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkOxygenPercentIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        confinedSpacePermit.setOxygenPercent(null);

        // Create the ConfinedSpacePermit, which fails.
        ConfinedSpacePermitDTO confinedSpacePermitDTO = confinedSpacePermitMapper.toDto(confinedSpacePermit);

        restConfinedSpacePermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(confinedSpacePermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCombustibleGasPercentLELIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        confinedSpacePermit.setCombustibleGasPercentLEL(null);

        // Create the ConfinedSpacePermit, which fails.
        ConfinedSpacePermitDTO confinedSpacePermitDTO = confinedSpacePermitMapper.toDto(confinedSpacePermit);

        restConfinedSpacePermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(confinedSpacePermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkToxicGasPpmIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        confinedSpacePermit.setToxicGasPpm(null);

        // Create the ConfinedSpacePermit, which fails.
        ConfinedSpacePermitDTO confinedSpacePermitDTO = confinedSpacePermitMapper.toDto(confinedSpacePermit);

        restConfinedSpacePermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(confinedSpacePermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkVentilationProvidedIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        confinedSpacePermit.setVentilationProvided(null);

        // Create the ConfinedSpacePermit, which fails.
        ConfinedSpacePermitDTO confinedSpacePermitDTO = confinedSpacePermitMapper.toDto(confinedSpacePermit);

        restConfinedSpacePermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(confinedSpacePermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkAttendantNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        confinedSpacePermit.setAttendantName(null);

        // Create the ConfinedSpacePermit, which fails.
        ConfinedSpacePermitDTO confinedSpacePermitDTO = confinedSpacePermitMapper.toDto(confinedSpacePermit);

        restConfinedSpacePermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(confinedSpacePermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkRescuePlanIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        confinedSpacePermit.setRescuePlan(null);

        // Create the ConfinedSpacePermit, which fails.
        ConfinedSpacePermitDTO confinedSpacePermitDTO = confinedSpacePermitMapper.toDto(confinedSpacePermit);

        restConfinedSpacePermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(confinedSpacePermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkIsolationVerifiedIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        confinedSpacePermit.setIsolationVerified(null);

        // Create the ConfinedSpacePermit, which fails.
        ConfinedSpacePermitDTO confinedSpacePermitDTO = confinedSpacePermitMapper.toDto(confinedSpacePermit);

        restConfinedSpacePermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(confinedSpacePermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllConfinedSpacePermits() throws Exception {
        // Initialize the database
        insertedConfinedSpacePermit = confinedSpacePermitRepository.saveAndFlush(confinedSpacePermit);

        // Get all the confinedSpacePermitList
        restConfinedSpacePermitMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(confinedSpacePermit.getId().intValue())))
            .andExpect(jsonPath("$.[*].spaceDescription").value(hasItem(DEFAULT_SPACE_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].oxygenPercent").value(hasItem(sameNumber(DEFAULT_OXYGEN_PERCENT))))
            .andExpect(jsonPath("$.[*].combustibleGasPercentLEL").value(hasItem(sameNumber(DEFAULT_COMBUSTIBLE_GAS_PERCENT_LEL))))
            .andExpect(jsonPath("$.[*].toxicGasPpm").value(hasItem(sameNumber(DEFAULT_TOXIC_GAS_PPM))))
            .andExpect(jsonPath("$.[*].ventilationProvided").value(hasItem(DEFAULT_VENTILATION_PROVIDED)))
            .andExpect(jsonPath("$.[*].attendantName").value(hasItem(DEFAULT_ATTENDANT_NAME)))
            .andExpect(jsonPath("$.[*].rescuePlan").value(hasItem(DEFAULT_RESCUE_PLAN)))
            .andExpect(jsonPath("$.[*].isolationVerified").value(hasItem(DEFAULT_ISOLATION_VERIFIED)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllConfinedSpacePermitsWithEagerRelationshipsIsEnabled() throws Exception {
        when(confinedSpacePermitServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restConfinedSpacePermitMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(confinedSpacePermitServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllConfinedSpacePermitsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(confinedSpacePermitServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restConfinedSpacePermitMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(confinedSpacePermitRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getConfinedSpacePermit() throws Exception {
        // Initialize the database
        insertedConfinedSpacePermit = confinedSpacePermitRepository.saveAndFlush(confinedSpacePermit);

        // Get the confinedSpacePermit
        restConfinedSpacePermitMockMvc
            .perform(get(ENTITY_API_URL_ID, confinedSpacePermit.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(confinedSpacePermit.getId().intValue()))
            .andExpect(jsonPath("$.spaceDescription").value(DEFAULT_SPACE_DESCRIPTION))
            .andExpect(jsonPath("$.oxygenPercent").value(sameNumber(DEFAULT_OXYGEN_PERCENT)))
            .andExpect(jsonPath("$.combustibleGasPercentLEL").value(sameNumber(DEFAULT_COMBUSTIBLE_GAS_PERCENT_LEL)))
            .andExpect(jsonPath("$.toxicGasPpm").value(sameNumber(DEFAULT_TOXIC_GAS_PPM)))
            .andExpect(jsonPath("$.ventilationProvided").value(DEFAULT_VENTILATION_PROVIDED))
            .andExpect(jsonPath("$.attendantName").value(DEFAULT_ATTENDANT_NAME))
            .andExpect(jsonPath("$.rescuePlan").value(DEFAULT_RESCUE_PLAN))
            .andExpect(jsonPath("$.isolationVerified").value(DEFAULT_ISOLATION_VERIFIED))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getNonExistingConfinedSpacePermit() throws Exception {
        // Get the confinedSpacePermit
        restConfinedSpacePermitMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingConfinedSpacePermit() throws Exception {
        // Initialize the database
        insertedConfinedSpacePermit = confinedSpacePermitRepository.saveAndFlush(confinedSpacePermit);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the confinedSpacePermit
        ConfinedSpacePermit updatedConfinedSpacePermit = confinedSpacePermitRepository.findById(confinedSpacePermit.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedConfinedSpacePermit are not directly saved in db
        em.detach(updatedConfinedSpacePermit);
        updatedConfinedSpacePermit
            .spaceDescription(UPDATED_SPACE_DESCRIPTION)
            .oxygenPercent(UPDATED_OXYGEN_PERCENT)
            .combustibleGasPercentLEL(UPDATED_COMBUSTIBLE_GAS_PERCENT_LEL)
            .toxicGasPpm(UPDATED_TOXIC_GAS_PPM)
            .ventilationProvided(UPDATED_VENTILATION_PROVIDED)
            .attendantName(UPDATED_ATTENDANT_NAME)
            .rescuePlan(UPDATED_RESCUE_PLAN)
            .isolationVerified(UPDATED_ISOLATION_VERIFIED)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        ConfinedSpacePermitDTO confinedSpacePermitDTO = confinedSpacePermitMapper.toDto(updatedConfinedSpacePermit);

        restConfinedSpacePermitMockMvc
            .perform(
                put(ENTITY_API_URL_ID, confinedSpacePermitDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(confinedSpacePermitDTO))
            )
            .andExpect(status().isOk());

        // Validate the ConfinedSpacePermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedConfinedSpacePermitToMatchAllProperties(updatedConfinedSpacePermit);
    }

    @Test
    @Transactional
    void putNonExistingConfinedSpacePermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        confinedSpacePermit.setId(longCount.incrementAndGet());

        // Create the ConfinedSpacePermit
        ConfinedSpacePermitDTO confinedSpacePermitDTO = confinedSpacePermitMapper.toDto(confinedSpacePermit);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restConfinedSpacePermitMockMvc
            .perform(
                put(ENTITY_API_URL_ID, confinedSpacePermitDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(confinedSpacePermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ConfinedSpacePermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchConfinedSpacePermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        confinedSpacePermit.setId(longCount.incrementAndGet());

        // Create the ConfinedSpacePermit
        ConfinedSpacePermitDTO confinedSpacePermitDTO = confinedSpacePermitMapper.toDto(confinedSpacePermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restConfinedSpacePermitMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(confinedSpacePermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ConfinedSpacePermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamConfinedSpacePermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        confinedSpacePermit.setId(longCount.incrementAndGet());

        // Create the ConfinedSpacePermit
        ConfinedSpacePermitDTO confinedSpacePermitDTO = confinedSpacePermitMapper.toDto(confinedSpacePermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restConfinedSpacePermitMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(confinedSpacePermitDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ConfinedSpacePermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateConfinedSpacePermitWithPatch() throws Exception {
        // Initialize the database
        insertedConfinedSpacePermit = confinedSpacePermitRepository.saveAndFlush(confinedSpacePermit);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the confinedSpacePermit using partial update
        ConfinedSpacePermit partialUpdatedConfinedSpacePermit = new ConfinedSpacePermit();
        partialUpdatedConfinedSpacePermit.setId(confinedSpacePermit.getId());

        partialUpdatedConfinedSpacePermit
            .toxicGasPpm(UPDATED_TOXIC_GAS_PPM)
            .ventilationProvided(UPDATED_VENTILATION_PROVIDED)
            .attendantName(UPDATED_ATTENDANT_NAME)
            .rescuePlan(UPDATED_RESCUE_PLAN)
            .isolationVerified(UPDATED_ISOLATION_VERIFIED)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restConfinedSpacePermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedConfinedSpacePermit.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedConfinedSpacePermit))
            )
            .andExpect(status().isOk());

        // Validate the ConfinedSpacePermit in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertConfinedSpacePermitUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedConfinedSpacePermit, confinedSpacePermit),
            getPersistedConfinedSpacePermit(confinedSpacePermit)
        );
    }

    @Test
    @Transactional
    void fullUpdateConfinedSpacePermitWithPatch() throws Exception {
        // Initialize the database
        insertedConfinedSpacePermit = confinedSpacePermitRepository.saveAndFlush(confinedSpacePermit);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the confinedSpacePermit using partial update
        ConfinedSpacePermit partialUpdatedConfinedSpacePermit = new ConfinedSpacePermit();
        partialUpdatedConfinedSpacePermit.setId(confinedSpacePermit.getId());

        partialUpdatedConfinedSpacePermit
            .spaceDescription(UPDATED_SPACE_DESCRIPTION)
            .oxygenPercent(UPDATED_OXYGEN_PERCENT)
            .combustibleGasPercentLEL(UPDATED_COMBUSTIBLE_GAS_PERCENT_LEL)
            .toxicGasPpm(UPDATED_TOXIC_GAS_PPM)
            .ventilationProvided(UPDATED_VENTILATION_PROVIDED)
            .attendantName(UPDATED_ATTENDANT_NAME)
            .rescuePlan(UPDATED_RESCUE_PLAN)
            .isolationVerified(UPDATED_ISOLATION_VERIFIED)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restConfinedSpacePermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedConfinedSpacePermit.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedConfinedSpacePermit))
            )
            .andExpect(status().isOk());

        // Validate the ConfinedSpacePermit in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertConfinedSpacePermitUpdatableFieldsEquals(
            partialUpdatedConfinedSpacePermit,
            getPersistedConfinedSpacePermit(partialUpdatedConfinedSpacePermit)
        );
    }

    @Test
    @Transactional
    void patchNonExistingConfinedSpacePermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        confinedSpacePermit.setId(longCount.incrementAndGet());

        // Create the ConfinedSpacePermit
        ConfinedSpacePermitDTO confinedSpacePermitDTO = confinedSpacePermitMapper.toDto(confinedSpacePermit);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restConfinedSpacePermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, confinedSpacePermitDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(confinedSpacePermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ConfinedSpacePermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchConfinedSpacePermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        confinedSpacePermit.setId(longCount.incrementAndGet());

        // Create the ConfinedSpacePermit
        ConfinedSpacePermitDTO confinedSpacePermitDTO = confinedSpacePermitMapper.toDto(confinedSpacePermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restConfinedSpacePermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(confinedSpacePermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ConfinedSpacePermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamConfinedSpacePermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        confinedSpacePermit.setId(longCount.incrementAndGet());

        // Create the ConfinedSpacePermit
        ConfinedSpacePermitDTO confinedSpacePermitDTO = confinedSpacePermitMapper.toDto(confinedSpacePermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restConfinedSpacePermitMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(confinedSpacePermitDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ConfinedSpacePermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteConfinedSpacePermit() throws Exception {
        // Initialize the database
        insertedConfinedSpacePermit = confinedSpacePermitRepository.saveAndFlush(confinedSpacePermit);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the confinedSpacePermit
        restConfinedSpacePermitMockMvc
            .perform(delete(ENTITY_API_URL_ID, confinedSpacePermit.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return confinedSpacePermitRepository.count();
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

    protected ConfinedSpacePermit getPersistedConfinedSpacePermit(ConfinedSpacePermit confinedSpacePermit) {
        return confinedSpacePermitRepository.findById(confinedSpacePermit.getId()).orElseThrow();
    }

    protected void assertPersistedConfinedSpacePermitToMatchAllProperties(ConfinedSpacePermit expectedConfinedSpacePermit) {
        assertConfinedSpacePermitAllPropertiesEquals(
            expectedConfinedSpacePermit,
            getPersistedConfinedSpacePermit(expectedConfinedSpacePermit)
        );
    }

    protected void assertPersistedConfinedSpacePermitToMatchUpdatableProperties(ConfinedSpacePermit expectedConfinedSpacePermit) {
        assertConfinedSpacePermitAllUpdatablePropertiesEquals(
            expectedConfinedSpacePermit,
            getPersistedConfinedSpacePermit(expectedConfinedSpacePermit)
        );
    }
}
