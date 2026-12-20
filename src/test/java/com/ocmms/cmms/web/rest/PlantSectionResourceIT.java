package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.PlantSectionAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.domain.PlantSection;
import com.ocmms.cmms.repository.PlantSectionRepository;
import com.ocmms.cmms.service.PlantSectionService;
import com.ocmms.cmms.service.dto.PlantSectionDTO;
import com.ocmms.cmms.service.mapper.PlantSectionMapper;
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
 * Integration tests for the {@link PlantSectionResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class PlantSectionResourceIT {

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_SECTION_PHONE_NUMBER = "AAAAAAAAAA";
    private static final String UPDATED_SECTION_PHONE_NUMBER = "BBBBBBBBBB";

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

    private static final String ENTITY_API_URL = "/api/plant-sections";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private PlantSectionRepository plantSectionRepository;

    @Mock
    private PlantSectionRepository plantSectionRepositoryMock;

    @Autowired
    private PlantSectionMapper plantSectionMapper;

    @Mock
    private PlantSectionService plantSectionServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restPlantSectionMockMvc;

    private PlantSection plantSection;

    private PlantSection insertedPlantSection;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static PlantSection createEntity() {
        return new PlantSection()
            .description(DEFAULT_DESCRIPTION)
            .code(DEFAULT_CODE)
            .sectionPhoneNumber(DEFAULT_SECTION_PHONE_NUMBER)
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
    public static PlantSection createUpdatedEntity() {
        return new PlantSection()
            .description(UPDATED_DESCRIPTION)
            .code(UPDATED_CODE)
            .sectionPhoneNumber(UPDATED_SECTION_PHONE_NUMBER)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        plantSection = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedPlantSection != null) {
            plantSectionRepository.delete(insertedPlantSection);
            insertedPlantSection = null;
        }
    }

    @Test
    @Transactional
    void createPlantSection() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the PlantSection
        PlantSectionDTO plantSectionDTO = plantSectionMapper.toDto(plantSection);
        var returnedPlantSectionDTO = om.readValue(
            restPlantSectionMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(plantSectionDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            PlantSectionDTO.class
        );

        // Validate the PlantSection in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedPlantSection = plantSectionMapper.toEntity(returnedPlantSectionDTO);
        assertPlantSectionUpdatableFieldsEquals(returnedPlantSection, getPersistedPlantSection(returnedPlantSection));

        insertedPlantSection = returnedPlantSection;
    }

    @Test
    @Transactional
    void createPlantSectionWithExistingId() throws Exception {
        // Create the PlantSection with an existing ID
        plantSection.setId(1L);
        PlantSectionDTO plantSectionDTO = plantSectionMapper.toDto(plantSection);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restPlantSectionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(plantSectionDTO)))
            .andExpect(status().isBadRequest());

        // Validate the PlantSection in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllPlantSections() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList
        restPlantSectionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(plantSection.getId().intValue())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].sectionPhoneNumber").value(hasItem(DEFAULT_SECTION_PHONE_NUMBER)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllPlantSectionsWithEagerRelationshipsIsEnabled() throws Exception {
        when(plantSectionServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restPlantSectionMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(plantSectionServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllPlantSectionsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(plantSectionServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restPlantSectionMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(plantSectionRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getPlantSection() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get the plantSection
        restPlantSectionMockMvc
            .perform(get(ENTITY_API_URL_ID, plantSection.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(plantSection.getId().intValue()))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.sectionPhoneNumber").value(DEFAULT_SECTION_PHONE_NUMBER))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getPlantSectionsByIdFiltering() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        Long id = plantSection.getId();

        defaultPlantSectionFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultPlantSectionFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultPlantSectionFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllPlantSectionsByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where description equals to
        defaultPlantSectionFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllPlantSectionsByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where description in
        defaultPlantSectionFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllPlantSectionsByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where description is not null
        defaultPlantSectionFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllPlantSectionsByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where description contains
        defaultPlantSectionFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllPlantSectionsByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where description does not contain
        defaultPlantSectionFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllPlantSectionsByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where code equals to
        defaultPlantSectionFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllPlantSectionsByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where code in
        defaultPlantSectionFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllPlantSectionsByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where code is not null
        defaultPlantSectionFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllPlantSectionsByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where code contains
        defaultPlantSectionFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllPlantSectionsByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where code does not contain
        defaultPlantSectionFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllPlantSectionsBySectionPhoneNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where sectionPhoneNumber equals to
        defaultPlantSectionFiltering(
            "sectionPhoneNumber.equals=" + DEFAULT_SECTION_PHONE_NUMBER,
            "sectionPhoneNumber.equals=" + UPDATED_SECTION_PHONE_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllPlantSectionsBySectionPhoneNumberIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where sectionPhoneNumber in
        defaultPlantSectionFiltering(
            "sectionPhoneNumber.in=" + DEFAULT_SECTION_PHONE_NUMBER + "," + UPDATED_SECTION_PHONE_NUMBER,
            "sectionPhoneNumber.in=" + UPDATED_SECTION_PHONE_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllPlantSectionsBySectionPhoneNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where sectionPhoneNumber is not null
        defaultPlantSectionFiltering("sectionPhoneNumber.specified=true", "sectionPhoneNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllPlantSectionsBySectionPhoneNumberContainsSomething() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where sectionPhoneNumber contains
        defaultPlantSectionFiltering(
            "sectionPhoneNumber.contains=" + DEFAULT_SECTION_PHONE_NUMBER,
            "sectionPhoneNumber.contains=" + UPDATED_SECTION_PHONE_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllPlantSectionsBySectionPhoneNumberNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where sectionPhoneNumber does not contain
        defaultPlantSectionFiltering(
            "sectionPhoneNumber.doesNotContain=" + UPDATED_SECTION_PHONE_NUMBER,
            "sectionPhoneNumber.doesNotContain=" + DEFAULT_SECTION_PHONE_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllPlantSectionsByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where memo equals to
        defaultPlantSectionFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllPlantSectionsByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where memo in
        defaultPlantSectionFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllPlantSectionsByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where memo is not null
        defaultPlantSectionFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllPlantSectionsByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where memo contains
        defaultPlantSectionFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllPlantSectionsByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where memo does not contain
        defaultPlantSectionFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllPlantSectionsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where createdBy equals to
        defaultPlantSectionFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllPlantSectionsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where createdBy in
        defaultPlantSectionFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllPlantSectionsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where createdBy is not null
        defaultPlantSectionFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllPlantSectionsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where createdBy contains
        defaultPlantSectionFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllPlantSectionsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where createdBy does not contain
        defaultPlantSectionFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllPlantSectionsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where createdDate equals to
        defaultPlantSectionFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllPlantSectionsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where createdDate in
        defaultPlantSectionFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllPlantSectionsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where createdDate is not null
        defaultPlantSectionFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllPlantSectionsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where lastModifiedBy equals to
        defaultPlantSectionFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllPlantSectionsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where lastModifiedBy in
        defaultPlantSectionFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllPlantSectionsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where lastModifiedBy is not null
        defaultPlantSectionFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllPlantSectionsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where lastModifiedBy contains
        defaultPlantSectionFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllPlantSectionsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where lastModifiedBy does not contain
        defaultPlantSectionFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllPlantSectionsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where lastModifiedDate equals to
        defaultPlantSectionFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllPlantSectionsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where lastModifiedDate in
        defaultPlantSectionFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllPlantSectionsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        // Get all the plantSectionList where lastModifiedDate is not null
        defaultPlantSectionFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllPlantSectionsByOrganizationIsEqualToSomething() throws Exception {
        Organization organization;
        if (TestUtil.findAll(em, Organization.class).isEmpty()) {
            plantSectionRepository.saveAndFlush(plantSection);
            organization = OrganizationResourceIT.createEntity();
        } else {
            organization = TestUtil.findAll(em, Organization.class).getFirst();
        }
        em.persist(organization);
        em.flush();
        plantSection.setOrganization(organization);
        plantSectionRepository.saveAndFlush(plantSection);
        Long organizationId = organization.getId();
        // Get all the plantSectionList where organization equals to organizationId
        defaultPlantSectionShouldBeFound("organizationId.equals=" + organizationId);

        // Get all the plantSectionList where organization equals to (organizationId + 1)
        defaultPlantSectionShouldNotBeFound("organizationId.equals=" + (organizationId + 1));
    }

    private void defaultPlantSectionFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultPlantSectionShouldBeFound(shouldBeFound);
        defaultPlantSectionShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultPlantSectionShouldBeFound(String filter) throws Exception {
        restPlantSectionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(plantSection.getId().intValue())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].sectionPhoneNumber").value(hasItem(DEFAULT_SECTION_PHONE_NUMBER)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restPlantSectionMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultPlantSectionShouldNotBeFound(String filter) throws Exception {
        restPlantSectionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restPlantSectionMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingPlantSection() throws Exception {
        // Get the plantSection
        restPlantSectionMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingPlantSection() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the plantSection
        PlantSection updatedPlantSection = plantSectionRepository.findById(plantSection.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedPlantSection are not directly saved in db
        em.detach(updatedPlantSection);
        updatedPlantSection
            .description(UPDATED_DESCRIPTION)
            .code(UPDATED_CODE)
            .sectionPhoneNumber(UPDATED_SECTION_PHONE_NUMBER)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        PlantSectionDTO plantSectionDTO = plantSectionMapper.toDto(updatedPlantSection);

        restPlantSectionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, plantSectionDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(plantSectionDTO))
            )
            .andExpect(status().isOk());

        // Validate the PlantSection in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedPlantSectionToMatchAllProperties(updatedPlantSection);
    }

    @Test
    @Transactional
    void putNonExistingPlantSection() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        plantSection.setId(longCount.incrementAndGet());

        // Create the PlantSection
        PlantSectionDTO plantSectionDTO = plantSectionMapper.toDto(plantSection);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPlantSectionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, plantSectionDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(plantSectionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PlantSection in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchPlantSection() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        plantSection.setId(longCount.incrementAndGet());

        // Create the PlantSection
        PlantSectionDTO plantSectionDTO = plantSectionMapper.toDto(plantSection);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPlantSectionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(plantSectionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PlantSection in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamPlantSection() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        plantSection.setId(longCount.incrementAndGet());

        // Create the PlantSection
        PlantSectionDTO plantSectionDTO = plantSectionMapper.toDto(plantSection);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPlantSectionMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(plantSectionDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the PlantSection in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdatePlantSectionWithPatch() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the plantSection using partial update
        PlantSection partialUpdatedPlantSection = new PlantSection();
        partialUpdatedPlantSection.setId(plantSection.getId());

        partialUpdatedPlantSection
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restPlantSectionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedPlantSection.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedPlantSection))
            )
            .andExpect(status().isOk());

        // Validate the PlantSection in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPlantSectionUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedPlantSection, plantSection),
            getPersistedPlantSection(plantSection)
        );
    }

    @Test
    @Transactional
    void fullUpdatePlantSectionWithPatch() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the plantSection using partial update
        PlantSection partialUpdatedPlantSection = new PlantSection();
        partialUpdatedPlantSection.setId(plantSection.getId());

        partialUpdatedPlantSection
            .description(UPDATED_DESCRIPTION)
            .code(UPDATED_CODE)
            .sectionPhoneNumber(UPDATED_SECTION_PHONE_NUMBER)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restPlantSectionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedPlantSection.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedPlantSection))
            )
            .andExpect(status().isOk());

        // Validate the PlantSection in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPlantSectionUpdatableFieldsEquals(partialUpdatedPlantSection, getPersistedPlantSection(partialUpdatedPlantSection));
    }

    @Test
    @Transactional
    void patchNonExistingPlantSection() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        plantSection.setId(longCount.incrementAndGet());

        // Create the PlantSection
        PlantSectionDTO plantSectionDTO = plantSectionMapper.toDto(plantSection);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPlantSectionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, plantSectionDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(plantSectionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PlantSection in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchPlantSection() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        plantSection.setId(longCount.incrementAndGet());

        // Create the PlantSection
        PlantSectionDTO plantSectionDTO = plantSectionMapper.toDto(plantSection);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPlantSectionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(plantSectionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PlantSection in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamPlantSection() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        plantSection.setId(longCount.incrementAndGet());

        // Create the PlantSection
        PlantSectionDTO plantSectionDTO = plantSectionMapper.toDto(plantSection);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPlantSectionMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(plantSectionDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the PlantSection in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deletePlantSection() throws Exception {
        // Initialize the database
        insertedPlantSection = plantSectionRepository.saveAndFlush(plantSection);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the plantSection
        restPlantSectionMockMvc
            .perform(delete(ENTITY_API_URL_ID, plantSection.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return plantSectionRepository.count();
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

    protected PlantSection getPersistedPlantSection(PlantSection plantSection) {
        return plantSectionRepository.findById(plantSection.getId()).orElseThrow();
    }

    protected void assertPersistedPlantSectionToMatchAllProperties(PlantSection expectedPlantSection) {
        assertPlantSectionAllPropertiesEquals(expectedPlantSection, getPersistedPlantSection(expectedPlantSection));
    }

    protected void assertPersistedPlantSectionToMatchUpdatableProperties(PlantSection expectedPlantSection) {
        assertPlantSectionAllUpdatablePropertiesEquals(expectedPlantSection, getPersistedPlantSection(expectedPlantSection));
    }
}
