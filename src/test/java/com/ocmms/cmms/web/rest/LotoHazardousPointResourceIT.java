package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.LotoHazardousPointAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.LotoHazardousPoint;
import com.ocmms.cmms.domain.LotoLabelInformation;
import com.ocmms.cmms.domain.LotoPotentialHazardous;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.enumeration.LotoStatus;
import com.ocmms.cmms.repository.LotoHazardousPointRepository;
import com.ocmms.cmms.service.LotoHazardousPointService;
import com.ocmms.cmms.service.dto.LotoHazardousPointDTO;
import com.ocmms.cmms.service.mapper.LotoHazardousPointMapper;
import jakarta.persistence.EntityManager;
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
 * Integration tests for the {@link LotoHazardousPointResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class LotoHazardousPointResourceIT {

    private static final String DEFAULT_LOCATION = "AAAAAAAAAA";
    private static final String UPDATED_LOCATION = "BBBBBBBBBB";

    private static final String DEFAULT_METHOD = "AAAAAAAAAA";
    private static final String UPDATED_METHOD = "BBBBBBBBBB";

    private static final String DEFAULT_NOTE = "AAAAAAAAAA";
    private static final String UPDATED_NOTE = "BBBBBBBBBB";

    private static final String DEFAULT_POINT_TAG = "AAAAAAAAAA";
    private static final String UPDATED_POINT_TAG = "BBBBBBBBBB";

    private static final String DEFAULT_VERIFICATION = "AAAAAAAAAA";
    private static final String UPDATED_VERIFICATION = "BBBBBBBBBB";

    private static final String DEFAULT_ENERGY_DIMENSION = "AAAAAAAAAA";
    private static final String UPDATED_ENERGY_DIMENSION = "BBBBBBBBBB";

    private static final String DEFAULT_ENERGY_RELEASE = "AAAAAAAAAA";
    private static final String UPDATED_ENERGY_RELEASE = "BBBBBBBBBB";

    private static final LotoStatus DEFAULT_STATUS = LotoStatus.DRAFT;
    private static final LotoStatus UPDATED_STATUS = LotoStatus.REVIEWING;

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

    private static final String ENTITY_API_URL = "/api/loto-hazardous-points";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private LotoHazardousPointRepository lotoHazardousPointRepository;

    @Mock
    private LotoHazardousPointRepository lotoHazardousPointRepositoryMock;

    @Autowired
    private LotoHazardousPointMapper lotoHazardousPointMapper;

    @Mock
    private LotoHazardousPointService lotoHazardousPointServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restLotoHazardousPointMockMvc;

    private LotoHazardousPoint lotoHazardousPoint;

    private LotoHazardousPoint insertedLotoHazardousPoint;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static LotoHazardousPoint createEntity() {
        return new LotoHazardousPoint()
            .location(DEFAULT_LOCATION)
            .method(DEFAULT_METHOD)
            .note(DEFAULT_NOTE)
            .pointTag(DEFAULT_POINT_TAG)
            .verification(DEFAULT_VERIFICATION)
            .energyDimension(DEFAULT_ENERGY_DIMENSION)
            .energyRelease(DEFAULT_ENERGY_RELEASE)
            .status(DEFAULT_STATUS)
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
    public static LotoHazardousPoint createUpdatedEntity() {
        return new LotoHazardousPoint()
            .location(UPDATED_LOCATION)
            .method(UPDATED_METHOD)
            .note(UPDATED_NOTE)
            .pointTag(UPDATED_POINT_TAG)
            .verification(UPDATED_VERIFICATION)
            .energyDimension(UPDATED_ENERGY_DIMENSION)
            .energyRelease(UPDATED_ENERGY_RELEASE)
            .status(UPDATED_STATUS)
            .version(UPDATED_VERSION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        lotoHazardousPoint = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedLotoHazardousPoint != null) {
            lotoHazardousPointRepository.delete(insertedLotoHazardousPoint);
            insertedLotoHazardousPoint = null;
        }
    }

    @Test
    @Transactional
    void createLotoHazardousPoint() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the LotoHazardousPoint
        LotoHazardousPointDTO lotoHazardousPointDTO = lotoHazardousPointMapper.toDto(lotoHazardousPoint);
        var returnedLotoHazardousPointDTO = om.readValue(
            restLotoHazardousPointMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(lotoHazardousPointDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            LotoHazardousPointDTO.class
        );

        // Validate the LotoHazardousPoint in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedLotoHazardousPoint = lotoHazardousPointMapper.toEntity(returnedLotoHazardousPointDTO);
        assertLotoHazardousPointUpdatableFieldsEquals(
            returnedLotoHazardousPoint,
            getPersistedLotoHazardousPoint(returnedLotoHazardousPoint)
        );

        insertedLotoHazardousPoint = returnedLotoHazardousPoint;
    }

    @Test
    @Transactional
    void createLotoHazardousPointWithExistingId() throws Exception {
        // Create the LotoHazardousPoint with an existing ID
        lotoHazardousPoint.setId(1L);
        LotoHazardousPointDTO lotoHazardousPointDTO = lotoHazardousPointMapper.toDto(lotoHazardousPoint);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restLotoHazardousPointMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(lotoHazardousPointDTO)))
            .andExpect(status().isBadRequest());

        // Validate the LotoHazardousPoint in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllLotoHazardousPoints() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList
        restLotoHazardousPointMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(lotoHazardousPoint.getId().intValue())))
            .andExpect(jsonPath("$.[*].location").value(hasItem(DEFAULT_LOCATION)))
            .andExpect(jsonPath("$.[*].method").value(hasItem(DEFAULT_METHOD)))
            .andExpect(jsonPath("$.[*].note").value(hasItem(DEFAULT_NOTE)))
            .andExpect(jsonPath("$.[*].pointTag").value(hasItem(DEFAULT_POINT_TAG)))
            .andExpect(jsonPath("$.[*].verification").value(hasItem(DEFAULT_VERIFICATION)))
            .andExpect(jsonPath("$.[*].energyDimension").value(hasItem(DEFAULT_ENERGY_DIMENSION)))
            .andExpect(jsonPath("$.[*].energyRelease").value(hasItem(DEFAULT_ENERGY_RELEASE)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].version").value(hasItem(DEFAULT_VERSION.intValue())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllLotoHazardousPointsWithEagerRelationshipsIsEnabled() throws Exception {
        when(lotoHazardousPointServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restLotoHazardousPointMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(lotoHazardousPointServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllLotoHazardousPointsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(lotoHazardousPointServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restLotoHazardousPointMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(lotoHazardousPointRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getLotoHazardousPoint() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get the lotoHazardousPoint
        restLotoHazardousPointMockMvc
            .perform(get(ENTITY_API_URL_ID, lotoHazardousPoint.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(lotoHazardousPoint.getId().intValue()))
            .andExpect(jsonPath("$.location").value(DEFAULT_LOCATION))
            .andExpect(jsonPath("$.method").value(DEFAULT_METHOD))
            .andExpect(jsonPath("$.note").value(DEFAULT_NOTE))
            .andExpect(jsonPath("$.pointTag").value(DEFAULT_POINT_TAG))
            .andExpect(jsonPath("$.verification").value(DEFAULT_VERIFICATION))
            .andExpect(jsonPath("$.energyDimension").value(DEFAULT_ENERGY_DIMENSION))
            .andExpect(jsonPath("$.energyRelease").value(DEFAULT_ENERGY_RELEASE))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.version").value(DEFAULT_VERSION.intValue()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getLotoHazardousPointsByIdFiltering() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        Long id = lotoHazardousPoint.getId();

        defaultLotoHazardousPointFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultLotoHazardousPointFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultLotoHazardousPointFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByLocationIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where location equals to
        defaultLotoHazardousPointFiltering("location.equals=" + DEFAULT_LOCATION, "location.equals=" + UPDATED_LOCATION);
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByLocationIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where location in
        defaultLotoHazardousPointFiltering("location.in=" + DEFAULT_LOCATION + "," + UPDATED_LOCATION, "location.in=" + UPDATED_LOCATION);
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByLocationIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where location is not null
        defaultLotoHazardousPointFiltering("location.specified=true", "location.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByLocationContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where location contains
        defaultLotoHazardousPointFiltering("location.contains=" + DEFAULT_LOCATION, "location.contains=" + UPDATED_LOCATION);
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByLocationNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where location does not contain
        defaultLotoHazardousPointFiltering("location.doesNotContain=" + UPDATED_LOCATION, "location.doesNotContain=" + DEFAULT_LOCATION);
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByMethodIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where method equals to
        defaultLotoHazardousPointFiltering("method.equals=" + DEFAULT_METHOD, "method.equals=" + UPDATED_METHOD);
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByMethodIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where method in
        defaultLotoHazardousPointFiltering("method.in=" + DEFAULT_METHOD + "," + UPDATED_METHOD, "method.in=" + UPDATED_METHOD);
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByMethodIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where method is not null
        defaultLotoHazardousPointFiltering("method.specified=true", "method.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByMethodContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where method contains
        defaultLotoHazardousPointFiltering("method.contains=" + DEFAULT_METHOD, "method.contains=" + UPDATED_METHOD);
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByMethodNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where method does not contain
        defaultLotoHazardousPointFiltering("method.doesNotContain=" + UPDATED_METHOD, "method.doesNotContain=" + DEFAULT_METHOD);
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByNoteIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where note equals to
        defaultLotoHazardousPointFiltering("note.equals=" + DEFAULT_NOTE, "note.equals=" + UPDATED_NOTE);
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByNoteIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where note in
        defaultLotoHazardousPointFiltering("note.in=" + DEFAULT_NOTE + "," + UPDATED_NOTE, "note.in=" + UPDATED_NOTE);
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByNoteIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where note is not null
        defaultLotoHazardousPointFiltering("note.specified=true", "note.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByNoteContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where note contains
        defaultLotoHazardousPointFiltering("note.contains=" + DEFAULT_NOTE, "note.contains=" + UPDATED_NOTE);
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByNoteNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where note does not contain
        defaultLotoHazardousPointFiltering("note.doesNotContain=" + UPDATED_NOTE, "note.doesNotContain=" + DEFAULT_NOTE);
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByPointTagIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where pointTag equals to
        defaultLotoHazardousPointFiltering("pointTag.equals=" + DEFAULT_POINT_TAG, "pointTag.equals=" + UPDATED_POINT_TAG);
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByPointTagIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where pointTag in
        defaultLotoHazardousPointFiltering(
            "pointTag.in=" + DEFAULT_POINT_TAG + "," + UPDATED_POINT_TAG,
            "pointTag.in=" + UPDATED_POINT_TAG
        );
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByPointTagIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where pointTag is not null
        defaultLotoHazardousPointFiltering("pointTag.specified=true", "pointTag.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByPointTagContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where pointTag contains
        defaultLotoHazardousPointFiltering("pointTag.contains=" + DEFAULT_POINT_TAG, "pointTag.contains=" + UPDATED_POINT_TAG);
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByPointTagNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where pointTag does not contain
        defaultLotoHazardousPointFiltering("pointTag.doesNotContain=" + UPDATED_POINT_TAG, "pointTag.doesNotContain=" + DEFAULT_POINT_TAG);
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByVerificationIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where verification equals to
        defaultLotoHazardousPointFiltering("verification.equals=" + DEFAULT_VERIFICATION, "verification.equals=" + UPDATED_VERIFICATION);
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByVerificationIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where verification in
        defaultLotoHazardousPointFiltering(
            "verification.in=" + DEFAULT_VERIFICATION + "," + UPDATED_VERIFICATION,
            "verification.in=" + UPDATED_VERIFICATION
        );
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByVerificationIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where verification is not null
        defaultLotoHazardousPointFiltering("verification.specified=true", "verification.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByVerificationContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where verification contains
        defaultLotoHazardousPointFiltering(
            "verification.contains=" + DEFAULT_VERIFICATION,
            "verification.contains=" + UPDATED_VERIFICATION
        );
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByVerificationNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where verification does not contain
        defaultLotoHazardousPointFiltering(
            "verification.doesNotContain=" + UPDATED_VERIFICATION,
            "verification.doesNotContain=" + DEFAULT_VERIFICATION
        );
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByEnergyDimensionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where energyDimension equals to
        defaultLotoHazardousPointFiltering(
            "energyDimension.equals=" + DEFAULT_ENERGY_DIMENSION,
            "energyDimension.equals=" + UPDATED_ENERGY_DIMENSION
        );
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByEnergyDimensionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where energyDimension in
        defaultLotoHazardousPointFiltering(
            "energyDimension.in=" + DEFAULT_ENERGY_DIMENSION + "," + UPDATED_ENERGY_DIMENSION,
            "energyDimension.in=" + UPDATED_ENERGY_DIMENSION
        );
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByEnergyDimensionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where energyDimension is not null
        defaultLotoHazardousPointFiltering("energyDimension.specified=true", "energyDimension.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByEnergyDimensionContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where energyDimension contains
        defaultLotoHazardousPointFiltering(
            "energyDimension.contains=" + DEFAULT_ENERGY_DIMENSION,
            "energyDimension.contains=" + UPDATED_ENERGY_DIMENSION
        );
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByEnergyDimensionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where energyDimension does not contain
        defaultLotoHazardousPointFiltering(
            "energyDimension.doesNotContain=" + UPDATED_ENERGY_DIMENSION,
            "energyDimension.doesNotContain=" + DEFAULT_ENERGY_DIMENSION
        );
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByEnergyReleaseIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where energyRelease equals to
        defaultLotoHazardousPointFiltering(
            "energyRelease.equals=" + DEFAULT_ENERGY_RELEASE,
            "energyRelease.equals=" + UPDATED_ENERGY_RELEASE
        );
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByEnergyReleaseIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where energyRelease in
        defaultLotoHazardousPointFiltering(
            "energyRelease.in=" + DEFAULT_ENERGY_RELEASE + "," + UPDATED_ENERGY_RELEASE,
            "energyRelease.in=" + UPDATED_ENERGY_RELEASE
        );
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByEnergyReleaseIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where energyRelease is not null
        defaultLotoHazardousPointFiltering("energyRelease.specified=true", "energyRelease.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByEnergyReleaseContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where energyRelease contains
        defaultLotoHazardousPointFiltering(
            "energyRelease.contains=" + DEFAULT_ENERGY_RELEASE,
            "energyRelease.contains=" + UPDATED_ENERGY_RELEASE
        );
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByEnergyReleaseNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where energyRelease does not contain
        defaultLotoHazardousPointFiltering(
            "energyRelease.doesNotContain=" + UPDATED_ENERGY_RELEASE,
            "energyRelease.doesNotContain=" + DEFAULT_ENERGY_RELEASE
        );
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where status equals to
        defaultLotoHazardousPointFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where status in
        defaultLotoHazardousPointFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where status is not null
        defaultLotoHazardousPointFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByVersionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where version equals to
        defaultLotoHazardousPointFiltering("version.equals=" + DEFAULT_VERSION, "version.equals=" + UPDATED_VERSION);
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByVersionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where version in
        defaultLotoHazardousPointFiltering("version.in=" + DEFAULT_VERSION + "," + UPDATED_VERSION, "version.in=" + UPDATED_VERSION);
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByVersionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where version is not null
        defaultLotoHazardousPointFiltering("version.specified=true", "version.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByVersionIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where version is greater than or equal to
        defaultLotoHazardousPointFiltering(
            "version.greaterThanOrEqual=" + DEFAULT_VERSION,
            "version.greaterThanOrEqual=" + UPDATED_VERSION
        );
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByVersionIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where version is less than or equal to
        defaultLotoHazardousPointFiltering("version.lessThanOrEqual=" + DEFAULT_VERSION, "version.lessThanOrEqual=" + SMALLER_VERSION);
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByVersionIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where version is less than
        defaultLotoHazardousPointFiltering("version.lessThan=" + UPDATED_VERSION, "version.lessThan=" + DEFAULT_VERSION);
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByVersionIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where version is greater than
        defaultLotoHazardousPointFiltering("version.greaterThan=" + SMALLER_VERSION, "version.greaterThan=" + DEFAULT_VERSION);
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where createdBy equals to
        defaultLotoHazardousPointFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where createdBy in
        defaultLotoHazardousPointFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where createdBy is not null
        defaultLotoHazardousPointFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where createdBy contains
        defaultLotoHazardousPointFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where createdBy does not contain
        defaultLotoHazardousPointFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where createdDate equals to
        defaultLotoHazardousPointFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where createdDate in
        defaultLotoHazardousPointFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where createdDate is not null
        defaultLotoHazardousPointFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where lastModifiedBy equals to
        defaultLotoHazardousPointFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where lastModifiedBy in
        defaultLotoHazardousPointFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where lastModifiedBy is not null
        defaultLotoHazardousPointFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where lastModifiedBy contains
        defaultLotoHazardousPointFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where lastModifiedBy does not contain
        defaultLotoHazardousPointFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where lastModifiedDate equals to
        defaultLotoHazardousPointFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where lastModifiedDate in
        defaultLotoHazardousPointFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        // Get all the lotoHazardousPointList where lastModifiedDate is not null
        defaultLotoHazardousPointFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByLotoPotentialHazardousIsEqualToSomething() throws Exception {
        LotoPotentialHazardous lotoPotentialHazardous;
        if (TestUtil.findAll(em, LotoPotentialHazardous.class).isEmpty()) {
            lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);
            lotoPotentialHazardous = LotoPotentialHazardousResourceIT.createEntity();
        } else {
            lotoPotentialHazardous = TestUtil.findAll(em, LotoPotentialHazardous.class).getFirst();
        }
        em.persist(lotoPotentialHazardous);
        em.flush();
        lotoHazardousPoint.setLotoPotentialHazardous(lotoPotentialHazardous);
        lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);
        Long lotoPotentialHazardousId = lotoPotentialHazardous.getId();
        // Get all the lotoHazardousPointList where lotoPotentialHazardous equals to lotoPotentialHazardousId
        defaultLotoHazardousPointShouldBeFound("lotoPotentialHazardousId.equals=" + lotoPotentialHazardousId);

        // Get all the lotoHazardousPointList where lotoPotentialHazardous equals to (lotoPotentialHazardousId + 1)
        defaultLotoHazardousPointShouldNotBeFound("lotoPotentialHazardousId.equals=" + (lotoPotentialHazardousId + 1));
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByDevelopedByIsEqualToSomething() throws Exception {
        OrganizationMember developedBy;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);
            developedBy = OrganizationMemberResourceIT.createEntity();
        } else {
            developedBy = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(developedBy);
        em.flush();
        lotoHazardousPoint.setDevelopedBy(developedBy);
        lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);
        Long developedById = developedBy.getId();
        // Get all the lotoHazardousPointList where developedBy equals to developedById
        defaultLotoHazardousPointShouldBeFound("developedById.equals=" + developedById);

        // Get all the lotoHazardousPointList where developedBy equals to (developedById + 1)
        defaultLotoHazardousPointShouldNotBeFound("developedById.equals=" + (developedById + 1));
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByReviewedByIsEqualToSomething() throws Exception {
        OrganizationMember reviewedBy;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);
            reviewedBy = OrganizationMemberResourceIT.createEntity();
        } else {
            reviewedBy = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(reviewedBy);
        em.flush();
        lotoHazardousPoint.setReviewedBy(reviewedBy);
        lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);
        Long reviewedById = reviewedBy.getId();
        // Get all the lotoHazardousPointList where reviewedBy equals to reviewedById
        defaultLotoHazardousPointShouldBeFound("reviewedById.equals=" + reviewedById);

        // Get all the lotoHazardousPointList where reviewedBy equals to (reviewedById + 1)
        defaultLotoHazardousPointShouldNotBeFound("reviewedById.equals=" + (reviewedById + 1));
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByReleasedByIsEqualToSomething() throws Exception {
        OrganizationMember releasedBy;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);
            releasedBy = OrganizationMemberResourceIT.createEntity();
        } else {
            releasedBy = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(releasedBy);
        em.flush();
        lotoHazardousPoint.setReleasedBy(releasedBy);
        lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);
        Long releasedById = releasedBy.getId();
        // Get all the lotoHazardousPointList where releasedBy equals to releasedById
        defaultLotoHazardousPointShouldBeFound("releasedById.equals=" + releasedById);

        // Get all the lotoHazardousPointList where releasedBy equals to (releasedById + 1)
        defaultLotoHazardousPointShouldNotBeFound("releasedById.equals=" + (releasedById + 1));
    }

    @Test
    @Transactional
    void getAllLotoHazardousPointsByLotoLabelInformationIsEqualToSomething() throws Exception {
        LotoLabelInformation lotoLabelInformation;
        if (TestUtil.findAll(em, LotoLabelInformation.class).isEmpty()) {
            lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);
            lotoLabelInformation = LotoLabelInformationResourceIT.createEntity();
        } else {
            lotoLabelInformation = TestUtil.findAll(em, LotoLabelInformation.class).getFirst();
        }
        em.persist(lotoLabelInformation);
        em.flush();
        lotoHazardousPoint.addLotoLabelInformation(lotoLabelInformation);
        lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);
        Long lotoLabelInformationId = lotoLabelInformation.getId();
        // Get all the lotoHazardousPointList where lotoLabelInformation equals to lotoLabelInformationId
        defaultLotoHazardousPointShouldBeFound("lotoLabelInformationId.equals=" + lotoLabelInformationId);

        // Get all the lotoHazardousPointList where lotoLabelInformation equals to (lotoLabelInformationId + 1)
        defaultLotoHazardousPointShouldNotBeFound("lotoLabelInformationId.equals=" + (lotoLabelInformationId + 1));
    }

    private void defaultLotoHazardousPointFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultLotoHazardousPointShouldBeFound(shouldBeFound);
        defaultLotoHazardousPointShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultLotoHazardousPointShouldBeFound(String filter) throws Exception {
        restLotoHazardousPointMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(lotoHazardousPoint.getId().intValue())))
            .andExpect(jsonPath("$.[*].location").value(hasItem(DEFAULT_LOCATION)))
            .andExpect(jsonPath("$.[*].method").value(hasItem(DEFAULT_METHOD)))
            .andExpect(jsonPath("$.[*].note").value(hasItem(DEFAULT_NOTE)))
            .andExpect(jsonPath("$.[*].pointTag").value(hasItem(DEFAULT_POINT_TAG)))
            .andExpect(jsonPath("$.[*].verification").value(hasItem(DEFAULT_VERIFICATION)))
            .andExpect(jsonPath("$.[*].energyDimension").value(hasItem(DEFAULT_ENERGY_DIMENSION)))
            .andExpect(jsonPath("$.[*].energyRelease").value(hasItem(DEFAULT_ENERGY_RELEASE)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].version").value(hasItem(DEFAULT_VERSION.intValue())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restLotoHazardousPointMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultLotoHazardousPointShouldNotBeFound(String filter) throws Exception {
        restLotoHazardousPointMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restLotoHazardousPointMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingLotoHazardousPoint() throws Exception {
        // Get the lotoHazardousPoint
        restLotoHazardousPointMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingLotoHazardousPoint() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the lotoHazardousPoint
        LotoHazardousPoint updatedLotoHazardousPoint = lotoHazardousPointRepository.findById(lotoHazardousPoint.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedLotoHazardousPoint are not directly saved in db
        em.detach(updatedLotoHazardousPoint);
        updatedLotoHazardousPoint
            .location(UPDATED_LOCATION)
            .method(UPDATED_METHOD)
            .note(UPDATED_NOTE)
            .pointTag(UPDATED_POINT_TAG)
            .verification(UPDATED_VERIFICATION)
            .energyDimension(UPDATED_ENERGY_DIMENSION)
            .energyRelease(UPDATED_ENERGY_RELEASE)
            .status(UPDATED_STATUS)
            .version(UPDATED_VERSION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        LotoHazardousPointDTO lotoHazardousPointDTO = lotoHazardousPointMapper.toDto(updatedLotoHazardousPoint);

        restLotoHazardousPointMockMvc
            .perform(
                put(ENTITY_API_URL_ID, lotoHazardousPointDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(lotoHazardousPointDTO))
            )
            .andExpect(status().isOk());

        // Validate the LotoHazardousPoint in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedLotoHazardousPointToMatchAllProperties(updatedLotoHazardousPoint);
    }

    @Test
    @Transactional
    void putNonExistingLotoHazardousPoint() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lotoHazardousPoint.setId(longCount.incrementAndGet());

        // Create the LotoHazardousPoint
        LotoHazardousPointDTO lotoHazardousPointDTO = lotoHazardousPointMapper.toDto(lotoHazardousPoint);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restLotoHazardousPointMockMvc
            .perform(
                put(ENTITY_API_URL_ID, lotoHazardousPointDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(lotoHazardousPointDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LotoHazardousPoint in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchLotoHazardousPoint() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lotoHazardousPoint.setId(longCount.incrementAndGet());

        // Create the LotoHazardousPoint
        LotoHazardousPointDTO lotoHazardousPointDTO = lotoHazardousPointMapper.toDto(lotoHazardousPoint);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLotoHazardousPointMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(lotoHazardousPointDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LotoHazardousPoint in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamLotoHazardousPoint() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lotoHazardousPoint.setId(longCount.incrementAndGet());

        // Create the LotoHazardousPoint
        LotoHazardousPointDTO lotoHazardousPointDTO = lotoHazardousPointMapper.toDto(lotoHazardousPoint);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLotoHazardousPointMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(lotoHazardousPointDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the LotoHazardousPoint in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateLotoHazardousPointWithPatch() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the lotoHazardousPoint using partial update
        LotoHazardousPoint partialUpdatedLotoHazardousPoint = new LotoHazardousPoint();
        partialUpdatedLotoHazardousPoint.setId(lotoHazardousPoint.getId());

        partialUpdatedLotoHazardousPoint
            .method(UPDATED_METHOD)
            .note(UPDATED_NOTE)
            .energyRelease(UPDATED_ENERGY_RELEASE)
            .status(UPDATED_STATUS)
            .version(UPDATED_VERSION)
            .createdDate(UPDATED_CREATED_DATE);

        restLotoHazardousPointMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedLotoHazardousPoint.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedLotoHazardousPoint))
            )
            .andExpect(status().isOk());

        // Validate the LotoHazardousPoint in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertLotoHazardousPointUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedLotoHazardousPoint, lotoHazardousPoint),
            getPersistedLotoHazardousPoint(lotoHazardousPoint)
        );
    }

    @Test
    @Transactional
    void fullUpdateLotoHazardousPointWithPatch() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the lotoHazardousPoint using partial update
        LotoHazardousPoint partialUpdatedLotoHazardousPoint = new LotoHazardousPoint();
        partialUpdatedLotoHazardousPoint.setId(lotoHazardousPoint.getId());

        partialUpdatedLotoHazardousPoint
            .location(UPDATED_LOCATION)
            .method(UPDATED_METHOD)
            .note(UPDATED_NOTE)
            .pointTag(UPDATED_POINT_TAG)
            .verification(UPDATED_VERIFICATION)
            .energyDimension(UPDATED_ENERGY_DIMENSION)
            .energyRelease(UPDATED_ENERGY_RELEASE)
            .status(UPDATED_STATUS)
            .version(UPDATED_VERSION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restLotoHazardousPointMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedLotoHazardousPoint.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedLotoHazardousPoint))
            )
            .andExpect(status().isOk());

        // Validate the LotoHazardousPoint in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertLotoHazardousPointUpdatableFieldsEquals(
            partialUpdatedLotoHazardousPoint,
            getPersistedLotoHazardousPoint(partialUpdatedLotoHazardousPoint)
        );
    }

    @Test
    @Transactional
    void patchNonExistingLotoHazardousPoint() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lotoHazardousPoint.setId(longCount.incrementAndGet());

        // Create the LotoHazardousPoint
        LotoHazardousPointDTO lotoHazardousPointDTO = lotoHazardousPointMapper.toDto(lotoHazardousPoint);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restLotoHazardousPointMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, lotoHazardousPointDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(lotoHazardousPointDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LotoHazardousPoint in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchLotoHazardousPoint() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lotoHazardousPoint.setId(longCount.incrementAndGet());

        // Create the LotoHazardousPoint
        LotoHazardousPointDTO lotoHazardousPointDTO = lotoHazardousPointMapper.toDto(lotoHazardousPoint);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLotoHazardousPointMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(lotoHazardousPointDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LotoHazardousPoint in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamLotoHazardousPoint() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lotoHazardousPoint.setId(longCount.incrementAndGet());

        // Create the LotoHazardousPoint
        LotoHazardousPointDTO lotoHazardousPointDTO = lotoHazardousPointMapper.toDto(lotoHazardousPoint);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLotoHazardousPointMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(lotoHazardousPointDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the LotoHazardousPoint in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteLotoHazardousPoint() throws Exception {
        // Initialize the database
        insertedLotoHazardousPoint = lotoHazardousPointRepository.saveAndFlush(lotoHazardousPoint);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the lotoHazardousPoint
        restLotoHazardousPointMockMvc
            .perform(delete(ENTITY_API_URL_ID, lotoHazardousPoint.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return lotoHazardousPointRepository.count();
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

    protected LotoHazardousPoint getPersistedLotoHazardousPoint(LotoHazardousPoint lotoHazardousPoint) {
        return lotoHazardousPointRepository.findById(lotoHazardousPoint.getId()).orElseThrow();
    }

    protected void assertPersistedLotoHazardousPointToMatchAllProperties(LotoHazardousPoint expectedLotoHazardousPoint) {
        assertLotoHazardousPointAllPropertiesEquals(expectedLotoHazardousPoint, getPersistedLotoHazardousPoint(expectedLotoHazardousPoint));
    }

    protected void assertPersistedLotoHazardousPointToMatchUpdatableProperties(LotoHazardousPoint expectedLotoHazardousPoint) {
        assertLotoHazardousPointAllUpdatablePropertiesEquals(
            expectedLotoHazardousPoint,
            getPersistedLotoHazardousPoint(expectedLotoHazardousPoint)
        );
    }
}
