package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.MaintenanceStandardAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.MaintenanceStandard;
import com.ocmms.cmms.domain.enumeration.MaintenanceIntervalUnit;
import com.ocmms.cmms.domain.enumeration.MaintenanceStandardStatus;
import com.ocmms.cmms.domain.enumeration.MaintenanceStrategy;
import com.ocmms.cmms.repository.MaintenanceStandardRepository;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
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
 * Integration tests for the {@link MaintenanceStandardResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class MaintenanceStandardResourceIT {

    private static final String DEFAULT_STANDARD_CODE = "AAAAAAAAAA";
    private static final String UPDATED_STANDARD_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final Integer DEFAULT_VERSION = 1;
    private static final Integer UPDATED_VERSION = 2;

    private static final MaintenanceStrategy DEFAULT_STRATEGY = MaintenanceStrategy.PREVENTIVE;
    private static final MaintenanceStrategy UPDATED_STRATEGY = MaintenanceStrategy.PREDICTIVE;

    private static final MaintenanceStandardStatus DEFAULT_STATUS = MaintenanceStandardStatus.DRAFT;
    private static final MaintenanceStandardStatus UPDATED_STATUS = MaintenanceStandardStatus.ACTIVE;

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final Integer DEFAULT_INTERVAL_VALUE = 1;
    private static final Integer UPDATED_INTERVAL_VALUE = 2;

    private static final MaintenanceIntervalUnit DEFAULT_INTERVAL_UNIT = MaintenanceIntervalUnit.HOURS;
    private static final MaintenanceIntervalUnit UPDATED_INTERVAL_UNIT = MaintenanceIntervalUnit.DAYS;

    private static final String DEFAULT_RECOMMENDED_ACTION = "AAAAAAAAAA";
    private static final String UPDATED_RECOMMENDED_ACTION = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_VALID_FROM = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_VALID_FROM = LocalDate.parse("2026-12-02");

    private static final LocalDate DEFAULT_VALID_TO = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_VALID_TO = LocalDate.parse("2026-12-02");

    private static final ZonedDateTime DEFAULT_APPROVED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_APPROVED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);

    private static final String DEFAULT_NOTES = "AAAAAAAAAA";
    private static final String UPDATED_NOTES = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/maintenance-standards";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MaintenanceStandardRepository maintenanceStandardRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMaintenanceStandardMockMvc;

    private MaintenanceStandard maintenanceStandard;

    private MaintenanceStandard insertedMaintenanceStandard;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaintenanceStandard createEntity() {
        return new MaintenanceStandard()
            .standardCode(DEFAULT_STANDARD_CODE)
            .name(DEFAULT_NAME)
            .version(DEFAULT_VERSION)
            .strategy(DEFAULT_STRATEGY)
            .status(DEFAULT_STATUS)
            .description(DEFAULT_DESCRIPTION)
            .intervalValue(DEFAULT_INTERVAL_VALUE)
            .intervalUnit(DEFAULT_INTERVAL_UNIT)
            .recommendedAction(DEFAULT_RECOMMENDED_ACTION)
            .validFrom(DEFAULT_VALID_FROM)
            .validTo(DEFAULT_VALID_TO)
            .approvedAt(DEFAULT_APPROVED_AT)
            .notes(DEFAULT_NOTES)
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
    public static MaintenanceStandard createUpdatedEntity() {
        return new MaintenanceStandard()
            .standardCode(UPDATED_STANDARD_CODE)
            .name(UPDATED_NAME)
            .version(UPDATED_VERSION)
            .strategy(UPDATED_STRATEGY)
            .status(UPDATED_STATUS)
            .description(UPDATED_DESCRIPTION)
            .intervalValue(UPDATED_INTERVAL_VALUE)
            .intervalUnit(UPDATED_INTERVAL_UNIT)
            .recommendedAction(UPDATED_RECOMMENDED_ACTION)
            .validFrom(UPDATED_VALID_FROM)
            .validTo(UPDATED_VALID_TO)
            .approvedAt(UPDATED_APPROVED_AT)
            .notes(UPDATED_NOTES)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        maintenanceStandard = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMaintenanceStandard != null) {
            maintenanceStandardRepository.delete(insertedMaintenanceStandard);
            insertedMaintenanceStandard = null;
        }
    }

    @Test
    @Transactional
    void createMaintenanceStandard() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MaintenanceStandard
        var returnedMaintenanceStandard = om.readValue(
            restMaintenanceStandardMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceStandard)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MaintenanceStandard.class
        );

        // Validate the MaintenanceStandard in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertMaintenanceStandardUpdatableFieldsEquals(
            returnedMaintenanceStandard,
            getPersistedMaintenanceStandard(returnedMaintenanceStandard)
        );

        insertedMaintenanceStandard = returnedMaintenanceStandard;
    }

    @Test
    @Transactional
    void createMaintenanceStandardWithExistingId() throws Exception {
        // Create the MaintenanceStandard with an existing ID
        maintenanceStandard.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMaintenanceStandardMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceStandard)))
            .andExpect(status().isBadRequest());

        // Validate the MaintenanceStandard in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkStandardCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        maintenanceStandard.setStandardCode(null);

        // Create the MaintenanceStandard, which fails.

        restMaintenanceStandardMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceStandard)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        maintenanceStandard.setName(null);

        // Create the MaintenanceStandard, which fails.

        restMaintenanceStandardMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceStandard)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkVersionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        maintenanceStandard.setVersion(null);

        // Create the MaintenanceStandard, which fails.

        restMaintenanceStandardMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceStandard)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStrategyIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        maintenanceStandard.setStrategy(null);

        // Create the MaintenanceStandard, which fails.

        restMaintenanceStandardMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceStandard)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        maintenanceStandard.setStatus(null);

        // Create the MaintenanceStandard, which fails.

        restMaintenanceStandardMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceStandard)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllMaintenanceStandards() throws Exception {
        // Initialize the database
        insertedMaintenanceStandard = maintenanceStandardRepository.saveAndFlush(maintenanceStandard);

        // Get all the maintenanceStandardList
        restMaintenanceStandardMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(maintenanceStandard.getId().intValue())))
            .andExpect(jsonPath("$.[*].standardCode").value(hasItem(DEFAULT_STANDARD_CODE)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].version").value(hasItem(DEFAULT_VERSION)))
            .andExpect(jsonPath("$.[*].strategy").value(hasItem(DEFAULT_STRATEGY.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].intervalValue").value(hasItem(DEFAULT_INTERVAL_VALUE)))
            .andExpect(jsonPath("$.[*].intervalUnit").value(hasItem(DEFAULT_INTERVAL_UNIT.toString())))
            .andExpect(jsonPath("$.[*].recommendedAction").value(hasItem(DEFAULT_RECOMMENDED_ACTION)))
            .andExpect(jsonPath("$.[*].validFrom").value(hasItem(DEFAULT_VALID_FROM.toString())))
            .andExpect(jsonPath("$.[*].validTo").value(hasItem(DEFAULT_VALID_TO.toString())))
            .andExpect(jsonPath("$.[*].approvedAt").value(hasItem(sameInstant(DEFAULT_APPROVED_AT))))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getMaintenanceStandard() throws Exception {
        // Initialize the database
        insertedMaintenanceStandard = maintenanceStandardRepository.saveAndFlush(maintenanceStandard);

        // Get the maintenanceStandard
        restMaintenanceStandardMockMvc
            .perform(get(ENTITY_API_URL_ID, maintenanceStandard.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(maintenanceStandard.getId().intValue()))
            .andExpect(jsonPath("$.standardCode").value(DEFAULT_STANDARD_CODE))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.version").value(DEFAULT_VERSION))
            .andExpect(jsonPath("$.strategy").value(DEFAULT_STRATEGY.toString()))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.intervalValue").value(DEFAULT_INTERVAL_VALUE))
            .andExpect(jsonPath("$.intervalUnit").value(DEFAULT_INTERVAL_UNIT.toString()))
            .andExpect(jsonPath("$.recommendedAction").value(DEFAULT_RECOMMENDED_ACTION))
            .andExpect(jsonPath("$.validFrom").value(DEFAULT_VALID_FROM.toString()))
            .andExpect(jsonPath("$.validTo").value(DEFAULT_VALID_TO.toString()))
            .andExpect(jsonPath("$.approvedAt").value(sameInstant(DEFAULT_APPROVED_AT)))
            .andExpect(jsonPath("$.notes").value(DEFAULT_NOTES))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getNonExistingMaintenanceStandard() throws Exception {
        // Get the maintenanceStandard
        restMaintenanceStandardMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMaintenanceStandard() throws Exception {
        // Initialize the database
        insertedMaintenanceStandard = maintenanceStandardRepository.saveAndFlush(maintenanceStandard);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the maintenanceStandard
        MaintenanceStandard updatedMaintenanceStandard = maintenanceStandardRepository.findById(maintenanceStandard.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedMaintenanceStandard are not directly saved in db
        em.detach(updatedMaintenanceStandard);
        updatedMaintenanceStandard
            .standardCode(UPDATED_STANDARD_CODE)
            .name(UPDATED_NAME)
            .version(UPDATED_VERSION)
            .strategy(UPDATED_STRATEGY)
            .status(UPDATED_STATUS)
            .description(UPDATED_DESCRIPTION)
            .intervalValue(UPDATED_INTERVAL_VALUE)
            .intervalUnit(UPDATED_INTERVAL_UNIT)
            .recommendedAction(UPDATED_RECOMMENDED_ACTION)
            .validFrom(UPDATED_VALID_FROM)
            .validTo(UPDATED_VALID_TO)
            .approvedAt(UPDATED_APPROVED_AT)
            .notes(UPDATED_NOTES)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restMaintenanceStandardMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedMaintenanceStandard.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedMaintenanceStandard))
            )
            .andExpect(status().isOk());

        // Validate the MaintenanceStandard in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMaintenanceStandardToMatchAllProperties(updatedMaintenanceStandard);
    }

    @Test
    @Transactional
    void putNonExistingMaintenanceStandard() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceStandard.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaintenanceStandardMockMvc
            .perform(
                put(ENTITY_API_URL_ID, maintenanceStandard.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(maintenanceStandard))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaintenanceStandard in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMaintenanceStandard() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceStandard.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaintenanceStandardMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(maintenanceStandard))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaintenanceStandard in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMaintenanceStandard() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceStandard.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaintenanceStandardMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceStandard)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaintenanceStandard in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMaintenanceStandardWithPatch() throws Exception {
        // Initialize the database
        insertedMaintenanceStandard = maintenanceStandardRepository.saveAndFlush(maintenanceStandard);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the maintenanceStandard using partial update
        MaintenanceStandard partialUpdatedMaintenanceStandard = new MaintenanceStandard();
        partialUpdatedMaintenanceStandard.setId(maintenanceStandard.getId());

        partialUpdatedMaintenanceStandard
            .name(UPDATED_NAME)
            .version(UPDATED_VERSION)
            .strategy(UPDATED_STRATEGY)
            .status(UPDATED_STATUS)
            .intervalUnit(UPDATED_INTERVAL_UNIT)
            .validFrom(UPDATED_VALID_FROM)
            .validTo(UPDATED_VALID_TO)
            .notes(UPDATED_NOTES)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restMaintenanceStandardMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaintenanceStandard.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaintenanceStandard))
            )
            .andExpect(status().isOk());

        // Validate the MaintenanceStandard in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaintenanceStandardUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMaintenanceStandard, maintenanceStandard),
            getPersistedMaintenanceStandard(maintenanceStandard)
        );
    }

    @Test
    @Transactional
    void fullUpdateMaintenanceStandardWithPatch() throws Exception {
        // Initialize the database
        insertedMaintenanceStandard = maintenanceStandardRepository.saveAndFlush(maintenanceStandard);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the maintenanceStandard using partial update
        MaintenanceStandard partialUpdatedMaintenanceStandard = new MaintenanceStandard();
        partialUpdatedMaintenanceStandard.setId(maintenanceStandard.getId());

        partialUpdatedMaintenanceStandard
            .standardCode(UPDATED_STANDARD_CODE)
            .name(UPDATED_NAME)
            .version(UPDATED_VERSION)
            .strategy(UPDATED_STRATEGY)
            .status(UPDATED_STATUS)
            .description(UPDATED_DESCRIPTION)
            .intervalValue(UPDATED_INTERVAL_VALUE)
            .intervalUnit(UPDATED_INTERVAL_UNIT)
            .recommendedAction(UPDATED_RECOMMENDED_ACTION)
            .validFrom(UPDATED_VALID_FROM)
            .validTo(UPDATED_VALID_TO)
            .approvedAt(UPDATED_APPROVED_AT)
            .notes(UPDATED_NOTES)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restMaintenanceStandardMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaintenanceStandard.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaintenanceStandard))
            )
            .andExpect(status().isOk());

        // Validate the MaintenanceStandard in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaintenanceStandardUpdatableFieldsEquals(
            partialUpdatedMaintenanceStandard,
            getPersistedMaintenanceStandard(partialUpdatedMaintenanceStandard)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMaintenanceStandard() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceStandard.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaintenanceStandardMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, maintenanceStandard.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(maintenanceStandard))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaintenanceStandard in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMaintenanceStandard() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceStandard.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaintenanceStandardMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(maintenanceStandard))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaintenanceStandard in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMaintenanceStandard() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceStandard.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaintenanceStandardMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(maintenanceStandard)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaintenanceStandard in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMaintenanceStandard() throws Exception {
        // Initialize the database
        insertedMaintenanceStandard = maintenanceStandardRepository.saveAndFlush(maintenanceStandard);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the maintenanceStandard
        restMaintenanceStandardMockMvc
            .perform(delete(ENTITY_API_URL_ID, maintenanceStandard.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return maintenanceStandardRepository.count();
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

    protected MaintenanceStandard getPersistedMaintenanceStandard(MaintenanceStandard maintenanceStandard) {
        return maintenanceStandardRepository.findById(maintenanceStandard.getId()).orElseThrow();
    }

    protected void assertPersistedMaintenanceStandardToMatchAllProperties(MaintenanceStandard expectedMaintenanceStandard) {
        assertMaintenanceStandardAllPropertiesEquals(
            expectedMaintenanceStandard,
            getPersistedMaintenanceStandard(expectedMaintenanceStandard)
        );
    }

    protected void assertPersistedMaintenanceStandardToMatchUpdatableProperties(MaintenanceStandard expectedMaintenanceStandard) {
        assertMaintenanceStandardAllUpdatablePropertiesEquals(
            expectedMaintenanceStandard,
            getPersistedMaintenanceStandard(expectedMaintenanceStandard)
        );
    }
}
