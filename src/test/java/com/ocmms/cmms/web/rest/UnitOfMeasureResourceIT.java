package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.UnitOfMeasureAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.repository.UnitOfMeasureRepository;
import com.ocmms.cmms.service.dto.UnitOfMeasureDTO;
import com.ocmms.cmms.service.mapper.UnitOfMeasureMapper;
import jakarta.persistence.EntityManager;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link UnitOfMeasureResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class UnitOfMeasureResourceIT {

    private static final String DEFAULT_SYMBOL = "AAAAAAAAAA";
    private static final String UPDATED_SYMBOL = "BBBBBBBBBB";

    private static final String DEFAULT_UNIT = "AAAAAAAAAA";
    private static final String UPDATED_UNIT = "BBBBBBBBBB";

    private static final String DEFAULT_SYSTEM = "AAAAAAAAAA";
    private static final String UPDATED_SYSTEM = "BBBBBBBBBB";

    private static final String DEFAULT_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_TYPE = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_MEASUREMENT = "AAAAAAAAAA";
    private static final String UPDATED_MEASUREMENT = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/unit-of-measures";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private UnitOfMeasureRepository unitOfMeasureRepository;

    @Autowired
    private UnitOfMeasureMapper unitOfMeasureMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restUnitOfMeasureMockMvc;

    private UnitOfMeasure unitOfMeasure;

    private UnitOfMeasure insertedUnitOfMeasure;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static UnitOfMeasure createEntity() {
        return new UnitOfMeasure()
            .symbol(DEFAULT_SYMBOL)
            .unit(DEFAULT_UNIT)
            .system(DEFAULT_SYSTEM)
            .type(DEFAULT_TYPE)
            .description(DEFAULT_DESCRIPTION)
            .measurement(DEFAULT_MEASUREMENT);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static UnitOfMeasure createUpdatedEntity() {
        return new UnitOfMeasure()
            .symbol(UPDATED_SYMBOL)
            .unit(UPDATED_UNIT)
            .system(UPDATED_SYSTEM)
            .type(UPDATED_TYPE)
            .description(UPDATED_DESCRIPTION)
            .measurement(UPDATED_MEASUREMENT);
    }

    @BeforeEach
    void initTest() {
        unitOfMeasure = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedUnitOfMeasure != null) {
            unitOfMeasureRepository.delete(insertedUnitOfMeasure);
            insertedUnitOfMeasure = null;
        }
    }

    @Test
    @Transactional
    void createUnitOfMeasure() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the UnitOfMeasure
        UnitOfMeasureDTO unitOfMeasureDTO = unitOfMeasureMapper.toDto(unitOfMeasure);
        var returnedUnitOfMeasureDTO = om.readValue(
            restUnitOfMeasureMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(unitOfMeasureDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            UnitOfMeasureDTO.class
        );

        // Validate the UnitOfMeasure in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedUnitOfMeasure = unitOfMeasureMapper.toEntity(returnedUnitOfMeasureDTO);
        assertUnitOfMeasureUpdatableFieldsEquals(returnedUnitOfMeasure, getPersistedUnitOfMeasure(returnedUnitOfMeasure));

        insertedUnitOfMeasure = returnedUnitOfMeasure;
    }

    @Test
    @Transactional
    void createUnitOfMeasureWithExistingId() throws Exception {
        // Create the UnitOfMeasure with an existing ID
        unitOfMeasure.setId(1L);
        UnitOfMeasureDTO unitOfMeasureDTO = unitOfMeasureMapper.toDto(unitOfMeasure);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restUnitOfMeasureMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(unitOfMeasureDTO)))
            .andExpect(status().isBadRequest());

        // Validate the UnitOfMeasure in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllUnitOfMeasures() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList
        restUnitOfMeasureMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(unitOfMeasure.getId().intValue())))
            .andExpect(jsonPath("$.[*].symbol").value(hasItem(DEFAULT_SYMBOL)))
            .andExpect(jsonPath("$.[*].unit").value(hasItem(DEFAULT_UNIT)))
            .andExpect(jsonPath("$.[*].system").value(hasItem(DEFAULT_SYSTEM)))
            .andExpect(jsonPath("$.[*].type").value(hasItem(DEFAULT_TYPE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].measurement").value(hasItem(DEFAULT_MEASUREMENT)));
    }

    @Test
    @Transactional
    void getUnitOfMeasure() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get the unitOfMeasure
        restUnitOfMeasureMockMvc
            .perform(get(ENTITY_API_URL_ID, unitOfMeasure.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(unitOfMeasure.getId().intValue()))
            .andExpect(jsonPath("$.symbol").value(DEFAULT_SYMBOL))
            .andExpect(jsonPath("$.unit").value(DEFAULT_UNIT))
            .andExpect(jsonPath("$.system").value(DEFAULT_SYSTEM))
            .andExpect(jsonPath("$.type").value(DEFAULT_TYPE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.measurement").value(DEFAULT_MEASUREMENT));
    }

    @Test
    @Transactional
    void getUnitOfMeasuresByIdFiltering() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        Long id = unitOfMeasure.getId();

        defaultUnitOfMeasureFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultUnitOfMeasureFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultUnitOfMeasureFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresBySymbolIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where symbol equals to
        defaultUnitOfMeasureFiltering("symbol.equals=" + DEFAULT_SYMBOL, "symbol.equals=" + UPDATED_SYMBOL);
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresBySymbolIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where symbol in
        defaultUnitOfMeasureFiltering("symbol.in=" + DEFAULT_SYMBOL + "," + UPDATED_SYMBOL, "symbol.in=" + UPDATED_SYMBOL);
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresBySymbolIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where symbol is not null
        defaultUnitOfMeasureFiltering("symbol.specified=true", "symbol.specified=false");
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresBySymbolContainsSomething() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where symbol contains
        defaultUnitOfMeasureFiltering("symbol.contains=" + DEFAULT_SYMBOL, "symbol.contains=" + UPDATED_SYMBOL);
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresBySymbolNotContainsSomething() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where symbol does not contain
        defaultUnitOfMeasureFiltering("symbol.doesNotContain=" + UPDATED_SYMBOL, "symbol.doesNotContain=" + DEFAULT_SYMBOL);
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresByUnitIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where unit equals to
        defaultUnitOfMeasureFiltering("unit.equals=" + DEFAULT_UNIT, "unit.equals=" + UPDATED_UNIT);
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresByUnitIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where unit in
        defaultUnitOfMeasureFiltering("unit.in=" + DEFAULT_UNIT + "," + UPDATED_UNIT, "unit.in=" + UPDATED_UNIT);
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresByUnitIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where unit is not null
        defaultUnitOfMeasureFiltering("unit.specified=true", "unit.specified=false");
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresByUnitContainsSomething() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where unit contains
        defaultUnitOfMeasureFiltering("unit.contains=" + DEFAULT_UNIT, "unit.contains=" + UPDATED_UNIT);
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresByUnitNotContainsSomething() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where unit does not contain
        defaultUnitOfMeasureFiltering("unit.doesNotContain=" + UPDATED_UNIT, "unit.doesNotContain=" + DEFAULT_UNIT);
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresBySystemIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where system equals to
        defaultUnitOfMeasureFiltering("system.equals=" + DEFAULT_SYSTEM, "system.equals=" + UPDATED_SYSTEM);
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresBySystemIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where system in
        defaultUnitOfMeasureFiltering("system.in=" + DEFAULT_SYSTEM + "," + UPDATED_SYSTEM, "system.in=" + UPDATED_SYSTEM);
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresBySystemIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where system is not null
        defaultUnitOfMeasureFiltering("system.specified=true", "system.specified=false");
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresBySystemContainsSomething() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where system contains
        defaultUnitOfMeasureFiltering("system.contains=" + DEFAULT_SYSTEM, "system.contains=" + UPDATED_SYSTEM);
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresBySystemNotContainsSomething() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where system does not contain
        defaultUnitOfMeasureFiltering("system.doesNotContain=" + UPDATED_SYSTEM, "system.doesNotContain=" + DEFAULT_SYSTEM);
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresByTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where type equals to
        defaultUnitOfMeasureFiltering("type.equals=" + DEFAULT_TYPE, "type.equals=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresByTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where type in
        defaultUnitOfMeasureFiltering("type.in=" + DEFAULT_TYPE + "," + UPDATED_TYPE, "type.in=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresByTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where type is not null
        defaultUnitOfMeasureFiltering("type.specified=true", "type.specified=false");
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresByTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where type contains
        defaultUnitOfMeasureFiltering("type.contains=" + DEFAULT_TYPE, "type.contains=" + UPDATED_TYPE);
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresByTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where type does not contain
        defaultUnitOfMeasureFiltering("type.doesNotContain=" + UPDATED_TYPE, "type.doesNotContain=" + DEFAULT_TYPE);
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where description equals to
        defaultUnitOfMeasureFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where description in
        defaultUnitOfMeasureFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where description is not null
        defaultUnitOfMeasureFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where description contains
        defaultUnitOfMeasureFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where description does not contain
        defaultUnitOfMeasureFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresByMeasurementIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where measurement equals to
        defaultUnitOfMeasureFiltering("measurement.equals=" + DEFAULT_MEASUREMENT, "measurement.equals=" + UPDATED_MEASUREMENT);
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresByMeasurementIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where measurement in
        defaultUnitOfMeasureFiltering(
            "measurement.in=" + DEFAULT_MEASUREMENT + "," + UPDATED_MEASUREMENT,
            "measurement.in=" + UPDATED_MEASUREMENT
        );
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresByMeasurementIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where measurement is not null
        defaultUnitOfMeasureFiltering("measurement.specified=true", "measurement.specified=false");
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresByMeasurementContainsSomething() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where measurement contains
        defaultUnitOfMeasureFiltering("measurement.contains=" + DEFAULT_MEASUREMENT, "measurement.contains=" + UPDATED_MEASUREMENT);
    }

    @Test
    @Transactional
    void getAllUnitOfMeasuresByMeasurementNotContainsSomething() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        // Get all the unitOfMeasureList where measurement does not contain
        defaultUnitOfMeasureFiltering(
            "measurement.doesNotContain=" + UPDATED_MEASUREMENT,
            "measurement.doesNotContain=" + DEFAULT_MEASUREMENT
        );
    }

    private void defaultUnitOfMeasureFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultUnitOfMeasureShouldBeFound(shouldBeFound);
        defaultUnitOfMeasureShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultUnitOfMeasureShouldBeFound(String filter) throws Exception {
        restUnitOfMeasureMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(unitOfMeasure.getId().intValue())))
            .andExpect(jsonPath("$.[*].symbol").value(hasItem(DEFAULT_SYMBOL)))
            .andExpect(jsonPath("$.[*].unit").value(hasItem(DEFAULT_UNIT)))
            .andExpect(jsonPath("$.[*].system").value(hasItem(DEFAULT_SYSTEM)))
            .andExpect(jsonPath("$.[*].type").value(hasItem(DEFAULT_TYPE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].measurement").value(hasItem(DEFAULT_MEASUREMENT)));

        // Check, that the count call also returns 1
        restUnitOfMeasureMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultUnitOfMeasureShouldNotBeFound(String filter) throws Exception {
        restUnitOfMeasureMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restUnitOfMeasureMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingUnitOfMeasure() throws Exception {
        // Get the unitOfMeasure
        restUnitOfMeasureMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingUnitOfMeasure() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the unitOfMeasure
        UnitOfMeasure updatedUnitOfMeasure = unitOfMeasureRepository.findById(unitOfMeasure.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedUnitOfMeasure are not directly saved in db
        em.detach(updatedUnitOfMeasure);
        updatedUnitOfMeasure
            .symbol(UPDATED_SYMBOL)
            .unit(UPDATED_UNIT)
            .system(UPDATED_SYSTEM)
            .type(UPDATED_TYPE)
            .description(UPDATED_DESCRIPTION)
            .measurement(UPDATED_MEASUREMENT);
        UnitOfMeasureDTO unitOfMeasureDTO = unitOfMeasureMapper.toDto(updatedUnitOfMeasure);

        restUnitOfMeasureMockMvc
            .perform(
                put(ENTITY_API_URL_ID, unitOfMeasureDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(unitOfMeasureDTO))
            )
            .andExpect(status().isOk());

        // Validate the UnitOfMeasure in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedUnitOfMeasureToMatchAllProperties(updatedUnitOfMeasure);
    }

    @Test
    @Transactional
    void putNonExistingUnitOfMeasure() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        unitOfMeasure.setId(longCount.incrementAndGet());

        // Create the UnitOfMeasure
        UnitOfMeasureDTO unitOfMeasureDTO = unitOfMeasureMapper.toDto(unitOfMeasure);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restUnitOfMeasureMockMvc
            .perform(
                put(ENTITY_API_URL_ID, unitOfMeasureDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(unitOfMeasureDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the UnitOfMeasure in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchUnitOfMeasure() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        unitOfMeasure.setId(longCount.incrementAndGet());

        // Create the UnitOfMeasure
        UnitOfMeasureDTO unitOfMeasureDTO = unitOfMeasureMapper.toDto(unitOfMeasure);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restUnitOfMeasureMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(unitOfMeasureDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the UnitOfMeasure in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamUnitOfMeasure() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        unitOfMeasure.setId(longCount.incrementAndGet());

        // Create the UnitOfMeasure
        UnitOfMeasureDTO unitOfMeasureDTO = unitOfMeasureMapper.toDto(unitOfMeasure);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restUnitOfMeasureMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(unitOfMeasureDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the UnitOfMeasure in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateUnitOfMeasureWithPatch() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the unitOfMeasure using partial update
        UnitOfMeasure partialUpdatedUnitOfMeasure = new UnitOfMeasure();
        partialUpdatedUnitOfMeasure.setId(unitOfMeasure.getId());

        partialUpdatedUnitOfMeasure.unit(UPDATED_UNIT).description(UPDATED_DESCRIPTION);

        restUnitOfMeasureMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedUnitOfMeasure.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedUnitOfMeasure))
            )
            .andExpect(status().isOk());

        // Validate the UnitOfMeasure in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertUnitOfMeasureUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedUnitOfMeasure, unitOfMeasure),
            getPersistedUnitOfMeasure(unitOfMeasure)
        );
    }

    @Test
    @Transactional
    void fullUpdateUnitOfMeasureWithPatch() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the unitOfMeasure using partial update
        UnitOfMeasure partialUpdatedUnitOfMeasure = new UnitOfMeasure();
        partialUpdatedUnitOfMeasure.setId(unitOfMeasure.getId());

        partialUpdatedUnitOfMeasure
            .symbol(UPDATED_SYMBOL)
            .unit(UPDATED_UNIT)
            .system(UPDATED_SYSTEM)
            .type(UPDATED_TYPE)
            .description(UPDATED_DESCRIPTION)
            .measurement(UPDATED_MEASUREMENT);

        restUnitOfMeasureMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedUnitOfMeasure.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedUnitOfMeasure))
            )
            .andExpect(status().isOk());

        // Validate the UnitOfMeasure in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertUnitOfMeasureUpdatableFieldsEquals(partialUpdatedUnitOfMeasure, getPersistedUnitOfMeasure(partialUpdatedUnitOfMeasure));
    }

    @Test
    @Transactional
    void patchNonExistingUnitOfMeasure() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        unitOfMeasure.setId(longCount.incrementAndGet());

        // Create the UnitOfMeasure
        UnitOfMeasureDTO unitOfMeasureDTO = unitOfMeasureMapper.toDto(unitOfMeasure);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restUnitOfMeasureMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, unitOfMeasureDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(unitOfMeasureDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the UnitOfMeasure in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchUnitOfMeasure() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        unitOfMeasure.setId(longCount.incrementAndGet());

        // Create the UnitOfMeasure
        UnitOfMeasureDTO unitOfMeasureDTO = unitOfMeasureMapper.toDto(unitOfMeasure);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restUnitOfMeasureMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(unitOfMeasureDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the UnitOfMeasure in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamUnitOfMeasure() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        unitOfMeasure.setId(longCount.incrementAndGet());

        // Create the UnitOfMeasure
        UnitOfMeasureDTO unitOfMeasureDTO = unitOfMeasureMapper.toDto(unitOfMeasure);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restUnitOfMeasureMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(unitOfMeasureDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the UnitOfMeasure in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteUnitOfMeasure() throws Exception {
        // Initialize the database
        insertedUnitOfMeasure = unitOfMeasureRepository.saveAndFlush(unitOfMeasure);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the unitOfMeasure
        restUnitOfMeasureMockMvc
            .perform(delete(ENTITY_API_URL_ID, unitOfMeasure.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return unitOfMeasureRepository.count();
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

    protected UnitOfMeasure getPersistedUnitOfMeasure(UnitOfMeasure unitOfMeasure) {
        return unitOfMeasureRepository.findById(unitOfMeasure.getId()).orElseThrow();
    }

    protected void assertPersistedUnitOfMeasureToMatchAllProperties(UnitOfMeasure expectedUnitOfMeasure) {
        assertUnitOfMeasureAllPropertiesEquals(expectedUnitOfMeasure, getPersistedUnitOfMeasure(expectedUnitOfMeasure));
    }

    protected void assertPersistedUnitOfMeasureToMatchUpdatableProperties(UnitOfMeasure expectedUnitOfMeasure) {
        assertUnitOfMeasureAllUpdatablePropertiesEquals(expectedUnitOfMeasure, getPersistedUnitOfMeasure(expectedUnitOfMeasure));
    }
}
