package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.PlantLocationAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.domain.PlantLocation;
import com.ocmms.cmms.repository.PlantLocationRepository;
import com.ocmms.cmms.service.PlantLocationService;
import com.ocmms.cmms.service.dto.PlantLocationDTO;
import com.ocmms.cmms.service.mapper.PlantLocationMapper;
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
 * Integration tests for the {@link PlantLocationResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class PlantLocationResourceIT {

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/plant-locations";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private PlantLocationRepository plantLocationRepository;

    @Mock
    private PlantLocationRepository plantLocationRepositoryMock;

    @Autowired
    private PlantLocationMapper plantLocationMapper;

    @Mock
    private PlantLocationService plantLocationServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restPlantLocationMockMvc;

    private PlantLocation plantLocation;

    private PlantLocation insertedPlantLocation;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static PlantLocation createEntity() {
        return new PlantLocation()
            .code(DEFAULT_CODE)
            .description(DEFAULT_DESCRIPTION)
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
    public static PlantLocation createUpdatedEntity() {
        return new PlantLocation()
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        plantLocation = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedPlantLocation != null) {
            plantLocationRepository.delete(insertedPlantLocation);
            insertedPlantLocation = null;
        }
    }

    @Test
    @Transactional
    void createPlantLocation() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the PlantLocation
        PlantLocationDTO plantLocationDTO = plantLocationMapper.toDto(plantLocation);
        var returnedPlantLocationDTO = om.readValue(
            restPlantLocationMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(plantLocationDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            PlantLocationDTO.class
        );

        // Validate the PlantLocation in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedPlantLocation = plantLocationMapper.toEntity(returnedPlantLocationDTO);
        assertPlantLocationUpdatableFieldsEquals(returnedPlantLocation, getPersistedPlantLocation(returnedPlantLocation));

        insertedPlantLocation = returnedPlantLocation;
    }

    @Test
    @Transactional
    void createPlantLocationWithExistingId() throws Exception {
        // Create the PlantLocation with an existing ID
        plantLocation.setId(1L);
        PlantLocationDTO plantLocationDTO = plantLocationMapper.toDto(plantLocation);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restPlantLocationMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(plantLocationDTO)))
            .andExpect(status().isBadRequest());

        // Validate the PlantLocation in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllPlantLocations() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        // Get all the plantLocationList
        restPlantLocationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(plantLocation.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllPlantLocationsWithEagerRelationshipsIsEnabled() throws Exception {
        when(plantLocationServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restPlantLocationMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(plantLocationServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllPlantLocationsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(plantLocationServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restPlantLocationMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(plantLocationRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getPlantLocation() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        // Get the plantLocation
        restPlantLocationMockMvc
            .perform(get(ENTITY_API_URL_ID, plantLocation.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(plantLocation.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getPlantLocationsByIdFiltering() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        Long id = plantLocation.getId();

        defaultPlantLocationFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultPlantLocationFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultPlantLocationFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllPlantLocationsByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        // Get all the plantLocationList where code equals to
        defaultPlantLocationFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllPlantLocationsByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        // Get all the plantLocationList where code in
        defaultPlantLocationFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllPlantLocationsByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        // Get all the plantLocationList where code is not null
        defaultPlantLocationFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllPlantLocationsByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        // Get all the plantLocationList where code contains
        defaultPlantLocationFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllPlantLocationsByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        // Get all the plantLocationList where code does not contain
        defaultPlantLocationFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllPlantLocationsByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        // Get all the plantLocationList where description equals to
        defaultPlantLocationFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllPlantLocationsByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        // Get all the plantLocationList where description in
        defaultPlantLocationFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllPlantLocationsByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        // Get all the plantLocationList where description is not null
        defaultPlantLocationFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllPlantLocationsByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        // Get all the plantLocationList where description contains
        defaultPlantLocationFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllPlantLocationsByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        // Get all the plantLocationList where description does not contain
        defaultPlantLocationFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllPlantLocationsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        // Get all the plantLocationList where createdBy equals to
        defaultPlantLocationFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllPlantLocationsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        // Get all the plantLocationList where createdBy in
        defaultPlantLocationFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllPlantLocationsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        // Get all the plantLocationList where createdBy is not null
        defaultPlantLocationFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllPlantLocationsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        // Get all the plantLocationList where createdBy contains
        defaultPlantLocationFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllPlantLocationsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        // Get all the plantLocationList where createdBy does not contain
        defaultPlantLocationFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllPlantLocationsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        // Get all the plantLocationList where createdDate equals to
        defaultPlantLocationFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllPlantLocationsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        // Get all the plantLocationList where createdDate in
        defaultPlantLocationFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllPlantLocationsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        // Get all the plantLocationList where createdDate is not null
        defaultPlantLocationFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllPlantLocationsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        // Get all the plantLocationList where lastModifiedBy equals to
        defaultPlantLocationFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllPlantLocationsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        // Get all the plantLocationList where lastModifiedBy in
        defaultPlantLocationFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllPlantLocationsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        // Get all the plantLocationList where lastModifiedBy is not null
        defaultPlantLocationFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllPlantLocationsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        // Get all the plantLocationList where lastModifiedBy contains
        defaultPlantLocationFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllPlantLocationsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        // Get all the plantLocationList where lastModifiedBy does not contain
        defaultPlantLocationFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllPlantLocationsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        // Get all the plantLocationList where lastModifiedDate equals to
        defaultPlantLocationFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllPlantLocationsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        // Get all the plantLocationList where lastModifiedDate in
        defaultPlantLocationFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllPlantLocationsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        // Get all the plantLocationList where lastModifiedDate is not null
        defaultPlantLocationFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllPlantLocationsByOrganizationIsEqualToSomething() throws Exception {
        Organization organization;
        if (TestUtil.findAll(em, Organization.class).isEmpty()) {
            plantLocationRepository.saveAndFlush(plantLocation);
            organization = OrganizationResourceIT.createEntity();
        } else {
            organization = TestUtil.findAll(em, Organization.class).getFirst();
        }
        em.persist(organization);
        em.flush();
        plantLocation.setOrganization(organization);
        plantLocationRepository.saveAndFlush(plantLocation);
        Long organizationId = organization.getId();
        // Get all the plantLocationList where organization equals to organizationId
        defaultPlantLocationShouldBeFound("organizationId.equals=" + organizationId);

        // Get all the plantLocationList where organization equals to (organizationId + 1)
        defaultPlantLocationShouldNotBeFound("organizationId.equals=" + (organizationId + 1));
    }

    private void defaultPlantLocationFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultPlantLocationShouldBeFound(shouldBeFound);
        defaultPlantLocationShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultPlantLocationShouldBeFound(String filter) throws Exception {
        restPlantLocationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(plantLocation.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restPlantLocationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultPlantLocationShouldNotBeFound(String filter) throws Exception {
        restPlantLocationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restPlantLocationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingPlantLocation() throws Exception {
        // Get the plantLocation
        restPlantLocationMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingPlantLocation() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the plantLocation
        PlantLocation updatedPlantLocation = plantLocationRepository.findById(plantLocation.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedPlantLocation are not directly saved in db
        em.detach(updatedPlantLocation);
        updatedPlantLocation
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        PlantLocationDTO plantLocationDTO = plantLocationMapper.toDto(updatedPlantLocation);

        restPlantLocationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, plantLocationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(plantLocationDTO))
            )
            .andExpect(status().isOk());

        // Validate the PlantLocation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedPlantLocationToMatchAllProperties(updatedPlantLocation);
    }

    @Test
    @Transactional
    void putNonExistingPlantLocation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        plantLocation.setId(longCount.incrementAndGet());

        // Create the PlantLocation
        PlantLocationDTO plantLocationDTO = plantLocationMapper.toDto(plantLocation);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPlantLocationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, plantLocationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(plantLocationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PlantLocation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchPlantLocation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        plantLocation.setId(longCount.incrementAndGet());

        // Create the PlantLocation
        PlantLocationDTO plantLocationDTO = plantLocationMapper.toDto(plantLocation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPlantLocationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(plantLocationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PlantLocation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamPlantLocation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        plantLocation.setId(longCount.incrementAndGet());

        // Create the PlantLocation
        PlantLocationDTO plantLocationDTO = plantLocationMapper.toDto(plantLocation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPlantLocationMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(plantLocationDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the PlantLocation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdatePlantLocationWithPatch() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the plantLocation using partial update
        PlantLocation partialUpdatedPlantLocation = new PlantLocation();
        partialUpdatedPlantLocation.setId(plantLocation.getId());

        partialUpdatedPlantLocation
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restPlantLocationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedPlantLocation.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedPlantLocation))
            )
            .andExpect(status().isOk());

        // Validate the PlantLocation in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPlantLocationUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedPlantLocation, plantLocation),
            getPersistedPlantLocation(plantLocation)
        );
    }

    @Test
    @Transactional
    void fullUpdatePlantLocationWithPatch() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the plantLocation using partial update
        PlantLocation partialUpdatedPlantLocation = new PlantLocation();
        partialUpdatedPlantLocation.setId(plantLocation.getId());

        partialUpdatedPlantLocation
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restPlantLocationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedPlantLocation.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedPlantLocation))
            )
            .andExpect(status().isOk());

        // Validate the PlantLocation in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPlantLocationUpdatableFieldsEquals(partialUpdatedPlantLocation, getPersistedPlantLocation(partialUpdatedPlantLocation));
    }

    @Test
    @Transactional
    void patchNonExistingPlantLocation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        plantLocation.setId(longCount.incrementAndGet());

        // Create the PlantLocation
        PlantLocationDTO plantLocationDTO = plantLocationMapper.toDto(plantLocation);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPlantLocationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, plantLocationDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(plantLocationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PlantLocation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchPlantLocation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        plantLocation.setId(longCount.incrementAndGet());

        // Create the PlantLocation
        PlantLocationDTO plantLocationDTO = plantLocationMapper.toDto(plantLocation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPlantLocationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(plantLocationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PlantLocation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamPlantLocation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        plantLocation.setId(longCount.incrementAndGet());

        // Create the PlantLocation
        PlantLocationDTO plantLocationDTO = plantLocationMapper.toDto(plantLocation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPlantLocationMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(plantLocationDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the PlantLocation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deletePlantLocation() throws Exception {
        // Initialize the database
        insertedPlantLocation = plantLocationRepository.saveAndFlush(plantLocation);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the plantLocation
        restPlantLocationMockMvc
            .perform(delete(ENTITY_API_URL_ID, plantLocation.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return plantLocationRepository.count();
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

    protected PlantLocation getPersistedPlantLocation(PlantLocation plantLocation) {
        return plantLocationRepository.findById(plantLocation.getId()).orElseThrow();
    }

    protected void assertPersistedPlantLocationToMatchAllProperties(PlantLocation expectedPlantLocation) {
        assertPlantLocationAllPropertiesEquals(expectedPlantLocation, getPersistedPlantLocation(expectedPlantLocation));
    }

    protected void assertPersistedPlantLocationToMatchUpdatableProperties(PlantLocation expectedPlantLocation) {
        assertPlantLocationAllUpdatablePropertiesEquals(expectedPlantLocation, getPersistedPlantLocation(expectedPlantLocation));
    }
}
