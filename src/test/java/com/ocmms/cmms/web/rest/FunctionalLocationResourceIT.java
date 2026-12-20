package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.FunctionalLocationAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.AbcIndicator;
import com.ocmms.cmms.domain.FunctionalLocation;
import com.ocmms.cmms.domain.FunctionalLocation;
import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.PlantLocation;
import com.ocmms.cmms.domain.PlantSection;
import com.ocmms.cmms.domain.WorkTask;
import com.ocmms.cmms.repository.FunctionalLocationRepository;
import com.ocmms.cmms.service.FunctionalLocationService;
import com.ocmms.cmms.service.dto.FunctionalLocationDTO;
import com.ocmms.cmms.service.mapper.FunctionalLocationMapper;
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
 * Integration tests for the {@link FunctionalLocationResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class FunctionalLocationResourceIT {

    private static final Boolean DEFAULT_ROOT = false;
    private static final Boolean UPDATED_ROOT = true;

    private static final String DEFAULT_TAG = "AAAAAAAAAA";
    private static final String UPDATED_TAG = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_MEMO = "AAAAAAAAAA";
    private static final String UPDATED_MEMO = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/functional-locations";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private FunctionalLocationRepository functionalLocationRepository;

    @Mock
    private FunctionalLocationRepository functionalLocationRepositoryMock;

    @Autowired
    private FunctionalLocationMapper functionalLocationMapper;

    @Mock
    private FunctionalLocationService functionalLocationServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restFunctionalLocationMockMvc;

    private FunctionalLocation functionalLocation;

    private FunctionalLocation insertedFunctionalLocation;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FunctionalLocation createEntity() {
        return new FunctionalLocation()
            .root(DEFAULT_ROOT)
            .tag(DEFAULT_TAG)
            .description(DEFAULT_DESCRIPTION)
            .memo(DEFAULT_MEMO)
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
    public static FunctionalLocation createUpdatedEntity() {
        return new FunctionalLocation()
            .root(UPDATED_ROOT)
            .tag(UPDATED_TAG)
            .description(UPDATED_DESCRIPTION)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        functionalLocation = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedFunctionalLocation != null) {
            functionalLocationRepository.delete(insertedFunctionalLocation);
            insertedFunctionalLocation = null;
        }
    }

    @Test
    @Transactional
    void createFunctionalLocation() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the FunctionalLocation
        FunctionalLocationDTO functionalLocationDTO = functionalLocationMapper.toDto(functionalLocation);
        var returnedFunctionalLocationDTO = om.readValue(
            restFunctionalLocationMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(functionalLocationDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            FunctionalLocationDTO.class
        );

        // Validate the FunctionalLocation in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedFunctionalLocation = functionalLocationMapper.toEntity(returnedFunctionalLocationDTO);
        assertFunctionalLocationUpdatableFieldsEquals(
            returnedFunctionalLocation,
            getPersistedFunctionalLocation(returnedFunctionalLocation)
        );

        insertedFunctionalLocation = returnedFunctionalLocation;
    }

    @Test
    @Transactional
    void createFunctionalLocationWithExistingId() throws Exception {
        // Create the FunctionalLocation with an existing ID
        functionalLocation.setId(1L);
        FunctionalLocationDTO functionalLocationDTO = functionalLocationMapper.toDto(functionalLocation);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restFunctionalLocationMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(functionalLocationDTO)))
            .andExpect(status().isBadRequest());

        // Validate the FunctionalLocation in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllFunctionalLocations() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList
        restFunctionalLocationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(functionalLocation.getId().intValue())))
            .andExpect(jsonPath("$.[*].root").value(hasItem(DEFAULT_ROOT)))
            .andExpect(jsonPath("$.[*].tag").value(hasItem(DEFAULT_TAG)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllFunctionalLocationsWithEagerRelationshipsIsEnabled() throws Exception {
        when(functionalLocationServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restFunctionalLocationMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(functionalLocationServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllFunctionalLocationsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(functionalLocationServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restFunctionalLocationMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(functionalLocationRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getFunctionalLocation() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get the functionalLocation
        restFunctionalLocationMockMvc
            .perform(get(ENTITY_API_URL_ID, functionalLocation.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(functionalLocation.getId().intValue()))
            .andExpect(jsonPath("$.root").value(DEFAULT_ROOT))
            .andExpect(jsonPath("$.tag").value(DEFAULT_TAG))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getFunctionalLocationsByIdFiltering() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        Long id = functionalLocation.getId();

        defaultFunctionalLocationFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultFunctionalLocationFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultFunctionalLocationFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByRootIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where root equals to
        defaultFunctionalLocationFiltering("root.equals=" + DEFAULT_ROOT, "root.equals=" + UPDATED_ROOT);
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByRootIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where root in
        defaultFunctionalLocationFiltering("root.in=" + DEFAULT_ROOT + "," + UPDATED_ROOT, "root.in=" + UPDATED_ROOT);
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByRootIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where root is not null
        defaultFunctionalLocationFiltering("root.specified=true", "root.specified=false");
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByTagIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where tag equals to
        defaultFunctionalLocationFiltering("tag.equals=" + DEFAULT_TAG, "tag.equals=" + UPDATED_TAG);
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByTagIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where tag in
        defaultFunctionalLocationFiltering("tag.in=" + DEFAULT_TAG + "," + UPDATED_TAG, "tag.in=" + UPDATED_TAG);
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByTagIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where tag is not null
        defaultFunctionalLocationFiltering("tag.specified=true", "tag.specified=false");
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByTagContainsSomething() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where tag contains
        defaultFunctionalLocationFiltering("tag.contains=" + DEFAULT_TAG, "tag.contains=" + UPDATED_TAG);
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByTagNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where tag does not contain
        defaultFunctionalLocationFiltering("tag.doesNotContain=" + UPDATED_TAG, "tag.doesNotContain=" + DEFAULT_TAG);
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where description equals to
        defaultFunctionalLocationFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where description in
        defaultFunctionalLocationFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where description is not null
        defaultFunctionalLocationFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where description contains
        defaultFunctionalLocationFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where description does not contain
        defaultFunctionalLocationFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where memo equals to
        defaultFunctionalLocationFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where memo in
        defaultFunctionalLocationFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where memo is not null
        defaultFunctionalLocationFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where memo contains
        defaultFunctionalLocationFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where memo does not contain
        defaultFunctionalLocationFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where createdBy equals to
        defaultFunctionalLocationFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where createdBy in
        defaultFunctionalLocationFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where createdBy is not null
        defaultFunctionalLocationFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where createdBy contains
        defaultFunctionalLocationFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where createdBy does not contain
        defaultFunctionalLocationFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where createdDate equals to
        defaultFunctionalLocationFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where createdDate in
        defaultFunctionalLocationFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where createdDate is not null
        defaultFunctionalLocationFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where lastModifiedBy equals to
        defaultFunctionalLocationFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where lastModifiedBy in
        defaultFunctionalLocationFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where lastModifiedBy is not null
        defaultFunctionalLocationFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where lastModifiedBy contains
        defaultFunctionalLocationFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where lastModifiedBy does not contain
        defaultFunctionalLocationFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where lastModifiedDate equals to
        defaultFunctionalLocationFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where lastModifiedDate in
        defaultFunctionalLocationFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        // Get all the functionalLocationList where lastModifiedDate is not null
        defaultFunctionalLocationFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByAbcIndicatorIsEqualToSomething() throws Exception {
        AbcIndicator abcIndicator;
        if (TestUtil.findAll(em, AbcIndicator.class).isEmpty()) {
            functionalLocationRepository.saveAndFlush(functionalLocation);
            abcIndicator = AbcIndicatorResourceIT.createEntity();
        } else {
            abcIndicator = TestUtil.findAll(em, AbcIndicator.class).getFirst();
        }
        em.persist(abcIndicator);
        em.flush();
        functionalLocation.setAbcIndicator(abcIndicator);
        functionalLocationRepository.saveAndFlush(functionalLocation);
        Long abcIndicatorId = abcIndicator.getId();
        // Get all the functionalLocationList where abcIndicator equals to abcIndicatorId
        defaultFunctionalLocationShouldBeFound("abcIndicatorId.equals=" + abcIndicatorId);

        // Get all the functionalLocationList where abcIndicator equals to (abcIndicatorId + 1)
        defaultFunctionalLocationShouldNotBeFound("abcIndicatorId.equals=" + (abcIndicatorId + 1));
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByOrganizationIsEqualToSomething() throws Exception {
        Organization organization;
        if (TestUtil.findAll(em, Organization.class).isEmpty()) {
            functionalLocationRepository.saveAndFlush(functionalLocation);
            organization = OrganizationResourceIT.createEntity();
        } else {
            organization = TestUtil.findAll(em, Organization.class).getFirst();
        }
        em.persist(organization);
        em.flush();
        functionalLocation.setOrganization(organization);
        functionalLocationRepository.saveAndFlush(functionalLocation);
        Long organizationId = organization.getId();
        // Get all the functionalLocationList where organization equals to organizationId
        defaultFunctionalLocationShouldBeFound("organizationId.equals=" + organizationId);

        // Get all the functionalLocationList where organization equals to (organizationId + 1)
        defaultFunctionalLocationShouldNotBeFound("organizationId.equals=" + (organizationId + 1));
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByPlantSectionIsEqualToSomething() throws Exception {
        PlantSection plantSection;
        if (TestUtil.findAll(em, PlantSection.class).isEmpty()) {
            functionalLocationRepository.saveAndFlush(functionalLocation);
            plantSection = PlantSectionResourceIT.createEntity();
        } else {
            plantSection = TestUtil.findAll(em, PlantSection.class).getFirst();
        }
        em.persist(plantSection);
        em.flush();
        functionalLocation.setPlantSection(plantSection);
        functionalLocationRepository.saveAndFlush(functionalLocation);
        Long plantSectionId = plantSection.getId();
        // Get all the functionalLocationList where plantSection equals to plantSectionId
        defaultFunctionalLocationShouldBeFound("plantSectionId.equals=" + plantSectionId);

        // Get all the functionalLocationList where plantSection equals to (plantSectionId + 1)
        defaultFunctionalLocationShouldNotBeFound("plantSectionId.equals=" + (plantSectionId + 1));
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByPlantLocationIsEqualToSomething() throws Exception {
        PlantLocation plantLocation;
        if (TestUtil.findAll(em, PlantLocation.class).isEmpty()) {
            functionalLocationRepository.saveAndFlush(functionalLocation);
            plantLocation = PlantLocationResourceIT.createEntity();
        } else {
            plantLocation = TestUtil.findAll(em, PlantLocation.class).getFirst();
        }
        em.persist(plantLocation);
        em.flush();
        functionalLocation.setPlantLocation(plantLocation);
        functionalLocationRepository.saveAndFlush(functionalLocation);
        Long plantLocationId = plantLocation.getId();
        // Get all the functionalLocationList where plantLocation equals to plantLocationId
        defaultFunctionalLocationShouldBeFound("plantLocationId.equals=" + plantLocationId);

        // Get all the functionalLocationList where plantLocation equals to (plantLocationId + 1)
        defaultFunctionalLocationShouldNotBeFound("plantLocationId.equals=" + (plantLocationId + 1));
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByOwnerIsEqualToSomething() throws Exception {
        OrganizationMember owner;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            functionalLocationRepository.saveAndFlush(functionalLocation);
            owner = OrganizationMemberResourceIT.createEntity();
        } else {
            owner = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(owner);
        em.flush();
        functionalLocation.setOwner(owner);
        functionalLocationRepository.saveAndFlush(functionalLocation);
        Long ownerId = owner.getId();
        // Get all the functionalLocationList where owner equals to ownerId
        defaultFunctionalLocationShouldBeFound("ownerId.equals=" + ownerId);

        // Get all the functionalLocationList where owner equals to (ownerId + 1)
        defaultFunctionalLocationShouldNotBeFound("ownerId.equals=" + (ownerId + 1));
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByParentLocationIsEqualToSomething() throws Exception {
        FunctionalLocation parentLocation;
        if (TestUtil.findAll(em, FunctionalLocation.class).isEmpty()) {
            functionalLocationRepository.saveAndFlush(functionalLocation);
            parentLocation = FunctionalLocationResourceIT.createEntity();
        } else {
            parentLocation = TestUtil.findAll(em, FunctionalLocation.class).getFirst();
        }
        em.persist(parentLocation);
        em.flush();
        functionalLocation.setParentLocation(parentLocation);
        functionalLocationRepository.saveAndFlush(functionalLocation);
        Long parentLocationId = parentLocation.getId();
        // Get all the functionalLocationList where parentLocation equals to parentLocationId
        defaultFunctionalLocationShouldBeFound("parentLocationId.equals=" + parentLocationId);

        // Get all the functionalLocationList where parentLocation equals to (parentLocationId + 1)
        defaultFunctionalLocationShouldNotBeFound("parentLocationId.equals=" + (parentLocationId + 1));
    }

    @Test
    @Transactional
    void getAllFunctionalLocationsByWorkTaskIsEqualToSomething() throws Exception {
        WorkTask workTask;
        if (TestUtil.findAll(em, WorkTask.class).isEmpty()) {
            functionalLocationRepository.saveAndFlush(functionalLocation);
            workTask = WorkTaskResourceIT.createEntity();
        } else {
            workTask = TestUtil.findAll(em, WorkTask.class).getFirst();
        }
        em.persist(workTask);
        em.flush();
        functionalLocation.addWorkTask(workTask);
        functionalLocationRepository.saveAndFlush(functionalLocation);
        Long workTaskId = workTask.getId();
        // Get all the functionalLocationList where workTask equals to workTaskId
        defaultFunctionalLocationShouldBeFound("workTaskId.equals=" + workTaskId);

        // Get all the functionalLocationList where workTask equals to (workTaskId + 1)
        defaultFunctionalLocationShouldNotBeFound("workTaskId.equals=" + (workTaskId + 1));
    }

    private void defaultFunctionalLocationFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultFunctionalLocationShouldBeFound(shouldBeFound);
        defaultFunctionalLocationShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultFunctionalLocationShouldBeFound(String filter) throws Exception {
        restFunctionalLocationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(functionalLocation.getId().intValue())))
            .andExpect(jsonPath("$.[*].root").value(hasItem(DEFAULT_ROOT)))
            .andExpect(jsonPath("$.[*].tag").value(hasItem(DEFAULT_TAG)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restFunctionalLocationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultFunctionalLocationShouldNotBeFound(String filter) throws Exception {
        restFunctionalLocationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restFunctionalLocationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingFunctionalLocation() throws Exception {
        // Get the functionalLocation
        restFunctionalLocationMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingFunctionalLocation() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the functionalLocation
        FunctionalLocation updatedFunctionalLocation = functionalLocationRepository.findById(functionalLocation.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedFunctionalLocation are not directly saved in db
        em.detach(updatedFunctionalLocation);
        updatedFunctionalLocation
            .root(UPDATED_ROOT)
            .tag(UPDATED_TAG)
            .description(UPDATED_DESCRIPTION)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        FunctionalLocationDTO functionalLocationDTO = functionalLocationMapper.toDto(updatedFunctionalLocation);

        restFunctionalLocationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, functionalLocationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(functionalLocationDTO))
            )
            .andExpect(status().isOk());

        // Validate the FunctionalLocation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedFunctionalLocationToMatchAllProperties(updatedFunctionalLocation);
    }

    @Test
    @Transactional
    void putNonExistingFunctionalLocation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        functionalLocation.setId(longCount.incrementAndGet());

        // Create the FunctionalLocation
        FunctionalLocationDTO functionalLocationDTO = functionalLocationMapper.toDto(functionalLocation);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFunctionalLocationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, functionalLocationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(functionalLocationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FunctionalLocation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchFunctionalLocation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        functionalLocation.setId(longCount.incrementAndGet());

        // Create the FunctionalLocation
        FunctionalLocationDTO functionalLocationDTO = functionalLocationMapper.toDto(functionalLocation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFunctionalLocationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(functionalLocationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FunctionalLocation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamFunctionalLocation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        functionalLocation.setId(longCount.incrementAndGet());

        // Create the FunctionalLocation
        FunctionalLocationDTO functionalLocationDTO = functionalLocationMapper.toDto(functionalLocation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFunctionalLocationMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(functionalLocationDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the FunctionalLocation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateFunctionalLocationWithPatch() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the functionalLocation using partial update
        FunctionalLocation partialUpdatedFunctionalLocation = new FunctionalLocation();
        partialUpdatedFunctionalLocation.setId(functionalLocation.getId());

        partialUpdatedFunctionalLocation.root(UPDATED_ROOT).createdBy(UPDATED_CREATED_BY).lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restFunctionalLocationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFunctionalLocation.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFunctionalLocation))
            )
            .andExpect(status().isOk());

        // Validate the FunctionalLocation in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFunctionalLocationUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedFunctionalLocation, functionalLocation),
            getPersistedFunctionalLocation(functionalLocation)
        );
    }

    @Test
    @Transactional
    void fullUpdateFunctionalLocationWithPatch() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the functionalLocation using partial update
        FunctionalLocation partialUpdatedFunctionalLocation = new FunctionalLocation();
        partialUpdatedFunctionalLocation.setId(functionalLocation.getId());

        partialUpdatedFunctionalLocation
            .root(UPDATED_ROOT)
            .tag(UPDATED_TAG)
            .description(UPDATED_DESCRIPTION)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restFunctionalLocationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFunctionalLocation.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFunctionalLocation))
            )
            .andExpect(status().isOk());

        // Validate the FunctionalLocation in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFunctionalLocationUpdatableFieldsEquals(
            partialUpdatedFunctionalLocation,
            getPersistedFunctionalLocation(partialUpdatedFunctionalLocation)
        );
    }

    @Test
    @Transactional
    void patchNonExistingFunctionalLocation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        functionalLocation.setId(longCount.incrementAndGet());

        // Create the FunctionalLocation
        FunctionalLocationDTO functionalLocationDTO = functionalLocationMapper.toDto(functionalLocation);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFunctionalLocationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, functionalLocationDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(functionalLocationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FunctionalLocation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchFunctionalLocation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        functionalLocation.setId(longCount.incrementAndGet());

        // Create the FunctionalLocation
        FunctionalLocationDTO functionalLocationDTO = functionalLocationMapper.toDto(functionalLocation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFunctionalLocationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(functionalLocationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FunctionalLocation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamFunctionalLocation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        functionalLocation.setId(longCount.incrementAndGet());

        // Create the FunctionalLocation
        FunctionalLocationDTO functionalLocationDTO = functionalLocationMapper.toDto(functionalLocation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFunctionalLocationMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(functionalLocationDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the FunctionalLocation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteFunctionalLocation() throws Exception {
        // Initialize the database
        insertedFunctionalLocation = functionalLocationRepository.saveAndFlush(functionalLocation);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the functionalLocation
        restFunctionalLocationMockMvc
            .perform(delete(ENTITY_API_URL_ID, functionalLocation.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return functionalLocationRepository.count();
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

    protected FunctionalLocation getPersistedFunctionalLocation(FunctionalLocation functionalLocation) {
        return functionalLocationRepository.findById(functionalLocation.getId()).orElseThrow();
    }

    protected void assertPersistedFunctionalLocationToMatchAllProperties(FunctionalLocation expectedFunctionalLocation) {
        assertFunctionalLocationAllPropertiesEquals(expectedFunctionalLocation, getPersistedFunctionalLocation(expectedFunctionalLocation));
    }

    protected void assertPersistedFunctionalLocationToMatchUpdatableProperties(FunctionalLocation expectedFunctionalLocation) {
        assertFunctionalLocationAllUpdatablePropertiesEquals(
            expectedFunctionalLocation,
            getPersistedFunctionalLocation(expectedFunctionalLocation)
        );
    }
}
