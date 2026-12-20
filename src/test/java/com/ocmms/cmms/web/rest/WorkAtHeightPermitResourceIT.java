package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.WorkAtHeightPermitAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.WorkAtHeightPermit;
import com.ocmms.cmms.domain.WorkPermit;
import com.ocmms.cmms.repository.WorkAtHeightPermitRepository;
import com.ocmms.cmms.service.WorkAtHeightPermitService;
import com.ocmms.cmms.service.dto.WorkAtHeightPermitDTO;
import com.ocmms.cmms.service.mapper.WorkAtHeightPermitMapper;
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
 * Integration tests for the {@link WorkAtHeightPermitResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class WorkAtHeightPermitResourceIT {

    private static final BigDecimal DEFAULT_WORK_HEIGHT_METERS = new BigDecimal(1);
    private static final BigDecimal UPDATED_WORK_HEIGHT_METERS = new BigDecimal(2);

    private static final Boolean DEFAULT_FALL_PROTECTION_REQUIRED = false;
    private static final Boolean UPDATED_FALL_PROTECTION_REQUIRED = true;

    private static final Boolean DEFAULT_FALL_PROTECTION_INSPECTED = false;
    private static final Boolean UPDATED_FALL_PROTECTION_INSPECTED = true;

    private static final Boolean DEFAULT_SCAFFOLD_USED = false;
    private static final Boolean UPDATED_SCAFFOLD_USED = true;

    private static final Boolean DEFAULT_SCAFFOLD_INSPECTION_VALID = false;
    private static final Boolean UPDATED_SCAFFOLD_INSPECTION_VALID = true;

    private static final String DEFAULT_RESCUE_PLAN = "AAAAAAAAAA";
    private static final String UPDATED_RESCUE_PLAN = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/work-at-height-permits";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private WorkAtHeightPermitRepository workAtHeightPermitRepository;

    @Mock
    private WorkAtHeightPermitRepository workAtHeightPermitRepositoryMock;

    @Autowired
    private WorkAtHeightPermitMapper workAtHeightPermitMapper;

    @Mock
    private WorkAtHeightPermitService workAtHeightPermitServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restWorkAtHeightPermitMockMvc;

    private WorkAtHeightPermit workAtHeightPermit;

    private WorkAtHeightPermit insertedWorkAtHeightPermit;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static WorkAtHeightPermit createEntity(EntityManager em) {
        WorkAtHeightPermit workAtHeightPermit = new WorkAtHeightPermit()
            .workHeightMeters(DEFAULT_WORK_HEIGHT_METERS)
            .fallProtectionRequired(DEFAULT_FALL_PROTECTION_REQUIRED)
            .fallProtectionInspected(DEFAULT_FALL_PROTECTION_INSPECTED)
            .scaffoldUsed(DEFAULT_SCAFFOLD_USED)
            .scaffoldInspectionValid(DEFAULT_SCAFFOLD_INSPECTION_VALID)
            .rescuePlan(DEFAULT_RESCUE_PLAN)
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
        workAtHeightPermit.setWorkPermit(workPermit);
        return workAtHeightPermit;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static WorkAtHeightPermit createUpdatedEntity(EntityManager em) {
        WorkAtHeightPermit updatedWorkAtHeightPermit = new WorkAtHeightPermit()
            .workHeightMeters(UPDATED_WORK_HEIGHT_METERS)
            .fallProtectionRequired(UPDATED_FALL_PROTECTION_REQUIRED)
            .fallProtectionInspected(UPDATED_FALL_PROTECTION_INSPECTED)
            .scaffoldUsed(UPDATED_SCAFFOLD_USED)
            .scaffoldInspectionValid(UPDATED_SCAFFOLD_INSPECTION_VALID)
            .rescuePlan(UPDATED_RESCUE_PLAN)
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
        updatedWorkAtHeightPermit.setWorkPermit(workPermit);
        return updatedWorkAtHeightPermit;
    }

    @BeforeEach
    void initTest() {
        workAtHeightPermit = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedWorkAtHeightPermit != null) {
            workAtHeightPermitRepository.delete(insertedWorkAtHeightPermit);
            insertedWorkAtHeightPermit = null;
        }
    }

    @Test
    @Transactional
    void createWorkAtHeightPermit() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the WorkAtHeightPermit
        WorkAtHeightPermitDTO workAtHeightPermitDTO = workAtHeightPermitMapper.toDto(workAtHeightPermit);
        var returnedWorkAtHeightPermitDTO = om.readValue(
            restWorkAtHeightPermitMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workAtHeightPermitDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            WorkAtHeightPermitDTO.class
        );

        // Validate the WorkAtHeightPermit in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedWorkAtHeightPermit = workAtHeightPermitMapper.toEntity(returnedWorkAtHeightPermitDTO);
        assertWorkAtHeightPermitUpdatableFieldsEquals(
            returnedWorkAtHeightPermit,
            getPersistedWorkAtHeightPermit(returnedWorkAtHeightPermit)
        );

        insertedWorkAtHeightPermit = returnedWorkAtHeightPermit;
    }

    @Test
    @Transactional
    void createWorkAtHeightPermitWithExistingId() throws Exception {
        // Create the WorkAtHeightPermit with an existing ID
        workAtHeightPermit.setId(1L);
        WorkAtHeightPermitDTO workAtHeightPermitDTO = workAtHeightPermitMapper.toDto(workAtHeightPermit);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restWorkAtHeightPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workAtHeightPermitDTO)))
            .andExpect(status().isBadRequest());

        // Validate the WorkAtHeightPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkWorkHeightMetersIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workAtHeightPermit.setWorkHeightMeters(null);

        // Create the WorkAtHeightPermit, which fails.
        WorkAtHeightPermitDTO workAtHeightPermitDTO = workAtHeightPermitMapper.toDto(workAtHeightPermit);

        restWorkAtHeightPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workAtHeightPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFallProtectionRequiredIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workAtHeightPermit.setFallProtectionRequired(null);

        // Create the WorkAtHeightPermit, which fails.
        WorkAtHeightPermitDTO workAtHeightPermitDTO = workAtHeightPermitMapper.toDto(workAtHeightPermit);

        restWorkAtHeightPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workAtHeightPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFallProtectionInspectedIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workAtHeightPermit.setFallProtectionInspected(null);

        // Create the WorkAtHeightPermit, which fails.
        WorkAtHeightPermitDTO workAtHeightPermitDTO = workAtHeightPermitMapper.toDto(workAtHeightPermit);

        restWorkAtHeightPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workAtHeightPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkScaffoldUsedIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workAtHeightPermit.setScaffoldUsed(null);

        // Create the WorkAtHeightPermit, which fails.
        WorkAtHeightPermitDTO workAtHeightPermitDTO = workAtHeightPermitMapper.toDto(workAtHeightPermit);

        restWorkAtHeightPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workAtHeightPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkScaffoldInspectionValidIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workAtHeightPermit.setScaffoldInspectionValid(null);

        // Create the WorkAtHeightPermit, which fails.
        WorkAtHeightPermitDTO workAtHeightPermitDTO = workAtHeightPermitMapper.toDto(workAtHeightPermit);

        restWorkAtHeightPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workAtHeightPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkRescuePlanIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workAtHeightPermit.setRescuePlan(null);

        // Create the WorkAtHeightPermit, which fails.
        WorkAtHeightPermitDTO workAtHeightPermitDTO = workAtHeightPermitMapper.toDto(workAtHeightPermit);

        restWorkAtHeightPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workAtHeightPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllWorkAtHeightPermits() throws Exception {
        // Initialize the database
        insertedWorkAtHeightPermit = workAtHeightPermitRepository.saveAndFlush(workAtHeightPermit);

        // Get all the workAtHeightPermitList
        restWorkAtHeightPermitMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(workAtHeightPermit.getId().intValue())))
            .andExpect(jsonPath("$.[*].workHeightMeters").value(hasItem(sameNumber(DEFAULT_WORK_HEIGHT_METERS))))
            .andExpect(jsonPath("$.[*].fallProtectionRequired").value(hasItem(DEFAULT_FALL_PROTECTION_REQUIRED)))
            .andExpect(jsonPath("$.[*].fallProtectionInspected").value(hasItem(DEFAULT_FALL_PROTECTION_INSPECTED)))
            .andExpect(jsonPath("$.[*].scaffoldUsed").value(hasItem(DEFAULT_SCAFFOLD_USED)))
            .andExpect(jsonPath("$.[*].scaffoldInspectionValid").value(hasItem(DEFAULT_SCAFFOLD_INSPECTION_VALID)))
            .andExpect(jsonPath("$.[*].rescuePlan").value(hasItem(DEFAULT_RESCUE_PLAN)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllWorkAtHeightPermitsWithEagerRelationshipsIsEnabled() throws Exception {
        when(workAtHeightPermitServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restWorkAtHeightPermitMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(workAtHeightPermitServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllWorkAtHeightPermitsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(workAtHeightPermitServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restWorkAtHeightPermitMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(workAtHeightPermitRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getWorkAtHeightPermit() throws Exception {
        // Initialize the database
        insertedWorkAtHeightPermit = workAtHeightPermitRepository.saveAndFlush(workAtHeightPermit);

        // Get the workAtHeightPermit
        restWorkAtHeightPermitMockMvc
            .perform(get(ENTITY_API_URL_ID, workAtHeightPermit.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(workAtHeightPermit.getId().intValue()))
            .andExpect(jsonPath("$.workHeightMeters").value(sameNumber(DEFAULT_WORK_HEIGHT_METERS)))
            .andExpect(jsonPath("$.fallProtectionRequired").value(DEFAULT_FALL_PROTECTION_REQUIRED))
            .andExpect(jsonPath("$.fallProtectionInspected").value(DEFAULT_FALL_PROTECTION_INSPECTED))
            .andExpect(jsonPath("$.scaffoldUsed").value(DEFAULT_SCAFFOLD_USED))
            .andExpect(jsonPath("$.scaffoldInspectionValid").value(DEFAULT_SCAFFOLD_INSPECTION_VALID))
            .andExpect(jsonPath("$.rescuePlan").value(DEFAULT_RESCUE_PLAN))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getNonExistingWorkAtHeightPermit() throws Exception {
        // Get the workAtHeightPermit
        restWorkAtHeightPermitMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingWorkAtHeightPermit() throws Exception {
        // Initialize the database
        insertedWorkAtHeightPermit = workAtHeightPermitRepository.saveAndFlush(workAtHeightPermit);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workAtHeightPermit
        WorkAtHeightPermit updatedWorkAtHeightPermit = workAtHeightPermitRepository.findById(workAtHeightPermit.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedWorkAtHeightPermit are not directly saved in db
        em.detach(updatedWorkAtHeightPermit);
        updatedWorkAtHeightPermit
            .workHeightMeters(UPDATED_WORK_HEIGHT_METERS)
            .fallProtectionRequired(UPDATED_FALL_PROTECTION_REQUIRED)
            .fallProtectionInspected(UPDATED_FALL_PROTECTION_INSPECTED)
            .scaffoldUsed(UPDATED_SCAFFOLD_USED)
            .scaffoldInspectionValid(UPDATED_SCAFFOLD_INSPECTION_VALID)
            .rescuePlan(UPDATED_RESCUE_PLAN)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        WorkAtHeightPermitDTO workAtHeightPermitDTO = workAtHeightPermitMapper.toDto(updatedWorkAtHeightPermit);

        restWorkAtHeightPermitMockMvc
            .perform(
                put(ENTITY_API_URL_ID, workAtHeightPermitDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workAtHeightPermitDTO))
            )
            .andExpect(status().isOk());

        // Validate the WorkAtHeightPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedWorkAtHeightPermitToMatchAllProperties(updatedWorkAtHeightPermit);
    }

    @Test
    @Transactional
    void putNonExistingWorkAtHeightPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workAtHeightPermit.setId(longCount.incrementAndGet());

        // Create the WorkAtHeightPermit
        WorkAtHeightPermitDTO workAtHeightPermitDTO = workAtHeightPermitMapper.toDto(workAtHeightPermit);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restWorkAtHeightPermitMockMvc
            .perform(
                put(ENTITY_API_URL_ID, workAtHeightPermitDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workAtHeightPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkAtHeightPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchWorkAtHeightPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workAtHeightPermit.setId(longCount.incrementAndGet());

        // Create the WorkAtHeightPermit
        WorkAtHeightPermitDTO workAtHeightPermitDTO = workAtHeightPermitMapper.toDto(workAtHeightPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkAtHeightPermitMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workAtHeightPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkAtHeightPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamWorkAtHeightPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workAtHeightPermit.setId(longCount.incrementAndGet());

        // Create the WorkAtHeightPermit
        WorkAtHeightPermitDTO workAtHeightPermitDTO = workAtHeightPermitMapper.toDto(workAtHeightPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkAtHeightPermitMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workAtHeightPermitDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the WorkAtHeightPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateWorkAtHeightPermitWithPatch() throws Exception {
        // Initialize the database
        insertedWorkAtHeightPermit = workAtHeightPermitRepository.saveAndFlush(workAtHeightPermit);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workAtHeightPermit using partial update
        WorkAtHeightPermit partialUpdatedWorkAtHeightPermit = new WorkAtHeightPermit();
        partialUpdatedWorkAtHeightPermit.setId(workAtHeightPermit.getId());

        partialUpdatedWorkAtHeightPermit
            .scaffoldUsed(UPDATED_SCAFFOLD_USED)
            .rescuePlan(UPDATED_RESCUE_PLAN)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restWorkAtHeightPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedWorkAtHeightPermit.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedWorkAtHeightPermit))
            )
            .andExpect(status().isOk());

        // Validate the WorkAtHeightPermit in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertWorkAtHeightPermitUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedWorkAtHeightPermit, workAtHeightPermit),
            getPersistedWorkAtHeightPermit(workAtHeightPermit)
        );
    }

    @Test
    @Transactional
    void fullUpdateWorkAtHeightPermitWithPatch() throws Exception {
        // Initialize the database
        insertedWorkAtHeightPermit = workAtHeightPermitRepository.saveAndFlush(workAtHeightPermit);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workAtHeightPermit using partial update
        WorkAtHeightPermit partialUpdatedWorkAtHeightPermit = new WorkAtHeightPermit();
        partialUpdatedWorkAtHeightPermit.setId(workAtHeightPermit.getId());

        partialUpdatedWorkAtHeightPermit
            .workHeightMeters(UPDATED_WORK_HEIGHT_METERS)
            .fallProtectionRequired(UPDATED_FALL_PROTECTION_REQUIRED)
            .fallProtectionInspected(UPDATED_FALL_PROTECTION_INSPECTED)
            .scaffoldUsed(UPDATED_SCAFFOLD_USED)
            .scaffoldInspectionValid(UPDATED_SCAFFOLD_INSPECTION_VALID)
            .rescuePlan(UPDATED_RESCUE_PLAN)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restWorkAtHeightPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedWorkAtHeightPermit.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedWorkAtHeightPermit))
            )
            .andExpect(status().isOk());

        // Validate the WorkAtHeightPermit in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertWorkAtHeightPermitUpdatableFieldsEquals(
            partialUpdatedWorkAtHeightPermit,
            getPersistedWorkAtHeightPermit(partialUpdatedWorkAtHeightPermit)
        );
    }

    @Test
    @Transactional
    void patchNonExistingWorkAtHeightPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workAtHeightPermit.setId(longCount.incrementAndGet());

        // Create the WorkAtHeightPermit
        WorkAtHeightPermitDTO workAtHeightPermitDTO = workAtHeightPermitMapper.toDto(workAtHeightPermit);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restWorkAtHeightPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, workAtHeightPermitDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(workAtHeightPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkAtHeightPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchWorkAtHeightPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workAtHeightPermit.setId(longCount.incrementAndGet());

        // Create the WorkAtHeightPermit
        WorkAtHeightPermitDTO workAtHeightPermitDTO = workAtHeightPermitMapper.toDto(workAtHeightPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkAtHeightPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(workAtHeightPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkAtHeightPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamWorkAtHeightPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workAtHeightPermit.setId(longCount.incrementAndGet());

        // Create the WorkAtHeightPermit
        WorkAtHeightPermitDTO workAtHeightPermitDTO = workAtHeightPermitMapper.toDto(workAtHeightPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkAtHeightPermitMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(workAtHeightPermitDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the WorkAtHeightPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteWorkAtHeightPermit() throws Exception {
        // Initialize the database
        insertedWorkAtHeightPermit = workAtHeightPermitRepository.saveAndFlush(workAtHeightPermit);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the workAtHeightPermit
        restWorkAtHeightPermitMockMvc
            .perform(delete(ENTITY_API_URL_ID, workAtHeightPermit.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return workAtHeightPermitRepository.count();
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

    protected WorkAtHeightPermit getPersistedWorkAtHeightPermit(WorkAtHeightPermit workAtHeightPermit) {
        return workAtHeightPermitRepository.findById(workAtHeightPermit.getId()).orElseThrow();
    }

    protected void assertPersistedWorkAtHeightPermitToMatchAllProperties(WorkAtHeightPermit expectedWorkAtHeightPermit) {
        assertWorkAtHeightPermitAllPropertiesEquals(expectedWorkAtHeightPermit, getPersistedWorkAtHeightPermit(expectedWorkAtHeightPermit));
    }

    protected void assertPersistedWorkAtHeightPermitToMatchUpdatableProperties(WorkAtHeightPermit expectedWorkAtHeightPermit) {
        assertWorkAtHeightPermitAllUpdatablePropertiesEquals(
            expectedWorkAtHeightPermit,
            getPersistedWorkAtHeightPermit(expectedWorkAtHeightPermit)
        );
    }
}
