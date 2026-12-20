package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.OverhaulStandardStepAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.OverhaulStandard;
import com.ocmms.cmms.domain.OverhaulStandardStep;
import com.ocmms.cmms.repository.OverhaulStandardStepRepository;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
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
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link OverhaulStandardStepResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class OverhaulStandardStepResourceIT {

    private static final String DEFAULT_STEP_CODE = "AAAAAAAAAA";
    private static final String UPDATED_STEP_CODE = "BBBBBBBBBB";

    private static final Integer DEFAULT_SEQUENCE_NUMBER = 1;
    private static final Integer UPDATED_SEQUENCE_NUMBER = 2;

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_ACCEPTANCE_CRITERIA = "AAAAAAAAAA";
    private static final String UPDATED_ACCEPTANCE_CRITERIA = "BBBBBBBBBB";

    private static final Boolean DEFAULT_MANDATORY = false;
    private static final Boolean UPDATED_MANDATORY = true;

    private static final BigDecimal DEFAULT_ESTIMATED_DURATION_HOURS = new BigDecimal(1);
    private static final BigDecimal UPDATED_ESTIMATED_DURATION_HOURS = new BigDecimal(2);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/overhaul-standard-steps";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private OverhaulStandardStepRepository overhaulStandardStepRepository;

    @Mock
    private OverhaulStandardStepRepository overhaulStandardStepRepositoryMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restOverhaulStandardStepMockMvc;

    private OverhaulStandardStep overhaulStandardStep;

    private OverhaulStandardStep insertedOverhaulStandardStep;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static OverhaulStandardStep createEntity(EntityManager em) {
        OverhaulStandardStep overhaulStandardStep = new OverhaulStandardStep()
            .stepCode(DEFAULT_STEP_CODE)
            .sequenceNumber(DEFAULT_SEQUENCE_NUMBER)
            .name(DEFAULT_NAME)
            .description(DEFAULT_DESCRIPTION)
            .acceptanceCriteria(DEFAULT_ACCEPTANCE_CRITERIA)
            .mandatory(DEFAULT_MANDATORY)
            .estimatedDurationHours(DEFAULT_ESTIMATED_DURATION_HOURS)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
        // Add required entity
        OverhaulStandard overhaulStandard;
        if (TestUtil.findAll(em, OverhaulStandard.class).isEmpty()) {
            overhaulStandard = OverhaulStandardResourceIT.createEntity();
            em.persist(overhaulStandard);
            em.flush();
        } else {
            overhaulStandard = TestUtil.findAll(em, OverhaulStandard.class).getFirst();
        }
        overhaulStandardStep.setStandard(overhaulStandard);
        return overhaulStandardStep;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static OverhaulStandardStep createUpdatedEntity(EntityManager em) {
        OverhaulStandardStep updatedOverhaulStandardStep = new OverhaulStandardStep()
            .stepCode(UPDATED_STEP_CODE)
            .sequenceNumber(UPDATED_SEQUENCE_NUMBER)
            .name(UPDATED_NAME)
            .description(UPDATED_DESCRIPTION)
            .acceptanceCriteria(UPDATED_ACCEPTANCE_CRITERIA)
            .mandatory(UPDATED_MANDATORY)
            .estimatedDurationHours(UPDATED_ESTIMATED_DURATION_HOURS)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        // Add required entity
        OverhaulStandard overhaulStandard;
        if (TestUtil.findAll(em, OverhaulStandard.class).isEmpty()) {
            overhaulStandard = OverhaulStandardResourceIT.createUpdatedEntity();
            em.persist(overhaulStandard);
            em.flush();
        } else {
            overhaulStandard = TestUtil.findAll(em, OverhaulStandard.class).getFirst();
        }
        updatedOverhaulStandardStep.setStandard(overhaulStandard);
        return updatedOverhaulStandardStep;
    }

    @BeforeEach
    void initTest() {
        overhaulStandardStep = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedOverhaulStandardStep != null) {
            overhaulStandardStepRepository.delete(insertedOverhaulStandardStep);
            insertedOverhaulStandardStep = null;
        }
    }

    @Test
    @Transactional
    void createOverhaulStandardStep() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the OverhaulStandardStep
        var returnedOverhaulStandardStep = om.readValue(
            restOverhaulStandardStepMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(overhaulStandardStep)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            OverhaulStandardStep.class
        );

        // Validate the OverhaulStandardStep in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertOverhaulStandardStepUpdatableFieldsEquals(
            returnedOverhaulStandardStep,
            getPersistedOverhaulStandardStep(returnedOverhaulStandardStep)
        );

        insertedOverhaulStandardStep = returnedOverhaulStandardStep;
    }

    @Test
    @Transactional
    void createOverhaulStandardStepWithExistingId() throws Exception {
        // Create the OverhaulStandardStep with an existing ID
        overhaulStandardStep.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restOverhaulStandardStepMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(overhaulStandardStep)))
            .andExpect(status().isBadRequest());

        // Validate the OverhaulStandardStep in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkStepCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        overhaulStandardStep.setStepCode(null);

        // Create the OverhaulStandardStep, which fails.

        restOverhaulStandardStepMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(overhaulStandardStep)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkSequenceNumberIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        overhaulStandardStep.setSequenceNumber(null);

        // Create the OverhaulStandardStep, which fails.

        restOverhaulStandardStepMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(overhaulStandardStep)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        overhaulStandardStep.setName(null);

        // Create the OverhaulStandardStep, which fails.

        restOverhaulStandardStepMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(overhaulStandardStep)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkMandatoryIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        overhaulStandardStep.setMandatory(null);

        // Create the OverhaulStandardStep, which fails.

        restOverhaulStandardStepMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(overhaulStandardStep)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllOverhaulStandardSteps() throws Exception {
        // Initialize the database
        insertedOverhaulStandardStep = overhaulStandardStepRepository.saveAndFlush(overhaulStandardStep);

        // Get all the overhaulStandardStepList
        restOverhaulStandardStepMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(overhaulStandardStep.getId().intValue())))
            .andExpect(jsonPath("$.[*].stepCode").value(hasItem(DEFAULT_STEP_CODE)))
            .andExpect(jsonPath("$.[*].sequenceNumber").value(hasItem(DEFAULT_SEQUENCE_NUMBER)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].acceptanceCriteria").value(hasItem(DEFAULT_ACCEPTANCE_CRITERIA)))
            .andExpect(jsonPath("$.[*].mandatory").value(hasItem(DEFAULT_MANDATORY)))
            .andExpect(jsonPath("$.[*].estimatedDurationHours").value(hasItem(sameNumber(DEFAULT_ESTIMATED_DURATION_HOURS))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllOverhaulStandardStepsWithEagerRelationshipsIsEnabled() throws Exception {
        when(overhaulStandardStepRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restOverhaulStandardStepMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(overhaulStandardStepRepositoryMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllOverhaulStandardStepsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(overhaulStandardStepRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restOverhaulStandardStepMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(overhaulStandardStepRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getOverhaulStandardStep() throws Exception {
        // Initialize the database
        insertedOverhaulStandardStep = overhaulStandardStepRepository.saveAndFlush(overhaulStandardStep);

        // Get the overhaulStandardStep
        restOverhaulStandardStepMockMvc
            .perform(get(ENTITY_API_URL_ID, overhaulStandardStep.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(overhaulStandardStep.getId().intValue()))
            .andExpect(jsonPath("$.stepCode").value(DEFAULT_STEP_CODE))
            .andExpect(jsonPath("$.sequenceNumber").value(DEFAULT_SEQUENCE_NUMBER))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.acceptanceCriteria").value(DEFAULT_ACCEPTANCE_CRITERIA))
            .andExpect(jsonPath("$.mandatory").value(DEFAULT_MANDATORY))
            .andExpect(jsonPath("$.estimatedDurationHours").value(sameNumber(DEFAULT_ESTIMATED_DURATION_HOURS)))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getNonExistingOverhaulStandardStep() throws Exception {
        // Get the overhaulStandardStep
        restOverhaulStandardStepMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingOverhaulStandardStep() throws Exception {
        // Initialize the database
        insertedOverhaulStandardStep = overhaulStandardStepRepository.saveAndFlush(overhaulStandardStep);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the overhaulStandardStep
        OverhaulStandardStep updatedOverhaulStandardStep = overhaulStandardStepRepository
            .findById(overhaulStandardStep.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedOverhaulStandardStep are not directly saved in db
        em.detach(updatedOverhaulStandardStep);
        updatedOverhaulStandardStep
            .stepCode(UPDATED_STEP_CODE)
            .sequenceNumber(UPDATED_SEQUENCE_NUMBER)
            .name(UPDATED_NAME)
            .description(UPDATED_DESCRIPTION)
            .acceptanceCriteria(UPDATED_ACCEPTANCE_CRITERIA)
            .mandatory(UPDATED_MANDATORY)
            .estimatedDurationHours(UPDATED_ESTIMATED_DURATION_HOURS)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restOverhaulStandardStepMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedOverhaulStandardStep.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedOverhaulStandardStep))
            )
            .andExpect(status().isOk());

        // Validate the OverhaulStandardStep in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedOverhaulStandardStepToMatchAllProperties(updatedOverhaulStandardStep);
    }

    @Test
    @Transactional
    void putNonExistingOverhaulStandardStep() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        overhaulStandardStep.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOverhaulStandardStepMockMvc
            .perform(
                put(ENTITY_API_URL_ID, overhaulStandardStep.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(overhaulStandardStep))
            )
            .andExpect(status().isBadRequest());

        // Validate the OverhaulStandardStep in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchOverhaulStandardStep() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        overhaulStandardStep.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOverhaulStandardStepMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(overhaulStandardStep))
            )
            .andExpect(status().isBadRequest());

        // Validate the OverhaulStandardStep in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamOverhaulStandardStep() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        overhaulStandardStep.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOverhaulStandardStepMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(overhaulStandardStep)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the OverhaulStandardStep in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateOverhaulStandardStepWithPatch() throws Exception {
        // Initialize the database
        insertedOverhaulStandardStep = overhaulStandardStepRepository.saveAndFlush(overhaulStandardStep);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the overhaulStandardStep using partial update
        OverhaulStandardStep partialUpdatedOverhaulStandardStep = new OverhaulStandardStep();
        partialUpdatedOverhaulStandardStep.setId(overhaulStandardStep.getId());

        partialUpdatedOverhaulStandardStep
            .stepCode(UPDATED_STEP_CODE)
            .estimatedDurationHours(UPDATED_ESTIMATED_DURATION_HOURS)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restOverhaulStandardStepMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOverhaulStandardStep.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOverhaulStandardStep))
            )
            .andExpect(status().isOk());

        // Validate the OverhaulStandardStep in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOverhaulStandardStepUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedOverhaulStandardStep, overhaulStandardStep),
            getPersistedOverhaulStandardStep(overhaulStandardStep)
        );
    }

    @Test
    @Transactional
    void fullUpdateOverhaulStandardStepWithPatch() throws Exception {
        // Initialize the database
        insertedOverhaulStandardStep = overhaulStandardStepRepository.saveAndFlush(overhaulStandardStep);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the overhaulStandardStep using partial update
        OverhaulStandardStep partialUpdatedOverhaulStandardStep = new OverhaulStandardStep();
        partialUpdatedOverhaulStandardStep.setId(overhaulStandardStep.getId());

        partialUpdatedOverhaulStandardStep
            .stepCode(UPDATED_STEP_CODE)
            .sequenceNumber(UPDATED_SEQUENCE_NUMBER)
            .name(UPDATED_NAME)
            .description(UPDATED_DESCRIPTION)
            .acceptanceCriteria(UPDATED_ACCEPTANCE_CRITERIA)
            .mandatory(UPDATED_MANDATORY)
            .estimatedDurationHours(UPDATED_ESTIMATED_DURATION_HOURS)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restOverhaulStandardStepMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOverhaulStandardStep.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOverhaulStandardStep))
            )
            .andExpect(status().isOk());

        // Validate the OverhaulStandardStep in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOverhaulStandardStepUpdatableFieldsEquals(
            partialUpdatedOverhaulStandardStep,
            getPersistedOverhaulStandardStep(partialUpdatedOverhaulStandardStep)
        );
    }

    @Test
    @Transactional
    void patchNonExistingOverhaulStandardStep() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        overhaulStandardStep.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOverhaulStandardStepMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, overhaulStandardStep.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(overhaulStandardStep))
            )
            .andExpect(status().isBadRequest());

        // Validate the OverhaulStandardStep in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchOverhaulStandardStep() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        overhaulStandardStep.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOverhaulStandardStepMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(overhaulStandardStep))
            )
            .andExpect(status().isBadRequest());

        // Validate the OverhaulStandardStep in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamOverhaulStandardStep() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        overhaulStandardStep.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOverhaulStandardStepMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(overhaulStandardStep)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the OverhaulStandardStep in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteOverhaulStandardStep() throws Exception {
        // Initialize the database
        insertedOverhaulStandardStep = overhaulStandardStepRepository.saveAndFlush(overhaulStandardStep);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the overhaulStandardStep
        restOverhaulStandardStepMockMvc
            .perform(delete(ENTITY_API_URL_ID, overhaulStandardStep.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return overhaulStandardStepRepository.count();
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

    protected OverhaulStandardStep getPersistedOverhaulStandardStep(OverhaulStandardStep overhaulStandardStep) {
        return overhaulStandardStepRepository.findById(overhaulStandardStep.getId()).orElseThrow();
    }

    protected void assertPersistedOverhaulStandardStepToMatchAllProperties(OverhaulStandardStep expectedOverhaulStandardStep) {
        assertOverhaulStandardStepAllPropertiesEquals(
            expectedOverhaulStandardStep,
            getPersistedOverhaulStandardStep(expectedOverhaulStandardStep)
        );
    }

    protected void assertPersistedOverhaulStandardStepToMatchUpdatableProperties(OverhaulStandardStep expectedOverhaulStandardStep) {
        assertOverhaulStandardStepAllUpdatablePropertiesEquals(
            expectedOverhaulStandardStep,
            getPersistedOverhaulStandardStep(expectedOverhaulStandardStep)
        );
    }
}
