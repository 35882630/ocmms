package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.OtTagConfigurationAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.OtDataSource;
import com.ocmms.cmms.domain.OtTagConfiguration;
import com.ocmms.cmms.domain.enumeration.OtTagType;
import com.ocmms.cmms.repository.OtTagConfigurationRepository;
import com.ocmms.cmms.service.OtTagConfigurationService;
import com.ocmms.cmms.service.dto.OtTagConfigurationDTO;
import com.ocmms.cmms.service.mapper.OtTagConfigurationMapper;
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
 * Integration tests for the {@link OtTagConfigurationResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class OtTagConfigurationResourceIT {

    private static final String DEFAULT_TAG_NAME = "AAAAAAAAAA";
    private static final String UPDATED_TAG_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_TAG_ADDRESS = "AAAAAAAAAA";
    private static final String UPDATED_TAG_ADDRESS = "BBBBBBBBBB";

    private static final OtTagType DEFAULT_TAG_TYPE = OtTagType.RO;
    private static final OtTagType UPDATED_TAG_TYPE = OtTagType.WO;

    private static final String DEFAULT_UNIT = "AAAAAAAAAA";
    private static final String UPDATED_UNIT = "BBBBBBBBBB";

    private static final Integer DEFAULT_GAIN = 1;
    private static final Integer UPDATED_GAIN = 2;
    private static final Integer SMALLER_GAIN = 1 - 1;

    private static final Integer DEFAULT_QUANTITY = 1;
    private static final Integer UPDATED_QUANTITY = 2;
    private static final Integer SMALLER_QUANTITY = 1 - 1;

    private static final String DEFAULT_VALUE_RANGE = "AAAAAAAAAA";
    private static final String UPDATED_VALUE_RANGE = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_SINGLE_VALUE = "AAAAAAAAAA";
    private static final String UPDATED_SINGLE_VALUE = "BBBBBBBBBB";

    private static final String DEFAULT_CAPACITY = "AAAAAAAAAA";
    private static final String UPDATED_CAPACITY = "BBBBBBBBBB";

    private static final String DEFAULT_DATA_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_DATA_TYPE = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/ot-tag-configurations";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private OtTagConfigurationRepository otTagConfigurationRepository;

    @Mock
    private OtTagConfigurationRepository otTagConfigurationRepositoryMock;

    @Autowired
    private OtTagConfigurationMapper otTagConfigurationMapper;

    @Mock
    private OtTagConfigurationService otTagConfigurationServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restOtTagConfigurationMockMvc;

    private OtTagConfiguration otTagConfiguration;

    private OtTagConfiguration insertedOtTagConfiguration;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static OtTagConfiguration createEntity() {
        return new OtTagConfiguration()
            .tagName(DEFAULT_TAG_NAME)
            .tagAddress(DEFAULT_TAG_ADDRESS)
            .tagType(DEFAULT_TAG_TYPE)
            .unit(DEFAULT_UNIT)
            .gain(DEFAULT_GAIN)
            .quantity(DEFAULT_QUANTITY)
            .valueRange(DEFAULT_VALUE_RANGE)
            .description(DEFAULT_DESCRIPTION)
            .singleValue(DEFAULT_SINGLE_VALUE)
            .capacity(DEFAULT_CAPACITY)
            .dataType(DEFAULT_DATA_TYPE)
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
    public static OtTagConfiguration createUpdatedEntity() {
        return new OtTagConfiguration()
            .tagName(UPDATED_TAG_NAME)
            .tagAddress(UPDATED_TAG_ADDRESS)
            .tagType(UPDATED_TAG_TYPE)
            .unit(UPDATED_UNIT)
            .gain(UPDATED_GAIN)
            .quantity(UPDATED_QUANTITY)
            .valueRange(UPDATED_VALUE_RANGE)
            .description(UPDATED_DESCRIPTION)
            .singleValue(UPDATED_SINGLE_VALUE)
            .capacity(UPDATED_CAPACITY)
            .dataType(UPDATED_DATA_TYPE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        otTagConfiguration = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedOtTagConfiguration != null) {
            otTagConfigurationRepository.delete(insertedOtTagConfiguration);
            insertedOtTagConfiguration = null;
        }
    }

    @Test
    @Transactional
    void createOtTagConfiguration() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the OtTagConfiguration
        OtTagConfigurationDTO otTagConfigurationDTO = otTagConfigurationMapper.toDto(otTagConfiguration);
        var returnedOtTagConfigurationDTO = om.readValue(
            restOtTagConfigurationMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(otTagConfigurationDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            OtTagConfigurationDTO.class
        );

        // Validate the OtTagConfiguration in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedOtTagConfiguration = otTagConfigurationMapper.toEntity(returnedOtTagConfigurationDTO);
        assertOtTagConfigurationUpdatableFieldsEquals(
            returnedOtTagConfiguration,
            getPersistedOtTagConfiguration(returnedOtTagConfiguration)
        );

        insertedOtTagConfiguration = returnedOtTagConfiguration;
    }

    @Test
    @Transactional
    void createOtTagConfigurationWithExistingId() throws Exception {
        // Create the OtTagConfiguration with an existing ID
        otTagConfiguration.setId(1L);
        OtTagConfigurationDTO otTagConfigurationDTO = otTagConfigurationMapper.toDto(otTagConfiguration);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restOtTagConfigurationMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(otTagConfigurationDTO)))
            .andExpect(status().isBadRequest());

        // Validate the OtTagConfiguration in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurations() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList
        restOtTagConfigurationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(otTagConfiguration.getId().intValue())))
            .andExpect(jsonPath("$.[*].tagName").value(hasItem(DEFAULT_TAG_NAME)))
            .andExpect(jsonPath("$.[*].tagAddress").value(hasItem(DEFAULT_TAG_ADDRESS)))
            .andExpect(jsonPath("$.[*].tagType").value(hasItem(DEFAULT_TAG_TYPE.toString())))
            .andExpect(jsonPath("$.[*].unit").value(hasItem(DEFAULT_UNIT)))
            .andExpect(jsonPath("$.[*].gain").value(hasItem(DEFAULT_GAIN)))
            .andExpect(jsonPath("$.[*].quantity").value(hasItem(DEFAULT_QUANTITY)))
            .andExpect(jsonPath("$.[*].valueRange").value(hasItem(DEFAULT_VALUE_RANGE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].singleValue").value(hasItem(DEFAULT_SINGLE_VALUE)))
            .andExpect(jsonPath("$.[*].capacity").value(hasItem(DEFAULT_CAPACITY)))
            .andExpect(jsonPath("$.[*].dataType").value(hasItem(DEFAULT_DATA_TYPE)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllOtTagConfigurationsWithEagerRelationshipsIsEnabled() throws Exception {
        when(otTagConfigurationServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restOtTagConfigurationMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(otTagConfigurationServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllOtTagConfigurationsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(otTagConfigurationServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restOtTagConfigurationMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(otTagConfigurationRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getOtTagConfiguration() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get the otTagConfiguration
        restOtTagConfigurationMockMvc
            .perform(get(ENTITY_API_URL_ID, otTagConfiguration.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(otTagConfiguration.getId().intValue()))
            .andExpect(jsonPath("$.tagName").value(DEFAULT_TAG_NAME))
            .andExpect(jsonPath("$.tagAddress").value(DEFAULT_TAG_ADDRESS))
            .andExpect(jsonPath("$.tagType").value(DEFAULT_TAG_TYPE.toString()))
            .andExpect(jsonPath("$.unit").value(DEFAULT_UNIT))
            .andExpect(jsonPath("$.gain").value(DEFAULT_GAIN))
            .andExpect(jsonPath("$.quantity").value(DEFAULT_QUANTITY))
            .andExpect(jsonPath("$.valueRange").value(DEFAULT_VALUE_RANGE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.singleValue").value(DEFAULT_SINGLE_VALUE))
            .andExpect(jsonPath("$.capacity").value(DEFAULT_CAPACITY))
            .andExpect(jsonPath("$.dataType").value(DEFAULT_DATA_TYPE))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getOtTagConfigurationsByIdFiltering() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        Long id = otTagConfiguration.getId();

        defaultOtTagConfigurationFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultOtTagConfigurationFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultOtTagConfigurationFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByTagNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where tagName equals to
        defaultOtTagConfigurationFiltering("tagName.equals=" + DEFAULT_TAG_NAME, "tagName.equals=" + UPDATED_TAG_NAME);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByTagNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where tagName in
        defaultOtTagConfigurationFiltering("tagName.in=" + DEFAULT_TAG_NAME + "," + UPDATED_TAG_NAME, "tagName.in=" + UPDATED_TAG_NAME);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByTagNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where tagName is not null
        defaultOtTagConfigurationFiltering("tagName.specified=true", "tagName.specified=false");
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByTagNameContainsSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where tagName contains
        defaultOtTagConfigurationFiltering("tagName.contains=" + DEFAULT_TAG_NAME, "tagName.contains=" + UPDATED_TAG_NAME);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByTagNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where tagName does not contain
        defaultOtTagConfigurationFiltering("tagName.doesNotContain=" + UPDATED_TAG_NAME, "tagName.doesNotContain=" + DEFAULT_TAG_NAME);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByTagAddressIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where tagAddress equals to
        defaultOtTagConfigurationFiltering("tagAddress.equals=" + DEFAULT_TAG_ADDRESS, "tagAddress.equals=" + UPDATED_TAG_ADDRESS);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByTagAddressIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where tagAddress in
        defaultOtTagConfigurationFiltering(
            "tagAddress.in=" + DEFAULT_TAG_ADDRESS + "," + UPDATED_TAG_ADDRESS,
            "tagAddress.in=" + UPDATED_TAG_ADDRESS
        );
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByTagAddressIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where tagAddress is not null
        defaultOtTagConfigurationFiltering("tagAddress.specified=true", "tagAddress.specified=false");
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByTagAddressContainsSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where tagAddress contains
        defaultOtTagConfigurationFiltering("tagAddress.contains=" + DEFAULT_TAG_ADDRESS, "tagAddress.contains=" + UPDATED_TAG_ADDRESS);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByTagAddressNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where tagAddress does not contain
        defaultOtTagConfigurationFiltering(
            "tagAddress.doesNotContain=" + UPDATED_TAG_ADDRESS,
            "tagAddress.doesNotContain=" + DEFAULT_TAG_ADDRESS
        );
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByTagTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where tagType equals to
        defaultOtTagConfigurationFiltering("tagType.equals=" + DEFAULT_TAG_TYPE, "tagType.equals=" + UPDATED_TAG_TYPE);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByTagTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where tagType in
        defaultOtTagConfigurationFiltering("tagType.in=" + DEFAULT_TAG_TYPE + "," + UPDATED_TAG_TYPE, "tagType.in=" + UPDATED_TAG_TYPE);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByTagTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where tagType is not null
        defaultOtTagConfigurationFiltering("tagType.specified=true", "tagType.specified=false");
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByUnitIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where unit equals to
        defaultOtTagConfigurationFiltering("unit.equals=" + DEFAULT_UNIT, "unit.equals=" + UPDATED_UNIT);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByUnitIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where unit in
        defaultOtTagConfigurationFiltering("unit.in=" + DEFAULT_UNIT + "," + UPDATED_UNIT, "unit.in=" + UPDATED_UNIT);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByUnitIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where unit is not null
        defaultOtTagConfigurationFiltering("unit.specified=true", "unit.specified=false");
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByUnitContainsSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where unit contains
        defaultOtTagConfigurationFiltering("unit.contains=" + DEFAULT_UNIT, "unit.contains=" + UPDATED_UNIT);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByUnitNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where unit does not contain
        defaultOtTagConfigurationFiltering("unit.doesNotContain=" + UPDATED_UNIT, "unit.doesNotContain=" + DEFAULT_UNIT);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByGainIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where gain equals to
        defaultOtTagConfigurationFiltering("gain.equals=" + DEFAULT_GAIN, "gain.equals=" + UPDATED_GAIN);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByGainIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where gain in
        defaultOtTagConfigurationFiltering("gain.in=" + DEFAULT_GAIN + "," + UPDATED_GAIN, "gain.in=" + UPDATED_GAIN);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByGainIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where gain is not null
        defaultOtTagConfigurationFiltering("gain.specified=true", "gain.specified=false");
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByGainIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where gain is greater than or equal to
        defaultOtTagConfigurationFiltering("gain.greaterThanOrEqual=" + DEFAULT_GAIN, "gain.greaterThanOrEqual=" + UPDATED_GAIN);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByGainIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where gain is less than or equal to
        defaultOtTagConfigurationFiltering("gain.lessThanOrEqual=" + DEFAULT_GAIN, "gain.lessThanOrEqual=" + SMALLER_GAIN);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByGainIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where gain is less than
        defaultOtTagConfigurationFiltering("gain.lessThan=" + UPDATED_GAIN, "gain.lessThan=" + DEFAULT_GAIN);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByGainIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where gain is greater than
        defaultOtTagConfigurationFiltering("gain.greaterThan=" + SMALLER_GAIN, "gain.greaterThan=" + DEFAULT_GAIN);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByQuantityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where quantity equals to
        defaultOtTagConfigurationFiltering("quantity.equals=" + DEFAULT_QUANTITY, "quantity.equals=" + UPDATED_QUANTITY);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByQuantityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where quantity in
        defaultOtTagConfigurationFiltering("quantity.in=" + DEFAULT_QUANTITY + "," + UPDATED_QUANTITY, "quantity.in=" + UPDATED_QUANTITY);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByQuantityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where quantity is not null
        defaultOtTagConfigurationFiltering("quantity.specified=true", "quantity.specified=false");
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByQuantityIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where quantity is greater than or equal to
        defaultOtTagConfigurationFiltering(
            "quantity.greaterThanOrEqual=" + DEFAULT_QUANTITY,
            "quantity.greaterThanOrEqual=" + UPDATED_QUANTITY
        );
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByQuantityIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where quantity is less than or equal to
        defaultOtTagConfigurationFiltering("quantity.lessThanOrEqual=" + DEFAULT_QUANTITY, "quantity.lessThanOrEqual=" + SMALLER_QUANTITY);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByQuantityIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where quantity is less than
        defaultOtTagConfigurationFiltering("quantity.lessThan=" + UPDATED_QUANTITY, "quantity.lessThan=" + DEFAULT_QUANTITY);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByQuantityIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where quantity is greater than
        defaultOtTagConfigurationFiltering("quantity.greaterThan=" + SMALLER_QUANTITY, "quantity.greaterThan=" + DEFAULT_QUANTITY);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByValueRangeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where valueRange equals to
        defaultOtTagConfigurationFiltering("valueRange.equals=" + DEFAULT_VALUE_RANGE, "valueRange.equals=" + UPDATED_VALUE_RANGE);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByValueRangeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where valueRange in
        defaultOtTagConfigurationFiltering(
            "valueRange.in=" + DEFAULT_VALUE_RANGE + "," + UPDATED_VALUE_RANGE,
            "valueRange.in=" + UPDATED_VALUE_RANGE
        );
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByValueRangeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where valueRange is not null
        defaultOtTagConfigurationFiltering("valueRange.specified=true", "valueRange.specified=false");
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByValueRangeContainsSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where valueRange contains
        defaultOtTagConfigurationFiltering("valueRange.contains=" + DEFAULT_VALUE_RANGE, "valueRange.contains=" + UPDATED_VALUE_RANGE);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByValueRangeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where valueRange does not contain
        defaultOtTagConfigurationFiltering(
            "valueRange.doesNotContain=" + UPDATED_VALUE_RANGE,
            "valueRange.doesNotContain=" + DEFAULT_VALUE_RANGE
        );
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where description equals to
        defaultOtTagConfigurationFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where description in
        defaultOtTagConfigurationFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where description is not null
        defaultOtTagConfigurationFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where description contains
        defaultOtTagConfigurationFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where description does not contain
        defaultOtTagConfigurationFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsBySingleValueIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where singleValue equals to
        defaultOtTagConfigurationFiltering("singleValue.equals=" + DEFAULT_SINGLE_VALUE, "singleValue.equals=" + UPDATED_SINGLE_VALUE);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsBySingleValueIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where singleValue in
        defaultOtTagConfigurationFiltering(
            "singleValue.in=" + DEFAULT_SINGLE_VALUE + "," + UPDATED_SINGLE_VALUE,
            "singleValue.in=" + UPDATED_SINGLE_VALUE
        );
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsBySingleValueIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where singleValue is not null
        defaultOtTagConfigurationFiltering("singleValue.specified=true", "singleValue.specified=false");
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsBySingleValueContainsSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where singleValue contains
        defaultOtTagConfigurationFiltering("singleValue.contains=" + DEFAULT_SINGLE_VALUE, "singleValue.contains=" + UPDATED_SINGLE_VALUE);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsBySingleValueNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where singleValue does not contain
        defaultOtTagConfigurationFiltering(
            "singleValue.doesNotContain=" + UPDATED_SINGLE_VALUE,
            "singleValue.doesNotContain=" + DEFAULT_SINGLE_VALUE
        );
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByCapacityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where capacity equals to
        defaultOtTagConfigurationFiltering("capacity.equals=" + DEFAULT_CAPACITY, "capacity.equals=" + UPDATED_CAPACITY);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByCapacityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where capacity in
        defaultOtTagConfigurationFiltering("capacity.in=" + DEFAULT_CAPACITY + "," + UPDATED_CAPACITY, "capacity.in=" + UPDATED_CAPACITY);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByCapacityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where capacity is not null
        defaultOtTagConfigurationFiltering("capacity.specified=true", "capacity.specified=false");
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByCapacityContainsSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where capacity contains
        defaultOtTagConfigurationFiltering("capacity.contains=" + DEFAULT_CAPACITY, "capacity.contains=" + UPDATED_CAPACITY);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByCapacityNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where capacity does not contain
        defaultOtTagConfigurationFiltering("capacity.doesNotContain=" + UPDATED_CAPACITY, "capacity.doesNotContain=" + DEFAULT_CAPACITY);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByDataTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where dataType equals to
        defaultOtTagConfigurationFiltering("dataType.equals=" + DEFAULT_DATA_TYPE, "dataType.equals=" + UPDATED_DATA_TYPE);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByDataTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where dataType in
        defaultOtTagConfigurationFiltering(
            "dataType.in=" + DEFAULT_DATA_TYPE + "," + UPDATED_DATA_TYPE,
            "dataType.in=" + UPDATED_DATA_TYPE
        );
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByDataTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where dataType is not null
        defaultOtTagConfigurationFiltering("dataType.specified=true", "dataType.specified=false");
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByDataTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where dataType contains
        defaultOtTagConfigurationFiltering("dataType.contains=" + DEFAULT_DATA_TYPE, "dataType.contains=" + UPDATED_DATA_TYPE);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByDataTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where dataType does not contain
        defaultOtTagConfigurationFiltering("dataType.doesNotContain=" + UPDATED_DATA_TYPE, "dataType.doesNotContain=" + DEFAULT_DATA_TYPE);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where createdBy equals to
        defaultOtTagConfigurationFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where createdBy in
        defaultOtTagConfigurationFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where createdBy is not null
        defaultOtTagConfigurationFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where createdBy contains
        defaultOtTagConfigurationFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where createdBy does not contain
        defaultOtTagConfigurationFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where createdDate equals to
        defaultOtTagConfigurationFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where createdDate in
        defaultOtTagConfigurationFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where createdDate is not null
        defaultOtTagConfigurationFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where lastModifiedBy equals to
        defaultOtTagConfigurationFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where lastModifiedBy in
        defaultOtTagConfigurationFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where lastModifiedBy is not null
        defaultOtTagConfigurationFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where lastModifiedBy contains
        defaultOtTagConfigurationFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where lastModifiedBy does not contain
        defaultOtTagConfigurationFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where lastModifiedDate equals to
        defaultOtTagConfigurationFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where lastModifiedDate in
        defaultOtTagConfigurationFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        // Get all the otTagConfigurationList where lastModifiedDate is not null
        defaultOtTagConfigurationFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllOtTagConfigurationsByDataSourceIsEqualToSomething() throws Exception {
        OtDataSource dataSource;
        if (TestUtil.findAll(em, OtDataSource.class).isEmpty()) {
            otTagConfigurationRepository.saveAndFlush(otTagConfiguration);
            dataSource = OtDataSourceResourceIT.createEntity();
        } else {
            dataSource = TestUtil.findAll(em, OtDataSource.class).getFirst();
        }
        em.persist(dataSource);
        em.flush();
        otTagConfiguration.setDataSource(dataSource);
        otTagConfigurationRepository.saveAndFlush(otTagConfiguration);
        Long dataSourceId = dataSource.getId();
        // Get all the otTagConfigurationList where dataSource equals to dataSourceId
        defaultOtTagConfigurationShouldBeFound("dataSourceId.equals=" + dataSourceId);

        // Get all the otTagConfigurationList where dataSource equals to (dataSourceId + 1)
        defaultOtTagConfigurationShouldNotBeFound("dataSourceId.equals=" + (dataSourceId + 1));
    }

    private void defaultOtTagConfigurationFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultOtTagConfigurationShouldBeFound(shouldBeFound);
        defaultOtTagConfigurationShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultOtTagConfigurationShouldBeFound(String filter) throws Exception {
        restOtTagConfigurationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(otTagConfiguration.getId().intValue())))
            .andExpect(jsonPath("$.[*].tagName").value(hasItem(DEFAULT_TAG_NAME)))
            .andExpect(jsonPath("$.[*].tagAddress").value(hasItem(DEFAULT_TAG_ADDRESS)))
            .andExpect(jsonPath("$.[*].tagType").value(hasItem(DEFAULT_TAG_TYPE.toString())))
            .andExpect(jsonPath("$.[*].unit").value(hasItem(DEFAULT_UNIT)))
            .andExpect(jsonPath("$.[*].gain").value(hasItem(DEFAULT_GAIN)))
            .andExpect(jsonPath("$.[*].quantity").value(hasItem(DEFAULT_QUANTITY)))
            .andExpect(jsonPath("$.[*].valueRange").value(hasItem(DEFAULT_VALUE_RANGE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].singleValue").value(hasItem(DEFAULT_SINGLE_VALUE)))
            .andExpect(jsonPath("$.[*].capacity").value(hasItem(DEFAULT_CAPACITY)))
            .andExpect(jsonPath("$.[*].dataType").value(hasItem(DEFAULT_DATA_TYPE)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restOtTagConfigurationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultOtTagConfigurationShouldNotBeFound(String filter) throws Exception {
        restOtTagConfigurationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restOtTagConfigurationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingOtTagConfiguration() throws Exception {
        // Get the otTagConfiguration
        restOtTagConfigurationMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingOtTagConfiguration() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the otTagConfiguration
        OtTagConfiguration updatedOtTagConfiguration = otTagConfigurationRepository.findById(otTagConfiguration.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedOtTagConfiguration are not directly saved in db
        em.detach(updatedOtTagConfiguration);
        updatedOtTagConfiguration
            .tagName(UPDATED_TAG_NAME)
            .tagAddress(UPDATED_TAG_ADDRESS)
            .tagType(UPDATED_TAG_TYPE)
            .unit(UPDATED_UNIT)
            .gain(UPDATED_GAIN)
            .quantity(UPDATED_QUANTITY)
            .valueRange(UPDATED_VALUE_RANGE)
            .description(UPDATED_DESCRIPTION)
            .singleValue(UPDATED_SINGLE_VALUE)
            .capacity(UPDATED_CAPACITY)
            .dataType(UPDATED_DATA_TYPE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        OtTagConfigurationDTO otTagConfigurationDTO = otTagConfigurationMapper.toDto(updatedOtTagConfiguration);

        restOtTagConfigurationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, otTagConfigurationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(otTagConfigurationDTO))
            )
            .andExpect(status().isOk());

        // Validate the OtTagConfiguration in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedOtTagConfigurationToMatchAllProperties(updatedOtTagConfiguration);
    }

    @Test
    @Transactional
    void putNonExistingOtTagConfiguration() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        otTagConfiguration.setId(longCount.incrementAndGet());

        // Create the OtTagConfiguration
        OtTagConfigurationDTO otTagConfigurationDTO = otTagConfigurationMapper.toDto(otTagConfiguration);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOtTagConfigurationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, otTagConfigurationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(otTagConfigurationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OtTagConfiguration in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchOtTagConfiguration() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        otTagConfiguration.setId(longCount.incrementAndGet());

        // Create the OtTagConfiguration
        OtTagConfigurationDTO otTagConfigurationDTO = otTagConfigurationMapper.toDto(otTagConfiguration);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOtTagConfigurationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(otTagConfigurationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OtTagConfiguration in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamOtTagConfiguration() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        otTagConfiguration.setId(longCount.incrementAndGet());

        // Create the OtTagConfiguration
        OtTagConfigurationDTO otTagConfigurationDTO = otTagConfigurationMapper.toDto(otTagConfiguration);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOtTagConfigurationMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(otTagConfigurationDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the OtTagConfiguration in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateOtTagConfigurationWithPatch() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the otTagConfiguration using partial update
        OtTagConfiguration partialUpdatedOtTagConfiguration = new OtTagConfiguration();
        partialUpdatedOtTagConfiguration.setId(otTagConfiguration.getId());

        partialUpdatedOtTagConfiguration
            .tagType(UPDATED_TAG_TYPE)
            .gain(UPDATED_GAIN)
            .quantity(UPDATED_QUANTITY)
            .valueRange(UPDATED_VALUE_RANGE)
            .singleValue(UPDATED_SINGLE_VALUE)
            .dataType(UPDATED_DATA_TYPE)
            .createdDate(UPDATED_CREATED_DATE);

        restOtTagConfigurationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOtTagConfiguration.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOtTagConfiguration))
            )
            .andExpect(status().isOk());

        // Validate the OtTagConfiguration in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOtTagConfigurationUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedOtTagConfiguration, otTagConfiguration),
            getPersistedOtTagConfiguration(otTagConfiguration)
        );
    }

    @Test
    @Transactional
    void fullUpdateOtTagConfigurationWithPatch() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the otTagConfiguration using partial update
        OtTagConfiguration partialUpdatedOtTagConfiguration = new OtTagConfiguration();
        partialUpdatedOtTagConfiguration.setId(otTagConfiguration.getId());

        partialUpdatedOtTagConfiguration
            .tagName(UPDATED_TAG_NAME)
            .tagAddress(UPDATED_TAG_ADDRESS)
            .tagType(UPDATED_TAG_TYPE)
            .unit(UPDATED_UNIT)
            .gain(UPDATED_GAIN)
            .quantity(UPDATED_QUANTITY)
            .valueRange(UPDATED_VALUE_RANGE)
            .description(UPDATED_DESCRIPTION)
            .singleValue(UPDATED_SINGLE_VALUE)
            .capacity(UPDATED_CAPACITY)
            .dataType(UPDATED_DATA_TYPE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restOtTagConfigurationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOtTagConfiguration.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOtTagConfiguration))
            )
            .andExpect(status().isOk());

        // Validate the OtTagConfiguration in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOtTagConfigurationUpdatableFieldsEquals(
            partialUpdatedOtTagConfiguration,
            getPersistedOtTagConfiguration(partialUpdatedOtTagConfiguration)
        );
    }

    @Test
    @Transactional
    void patchNonExistingOtTagConfiguration() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        otTagConfiguration.setId(longCount.incrementAndGet());

        // Create the OtTagConfiguration
        OtTagConfigurationDTO otTagConfigurationDTO = otTagConfigurationMapper.toDto(otTagConfiguration);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOtTagConfigurationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, otTagConfigurationDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(otTagConfigurationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OtTagConfiguration in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchOtTagConfiguration() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        otTagConfiguration.setId(longCount.incrementAndGet());

        // Create the OtTagConfiguration
        OtTagConfigurationDTO otTagConfigurationDTO = otTagConfigurationMapper.toDto(otTagConfiguration);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOtTagConfigurationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(otTagConfigurationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OtTagConfiguration in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamOtTagConfiguration() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        otTagConfiguration.setId(longCount.incrementAndGet());

        // Create the OtTagConfiguration
        OtTagConfigurationDTO otTagConfigurationDTO = otTagConfigurationMapper.toDto(otTagConfiguration);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOtTagConfigurationMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(otTagConfigurationDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the OtTagConfiguration in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteOtTagConfiguration() throws Exception {
        // Initialize the database
        insertedOtTagConfiguration = otTagConfigurationRepository.saveAndFlush(otTagConfiguration);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the otTagConfiguration
        restOtTagConfigurationMockMvc
            .perform(delete(ENTITY_API_URL_ID, otTagConfiguration.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return otTagConfigurationRepository.count();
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

    protected OtTagConfiguration getPersistedOtTagConfiguration(OtTagConfiguration otTagConfiguration) {
        return otTagConfigurationRepository.findById(otTagConfiguration.getId()).orElseThrow();
    }

    protected void assertPersistedOtTagConfigurationToMatchAllProperties(OtTagConfiguration expectedOtTagConfiguration) {
        assertOtTagConfigurationAllPropertiesEquals(expectedOtTagConfiguration, getPersistedOtTagConfiguration(expectedOtTagConfiguration));
    }

    protected void assertPersistedOtTagConfigurationToMatchUpdatableProperties(OtTagConfiguration expectedOtTagConfiguration) {
        assertOtTagConfigurationAllUpdatablePropertiesEquals(
            expectedOtTagConfiguration,
            getPersistedOtTagConfiguration(expectedOtTagConfiguration)
        );
    }
}
