package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.LiftingWorkPermitAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.LiftingWorkPermit;
import com.ocmms.cmms.domain.WorkPermit;
import com.ocmms.cmms.repository.LiftingWorkPermitRepository;
import com.ocmms.cmms.service.LiftingWorkPermitService;
import com.ocmms.cmms.service.dto.LiftingWorkPermitDTO;
import com.ocmms.cmms.service.mapper.LiftingWorkPermitMapper;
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
 * Integration tests for the {@link LiftingWorkPermitResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class LiftingWorkPermitResourceIT {

    private static final String DEFAULT_LIFTING_PLAN_NUMBER = "AAAAAAAAAA";
    private static final String UPDATED_LIFTING_PLAN_NUMBER = "BBBBBBBBBB";

    private static final String DEFAULT_LOAD_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_LOAD_DESCRIPTION = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_LOAD_WEIGHT_TONS = new BigDecimal(1);
    private static final BigDecimal UPDATED_LOAD_WEIGHT_TONS = new BigDecimal(2);

    private static final String DEFAULT_LIFTING_EQUIPMENT = "AAAAAAAAAA";
    private static final String UPDATED_LIFTING_EQUIPMENT = "BBBBBBBBBB";

    private static final Boolean DEFAULT_EQUIPMENT_INSPECTION_VALID = false;
    private static final Boolean UPDATED_EQUIPMENT_INSPECTION_VALID = true;

    private static final Boolean DEFAULT_OPERATOR_QUALIFIED = false;
    private static final Boolean UPDATED_OPERATOR_QUALIFIED = true;

    private static final Boolean DEFAULT_RIGGING_INSPECTED = false;
    private static final Boolean UPDATED_RIGGING_INSPECTED = true;

    private static final Boolean DEFAULT_GROUND_BEARING_CHECKED = false;
    private static final Boolean UPDATED_GROUND_BEARING_CHECKED = true;

    private static final Boolean DEFAULT_EXCLUSION_ZONE_ESTABLISHED = false;
    private static final Boolean UPDATED_EXCLUSION_ZONE_ESTABLISHED = true;

    private static final String DEFAULT_SIGNAL_PERSON_NAME = "AAAAAAAAAA";
    private static final String UPDATED_SIGNAL_PERSON_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/lifting-work-permits";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private LiftingWorkPermitRepository liftingWorkPermitRepository;

    @Mock
    private LiftingWorkPermitRepository liftingWorkPermitRepositoryMock;

    @Autowired
    private LiftingWorkPermitMapper liftingWorkPermitMapper;

    @Mock
    private LiftingWorkPermitService liftingWorkPermitServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restLiftingWorkPermitMockMvc;

    private LiftingWorkPermit liftingWorkPermit;

    private LiftingWorkPermit insertedLiftingWorkPermit;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static LiftingWorkPermit createEntity(EntityManager em) {
        LiftingWorkPermit liftingWorkPermit = new LiftingWorkPermit()
            .liftingPlanNumber(DEFAULT_LIFTING_PLAN_NUMBER)
            .loadDescription(DEFAULT_LOAD_DESCRIPTION)
            .loadWeightTons(DEFAULT_LOAD_WEIGHT_TONS)
            .liftingEquipment(DEFAULT_LIFTING_EQUIPMENT)
            .equipmentInspectionValid(DEFAULT_EQUIPMENT_INSPECTION_VALID)
            .operatorQualified(DEFAULT_OPERATOR_QUALIFIED)
            .riggingInspected(DEFAULT_RIGGING_INSPECTED)
            .groundBearingChecked(DEFAULT_GROUND_BEARING_CHECKED)
            .exclusionZoneEstablished(DEFAULT_EXCLUSION_ZONE_ESTABLISHED)
            .signalPersonName(DEFAULT_SIGNAL_PERSON_NAME)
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
        liftingWorkPermit.setWorkPermit(workPermit);
        return liftingWorkPermit;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static LiftingWorkPermit createUpdatedEntity(EntityManager em) {
        LiftingWorkPermit updatedLiftingWorkPermit = new LiftingWorkPermit()
            .liftingPlanNumber(UPDATED_LIFTING_PLAN_NUMBER)
            .loadDescription(UPDATED_LOAD_DESCRIPTION)
            .loadWeightTons(UPDATED_LOAD_WEIGHT_TONS)
            .liftingEquipment(UPDATED_LIFTING_EQUIPMENT)
            .equipmentInspectionValid(UPDATED_EQUIPMENT_INSPECTION_VALID)
            .operatorQualified(UPDATED_OPERATOR_QUALIFIED)
            .riggingInspected(UPDATED_RIGGING_INSPECTED)
            .groundBearingChecked(UPDATED_GROUND_BEARING_CHECKED)
            .exclusionZoneEstablished(UPDATED_EXCLUSION_ZONE_ESTABLISHED)
            .signalPersonName(UPDATED_SIGNAL_PERSON_NAME)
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
        updatedLiftingWorkPermit.setWorkPermit(workPermit);
        return updatedLiftingWorkPermit;
    }

    @BeforeEach
    void initTest() {
        liftingWorkPermit = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedLiftingWorkPermit != null) {
            liftingWorkPermitRepository.delete(insertedLiftingWorkPermit);
            insertedLiftingWorkPermit = null;
        }
    }

    @Test
    @Transactional
    void createLiftingWorkPermit() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the LiftingWorkPermit
        LiftingWorkPermitDTO liftingWorkPermitDTO = liftingWorkPermitMapper.toDto(liftingWorkPermit);
        var returnedLiftingWorkPermitDTO = om.readValue(
            restLiftingWorkPermitMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(liftingWorkPermitDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            LiftingWorkPermitDTO.class
        );

        // Validate the LiftingWorkPermit in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedLiftingWorkPermit = liftingWorkPermitMapper.toEntity(returnedLiftingWorkPermitDTO);
        assertLiftingWorkPermitUpdatableFieldsEquals(returnedLiftingWorkPermit, getPersistedLiftingWorkPermit(returnedLiftingWorkPermit));

        insertedLiftingWorkPermit = returnedLiftingWorkPermit;
    }

    @Test
    @Transactional
    void createLiftingWorkPermitWithExistingId() throws Exception {
        // Create the LiftingWorkPermit with an existing ID
        liftingWorkPermit.setId(1L);
        LiftingWorkPermitDTO liftingWorkPermitDTO = liftingWorkPermitMapper.toDto(liftingWorkPermit);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restLiftingWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(liftingWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        // Validate the LiftingWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkLiftingPlanNumberIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        liftingWorkPermit.setLiftingPlanNumber(null);

        // Create the LiftingWorkPermit, which fails.
        LiftingWorkPermitDTO liftingWorkPermitDTO = liftingWorkPermitMapper.toDto(liftingWorkPermit);

        restLiftingWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(liftingWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLoadDescriptionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        liftingWorkPermit.setLoadDescription(null);

        // Create the LiftingWorkPermit, which fails.
        LiftingWorkPermitDTO liftingWorkPermitDTO = liftingWorkPermitMapper.toDto(liftingWorkPermit);

        restLiftingWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(liftingWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLoadWeightTonsIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        liftingWorkPermit.setLoadWeightTons(null);

        // Create the LiftingWorkPermit, which fails.
        LiftingWorkPermitDTO liftingWorkPermitDTO = liftingWorkPermitMapper.toDto(liftingWorkPermit);

        restLiftingWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(liftingWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLiftingEquipmentIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        liftingWorkPermit.setLiftingEquipment(null);

        // Create the LiftingWorkPermit, which fails.
        LiftingWorkPermitDTO liftingWorkPermitDTO = liftingWorkPermitMapper.toDto(liftingWorkPermit);

        restLiftingWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(liftingWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEquipmentInspectionValidIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        liftingWorkPermit.setEquipmentInspectionValid(null);

        // Create the LiftingWorkPermit, which fails.
        LiftingWorkPermitDTO liftingWorkPermitDTO = liftingWorkPermitMapper.toDto(liftingWorkPermit);

        restLiftingWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(liftingWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkOperatorQualifiedIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        liftingWorkPermit.setOperatorQualified(null);

        // Create the LiftingWorkPermit, which fails.
        LiftingWorkPermitDTO liftingWorkPermitDTO = liftingWorkPermitMapper.toDto(liftingWorkPermit);

        restLiftingWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(liftingWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkRiggingInspectedIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        liftingWorkPermit.setRiggingInspected(null);

        // Create the LiftingWorkPermit, which fails.
        LiftingWorkPermitDTO liftingWorkPermitDTO = liftingWorkPermitMapper.toDto(liftingWorkPermit);

        restLiftingWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(liftingWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkGroundBearingCheckedIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        liftingWorkPermit.setGroundBearingChecked(null);

        // Create the LiftingWorkPermit, which fails.
        LiftingWorkPermitDTO liftingWorkPermitDTO = liftingWorkPermitMapper.toDto(liftingWorkPermit);

        restLiftingWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(liftingWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkExclusionZoneEstablishedIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        liftingWorkPermit.setExclusionZoneEstablished(null);

        // Create the LiftingWorkPermit, which fails.
        LiftingWorkPermitDTO liftingWorkPermitDTO = liftingWorkPermitMapper.toDto(liftingWorkPermit);

        restLiftingWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(liftingWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkSignalPersonNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        liftingWorkPermit.setSignalPersonName(null);

        // Create the LiftingWorkPermit, which fails.
        LiftingWorkPermitDTO liftingWorkPermitDTO = liftingWorkPermitMapper.toDto(liftingWorkPermit);

        restLiftingWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(liftingWorkPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllLiftingWorkPermits() throws Exception {
        // Initialize the database
        insertedLiftingWorkPermit = liftingWorkPermitRepository.saveAndFlush(liftingWorkPermit);

        // Get all the liftingWorkPermitList
        restLiftingWorkPermitMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(liftingWorkPermit.getId().intValue())))
            .andExpect(jsonPath("$.[*].liftingPlanNumber").value(hasItem(DEFAULT_LIFTING_PLAN_NUMBER)))
            .andExpect(jsonPath("$.[*].loadDescription").value(hasItem(DEFAULT_LOAD_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].loadWeightTons").value(hasItem(sameNumber(DEFAULT_LOAD_WEIGHT_TONS))))
            .andExpect(jsonPath("$.[*].liftingEquipment").value(hasItem(DEFAULT_LIFTING_EQUIPMENT)))
            .andExpect(jsonPath("$.[*].equipmentInspectionValid").value(hasItem(DEFAULT_EQUIPMENT_INSPECTION_VALID)))
            .andExpect(jsonPath("$.[*].operatorQualified").value(hasItem(DEFAULT_OPERATOR_QUALIFIED)))
            .andExpect(jsonPath("$.[*].riggingInspected").value(hasItem(DEFAULT_RIGGING_INSPECTED)))
            .andExpect(jsonPath("$.[*].groundBearingChecked").value(hasItem(DEFAULT_GROUND_BEARING_CHECKED)))
            .andExpect(jsonPath("$.[*].exclusionZoneEstablished").value(hasItem(DEFAULT_EXCLUSION_ZONE_ESTABLISHED)))
            .andExpect(jsonPath("$.[*].signalPersonName").value(hasItem(DEFAULT_SIGNAL_PERSON_NAME)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllLiftingWorkPermitsWithEagerRelationshipsIsEnabled() throws Exception {
        when(liftingWorkPermitServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restLiftingWorkPermitMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(liftingWorkPermitServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllLiftingWorkPermitsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(liftingWorkPermitServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restLiftingWorkPermitMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(liftingWorkPermitRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getLiftingWorkPermit() throws Exception {
        // Initialize the database
        insertedLiftingWorkPermit = liftingWorkPermitRepository.saveAndFlush(liftingWorkPermit);

        // Get the liftingWorkPermit
        restLiftingWorkPermitMockMvc
            .perform(get(ENTITY_API_URL_ID, liftingWorkPermit.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(liftingWorkPermit.getId().intValue()))
            .andExpect(jsonPath("$.liftingPlanNumber").value(DEFAULT_LIFTING_PLAN_NUMBER))
            .andExpect(jsonPath("$.loadDescription").value(DEFAULT_LOAD_DESCRIPTION))
            .andExpect(jsonPath("$.loadWeightTons").value(sameNumber(DEFAULT_LOAD_WEIGHT_TONS)))
            .andExpect(jsonPath("$.liftingEquipment").value(DEFAULT_LIFTING_EQUIPMENT))
            .andExpect(jsonPath("$.equipmentInspectionValid").value(DEFAULT_EQUIPMENT_INSPECTION_VALID))
            .andExpect(jsonPath("$.operatorQualified").value(DEFAULT_OPERATOR_QUALIFIED))
            .andExpect(jsonPath("$.riggingInspected").value(DEFAULT_RIGGING_INSPECTED))
            .andExpect(jsonPath("$.groundBearingChecked").value(DEFAULT_GROUND_BEARING_CHECKED))
            .andExpect(jsonPath("$.exclusionZoneEstablished").value(DEFAULT_EXCLUSION_ZONE_ESTABLISHED))
            .andExpect(jsonPath("$.signalPersonName").value(DEFAULT_SIGNAL_PERSON_NAME))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getNonExistingLiftingWorkPermit() throws Exception {
        // Get the liftingWorkPermit
        restLiftingWorkPermitMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingLiftingWorkPermit() throws Exception {
        // Initialize the database
        insertedLiftingWorkPermit = liftingWorkPermitRepository.saveAndFlush(liftingWorkPermit);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the liftingWorkPermit
        LiftingWorkPermit updatedLiftingWorkPermit = liftingWorkPermitRepository.findById(liftingWorkPermit.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedLiftingWorkPermit are not directly saved in db
        em.detach(updatedLiftingWorkPermit);
        updatedLiftingWorkPermit
            .liftingPlanNumber(UPDATED_LIFTING_PLAN_NUMBER)
            .loadDescription(UPDATED_LOAD_DESCRIPTION)
            .loadWeightTons(UPDATED_LOAD_WEIGHT_TONS)
            .liftingEquipment(UPDATED_LIFTING_EQUIPMENT)
            .equipmentInspectionValid(UPDATED_EQUIPMENT_INSPECTION_VALID)
            .operatorQualified(UPDATED_OPERATOR_QUALIFIED)
            .riggingInspected(UPDATED_RIGGING_INSPECTED)
            .groundBearingChecked(UPDATED_GROUND_BEARING_CHECKED)
            .exclusionZoneEstablished(UPDATED_EXCLUSION_ZONE_ESTABLISHED)
            .signalPersonName(UPDATED_SIGNAL_PERSON_NAME)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        LiftingWorkPermitDTO liftingWorkPermitDTO = liftingWorkPermitMapper.toDto(updatedLiftingWorkPermit);

        restLiftingWorkPermitMockMvc
            .perform(
                put(ENTITY_API_URL_ID, liftingWorkPermitDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(liftingWorkPermitDTO))
            )
            .andExpect(status().isOk());

        // Validate the LiftingWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedLiftingWorkPermitToMatchAllProperties(updatedLiftingWorkPermit);
    }

    @Test
    @Transactional
    void putNonExistingLiftingWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        liftingWorkPermit.setId(longCount.incrementAndGet());

        // Create the LiftingWorkPermit
        LiftingWorkPermitDTO liftingWorkPermitDTO = liftingWorkPermitMapper.toDto(liftingWorkPermit);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restLiftingWorkPermitMockMvc
            .perform(
                put(ENTITY_API_URL_ID, liftingWorkPermitDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(liftingWorkPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LiftingWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchLiftingWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        liftingWorkPermit.setId(longCount.incrementAndGet());

        // Create the LiftingWorkPermit
        LiftingWorkPermitDTO liftingWorkPermitDTO = liftingWorkPermitMapper.toDto(liftingWorkPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLiftingWorkPermitMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(liftingWorkPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LiftingWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamLiftingWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        liftingWorkPermit.setId(longCount.incrementAndGet());

        // Create the LiftingWorkPermit
        LiftingWorkPermitDTO liftingWorkPermitDTO = liftingWorkPermitMapper.toDto(liftingWorkPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLiftingWorkPermitMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(liftingWorkPermitDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the LiftingWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateLiftingWorkPermitWithPatch() throws Exception {
        // Initialize the database
        insertedLiftingWorkPermit = liftingWorkPermitRepository.saveAndFlush(liftingWorkPermit);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the liftingWorkPermit using partial update
        LiftingWorkPermit partialUpdatedLiftingWorkPermit = new LiftingWorkPermit();
        partialUpdatedLiftingWorkPermit.setId(liftingWorkPermit.getId());

        partialUpdatedLiftingWorkPermit
            .loadDescription(UPDATED_LOAD_DESCRIPTION)
            .loadWeightTons(UPDATED_LOAD_WEIGHT_TONS)
            .liftingEquipment(UPDATED_LIFTING_EQUIPMENT)
            .riggingInspected(UPDATED_RIGGING_INSPECTED)
            .groundBearingChecked(UPDATED_GROUND_BEARING_CHECKED)
            .signalPersonName(UPDATED_SIGNAL_PERSON_NAME)
            .createdBy(UPDATED_CREATED_BY);

        restLiftingWorkPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedLiftingWorkPermit.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedLiftingWorkPermit))
            )
            .andExpect(status().isOk());

        // Validate the LiftingWorkPermit in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertLiftingWorkPermitUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedLiftingWorkPermit, liftingWorkPermit),
            getPersistedLiftingWorkPermit(liftingWorkPermit)
        );
    }

    @Test
    @Transactional
    void fullUpdateLiftingWorkPermitWithPatch() throws Exception {
        // Initialize the database
        insertedLiftingWorkPermit = liftingWorkPermitRepository.saveAndFlush(liftingWorkPermit);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the liftingWorkPermit using partial update
        LiftingWorkPermit partialUpdatedLiftingWorkPermit = new LiftingWorkPermit();
        partialUpdatedLiftingWorkPermit.setId(liftingWorkPermit.getId());

        partialUpdatedLiftingWorkPermit
            .liftingPlanNumber(UPDATED_LIFTING_PLAN_NUMBER)
            .loadDescription(UPDATED_LOAD_DESCRIPTION)
            .loadWeightTons(UPDATED_LOAD_WEIGHT_TONS)
            .liftingEquipment(UPDATED_LIFTING_EQUIPMENT)
            .equipmentInspectionValid(UPDATED_EQUIPMENT_INSPECTION_VALID)
            .operatorQualified(UPDATED_OPERATOR_QUALIFIED)
            .riggingInspected(UPDATED_RIGGING_INSPECTED)
            .groundBearingChecked(UPDATED_GROUND_BEARING_CHECKED)
            .exclusionZoneEstablished(UPDATED_EXCLUSION_ZONE_ESTABLISHED)
            .signalPersonName(UPDATED_SIGNAL_PERSON_NAME)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restLiftingWorkPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedLiftingWorkPermit.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedLiftingWorkPermit))
            )
            .andExpect(status().isOk());

        // Validate the LiftingWorkPermit in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertLiftingWorkPermitUpdatableFieldsEquals(
            partialUpdatedLiftingWorkPermit,
            getPersistedLiftingWorkPermit(partialUpdatedLiftingWorkPermit)
        );
    }

    @Test
    @Transactional
    void patchNonExistingLiftingWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        liftingWorkPermit.setId(longCount.incrementAndGet());

        // Create the LiftingWorkPermit
        LiftingWorkPermitDTO liftingWorkPermitDTO = liftingWorkPermitMapper.toDto(liftingWorkPermit);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restLiftingWorkPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, liftingWorkPermitDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(liftingWorkPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LiftingWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchLiftingWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        liftingWorkPermit.setId(longCount.incrementAndGet());

        // Create the LiftingWorkPermit
        LiftingWorkPermitDTO liftingWorkPermitDTO = liftingWorkPermitMapper.toDto(liftingWorkPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLiftingWorkPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(liftingWorkPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LiftingWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamLiftingWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        liftingWorkPermit.setId(longCount.incrementAndGet());

        // Create the LiftingWorkPermit
        LiftingWorkPermitDTO liftingWorkPermitDTO = liftingWorkPermitMapper.toDto(liftingWorkPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLiftingWorkPermitMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(liftingWorkPermitDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the LiftingWorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteLiftingWorkPermit() throws Exception {
        // Initialize the database
        insertedLiftingWorkPermit = liftingWorkPermitRepository.saveAndFlush(liftingWorkPermit);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the liftingWorkPermit
        restLiftingWorkPermitMockMvc
            .perform(delete(ENTITY_API_URL_ID, liftingWorkPermit.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return liftingWorkPermitRepository.count();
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

    protected LiftingWorkPermit getPersistedLiftingWorkPermit(LiftingWorkPermit liftingWorkPermit) {
        return liftingWorkPermitRepository.findById(liftingWorkPermit.getId()).orElseThrow();
    }

    protected void assertPersistedLiftingWorkPermitToMatchAllProperties(LiftingWorkPermit expectedLiftingWorkPermit) {
        assertLiftingWorkPermitAllPropertiesEquals(expectedLiftingWorkPermit, getPersistedLiftingWorkPermit(expectedLiftingWorkPermit));
    }

    protected void assertPersistedLiftingWorkPermitToMatchUpdatableProperties(LiftingWorkPermit expectedLiftingWorkPermit) {
        assertLiftingWorkPermitAllUpdatablePropertiesEquals(
            expectedLiftingWorkPermit,
            getPersistedLiftingWorkPermit(expectedLiftingWorkPermit)
        );
    }
}
