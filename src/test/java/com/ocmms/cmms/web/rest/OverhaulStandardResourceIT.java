package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.OverhaulStandardAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.OverhaulStandard;
import com.ocmms.cmms.domain.enumeration.MaintenanceStandardStatus;
import com.ocmms.cmms.repository.OverhaulStandardRepository;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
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
 * Integration tests for the {@link OverhaulStandardResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class OverhaulStandardResourceIT {

    private static final String DEFAULT_STANDARD_CODE = "AAAAAAAAAA";
    private static final String UPDATED_STANDARD_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final Integer DEFAULT_VERSION = 1;
    private static final Integer UPDATED_VERSION = 2;

    private static final MaintenanceStandardStatus DEFAULT_STATUS = MaintenanceStandardStatus.DRAFT;
    private static final MaintenanceStandardStatus UPDATED_STATUS = MaintenanceStandardStatus.ACTIVE;

    private static final String DEFAULT_SCOPE = "AAAAAAAAAA";
    private static final String UPDATED_SCOPE = "BBBBBBBBBB";

    private static final String DEFAULT_ACCEPTANCE_CRITERIA = "AAAAAAAAAA";
    private static final String UPDATED_ACCEPTANCE_CRITERIA = "BBBBBBBBBB";

    private static final String DEFAULT_SAFETY_REQUIREMENTS = "AAAAAAAAAA";
    private static final String UPDATED_SAFETY_REQUIREMENTS = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_ESTIMATED_DURATION_HOURS = new BigDecimal(1);
    private static final BigDecimal UPDATED_ESTIMATED_DURATION_HOURS = new BigDecimal(2);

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

    private static final String ENTITY_API_URL = "/api/overhaul-standards";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private OverhaulStandardRepository overhaulStandardRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restOverhaulStandardMockMvc;

    private OverhaulStandard overhaulStandard;

    private OverhaulStandard insertedOverhaulStandard;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static OverhaulStandard createEntity() {
        return new OverhaulStandard()
            .standardCode(DEFAULT_STANDARD_CODE)
            .name(DEFAULT_NAME)
            .version(DEFAULT_VERSION)
            .status(DEFAULT_STATUS)
            .scope(DEFAULT_SCOPE)
            .acceptanceCriteria(DEFAULT_ACCEPTANCE_CRITERIA)
            .safetyRequirements(DEFAULT_SAFETY_REQUIREMENTS)
            .estimatedDurationHours(DEFAULT_ESTIMATED_DURATION_HOURS)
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
    public static OverhaulStandard createUpdatedEntity() {
        return new OverhaulStandard()
            .standardCode(UPDATED_STANDARD_CODE)
            .name(UPDATED_NAME)
            .version(UPDATED_VERSION)
            .status(UPDATED_STATUS)
            .scope(UPDATED_SCOPE)
            .acceptanceCriteria(UPDATED_ACCEPTANCE_CRITERIA)
            .safetyRequirements(UPDATED_SAFETY_REQUIREMENTS)
            .estimatedDurationHours(UPDATED_ESTIMATED_DURATION_HOURS)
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
        overhaulStandard = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedOverhaulStandard != null) {
            overhaulStandardRepository.delete(insertedOverhaulStandard);
            insertedOverhaulStandard = null;
        }
    }

    @Test
    @Transactional
    void createOverhaulStandard() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the OverhaulStandard
        var returnedOverhaulStandard = om.readValue(
            restOverhaulStandardMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(overhaulStandard)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            OverhaulStandard.class
        );

        // Validate the OverhaulStandard in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertOverhaulStandardUpdatableFieldsEquals(returnedOverhaulStandard, getPersistedOverhaulStandard(returnedOverhaulStandard));

        insertedOverhaulStandard = returnedOverhaulStandard;
    }

    @Test
    @Transactional
    void createOverhaulStandardWithExistingId() throws Exception {
        // Create the OverhaulStandard with an existing ID
        overhaulStandard.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restOverhaulStandardMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(overhaulStandard)))
            .andExpect(status().isBadRequest());

        // Validate the OverhaulStandard in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkStandardCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        overhaulStandard.setStandardCode(null);

        // Create the OverhaulStandard, which fails.

        restOverhaulStandardMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(overhaulStandard)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        overhaulStandard.setName(null);

        // Create the OverhaulStandard, which fails.

        restOverhaulStandardMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(overhaulStandard)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkVersionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        overhaulStandard.setVersion(null);

        // Create the OverhaulStandard, which fails.

        restOverhaulStandardMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(overhaulStandard)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        overhaulStandard.setStatus(null);

        // Create the OverhaulStandard, which fails.

        restOverhaulStandardMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(overhaulStandard)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllOverhaulStandards() throws Exception {
        // Initialize the database
        insertedOverhaulStandard = overhaulStandardRepository.saveAndFlush(overhaulStandard);

        // Get all the overhaulStandardList
        restOverhaulStandardMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(overhaulStandard.getId().intValue())))
            .andExpect(jsonPath("$.[*].standardCode").value(hasItem(DEFAULT_STANDARD_CODE)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].version").value(hasItem(DEFAULT_VERSION)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].scope").value(hasItem(DEFAULT_SCOPE)))
            .andExpect(jsonPath("$.[*].acceptanceCriteria").value(hasItem(DEFAULT_ACCEPTANCE_CRITERIA)))
            .andExpect(jsonPath("$.[*].safetyRequirements").value(hasItem(DEFAULT_SAFETY_REQUIREMENTS)))
            .andExpect(jsonPath("$.[*].estimatedDurationHours").value(hasItem(sameNumber(DEFAULT_ESTIMATED_DURATION_HOURS))))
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
    void getOverhaulStandard() throws Exception {
        // Initialize the database
        insertedOverhaulStandard = overhaulStandardRepository.saveAndFlush(overhaulStandard);

        // Get the overhaulStandard
        restOverhaulStandardMockMvc
            .perform(get(ENTITY_API_URL_ID, overhaulStandard.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(overhaulStandard.getId().intValue()))
            .andExpect(jsonPath("$.standardCode").value(DEFAULT_STANDARD_CODE))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.version").value(DEFAULT_VERSION))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.scope").value(DEFAULT_SCOPE))
            .andExpect(jsonPath("$.acceptanceCriteria").value(DEFAULT_ACCEPTANCE_CRITERIA))
            .andExpect(jsonPath("$.safetyRequirements").value(DEFAULT_SAFETY_REQUIREMENTS))
            .andExpect(jsonPath("$.estimatedDurationHours").value(sameNumber(DEFAULT_ESTIMATED_DURATION_HOURS)))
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
    void getNonExistingOverhaulStandard() throws Exception {
        // Get the overhaulStandard
        restOverhaulStandardMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingOverhaulStandard() throws Exception {
        // Initialize the database
        insertedOverhaulStandard = overhaulStandardRepository.saveAndFlush(overhaulStandard);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the overhaulStandard
        OverhaulStandard updatedOverhaulStandard = overhaulStandardRepository.findById(overhaulStandard.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedOverhaulStandard are not directly saved in db
        em.detach(updatedOverhaulStandard);
        updatedOverhaulStandard
            .standardCode(UPDATED_STANDARD_CODE)
            .name(UPDATED_NAME)
            .version(UPDATED_VERSION)
            .status(UPDATED_STATUS)
            .scope(UPDATED_SCOPE)
            .acceptanceCriteria(UPDATED_ACCEPTANCE_CRITERIA)
            .safetyRequirements(UPDATED_SAFETY_REQUIREMENTS)
            .estimatedDurationHours(UPDATED_ESTIMATED_DURATION_HOURS)
            .validFrom(UPDATED_VALID_FROM)
            .validTo(UPDATED_VALID_TO)
            .approvedAt(UPDATED_APPROVED_AT)
            .notes(UPDATED_NOTES)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restOverhaulStandardMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedOverhaulStandard.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedOverhaulStandard))
            )
            .andExpect(status().isOk());

        // Validate the OverhaulStandard in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedOverhaulStandardToMatchAllProperties(updatedOverhaulStandard);
    }

    @Test
    @Transactional
    void putNonExistingOverhaulStandard() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        overhaulStandard.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOverhaulStandardMockMvc
            .perform(
                put(ENTITY_API_URL_ID, overhaulStandard.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(overhaulStandard))
            )
            .andExpect(status().isBadRequest());

        // Validate the OverhaulStandard in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchOverhaulStandard() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        overhaulStandard.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOverhaulStandardMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(overhaulStandard))
            )
            .andExpect(status().isBadRequest());

        // Validate the OverhaulStandard in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamOverhaulStandard() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        overhaulStandard.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOverhaulStandardMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(overhaulStandard)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the OverhaulStandard in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateOverhaulStandardWithPatch() throws Exception {
        // Initialize the database
        insertedOverhaulStandard = overhaulStandardRepository.saveAndFlush(overhaulStandard);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the overhaulStandard using partial update
        OverhaulStandard partialUpdatedOverhaulStandard = new OverhaulStandard();
        partialUpdatedOverhaulStandard.setId(overhaulStandard.getId());

        partialUpdatedOverhaulStandard
            .standardCode(UPDATED_STANDARD_CODE)
            .name(UPDATED_NAME)
            .status(UPDATED_STATUS)
            .acceptanceCriteria(UPDATED_ACCEPTANCE_CRITERIA)
            .safetyRequirements(UPDATED_SAFETY_REQUIREMENTS)
            .estimatedDurationHours(UPDATED_ESTIMATED_DURATION_HOURS)
            .notes(UPDATED_NOTES);

        restOverhaulStandardMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOverhaulStandard.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOverhaulStandard))
            )
            .andExpect(status().isOk());

        // Validate the OverhaulStandard in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOverhaulStandardUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedOverhaulStandard, overhaulStandard),
            getPersistedOverhaulStandard(overhaulStandard)
        );
    }

    @Test
    @Transactional
    void fullUpdateOverhaulStandardWithPatch() throws Exception {
        // Initialize the database
        insertedOverhaulStandard = overhaulStandardRepository.saveAndFlush(overhaulStandard);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the overhaulStandard using partial update
        OverhaulStandard partialUpdatedOverhaulStandard = new OverhaulStandard();
        partialUpdatedOverhaulStandard.setId(overhaulStandard.getId());

        partialUpdatedOverhaulStandard
            .standardCode(UPDATED_STANDARD_CODE)
            .name(UPDATED_NAME)
            .version(UPDATED_VERSION)
            .status(UPDATED_STATUS)
            .scope(UPDATED_SCOPE)
            .acceptanceCriteria(UPDATED_ACCEPTANCE_CRITERIA)
            .safetyRequirements(UPDATED_SAFETY_REQUIREMENTS)
            .estimatedDurationHours(UPDATED_ESTIMATED_DURATION_HOURS)
            .validFrom(UPDATED_VALID_FROM)
            .validTo(UPDATED_VALID_TO)
            .approvedAt(UPDATED_APPROVED_AT)
            .notes(UPDATED_NOTES)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restOverhaulStandardMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOverhaulStandard.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOverhaulStandard))
            )
            .andExpect(status().isOk());

        // Validate the OverhaulStandard in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOverhaulStandardUpdatableFieldsEquals(
            partialUpdatedOverhaulStandard,
            getPersistedOverhaulStandard(partialUpdatedOverhaulStandard)
        );
    }

    @Test
    @Transactional
    void patchNonExistingOverhaulStandard() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        overhaulStandard.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOverhaulStandardMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, overhaulStandard.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(overhaulStandard))
            )
            .andExpect(status().isBadRequest());

        // Validate the OverhaulStandard in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchOverhaulStandard() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        overhaulStandard.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOverhaulStandardMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(overhaulStandard))
            )
            .andExpect(status().isBadRequest());

        // Validate the OverhaulStandard in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamOverhaulStandard() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        overhaulStandard.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOverhaulStandardMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(overhaulStandard)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the OverhaulStandard in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteOverhaulStandard() throws Exception {
        // Initialize the database
        insertedOverhaulStandard = overhaulStandardRepository.saveAndFlush(overhaulStandard);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the overhaulStandard
        restOverhaulStandardMockMvc
            .perform(delete(ENTITY_API_URL_ID, overhaulStandard.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return overhaulStandardRepository.count();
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

    protected OverhaulStandard getPersistedOverhaulStandard(OverhaulStandard overhaulStandard) {
        return overhaulStandardRepository.findById(overhaulStandard.getId()).orElseThrow();
    }

    protected void assertPersistedOverhaulStandardToMatchAllProperties(OverhaulStandard expectedOverhaulStandard) {
        assertOverhaulStandardAllPropertiesEquals(expectedOverhaulStandard, getPersistedOverhaulStandard(expectedOverhaulStandard));
    }

    protected void assertPersistedOverhaulStandardToMatchUpdatableProperties(OverhaulStandard expectedOverhaulStandard) {
        assertOverhaulStandardAllUpdatablePropertiesEquals(
            expectedOverhaulStandard,
            getPersistedOverhaulStandard(expectedOverhaulStandard)
        );
    }
}
