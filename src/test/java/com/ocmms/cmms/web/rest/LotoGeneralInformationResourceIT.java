package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.LotoGeneralInformationAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.LotoGeneralInformation;
import com.ocmms.cmms.repository.LotoGeneralInformationRepository;
import com.ocmms.cmms.service.dto.LotoGeneralInformationDTO;
import com.ocmms.cmms.service.mapper.LotoGeneralInformationMapper;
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
 * Integration tests for the {@link LotoGeneralInformationResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class LotoGeneralInformationResourceIT {

    private static final String DEFAULT_LOGO_URL = "AAAAAAAAAA";
    private static final String UPDATED_LOGO_URL = "BBBBBBBBBB";

    private static final String DEFAULT_PREPARATION = "AAAAAAAAAA";
    private static final String UPDATED_PREPARATION = "BBBBBBBBBB";

    private static final String DEFAULT_RESTORATION_ENERGY_SOURCE = "AAAAAAAAAA";
    private static final String UPDATED_RESTORATION_ENERGY_SOURCE = "BBBBBBBBBB";

    private static final String DEFAULT_SAFETY_REMINDER = "AAAAAAAAAA";
    private static final String UPDATED_SAFETY_REMINDER = "BBBBBBBBBB";

    private static final String DEFAULT_SHUTDOWN = "AAAAAAAAAA";
    private static final String UPDATED_SHUTDOWN = "BBBBBBBBBB";

    private static final String DEFAULT_TITLE = "AAAAAAAAAA";
    private static final String UPDATED_TITLE = "BBBBBBBBBB";

    private static final String DEFAULT_EXECUTION = "AAAAAAAAAA";
    private static final String UPDATED_EXECUTION = "BBBBBBBBBB";

    private static final String DEFAULT_POINT_REMINDER = "AAAAAAAAAA";
    private static final String UPDATED_POINT_REMINDER = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/loto-general-informations";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private LotoGeneralInformationRepository lotoGeneralInformationRepository;

    @Autowired
    private LotoGeneralInformationMapper lotoGeneralInformationMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restLotoGeneralInformationMockMvc;

    private LotoGeneralInformation lotoGeneralInformation;

    private LotoGeneralInformation insertedLotoGeneralInformation;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static LotoGeneralInformation createEntity() {
        return new LotoGeneralInformation()
            .logoUrl(DEFAULT_LOGO_URL)
            .preparation(DEFAULT_PREPARATION)
            .restorationEnergySource(DEFAULT_RESTORATION_ENERGY_SOURCE)
            .safetyReminder(DEFAULT_SAFETY_REMINDER)
            .shutdown(DEFAULT_SHUTDOWN)
            .title(DEFAULT_TITLE)
            .execution(DEFAULT_EXECUTION)
            .pointReminder(DEFAULT_POINT_REMINDER)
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
    public static LotoGeneralInformation createUpdatedEntity() {
        return new LotoGeneralInformation()
            .logoUrl(UPDATED_LOGO_URL)
            .preparation(UPDATED_PREPARATION)
            .restorationEnergySource(UPDATED_RESTORATION_ENERGY_SOURCE)
            .safetyReminder(UPDATED_SAFETY_REMINDER)
            .shutdown(UPDATED_SHUTDOWN)
            .title(UPDATED_TITLE)
            .execution(UPDATED_EXECUTION)
            .pointReminder(UPDATED_POINT_REMINDER)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        lotoGeneralInformation = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedLotoGeneralInformation != null) {
            lotoGeneralInformationRepository.delete(insertedLotoGeneralInformation);
            insertedLotoGeneralInformation = null;
        }
    }

    @Test
    @Transactional
    void createLotoGeneralInformation() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the LotoGeneralInformation
        LotoGeneralInformationDTO lotoGeneralInformationDTO = lotoGeneralInformationMapper.toDto(lotoGeneralInformation);
        var returnedLotoGeneralInformationDTO = om.readValue(
            restLotoGeneralInformationMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(lotoGeneralInformationDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            LotoGeneralInformationDTO.class
        );

        // Validate the LotoGeneralInformation in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedLotoGeneralInformation = lotoGeneralInformationMapper.toEntity(returnedLotoGeneralInformationDTO);
        assertLotoGeneralInformationUpdatableFieldsEquals(
            returnedLotoGeneralInformation,
            getPersistedLotoGeneralInformation(returnedLotoGeneralInformation)
        );

        insertedLotoGeneralInformation = returnedLotoGeneralInformation;
    }

    @Test
    @Transactional
    void createLotoGeneralInformationWithExistingId() throws Exception {
        // Create the LotoGeneralInformation with an existing ID
        lotoGeneralInformation.setId(1L);
        LotoGeneralInformationDTO lotoGeneralInformationDTO = lotoGeneralInformationMapper.toDto(lotoGeneralInformation);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restLotoGeneralInformationMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(lotoGeneralInformationDTO)))
            .andExpect(status().isBadRequest());

        // Validate the LotoGeneralInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformations() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList
        restLotoGeneralInformationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(lotoGeneralInformation.getId().intValue())))
            .andExpect(jsonPath("$.[*].logoUrl").value(hasItem(DEFAULT_LOGO_URL)))
            .andExpect(jsonPath("$.[*].preparation").value(hasItem(DEFAULT_PREPARATION)))
            .andExpect(jsonPath("$.[*].restorationEnergySource").value(hasItem(DEFAULT_RESTORATION_ENERGY_SOURCE)))
            .andExpect(jsonPath("$.[*].safetyReminder").value(hasItem(DEFAULT_SAFETY_REMINDER)))
            .andExpect(jsonPath("$.[*].shutdown").value(hasItem(DEFAULT_SHUTDOWN)))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].execution").value(hasItem(DEFAULT_EXECUTION)))
            .andExpect(jsonPath("$.[*].pointReminder").value(hasItem(DEFAULT_POINT_REMINDER)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getLotoGeneralInformation() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get the lotoGeneralInformation
        restLotoGeneralInformationMockMvc
            .perform(get(ENTITY_API_URL_ID, lotoGeneralInformation.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(lotoGeneralInformation.getId().intValue()))
            .andExpect(jsonPath("$.logoUrl").value(DEFAULT_LOGO_URL))
            .andExpect(jsonPath("$.preparation").value(DEFAULT_PREPARATION))
            .andExpect(jsonPath("$.restorationEnergySource").value(DEFAULT_RESTORATION_ENERGY_SOURCE))
            .andExpect(jsonPath("$.safetyReminder").value(DEFAULT_SAFETY_REMINDER))
            .andExpect(jsonPath("$.shutdown").value(DEFAULT_SHUTDOWN))
            .andExpect(jsonPath("$.title").value(DEFAULT_TITLE))
            .andExpect(jsonPath("$.execution").value(DEFAULT_EXECUTION))
            .andExpect(jsonPath("$.pointReminder").value(DEFAULT_POINT_REMINDER))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getLotoGeneralInformationsByIdFiltering() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        Long id = lotoGeneralInformation.getId();

        defaultLotoGeneralInformationFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultLotoGeneralInformationFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultLotoGeneralInformationFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByLogoUrlIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where logoUrl equals to
        defaultLotoGeneralInformationFiltering("logoUrl.equals=" + DEFAULT_LOGO_URL, "logoUrl.equals=" + UPDATED_LOGO_URL);
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByLogoUrlIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where logoUrl in
        defaultLotoGeneralInformationFiltering("logoUrl.in=" + DEFAULT_LOGO_URL + "," + UPDATED_LOGO_URL, "logoUrl.in=" + UPDATED_LOGO_URL);
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByLogoUrlIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where logoUrl is not null
        defaultLotoGeneralInformationFiltering("logoUrl.specified=true", "logoUrl.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByLogoUrlContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where logoUrl contains
        defaultLotoGeneralInformationFiltering("logoUrl.contains=" + DEFAULT_LOGO_URL, "logoUrl.contains=" + UPDATED_LOGO_URL);
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByLogoUrlNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where logoUrl does not contain
        defaultLotoGeneralInformationFiltering("logoUrl.doesNotContain=" + UPDATED_LOGO_URL, "logoUrl.doesNotContain=" + DEFAULT_LOGO_URL);
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByPreparationIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where preparation equals to
        defaultLotoGeneralInformationFiltering("preparation.equals=" + DEFAULT_PREPARATION, "preparation.equals=" + UPDATED_PREPARATION);
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByPreparationIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where preparation in
        defaultLotoGeneralInformationFiltering(
            "preparation.in=" + DEFAULT_PREPARATION + "," + UPDATED_PREPARATION,
            "preparation.in=" + UPDATED_PREPARATION
        );
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByPreparationIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where preparation is not null
        defaultLotoGeneralInformationFiltering("preparation.specified=true", "preparation.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByPreparationContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where preparation contains
        defaultLotoGeneralInformationFiltering(
            "preparation.contains=" + DEFAULT_PREPARATION,
            "preparation.contains=" + UPDATED_PREPARATION
        );
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByPreparationNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where preparation does not contain
        defaultLotoGeneralInformationFiltering(
            "preparation.doesNotContain=" + UPDATED_PREPARATION,
            "preparation.doesNotContain=" + DEFAULT_PREPARATION
        );
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByRestorationEnergySourceIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where restorationEnergySource equals to
        defaultLotoGeneralInformationFiltering(
            "restorationEnergySource.equals=" + DEFAULT_RESTORATION_ENERGY_SOURCE,
            "restorationEnergySource.equals=" + UPDATED_RESTORATION_ENERGY_SOURCE
        );
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByRestorationEnergySourceIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where restorationEnergySource in
        defaultLotoGeneralInformationFiltering(
            "restorationEnergySource.in=" + DEFAULT_RESTORATION_ENERGY_SOURCE + "," + UPDATED_RESTORATION_ENERGY_SOURCE,
            "restorationEnergySource.in=" + UPDATED_RESTORATION_ENERGY_SOURCE
        );
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByRestorationEnergySourceIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where restorationEnergySource is not null
        defaultLotoGeneralInformationFiltering("restorationEnergySource.specified=true", "restorationEnergySource.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByRestorationEnergySourceContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where restorationEnergySource contains
        defaultLotoGeneralInformationFiltering(
            "restorationEnergySource.contains=" + DEFAULT_RESTORATION_ENERGY_SOURCE,
            "restorationEnergySource.contains=" + UPDATED_RESTORATION_ENERGY_SOURCE
        );
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByRestorationEnergySourceNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where restorationEnergySource does not contain
        defaultLotoGeneralInformationFiltering(
            "restorationEnergySource.doesNotContain=" + UPDATED_RESTORATION_ENERGY_SOURCE,
            "restorationEnergySource.doesNotContain=" + DEFAULT_RESTORATION_ENERGY_SOURCE
        );
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsBySafetyReminderIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where safetyReminder equals to
        defaultLotoGeneralInformationFiltering(
            "safetyReminder.equals=" + DEFAULT_SAFETY_REMINDER,
            "safetyReminder.equals=" + UPDATED_SAFETY_REMINDER
        );
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsBySafetyReminderIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where safetyReminder in
        defaultLotoGeneralInformationFiltering(
            "safetyReminder.in=" + DEFAULT_SAFETY_REMINDER + "," + UPDATED_SAFETY_REMINDER,
            "safetyReminder.in=" + UPDATED_SAFETY_REMINDER
        );
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsBySafetyReminderIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where safetyReminder is not null
        defaultLotoGeneralInformationFiltering("safetyReminder.specified=true", "safetyReminder.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsBySafetyReminderContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where safetyReminder contains
        defaultLotoGeneralInformationFiltering(
            "safetyReminder.contains=" + DEFAULT_SAFETY_REMINDER,
            "safetyReminder.contains=" + UPDATED_SAFETY_REMINDER
        );
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsBySafetyReminderNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where safetyReminder does not contain
        defaultLotoGeneralInformationFiltering(
            "safetyReminder.doesNotContain=" + UPDATED_SAFETY_REMINDER,
            "safetyReminder.doesNotContain=" + DEFAULT_SAFETY_REMINDER
        );
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByShutdownIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where shutdown equals to
        defaultLotoGeneralInformationFiltering("shutdown.equals=" + DEFAULT_SHUTDOWN, "shutdown.equals=" + UPDATED_SHUTDOWN);
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByShutdownIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where shutdown in
        defaultLotoGeneralInformationFiltering(
            "shutdown.in=" + DEFAULT_SHUTDOWN + "," + UPDATED_SHUTDOWN,
            "shutdown.in=" + UPDATED_SHUTDOWN
        );
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByShutdownIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where shutdown is not null
        defaultLotoGeneralInformationFiltering("shutdown.specified=true", "shutdown.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByShutdownContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where shutdown contains
        defaultLotoGeneralInformationFiltering("shutdown.contains=" + DEFAULT_SHUTDOWN, "shutdown.contains=" + UPDATED_SHUTDOWN);
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByShutdownNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where shutdown does not contain
        defaultLotoGeneralInformationFiltering(
            "shutdown.doesNotContain=" + UPDATED_SHUTDOWN,
            "shutdown.doesNotContain=" + DEFAULT_SHUTDOWN
        );
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByTitleIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where title equals to
        defaultLotoGeneralInformationFiltering("title.equals=" + DEFAULT_TITLE, "title.equals=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByTitleIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where title in
        defaultLotoGeneralInformationFiltering("title.in=" + DEFAULT_TITLE + "," + UPDATED_TITLE, "title.in=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByTitleIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where title is not null
        defaultLotoGeneralInformationFiltering("title.specified=true", "title.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByTitleContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where title contains
        defaultLotoGeneralInformationFiltering("title.contains=" + DEFAULT_TITLE, "title.contains=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByTitleNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where title does not contain
        defaultLotoGeneralInformationFiltering("title.doesNotContain=" + UPDATED_TITLE, "title.doesNotContain=" + DEFAULT_TITLE);
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByExecutionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where execution equals to
        defaultLotoGeneralInformationFiltering("execution.equals=" + DEFAULT_EXECUTION, "execution.equals=" + UPDATED_EXECUTION);
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByExecutionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where execution in
        defaultLotoGeneralInformationFiltering(
            "execution.in=" + DEFAULT_EXECUTION + "," + UPDATED_EXECUTION,
            "execution.in=" + UPDATED_EXECUTION
        );
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByExecutionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where execution is not null
        defaultLotoGeneralInformationFiltering("execution.specified=true", "execution.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByExecutionContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where execution contains
        defaultLotoGeneralInformationFiltering("execution.contains=" + DEFAULT_EXECUTION, "execution.contains=" + UPDATED_EXECUTION);
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByExecutionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where execution does not contain
        defaultLotoGeneralInformationFiltering(
            "execution.doesNotContain=" + UPDATED_EXECUTION,
            "execution.doesNotContain=" + DEFAULT_EXECUTION
        );
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByPointReminderIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where pointReminder equals to
        defaultLotoGeneralInformationFiltering(
            "pointReminder.equals=" + DEFAULT_POINT_REMINDER,
            "pointReminder.equals=" + UPDATED_POINT_REMINDER
        );
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByPointReminderIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where pointReminder in
        defaultLotoGeneralInformationFiltering(
            "pointReminder.in=" + DEFAULT_POINT_REMINDER + "," + UPDATED_POINT_REMINDER,
            "pointReminder.in=" + UPDATED_POINT_REMINDER
        );
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByPointReminderIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where pointReminder is not null
        defaultLotoGeneralInformationFiltering("pointReminder.specified=true", "pointReminder.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByPointReminderContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where pointReminder contains
        defaultLotoGeneralInformationFiltering(
            "pointReminder.contains=" + DEFAULT_POINT_REMINDER,
            "pointReminder.contains=" + UPDATED_POINT_REMINDER
        );
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByPointReminderNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where pointReminder does not contain
        defaultLotoGeneralInformationFiltering(
            "pointReminder.doesNotContain=" + UPDATED_POINT_REMINDER,
            "pointReminder.doesNotContain=" + DEFAULT_POINT_REMINDER
        );
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where createdBy equals to
        defaultLotoGeneralInformationFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where createdBy in
        defaultLotoGeneralInformationFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where createdBy is not null
        defaultLotoGeneralInformationFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where createdBy contains
        defaultLotoGeneralInformationFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where createdBy does not contain
        defaultLotoGeneralInformationFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where createdDate equals to
        defaultLotoGeneralInformationFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where createdDate in
        defaultLotoGeneralInformationFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where createdDate is not null
        defaultLotoGeneralInformationFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where lastModifiedBy equals to
        defaultLotoGeneralInformationFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where lastModifiedBy in
        defaultLotoGeneralInformationFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where lastModifiedBy is not null
        defaultLotoGeneralInformationFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where lastModifiedBy contains
        defaultLotoGeneralInformationFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where lastModifiedBy does not contain
        defaultLotoGeneralInformationFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where lastModifiedDate equals to
        defaultLotoGeneralInformationFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where lastModifiedDate in
        defaultLotoGeneralInformationFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllLotoGeneralInformationsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        // Get all the lotoGeneralInformationList where lastModifiedDate is not null
        defaultLotoGeneralInformationFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    private void defaultLotoGeneralInformationFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultLotoGeneralInformationShouldBeFound(shouldBeFound);
        defaultLotoGeneralInformationShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultLotoGeneralInformationShouldBeFound(String filter) throws Exception {
        restLotoGeneralInformationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(lotoGeneralInformation.getId().intValue())))
            .andExpect(jsonPath("$.[*].logoUrl").value(hasItem(DEFAULT_LOGO_URL)))
            .andExpect(jsonPath("$.[*].preparation").value(hasItem(DEFAULT_PREPARATION)))
            .andExpect(jsonPath("$.[*].restorationEnergySource").value(hasItem(DEFAULT_RESTORATION_ENERGY_SOURCE)))
            .andExpect(jsonPath("$.[*].safetyReminder").value(hasItem(DEFAULT_SAFETY_REMINDER)))
            .andExpect(jsonPath("$.[*].shutdown").value(hasItem(DEFAULT_SHUTDOWN)))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].execution").value(hasItem(DEFAULT_EXECUTION)))
            .andExpect(jsonPath("$.[*].pointReminder").value(hasItem(DEFAULT_POINT_REMINDER)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restLotoGeneralInformationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultLotoGeneralInformationShouldNotBeFound(String filter) throws Exception {
        restLotoGeneralInformationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restLotoGeneralInformationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingLotoGeneralInformation() throws Exception {
        // Get the lotoGeneralInformation
        restLotoGeneralInformationMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingLotoGeneralInformation() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the lotoGeneralInformation
        LotoGeneralInformation updatedLotoGeneralInformation = lotoGeneralInformationRepository
            .findById(lotoGeneralInformation.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedLotoGeneralInformation are not directly saved in db
        em.detach(updatedLotoGeneralInformation);
        updatedLotoGeneralInformation
            .logoUrl(UPDATED_LOGO_URL)
            .preparation(UPDATED_PREPARATION)
            .restorationEnergySource(UPDATED_RESTORATION_ENERGY_SOURCE)
            .safetyReminder(UPDATED_SAFETY_REMINDER)
            .shutdown(UPDATED_SHUTDOWN)
            .title(UPDATED_TITLE)
            .execution(UPDATED_EXECUTION)
            .pointReminder(UPDATED_POINT_REMINDER)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        LotoGeneralInformationDTO lotoGeneralInformationDTO = lotoGeneralInformationMapper.toDto(updatedLotoGeneralInformation);

        restLotoGeneralInformationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, lotoGeneralInformationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(lotoGeneralInformationDTO))
            )
            .andExpect(status().isOk());

        // Validate the LotoGeneralInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedLotoGeneralInformationToMatchAllProperties(updatedLotoGeneralInformation);
    }

    @Test
    @Transactional
    void putNonExistingLotoGeneralInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lotoGeneralInformation.setId(longCount.incrementAndGet());

        // Create the LotoGeneralInformation
        LotoGeneralInformationDTO lotoGeneralInformationDTO = lotoGeneralInformationMapper.toDto(lotoGeneralInformation);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restLotoGeneralInformationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, lotoGeneralInformationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(lotoGeneralInformationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LotoGeneralInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchLotoGeneralInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lotoGeneralInformation.setId(longCount.incrementAndGet());

        // Create the LotoGeneralInformation
        LotoGeneralInformationDTO lotoGeneralInformationDTO = lotoGeneralInformationMapper.toDto(lotoGeneralInformation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLotoGeneralInformationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(lotoGeneralInformationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LotoGeneralInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamLotoGeneralInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lotoGeneralInformation.setId(longCount.incrementAndGet());

        // Create the LotoGeneralInformation
        LotoGeneralInformationDTO lotoGeneralInformationDTO = lotoGeneralInformationMapper.toDto(lotoGeneralInformation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLotoGeneralInformationMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(lotoGeneralInformationDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the LotoGeneralInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateLotoGeneralInformationWithPatch() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the lotoGeneralInformation using partial update
        LotoGeneralInformation partialUpdatedLotoGeneralInformation = new LotoGeneralInformation();
        partialUpdatedLotoGeneralInformation.setId(lotoGeneralInformation.getId());

        partialUpdatedLotoGeneralInformation.shutdown(UPDATED_SHUTDOWN).pointReminder(UPDATED_POINT_REMINDER).createdBy(UPDATED_CREATED_BY);

        restLotoGeneralInformationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedLotoGeneralInformation.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedLotoGeneralInformation))
            )
            .andExpect(status().isOk());

        // Validate the LotoGeneralInformation in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertLotoGeneralInformationUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedLotoGeneralInformation, lotoGeneralInformation),
            getPersistedLotoGeneralInformation(lotoGeneralInformation)
        );
    }

    @Test
    @Transactional
    void fullUpdateLotoGeneralInformationWithPatch() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the lotoGeneralInformation using partial update
        LotoGeneralInformation partialUpdatedLotoGeneralInformation = new LotoGeneralInformation();
        partialUpdatedLotoGeneralInformation.setId(lotoGeneralInformation.getId());

        partialUpdatedLotoGeneralInformation
            .logoUrl(UPDATED_LOGO_URL)
            .preparation(UPDATED_PREPARATION)
            .restorationEnergySource(UPDATED_RESTORATION_ENERGY_SOURCE)
            .safetyReminder(UPDATED_SAFETY_REMINDER)
            .shutdown(UPDATED_SHUTDOWN)
            .title(UPDATED_TITLE)
            .execution(UPDATED_EXECUTION)
            .pointReminder(UPDATED_POINT_REMINDER)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restLotoGeneralInformationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedLotoGeneralInformation.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedLotoGeneralInformation))
            )
            .andExpect(status().isOk());

        // Validate the LotoGeneralInformation in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertLotoGeneralInformationUpdatableFieldsEquals(
            partialUpdatedLotoGeneralInformation,
            getPersistedLotoGeneralInformation(partialUpdatedLotoGeneralInformation)
        );
    }

    @Test
    @Transactional
    void patchNonExistingLotoGeneralInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lotoGeneralInformation.setId(longCount.incrementAndGet());

        // Create the LotoGeneralInformation
        LotoGeneralInformationDTO lotoGeneralInformationDTO = lotoGeneralInformationMapper.toDto(lotoGeneralInformation);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restLotoGeneralInformationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, lotoGeneralInformationDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(lotoGeneralInformationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LotoGeneralInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchLotoGeneralInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lotoGeneralInformation.setId(longCount.incrementAndGet());

        // Create the LotoGeneralInformation
        LotoGeneralInformationDTO lotoGeneralInformationDTO = lotoGeneralInformationMapper.toDto(lotoGeneralInformation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLotoGeneralInformationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(lotoGeneralInformationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LotoGeneralInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamLotoGeneralInformation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        lotoGeneralInformation.setId(longCount.incrementAndGet());

        // Create the LotoGeneralInformation
        LotoGeneralInformationDTO lotoGeneralInformationDTO = lotoGeneralInformationMapper.toDto(lotoGeneralInformation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLotoGeneralInformationMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(lotoGeneralInformationDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the LotoGeneralInformation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteLotoGeneralInformation() throws Exception {
        // Initialize the database
        insertedLotoGeneralInformation = lotoGeneralInformationRepository.saveAndFlush(lotoGeneralInformation);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the lotoGeneralInformation
        restLotoGeneralInformationMockMvc
            .perform(delete(ENTITY_API_URL_ID, lotoGeneralInformation.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return lotoGeneralInformationRepository.count();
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

    protected LotoGeneralInformation getPersistedLotoGeneralInformation(LotoGeneralInformation lotoGeneralInformation) {
        return lotoGeneralInformationRepository.findById(lotoGeneralInformation.getId()).orElseThrow();
    }

    protected void assertPersistedLotoGeneralInformationToMatchAllProperties(LotoGeneralInformation expectedLotoGeneralInformation) {
        assertLotoGeneralInformationAllPropertiesEquals(
            expectedLotoGeneralInformation,
            getPersistedLotoGeneralInformation(expectedLotoGeneralInformation)
        );
    }

    protected void assertPersistedLotoGeneralInformationToMatchUpdatableProperties(LotoGeneralInformation expectedLotoGeneralInformation) {
        assertLotoGeneralInformationAllUpdatablePropertiesEquals(
            expectedLotoGeneralInformation,
            getPersistedLotoGeneralInformation(expectedLotoGeneralInformation)
        );
    }
}
