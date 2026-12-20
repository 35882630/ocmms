package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.MaterialStockLineAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.MaterialInventory;
import com.ocmms.cmms.domain.MaterialStockDocument;
import com.ocmms.cmms.domain.MaterialStockLine;
import com.ocmms.cmms.domain.StockLocation;
import com.ocmms.cmms.repository.MaterialStockLineRepository;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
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
 * Integration tests for the {@link MaterialStockLineResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class MaterialStockLineResourceIT {

    private static final BigDecimal DEFAULT_QUANTITY = new BigDecimal(1);
    private static final BigDecimal UPDATED_QUANTITY = new BigDecimal(2);

    private static final BigDecimal DEFAULT_SNAPSHOT_QUANTITY = new BigDecimal(1);
    private static final BigDecimal UPDATED_SNAPSHOT_QUANTITY = new BigDecimal(2);

    private static final Long DEFAULT_SNAPSHOT_REVISION = 1L;
    private static final Long UPDATED_SNAPSHOT_REVISION = 2L;

    private static final BigDecimal DEFAULT_POSTED_DELTA = new BigDecimal(1);
    private static final BigDecimal UPDATED_POSTED_DELTA = new BigDecimal(2);

    private static final String ENTITY_API_URL = "/api/material-stock-lines";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MaterialStockLineRepository materialStockLineRepository;

    @Mock
    private MaterialStockLineRepository materialStockLineRepositoryMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMaterialStockLineMockMvc;

    private MaterialStockLine materialStockLine;

    private MaterialStockLine insertedMaterialStockLine;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialStockLine createEntity(EntityManager em) {
        MaterialStockLine materialStockLine = new MaterialStockLine()
            .quantity(DEFAULT_QUANTITY)
            .snapshotQuantity(DEFAULT_SNAPSHOT_QUANTITY)
            .snapshotRevision(DEFAULT_SNAPSHOT_REVISION)
            .postedDelta(DEFAULT_POSTED_DELTA);
        // Add required entity
        MaterialStockDocument materialStockDocument;
        if (TestUtil.findAll(em, MaterialStockDocument.class).isEmpty()) {
            materialStockDocument = MaterialStockDocumentResourceIT.createEntity();
            em.persist(materialStockDocument);
            em.flush();
        } else {
            materialStockDocument = TestUtil.findAll(em, MaterialStockDocument.class).getFirst();
        }
        materialStockLine.setDocument(materialStockDocument);
        // Add required entity
        MaterialInventory materialInventory;
        if (TestUtil.findAll(em, MaterialInventory.class).isEmpty()) {
            materialInventory = MaterialInventoryResourceIT.createEntity();
            em.persist(materialInventory);
            em.flush();
        } else {
            materialInventory = TestUtil.findAll(em, MaterialInventory.class).getFirst();
        }
        materialStockLine.setMaterial(materialInventory);
        // Add required entity
        StockLocation stockLocation;
        if (TestUtil.findAll(em, StockLocation.class).isEmpty()) {
            stockLocation = StockLocationResourceIT.createEntity(em);
            em.persist(stockLocation);
            em.flush();
        } else {
            stockLocation = TestUtil.findAll(em, StockLocation.class).getFirst();
        }
        materialStockLine.setLocation(stockLocation);
        return materialStockLine;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialStockLine createUpdatedEntity(EntityManager em) {
        MaterialStockLine updatedMaterialStockLine = new MaterialStockLine()
            .quantity(UPDATED_QUANTITY)
            .snapshotQuantity(UPDATED_SNAPSHOT_QUANTITY)
            .snapshotRevision(UPDATED_SNAPSHOT_REVISION)
            .postedDelta(UPDATED_POSTED_DELTA);
        // Add required entity
        MaterialStockDocument materialStockDocument;
        if (TestUtil.findAll(em, MaterialStockDocument.class).isEmpty()) {
            materialStockDocument = MaterialStockDocumentResourceIT.createUpdatedEntity();
            em.persist(materialStockDocument);
            em.flush();
        } else {
            materialStockDocument = TestUtil.findAll(em, MaterialStockDocument.class).getFirst();
        }
        updatedMaterialStockLine.setDocument(materialStockDocument);
        // Add required entity
        MaterialInventory materialInventory;
        if (TestUtil.findAll(em, MaterialInventory.class).isEmpty()) {
            materialInventory = MaterialInventoryResourceIT.createUpdatedEntity();
            em.persist(materialInventory);
            em.flush();
        } else {
            materialInventory = TestUtil.findAll(em, MaterialInventory.class).getFirst();
        }
        updatedMaterialStockLine.setMaterial(materialInventory);
        // Add required entity
        StockLocation stockLocation;
        if (TestUtil.findAll(em, StockLocation.class).isEmpty()) {
            stockLocation = StockLocationResourceIT.createUpdatedEntity(em);
            em.persist(stockLocation);
            em.flush();
        } else {
            stockLocation = TestUtil.findAll(em, StockLocation.class).getFirst();
        }
        updatedMaterialStockLine.setLocation(stockLocation);
        return updatedMaterialStockLine;
    }

    @BeforeEach
    void initTest() {
        materialStockLine = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedMaterialStockLine != null) {
            materialStockLineRepository.delete(insertedMaterialStockLine);
            insertedMaterialStockLine = null;
        }
    }

    @Test
    @Transactional
    void createMaterialStockLine() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MaterialStockLine
        var returnedMaterialStockLine = om.readValue(
            restMaterialStockLineMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialStockLine)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MaterialStockLine.class
        );

        // Validate the MaterialStockLine in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertMaterialStockLineUpdatableFieldsEquals(returnedMaterialStockLine, getPersistedMaterialStockLine(returnedMaterialStockLine));

        insertedMaterialStockLine = returnedMaterialStockLine;
    }

    @Test
    @Transactional
    void createMaterialStockLineWithExistingId() throws Exception {
        // Create the MaterialStockLine with an existing ID
        materialStockLine.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMaterialStockLineMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialStockLine)))
            .andExpect(status().isBadRequest());

        // Validate the MaterialStockLine in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkQuantityIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        materialStockLine.setQuantity(null);

        // Create the MaterialStockLine, which fails.

        restMaterialStockLineMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialStockLine)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllMaterialStockLines() throws Exception {
        // Initialize the database
        insertedMaterialStockLine = materialStockLineRepository.saveAndFlush(materialStockLine);

        // Get all the materialStockLineList
        restMaterialStockLineMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialStockLine.getId().intValue())))
            .andExpect(jsonPath("$.[*].quantity").value(hasItem(sameNumber(DEFAULT_QUANTITY))))
            .andExpect(jsonPath("$.[*].snapshotQuantity").value(hasItem(sameNumber(DEFAULT_SNAPSHOT_QUANTITY))))
            .andExpect(jsonPath("$.[*].snapshotRevision").value(hasItem(DEFAULT_SNAPSHOT_REVISION.intValue())))
            .andExpect(jsonPath("$.[*].postedDelta").value(hasItem(sameNumber(DEFAULT_POSTED_DELTA))));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMaterialStockLinesWithEagerRelationshipsIsEnabled() throws Exception {
        when(materialStockLineRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restMaterialStockLineMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(materialStockLineRepositoryMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMaterialStockLinesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(materialStockLineRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restMaterialStockLineMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(materialStockLineRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getMaterialStockLine() throws Exception {
        // Initialize the database
        insertedMaterialStockLine = materialStockLineRepository.saveAndFlush(materialStockLine);

        // Get the materialStockLine
        restMaterialStockLineMockMvc
            .perform(get(ENTITY_API_URL_ID, materialStockLine.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(materialStockLine.getId().intValue()))
            .andExpect(jsonPath("$.quantity").value(sameNumber(DEFAULT_QUANTITY)))
            .andExpect(jsonPath("$.snapshotQuantity").value(sameNumber(DEFAULT_SNAPSHOT_QUANTITY)))
            .andExpect(jsonPath("$.snapshotRevision").value(DEFAULT_SNAPSHOT_REVISION.intValue()))
            .andExpect(jsonPath("$.postedDelta").value(sameNumber(DEFAULT_POSTED_DELTA)));
    }

    @Test
    @Transactional
    void getNonExistingMaterialStockLine() throws Exception {
        // Get the materialStockLine
        restMaterialStockLineMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMaterialStockLine() throws Exception {
        // Initialize the database
        insertedMaterialStockLine = materialStockLineRepository.saveAndFlush(materialStockLine);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialStockLine
        MaterialStockLine updatedMaterialStockLine = materialStockLineRepository.findById(materialStockLine.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedMaterialStockLine are not directly saved in db
        em.detach(updatedMaterialStockLine);
        updatedMaterialStockLine
            .quantity(UPDATED_QUANTITY)
            .snapshotQuantity(UPDATED_SNAPSHOT_QUANTITY)
            .snapshotRevision(UPDATED_SNAPSHOT_REVISION)
            .postedDelta(UPDATED_POSTED_DELTA);

        restMaterialStockLineMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedMaterialStockLine.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedMaterialStockLine))
            )
            .andExpect(status().isOk());

        // Validate the MaterialStockLine in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMaterialStockLineToMatchAllProperties(updatedMaterialStockLine);
    }

    @Test
    @Transactional
    void putNonExistingMaterialStockLine() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialStockLine.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialStockLineMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialStockLine.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialStockLine))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialStockLine in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMaterialStockLine() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialStockLine.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialStockLineMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialStockLine))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialStockLine in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMaterialStockLine() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialStockLine.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialStockLineMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialStockLine)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialStockLine in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMaterialStockLineWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialStockLine = materialStockLineRepository.saveAndFlush(materialStockLine);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialStockLine using partial update
        MaterialStockLine partialUpdatedMaterialStockLine = new MaterialStockLine();
        partialUpdatedMaterialStockLine.setId(materialStockLine.getId());

        partialUpdatedMaterialStockLine.quantity(UPDATED_QUANTITY);

        restMaterialStockLineMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialStockLine.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialStockLine))
            )
            .andExpect(status().isOk());

        // Validate the MaterialStockLine in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialStockLineUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMaterialStockLine, materialStockLine),
            getPersistedMaterialStockLine(materialStockLine)
        );
    }

    @Test
    @Transactional
    void fullUpdateMaterialStockLineWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialStockLine = materialStockLineRepository.saveAndFlush(materialStockLine);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialStockLine using partial update
        MaterialStockLine partialUpdatedMaterialStockLine = new MaterialStockLine();
        partialUpdatedMaterialStockLine.setId(materialStockLine.getId());

        partialUpdatedMaterialStockLine
            .quantity(UPDATED_QUANTITY)
            .snapshotQuantity(UPDATED_SNAPSHOT_QUANTITY)
            .snapshotRevision(UPDATED_SNAPSHOT_REVISION)
            .postedDelta(UPDATED_POSTED_DELTA);

        restMaterialStockLineMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialStockLine.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialStockLine))
            )
            .andExpect(status().isOk());

        // Validate the MaterialStockLine in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialStockLineUpdatableFieldsEquals(
            partialUpdatedMaterialStockLine,
            getPersistedMaterialStockLine(partialUpdatedMaterialStockLine)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMaterialStockLine() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialStockLine.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialStockLineMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, materialStockLine.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialStockLine))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialStockLine in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMaterialStockLine() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialStockLine.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialStockLineMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialStockLine))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialStockLine in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMaterialStockLine() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialStockLine.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialStockLineMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(materialStockLine)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialStockLine in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMaterialStockLine() throws Exception {
        // Initialize the database
        insertedMaterialStockLine = materialStockLineRepository.saveAndFlush(materialStockLine);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the materialStockLine
        restMaterialStockLineMockMvc
            .perform(delete(ENTITY_API_URL_ID, materialStockLine.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return materialStockLineRepository.count();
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

    protected MaterialStockLine getPersistedMaterialStockLine(MaterialStockLine materialStockLine) {
        return materialStockLineRepository.findById(materialStockLine.getId()).orElseThrow();
    }

    protected void assertPersistedMaterialStockLineToMatchAllProperties(MaterialStockLine expectedMaterialStockLine) {
        assertMaterialStockLineAllPropertiesEquals(expectedMaterialStockLine, getPersistedMaterialStockLine(expectedMaterialStockLine));
    }

    protected void assertPersistedMaterialStockLineToMatchUpdatableProperties(MaterialStockLine expectedMaterialStockLine) {
        assertMaterialStockLineAllUpdatablePropertiesEquals(
            expectedMaterialStockLine,
            getPersistedMaterialStockLine(expectedMaterialStockLine)
        );
    }
}
