package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.InspectionStandardAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.InspectionStandard;
import com.ocmms.cmms.domain.enumeration.MaintenanceIntervalUnit;
import com.ocmms.cmms.domain.enumeration.MaintenanceStandardStatus;
import com.ocmms.cmms.repository.InspectionStandardRepository;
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
 * Integration tests for the {@link InspectionStandardResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class InspectionStandardResourceIT {

    private static final String DEFAULT_STANDARD_CODE = "AAAAAAAAAA";
    private static final String UPDATED_STANDARD_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final Integer DEFAULT_VERSION = 1;
    private static final Integer UPDATED_VERSION = 2;

    private static final MaintenanceStandardStatus DEFAULT_STATUS = MaintenanceStandardStatus.DRAFT;
    private static final MaintenanceStandardStatus UPDATED_STATUS = MaintenanceStandardStatus.ACTIVE;

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final Integer DEFAULT_FREQUENCY_VALUE = 1;
    private static final Integer UPDATED_FREQUENCY_VALUE = 2;

    private static final MaintenanceIntervalUnit DEFAULT_FREQUENCY_UNIT = MaintenanceIntervalUnit.HOURS;
    private static final MaintenanceIntervalUnit UPDATED_FREQUENCY_UNIT = MaintenanceIntervalUnit.DAYS;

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

    private static final String ENTITY_API_URL = "/api/inspection-standards";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private InspectionStandardRepository inspectionStandardRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restInspectionStandardMockMvc;

    private InspectionStandard inspectionStandard;

    private InspectionStandard insertedInspectionStandard;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static InspectionStandard createEntity() {
        return new InspectionStandard()
            .standardCode(DEFAULT_STANDARD_CODE)
            .name(DEFAULT_NAME)
            .version(DEFAULT_VERSION)
            .status(DEFAULT_STATUS)
            .description(DEFAULT_DESCRIPTION)
            .frequencyValue(DEFAULT_FREQUENCY_VALUE)
            .frequencyUnit(DEFAULT_FREQUENCY_UNIT)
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
    public static InspectionStandard createUpdatedEntity() {
        return new InspectionStandard()
            .standardCode(UPDATED_STANDARD_CODE)
            .name(UPDATED_NAME)
            .version(UPDATED_VERSION)
            .status(UPDATED_STATUS)
            .description(UPDATED_DESCRIPTION)
            .frequencyValue(UPDATED_FREQUENCY_VALUE)
            .frequencyUnit(UPDATED_FREQUENCY_UNIT)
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
        inspectionStandard = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedInspectionStandard != null) {
            inspectionStandardRepository.delete(insertedInspectionStandard);
            insertedInspectionStandard = null;
        }
    }

    @Test
    @Transactional
    void createInspectionStandard() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the InspectionStandard
        var returnedInspectionStandard = om.readValue(
            restInspectionStandardMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(inspectionStandard)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            InspectionStandard.class
        );

        // Validate the InspectionStandard in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertInspectionStandardUpdatableFieldsEquals(
            returnedInspectionStandard,
            getPersistedInspectionStandard(returnedInspectionStandard)
        );

        insertedInspectionStandard = returnedInspectionStandard;
    }

    @Test
    @Transactional
    void createInspectionStandardWithExistingId() throws Exception {
        // Create the InspectionStandard with an existing ID
        inspectionStandard.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restInspectionStandardMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(inspectionStandard)))
            .andExpect(status().isBadRequest());

        // Validate the InspectionStandard in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkStandardCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        inspectionStandard.setStandardCode(null);

        // Create the InspectionStandard, which fails.

        restInspectionStandardMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(inspectionStandard)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        inspectionStandard.setName(null);

        // Create the InspectionStandard, which fails.

        restInspectionStandardMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(inspectionStandard)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkVersionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        inspectionStandard.setVersion(null);

        // Create the InspectionStandard, which fails.

        restInspectionStandardMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(inspectionStandard)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        inspectionStandard.setStatus(null);

        // Create the InspectionStandard, which fails.

        restInspectionStandardMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(inspectionStandard)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllInspectionStandards() throws Exception {
        // Initialize the database
        insertedInspectionStandard = inspectionStandardRepository.saveAndFlush(inspectionStandard);

        // Get all the inspectionStandardList
        restInspectionStandardMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(inspectionStandard.getId().intValue())))
            .andExpect(jsonPath("$.[*].standardCode").value(hasItem(DEFAULT_STANDARD_CODE)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].version").value(hasItem(DEFAULT_VERSION)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].frequencyValue").value(hasItem(DEFAULT_FREQUENCY_VALUE)))
            .andExpect(jsonPath("$.[*].frequencyUnit").value(hasItem(DEFAULT_FREQUENCY_UNIT.toString())))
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
    void getInspectionStandard() throws Exception {
        // Initialize the database
        insertedInspectionStandard = inspectionStandardRepository.saveAndFlush(inspectionStandard);

        // Get the inspectionStandard
        restInspectionStandardMockMvc
            .perform(get(ENTITY_API_URL_ID, inspectionStandard.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(inspectionStandard.getId().intValue()))
            .andExpect(jsonPath("$.standardCode").value(DEFAULT_STANDARD_CODE))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.version").value(DEFAULT_VERSION))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.frequencyValue").value(DEFAULT_FREQUENCY_VALUE))
            .andExpect(jsonPath("$.frequencyUnit").value(DEFAULT_FREQUENCY_UNIT.toString()))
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
    void getNonExistingInspectionStandard() throws Exception {
        // Get the inspectionStandard
        restInspectionStandardMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingInspectionStandard() throws Exception {
        // Initialize the database
        insertedInspectionStandard = inspectionStandardRepository.saveAndFlush(inspectionStandard);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the inspectionStandard
        InspectionStandard updatedInspectionStandard = inspectionStandardRepository.findById(inspectionStandard.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedInspectionStandard are not directly saved in db
        em.detach(updatedInspectionStandard);
        updatedInspectionStandard
            .standardCode(UPDATED_STANDARD_CODE)
            .name(UPDATED_NAME)
            .version(UPDATED_VERSION)
            .status(UPDATED_STATUS)
            .description(UPDATED_DESCRIPTION)
            .frequencyValue(UPDATED_FREQUENCY_VALUE)
            .frequencyUnit(UPDATED_FREQUENCY_UNIT)
            .validFrom(UPDATED_VALID_FROM)
            .validTo(UPDATED_VALID_TO)
            .approvedAt(UPDATED_APPROVED_AT)
            .notes(UPDATED_NOTES)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restInspectionStandardMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedInspectionStandard.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedInspectionStandard))
            )
            .andExpect(status().isOk());

        // Validate the InspectionStandard in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedInspectionStandardToMatchAllProperties(updatedInspectionStandard);
    }

    @Test
    @Transactional
    void putNonExistingInspectionStandard() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        inspectionStandard.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restInspectionStandardMockMvc
            .perform(
                put(ENTITY_API_URL_ID, inspectionStandard.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(inspectionStandard))
            )
            .andExpect(status().isBadRequest());

        // Validate the InspectionStandard in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchInspectionStandard() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        inspectionStandard.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInspectionStandardMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(inspectionStandard))
            )
            .andExpect(status().isBadRequest());

        // Validate the InspectionStandard in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamInspectionStandard() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        inspectionStandard.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInspectionStandardMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(inspectionStandard)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the InspectionStandard in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateInspectionStandardWithPatch() throws Exception {
        // Initialize the database
        insertedInspectionStandard = inspectionStandardRepository.saveAndFlush(inspectionStandard);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the inspectionStandard using partial update
        InspectionStandard partialUpdatedInspectionStandard = new InspectionStandard();
        partialUpdatedInspectionStandard.setId(inspectionStandard.getId());

        partialUpdatedInspectionStandard
            .name(UPDATED_NAME)
            .frequencyUnit(UPDATED_FREQUENCY_UNIT)
            .validFrom(UPDATED_VALID_FROM)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restInspectionStandardMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedInspectionStandard.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedInspectionStandard))
            )
            .andExpect(status().isOk());

        // Validate the InspectionStandard in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertInspectionStandardUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedInspectionStandard, inspectionStandard),
            getPersistedInspectionStandard(inspectionStandard)
        );
    }

    @Test
    @Transactional
    void fullUpdateInspectionStandardWithPatch() throws Exception {
        // Initialize the database
        insertedInspectionStandard = inspectionStandardRepository.saveAndFlush(inspectionStandard);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the inspectionStandard using partial update
        InspectionStandard partialUpdatedInspectionStandard = new InspectionStandard();
        partialUpdatedInspectionStandard.setId(inspectionStandard.getId());

        partialUpdatedInspectionStandard
            .standardCode(UPDATED_STANDARD_CODE)
            .name(UPDATED_NAME)
            .version(UPDATED_VERSION)
            .status(UPDATED_STATUS)
            .description(UPDATED_DESCRIPTION)
            .frequencyValue(UPDATED_FREQUENCY_VALUE)
            .frequencyUnit(UPDATED_FREQUENCY_UNIT)
            .validFrom(UPDATED_VALID_FROM)
            .validTo(UPDATED_VALID_TO)
            .approvedAt(UPDATED_APPROVED_AT)
            .notes(UPDATED_NOTES)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restInspectionStandardMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedInspectionStandard.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedInspectionStandard))
            )
            .andExpect(status().isOk());

        // Validate the InspectionStandard in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertInspectionStandardUpdatableFieldsEquals(
            partialUpdatedInspectionStandard,
            getPersistedInspectionStandard(partialUpdatedInspectionStandard)
        );
    }

    @Test
    @Transactional
    void patchNonExistingInspectionStandard() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        inspectionStandard.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restInspectionStandardMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, inspectionStandard.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(inspectionStandard))
            )
            .andExpect(status().isBadRequest());

        // Validate the InspectionStandard in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchInspectionStandard() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        inspectionStandard.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInspectionStandardMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(inspectionStandard))
            )
            .andExpect(status().isBadRequest());

        // Validate the InspectionStandard in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamInspectionStandard() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        inspectionStandard.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInspectionStandardMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(inspectionStandard)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the InspectionStandard in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteInspectionStandard() throws Exception {
        // Initialize the database
        insertedInspectionStandard = inspectionStandardRepository.saveAndFlush(inspectionStandard);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the inspectionStandard
        restInspectionStandardMockMvc
            .perform(delete(ENTITY_API_URL_ID, inspectionStandard.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return inspectionStandardRepository.count();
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

    protected InspectionStandard getPersistedInspectionStandard(InspectionStandard inspectionStandard) {
        return inspectionStandardRepository.findById(inspectionStandard.getId()).orElseThrow();
    }

    protected void assertPersistedInspectionStandardToMatchAllProperties(InspectionStandard expectedInspectionStandard) {
        assertInspectionStandardAllPropertiesEquals(expectedInspectionStandard, getPersistedInspectionStandard(expectedInspectionStandard));
    }

    protected void assertPersistedInspectionStandardToMatchUpdatableProperties(InspectionStandard expectedInspectionStandard) {
        assertInspectionStandardAllUpdatablePropertiesEquals(
            expectedInspectionStandard,
            getPersistedInspectionStandard(expectedInspectionStandard)
        );
    }
}
