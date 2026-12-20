package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.MaterialStockReconciliationAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.MaterialStockReconciliation;
import com.ocmms.cmms.repository.MaterialStockReconciliationRepository;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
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
 * Integration tests for the {@link MaterialStockReconciliationResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class MaterialStockReconciliationResourceIT {

    private static final String DEFAULT_ENTITY_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_ENTITY_TYPE = "BBBBBBBBBB";

    private static final Long DEFAULT_ENTITY_ID = 1L;
    private static final Long UPDATED_ENTITY_ID = 2L;

    private static final Boolean DEFAULT_PREVIOUS_VALUE_KNOWN = false;
    private static final Boolean UPDATED_PREVIOUS_VALUE_KNOWN = true;

    private static final BigDecimal DEFAULT_PREVIOUS_QUANTITY = new BigDecimal(1);
    private static final BigDecimal UPDATED_PREVIOUS_QUANTITY = new BigDecimal(2);

    private static final BigDecimal DEFAULT_QUANTITY = new BigDecimal(1);
    private static final BigDecimal UPDATED_QUANTITY = new BigDecimal(2);

    private static final String DEFAULT_RECONCILED_BY = "AAAAAAAAAA";
    private static final String UPDATED_RECONCILED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_RECONCILED_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_RECONCILED_AT = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/material-stock-reconciliations";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MaterialStockReconciliationRepository materialStockReconciliationRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMaterialStockReconciliationMockMvc;

    private MaterialStockReconciliation materialStockReconciliation;

    private MaterialStockReconciliation insertedMaterialStockReconciliation;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialStockReconciliation createEntity() {
        return new MaterialStockReconciliation()
            .entityType(DEFAULT_ENTITY_TYPE)
            .entityId(DEFAULT_ENTITY_ID)
            .previousValueKnown(DEFAULT_PREVIOUS_VALUE_KNOWN)
            .previousQuantity(DEFAULT_PREVIOUS_QUANTITY)
            .quantity(DEFAULT_QUANTITY)
            .reconciledBy(DEFAULT_RECONCILED_BY)
            .reconciledAt(DEFAULT_RECONCILED_AT);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialStockReconciliation createUpdatedEntity() {
        return new MaterialStockReconciliation()
            .entityType(UPDATED_ENTITY_TYPE)
            .entityId(UPDATED_ENTITY_ID)
            .previousValueKnown(UPDATED_PREVIOUS_VALUE_KNOWN)
            .previousQuantity(UPDATED_PREVIOUS_QUANTITY)
            .quantity(UPDATED_QUANTITY)
            .reconciledBy(UPDATED_RECONCILED_BY)
            .reconciledAt(UPDATED_RECONCILED_AT);
    }

    @BeforeEach
    void initTest() {
        materialStockReconciliation = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMaterialStockReconciliation != null) {
            materialStockReconciliationRepository.delete(insertedMaterialStockReconciliation);
            insertedMaterialStockReconciliation = null;
        }
    }

    @Test
    @Transactional
    void createMaterialStockReconciliation() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MaterialStockReconciliation
        var returnedMaterialStockReconciliation = om.readValue(
            restMaterialStockReconciliationMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialStockReconciliation))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MaterialStockReconciliation.class
        );

        // Validate the MaterialStockReconciliation in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertMaterialStockReconciliationUpdatableFieldsEquals(
            returnedMaterialStockReconciliation,
            getPersistedMaterialStockReconciliation(returnedMaterialStockReconciliation)
        );

        insertedMaterialStockReconciliation = returnedMaterialStockReconciliation;
    }

    @Test
    @Transactional
    void createMaterialStockReconciliationWithExistingId() throws Exception {
        // Create the MaterialStockReconciliation with an existing ID
        materialStockReconciliation.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMaterialStockReconciliationMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialStockReconciliation))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialStockReconciliation in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkEntityTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        materialStockReconciliation.setEntityType(null);

        // Create the MaterialStockReconciliation, which fails.

        restMaterialStockReconciliationMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialStockReconciliation))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEntityIdIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        materialStockReconciliation.setEntityId(null);

        // Create the MaterialStockReconciliation, which fails.

        restMaterialStockReconciliationMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialStockReconciliation))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPreviousValueKnownIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        materialStockReconciliation.setPreviousValueKnown(null);

        // Create the MaterialStockReconciliation, which fails.

        restMaterialStockReconciliationMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialStockReconciliation))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkQuantityIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        materialStockReconciliation.setQuantity(null);

        // Create the MaterialStockReconciliation, which fails.

        restMaterialStockReconciliationMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialStockReconciliation))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkReconciledByIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        materialStockReconciliation.setReconciledBy(null);

        // Create the MaterialStockReconciliation, which fails.

        restMaterialStockReconciliationMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialStockReconciliation))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkReconciledAtIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        materialStockReconciliation.setReconciledAt(null);

        // Create the MaterialStockReconciliation, which fails.

        restMaterialStockReconciliationMockMvc
            .perform(
                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialStockReconciliation))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllMaterialStockReconciliations() throws Exception {
        // Initialize the database
        insertedMaterialStockReconciliation = materialStockReconciliationRepository.saveAndFlush(materialStockReconciliation);

        // Get all the materialStockReconciliationList
        restMaterialStockReconciliationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialStockReconciliation.getId().intValue())))
            .andExpect(jsonPath("$.[*].entityType").value(hasItem(DEFAULT_ENTITY_TYPE)))
            .andExpect(jsonPath("$.[*].entityId").value(hasItem(DEFAULT_ENTITY_ID.intValue())))
            .andExpect(jsonPath("$.[*].previousValueKnown").value(hasItem(DEFAULT_PREVIOUS_VALUE_KNOWN)))
            .andExpect(jsonPath("$.[*].previousQuantity").value(hasItem(sameNumber(DEFAULT_PREVIOUS_QUANTITY))))
            .andExpect(jsonPath("$.[*].quantity").value(hasItem(sameNumber(DEFAULT_QUANTITY))))
            .andExpect(jsonPath("$.[*].reconciledBy").value(hasItem(DEFAULT_RECONCILED_BY)))
            .andExpect(jsonPath("$.[*].reconciledAt").value(hasItem(DEFAULT_RECONCILED_AT.toString())));
    }

    @Test
    @Transactional
    void getMaterialStockReconciliation() throws Exception {
        // Initialize the database
        insertedMaterialStockReconciliation = materialStockReconciliationRepository.saveAndFlush(materialStockReconciliation);

        // Get the materialStockReconciliation
        restMaterialStockReconciliationMockMvc
            .perform(get(ENTITY_API_URL_ID, materialStockReconciliation.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(materialStockReconciliation.getId().intValue()))
            .andExpect(jsonPath("$.entityType").value(DEFAULT_ENTITY_TYPE))
            .andExpect(jsonPath("$.entityId").value(DEFAULT_ENTITY_ID.intValue()))
            .andExpect(jsonPath("$.previousValueKnown").value(DEFAULT_PREVIOUS_VALUE_KNOWN))
            .andExpect(jsonPath("$.previousQuantity").value(sameNumber(DEFAULT_PREVIOUS_QUANTITY)))
            .andExpect(jsonPath("$.quantity").value(sameNumber(DEFAULT_QUANTITY)))
            .andExpect(jsonPath("$.reconciledBy").value(DEFAULT_RECONCILED_BY))
            .andExpect(jsonPath("$.reconciledAt").value(DEFAULT_RECONCILED_AT.toString()));
    }

    @Test
    @Transactional
    void getNonExistingMaterialStockReconciliation() throws Exception {
        // Get the materialStockReconciliation
        restMaterialStockReconciliationMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMaterialStockReconciliation() throws Exception {
        // Initialize the database
        insertedMaterialStockReconciliation = materialStockReconciliationRepository.saveAndFlush(materialStockReconciliation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialStockReconciliation
        MaterialStockReconciliation updatedMaterialStockReconciliation = materialStockReconciliationRepository
            .findById(materialStockReconciliation.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedMaterialStockReconciliation are not directly saved in db
        em.detach(updatedMaterialStockReconciliation);
        updatedMaterialStockReconciliation
            .entityType(UPDATED_ENTITY_TYPE)
            .entityId(UPDATED_ENTITY_ID)
            .previousValueKnown(UPDATED_PREVIOUS_VALUE_KNOWN)
            .previousQuantity(UPDATED_PREVIOUS_QUANTITY)
            .quantity(UPDATED_QUANTITY)
            .reconciledBy(UPDATED_RECONCILED_BY)
            .reconciledAt(UPDATED_RECONCILED_AT);

        restMaterialStockReconciliationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedMaterialStockReconciliation.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedMaterialStockReconciliation))
            )
            .andExpect(status().isOk());

        // Validate the MaterialStockReconciliation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMaterialStockReconciliationToMatchAllProperties(updatedMaterialStockReconciliation);
    }

    @Test
    @Transactional
    void putNonExistingMaterialStockReconciliation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialStockReconciliation.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialStockReconciliationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialStockReconciliation.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialStockReconciliation))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialStockReconciliation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMaterialStockReconciliation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialStockReconciliation.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialStockReconciliationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialStockReconciliation))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialStockReconciliation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMaterialStockReconciliation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialStockReconciliation.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialStockReconciliationMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialStockReconciliation)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialStockReconciliation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMaterialStockReconciliationWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialStockReconciliation = materialStockReconciliationRepository.saveAndFlush(materialStockReconciliation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialStockReconciliation using partial update
        MaterialStockReconciliation partialUpdatedMaterialStockReconciliation = new MaterialStockReconciliation();
        partialUpdatedMaterialStockReconciliation.setId(materialStockReconciliation.getId());

        partialUpdatedMaterialStockReconciliation
            .entityType(UPDATED_ENTITY_TYPE)
            .quantity(UPDATED_QUANTITY)
            .reconciledBy(UPDATED_RECONCILED_BY);

        restMaterialStockReconciliationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialStockReconciliation.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialStockReconciliation))
            )
            .andExpect(status().isOk());

        // Validate the MaterialStockReconciliation in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialStockReconciliationUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMaterialStockReconciliation, materialStockReconciliation),
            getPersistedMaterialStockReconciliation(materialStockReconciliation)
        );
    }

    @Test
    @Transactional
    void fullUpdateMaterialStockReconciliationWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialStockReconciliation = materialStockReconciliationRepository.saveAndFlush(materialStockReconciliation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialStockReconciliation using partial update
        MaterialStockReconciliation partialUpdatedMaterialStockReconciliation = new MaterialStockReconciliation();
        partialUpdatedMaterialStockReconciliation.setId(materialStockReconciliation.getId());

        partialUpdatedMaterialStockReconciliation
            .entityType(UPDATED_ENTITY_TYPE)
            .entityId(UPDATED_ENTITY_ID)
            .previousValueKnown(UPDATED_PREVIOUS_VALUE_KNOWN)
            .previousQuantity(UPDATED_PREVIOUS_QUANTITY)
            .quantity(UPDATED_QUANTITY)
            .reconciledBy(UPDATED_RECONCILED_BY)
            .reconciledAt(UPDATED_RECONCILED_AT);

        restMaterialStockReconciliationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialStockReconciliation.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialStockReconciliation))
            )
            .andExpect(status().isOk());

        // Validate the MaterialStockReconciliation in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialStockReconciliationUpdatableFieldsEquals(
            partialUpdatedMaterialStockReconciliation,
            getPersistedMaterialStockReconciliation(partialUpdatedMaterialStockReconciliation)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMaterialStockReconciliation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialStockReconciliation.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialStockReconciliationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, materialStockReconciliation.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialStockReconciliation))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialStockReconciliation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMaterialStockReconciliation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialStockReconciliation.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialStockReconciliationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialStockReconciliation))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialStockReconciliation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMaterialStockReconciliation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialStockReconciliation.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialStockReconciliationMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(materialStockReconciliation))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialStockReconciliation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMaterialStockReconciliation() throws Exception {
        // Initialize the database
        insertedMaterialStockReconciliation = materialStockReconciliationRepository.saveAndFlush(materialStockReconciliation);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the materialStockReconciliation
        restMaterialStockReconciliationMockMvc
            .perform(delete(ENTITY_API_URL_ID, materialStockReconciliation.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return materialStockReconciliationRepository.count();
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

    protected MaterialStockReconciliation getPersistedMaterialStockReconciliation(MaterialStockReconciliation materialStockReconciliation) {
        return materialStockReconciliationRepository.findById(materialStockReconciliation.getId()).orElseThrow();
    }

    protected void assertPersistedMaterialStockReconciliationToMatchAllProperties(
        MaterialStockReconciliation expectedMaterialStockReconciliation
    ) {
        assertMaterialStockReconciliationAllPropertiesEquals(
            expectedMaterialStockReconciliation,
            getPersistedMaterialStockReconciliation(expectedMaterialStockReconciliation)
        );
    }

    protected void assertPersistedMaterialStockReconciliationToMatchUpdatableProperties(
        MaterialStockReconciliation expectedMaterialStockReconciliation
    ) {
        assertMaterialStockReconciliationAllUpdatablePropertiesEquals(
            expectedMaterialStockReconciliation,
            getPersistedMaterialStockReconciliation(expectedMaterialStockReconciliation)
        );
    }
}
