package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.LotoLabelInformationAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.LotoGeneralInformation;
import com.ocmms.cmms.domain.LotoHazardousPoint;
import com.ocmms.cmms.domain.LotoLabelInformation;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.enumeration.LotoStatus;
import com.ocmms.cmms.repository.LotoLabelInformationRepository;
import com.ocmms.cmms.service.LotoLabelInformationService;
import com.ocmms.cmms.service.dto.LotoLabelInformationDTO;
import com.ocmms.cmms.service.mapper.LotoLabelInformationMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.LocalDate;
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
 * Integration tests for the {@link LotoLabelInformationResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class LotoLabelInformationResourceIT {

    private static final String DEFAULT_BAR_CONTENT = "AAAAAAAAAA";
    private static final String UPDATED_BAR_CONTENT = "BBBBBBBBBB";

    private static final String DEFAULT_LOTO_TAG = "AAAAAAAAAA";
    private static final String UPDATED_LOTO_TAG = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_NEXT_REVIEW_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_NEXT_REVIEW_DATE = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_NEXT_REVIEW_DATE = LocalDate.ofEpochDay(-1L);

    private static final String DEFAULT_NOTE = "AAAAAAAAAA";
    private static final String UPDATED_NOTE = "BBBBBBBBBB";

    private static final String DEFAULT_DEVICE_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DEVICE_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_LOCATION = "AAAAAAAAAA";
    private static final String UPDATED_LOCATION = "BBBBBBBBBB";

    private static final String DEFAULT_MEMO = "AAAAAAAAAA";
    private static final String UPDATED_MEMO = "BBBBBBBBBB";

    private static final LotoStatus DEFAULT_STATUS = LotoStatus.DRAFT;
    private static final LotoStatus UPDATED_STATUS = LotoStatus.REVIEWING;

    private static final ZonedDateTime DEFAULT_DEVELOPED_DATE = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_DEVELOPED_DATE = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_DEVELOPED_DATE = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_REVIEWED_DATE = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_REVIEWED_DATE = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_REVIEWED_DATE = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final String DEFAULT_PROCESS_COMMENT = "AAAAAAAAAA";
    private static final String UPDATED_PROCESS_COMMENT = "BBBBBBBBBB";

    private static final ZonedDateTime DEFAULT_RELEASED_DATE = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_RELEASED_DATE = ZonedDateTime.ofInstant(
        Instant.ofEpochMilli(1796202572775L),
        ZoneOffset.UTC
    );
    private static final ZonedDateTime SMALLER_RELEASED_DATE = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final Long DEFAULT_VERSION = 1L;
    private static final Long UPDATED_VERSION = 2L;
    private static final Long SMALLER_VERSION = 1L - 1L;

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/loto-label-informations";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private LotoLabelInformationRepository lotoLabelInformationRepository;

    @Mock
    private LotoLabelInformationRepository lotoLabelInformationRepositoryMock;

    @Autowired
    private LotoLabelInformationMapper lotoLabelInformationMapper;

    @Mock
    private LotoLabelInformationService lotoLabelInformationServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restLotoLabelInformationMockMvc;

    private LotoLabelInformation lotoLabelInformation;

    private LotoLabelInformation insertedLotoLabelInformation;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static LotoLabelInformation createEntity() {
        return new LotoLabelInformation()
            .barContent(DEFAULT_BAR_CONTENT)
            .lotoTag(DEFAULT_LOTO_TAG)
            .nextReviewDate(DEFAULT_NEXT_REVIEW_DATE)
            .note(DEFAULT_NOTE)
            .deviceDescription(DEFAULT_DEVICE_DESCRIPTION)
            .location(DEFAULT_LOCATION)
            .memo(DEFAULT_MEMO)
            .status(DEFAULT_STATUS)
            .developedDate(DEFAULT_DEVELOPED_DATE)
            .reviewedDate(DEFAULT_REVIEWED_DATE)
            .processComment(DEFAULT_PROCESS_COMMENT)
            .releasedDate(DEFAULT_RELEASED_DATE)
            .version(DEFAULT_VERSION)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static LotoLabelInformation createUpdatedEntity() {
        return new LotoLabelInformation()
            .barContent(UPDATED_BAR_CONTENT)
            .lotoTag(UPDATED_LOTO_TAG)
            .nextReviewDate(UPDATED_NEXT_REVIEW_DATE)
            .note(UPDATED_NOTE)
            .deviceDescription(UPDATED_DEVICE_DESCRIPTION)
            .location(UPDATED_LOCATION)
            .memo(UPDATED_MEMO)
            .status(UPDATED_STATUS)
            .developedDate(UPDATED_DEVELOPED_DATE)
            .reviewedDate(UPDATED_REVIEWED_DATE)
            .processComment(UPDATED_PROCESS_COMMENT)
            .releasedDate(UPDATED_RELEASED_DATE)
            .version(UPDATED_VERSION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        lotoLabelInformation = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedLotoLabelInformation != null) {
            lotoLabelInformationRepository.delete(insertedLotoLabelInformation);
            insertedLotoLabelInformation = null;
        }
    }

    @Test
    @Transactional
    void createLotoLabelInformation() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the LotoLabelInformation
        LotoLabelInformationDTO lotoLabelInformationDTO = lotoLabelInformationMapper.toDto(lotoLabelInformation);
        var returnedLotoLabelInformationDTO = om.readValue(
            restLotoLabelInformationMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(lotoLabelInformationDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            LotoLabelInformationDTO.class
        );

        // Validate the LotoLabelInformation in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedLotoLabelInformation = lotoLabelInformationMapper.toEntity(returnedLotoLabelInformationDTO);
        assertLotoLabelInformationUpdatableFieldsEquals(
            returnedLotoLabelInformation,
            getPersistedLotoLabelInformation(returnedLotoLabelInformation)
        );

        insertedLotoLabelInformation = returnedLotoLabelInformation;
    }

    @Test
    @Transactional
    void createLotoLabelInformationWithExistingId() throws Exception {
        // Create the LotoLabelInformation with an existing ID
        lotoLabelInformation.setId(1L);
        LotoLabelInformationDTO lotoLabelInformationDTO = lotoLabelInformationMapper.toDto(lotoLabelInformation);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restLotoLabelInformationMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(lotoLabelInformationDTO)))
            .andExpect(status().isBadRequest());

        // Validate the LotoLabelInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformations() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList
        restLotoLabelInformationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(lotoLabelInformation.getId().intValue())))
            .andExpect(jsonPath("$.[*].barContent").value(hasItem(DEFAULT_BAR_CONTENT)))
            .andExpect(jsonPath("$.[*].lotoTag").value(hasItem(DEFAULT_LOTO_TAG)))
            .andExpect(jsonPath("$.[*].nextReviewDate").value(hasItem(DEFAULT_NEXT_REVIEW_DATE.toString())))
            .andExpect(jsonPath("$.[*].note").value(hasItem(DEFAULT_NOTE)))
            .andExpect(jsonPath("$.[*].deviceDescription").value(hasItem(DEFAULT_DEVICE_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].location").value(hasItem(DEFAULT_LOCATION)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].developedDate").value(hasItem(sameInstant(DEFAULT_DEVELOPED_DATE))))
            .andExpect(jsonPath("$.[*].reviewedDate").value(hasItem(sameInstant(DEFAULT_REVIEWED_DATE))))
            .andExpect(jsonPath("$.[*].processComment").value(hasItem(DEFAULT_PROCESS_COMMENT)))
            .andExpect(jsonPath("$.[*].releasedDate").value(hasItem(sameInstant(DEFAULT_RELEASED_DATE))))
            .andExpect(jsonPath("$.[*].version").value(hasItem(DEFAULT_VERSION.intValue())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllLotoLabelInformationsWithEagerRelationshipsIsEnabled() throws Exception {
        when(lotoLabelInformationServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restLotoLabelInformationMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(lotoLabelInformationServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllLotoLabelInformationsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(lotoLabelInformationServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restLotoLabelInformationMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(lotoLabelInformationRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getLotoLabelInformation() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get the lotoLabelInformation
        restLotoLabelInformationMockMvc
            .perform(get(ENTITY_API_URL_ID, lotoLabelInformation.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(lotoLabelInformation.getId().intValue()))
            .andExpect(jsonPath("$.barContent").value(DEFAULT_BAR_CONTENT))
            .andExpect(jsonPath("$.lotoTag").value(DEFAULT_LOTO_TAG))
            .andExpect(jsonPath("$.nextReviewDate").value(DEFAULT_NEXT_REVIEW_DATE.toString()))
            .andExpect(jsonPath("$.note").value(DEFAULT_NOTE))
            .andExpect(jsonPath("$.deviceDescription").value(DEFAULT_DEVICE_DESCRIPTION))
            .andExpect(jsonPath("$.location").value(DEFAULT_LOCATION))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.developedDate").value(sameInstant(DEFAULT_DEVELOPED_DATE)))
            .andExpect(jsonPath("$.reviewedDate").value(sameInstant(DEFAULT_REVIEWED_DATE)))
            .andExpect(jsonPath("$.processComment").value(DEFAULT_PROCESS_COMMENT))
            .andExpect(jsonPath("$.releasedDate").value(sameInstant(DEFAULT_RELEASED_DATE)))
            .andExpect(jsonPath("$.version").value(DEFAULT_VERSION.intValue()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getLotoLabelInformationsByIdFiltering() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        Long id = lotoLabelInformation.getId();

        defaultLotoLabelInformationFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultLotoLabelInformationFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultLotoLabelInformationFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByBarContentIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where barContent equals to
        defaultLotoLabelInformationFiltering("barContent.equals=" + DEFAULT_BAR_CONTENT, "barContent.equals=" + UPDATED_BAR_CONTENT);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByBarContentIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where barContent in
        defaultLotoLabelInformationFiltering(
            "barContent.in=" + DEFAULT_BAR_CONTENT + "," + UPDATED_BAR_CONTENT,
            "barContent.in=" + UPDATED_BAR_CONTENT
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByBarContentIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where barContent is not null
        defaultLotoLabelInformationFiltering("barContent.specified=true", "barContent.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByBarContentContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where barContent contains
        defaultLotoLabelInformationFiltering("barContent.contains=" + DEFAULT_BAR_CONTENT, "barContent.contains=" + UPDATED_BAR_CONTENT);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByBarContentNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where barContent does not contain
        defaultLotoLabelInformationFiltering(
            "barContent.doesNotContain=" + UPDATED_BAR_CONTENT,
            "barContent.doesNotContain=" + DEFAULT_BAR_CONTENT
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByLotoTagIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where lotoTag equals to
        defaultLotoLabelInformationFiltering("lotoTag.equals=" + DEFAULT_LOTO_TAG, "lotoTag.equals=" + UPDATED_LOTO_TAG);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByLotoTagIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where lotoTag in
        defaultLotoLabelInformationFiltering("lotoTag.in=" + DEFAULT_LOTO_TAG + "," + UPDATED_LOTO_TAG, "lotoTag.in=" + UPDATED_LOTO_TAG);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByLotoTagIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where lotoTag is not null
        defaultLotoLabelInformationFiltering("lotoTag.specified=true", "lotoTag.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByLotoTagContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where lotoTag contains
        defaultLotoLabelInformationFiltering("lotoTag.contains=" + DEFAULT_LOTO_TAG, "lotoTag.contains=" + UPDATED_LOTO_TAG);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByLotoTagNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where lotoTag does not contain
        defaultLotoLabelInformationFiltering("lotoTag.doesNotContain=" + UPDATED_LOTO_TAG, "lotoTag.doesNotContain=" + DEFAULT_LOTO_TAG);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByNextReviewDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where nextReviewDate equals to
        defaultLotoLabelInformationFiltering(
            "nextReviewDate.equals=" + DEFAULT_NEXT_REVIEW_DATE,
            "nextReviewDate.equals=" + UPDATED_NEXT_REVIEW_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByNextReviewDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where nextReviewDate in
        defaultLotoLabelInformationFiltering(
            "nextReviewDate.in=" + DEFAULT_NEXT_REVIEW_DATE + "," + UPDATED_NEXT_REVIEW_DATE,
            "nextReviewDate.in=" + UPDATED_NEXT_REVIEW_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByNextReviewDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where nextReviewDate is not null
        defaultLotoLabelInformationFiltering("nextReviewDate.specified=true", "nextReviewDate.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByNextReviewDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where nextReviewDate is greater than or equal to
        defaultLotoLabelInformationFiltering(
            "nextReviewDate.greaterThanOrEqual=" + DEFAULT_NEXT_REVIEW_DATE,
            "nextReviewDate.greaterThanOrEqual=" + UPDATED_NEXT_REVIEW_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByNextReviewDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where nextReviewDate is less than or equal to
        defaultLotoLabelInformationFiltering(
            "nextReviewDate.lessThanOrEqual=" + DEFAULT_NEXT_REVIEW_DATE,
            "nextReviewDate.lessThanOrEqual=" + SMALLER_NEXT_REVIEW_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByNextReviewDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where nextReviewDate is less than
        defaultLotoLabelInformationFiltering(
            "nextReviewDate.lessThan=" + UPDATED_NEXT_REVIEW_DATE,
            "nextReviewDate.lessThan=" + DEFAULT_NEXT_REVIEW_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByNextReviewDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where nextReviewDate is greater than
        defaultLotoLabelInformationFiltering(
            "nextReviewDate.greaterThan=" + SMALLER_NEXT_REVIEW_DATE,
            "nextReviewDate.greaterThan=" + DEFAULT_NEXT_REVIEW_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByNoteIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where note equals to
        defaultLotoLabelInformationFiltering("note.equals=" + DEFAULT_NOTE, "note.equals=" + UPDATED_NOTE);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByNoteIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where note in
        defaultLotoLabelInformationFiltering("note.in=" + DEFAULT_NOTE + "," + UPDATED_NOTE, "note.in=" + UPDATED_NOTE);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByNoteIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where note is not null
        defaultLotoLabelInformationFiltering("note.specified=true", "note.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByNoteContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where note contains
        defaultLotoLabelInformationFiltering("note.contains=" + DEFAULT_NOTE, "note.contains=" + UPDATED_NOTE);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByNoteNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where note does not contain
        defaultLotoLabelInformationFiltering("note.doesNotContain=" + UPDATED_NOTE, "note.doesNotContain=" + DEFAULT_NOTE);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByDeviceDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where deviceDescription equals to
        defaultLotoLabelInformationFiltering(
            "deviceDescription.equals=" + DEFAULT_DEVICE_DESCRIPTION,
            "deviceDescription.equals=" + UPDATED_DEVICE_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByDeviceDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where deviceDescription in
        defaultLotoLabelInformationFiltering(
            "deviceDescription.in=" + DEFAULT_DEVICE_DESCRIPTION + "," + UPDATED_DEVICE_DESCRIPTION,
            "deviceDescription.in=" + UPDATED_DEVICE_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByDeviceDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where deviceDescription is not null
        defaultLotoLabelInformationFiltering("deviceDescription.specified=true", "deviceDescription.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByDeviceDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where deviceDescription contains
        defaultLotoLabelInformationFiltering(
            "deviceDescription.contains=" + DEFAULT_DEVICE_DESCRIPTION,
            "deviceDescription.contains=" + UPDATED_DEVICE_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByDeviceDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where deviceDescription does not contain
        defaultLotoLabelInformationFiltering(
            "deviceDescription.doesNotContain=" + UPDATED_DEVICE_DESCRIPTION,
            "deviceDescription.doesNotContain=" + DEFAULT_DEVICE_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByLocationIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where location equals to
        defaultLotoLabelInformationFiltering("location.equals=" + DEFAULT_LOCATION, "location.equals=" + UPDATED_LOCATION);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByLocationIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where location in
        defaultLotoLabelInformationFiltering("location.in=" + DEFAULT_LOCATION + "," + UPDATED_LOCATION, "location.in=" + UPDATED_LOCATION);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByLocationIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where location is not null
        defaultLotoLabelInformationFiltering("location.specified=true", "location.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByLocationContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where location contains
        defaultLotoLabelInformationFiltering("location.contains=" + DEFAULT_LOCATION, "location.contains=" + UPDATED_LOCATION);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByLocationNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where location does not contain
        defaultLotoLabelInformationFiltering("location.doesNotContain=" + UPDATED_LOCATION, "location.doesNotContain=" + DEFAULT_LOCATION);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where memo equals to
        defaultLotoLabelInformationFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where memo in
        defaultLotoLabelInformationFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where memo is not null
        defaultLotoLabelInformationFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where memo contains
        defaultLotoLabelInformationFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where memo does not contain
        defaultLotoLabelInformationFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where status equals to
        defaultLotoLabelInformationFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where status in
        defaultLotoLabelInformationFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where status is not null
        defaultLotoLabelInformationFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByDevelopedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where developedDate equals to
        defaultLotoLabelInformationFiltering(
            "developedDate.equals=" + DEFAULT_DEVELOPED_DATE,
            "developedDate.equals=" + UPDATED_DEVELOPED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByDevelopedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where developedDate in
        defaultLotoLabelInformationFiltering(
            "developedDate.in=" + DEFAULT_DEVELOPED_DATE + "," + UPDATED_DEVELOPED_DATE,
            "developedDate.in=" + UPDATED_DEVELOPED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByDevelopedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where developedDate is not null
        defaultLotoLabelInformationFiltering("developedDate.specified=true", "developedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByDevelopedDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where developedDate is greater than or equal to
        defaultLotoLabelInformationFiltering(
            "developedDate.greaterThanOrEqual=" + DEFAULT_DEVELOPED_DATE,
            "developedDate.greaterThanOrEqual=" + UPDATED_DEVELOPED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByDevelopedDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where developedDate is less than or equal to
        defaultLotoLabelInformationFiltering(
            "developedDate.lessThanOrEqual=" + DEFAULT_DEVELOPED_DATE,
            "developedDate.lessThanOrEqual=" + SMALLER_DEVELOPED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByDevelopedDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where developedDate is less than
        defaultLotoLabelInformationFiltering(
            "developedDate.lessThan=" + UPDATED_DEVELOPED_DATE,
            "developedDate.lessThan=" + DEFAULT_DEVELOPED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByDevelopedDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where developedDate is greater than
        defaultLotoLabelInformationFiltering(
            "developedDate.greaterThan=" + SMALLER_DEVELOPED_DATE,
            "developedDate.greaterThan=" + DEFAULT_DEVELOPED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByReviewedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where reviewedDate equals to
        defaultLotoLabelInformationFiltering(
            "reviewedDate.equals=" + DEFAULT_REVIEWED_DATE,
            "reviewedDate.equals=" + UPDATED_REVIEWED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByReviewedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where reviewedDate in
        defaultLotoLabelInformationFiltering(
            "reviewedDate.in=" + DEFAULT_REVIEWED_DATE + "," + UPDATED_REVIEWED_DATE,
            "reviewedDate.in=" + UPDATED_REVIEWED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByReviewedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where reviewedDate is not null
        defaultLotoLabelInformationFiltering("reviewedDate.specified=true", "reviewedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByReviewedDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where reviewedDate is greater than or equal to
        defaultLotoLabelInformationFiltering(
            "reviewedDate.greaterThanOrEqual=" + DEFAULT_REVIEWED_DATE,
            "reviewedDate.greaterThanOrEqual=" + UPDATED_REVIEWED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByReviewedDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where reviewedDate is less than or equal to
        defaultLotoLabelInformationFiltering(
            "reviewedDate.lessThanOrEqual=" + DEFAULT_REVIEWED_DATE,
            "reviewedDate.lessThanOrEqual=" + SMALLER_REVIEWED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByReviewedDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where reviewedDate is less than
        defaultLotoLabelInformationFiltering(
            "reviewedDate.lessThan=" + UPDATED_REVIEWED_DATE,
            "reviewedDate.lessThan=" + DEFAULT_REVIEWED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByReviewedDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where reviewedDate is greater than
        defaultLotoLabelInformationFiltering(
            "reviewedDate.greaterThan=" + SMALLER_REVIEWED_DATE,
            "reviewedDate.greaterThan=" + DEFAULT_REVIEWED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByProcessCommentIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where processComment equals to
        defaultLotoLabelInformationFiltering(
            "processComment.equals=" + DEFAULT_PROCESS_COMMENT,
            "processComment.equals=" + UPDATED_PROCESS_COMMENT
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByProcessCommentIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where processComment in
        defaultLotoLabelInformationFiltering(
            "processComment.in=" + DEFAULT_PROCESS_COMMENT + "," + UPDATED_PROCESS_COMMENT,
            "processComment.in=" + UPDATED_PROCESS_COMMENT
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByProcessCommentIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where processComment is not null
        defaultLotoLabelInformationFiltering("processComment.specified=true", "processComment.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByProcessCommentContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where processComment contains
        defaultLotoLabelInformationFiltering(
            "processComment.contains=" + DEFAULT_PROCESS_COMMENT,
            "processComment.contains=" + UPDATED_PROCESS_COMMENT
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByProcessCommentNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where processComment does not contain
        defaultLotoLabelInformationFiltering(
            "processComment.doesNotContain=" + UPDATED_PROCESS_COMMENT,
            "processComment.doesNotContain=" + DEFAULT_PROCESS_COMMENT
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByReleasedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where releasedDate equals to
        defaultLotoLabelInformationFiltering(
            "releasedDate.equals=" + DEFAULT_RELEASED_DATE,
            "releasedDate.equals=" + UPDATED_RELEASED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByReleasedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where releasedDate in
        defaultLotoLabelInformationFiltering(
            "releasedDate.in=" + DEFAULT_RELEASED_DATE + "," + UPDATED_RELEASED_DATE,
            "releasedDate.in=" + UPDATED_RELEASED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByReleasedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where releasedDate is not null
        defaultLotoLabelInformationFiltering("releasedDate.specified=true", "releasedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByReleasedDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where releasedDate is greater than or equal to
        defaultLotoLabelInformationFiltering(
            "releasedDate.greaterThanOrEqual=" + DEFAULT_RELEASED_DATE,
            "releasedDate.greaterThanOrEqual=" + UPDATED_RELEASED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByReleasedDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where releasedDate is less than or equal to
        defaultLotoLabelInformationFiltering(
            "releasedDate.lessThanOrEqual=" + DEFAULT_RELEASED_DATE,
            "releasedDate.lessThanOrEqual=" + SMALLER_RELEASED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByReleasedDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where releasedDate is less than
        defaultLotoLabelInformationFiltering(
            "releasedDate.lessThan=" + UPDATED_RELEASED_DATE,
            "releasedDate.lessThan=" + DEFAULT_RELEASED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByReleasedDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where releasedDate is greater than
        defaultLotoLabelInformationFiltering(
            "releasedDate.greaterThan=" + SMALLER_RELEASED_DATE,
            "releasedDate.greaterThan=" + DEFAULT_RELEASED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByVersionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where version equals to
        defaultLotoLabelInformationFiltering("version.equals=" + DEFAULT_VERSION, "version.equals=" + UPDATED_VERSION);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByVersionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where version in
        defaultLotoLabelInformationFiltering("version.in=" + DEFAULT_VERSION + "," + UPDATED_VERSION, "version.in=" + UPDATED_VERSION);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByVersionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where version is not null
        defaultLotoLabelInformationFiltering("version.specified=true", "version.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByVersionIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where version is greater than or equal to
        defaultLotoLabelInformationFiltering(
            "version.greaterThanOrEqual=" + DEFAULT_VERSION,
            "version.greaterThanOrEqual=" + UPDATED_VERSION
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByVersionIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where version is less than or equal to
        defaultLotoLabelInformationFiltering("version.lessThanOrEqual=" + DEFAULT_VERSION, "version.lessThanOrEqual=" + SMALLER_VERSION);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByVersionIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where version is less than
        defaultLotoLabelInformationFiltering("version.lessThan=" + UPDATED_VERSION, "version.lessThan=" + DEFAULT_VERSION);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByVersionIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where version is greater than
        defaultLotoLabelInformationFiltering("version.greaterThan=" + SMALLER_VERSION, "version.greaterThan=" + DEFAULT_VERSION);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where createdBy equals to
        defaultLotoLabelInformationFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where createdBy in
        defaultLotoLabelInformationFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where createdBy is not null
        defaultLotoLabelInformationFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where createdBy contains
        defaultLotoLabelInformationFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where createdBy does not contain
        defaultLotoLabelInformationFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where createdDate equals to
        defaultLotoLabelInformationFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where createdDate in
        defaultLotoLabelInformationFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where createdDate is not null
        defaultLotoLabelInformationFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where lastModifiedBy equals to
        defaultLotoLabelInformationFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where lastModifiedBy in
        defaultLotoLabelInformationFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where lastModifiedBy is not null
        defaultLotoLabelInformationFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where lastModifiedBy contains
        defaultLotoLabelInformationFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where lastModifiedBy does not contain
        defaultLotoLabelInformationFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where lastModifiedDate equals to
        defaultLotoLabelInformationFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where lastModifiedDate in
        defaultLotoLabelInformationFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        // Get all the lotoLabelInformationList where lastModifiedDate is not null
        defaultLotoLabelInformationFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByDevelopedByIsEqualToSomething() throws Exception {
        OrganizationMember developedBy;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);
            developedBy = OrganizationMemberResourceIT.createEntity();
        } else {
            developedBy = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(developedBy);
        em.flush();
        lotoLabelInformation.setDevelopedBy(developedBy);
        lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);
        Long developedById = developedBy.getId();
        // Get all the lotoLabelInformationList where developedBy equals to developedById
        defaultLotoLabelInformationShouldBeFound("developedById.equals=" + developedById);

        // Get all the lotoLabelInformationList where developedBy equals to (developedById + 1)
        defaultLotoLabelInformationShouldNotBeFound("developedById.equals=" + (developedById + 1));
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByReviewedByIsEqualToSomething() throws Exception {
        OrganizationMember reviewedBy;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);
            reviewedBy = OrganizationMemberResourceIT.createEntity();
        } else {
            reviewedBy = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(reviewedBy);
        em.flush();
        lotoLabelInformation.setReviewedBy(reviewedBy);
        lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);
        Long reviewedById = reviewedBy.getId();
        // Get all the lotoLabelInformationList where reviewedBy equals to reviewedById
        defaultLotoLabelInformationShouldBeFound("reviewedById.equals=" + reviewedById);

        // Get all the lotoLabelInformationList where reviewedBy equals to (reviewedById + 1)
        defaultLotoLabelInformationShouldNotBeFound("reviewedById.equals=" + (reviewedById + 1));
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByReleasedByIsEqualToSomething() throws Exception {
        OrganizationMember releasedBy;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);
            releasedBy = OrganizationMemberResourceIT.createEntity();
        } else {
            releasedBy = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(releasedBy);
        em.flush();
        lotoLabelInformation.setReleasedBy(releasedBy);
        lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);
        Long releasedById = releasedBy.getId();
        // Get all the lotoLabelInformationList where releasedBy equals to releasedById
        defaultLotoLabelInformationShouldBeFound("releasedById.equals=" + releasedById);

        // Get all the lotoLabelInformationList where releasedBy equals to (releasedById + 1)
        defaultLotoLabelInformationShouldNotBeFound("releasedById.equals=" + (releasedById + 1));
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByLotoGeneralInformationIsEqualToSomething() throws Exception {
        LotoGeneralInformation lotoGeneralInformation;
        if (TestUtil.findAll(em, LotoGeneralInformation.class).isEmpty()) {
            lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);
            lotoGeneralInformation = LotoGeneralInformationResourceIT.createEntity();
        } else {
            lotoGeneralInformation = TestUtil.findAll(em, LotoGeneralInformation.class).getFirst();
        }
        em.persist(lotoGeneralInformation);
        em.flush();
        lotoLabelInformation.setLotoGeneralInformation(lotoGeneralInformation);
        lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);
        Long lotoGeneralInformationId = lotoGeneralInformation.getId();
        // Get all the lotoLabelInformationList where lotoGeneralInformation equals to lotoGeneralInformationId
        defaultLotoLabelInformationShouldBeFound("lotoGeneralInformationId.equals=" + lotoGeneralInformationId);

        // Get all the lotoLabelInformationList where lotoGeneralInformation equals to (lotoGeneralInformationId + 1)
        defaultLotoLabelInformationShouldNotBeFound("lotoGeneralInformationId.equals=" + (lotoGeneralInformationId + 1));
    }

    @Test
    @Transactional
    void getAllLotoLabelInformationsByLotoHazardousPointIsEqualToSomething() throws Exception {
        LotoHazardousPoint lotoHazardousPoint;
        if (TestUtil.findAll(em, LotoHazardousPoint.class).isEmpty()) {
            lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);
            lotoHazardousPoint = LotoHazardousPointResourceIT.createEntity();
        } else {
            lotoHazardousPoint = TestUtil.findAll(em, LotoHazardousPoint.class).getFirst();
        }
        em.persist(lotoHazardousPoint);
        em.flush();
        lotoLabelInformation.addLotoHazardousPoint(lotoHazardousPoint);
        lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);
        Long lotoHazardousPointId = lotoHazardousPoint.getId();
        // Get all the lotoLabelInformationList where lotoHazardousPoint equals to lotoHazardousPointId
        defaultLotoLabelInformationShouldBeFound("lotoHazardousPointId.equals=" + lotoHazardousPointId);

        // Get all the lotoLabelInformationList where lotoHazardousPoint equals to (lotoHazardousPointId + 1)
        defaultLotoLabelInformationShouldNotBeFound("lotoHazardousPointId.equals=" + (lotoHazardousPointId + 1));
    }

    private void defaultLotoLabelInformationFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultLotoLabelInformationShouldBeFound(shouldBeFound);
        defaultLotoLabelInformationShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultLotoLabelInformationShouldBeFound(String filter) throws Exception {
        restLotoLabelInformationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(lotoLabelInformation.getId().intValue())))
            .andExpect(jsonPath("$.[*].barContent").value(hasItem(DEFAULT_BAR_CONTENT)))
            .andExpect(jsonPath("$.[*].lotoTag").value(hasItem(DEFAULT_LOTO_TAG)))
            .andExpect(jsonPath("$.[*].nextReviewDate").value(hasItem(DEFAULT_NEXT_REVIEW_DATE.toString())))
            .andExpect(jsonPath("$.[*].note").value(hasItem(DEFAULT_NOTE)))
            .andExpect(jsonPath("$.[*].deviceDescription").value(hasItem(DEFAULT_DEVICE_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].location").value(hasItem(DEFAULT_LOCATION)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].developedDate").value(hasItem(sameInstant(DEFAULT_DEVELOPED_DATE))))
            .andExpect(jsonPath("$.[*].reviewedDate").value(hasItem(sameInstant(DEFAULT_REVIEWED_DATE))))
            .andExpect(jsonPath("$.[*].processComment").value(hasItem(DEFAULT_PROCESS_COMMENT)))
            .andExpect(jsonPath("$.[*].releasedDate").value(hasItem(sameInstant(DEFAULT_RELEASED_DATE))))
            .andExpect(jsonPath("$.[*].version").value(hasItem(DEFAULT_VERSION.intValue())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restLotoLabelInformationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultLotoLabelInformationShouldNotBeFound(String filter) throws Exception {
        restLotoLabelInformationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restLotoLabelInformationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingLotoLabelInformation() throws Exception {
        // Get the lotoLabelInformation
        restLotoLabelInformationMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingLotoLabelInformation() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the lotoLabelInformation
        LotoLabelInformation updatedLotoLabelInformation = lotoLabelInformationRepository
            .findById(lotoLabelInformation.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedLotoLabelInformation are not directly saved in db
        em.detach(updatedLotoLabelInformation);
        updatedLotoLabelInformation
            .barContent(UPDATED_BAR_CONTENT)
            .lotoTag(UPDATED_LOTO_TAG)
            .nextReviewDate(UPDATED_NEXT_REVIEW_DATE)
            .note(UPDATED_NOTE)
            .deviceDescription(UPDATED_DEVICE_DESCRIPTION)
            .location(UPDATED_LOCATION)
            .memo(UPDATED_MEMO)
            .status(UPDATED_STATUS)
            .developedDate(UPDATED_DEVELOPED_DATE)
            .reviewedDate(UPDATED_REVIEWED_DATE)
            .processComment(UPDATED_PROCESS_COMMENT)
            .releasedDate(UPDATED_RELEASED_DATE)
            .version(UPDATED_VERSION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        LotoLabelInformationDTO lotoLabelInformationDTO = lotoLabelInformationMapper.toDto(updatedLotoLabelInformation);

        restLotoLabelInformationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, lotoLabelInformationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(lotoLabelInformationDTO))
            )
            .andExpect(status().isOk());

        // Validate the LotoLabelInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedLotoLabelInformationToMatchAllProperties(updatedLotoLabelInformation);
    }

    @Test
    @Transactional
    void putNonExistingLotoLabelInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lotoLabelInformation.setId(longCount.incrementAndGet());

        // Create the LotoLabelInformation
        LotoLabelInformationDTO lotoLabelInformationDTO = lotoLabelInformationMapper.toDto(lotoLabelInformation);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restLotoLabelInformationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, lotoLabelInformationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(lotoLabelInformationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LotoLabelInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchLotoLabelInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lotoLabelInformation.setId(longCount.incrementAndGet());

        // Create the LotoLabelInformation
        LotoLabelInformationDTO lotoLabelInformationDTO = lotoLabelInformationMapper.toDto(lotoLabelInformation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLotoLabelInformationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(lotoLabelInformationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LotoLabelInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamLotoLabelInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lotoLabelInformation.setId(longCount.incrementAndGet());

        // Create the LotoLabelInformation
        LotoLabelInformationDTO lotoLabelInformationDTO = lotoLabelInformationMapper.toDto(lotoLabelInformation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLotoLabelInformationMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(lotoLabelInformationDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the LotoLabelInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateLotoLabelInformationWithPatch() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the lotoLabelInformation using partial update
        LotoLabelInformation partialUpdatedLotoLabelInformation = new LotoLabelInformation();
        partialUpdatedLotoLabelInformation.setId(lotoLabelInformation.getId());

        partialUpdatedLotoLabelInformation
            .barContent(UPDATED_BAR_CONTENT)
            .nextReviewDate(UPDATED_NEXT_REVIEW_DATE)
            .location(UPDATED_LOCATION)
            .memo(UPDATED_MEMO)
            .reviewedDate(UPDATED_REVIEWED_DATE)
            .processComment(UPDATED_PROCESS_COMMENT)
            .version(UPDATED_VERSION)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restLotoLabelInformationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedLotoLabelInformation.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedLotoLabelInformation))
            )
            .andExpect(status().isOk());

        // Validate the LotoLabelInformation in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertLotoLabelInformationUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedLotoLabelInformation, lotoLabelInformation),
            getPersistedLotoLabelInformation(lotoLabelInformation)
        );
    }

    @Test
    @Transactional
    void fullUpdateLotoLabelInformationWithPatch() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the lotoLabelInformation using partial update
        LotoLabelInformation partialUpdatedLotoLabelInformation = new LotoLabelInformation();
        partialUpdatedLotoLabelInformation.setId(lotoLabelInformation.getId());

        partialUpdatedLotoLabelInformation
            .barContent(UPDATED_BAR_CONTENT)
            .lotoTag(UPDATED_LOTO_TAG)
            .nextReviewDate(UPDATED_NEXT_REVIEW_DATE)
            .note(UPDATED_NOTE)
            .deviceDescription(UPDATED_DEVICE_DESCRIPTION)
            .location(UPDATED_LOCATION)
            .memo(UPDATED_MEMO)
            .status(UPDATED_STATUS)
            .developedDate(UPDATED_DEVELOPED_DATE)
            .reviewedDate(UPDATED_REVIEWED_DATE)
            .processComment(UPDATED_PROCESS_COMMENT)
            .releasedDate(UPDATED_RELEASED_DATE)
            .version(UPDATED_VERSION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restLotoLabelInformationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedLotoLabelInformation.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedLotoLabelInformation))
            )
            .andExpect(status().isOk());

        // Validate the LotoLabelInformation in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertLotoLabelInformationUpdatableFieldsEquals(
            partialUpdatedLotoLabelInformation,
            getPersistedLotoLabelInformation(partialUpdatedLotoLabelInformation)
        );
    }

    @Test
    @Transactional
    void patchNonExistingLotoLabelInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lotoLabelInformation.setId(longCount.incrementAndGet());

        // Create the LotoLabelInformation
        LotoLabelInformationDTO lotoLabelInformationDTO = lotoLabelInformationMapper.toDto(lotoLabelInformation);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restLotoLabelInformationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, lotoLabelInformationDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(lotoLabelInformationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LotoLabelInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchLotoLabelInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lotoLabelInformation.setId(longCount.incrementAndGet());

        // Create the LotoLabelInformation
        LotoLabelInformationDTO lotoLabelInformationDTO = lotoLabelInformationMapper.toDto(lotoLabelInformation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLotoLabelInformationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(lotoLabelInformationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LotoLabelInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamLotoLabelInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lotoLabelInformation.setId(longCount.incrementAndGet());

        // Create the LotoLabelInformation
        LotoLabelInformationDTO lotoLabelInformationDTO = lotoLabelInformationMapper.toDto(lotoLabelInformation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLotoLabelInformationMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(lotoLabelInformationDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the LotoLabelInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteLotoLabelInformation() throws Exception {
        // Initialize the database
        insertedLotoLabelInformation = lotoLabelInformationRepository.saveAndFlush(lotoLabelInformation);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the lotoLabelInformation
        restLotoLabelInformationMockMvc
            .perform(delete(ENTITY_API_URL_ID, lotoLabelInformation.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return lotoLabelInformationRepository.count();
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

    protected LotoLabelInformation getPersistedLotoLabelInformation(LotoLabelInformation lotoLabelInformation) {
        return lotoLabelInformationRepository.findById(lotoLabelInformation.getId()).orElseThrow();
    }

    protected void assertPersistedLotoLabelInformationToMatchAllProperties(LotoLabelInformation expectedLotoLabelInformation) {
        assertLotoLabelInformationAllPropertiesEquals(
            expectedLotoLabelInformation,
            getPersistedLotoLabelInformation(expectedLotoLabelInformation)
        );
    }

    protected void assertPersistedLotoLabelInformationToMatchUpdatableProperties(LotoLabelInformation expectedLotoLabelInformation) {
        assertLotoLabelInformationAllUpdatablePropertiesEquals(
            expectedLotoLabelInformation,
            getPersistedLotoLabelInformation(expectedLotoLabelInformation)
        );
    }
}
