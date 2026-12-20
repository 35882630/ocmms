package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.MaterialStockBalanceAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.MaterialInventory;
import com.ocmms.cmms.domain.MaterialStockBalance;
import com.ocmms.cmms.domain.StockLocation;
import com.ocmms.cmms.repository.MaterialStockBalanceRepository;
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
 * Integration tests for the {@link MaterialStockBalanceResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class MaterialStockBalanceResourceIT {

    private static final BigDecimal DEFAULT_QUANTITY = new BigDecimal(1);
    private static final BigDecimal UPDATED_QUANTITY = new BigDecimal(2);

    private static final Long DEFAULT_REVISION = 1L;
    private static final Long UPDATED_REVISION = 2L;

    private static final String ENTITY_API_URL = "/api/material-stock-balances";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MaterialStockBalanceRepository materialStockBalanceRepository;

    @Mock
    private MaterialStockBalanceRepository materialStockBalanceRepositoryMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMaterialStockBalanceMockMvc;

    private MaterialStockBalance materialStockBalance;

    private MaterialStockBalance insertedMaterialStockBalance;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialStockBalance createEntity(EntityManager em) {
        MaterialStockBalance materialStockBalance = new MaterialStockBalance().quantity(DEFAULT_QUANTITY).revision(DEFAULT_REVISION);
        // Add required entity
        MaterialInventory materialInventory;
        if (TestUtil.findAll(em, MaterialInventory.class).isEmpty()) {
            materialInventory = MaterialInventoryResourceIT.createEntity();
            em.persist(materialInventory);
            em.flush();
        } else {
            materialInventory = TestUtil.findAll(em, MaterialInventory.class).getFirst();
        }
        materialStockBalance.setMaterial(materialInventory);
        // Add required entity
        StockLocation stockLocation;
        if (TestUtil.findAll(em, StockLocation.class).isEmpty()) {
            stockLocation = StockLocationResourceIT.createEntity(em);
            em.persist(stockLocation);
            em.flush();
        } else {
            stockLocation = TestUtil.findAll(em, StockLocation.class).getFirst();
        }
        materialStockBalance.setLocation(stockLocation);
        return materialStockBalance;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialStockBalance createUpdatedEntity(EntityManager em) {
        MaterialStockBalance updatedMaterialStockBalance = new MaterialStockBalance().quantity(UPDATED_QUANTITY).revision(UPDATED_REVISION);
        // Add required entity
        MaterialInventory materialInventory;
        if (TestUtil.findAll(em, MaterialInventory.class).isEmpty()) {
            materialInventory = MaterialInventoryResourceIT.createUpdatedEntity();
            em.persist(materialInventory);
            em.flush();
        } else {
            materialInventory = TestUtil.findAll(em, MaterialInventory.class).getFirst();
        }
        updatedMaterialStockBalance.setMaterial(materialInventory);
        // Add required entity
        StockLocation stockLocation;
        if (TestUtil.findAll(em, StockLocation.class).isEmpty()) {
            stockLocation = StockLocationResourceIT.createUpdatedEntity(em);
            em.persist(stockLocation);
            em.flush();
        } else {
            stockLocation = TestUtil.findAll(em, StockLocation.class).getFirst();
        }
        updatedMaterialStockBalance.setLocation(stockLocation);
        return updatedMaterialStockBalance;
    }

    @BeforeEach
    void initTest() {
        materialStockBalance = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedMaterialStockBalance != null) {
            materialStockBalanceRepository.delete(insertedMaterialStockBalance);
            insertedMaterialStockBalance = null;
        }
    }

    @Test
    @Transactional
    void createMaterialStockBalance() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MaterialStockBalance
        var returnedMaterialStockBalance = om.readValue(
            restMaterialStockBalanceMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialStockBalance)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MaterialStockBalance.class
        );

        // Validate the MaterialStockBalance in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertMaterialStockBalanceUpdatableFieldsEquals(
            returnedMaterialStockBalance,
            getPersistedMaterialStockBalance(returnedMaterialStockBalance)
        );

        insertedMaterialStockBalance = returnedMaterialStockBalance;
    }

    @Test
    @Transactional
    void createMaterialStockBalanceWithExistingId() throws Exception {
        // Create the MaterialStockBalance with an existing ID
        materialStockBalance.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMaterialStockBalanceMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialStockBalance)))
            .andExpect(status().isBadRequest());

        // Validate the MaterialStockBalance in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkQuantityIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        materialStockBalance.setQuantity(null);

        // Create the MaterialStockBalance, which fails.

        restMaterialStockBalanceMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialStockBalance)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkRevisionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        materialStockBalance.setRevision(null);

        // Create the MaterialStockBalance, which fails.

        restMaterialStockBalanceMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialStockBalance)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllMaterialStockBalances() throws Exception {
        // Initialize the database
        insertedMaterialStockBalance = materialStockBalanceRepository.saveAndFlush(materialStockBalance);

        // Get all the materialStockBalanceList
        restMaterialStockBalanceMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialStockBalance.getId().intValue())))
            .andExpect(jsonPath("$.[*].quantity").value(hasItem(sameNumber(DEFAULT_QUANTITY))))
            .andExpect(jsonPath("$.[*].revision").value(hasItem(DEFAULT_REVISION.intValue())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMaterialStockBalancesWithEagerRelationshipsIsEnabled() throws Exception {
        when(materialStockBalanceRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restMaterialStockBalanceMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(materialStockBalanceRepositoryMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMaterialStockBalancesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(materialStockBalanceRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restMaterialStockBalanceMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(materialStockBalanceRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getMaterialStockBalance() throws Exception {
        // Initialize the database
        insertedMaterialStockBalance = materialStockBalanceRepository.saveAndFlush(materialStockBalance);

        // Get the materialStockBalance
        restMaterialStockBalanceMockMvc
            .perform(get(ENTITY_API_URL_ID, materialStockBalance.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(materialStockBalance.getId().intValue()))
            .andExpect(jsonPath("$.quantity").value(sameNumber(DEFAULT_QUANTITY)))
            .andExpect(jsonPath("$.revision").value(DEFAULT_REVISION.intValue()));
    }

    @Test
    @Transactional
    void getNonExistingMaterialStockBalance() throws Exception {
        // Get the materialStockBalance
        restMaterialStockBalanceMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMaterialStockBalance() throws Exception {
        // Initialize the database
        insertedMaterialStockBalance = materialStockBalanceRepository.saveAndFlush(materialStockBalance);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialStockBalance
        MaterialStockBalance updatedMaterialStockBalance = materialStockBalanceRepository
            .findById(materialStockBalance.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedMaterialStockBalance are not directly saved in db
        em.detach(updatedMaterialStockBalance);
        updatedMaterialStockBalance.quantity(UPDATED_QUANTITY).revision(UPDATED_REVISION);

        restMaterialStockBalanceMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedMaterialStockBalance.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedMaterialStockBalance))
            )
            .andExpect(status().isOk());

        // Validate the MaterialStockBalance in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMaterialStockBalanceToMatchAllProperties(updatedMaterialStockBalance);
    }

    @Test
    @Transactional
    void putNonExistingMaterialStockBalance() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialStockBalance.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialStockBalanceMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialStockBalance.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialStockBalance))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialStockBalance in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMaterialStockBalance() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialStockBalance.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialStockBalanceMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialStockBalance))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialStockBalance in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMaterialStockBalance() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialStockBalance.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialStockBalanceMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialStockBalance)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialStockBalance in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMaterialStockBalanceWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialStockBalance = materialStockBalanceRepository.saveAndFlush(materialStockBalance);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialStockBalance using partial update
        MaterialStockBalance partialUpdatedMaterialStockBalance = new MaterialStockBalance();
        partialUpdatedMaterialStockBalance.setId(materialStockBalance.getId());

        partialUpdatedMaterialStockBalance.quantity(UPDATED_QUANTITY).revision(UPDATED_REVISION);

        restMaterialStockBalanceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialStockBalance.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialStockBalance))
            )
            .andExpect(status().isOk());

        // Validate the MaterialStockBalance in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialStockBalanceUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMaterialStockBalance, materialStockBalance),
            getPersistedMaterialStockBalance(materialStockBalance)
        );
    }

    @Test
    @Transactional
    void fullUpdateMaterialStockBalanceWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialStockBalance = materialStockBalanceRepository.saveAndFlush(materialStockBalance);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialStockBalance using partial update
        MaterialStockBalance partialUpdatedMaterialStockBalance = new MaterialStockBalance();
        partialUpdatedMaterialStockBalance.setId(materialStockBalance.getId());

        partialUpdatedMaterialStockBalance.quantity(UPDATED_QUANTITY).revision(UPDATED_REVISION);

        restMaterialStockBalanceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialStockBalance.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialStockBalance))
            )
            .andExpect(status().isOk());

        // Validate the MaterialStockBalance in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialStockBalanceUpdatableFieldsEquals(
            partialUpdatedMaterialStockBalance,
            getPersistedMaterialStockBalance(partialUpdatedMaterialStockBalance)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMaterialStockBalance() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialStockBalance.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialStockBalanceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, materialStockBalance.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialStockBalance))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialStockBalance in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMaterialStockBalance() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialStockBalance.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialStockBalanceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialStockBalance))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialStockBalance in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMaterialStockBalance() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialStockBalance.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialStockBalanceMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(materialStockBalance)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialStockBalance in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMaterialStockBalance() throws Exception {
        // Initialize the database
        insertedMaterialStockBalance = materialStockBalanceRepository.saveAndFlush(materialStockBalance);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the materialStockBalance
        restMaterialStockBalanceMockMvc
            .perform(delete(ENTITY_API_URL_ID, materialStockBalance.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return materialStockBalanceRepository.count();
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

    protected MaterialStockBalance getPersistedMaterialStockBalance(MaterialStockBalance materialStockBalance) {
        return materialStockBalanceRepository.findById(materialStockBalance.getId()).orElseThrow();
    }

    protected void assertPersistedMaterialStockBalanceToMatchAllProperties(MaterialStockBalance expectedMaterialStockBalance) {
        assertMaterialStockBalanceAllPropertiesEquals(
            expectedMaterialStockBalance,
            getPersistedMaterialStockBalance(expectedMaterialStockBalance)
        );
    }

    protected void assertPersistedMaterialStockBalanceToMatchUpdatableProperties(MaterialStockBalance expectedMaterialStockBalance) {
        assertMaterialStockBalanceAllUpdatablePropertiesEquals(
            expectedMaterialStockBalance,
            getPersistedMaterialStockBalance(expectedMaterialStockBalance)
        );
    }
}
