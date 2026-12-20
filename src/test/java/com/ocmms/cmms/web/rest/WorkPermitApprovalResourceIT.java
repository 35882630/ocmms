package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.WorkPermitApprovalAsserts.*;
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
import com.ocmms.cmms.domain.WorkPermitApproval;
import com.ocmms.cmms.domain.enumeration.PermitApprovalStage;
import com.ocmms.cmms.domain.enumeration.PermitApprovalStatus;
import com.ocmms.cmms.repository.WorkPermitApprovalRepository;
import com.ocmms.cmms.service.WorkPermitApprovalService;
import com.ocmms.cmms.service.dto.WorkPermitApprovalDTO;
import com.ocmms.cmms.service.mapper.WorkPermitApprovalMapper;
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
 * Integration tests for the {@link WorkPermitApprovalResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class WorkPermitApprovalResourceIT {

    private static final Integer DEFAULT_STEP_NUMBER = 1;
    private static final Integer UPDATED_STEP_NUMBER = 2;

    private static final PermitApprovalStage DEFAULT_STAGE = PermitApprovalStage.SUPERVISOR;
    private static final PermitApprovalStage UPDATED_STAGE = PermitApprovalStage.SAFETY;

    private static final PermitApprovalStatus DEFAULT_STATUS = PermitApprovalStatus.PENDING;
    private static final PermitApprovalStatus UPDATED_STATUS = PermitApprovalStatus.APPROVED;

    private static final String DEFAULT_COMMENT = "AAAAAAAAAA";
    private static final String UPDATED_COMMENT = "BBBBBBBBBB";

    private static final ZonedDateTime DEFAULT_ASSIGNED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_ASSIGNED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_DECIDED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_DECIDED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/work-permit-approvals";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private WorkPermitApprovalRepository workPermitApprovalRepository;

    @Mock
    private WorkPermitApprovalRepository workPermitApprovalRepositoryMock;

    @Autowired
    private WorkPermitApprovalMapper workPermitApprovalMapper;

    @Mock
    private WorkPermitApprovalService workPermitApprovalServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restWorkPermitApprovalMockMvc;

    private WorkPermitApproval workPermitApproval;

    private WorkPermitApproval insertedWorkPermitApproval;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static WorkPermitApproval createEntity(EntityManager em) {
        WorkPermitApproval workPermitApproval = new WorkPermitApproval()
            .stepNumber(DEFAULT_STEP_NUMBER)
            .stage(DEFAULT_STAGE)
            .status(DEFAULT_STATUS)
            .comment(DEFAULT_COMMENT)
            .assignedAt(DEFAULT_ASSIGNED_AT)
            .decidedAt(DEFAULT_DECIDED_AT)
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
        workPermitApproval.setWorkPermit(workPermit);
        // Add required entity
        OrganizationMember organizationMember;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            organizationMember = OrganizationMemberResourceIT.createEntity();
            em.persist(organizationMember);
            em.flush();
        } else {
            organizationMember = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        workPermitApproval.setReviewer(organizationMember);
        return workPermitApproval;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static WorkPermitApproval createUpdatedEntity(EntityManager em) {
        WorkPermitApproval updatedWorkPermitApproval = new WorkPermitApproval()
            .stepNumber(UPDATED_STEP_NUMBER)
            .stage(UPDATED_STAGE)
            .status(UPDATED_STATUS)
            .comment(UPDATED_COMMENT)
            .assignedAt(UPDATED_ASSIGNED_AT)
            .decidedAt(UPDATED_DECIDED_AT)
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
        updatedWorkPermitApproval.setWorkPermit(workPermit);
        // Add required entity
        OrganizationMember organizationMember;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            organizationMember = OrganizationMemberResourceIT.createUpdatedEntity();
            em.persist(organizationMember);
            em.flush();
        } else {
            organizationMember = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        updatedWorkPermitApproval.setReviewer(organizationMember);
        return updatedWorkPermitApproval;
    }

    @BeforeEach
    void initTest() {
        workPermitApproval = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedWorkPermitApproval != null) {
            workPermitApprovalRepository.delete(insertedWorkPermitApproval);
            insertedWorkPermitApproval = null;
        }
    }

    @Test
    @Transactional
    void createWorkPermitApproval() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the WorkPermitApproval
        WorkPermitApprovalDTO workPermitApprovalDTO = workPermitApprovalMapper.toDto(workPermitApproval);
        var returnedWorkPermitApprovalDTO = om.readValue(
            restWorkPermitApprovalMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitApprovalDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            WorkPermitApprovalDTO.class
        );

        // Validate the WorkPermitApproval in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedWorkPermitApproval = workPermitApprovalMapper.toEntity(returnedWorkPermitApprovalDTO);
        assertWorkPermitApprovalUpdatableFieldsEquals(
            returnedWorkPermitApproval,
            getPersistedWorkPermitApproval(returnedWorkPermitApproval)
        );

        insertedWorkPermitApproval = returnedWorkPermitApproval;
    }

    @Test
    @Transactional
    void createWorkPermitApprovalWithExistingId() throws Exception {
        // Create the WorkPermitApproval with an existing ID
        workPermitApproval.setId(1L);
        WorkPermitApprovalDTO workPermitApprovalDTO = workPermitApprovalMapper.toDto(workPermitApproval);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restWorkPermitApprovalMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitApprovalDTO)))
            .andExpect(status().isBadRequest());

        // Validate the WorkPermitApproval in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkStepNumberIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workPermitApproval.setStepNumber(null);

        // Create the WorkPermitApproval, which fails.
        WorkPermitApprovalDTO workPermitApprovalDTO = workPermitApprovalMapper.toDto(workPermitApproval);

        restWorkPermitApprovalMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitApprovalDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStageIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workPermitApproval.setStage(null);

        // Create the WorkPermitApproval, which fails.
        WorkPermitApprovalDTO workPermitApprovalDTO = workPermitApprovalMapper.toDto(workPermitApproval);

        restWorkPermitApprovalMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitApprovalDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workPermitApproval.setStatus(null);

        // Create the WorkPermitApproval, which fails.
        WorkPermitApprovalDTO workPermitApprovalDTO = workPermitApprovalMapper.toDto(workPermitApproval);

        restWorkPermitApprovalMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitApprovalDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkAssignedAtIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workPermitApproval.setAssignedAt(null);

        // Create the WorkPermitApproval, which fails.
        WorkPermitApprovalDTO workPermitApprovalDTO = workPermitApprovalMapper.toDto(workPermitApproval);

        restWorkPermitApprovalMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitApprovalDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllWorkPermitApprovals() throws Exception {
        // Initialize the database
        insertedWorkPermitApproval = workPermitApprovalRepository.saveAndFlush(workPermitApproval);

        // Get all the workPermitApprovalList
        restWorkPermitApprovalMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(workPermitApproval.getId().intValue())))
            .andExpect(jsonPath("$.[*].stepNumber").value(hasItem(DEFAULT_STEP_NUMBER)))
            .andExpect(jsonPath("$.[*].stage").value(hasItem(DEFAULT_STAGE.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].comment").value(hasItem(DEFAULT_COMMENT)))
            .andExpect(jsonPath("$.[*].assignedAt").value(hasItem(sameInstant(DEFAULT_ASSIGNED_AT))))
            .andExpect(jsonPath("$.[*].decidedAt").value(hasItem(sameInstant(DEFAULT_DECIDED_AT))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllWorkPermitApprovalsWithEagerRelationshipsIsEnabled() throws Exception {
        when(workPermitApprovalServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restWorkPermitApprovalMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(workPermitApprovalServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllWorkPermitApprovalsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(workPermitApprovalServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restWorkPermitApprovalMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(workPermitApprovalRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getWorkPermitApproval() throws Exception {
        // Initialize the database
        insertedWorkPermitApproval = workPermitApprovalRepository.saveAndFlush(workPermitApproval);

        // Get the workPermitApproval
        restWorkPermitApprovalMockMvc
            .perform(get(ENTITY_API_URL_ID, workPermitApproval.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(workPermitApproval.getId().intValue()))
            .andExpect(jsonPath("$.stepNumber").value(DEFAULT_STEP_NUMBER))
            .andExpect(jsonPath("$.stage").value(DEFAULT_STAGE.toString()))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.comment").value(DEFAULT_COMMENT))
            .andExpect(jsonPath("$.assignedAt").value(sameInstant(DEFAULT_ASSIGNED_AT)))
            .andExpect(jsonPath("$.decidedAt").value(sameInstant(DEFAULT_DECIDED_AT)))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getNonExistingWorkPermitApproval() throws Exception {
        // Get the workPermitApproval
        restWorkPermitApprovalMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingWorkPermitApproval() throws Exception {
        // Initialize the database
        insertedWorkPermitApproval = workPermitApprovalRepository.saveAndFlush(workPermitApproval);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workPermitApproval
        WorkPermitApproval updatedWorkPermitApproval = workPermitApprovalRepository.findById(workPermitApproval.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedWorkPermitApproval are not directly saved in db
        em.detach(updatedWorkPermitApproval);
        updatedWorkPermitApproval
            .stepNumber(UPDATED_STEP_NUMBER)
            .stage(UPDATED_STAGE)
            .status(UPDATED_STATUS)
            .comment(UPDATED_COMMENT)
            .assignedAt(UPDATED_ASSIGNED_AT)
            .decidedAt(UPDATED_DECIDED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        WorkPermitApprovalDTO workPermitApprovalDTO = workPermitApprovalMapper.toDto(updatedWorkPermitApproval);

        restWorkPermitApprovalMockMvc
            .perform(
                put(ENTITY_API_URL_ID, workPermitApprovalDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workPermitApprovalDTO))
            )
            .andExpect(status().isOk());

        // Validate the WorkPermitApproval in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedWorkPermitApprovalToMatchAllProperties(updatedWorkPermitApproval);
    }

    @Test
    @Transactional
    void putNonExistingWorkPermitApproval() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workPermitApproval.setId(longCount.incrementAndGet());

        // Create the WorkPermitApproval
        WorkPermitApprovalDTO workPermitApprovalDTO = workPermitApprovalMapper.toDto(workPermitApproval);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restWorkPermitApprovalMockMvc
            .perform(
                put(ENTITY_API_URL_ID, workPermitApprovalDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workPermitApprovalDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkPermitApproval in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchWorkPermitApproval() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workPermitApproval.setId(longCount.incrementAndGet());

        // Create the WorkPermitApproval
        WorkPermitApprovalDTO workPermitApprovalDTO = workPermitApprovalMapper.toDto(workPermitApproval);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkPermitApprovalMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workPermitApprovalDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkPermitApproval in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamWorkPermitApproval() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workPermitApproval.setId(longCount.incrementAndGet());

        // Create the WorkPermitApproval
        WorkPermitApprovalDTO workPermitApprovalDTO = workPermitApprovalMapper.toDto(workPermitApproval);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkPermitApprovalMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitApprovalDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the WorkPermitApproval in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateWorkPermitApprovalWithPatch() throws Exception {
        // Initialize the database
        insertedWorkPermitApproval = workPermitApprovalRepository.saveAndFlush(workPermitApproval);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workPermitApproval using partial update
        WorkPermitApproval partialUpdatedWorkPermitApproval = new WorkPermitApproval();
        partialUpdatedWorkPermitApproval.setId(workPermitApproval.getId());

        partialUpdatedWorkPermitApproval
            .decidedAt(UPDATED_DECIDED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restWorkPermitApprovalMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedWorkPermitApproval.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedWorkPermitApproval))
            )
            .andExpect(status().isOk());

        // Validate the WorkPermitApproval in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertWorkPermitApprovalUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedWorkPermitApproval, workPermitApproval),
            getPersistedWorkPermitApproval(workPermitApproval)
        );
    }

    @Test
    @Transactional
    void fullUpdateWorkPermitApprovalWithPatch() throws Exception {
        // Initialize the database
        insertedWorkPermitApproval = workPermitApprovalRepository.saveAndFlush(workPermitApproval);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workPermitApproval using partial update
        WorkPermitApproval partialUpdatedWorkPermitApproval = new WorkPermitApproval();
        partialUpdatedWorkPermitApproval.setId(workPermitApproval.getId());

        partialUpdatedWorkPermitApproval
            .stepNumber(UPDATED_STEP_NUMBER)
            .stage(UPDATED_STAGE)
            .status(UPDATED_STATUS)
            .comment(UPDATED_COMMENT)
            .assignedAt(UPDATED_ASSIGNED_AT)
            .decidedAt(UPDATED_DECIDED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restWorkPermitApprovalMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedWorkPermitApproval.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedWorkPermitApproval))
            )
            .andExpect(status().isOk());

        // Validate the WorkPermitApproval in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertWorkPermitApprovalUpdatableFieldsEquals(
            partialUpdatedWorkPermitApproval,
            getPersistedWorkPermitApproval(partialUpdatedWorkPermitApproval)
        );
    }

    @Test
    @Transactional
    void patchNonExistingWorkPermitApproval() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workPermitApproval.setId(longCount.incrementAndGet());

        // Create the WorkPermitApproval
        WorkPermitApprovalDTO workPermitApprovalDTO = workPermitApprovalMapper.toDto(workPermitApproval);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restWorkPermitApprovalMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, workPermitApprovalDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(workPermitApprovalDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkPermitApproval in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchWorkPermitApproval() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workPermitApproval.setId(longCount.incrementAndGet());

        // Create the WorkPermitApproval
        WorkPermitApprovalDTO workPermitApprovalDTO = workPermitApprovalMapper.toDto(workPermitApproval);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkPermitApprovalMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(workPermitApprovalDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkPermitApproval in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamWorkPermitApproval() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workPermitApproval.setId(longCount.incrementAndGet());

        // Create the WorkPermitApproval
        WorkPermitApprovalDTO workPermitApprovalDTO = workPermitApprovalMapper.toDto(workPermitApproval);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkPermitApprovalMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(workPermitApprovalDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the WorkPermitApproval in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteWorkPermitApproval() throws Exception {
        // Initialize the database
        insertedWorkPermitApproval = workPermitApprovalRepository.saveAndFlush(workPermitApproval);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the workPermitApproval
        restWorkPermitApprovalMockMvc
            .perform(delete(ENTITY_API_URL_ID, workPermitApproval.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return workPermitApprovalRepository.count();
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

    protected WorkPermitApproval getPersistedWorkPermitApproval(WorkPermitApproval workPermitApproval) {
        return workPermitApprovalRepository.findById(workPermitApproval.getId()).orElseThrow();
    }

    protected void assertPersistedWorkPermitApprovalToMatchAllProperties(WorkPermitApproval expectedWorkPermitApproval) {
        assertWorkPermitApprovalAllPropertiesEquals(expectedWorkPermitApproval, getPersistedWorkPermitApproval(expectedWorkPermitApproval));
    }

    protected void assertPersistedWorkPermitApprovalToMatchUpdatableProperties(WorkPermitApproval expectedWorkPermitApproval) {
        assertWorkPermitApprovalAllUpdatablePropertiesEquals(
            expectedWorkPermitApproval,
            getPersistedWorkPermitApproval(expectedWorkPermitApproval)
        );
    }
}
