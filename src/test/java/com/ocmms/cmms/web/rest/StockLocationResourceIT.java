package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.StockLocationAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.StockLocation;
import com.ocmms.cmms.domain.Warehouse;
import com.ocmms.cmms.repository.StockLocationRepository;
import com.ocmms.cmms.service.dto.StockLocationDTO;
import com.ocmms.cmms.service.mapper.StockLocationMapper;
import jakarta.persistence.EntityManager;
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
 * Integration tests for the {@link StockLocationResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class StockLocationResourceIT {

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/stock-locations";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private StockLocationRepository stockLocationRepository;

    @Mock
    private StockLocationRepository stockLocationRepositoryMock;

    @Autowired
    private StockLocationMapper stockLocationMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restStockLocationMockMvc;

    private StockLocation stockLocation;

    private StockLocation insertedStockLocation;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static StockLocation createEntity(EntityManager em) {
        StockLocation stockLocation = new StockLocation().code(DEFAULT_CODE).description(DEFAULT_DESCRIPTION);
        // Add required entity
        Warehouse warehouse;
        if (TestUtil.findAll(em, Warehouse.class).isEmpty()) {
            warehouse = WarehouseResourceIT.createEntity();
            em.persist(warehouse);
            em.flush();
        } else {
            warehouse = TestUtil.findAll(em, Warehouse.class).getFirst();
        }
        stockLocation.setWarehouse(warehouse);
        return stockLocation;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static StockLocation createUpdatedEntity(EntityManager em) {
        StockLocation updatedStockLocation = new StockLocation().code(UPDATED_CODE).description(UPDATED_DESCRIPTION);
        // Add required entity
        Warehouse warehouse;
        if (TestUtil.findAll(em, Warehouse.class).isEmpty()) {
            warehouse = WarehouseResourceIT.createUpdatedEntity();
            em.persist(warehouse);
            em.flush();
        } else {
            warehouse = TestUtil.findAll(em, Warehouse.class).getFirst();
        }
        updatedStockLocation.setWarehouse(warehouse);
        return updatedStockLocation;
    }

    @BeforeEach
    void initTest() {
        stockLocation = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedStockLocation != null) {
            stockLocationRepository.delete(insertedStockLocation);
            insertedStockLocation = null;
        }
    }

    @Test
    @Transactional
    void createStockLocation() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the StockLocation
        StockLocationDTO stockLocationDTO = stockLocationMapper.toDto(stockLocation);
        var returnedStockLocationDTO = om.readValue(
            restStockLocationMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(stockLocationDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            StockLocationDTO.class
        );

        // Validate the StockLocation in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedStockLocation = stockLocationMapper.toEntity(returnedStockLocationDTO);
        assertStockLocationUpdatableFieldsEquals(returnedStockLocation, getPersistedStockLocation(returnedStockLocation));

        insertedStockLocation = returnedStockLocation;
    }

    @Test
    @Transactional
    void createStockLocationWithExistingId() throws Exception {
        // Create the StockLocation with an existing ID
        stockLocation.setId(1L);
        StockLocationDTO stockLocationDTO = stockLocationMapper.toDto(stockLocation);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restStockLocationMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(stockLocationDTO)))
            .andExpect(status().isBadRequest());

        // Validate the StockLocation in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        stockLocation.setCode(null);

        // Create the StockLocation, which fails.
        StockLocationDTO stockLocationDTO = stockLocationMapper.toDto(stockLocation);

        restStockLocationMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(stockLocationDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllStockLocations() throws Exception {
        // Initialize the database
        insertedStockLocation = stockLocationRepository.saveAndFlush(stockLocation);

        // Get all the stockLocationList
        restStockLocationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(stockLocation.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllStockLocationsWithEagerRelationshipsIsEnabled() throws Exception {
        when(stockLocationRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restStockLocationMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(stockLocationRepositoryMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllStockLocationsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(stockLocationRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restStockLocationMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(stockLocationRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getStockLocation() throws Exception {
        // Initialize the database
        insertedStockLocation = stockLocationRepository.saveAndFlush(stockLocation);

        // Get the stockLocation
        restStockLocationMockMvc
            .perform(get(ENTITY_API_URL_ID, stockLocation.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(stockLocation.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION));
    }

    @Test
    @Transactional
    void getNonExistingStockLocation() throws Exception {
        // Get the stockLocation
        restStockLocationMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingStockLocation() throws Exception {
        // Initialize the database
        insertedStockLocation = stockLocationRepository.saveAndFlush(stockLocation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the stockLocation
        StockLocation updatedStockLocation = stockLocationRepository.findById(stockLocation.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedStockLocation are not directly saved in db
        em.detach(updatedStockLocation);
        updatedStockLocation.code(UPDATED_CODE).description(UPDATED_DESCRIPTION);
        StockLocationDTO stockLocationDTO = stockLocationMapper.toDto(updatedStockLocation);

        restStockLocationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, stockLocationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(stockLocationDTO))
            )
            .andExpect(status().isOk());

        // Validate the StockLocation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedStockLocationToMatchAllProperties(updatedStockLocation);
    }

    @Test
    @Transactional
    void putNonExistingStockLocation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        stockLocation.setId(longCount.incrementAndGet());

        // Create the StockLocation
        StockLocationDTO stockLocationDTO = stockLocationMapper.toDto(stockLocation);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restStockLocationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, stockLocationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(stockLocationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the StockLocation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchStockLocation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        stockLocation.setId(longCount.incrementAndGet());

        // Create the StockLocation
        StockLocationDTO stockLocationDTO = stockLocationMapper.toDto(stockLocation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restStockLocationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(stockLocationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the StockLocation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamStockLocation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        stockLocation.setId(longCount.incrementAndGet());

        // Create the StockLocation
        StockLocationDTO stockLocationDTO = stockLocationMapper.toDto(stockLocation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restStockLocationMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(stockLocationDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the StockLocation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateStockLocationWithPatch() throws Exception {
        // Initialize the database
        insertedStockLocation = stockLocationRepository.saveAndFlush(stockLocation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the stockLocation using partial update
        StockLocation partialUpdatedStockLocation = new StockLocation();
        partialUpdatedStockLocation.setId(stockLocation.getId());

        partialUpdatedStockLocation.description(UPDATED_DESCRIPTION);

        restStockLocationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedStockLocation.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedStockLocation))
            )
            .andExpect(status().isOk());

        // Validate the StockLocation in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertStockLocationUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedStockLocation, stockLocation),
            getPersistedStockLocation(stockLocation)
        );
    }

    @Test
    @Transactional
    void fullUpdateStockLocationWithPatch() throws Exception {
        // Initialize the database
        insertedStockLocation = stockLocationRepository.saveAndFlush(stockLocation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the stockLocation using partial update
        StockLocation partialUpdatedStockLocation = new StockLocation();
        partialUpdatedStockLocation.setId(stockLocation.getId());

        partialUpdatedStockLocation.code(UPDATED_CODE).description(UPDATED_DESCRIPTION);

        restStockLocationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedStockLocation.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedStockLocation))
            )
            .andExpect(status().isOk());

        // Validate the StockLocation in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertStockLocationUpdatableFieldsEquals(partialUpdatedStockLocation, getPersistedStockLocation(partialUpdatedStockLocation));
    }

    @Test
    @Transactional
    void patchNonExistingStockLocation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        stockLocation.setId(longCount.incrementAndGet());

        // Create the StockLocation
        StockLocationDTO stockLocationDTO = stockLocationMapper.toDto(stockLocation);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restStockLocationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, stockLocationDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(stockLocationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the StockLocation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchStockLocation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        stockLocation.setId(longCount.incrementAndGet());

        // Create the StockLocation
        StockLocationDTO stockLocationDTO = stockLocationMapper.toDto(stockLocation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restStockLocationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(stockLocationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the StockLocation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamStockLocation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        stockLocation.setId(longCount.incrementAndGet());

        // Create the StockLocation
        StockLocationDTO stockLocationDTO = stockLocationMapper.toDto(stockLocation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restStockLocationMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(stockLocationDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the StockLocation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteStockLocation() throws Exception {
        // Initialize the database
        insertedStockLocation = stockLocationRepository.saveAndFlush(stockLocation);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the stockLocation
        restStockLocationMockMvc
            .perform(delete(ENTITY_API_URL_ID, stockLocation.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return stockLocationRepository.count();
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

    protected StockLocation getPersistedStockLocation(StockLocation stockLocation) {
        return stockLocationRepository.findById(stockLocation.getId()).orElseThrow();
    }

    protected void assertPersistedStockLocationToMatchAllProperties(StockLocation expectedStockLocation) {
        assertStockLocationAllPropertiesEquals(expectedStockLocation, getPersistedStockLocation(expectedStockLocation));
    }

    protected void assertPersistedStockLocationToMatchUpdatableProperties(StockLocation expectedStockLocation) {
        assertStockLocationAllUpdatablePropertiesEquals(expectedStockLocation, getPersistedStockLocation(expectedStockLocation));
    }
}
