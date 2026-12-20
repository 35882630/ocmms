package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.SpecialEquipmentAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.SpecialEquipment;
import com.ocmms.cmms.repository.SpecialEquipmentRepository;
import com.ocmms.cmms.service.dto.SpecialEquipmentDTO;
import com.ocmms.cmms.service.mapper.SpecialEquipmentMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.LocalDate;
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
 * Integration tests for the {@link SpecialEquipmentResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class SpecialEquipmentResourceIT {

    private static final LocalDate DEFAULT_BUILD_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_BUILD_DATE = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_BUILD_DATE = LocalDate.ofEpochDay(-1L);

    private static final String DEFAULT_BUILD_UNIT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_BUILD_UNIT_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_BUILD_UNIT_UNIT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_BUILD_UNIT_UNIT_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_UNIT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_UNIT_NAME = "BBBBBBBBBB";

    private static final Integer DEFAULT_DES_USE_DATE = 1;
    private static final Integer UPDATED_DES_USE_DATE = 2;
    private static final Integer SMALLER_DES_USE_DATE = 1 - 1;

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/special-equipments";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private SpecialEquipmentRepository specialEquipmentRepository;

    @Autowired
    private SpecialEquipmentMapper specialEquipmentMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restSpecialEquipmentMockMvc;

    private SpecialEquipment specialEquipment;

    private SpecialEquipment insertedSpecialEquipment;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static SpecialEquipment createEntity() {
        return new SpecialEquipment()
            .buildDate(DEFAULT_BUILD_DATE)
            .buildUnitName(DEFAULT_BUILD_UNIT_NAME)
            .buildUnitUnitCode(DEFAULT_BUILD_UNIT_UNIT_CODE)
            .unitName(DEFAULT_UNIT_NAME)
            .desUseDate(DEFAULT_DES_USE_DATE)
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
    public static SpecialEquipment createUpdatedEntity() {
        return new SpecialEquipment()
            .buildDate(UPDATED_BUILD_DATE)
            .buildUnitName(UPDATED_BUILD_UNIT_NAME)
            .buildUnitUnitCode(UPDATED_BUILD_UNIT_UNIT_CODE)
            .unitName(UPDATED_UNIT_NAME)
            .desUseDate(UPDATED_DES_USE_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        specialEquipment = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedSpecialEquipment != null) {
            specialEquipmentRepository.delete(insertedSpecialEquipment);
            insertedSpecialEquipment = null;
        }
    }

    @Test
    @Transactional
    void createSpecialEquipment() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the SpecialEquipment
        SpecialEquipmentDTO specialEquipmentDTO = specialEquipmentMapper.toDto(specialEquipment);
        var returnedSpecialEquipmentDTO = om.readValue(
            restSpecialEquipmentMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(specialEquipmentDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            SpecialEquipmentDTO.class
        );

        // Validate the SpecialEquipment in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedSpecialEquipment = specialEquipmentMapper.toEntity(returnedSpecialEquipmentDTO);
        assertSpecialEquipmentUpdatableFieldsEquals(returnedSpecialEquipment, getPersistedSpecialEquipment(returnedSpecialEquipment));

        insertedSpecialEquipment = returnedSpecialEquipment;
    }

    @Test
    @Transactional
    void createSpecialEquipmentWithExistingId() throws Exception {
        // Create the SpecialEquipment with an existing ID
        specialEquipment.setId(1L);
        SpecialEquipmentDTO specialEquipmentDTO = specialEquipmentMapper.toDto(specialEquipment);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restSpecialEquipmentMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(specialEquipmentDTO)))
            .andExpect(status().isBadRequest());

        // Validate the SpecialEquipment in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllSpecialEquipments() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList
        restSpecialEquipmentMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(specialEquipment.getId().intValue())))
            .andExpect(jsonPath("$.[*].buildDate").value(hasItem(DEFAULT_BUILD_DATE.toString())))
            .andExpect(jsonPath("$.[*].buildUnitName").value(hasItem(DEFAULT_BUILD_UNIT_NAME)))
            .andExpect(jsonPath("$.[*].buildUnitUnitCode").value(hasItem(DEFAULT_BUILD_UNIT_UNIT_CODE)))
            .andExpect(jsonPath("$.[*].unitName").value(hasItem(DEFAULT_UNIT_NAME)))
            .andExpect(jsonPath("$.[*].desUseDate").value(hasItem(DEFAULT_DES_USE_DATE)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getSpecialEquipment() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get the specialEquipment
        restSpecialEquipmentMockMvc
            .perform(get(ENTITY_API_URL_ID, specialEquipment.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(specialEquipment.getId().intValue()))
            .andExpect(jsonPath("$.buildDate").value(DEFAULT_BUILD_DATE.toString()))
            .andExpect(jsonPath("$.buildUnitName").value(DEFAULT_BUILD_UNIT_NAME))
            .andExpect(jsonPath("$.buildUnitUnitCode").value(DEFAULT_BUILD_UNIT_UNIT_CODE))
            .andExpect(jsonPath("$.unitName").value(DEFAULT_UNIT_NAME))
            .andExpect(jsonPath("$.desUseDate").value(DEFAULT_DES_USE_DATE))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getSpecialEquipmentsByIdFiltering() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        Long id = specialEquipment.getId();

        defaultSpecialEquipmentFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultSpecialEquipmentFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultSpecialEquipmentFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildDate equals to
        defaultSpecialEquipmentFiltering("buildDate.equals=" + DEFAULT_BUILD_DATE, "buildDate.equals=" + UPDATED_BUILD_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildDate in
        defaultSpecialEquipmentFiltering(
            "buildDate.in=" + DEFAULT_BUILD_DATE + "," + UPDATED_BUILD_DATE,
            "buildDate.in=" + UPDATED_BUILD_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildDate is not null
        defaultSpecialEquipmentFiltering("buildDate.specified=true", "buildDate.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildDate is greater than or equal to
        defaultSpecialEquipmentFiltering(
            "buildDate.greaterThanOrEqual=" + DEFAULT_BUILD_DATE,
            "buildDate.greaterThanOrEqual=" + UPDATED_BUILD_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildDate is less than or equal to
        defaultSpecialEquipmentFiltering(
            "buildDate.lessThanOrEqual=" + DEFAULT_BUILD_DATE,
            "buildDate.lessThanOrEqual=" + SMALLER_BUILD_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildDate is less than
        defaultSpecialEquipmentFiltering("buildDate.lessThan=" + UPDATED_BUILD_DATE, "buildDate.lessThan=" + DEFAULT_BUILD_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildDate is greater than
        defaultSpecialEquipmentFiltering("buildDate.greaterThan=" + SMALLER_BUILD_DATE, "buildDate.greaterThan=" + DEFAULT_BUILD_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildUnitNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildUnitName equals to
        defaultSpecialEquipmentFiltering(
            "buildUnitName.equals=" + DEFAULT_BUILD_UNIT_NAME,
            "buildUnitName.equals=" + UPDATED_BUILD_UNIT_NAME
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildUnitNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildUnitName in
        defaultSpecialEquipmentFiltering(
            "buildUnitName.in=" + DEFAULT_BUILD_UNIT_NAME + "," + UPDATED_BUILD_UNIT_NAME,
            "buildUnitName.in=" + UPDATED_BUILD_UNIT_NAME
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildUnitNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildUnitName is not null
        defaultSpecialEquipmentFiltering("buildUnitName.specified=true", "buildUnitName.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildUnitNameContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildUnitName contains
        defaultSpecialEquipmentFiltering(
            "buildUnitName.contains=" + DEFAULT_BUILD_UNIT_NAME,
            "buildUnitName.contains=" + UPDATED_BUILD_UNIT_NAME
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildUnitNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildUnitName does not contain
        defaultSpecialEquipmentFiltering(
            "buildUnitName.doesNotContain=" + UPDATED_BUILD_UNIT_NAME,
            "buildUnitName.doesNotContain=" + DEFAULT_BUILD_UNIT_NAME
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildUnitUnitCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildUnitUnitCode equals to
        defaultSpecialEquipmentFiltering(
            "buildUnitUnitCode.equals=" + DEFAULT_BUILD_UNIT_UNIT_CODE,
            "buildUnitUnitCode.equals=" + UPDATED_BUILD_UNIT_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildUnitUnitCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildUnitUnitCode in
        defaultSpecialEquipmentFiltering(
            "buildUnitUnitCode.in=" + DEFAULT_BUILD_UNIT_UNIT_CODE + "," + UPDATED_BUILD_UNIT_UNIT_CODE,
            "buildUnitUnitCode.in=" + UPDATED_BUILD_UNIT_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildUnitUnitCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildUnitUnitCode is not null
        defaultSpecialEquipmentFiltering("buildUnitUnitCode.specified=true", "buildUnitUnitCode.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildUnitUnitCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildUnitUnitCode contains
        defaultSpecialEquipmentFiltering(
            "buildUnitUnitCode.contains=" + DEFAULT_BUILD_UNIT_UNIT_CODE,
            "buildUnitUnitCode.contains=" + UPDATED_BUILD_UNIT_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByBuildUnitUnitCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where buildUnitUnitCode does not contain
        defaultSpecialEquipmentFiltering(
            "buildUnitUnitCode.doesNotContain=" + UPDATED_BUILD_UNIT_UNIT_CODE,
            "buildUnitUnitCode.doesNotContain=" + DEFAULT_BUILD_UNIT_UNIT_CODE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUnitNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where unitName equals to
        defaultSpecialEquipmentFiltering("unitName.equals=" + DEFAULT_UNIT_NAME, "unitName.equals=" + UPDATED_UNIT_NAME);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUnitNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where unitName in
        defaultSpecialEquipmentFiltering("unitName.in=" + DEFAULT_UNIT_NAME + "," + UPDATED_UNIT_NAME, "unitName.in=" + UPDATED_UNIT_NAME);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUnitNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where unitName is not null
        defaultSpecialEquipmentFiltering("unitName.specified=true", "unitName.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUnitNameContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where unitName contains
        defaultSpecialEquipmentFiltering("unitName.contains=" + DEFAULT_UNIT_NAME, "unitName.contains=" + UPDATED_UNIT_NAME);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByUnitNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where unitName does not contain
        defaultSpecialEquipmentFiltering("unitName.doesNotContain=" + UPDATED_UNIT_NAME, "unitName.doesNotContain=" + DEFAULT_UNIT_NAME);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesUseDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where desUseDate equals to
        defaultSpecialEquipmentFiltering("desUseDate.equals=" + DEFAULT_DES_USE_DATE, "desUseDate.equals=" + UPDATED_DES_USE_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesUseDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where desUseDate in
        defaultSpecialEquipmentFiltering(
            "desUseDate.in=" + DEFAULT_DES_USE_DATE + "," + UPDATED_DES_USE_DATE,
            "desUseDate.in=" + UPDATED_DES_USE_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesUseDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where desUseDate is not null
        defaultSpecialEquipmentFiltering("desUseDate.specified=true", "desUseDate.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesUseDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where desUseDate is greater than or equal to
        defaultSpecialEquipmentFiltering(
            "desUseDate.greaterThanOrEqual=" + DEFAULT_DES_USE_DATE,
            "desUseDate.greaterThanOrEqual=" + UPDATED_DES_USE_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesUseDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where desUseDate is less than or equal to
        defaultSpecialEquipmentFiltering(
            "desUseDate.lessThanOrEqual=" + DEFAULT_DES_USE_DATE,
            "desUseDate.lessThanOrEqual=" + SMALLER_DES_USE_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesUseDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where desUseDate is less than
        defaultSpecialEquipmentFiltering("desUseDate.lessThan=" + UPDATED_DES_USE_DATE, "desUseDate.lessThan=" + DEFAULT_DES_USE_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByDesUseDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where desUseDate is greater than
        defaultSpecialEquipmentFiltering(
            "desUseDate.greaterThan=" + SMALLER_DES_USE_DATE,
            "desUseDate.greaterThan=" + DEFAULT_DES_USE_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where createdBy equals to
        defaultSpecialEquipmentFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where createdBy in
        defaultSpecialEquipmentFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where createdBy is not null
        defaultSpecialEquipmentFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where createdBy contains
        defaultSpecialEquipmentFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where createdBy does not contain
        defaultSpecialEquipmentFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where createdDate equals to
        defaultSpecialEquipmentFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where createdDate in
        defaultSpecialEquipmentFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where createdDate is not null
        defaultSpecialEquipmentFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where lastModifiedBy equals to
        defaultSpecialEquipmentFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where lastModifiedBy in
        defaultSpecialEquipmentFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where lastModifiedBy is not null
        defaultSpecialEquipmentFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where lastModifiedBy contains
        defaultSpecialEquipmentFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where lastModifiedBy does not contain
        defaultSpecialEquipmentFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where lastModifiedDate equals to
        defaultSpecialEquipmentFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where lastModifiedDate in
        defaultSpecialEquipmentFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllSpecialEquipmentsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        // Get all the specialEquipmentList where lastModifiedDate is not null
        defaultSpecialEquipmentFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultSpecialEquipmentFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultSpecialEquipmentShouldBeFound(shouldBeFound);
        defaultSpecialEquipmentShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultSpecialEquipmentShouldBeFound(String filter) throws Exception {
        restSpecialEquipmentMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(specialEquipment.getId().intValue())))
            .andExpect(jsonPath("$.[*].buildDate").value(hasItem(DEFAULT_BUILD_DATE.toString())))
            .andExpect(jsonPath("$.[*].buildUnitName").value(hasItem(DEFAULT_BUILD_UNIT_NAME)))
            .andExpect(jsonPath("$.[*].buildUnitUnitCode").value(hasItem(DEFAULT_BUILD_UNIT_UNIT_CODE)))
            .andExpect(jsonPath("$.[*].unitName").value(hasItem(DEFAULT_UNIT_NAME)))
            .andExpect(jsonPath("$.[*].desUseDate").value(hasItem(DEFAULT_DES_USE_DATE)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restSpecialEquipmentMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultSpecialEquipmentShouldNotBeFound(String filter) throws Exception {
        restSpecialEquipmentMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restSpecialEquipmentMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingSpecialEquipment() throws Exception {
        // Get the specialEquipment
        restSpecialEquipmentMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingSpecialEquipment() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the specialEquipment
        SpecialEquipment updatedSpecialEquipment = specialEquipmentRepository.findById(specialEquipment.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedSpecialEquipment are not directly saved in db
        em.detach(updatedSpecialEquipment);
        updatedSpecialEquipment
            .buildDate(UPDATED_BUILD_DATE)
            .buildUnitName(UPDATED_BUILD_UNIT_NAME)
            .buildUnitUnitCode(UPDATED_BUILD_UNIT_UNIT_CODE)
            .unitName(UPDATED_UNIT_NAME)
            .desUseDate(UPDATED_DES_USE_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        SpecialEquipmentDTO specialEquipmentDTO = specialEquipmentMapper.toDto(updatedSpecialEquipment);

        restSpecialEquipmentMockMvc
            .perform(
                put(ENTITY_API_URL_ID, specialEquipmentDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(specialEquipmentDTO))
            )
            .andExpect(status().isOk());

        // Validate the SpecialEquipment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedSpecialEquipmentToMatchAllProperties(updatedSpecialEquipment);
    }

    @Test
    @Transactional
    void putNonExistingSpecialEquipment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        specialEquipment.setId(longCount.incrementAndGet());

        // Create the SpecialEquipment
        SpecialEquipmentDTO specialEquipmentDTO = specialEquipmentMapper.toDto(specialEquipment);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSpecialEquipmentMockMvc
            .perform(
                put(ENTITY_API_URL_ID, specialEquipmentDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(specialEquipmentDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SpecialEquipment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchSpecialEquipment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        specialEquipment.setId(longCount.incrementAndGet());

        // Create the SpecialEquipment
        SpecialEquipmentDTO specialEquipmentDTO = specialEquipmentMapper.toDto(specialEquipment);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSpecialEquipmentMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(specialEquipmentDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SpecialEquipment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamSpecialEquipment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        specialEquipment.setId(longCount.incrementAndGet());

        // Create the SpecialEquipment
        SpecialEquipmentDTO specialEquipmentDTO = specialEquipmentMapper.toDto(specialEquipment);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSpecialEquipmentMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(specialEquipmentDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the SpecialEquipment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateSpecialEquipmentWithPatch() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the specialEquipment using partial update
        SpecialEquipment partialUpdatedSpecialEquipment = new SpecialEquipment();
        partialUpdatedSpecialEquipment.setId(specialEquipment.getId());

        partialUpdatedSpecialEquipment
            .buildUnitName(UPDATED_BUILD_UNIT_NAME)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restSpecialEquipmentMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSpecialEquipment.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSpecialEquipment))
            )
            .andExpect(status().isOk());

        // Validate the SpecialEquipment in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSpecialEquipmentUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedSpecialEquipment, specialEquipment),
            getPersistedSpecialEquipment(specialEquipment)
        );
    }

    @Test
    @Transactional
    void fullUpdateSpecialEquipmentWithPatch() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the specialEquipment using partial update
        SpecialEquipment partialUpdatedSpecialEquipment = new SpecialEquipment();
        partialUpdatedSpecialEquipment.setId(specialEquipment.getId());

        partialUpdatedSpecialEquipment
            .buildDate(UPDATED_BUILD_DATE)
            .buildUnitName(UPDATED_BUILD_UNIT_NAME)
            .buildUnitUnitCode(UPDATED_BUILD_UNIT_UNIT_CODE)
            .unitName(UPDATED_UNIT_NAME)
            .desUseDate(UPDATED_DES_USE_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restSpecialEquipmentMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSpecialEquipment.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSpecialEquipment))
            )
            .andExpect(status().isOk());

        // Validate the SpecialEquipment in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSpecialEquipmentUpdatableFieldsEquals(
            partialUpdatedSpecialEquipment,
            getPersistedSpecialEquipment(partialUpdatedSpecialEquipment)
        );
    }

    @Test
    @Transactional
    void patchNonExistingSpecialEquipment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        specialEquipment.setId(longCount.incrementAndGet());

        // Create the SpecialEquipment
        SpecialEquipmentDTO specialEquipmentDTO = specialEquipmentMapper.toDto(specialEquipment);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSpecialEquipmentMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, specialEquipmentDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(specialEquipmentDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SpecialEquipment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchSpecialEquipment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        specialEquipment.setId(longCount.incrementAndGet());

        // Create the SpecialEquipment
        SpecialEquipmentDTO specialEquipmentDTO = specialEquipmentMapper.toDto(specialEquipment);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSpecialEquipmentMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(specialEquipmentDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SpecialEquipment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamSpecialEquipment() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        specialEquipment.setId(longCount.incrementAndGet());

        // Create the SpecialEquipment
        SpecialEquipmentDTO specialEquipmentDTO = specialEquipmentMapper.toDto(specialEquipment);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSpecialEquipmentMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(specialEquipmentDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the SpecialEquipment in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteSpecialEquipment() throws Exception {
        // Initialize the database
        insertedSpecialEquipment = specialEquipmentRepository.saveAndFlush(specialEquipment);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the specialEquipment
        restSpecialEquipmentMockMvc
            .perform(delete(ENTITY_API_URL_ID, specialEquipment.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return specialEquipmentRepository.count();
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

    protected SpecialEquipment getPersistedSpecialEquipment(SpecialEquipment specialEquipment) {
        return specialEquipmentRepository.findById(specialEquipment.getId()).orElseThrow();
    }

    protected void assertPersistedSpecialEquipmentToMatchAllProperties(SpecialEquipment expectedSpecialEquipment) {
        assertSpecialEquipmentAllPropertiesEquals(expectedSpecialEquipment, getPersistedSpecialEquipment(expectedSpecialEquipment));
    }

    protected void assertPersistedSpecialEquipmentToMatchUpdatableProperties(SpecialEquipment expectedSpecialEquipment) {
        assertSpecialEquipmentAllUpdatablePropertiesEquals(
            expectedSpecialEquipment,
            getPersistedSpecialEquipment(expectedSpecialEquipment)
        );
    }
}
