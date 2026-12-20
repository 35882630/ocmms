package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ElectricalWorkPermitAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.ElectricalWorkPermit;
import com.ocmms.cmms.domain.WorkPermit;
import com.ocmms.cmms.repository.ElectricalWorkPermitRepository;
import com.ocmms.cmms.service.ElectricalWorkPermitService;
import com.ocmms.cmms.service.dto.ElectricalWorkPermitDTO;
import com.ocmms.cmms.service.mapper.ElectricalWorkPermitMapper;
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
 * Integration tests for the {@link ElectricalWorkPermitResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ElectricalWorkPermitResourceIT {

    private static final String DEFAULT_EQUIPMENT_OR_CIRCUIT = "AAAAAAAAAA";
    private static final String UPDATED_EQUIPMENT_OR_CIRCUIT = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_VOLTAGE = new BigDecimal(1);
    private static final BigDecimal UPDATED_VOLTAGE = new BigDecimal(2);

    private static final Boolean DEFAULT_ISOLATION_VERIFIED = false;
    private static final Boolean UPDATED_ISOLATION_VERIFIED = true;

    private static final Boolean DEFAULT_LOTO_APPLIED = false;
    private static final Boolean UPDATED_LOTO_APPLIED = true;

    private static final Boolean DEFAULT_ABSENCE_OF_VOLTAGE_VERIFIED = false;
    private static final Boolean UPDATED_ABSENCE_OF_VOLTAGE_VERIFIED = true;

    private static final Boolean DEFAULT_GROUNDING_APPLIED = false;
    private static final Boolean UPDATED_GROUNDING_APPLIED = true;

    private static final Boolean DEFAULT_ARC_FLASH_PPE_AVAILABLE = false;
    private static final Boolean UPDATED_ARC_FLASH_PPE_AVAILABLE = true;

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/electrical-work-permits";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ElectricalWorkPermitRepository electricalWorkPermitRepository;

    @Mock
    private ElectricalWorkPermitRepository electricalWorkPermitRepositoryMock;

    @Autowired
    private ElectricalWorkPermitMapper electricalWorkPermitMapper;

    @Mock
    private ElectricalWorkPermitService electricalWorkPermitServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restElectricalWorkPermitMockMvc;

    private ElectricalWorkPermit electricalWorkPermit;

    private ElectricalWorkPermit insertedElectricalWorkPermit;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ElectricalWorkPermit createEntity(EntityManager em) {
        ElectricalWorkPermit electricalWorkPermit = new ElectricalWorkPermit()
            .equipmentOrCircuit(DEFAULT_EQUIPMENT_OR_CIRCUIT)
            .voltage(DEFAULT_VOLTAGE)
            .isolationVerified(DEFAULT_ISOLATION_VERIFIED)
            .lotoApplied(DEFAULT_LOTO_APPLIED)
            .absenceOfVoltageVerified(DEFAULT_ABSENCE_OF_VOLTAGE_VERIFIED)
            .groundingApplied(DEFAULT_GROUNDING_APPLIED)
            .arcFlashPpeAvailable(DEFAULT_ARC_FLASH_PPE_AVAILABLE)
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
        electricalWorkPermit.setWorkPermit(workPermit);
        return electricalWorkPermit;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ElectricalWorkPermit createUpdatedEntity(EntityManager em) {
        ElectricalWorkPermit updatedElectricalWorkPermit = new ElectricalWorkPermit()
            .equipmentOrCircuit(UPDATED_EQUIPMENT_OR_CIRCUIT)
            .voltage(UPDATED_VOLTAGE)
            .isolationVerified(UPDATED_ISOLATION_VERIFIED)
            .lotoApplied(UPDATED_LOTO_APPLIED)
            .absenceOfVoltageVerified(UPDATED_ABSENCE_OF_VOLTAGE_VERIFIED)
            .groundingApplied(UPDATED_GROUNDING_APPLIED)
            .arcFlashPpeAvailable(UPDATED_ARC_FLASH_PPE_AVAILABLE)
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
        updatedElectricalWorkPermit.setWorkPermit(workPermit);
        return updatedElectricalWorkPermit;
    }

    @BeforeEach
    void initTest() {
        electricalWorkPermit = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedElectricalWorkPermit != null) {
            electricalWorkPermitRepository.delete(insertedElectricalWorkPermit);
            insertedElectricalWorkPermit = null;
        }
    }

    @Test
    @Transactional
    void createElectricalWorkPermit() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ElectricalWorkPermit
        ElectricalWorkPermitDTO electricalWorkPermitDTO = electricalWorkPermitMapper.toDto(electricalWorkPermit);
        var returnedElectricalWorkPermitDTO = om.readValue(
            restElectricalWorkPermitMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(electricalWorkPermitDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ElectricalWorkPermitDTO.class
        );

        // Validate the ElectricalWorkPermit in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedElectricalWorkPermit = electricalWorkPermitMapper.toEntity(returnedElectricalWorkPermitDTO);
        assertElectricalWorkPermitUpdatableFieldsEquals(
            returnedElectricalWorkPermit,
            getPersistedElectricalWorkPermit(returnedElectricalWorkPermit)
        );

        insertedElectricalWorkPermit = returnedElectricalWorkPermit;
    }

    @Test
    @Transactional
    void createElectricalWorkPermitWithExistingId() throws Exception {
        // Create the ElectricalWorkPermit with an existing ID
        electricalWorkPermit.setId(1L);
        ElectricalWorkPermitDTO electricalWorkPermitDTO = electricalWorkPermitMapper.toDto(electricalWorkPermit);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restElectricalWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(electricalWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ElectricalWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkEquipmentOrCircuitIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        electricalWorkPermit.setEquipmentOrCircuit(null);

        // Create the ElectricalWorkPermit, which fails.
        ElectricalWorkPermitDTO electricalWorkPermitDTO = electricalWorkPermitMapper.toDto(electricalWorkPermit);

        restElectricalWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(electricalWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkVoltageIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        electricalWorkPermit.setVoltage(null);

        // Create the ElectricalWorkPermit, which fails.
        ElectricalWorkPermitDTO electricalWorkPermitDTO = electricalWorkPermitMapper.toDto(electricalWorkPermit);

        restElectricalWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(electricalWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkIsolationVerifiedIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        electricalWorkPermit.setIsolationVerified(null);

        // Create the ElectricalWorkPermit, which fails.
        ElectricalWorkPermitDTO electricalWorkPermitDTO = electricalWorkPermitMapper.toDto(electricalWorkPermit);

        restElectricalWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(electricalWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLotoAppliedIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        electricalWorkPermit.setLotoApplied(null);

        // Create the ElectricalWorkPermit, which fails.
        ElectricalWorkPermitDTO electricalWorkPermitDTO = electricalWorkPermitMapper.toDto(electricalWorkPermit);

        restElectricalWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(electricalWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkAbsenceOfVoltageVerifiedIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        electricalWorkPermit.setAbsenceOfVoltageVerified(null);

        // Create the ElectricalWorkPermit, which fails.
        ElectricalWorkPermitDTO electricalWorkPermitDTO = electricalWorkPermitMapper.toDto(electricalWorkPermit);

        restElectricalWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(electricalWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkGroundingAppliedIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        electricalWorkPermit.setGroundingApplied(null);

        // Create the ElectricalWorkPermit, which fails.
        ElectricalWorkPermitDTO electricalWorkPermitDTO = electricalWorkPermitMapper.toDto(electricalWorkPermit);

        restElectricalWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(electricalWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkArcFlashPpeAvailableIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        electricalWorkPermit.setArcFlashPpeAvailable(null);

        // Create the ElectricalWorkPermit, which fails.
        ElectricalWorkPermitDTO electricalWorkPermitDTO = electricalWorkPermitMapper.toDto(electricalWorkPermit);

        restElectricalWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(electricalWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllElectricalWorkPermits() throws Exception {
        // Initialize the database
        insertedElectricalWorkPermit = electricalWorkPermitRepository.saveAndFlush(electricalWorkPermit);

        // Get all the electricalWorkPermitList
        restElectricalWorkPermitMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(electricalWorkPermit.getId().intValue())))
            .andExpect(jsonPath("$.[*].equipmentOrCircuit").value(hasItem(DEFAULT_EQUIPMENT_OR_CIRCUIT)))
            .andExpect(jsonPath("$.[*].voltage").value(hasItem(sameNumber(DEFAULT_VOLTAGE))))
            .andExpect(jsonPath("$.[*].isolationVerified").value(hasItem(DEFAULT_ISOLATION_VERIFIED)))
            .andExpect(jsonPath("$.[*].lotoApplied").value(hasItem(DEFAULT_LOTO_APPLIED)))
            .andExpect(jsonPath("$.[*].absenceOfVoltageVerified").value(hasItem(DEFAULT_ABSENCE_OF_VOLTAGE_VERIFIED)))
            .andExpect(jsonPath("$.[*].groundingApplied").value(hasItem(DEFAULT_GROUNDING_APPLIED)))
            .andExpect(jsonPath("$.[*].arcFlashPpeAvailable").value(hasItem(DEFAULT_ARC_FLASH_PPE_AVAILABLE)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllElectricalWorkPermitsWithEagerRelationshipsIsEnabled() throws Exception {
        when(electricalWorkPermitServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restElectricalWorkPermitMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(electricalWorkPermitServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllElectricalWorkPermitsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(electricalWorkPermitServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restElectricalWorkPermitMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(electricalWorkPermitRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getElectricalWorkPermit() throws Exception {
        // Initialize the database
        insertedElectricalWorkPermit = electricalWorkPermitRepository.saveAndFlush(electricalWorkPermit);

        // Get the electricalWorkPermit
        restElectricalWorkPermitMockMvc
            .perform(get(ENTITY_API_URL_ID, electricalWorkPermit.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(electricalWorkPermit.getId().intValue()))
            .andExpect(jsonPath("$.equipmentOrCircuit").value(DEFAULT_EQUIPMENT_OR_CIRCUIT))
            .andExpect(jsonPath("$.voltage").value(sameNumber(DEFAULT_VOLTAGE)))
            .andExpect(jsonPath("$.isolationVerified").value(DEFAULT_ISOLATION_VERIFIED))
            .andExpect(jsonPath("$.lotoApplied").value(DEFAULT_LOTO_APPLIED))
            .andExpect(jsonPath("$.absenceOfVoltageVerified").value(DEFAULT_ABSENCE_OF_VOLTAGE_VERIFIED))
            .andExpect(jsonPath("$.groundingApplied").value(DEFAULT_GROUNDING_APPLIED))
            .andExpect(jsonPath("$.arcFlashPpeAvailable").value(DEFAULT_ARC_FLASH_PPE_AVAILABLE))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getNonExistingElectricalWorkPermit() throws Exception {
        // Get the electricalWorkPermit
        restElectricalWorkPermitMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingElectricalWorkPermit() throws Exception {
        // Initialize the database
        insertedElectricalWorkPermit = electricalWorkPermitRepository.saveAndFlush(electricalWorkPermit);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the electricalWorkPermit
        ElectricalWorkPermit updatedElectricalWorkPermit = electricalWorkPermitRepository
            .findById(electricalWorkPermit.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedElectricalWorkPermit are not directly saved in db
        em.detach(updatedElectricalWorkPermit);
        updatedElectricalWorkPermit
            .equipmentOrCircuit(UPDATED_EQUIPMENT_OR_CIRCUIT)
            .voltage(UPDATED_VOLTAGE)
            .isolationVerified(UPDATED_ISOLATION_VERIFIED)
            .lotoApplied(UPDATED_LOTO_APPLIED)
            .absenceOfVoltageVerified(UPDATED_ABSENCE_OF_VOLTAGE_VERIFIED)
            .groundingApplied(UPDATED_GROUNDING_APPLIED)
            .arcFlashPpeAvailable(UPDATED_ARC_FLASH_PPE_AVAILABLE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        ElectricalWorkPermitDTO electricalWorkPermitDTO = electricalWorkPermitMapper.toDto(updatedElectricalWorkPermit);

        restElectricalWorkPermitMockMvc
            .perform(
                put(ENTITY_API_URL_ID, electricalWorkPermitDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(electricalWorkPermitDTO))
            )
            .andExpect(status().isOk());

        // Validate the ElectricalWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedElectricalWorkPermitToMatchAllProperties(updatedElectricalWorkPermit);
    }

    @Test
    @Transactional
    void putNonExistingElectricalWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        electricalWorkPermit.setId(longCount.incrementAndGet());

        // Create the ElectricalWorkPermit
        ElectricalWorkPermitDTO electricalWorkPermitDTO = electricalWorkPermitMapper.toDto(electricalWorkPermit);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restElectricalWorkPermitMockMvc
            .perform(
                put(ENTITY_API_URL_ID, electricalWorkPermitDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(electricalWorkPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ElectricalWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchElectricalWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        electricalWorkPermit.setId(longCount.incrementAndGet());

        // Create the ElectricalWorkPermit
        ElectricalWorkPermitDTO electricalWorkPermitDTO = electricalWorkPermitMapper.toDto(electricalWorkPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restElectricalWorkPermitMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(electricalWorkPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ElectricalWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamElectricalWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        electricalWorkPermit.setId(longCount.incrementAndGet());

        // Create the ElectricalWorkPermit
        ElectricalWorkPermitDTO electricalWorkPermitDTO = electricalWorkPermitMapper.toDto(electricalWorkPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restElectricalWorkPermitMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(electricalWorkPermitDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ElectricalWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateElectricalWorkPermitWithPatch() throws Exception {
        // Initialize the database
        insertedElectricalWorkPermit = electricalWorkPermitRepository.saveAndFlush(electricalWorkPermit);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the electricalWorkPermit using partial update
        ElectricalWorkPermit partialUpdatedElectricalWorkPermit = new ElectricalWorkPermit();
        partialUpdatedElectricalWorkPermit.setId(electricalWorkPermit.getId());

        partialUpdatedElectricalWorkPermit
            .isolationVerified(UPDATED_ISOLATION_VERIFIED)
            .lotoApplied(UPDATED_LOTO_APPLIED)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restElectricalWorkPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedElectricalWorkPermit.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedElectricalWorkPermit))
            )
            .andExpect(status().isOk());

        // Validate the ElectricalWorkPermit in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertElectricalWorkPermitUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedElectricalWorkPermit, electricalWorkPermit),
            getPersistedElectricalWorkPermit(electricalWorkPermit)
        );
    }

    @Test
    @Transactional
    void fullUpdateElectricalWorkPermitWithPatch() throws Exception {
        // Initialize the database
        insertedElectricalWorkPermit = electricalWorkPermitRepository.saveAndFlush(electricalWorkPermit);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the electricalWorkPermit using partial update
        ElectricalWorkPermit partialUpdatedElectricalWorkPermit = new ElectricalWorkPermit();
        partialUpdatedElectricalWorkPermit.setId(electricalWorkPermit.getId());

        partialUpdatedElectricalWorkPermit
            .equipmentOrCircuit(UPDATED_EQUIPMENT_OR_CIRCUIT)
            .voltage(UPDATED_VOLTAGE)
            .isolationVerified(UPDATED_ISOLATION_VERIFIED)
            .lotoApplied(UPDATED_LOTO_APPLIED)
            .absenceOfVoltageVerified(UPDATED_ABSENCE_OF_VOLTAGE_VERIFIED)
            .groundingApplied(UPDATED_GROUNDING_APPLIED)
            .arcFlashPpeAvailable(UPDATED_ARC_FLASH_PPE_AVAILABLE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restElectricalWorkPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedElectricalWorkPermit.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedElectricalWorkPermit))
            )
            .andExpect(status().isOk());

        // Validate the ElectricalWorkPermit in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertElectricalWorkPermitUpdatableFieldsEquals(
            partialUpdatedElectricalWorkPermit,
            getPersistedElectricalWorkPermit(partialUpdatedElectricalWorkPermit)
        );
    }

    @Test
    @Transactional
    void patchNonExistingElectricalWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        electricalWorkPermit.setId(longCount.incrementAndGet());

        // Create the ElectricalWorkPermit
        ElectricalWorkPermitDTO electricalWorkPermitDTO = electricalWorkPermitMapper.toDto(electricalWorkPermit);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restElectricalWorkPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, electricalWorkPermitDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(electricalWorkPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ElectricalWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchElectricalWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        electricalWorkPermit.setId(longCount.incrementAndGet());

        // Create the ElectricalWorkPermit
        ElectricalWorkPermitDTO electricalWorkPermitDTO = electricalWorkPermitMapper.toDto(electricalWorkPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restElectricalWorkPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(electricalWorkPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ElectricalWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamElectricalWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        electricalWorkPermit.setId(longCount.incrementAndGet());

        // Create the ElectricalWorkPermit
        ElectricalWorkPermitDTO electricalWorkPermitDTO = electricalWorkPermitMapper.toDto(electricalWorkPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restElectricalWorkPermitMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(electricalWorkPermitDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ElectricalWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteElectricalWorkPermit() throws Exception {
        // Initialize the database
        insertedElectricalWorkPermit = electricalWorkPermitRepository.saveAndFlush(electricalWorkPermit);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the electricalWorkPermit
        restElectricalWorkPermitMockMvc
            .perform(delete(ENTITY_API_URL_ID, electricalWorkPermit.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return electricalWorkPermitRepository.count();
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

    protected ElectricalWorkPermit getPersistedElectricalWorkPermit(ElectricalWorkPermit electricalWorkPermit) {
        return electricalWorkPermitRepository.findById(electricalWorkPermit.getId()).orElseThrow();
    }

    protected void assertPersistedElectricalWorkPermitToMatchAllProperties(ElectricalWorkPermit expectedElectricalWorkPermit) {
        assertElectricalWorkPermitAllPropertiesEquals(
            expectedElectricalWorkPermit,
            getPersistedElectricalWorkPermit(expectedElectricalWorkPermit)
        );
    }

    protected void assertPersistedElectricalWorkPermitToMatchUpdatableProperties(ElectricalWorkPermit expectedElectricalWorkPermit) {
        assertElectricalWorkPermitAllUpdatablePropertiesEquals(
            expectedElectricalWorkPermit,
            getPersistedElectricalWorkPermit(expectedElectricalWorkPermit)
        );
    }
}
