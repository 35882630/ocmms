package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.WorkPermitPpeAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.PpeType;
import com.ocmms.cmms.domain.WorkPermit;
import com.ocmms.cmms.domain.WorkPermitPpe;
import com.ocmms.cmms.repository.WorkPermitPpeRepository;
import com.ocmms.cmms.service.WorkPermitPpeService;
import com.ocmms.cmms.service.dto.WorkPermitPpeDTO;
import com.ocmms.cmms.service.mapper.WorkPermitPpeMapper;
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
 * Integration tests for the {@link WorkPermitPpeResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class WorkPermitPpeResourceIT {

    private static final Integer DEFAULT_QUANTITY_REQUIRED = 1;
    private static final Integer UPDATED_QUANTITY_REQUIRED = 2;
    private static final Integer SMALLER_QUANTITY_REQUIRED = 1 - 1;

    private static final Boolean DEFAULT_VERIFIED = false;
    private static final Boolean UPDATED_VERIFIED = true;

    private static final String DEFAULT_VERIFICATION_NOTE = "AAAAAAAAAA";
    private static final String UPDATED_VERIFICATION_NOTE = "BBBBBBBBBB";

    private static final ZonedDateTime DEFAULT_VERIFIED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_VERIFIED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_VERIFIED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/work-permit-ppes";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private WorkPermitPpeRepository workPermitPpeRepository;

    @Mock
    private WorkPermitPpeRepository workPermitPpeRepositoryMock;

    @Autowired
    private WorkPermitPpeMapper workPermitPpeMapper;

    @Mock
    private WorkPermitPpeService workPermitPpeServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restWorkPermitPpeMockMvc;

    private WorkPermitPpe workPermitPpe;

    private WorkPermitPpe insertedWorkPermitPpe;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static WorkPermitPpe createEntity(EntityManager em) {
        WorkPermitPpe workPermitPpe = new WorkPermitPpe()
            .quantityRequired(DEFAULT_QUANTITY_REQUIRED)
            .verified(DEFAULT_VERIFIED)
            .verificationNote(DEFAULT_VERIFICATION_NOTE)
            .verifiedAt(DEFAULT_VERIFIED_AT)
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
        workPermitPpe.setWorkPermit(workPermit);
        // Add required entity
        PpeType ppeType;
        if (TestUtil.findAll(em, PpeType.class).isEmpty()) {
            ppeType = PpeTypeResourceIT.createEntity();
            em.persist(ppeType);
            em.flush();
        } else {
            ppeType = TestUtil.findAll(em, PpeType.class).getFirst();
        }
        workPermitPpe.setPpeType(ppeType);
        return workPermitPpe;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static WorkPermitPpe createUpdatedEntity(EntityManager em) {
        WorkPermitPpe updatedWorkPermitPpe = new WorkPermitPpe()
            .quantityRequired(UPDATED_QUANTITY_REQUIRED)
            .verified(UPDATED_VERIFIED)
            .verificationNote(UPDATED_VERIFICATION_NOTE)
            .verifiedAt(UPDATED_VERIFIED_AT)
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
        updatedWorkPermitPpe.setWorkPermit(workPermit);
        // Add required entity
        PpeType ppeType;
        if (TestUtil.findAll(em, PpeType.class).isEmpty()) {
            ppeType = PpeTypeResourceIT.createUpdatedEntity();
            em.persist(ppeType);
            em.flush();
        } else {
            ppeType = TestUtil.findAll(em, PpeType.class).getFirst();
        }
        updatedWorkPermitPpe.setPpeType(ppeType);
        return updatedWorkPermitPpe;
    }

    @BeforeEach
    void initTest() {
        workPermitPpe = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedWorkPermitPpe != null) {
            workPermitPpeRepository.delete(insertedWorkPermitPpe);
            insertedWorkPermitPpe = null;
        }
    }

    @Test
    @Transactional
    void createWorkPermitPpe() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the WorkPermitPpe
        WorkPermitPpeDTO workPermitPpeDTO = workPermitPpeMapper.toDto(workPermitPpe);
        var returnedWorkPermitPpeDTO = om.readValue(
            restWorkPermitPpeMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitPpeDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            WorkPermitPpeDTO.class
        );

        // Validate the WorkPermitPpe in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedWorkPermitPpe = workPermitPpeMapper.toEntity(returnedWorkPermitPpeDTO);
        assertWorkPermitPpeUpdatableFieldsEquals(returnedWorkPermitPpe, getPersistedWorkPermitPpe(returnedWorkPermitPpe));

        insertedWorkPermitPpe = returnedWorkPermitPpe;
    }

    @Test
    @Transactional
    void createWorkPermitPpeWithExistingId() throws Exception {
        // Create the WorkPermitPpe with an existing ID
        workPermitPpe.setId(1L);
        WorkPermitPpeDTO workPermitPpeDTO = workPermitPpeMapper.toDto(workPermitPpe);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restWorkPermitPpeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitPpeDTO)))
            .andExpect(status().isBadRequest());

        // Validate the WorkPermitPpe in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkQuantityRequiredIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workPermitPpe.setQuantityRequired(null);

        // Create the WorkPermitPpe, which fails.
        WorkPermitPpeDTO workPermitPpeDTO = workPermitPpeMapper.toDto(workPermitPpe);

        restWorkPermitPpeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitPpeDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkVerifiedIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        workPermitPpe.setVerified(null);

        // Create the WorkPermitPpe, which fails.
        WorkPermitPpeDTO workPermitPpeDTO = workPermitPpeMapper.toDto(workPermitPpe);

        restWorkPermitPpeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitPpeDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllWorkPermitPpes() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList
        restWorkPermitPpeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(workPermitPpe.getId().intValue())))
            .andExpect(jsonPath("$.[*].quantityRequired").value(hasItem(DEFAULT_QUANTITY_REQUIRED)))
            .andExpect(jsonPath("$.[*].verified").value(hasItem(DEFAULT_VERIFIED)))
            .andExpect(jsonPath("$.[*].verificationNote").value(hasItem(DEFAULT_VERIFICATION_NOTE)))
            .andExpect(jsonPath("$.[*].verifiedAt").value(hasItem(sameInstant(DEFAULT_VERIFIED_AT))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllWorkPermitPpesWithEagerRelationshipsIsEnabled() throws Exception {
        when(workPermitPpeServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restWorkPermitPpeMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(workPermitPpeServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllWorkPermitPpesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(workPermitPpeServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restWorkPermitPpeMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(workPermitPpeRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getWorkPermitPpe() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get the workPermitPpe
        restWorkPermitPpeMockMvc
            .perform(get(ENTITY_API_URL_ID, workPermitPpe.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(workPermitPpe.getId().intValue()))
            .andExpect(jsonPath("$.quantityRequired").value(DEFAULT_QUANTITY_REQUIRED))
            .andExpect(jsonPath("$.verified").value(DEFAULT_VERIFIED))
            .andExpect(jsonPath("$.verificationNote").value(DEFAULT_VERIFICATION_NOTE))
            .andExpect(jsonPath("$.verifiedAt").value(sameInstant(DEFAULT_VERIFIED_AT)))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getWorkPermitPpesByIdFiltering() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        Long id = workPermitPpe.getId();

        defaultWorkPermitPpeFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultWorkPermitPpeFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultWorkPermitPpeFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByQuantityRequiredIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where quantityRequired equals to
        defaultWorkPermitPpeFiltering(
            "quantityRequired.equals=" + DEFAULT_QUANTITY_REQUIRED,
            "quantityRequired.equals=" + UPDATED_QUANTITY_REQUIRED
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByQuantityRequiredIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where quantityRequired in
        defaultWorkPermitPpeFiltering(
            "quantityRequired.in=" + DEFAULT_QUANTITY_REQUIRED + "," + UPDATED_QUANTITY_REQUIRED,
            "quantityRequired.in=" + UPDATED_QUANTITY_REQUIRED
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByQuantityRequiredIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where quantityRequired is not null
        defaultWorkPermitPpeFiltering("quantityRequired.specified=true", "quantityRequired.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByQuantityRequiredIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where quantityRequired is greater than or equal to
        defaultWorkPermitPpeFiltering(
            "quantityRequired.greaterThanOrEqual=" + DEFAULT_QUANTITY_REQUIRED,
            "quantityRequired.greaterThanOrEqual=" + UPDATED_QUANTITY_REQUIRED
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByQuantityRequiredIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where quantityRequired is less than or equal to
        defaultWorkPermitPpeFiltering(
            "quantityRequired.lessThanOrEqual=" + DEFAULT_QUANTITY_REQUIRED,
            "quantityRequired.lessThanOrEqual=" + SMALLER_QUANTITY_REQUIRED
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByQuantityRequiredIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where quantityRequired is less than
        defaultWorkPermitPpeFiltering(
            "quantityRequired.lessThan=" + UPDATED_QUANTITY_REQUIRED,
            "quantityRequired.lessThan=" + DEFAULT_QUANTITY_REQUIRED
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByQuantityRequiredIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where quantityRequired is greater than
        defaultWorkPermitPpeFiltering(
            "quantityRequired.greaterThan=" + SMALLER_QUANTITY_REQUIRED,
            "quantityRequired.greaterThan=" + DEFAULT_QUANTITY_REQUIRED
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByVerifiedIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where verified equals to
        defaultWorkPermitPpeFiltering("verified.equals=" + DEFAULT_VERIFIED, "verified.equals=" + UPDATED_VERIFIED);
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByVerifiedIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where verified in
        defaultWorkPermitPpeFiltering("verified.in=" + DEFAULT_VERIFIED + "," + UPDATED_VERIFIED, "verified.in=" + UPDATED_VERIFIED);
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByVerifiedIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where verified is not null
        defaultWorkPermitPpeFiltering("verified.specified=true", "verified.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByVerificationNoteIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where verificationNote equals to
        defaultWorkPermitPpeFiltering(
            "verificationNote.equals=" + DEFAULT_VERIFICATION_NOTE,
            "verificationNote.equals=" + UPDATED_VERIFICATION_NOTE
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByVerificationNoteIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where verificationNote in
        defaultWorkPermitPpeFiltering(
            "verificationNote.in=" + DEFAULT_VERIFICATION_NOTE + "," + UPDATED_VERIFICATION_NOTE,
            "verificationNote.in=" + UPDATED_VERIFICATION_NOTE
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByVerificationNoteIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where verificationNote is not null
        defaultWorkPermitPpeFiltering("verificationNote.specified=true", "verificationNote.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByVerificationNoteContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where verificationNote contains
        defaultWorkPermitPpeFiltering(
            "verificationNote.contains=" + DEFAULT_VERIFICATION_NOTE,
            "verificationNote.contains=" + UPDATED_VERIFICATION_NOTE
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByVerificationNoteNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where verificationNote does not contain
        defaultWorkPermitPpeFiltering(
            "verificationNote.doesNotContain=" + UPDATED_VERIFICATION_NOTE,
            "verificationNote.doesNotContain=" + DEFAULT_VERIFICATION_NOTE
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByVerifiedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where verifiedAt equals to
        defaultWorkPermitPpeFiltering("verifiedAt.equals=" + DEFAULT_VERIFIED_AT, "verifiedAt.equals=" + UPDATED_VERIFIED_AT);
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByVerifiedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where verifiedAt in
        defaultWorkPermitPpeFiltering(
            "verifiedAt.in=" + DEFAULT_VERIFIED_AT + "," + UPDATED_VERIFIED_AT,
            "verifiedAt.in=" + UPDATED_VERIFIED_AT
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByVerifiedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where verifiedAt is not null
        defaultWorkPermitPpeFiltering("verifiedAt.specified=true", "verifiedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByVerifiedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where verifiedAt is greater than or equal to
        defaultWorkPermitPpeFiltering(
            "verifiedAt.greaterThanOrEqual=" + DEFAULT_VERIFIED_AT,
            "verifiedAt.greaterThanOrEqual=" + UPDATED_VERIFIED_AT
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByVerifiedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where verifiedAt is less than or equal to
        defaultWorkPermitPpeFiltering(
            "verifiedAt.lessThanOrEqual=" + DEFAULT_VERIFIED_AT,
            "verifiedAt.lessThanOrEqual=" + SMALLER_VERIFIED_AT
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByVerifiedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where verifiedAt is less than
        defaultWorkPermitPpeFiltering("verifiedAt.lessThan=" + UPDATED_VERIFIED_AT, "verifiedAt.lessThan=" + DEFAULT_VERIFIED_AT);
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByVerifiedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where verifiedAt is greater than
        defaultWorkPermitPpeFiltering("verifiedAt.greaterThan=" + SMALLER_VERIFIED_AT, "verifiedAt.greaterThan=" + DEFAULT_VERIFIED_AT);
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where createdBy equals to
        defaultWorkPermitPpeFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where createdBy in
        defaultWorkPermitPpeFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where createdBy is not null
        defaultWorkPermitPpeFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where createdBy contains
        defaultWorkPermitPpeFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where createdBy does not contain
        defaultWorkPermitPpeFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where createdDate equals to
        defaultWorkPermitPpeFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where createdDate in
        defaultWorkPermitPpeFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where createdDate is not null
        defaultWorkPermitPpeFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where lastModifiedBy equals to
        defaultWorkPermitPpeFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where lastModifiedBy in
        defaultWorkPermitPpeFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where lastModifiedBy is not null
        defaultWorkPermitPpeFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where lastModifiedBy contains
        defaultWorkPermitPpeFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where lastModifiedBy does not contain
        defaultWorkPermitPpeFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where lastModifiedDate equals to
        defaultWorkPermitPpeFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where lastModifiedDate in
        defaultWorkPermitPpeFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        // Get all the workPermitPpeList where lastModifiedDate is not null
        defaultWorkPermitPpeFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByWorkPermitIsEqualToSomething() throws Exception {
        WorkPermit workPermit;
        if (TestUtil.findAll(em, WorkPermit.class).isEmpty()) {
            workPermitPpeRepository.saveAndFlush(workPermitPpe);
            workPermit = WorkPermitResourceIT.createEntity(em);
        } else {
            workPermit = TestUtil.findAll(em, WorkPermit.class).getFirst();
        }
        em.persist(workPermit);
        em.flush();
        workPermitPpe.setWorkPermit(workPermit);
        workPermitPpeRepository.saveAndFlush(workPermitPpe);
        Long workPermitId = workPermit.getId();
        // Get all the workPermitPpeList where workPermit equals to workPermitId
        defaultWorkPermitPpeShouldBeFound("workPermitId.equals=" + workPermitId);

        // Get all the workPermitPpeList where workPermit equals to (workPermitId + 1)
        defaultWorkPermitPpeShouldNotBeFound("workPermitId.equals=" + (workPermitId + 1));
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByPpeTypeIsEqualToSomething() throws Exception {
        PpeType ppeType;
        if (TestUtil.findAll(em, PpeType.class).isEmpty()) {
            workPermitPpeRepository.saveAndFlush(workPermitPpe);
            ppeType = PpeTypeResourceIT.createEntity();
        } else {
            ppeType = TestUtil.findAll(em, PpeType.class).getFirst();
        }
        em.persist(ppeType);
        em.flush();
        workPermitPpe.setPpeType(ppeType);
        workPermitPpeRepository.saveAndFlush(workPermitPpe);
        Long ppeTypeId = ppeType.getId();
        // Get all the workPermitPpeList where ppeType equals to ppeTypeId
        defaultWorkPermitPpeShouldBeFound("ppeTypeId.equals=" + ppeTypeId);

        // Get all the workPermitPpeList where ppeType equals to (ppeTypeId + 1)
        defaultWorkPermitPpeShouldNotBeFound("ppeTypeId.equals=" + (ppeTypeId + 1));
    }

    @Test
    @Transactional
    void getAllWorkPermitPpesByVerifiedByIsEqualToSomething() throws Exception {
        OrganizationMember verifiedBy;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            workPermitPpeRepository.saveAndFlush(workPermitPpe);
            verifiedBy = OrganizationMemberResourceIT.createEntity();
        } else {
            verifiedBy = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(verifiedBy);
        em.flush();
        workPermitPpe.setVerifiedBy(verifiedBy);
        workPermitPpeRepository.saveAndFlush(workPermitPpe);
        Long verifiedById = verifiedBy.getId();
        // Get all the workPermitPpeList where verifiedBy equals to verifiedById
        defaultWorkPermitPpeShouldBeFound("verifiedById.equals=" + verifiedById);

        // Get all the workPermitPpeList where verifiedBy equals to (verifiedById + 1)
        defaultWorkPermitPpeShouldNotBeFound("verifiedById.equals=" + (verifiedById + 1));
    }

    private void defaultWorkPermitPpeFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultWorkPermitPpeShouldBeFound(shouldBeFound);
        defaultWorkPermitPpeShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultWorkPermitPpeShouldBeFound(String filter) throws Exception {
        restWorkPermitPpeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(workPermitPpe.getId().intValue())))
            .andExpect(jsonPath("$.[*].quantityRequired").value(hasItem(DEFAULT_QUANTITY_REQUIRED)))
            .andExpect(jsonPath("$.[*].verified").value(hasItem(DEFAULT_VERIFIED)))
            .andExpect(jsonPath("$.[*].verificationNote").value(hasItem(DEFAULT_VERIFICATION_NOTE)))
            .andExpect(jsonPath("$.[*].verifiedAt").value(hasItem(sameInstant(DEFAULT_VERIFIED_AT))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restWorkPermitPpeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultWorkPermitPpeShouldNotBeFound(String filter) throws Exception {
        restWorkPermitPpeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restWorkPermitPpeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingWorkPermitPpe() throws Exception {
        // Get the workPermitPpe
        restWorkPermitPpeMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingWorkPermitPpe() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workPermitPpe
        WorkPermitPpe updatedWorkPermitPpe = workPermitPpeRepository.findById(workPermitPpe.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedWorkPermitPpe are not directly saved in db
        em.detach(updatedWorkPermitPpe);
        updatedWorkPermitPpe
            .quantityRequired(UPDATED_QUANTITY_REQUIRED)
            .verified(UPDATED_VERIFIED)
            .verificationNote(UPDATED_VERIFICATION_NOTE)
            .verifiedAt(UPDATED_VERIFIED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        WorkPermitPpeDTO workPermitPpeDTO = workPermitPpeMapper.toDto(updatedWorkPermitPpe);

        restWorkPermitPpeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, workPermitPpeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workPermitPpeDTO))
            )
            .andExpect(status().isOk());

        // Validate the WorkPermitPpe in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedWorkPermitPpeToMatchAllProperties(updatedWorkPermitPpe);
    }

    @Test
    @Transactional
    void putNonExistingWorkPermitPpe() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workPermitPpe.setId(longCount.incrementAndGet());

        // Create the WorkPermitPpe
        WorkPermitPpeDTO workPermitPpeDTO = workPermitPpeMapper.toDto(workPermitPpe);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restWorkPermitPpeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, workPermitPpeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workPermitPpeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkPermitPpe in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchWorkPermitPpe() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workPermitPpe.setId(longCount.incrementAndGet());

        // Create the WorkPermitPpe
        WorkPermitPpeDTO workPermitPpeDTO = workPermitPpeMapper.toDto(workPermitPpe);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkPermitPpeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workPermitPpeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkPermitPpe in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamWorkPermitPpe() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workPermitPpe.setId(longCount.incrementAndGet());

        // Create the WorkPermitPpe
        WorkPermitPpeDTO workPermitPpeDTO = workPermitPpeMapper.toDto(workPermitPpe);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkPermitPpeMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workPermitPpeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the WorkPermitPpe in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateWorkPermitPpeWithPatch() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workPermitPpe using partial update
        WorkPermitPpe partialUpdatedWorkPermitPpe = new WorkPermitPpe();
        partialUpdatedWorkPermitPpe.setId(workPermitPpe.getId());

        partialUpdatedWorkPermitPpe
            .quantityRequired(UPDATED_QUANTITY_REQUIRED)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE);

        restWorkPermitPpeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedWorkPermitPpe.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedWorkPermitPpe))
            )
            .andExpect(status().isOk());

        // Validate the WorkPermitPpe in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertWorkPermitPpeUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedWorkPermitPpe, workPermitPpe),
            getPersistedWorkPermitPpe(workPermitPpe)
        );
    }

    @Test
    @Transactional
    void fullUpdateWorkPermitPpeWithPatch() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workPermitPpe using partial update
        WorkPermitPpe partialUpdatedWorkPermitPpe = new WorkPermitPpe();
        partialUpdatedWorkPermitPpe.setId(workPermitPpe.getId());

        partialUpdatedWorkPermitPpe
            .quantityRequired(UPDATED_QUANTITY_REQUIRED)
            .verified(UPDATED_VERIFIED)
            .verificationNote(UPDATED_VERIFICATION_NOTE)
            .verifiedAt(UPDATED_VERIFIED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restWorkPermitPpeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedWorkPermitPpe.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedWorkPermitPpe))
            )
            .andExpect(status().isOk());

        // Validate the WorkPermitPpe in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertWorkPermitPpeUpdatableFieldsEquals(partialUpdatedWorkPermitPpe, getPersistedWorkPermitPpe(partialUpdatedWorkPermitPpe));
    }

    @Test
    @Transactional
    void patchNonExistingWorkPermitPpe() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workPermitPpe.setId(longCount.incrementAndGet());

        // Create the WorkPermitPpe
        WorkPermitPpeDTO workPermitPpeDTO = workPermitPpeMapper.toDto(workPermitPpe);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restWorkPermitPpeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, workPermitPpeDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(workPermitPpeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkPermitPpe in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchWorkPermitPpe() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workPermitPpe.setId(longCount.incrementAndGet());

        // Create the WorkPermitPpe
        WorkPermitPpeDTO workPermitPpeDTO = workPermitPpeMapper.toDto(workPermitPpe);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkPermitPpeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(workPermitPpeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkPermitPpe in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamWorkPermitPpe() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workPermitPpe.setId(longCount.incrementAndGet());

        // Create the WorkPermitPpe
        WorkPermitPpeDTO workPermitPpeDTO = workPermitPpeMapper.toDto(workPermitPpe);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkPermitPpeMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(workPermitPpeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the WorkPermitPpe in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteWorkPermitPpe() throws Exception {
        // Initialize the database
        insertedWorkPermitPpe = workPermitPpeRepository.saveAndFlush(workPermitPpe);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the workPermitPpe
        restWorkPermitPpeMockMvc
            .perform(delete(ENTITY_API_URL_ID, workPermitPpe.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return workPermitPpeRepository.count();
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

    protected WorkPermitPpe getPersistedWorkPermitPpe(WorkPermitPpe workPermitPpe) {
        return workPermitPpeRepository.findById(workPermitPpe.getId()).orElseThrow();
    }

    protected void assertPersistedWorkPermitPpeToMatchAllProperties(WorkPermitPpe expectedWorkPermitPpe) {
        assertWorkPermitPpeAllPropertiesEquals(expectedWorkPermitPpe, getPersistedWorkPermitPpe(expectedWorkPermitPpe));
    }

    protected void assertPersistedWorkPermitPpeToMatchUpdatableProperties(WorkPermitPpe expectedWorkPermitPpe) {
        assertWorkPermitPpeAllUpdatablePropertiesEquals(expectedWorkPermitPpe, getPersistedWorkPermitPpe(expectedWorkPermitPpe));
    }
}
