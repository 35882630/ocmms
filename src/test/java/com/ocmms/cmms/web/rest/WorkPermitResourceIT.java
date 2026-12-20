package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.WorkPermitAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.WorkPermit;
import com.ocmms.cmms.domain.enumeration.WorkPermitStatus;
import com.ocmms.cmms.domain.enumeration.WorkPermitType;
import com.ocmms.cmms.repository.WorkPermitRepository;
import com.ocmms.cmms.service.WorkPermitService;
import com.ocmms.cmms.service.dto.WorkPermitDTO;
import com.ocmms.cmms.service.mapper.WorkPermitMapper;
import jakarta.persistence.EntityManager;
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
 * Integration tests for the {@link WorkPermitResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class WorkPermitResourceIT {

    private static final String DEFAULT_PERMIT_NUMBER = "AAAAAAAAAA";
    private static final String UPDATED_PERMIT_NUMBER = "BBBBBBBBBB";

    private static final String DEFAULT_TITLE = "AAAAAAAAAA";
    private static final String UPDATED_TITLE = "BBBBBBBBBB";

    private static final String DEFAULT_WORK_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_WORK_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_WORKSITE = "AAAAAAAAAA";
    private static final String UPDATED_WORKSITE = "BBBBBBBBBB";

    private static final WorkPermitType DEFAULT_PERMIT_TYPE = WorkPermitType.HOT_WORK;
    private static final WorkPermitType UPDATED_PERMIT_TYPE = WorkPermitType.CONFINED_SPACE;

    private static final WorkPermitStatus DEFAULT_STATUS = WorkPermitStatus.DRAFT;
    private static final WorkPermitStatus UPDATED_STATUS = WorkPermitStatus.SUBMITTED;

    private static final ZonedDateTime DEFAULT_PLANNED_START = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_PLANNED_START = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );

    private static final ZonedDateTime DEFAULT_PLANNED_END = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_PLANNED_END = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_SUBMITTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_SUBMITTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_APPROVED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_APPROVED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_CLOSED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_CLOSED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);

    private static final Boolean DEFAULT_EMERGENCY = false;
    private static final Boolean UPDATED_EMERGENCY = true;

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/work-permits";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private WorkPermitRepository workPermitRepository;

    @Mock
    private WorkPermitRepository workPermitRepositoryMock;

    @Autowired
    private WorkPermitMapper workPermitMapper;

    @Mock
    private WorkPermitService workPermitServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restWorkPermitMockMvc;

    private WorkPermit workPermit;

    private WorkPermit insertedWorkPermit;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static WorkPermit createEntity(EntityManager em) {
        WorkPermit workPermit = new WorkPermit()
            .permitNumber(DEFAULT_PERMIT_NUMBER)
            .title(DEFAULT_TITLE)
            .workDescription(DEFAULT_WORK_DESCRIPTION)
            .worksite(DEFAULT_WORKSITE)
            .permitType(DEFAULT_PERMIT_TYPE)
            .status(DEFAULT_STATUS)
            .plannedStart(DEFAULT_PLANNED_START)
            .plannedEnd(DEFAULT_PLANNED_END)
            .submittedAt(DEFAULT_SUBMITTED_AT)
            .approvedAt(DEFAULT_APPROVED_AT)
            .closedAt(DEFAULT_CLOSED_AT)
            .emergency(DEFAULT_EMERGENCY)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
        // Add required entity
        OrganizationMember organizationMember;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            organizationMember = OrganizationMemberResourceIT.createEntity();
            em.persist(organizationMember);
            em.flush();
        } else {
            organizationMember = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        workPermit.setRequester(organizationMember);
        return workPermit;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static WorkPermit createUpdatedEntity(EntityManager em) {
        WorkPermit updatedWorkPermit = new WorkPermit()
            .permitNumber(UPDATED_PERMIT_NUMBER)
            .title(UPDATED_TITLE)
            .workDescription(UPDATED_WORK_DESCRIPTION)
            .worksite(UPDATED_WORKSITE)
            .permitType(UPDATED_PERMIT_TYPE)
            .status(UPDATED_STATUS)
            .plannedStart(UPDATED_PLANNED_START)
            .plannedEnd(UPDATED_PLANNED_END)
            .submittedAt(UPDATED_SUBMITTED_AT)
            .approvedAt(UPDATED_APPROVED_AT)
            .closedAt(UPDATED_CLOSED_AT)
            .emergency(UPDATED_EMERGENCY)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        // Add required entity
        OrganizationMember organizationMember;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            organizationMember = OrganizationMemberResourceIT.createUpdatedEntity();
            em.persist(organizationMember);
            em.flush();
        } else {
            organizationMember = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        updatedWorkPermit.setRequester(organizationMember);
        return updatedWorkPermit;
    }

    @BeforeEach
    void initTest() {
        workPermit = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedWorkPermit != null) {
            workPermitRepository.delete(insertedWorkPermit);
            insertedWorkPermit = null;
        }
    }

    @Test
    @Transactional
    void createWorkPermit() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the WorkPermit
        WorkPermitDTO workPermitDTO = workPermitMapper.toDto(workPermit);
        var returnedWorkPermitDTO = om.readValue(
            restWorkPermitMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            WorkPermitDTO.class
        );

        // Validate the WorkPermit in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedWorkPermit = workPermitMapper.toEntity(returnedWorkPermitDTO);
        assertWorkPermitUpdatableFieldsEquals(returnedWorkPermit, getPersistedWorkPermit(returnedWorkPermit));

        insertedWorkPermit = returnedWorkPermit;
    }

    @Test
    @Transactional
    void createWorkPermitWithExistingId() throws Exception {
        // Create the WorkPermit with an existing ID
        workPermit.setId(1L);
        WorkPermitDTO workPermitDTO = workPermitMapper.toDto(workPermit);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitDTO)))
            .andExpect(status().isBadRequest());

        // Validate the WorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkPermitNumberIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workPermit.setPermitNumber(null);

        // Create the WorkPermit, which fails.
        WorkPermitDTO workPermitDTO = workPermitMapper.toDto(workPermit);

        restWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTitleIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workPermit.setTitle(null);

        // Create the WorkPermit, which fails.
        WorkPermitDTO workPermitDTO = workPermitMapper.toDto(workPermit);

        restWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkWorkDescriptionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workPermit.setWorkDescription(null);

        // Create the WorkPermit, which fails.
        WorkPermitDTO workPermitDTO = workPermitMapper.toDto(workPermit);

        restWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkWorksiteIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workPermit.setWorksite(null);

        // Create the WorkPermit, which fails.
        WorkPermitDTO workPermitDTO = workPermitMapper.toDto(workPermit);

        restWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPermitTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workPermit.setPermitType(null);

        // Create the WorkPermit, which fails.
        WorkPermitDTO workPermitDTO = workPermitMapper.toDto(workPermit);

        restWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workPermit.setStatus(null);

        // Create the WorkPermit, which fails.
        WorkPermitDTO workPermitDTO = workPermitMapper.toDto(workPermit);

        restWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPlannedStartIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workPermit.setPlannedStart(null);

        // Create the WorkPermit, which fails.
        WorkPermitDTO workPermitDTO = workPermitMapper.toDto(workPermit);

        restWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPlannedEndIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workPermit.setPlannedEnd(null);

        // Create the WorkPermit, which fails.
        WorkPermitDTO workPermitDTO = workPermitMapper.toDto(workPermit);

        restWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEmergencyIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workPermit.setEmergency(null);

        // Create the WorkPermit, which fails.
        WorkPermitDTO workPermitDTO = workPermitMapper.toDto(workPermit);

        restWorkPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllWorkPermits() throws Exception {
        // Initialize the database
        insertedWorkPermit = workPermitRepository.saveAndFlush(workPermit);

        // Get all the workPermitList
        restWorkPermitMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(workPermit.getId().intValue())))
            .andExpect(jsonPath("$.[*].permitNumber").value(hasItem(DEFAULT_PERMIT_NUMBER)))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].workDescription").value(hasItem(DEFAULT_WORK_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].worksite").value(hasItem(DEFAULT_WORKSITE)))
            .andExpect(jsonPath("$.[*].permitType").value(hasItem(DEFAULT_PERMIT_TYPE.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].plannedStart").value(hasItem(sameInstant(DEFAULT_PLANNED_START))))
            .andExpect(jsonPath("$.[*].plannedEnd").value(hasItem(sameInstant(DEFAULT_PLANNED_END))))
            .andExpect(jsonPath("$.[*].submittedAt").value(hasItem(sameInstant(DEFAULT_SUBMITTED_AT))))
            .andExpect(jsonPath("$.[*].approvedAt").value(hasItem(sameInstant(DEFAULT_APPROVED_AT))))
            .andExpect(jsonPath("$.[*].closedAt").value(hasItem(sameInstant(DEFAULT_CLOSED_AT))))
            .andExpect(jsonPath("$.[*].emergency").value(hasItem(DEFAULT_EMERGENCY)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllWorkPermitsWithEagerRelationshipsIsEnabled() throws Exception {
        when(workPermitServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restWorkPermitMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(workPermitServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllWorkPermitsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(workPermitServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restWorkPermitMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(workPermitRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getWorkPermit() throws Exception {
        // Initialize the database
        insertedWorkPermit = workPermitRepository.saveAndFlush(workPermit);

        // Get the workPermit
        restWorkPermitMockMvc
            .perform(get(ENTITY_API_URL_ID, workPermit.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(workPermit.getId().intValue()))
            .andExpect(jsonPath("$.permitNumber").value(DEFAULT_PERMIT_NUMBER))
            .andExpect(jsonPath("$.title").value(DEFAULT_TITLE))
            .andExpect(jsonPath("$.workDescription").value(DEFAULT_WORK_DESCRIPTION))
            .andExpect(jsonPath("$.worksite").value(DEFAULT_WORKSITE))
            .andExpect(jsonPath("$.permitType").value(DEFAULT_PERMIT_TYPE.toString()))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.plannedStart").value(sameInstant(DEFAULT_PLANNED_START)))
            .andExpect(jsonPath("$.plannedEnd").value(sameInstant(DEFAULT_PLANNED_END)))
            .andExpect(jsonPath("$.submittedAt").value(sameInstant(DEFAULT_SUBMITTED_AT)))
            .andExpect(jsonPath("$.approvedAt").value(sameInstant(DEFAULT_APPROVED_AT)))
            .andExpect(jsonPath("$.closedAt").value(sameInstant(DEFAULT_CLOSED_AT)))
            .andExpect(jsonPath("$.emergency").value(DEFAULT_EMERGENCY))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getNonExistingWorkPermit() throws Exception {
        // Get the workPermit
        restWorkPermitMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingWorkPermit() throws Exception {
        // Initialize the database
        insertedWorkPermit = workPermitRepository.saveAndFlush(workPermit);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workPermit
        WorkPermit updatedWorkPermit = workPermitRepository.findById(workPermit.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedWorkPermit are not directly saved in db
        em.detach(updatedWorkPermit);
        updatedWorkPermit
            .permitNumber(UPDATED_PERMIT_NUMBER)
            .title(UPDATED_TITLE)
            .workDescription(UPDATED_WORK_DESCRIPTION)
            .worksite(UPDATED_WORKSITE)
            .permitType(UPDATED_PERMIT_TYPE)
            .status(UPDATED_STATUS)
            .plannedStart(UPDATED_PLANNED_START)
            .plannedEnd(UPDATED_PLANNED_END)
            .submittedAt(UPDATED_SUBMITTED_AT)
            .approvedAt(UPDATED_APPROVED_AT)
            .closedAt(UPDATED_CLOSED_AT)
            .emergency(UPDATED_EMERGENCY)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        WorkPermitDTO workPermitDTO = workPermitMapper.toDto(updatedWorkPermit);

        restWorkPermitMockMvc
            .perform(
                put(ENTITY_API_URL_ID, workPermitDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workPermitDTO))
            )
            .andExpect(status().isOk());

        // Validate the WorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedWorkPermitToMatchAllProperties(updatedWorkPermit);
    }

    @Test
    @Transactional
    void putNonExistingWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workPermit.setId(longCount.incrementAndGet());

        // Create the WorkPermit
        WorkPermitDTO workPermitDTO = workPermitMapper.toDto(workPermit);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restWorkPermitMockMvc
            .perform(
                put(ENTITY_API_URL_ID, workPermitDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workPermit.setId(longCount.incrementAndGet());

        // Create the WorkPermit
        WorkPermitDTO workPermitDTO = workPermitMapper.toDto(workPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkPermitMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workPermit.setId(longCount.incrementAndGet());

        // Create the WorkPermit
        WorkPermitDTO workPermitDTO = workPermitMapper.toDto(workPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkPermitMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the WorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateWorkPermitWithPatch() throws Exception {
        // Initialize the database
        insertedWorkPermit = workPermitRepository.saveAndFlush(workPermit);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workPermit using partial update
        WorkPermit partialUpdatedWorkPermit = new WorkPermit();
        partialUpdatedWorkPermit.setId(workPermit.getId());

        partialUpdatedWorkPermit
            .title(UPDATED_TITLE)
            .plannedStart(UPDATED_PLANNED_START)
            .plannedEnd(UPDATED_PLANNED_END)
            .submittedAt(UPDATED_SUBMITTED_AT)
            .approvedAt(UPDATED_APPROVED_AT)
            .closedAt(UPDATED_CLOSED_AT)
            .emergency(UPDATED_EMERGENCY)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restWorkPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedWorkPermit.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedWorkPermit))
            )
            .andExpect(status().isOk());

        // Validate the WorkPermit in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertWorkPermitUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedWorkPermit, workPermit),
            getPersistedWorkPermit(workPermit)
        );
    }

    @Test
    @Transactional
    void fullUpdateWorkPermitWithPatch() throws Exception {
        // Initialize the database
        insertedWorkPermit = workPermitRepository.saveAndFlush(workPermit);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workPermit using partial update
        WorkPermit partialUpdatedWorkPermit = new WorkPermit();
        partialUpdatedWorkPermit.setId(workPermit.getId());

        partialUpdatedWorkPermit
            .permitNumber(UPDATED_PERMIT_NUMBER)
            .title(UPDATED_TITLE)
            .workDescription(UPDATED_WORK_DESCRIPTION)
            .worksite(UPDATED_WORKSITE)
            .permitType(UPDATED_PERMIT_TYPE)
            .status(UPDATED_STATUS)
            .plannedStart(UPDATED_PLANNED_START)
            .plannedEnd(UPDATED_PLANNED_END)
            .submittedAt(UPDATED_SUBMITTED_AT)
            .approvedAt(UPDATED_APPROVED_AT)
            .closedAt(UPDATED_CLOSED_AT)
            .emergency(UPDATED_EMERGENCY)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restWorkPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedWorkPermit.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedWorkPermit))
            )
            .andExpect(status().isOk());

        // Validate the WorkPermit in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertWorkPermitUpdatableFieldsEquals(partialUpdatedWorkPermit, getPersistedWorkPermit(partialUpdatedWorkPermit));
    }

    @Test
    @Transactional
    void patchNonExistingWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workPermit.setId(longCount.incrementAndGet());

        // Create the WorkPermit
        WorkPermitDTO workPermitDTO = workPermitMapper.toDto(workPermit);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restWorkPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, workPermitDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(workPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workPermit.setId(longCount.incrementAndGet());

        // Create the WorkPermit
        WorkPermitDTO workPermitDTO = workPermitMapper.toDto(workPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(workPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamWorkPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workPermit.setId(longCount.incrementAndGet());

        // Create the WorkPermit
        WorkPermitDTO workPermitDTO = workPermitMapper.toDto(workPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkPermitMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(workPermitDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the WorkPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteWorkPermit() throws Exception {
        // Initialize the database
        insertedWorkPermit = workPermitRepository.saveAndFlush(workPermit);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the workPermit
        restWorkPermitMockMvc
            .perform(delete(ENTITY_API_URL_ID, workPermit.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return workPermitRepository.count();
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

    protected WorkPermit getPersistedWorkPermit(WorkPermit workPermit) {
        return workPermitRepository.findById(workPermit.getId()).orElseThrow();
    }

    protected void assertPersistedWorkPermitToMatchAllProperties(WorkPermit expectedWorkPermit) {
        assertWorkPermitAllPropertiesEquals(expectedWorkPermit, getPersistedWorkPermit(expectedWorkPermit));
    }

    protected void assertPersistedWorkPermitToMatchUpdatableProperties(WorkPermit expectedWorkPermit) {
        assertWorkPermitAllUpdatablePropertiesEquals(expectedWorkPermit, getPersistedWorkPermit(expectedWorkPermit));
    }
}
