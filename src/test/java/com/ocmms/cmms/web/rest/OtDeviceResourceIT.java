package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.OtDeviceAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.OtDevice;
import com.ocmms.cmms.repository.OtDeviceRepository;
import com.ocmms.cmms.service.dto.OtDeviceDTO;
import com.ocmms.cmms.service.mapper.OtDeviceMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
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
 * Integration tests for the {@link OtDeviceResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class OtDeviceResourceIT {

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_IP_ADDRESS = "AAAAAAAAAA";
    private static final String UPDATED_IP_ADDRESS = "BBBBBBBBBB";

    private static final String DEFAULT_MEMO = "AAAAAAAAAA";
    private static final String UPDATED_MEMO = "BBBBBBBBBB";

    private static final String DEFAULT_MODEL = "AAAAAAAAAA";
    private static final String UPDATED_MODEL = "BBBBBBBBBB";

    private static final String DEFAULT_LOCATION = "AAAAAAAAAA";
    private static final String UPDATED_LOCATION = "BBBBBBBBBB";

    private static final String DEFAULT_SUBNET_MASK = "AAAAAAAAAA";
    private static final String UPDATED_SUBNET_MASK = "BBBBBBBBBB";

    private static final String DEFAULT_USER_NAME = "AAAAAAAAAA";
    private static final String UPDATED_USER_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_PASSWORD = "AAAAAAAAAA";
    private static final String UPDATED_PASSWORD = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/ot-devices";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private OtDeviceRepository otDeviceRepository;

    @Autowired
    private OtDeviceMapper otDeviceMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restOtDeviceMockMvc;

    private OtDevice otDevice;

    private OtDevice insertedOtDevice;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static OtDevice createEntity() {
        return new OtDevice()
            .description(DEFAULT_DESCRIPTION)
            .name(DEFAULT_NAME)
            .ipAddress(DEFAULT_IP_ADDRESS)
            .memo(DEFAULT_MEMO)
            .model(DEFAULT_MODEL)
            .location(DEFAULT_LOCATION)
            .subnetMask(DEFAULT_SUBNET_MASK)
            .userName(DEFAULT_USER_NAME)
            .password(DEFAULT_PASSWORD)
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
    public static OtDevice createUpdatedEntity() {
        return new OtDevice()
            .description(UPDATED_DESCRIPTION)
            .name(UPDATED_NAME)
            .ipAddress(UPDATED_IP_ADDRESS)
            .memo(UPDATED_MEMO)
            .model(UPDATED_MODEL)
            .location(UPDATED_LOCATION)
            .subnetMask(UPDATED_SUBNET_MASK)
            .userName(UPDATED_USER_NAME)
            .password(UPDATED_PASSWORD)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        otDevice = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedOtDevice != null) {
            otDeviceRepository.delete(insertedOtDevice);
            insertedOtDevice = null;
        }
    }

    @Test
    @Transactional
    void createOtDevice() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the OtDevice
        OtDeviceDTO otDeviceDTO = otDeviceMapper.toDto(otDevice);
        var returnedOtDeviceDTO = om.readValue(
            restOtDeviceMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(otDeviceDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            OtDeviceDTO.class
        );

        // Validate the OtDevice in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedOtDevice = otDeviceMapper.toEntity(returnedOtDeviceDTO);
        assertOtDeviceUpdatableFieldsEquals(returnedOtDevice, getPersistedOtDevice(returnedOtDevice));

        insertedOtDevice = returnedOtDevice;
    }

    @Test
    @Transactional
    void createOtDeviceWithExistingId() throws Exception {
        // Create the OtDevice with an existing ID
        otDevice.setId(1L);
        OtDeviceDTO otDeviceDTO = otDeviceMapper.toDto(otDevice);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restOtDeviceMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(otDeviceDTO)))
            .andExpect(status().isBadRequest());

        // Validate the OtDevice in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllOtDevices() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList
        restOtDeviceMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(otDevice.getId().intValue())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].ipAddress").value(hasItem(DEFAULT_IP_ADDRESS)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].model").value(hasItem(DEFAULT_MODEL)))
            .andExpect(jsonPath("$.[*].location").value(hasItem(DEFAULT_LOCATION)))
            .andExpect(jsonPath("$.[*].subnetMask").value(hasItem(DEFAULT_SUBNET_MASK)))
            .andExpect(jsonPath("$.[*].userName").value(hasItem(DEFAULT_USER_NAME)))
            .andExpect(jsonPath("$.[*].password").value(hasItem(DEFAULT_PASSWORD)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getOtDevice() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get the otDevice
        restOtDeviceMockMvc
            .perform(get(ENTITY_API_URL_ID, otDevice.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(otDevice.getId().intValue()))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.ipAddress").value(DEFAULT_IP_ADDRESS))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.model").value(DEFAULT_MODEL))
            .andExpect(jsonPath("$.location").value(DEFAULT_LOCATION))
            .andExpect(jsonPath("$.subnetMask").value(DEFAULT_SUBNET_MASK))
            .andExpect(jsonPath("$.userName").value(DEFAULT_USER_NAME))
            .andExpect(jsonPath("$.password").value(DEFAULT_PASSWORD))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getOtDevicesByIdFiltering() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        Long id = otDevice.getId();

        defaultOtDeviceFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultOtDeviceFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultOtDeviceFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllOtDevicesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where description equals to
        defaultOtDeviceFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllOtDevicesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where description in
        defaultOtDeviceFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllOtDevicesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where description is not null
        defaultOtDeviceFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllOtDevicesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where description contains
        defaultOtDeviceFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllOtDevicesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where description does not contain
        defaultOtDeviceFiltering("description.doesNotContain=" + UPDATED_DESCRIPTION, "description.doesNotContain=" + DEFAULT_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllOtDevicesByNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where name equals to
        defaultOtDeviceFiltering("name.equals=" + DEFAULT_NAME, "name.equals=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllOtDevicesByNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where name in
        defaultOtDeviceFiltering("name.in=" + DEFAULT_NAME + "," + UPDATED_NAME, "name.in=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllOtDevicesByNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where name is not null
        defaultOtDeviceFiltering("name.specified=true", "name.specified=false");
    }

    @Test
    @Transactional
    void getAllOtDevicesByNameContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where name contains
        defaultOtDeviceFiltering("name.contains=" + DEFAULT_NAME, "name.contains=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllOtDevicesByNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where name does not contain
        defaultOtDeviceFiltering("name.doesNotContain=" + UPDATED_NAME, "name.doesNotContain=" + DEFAULT_NAME);
    }

    @Test
    @Transactional
    void getAllOtDevicesByIpAddressIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where ipAddress equals to
        defaultOtDeviceFiltering("ipAddress.equals=" + DEFAULT_IP_ADDRESS, "ipAddress.equals=" + UPDATED_IP_ADDRESS);
    }

    @Test
    @Transactional
    void getAllOtDevicesByIpAddressIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where ipAddress in
        defaultOtDeviceFiltering("ipAddress.in=" + DEFAULT_IP_ADDRESS + "," + UPDATED_IP_ADDRESS, "ipAddress.in=" + UPDATED_IP_ADDRESS);
    }

    @Test
    @Transactional
    void getAllOtDevicesByIpAddressIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where ipAddress is not null
        defaultOtDeviceFiltering("ipAddress.specified=true", "ipAddress.specified=false");
    }

    @Test
    @Transactional
    void getAllOtDevicesByIpAddressContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where ipAddress contains
        defaultOtDeviceFiltering("ipAddress.contains=" + DEFAULT_IP_ADDRESS, "ipAddress.contains=" + UPDATED_IP_ADDRESS);
    }

    @Test
    @Transactional
    void getAllOtDevicesByIpAddressNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where ipAddress does not contain
        defaultOtDeviceFiltering("ipAddress.doesNotContain=" + UPDATED_IP_ADDRESS, "ipAddress.doesNotContain=" + DEFAULT_IP_ADDRESS);
    }

    @Test
    @Transactional
    void getAllOtDevicesByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where memo equals to
        defaultOtDeviceFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllOtDevicesByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where memo in
        defaultOtDeviceFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllOtDevicesByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where memo is not null
        defaultOtDeviceFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllOtDevicesByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where memo contains
        defaultOtDeviceFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllOtDevicesByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where memo does not contain
        defaultOtDeviceFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllOtDevicesByModelIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where model equals to
        defaultOtDeviceFiltering("model.equals=" + DEFAULT_MODEL, "model.equals=" + UPDATED_MODEL);
    }

    @Test
    @Transactional
    void getAllOtDevicesByModelIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where model in
        defaultOtDeviceFiltering("model.in=" + DEFAULT_MODEL + "," + UPDATED_MODEL, "model.in=" + UPDATED_MODEL);
    }

    @Test
    @Transactional
    void getAllOtDevicesByModelIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where model is not null
        defaultOtDeviceFiltering("model.specified=true", "model.specified=false");
    }

    @Test
    @Transactional
    void getAllOtDevicesByModelContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where model contains
        defaultOtDeviceFiltering("model.contains=" + DEFAULT_MODEL, "model.contains=" + UPDATED_MODEL);
    }

    @Test
    @Transactional
    void getAllOtDevicesByModelNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where model does not contain
        defaultOtDeviceFiltering("model.doesNotContain=" + UPDATED_MODEL, "model.doesNotContain=" + DEFAULT_MODEL);
    }

    @Test
    @Transactional
    void getAllOtDevicesByLocationIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where location equals to
        defaultOtDeviceFiltering("location.equals=" + DEFAULT_LOCATION, "location.equals=" + UPDATED_LOCATION);
    }

    @Test
    @Transactional
    void getAllOtDevicesByLocationIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where location in
        defaultOtDeviceFiltering("location.in=" + DEFAULT_LOCATION + "," + UPDATED_LOCATION, "location.in=" + UPDATED_LOCATION);
    }

    @Test
    @Transactional
    void getAllOtDevicesByLocationIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where location is not null
        defaultOtDeviceFiltering("location.specified=true", "location.specified=false");
    }

    @Test
    @Transactional
    void getAllOtDevicesByLocationContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where location contains
        defaultOtDeviceFiltering("location.contains=" + DEFAULT_LOCATION, "location.contains=" + UPDATED_LOCATION);
    }

    @Test
    @Transactional
    void getAllOtDevicesByLocationNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where location does not contain
        defaultOtDeviceFiltering("location.doesNotContain=" + UPDATED_LOCATION, "location.doesNotContain=" + DEFAULT_LOCATION);
    }

    @Test
    @Transactional
    void getAllOtDevicesBySubnetMaskIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where subnetMask equals to
        defaultOtDeviceFiltering("subnetMask.equals=" + DEFAULT_SUBNET_MASK, "subnetMask.equals=" + UPDATED_SUBNET_MASK);
    }

    @Test
    @Transactional
    void getAllOtDevicesBySubnetMaskIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where subnetMask in
        defaultOtDeviceFiltering(
            "subnetMask.in=" + DEFAULT_SUBNET_MASK + "," + UPDATED_SUBNET_MASK,
            "subnetMask.in=" + UPDATED_SUBNET_MASK
        );
    }

    @Test
    @Transactional
    void getAllOtDevicesBySubnetMaskIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where subnetMask is not null
        defaultOtDeviceFiltering("subnetMask.specified=true", "subnetMask.specified=false");
    }

    @Test
    @Transactional
    void getAllOtDevicesBySubnetMaskContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where subnetMask contains
        defaultOtDeviceFiltering("subnetMask.contains=" + DEFAULT_SUBNET_MASK, "subnetMask.contains=" + UPDATED_SUBNET_MASK);
    }

    @Test
    @Transactional
    void getAllOtDevicesBySubnetMaskNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where subnetMask does not contain
        defaultOtDeviceFiltering("subnetMask.doesNotContain=" + UPDATED_SUBNET_MASK, "subnetMask.doesNotContain=" + DEFAULT_SUBNET_MASK);
    }

    @Test
    @Transactional
    void getAllOtDevicesByUserNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where userName equals to
        defaultOtDeviceFiltering("userName.equals=" + DEFAULT_USER_NAME, "userName.equals=" + UPDATED_USER_NAME);
    }

    @Test
    @Transactional
    void getAllOtDevicesByUserNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where userName in
        defaultOtDeviceFiltering("userName.in=" + DEFAULT_USER_NAME + "," + UPDATED_USER_NAME, "userName.in=" + UPDATED_USER_NAME);
    }

    @Test
    @Transactional
    void getAllOtDevicesByUserNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where userName is not null
        defaultOtDeviceFiltering("userName.specified=true", "userName.specified=false");
    }

    @Test
    @Transactional
    void getAllOtDevicesByUserNameContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where userName contains
        defaultOtDeviceFiltering("userName.contains=" + DEFAULT_USER_NAME, "userName.contains=" + UPDATED_USER_NAME);
    }

    @Test
    @Transactional
    void getAllOtDevicesByUserNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where userName does not contain
        defaultOtDeviceFiltering("userName.doesNotContain=" + UPDATED_USER_NAME, "userName.doesNotContain=" + DEFAULT_USER_NAME);
    }

    @Test
    @Transactional
    void getAllOtDevicesByPasswordIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where password equals to
        defaultOtDeviceFiltering("password.equals=" + DEFAULT_PASSWORD, "password.equals=" + UPDATED_PASSWORD);
    }

    @Test
    @Transactional
    void getAllOtDevicesByPasswordIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where password in
        defaultOtDeviceFiltering("password.in=" + DEFAULT_PASSWORD + "," + UPDATED_PASSWORD, "password.in=" + UPDATED_PASSWORD);
    }

    @Test
    @Transactional
    void getAllOtDevicesByPasswordIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where password is not null
        defaultOtDeviceFiltering("password.specified=true", "password.specified=false");
    }

    @Test
    @Transactional
    void getAllOtDevicesByPasswordContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where password contains
        defaultOtDeviceFiltering("password.contains=" + DEFAULT_PASSWORD, "password.contains=" + UPDATED_PASSWORD);
    }

    @Test
    @Transactional
    void getAllOtDevicesByPasswordNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where password does not contain
        defaultOtDeviceFiltering("password.doesNotContain=" + UPDATED_PASSWORD, "password.doesNotContain=" + DEFAULT_PASSWORD);
    }

    @Test
    @Transactional
    void getAllOtDevicesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where createdBy equals to
        defaultOtDeviceFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllOtDevicesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where createdBy in
        defaultOtDeviceFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllOtDevicesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where createdBy is not null
        defaultOtDeviceFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllOtDevicesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where createdBy contains
        defaultOtDeviceFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllOtDevicesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where createdBy does not contain
        defaultOtDeviceFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllOtDevicesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where createdDate equals to
        defaultOtDeviceFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllOtDevicesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where createdDate in
        defaultOtDeviceFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllOtDevicesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where createdDate is not null
        defaultOtDeviceFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllOtDevicesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where lastModifiedBy equals to
        defaultOtDeviceFiltering("lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY, "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY);
    }

    @Test
    @Transactional
    void getAllOtDevicesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where lastModifiedBy in
        defaultOtDeviceFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOtDevicesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where lastModifiedBy is not null
        defaultOtDeviceFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllOtDevicesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where lastModifiedBy contains
        defaultOtDeviceFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOtDevicesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where lastModifiedBy does not contain
        defaultOtDeviceFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllOtDevicesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where lastModifiedDate equals to
        defaultOtDeviceFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllOtDevicesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where lastModifiedDate in
        defaultOtDeviceFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllOtDevicesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        // Get all the otDeviceList where lastModifiedDate is not null
        defaultOtDeviceFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultOtDeviceFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultOtDeviceShouldBeFound(shouldBeFound);
        defaultOtDeviceShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultOtDeviceShouldBeFound(String filter) throws Exception {
        restOtDeviceMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(otDevice.getId().intValue())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].ipAddress").value(hasItem(DEFAULT_IP_ADDRESS)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].model").value(hasItem(DEFAULT_MODEL)))
            .andExpect(jsonPath("$.[*].location").value(hasItem(DEFAULT_LOCATION)))
            .andExpect(jsonPath("$.[*].subnetMask").value(hasItem(DEFAULT_SUBNET_MASK)))
            .andExpect(jsonPath("$.[*].userName").value(hasItem(DEFAULT_USER_NAME)))
            .andExpect(jsonPath("$.[*].password").value(hasItem(DEFAULT_PASSWORD)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restOtDeviceMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultOtDeviceShouldNotBeFound(String filter) throws Exception {
        restOtDeviceMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restOtDeviceMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingOtDevice() throws Exception {
        // Get the otDevice
        restOtDeviceMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingOtDevice() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the otDevice
        OtDevice updatedOtDevice = otDeviceRepository.findById(otDevice.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedOtDevice are not directly saved in db
        em.detach(updatedOtDevice);
        updatedOtDevice
            .description(UPDATED_DESCRIPTION)
            .name(UPDATED_NAME)
            .ipAddress(UPDATED_IP_ADDRESS)
            .memo(UPDATED_MEMO)
            .model(UPDATED_MODEL)
            .location(UPDATED_LOCATION)
            .subnetMask(UPDATED_SUBNET_MASK)
            .userName(UPDATED_USER_NAME)
            .password(UPDATED_PASSWORD)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        OtDeviceDTO otDeviceDTO = otDeviceMapper.toDto(updatedOtDevice);

        restOtDeviceMockMvc
            .perform(
                put(ENTITY_API_URL_ID, otDeviceDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(otDeviceDTO))
            )
            .andExpect(status().isOk());

        // Validate the OtDevice in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedOtDeviceToMatchAllProperties(updatedOtDevice);
    }

    @Test
    @Transactional
    void putNonExistingOtDevice() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        otDevice.setId(longCount.incrementAndGet());

        // Create the OtDevice
        OtDeviceDTO otDeviceDTO = otDeviceMapper.toDto(otDevice);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOtDeviceMockMvc
            .perform(
                put(ENTITY_API_URL_ID, otDeviceDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(otDeviceDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OtDevice in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchOtDevice() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        otDevice.setId(longCount.incrementAndGet());

        // Create the OtDevice
        OtDeviceDTO otDeviceDTO = otDeviceMapper.toDto(otDevice);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOtDeviceMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(otDeviceDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OtDevice in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamOtDevice() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        otDevice.setId(longCount.incrementAndGet());

        // Create the OtDevice
        OtDeviceDTO otDeviceDTO = otDeviceMapper.toDto(otDevice);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOtDeviceMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(otDeviceDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the OtDevice in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateOtDeviceWithPatch() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the otDevice using partial update
        OtDevice partialUpdatedOtDevice = new OtDevice();
        partialUpdatedOtDevice.setId(otDevice.getId());

        partialUpdatedOtDevice
            .name(UPDATED_NAME)
            .ipAddress(UPDATED_IP_ADDRESS)
            .memo(UPDATED_MEMO)
            .location(UPDATED_LOCATION)
            .subnetMask(UPDATED_SUBNET_MASK)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restOtDeviceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOtDevice.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOtDevice))
            )
            .andExpect(status().isOk());

        // Validate the OtDevice in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOtDeviceUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedOtDevice, otDevice), getPersistedOtDevice(otDevice));
    }

    @Test
    @Transactional
    void fullUpdateOtDeviceWithPatch() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the otDevice using partial update
        OtDevice partialUpdatedOtDevice = new OtDevice();
        partialUpdatedOtDevice.setId(otDevice.getId());

        partialUpdatedOtDevice
            .description(UPDATED_DESCRIPTION)
            .name(UPDATED_NAME)
            .ipAddress(UPDATED_IP_ADDRESS)
            .memo(UPDATED_MEMO)
            .model(UPDATED_MODEL)
            .location(UPDATED_LOCATION)
            .subnetMask(UPDATED_SUBNET_MASK)
            .userName(UPDATED_USER_NAME)
            .password(UPDATED_PASSWORD)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restOtDeviceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOtDevice.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOtDevice))
            )
            .andExpect(status().isOk());

        // Validate the OtDevice in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOtDeviceUpdatableFieldsEquals(partialUpdatedOtDevice, getPersistedOtDevice(partialUpdatedOtDevice));
    }

    @Test
    @Transactional
    void patchNonExistingOtDevice() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        otDevice.setId(longCount.incrementAndGet());

        // Create the OtDevice
        OtDeviceDTO otDeviceDTO = otDeviceMapper.toDto(otDevice);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOtDeviceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, otDeviceDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(otDeviceDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OtDevice in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchOtDevice() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        otDevice.setId(longCount.incrementAndGet());

        // Create the OtDevice
        OtDeviceDTO otDeviceDTO = otDeviceMapper.toDto(otDevice);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOtDeviceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(otDeviceDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OtDevice in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamOtDevice() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        otDevice.setId(longCount.incrementAndGet());

        // Create the OtDevice
        OtDeviceDTO otDeviceDTO = otDeviceMapper.toDto(otDevice);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOtDeviceMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(otDeviceDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the OtDevice in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteOtDevice() throws Exception {
        // Initialize the database
        insertedOtDevice = otDeviceRepository.saveAndFlush(otDevice);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the otDevice
        restOtDeviceMockMvc
            .perform(delete(ENTITY_API_URL_ID, otDevice.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return otDeviceRepository.count();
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

    protected OtDevice getPersistedOtDevice(OtDevice otDevice) {
        return otDeviceRepository.findById(otDevice.getId()).orElseThrow();
    }

    protected void assertPersistedOtDeviceToMatchAllProperties(OtDevice expectedOtDevice) {
        assertOtDeviceAllPropertiesEquals(expectedOtDevice, getPersistedOtDevice(expectedOtDevice));
    }

    protected void assertPersistedOtDeviceToMatchUpdatableProperties(OtDevice expectedOtDevice) {
        assertOtDeviceAllUpdatablePropertiesEquals(expectedOtDevice, getPersistedOtDevice(expectedOtDevice));
    }
}
