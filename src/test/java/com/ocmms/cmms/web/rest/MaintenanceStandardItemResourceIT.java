package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.MaintenanceStandardItemAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.MaintenanceStandard;
import com.ocmms.cmms.domain.MaintenanceStandardItem;
import com.ocmms.cmms.repository.MaintenanceStandardItemRepository;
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
 * Integration tests for the {@link MaintenanceStandardItemResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class MaintenanceStandardItemResourceIT {

    private static final String DEFAULT_ITEM_CODE = "AAAAAAAAAA";
    private static final String UPDATED_ITEM_CODE = "BBBBBBBBBB";

    private static final Integer DEFAULT_SEQUENCE_NUMBER = 1;
    private static final Integer UPDATED_SEQUENCE_NUMBER = 2;

    private static final String DEFAULT_ACTION = "AAAAAAAAAA";
    private static final String UPDATED_ACTION = "BBBBBBBBBB";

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

    private static final String ENTITY_API_URL = "/api/maintenance-standard-items";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MaintenanceStandardItemRepository maintenanceStandardItemRepository;

    @Mock
    private MaintenanceStandardItemRepository maintenanceStandardItemRepositoryMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMaintenanceStandardItemMockMvc;

    private MaintenanceStandardItem maintenanceStandardItem;

    private MaintenanceStandardItem insertedMaintenanceStandardItem;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaintenanceStandardItem createEntity(EntityManager em) {
        MaintenanceStandardItem maintenanceStandardItem = new MaintenanceStandardItem()
            .itemCode(DEFAULT_ITEM_CODE)
            .sequenceNumber(DEFAULT_SEQUENCE_NUMBER)
            .action(DEFAULT_ACTION)
            .acceptanceCriteria(DEFAULT_ACCEPTANCE_CRITERIA)
            .mandatory(DEFAULT_MANDATORY)
            .estimatedDurationHours(DEFAULT_ESTIMATED_DURATION_HOURS)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
        // Add required entity
        MaintenanceStandard maintenanceStandard;
        if (TestUtil.findAll(em, MaintenanceStandard.class).isEmpty()) {
            maintenanceStandard = MaintenanceStandardResourceIT.createEntity();
            em.persist(maintenanceStandard);
            em.flush();
        } else {
            maintenanceStandard = TestUtil.findAll(em, MaintenanceStandard.class).getFirst();
        }
        maintenanceStandardItem.setStandard(maintenanceStandard);
        return maintenanceStandardItem;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaintenanceStandardItem createUpdatedEntity(EntityManager em) {
        MaintenanceStandardItem updatedMaintenanceStandardItem = new MaintenanceStandardItem()
            .itemCode(UPDATED_ITEM_CODE)
            .sequenceNumber(UPDATED_SEQUENCE_NUMBER)
            .action(UPDATED_ACTION)
            .acceptanceCriteria(UPDATED_ACCEPTANCE_CRITERIA)
            .mandatory(UPDATED_MANDATORY)
            .estimatedDurationHours(UPDATED_ESTIMATED_DURATION_HOURS)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        // Add required entity
        MaintenanceStandard maintenanceStandard;
        if (TestUtil.findAll(em, MaintenanceStandard.class).isEmpty()) {
            maintenanceStandard = MaintenanceStandardResourceIT.createUpdatedEntity();
            em.persist(maintenanceStandard);
            em.flush();
        } else {
            maintenanceStandard = TestUtil.findAll(em, MaintenanceStandard.class).getFirst();
        }
        updatedMaintenanceStandardItem.setStandard(maintenanceStandard);
        return updatedMaintenanceStandardItem;
    }

    @BeforeEach
    void initTest() {
        maintenanceStandardItem = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedMaintenanceStandardItem != null) {
            maintenanceStandardItemRepository.delete(insertedMaintenanceStandardItem);
            insertedMaintenanceStandardItem = null;
        }
    }

    @Test
    @Transactional
    void createMaintenanceStandardItem() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MaintenanceStandardItem
        var returnedMaintenanceStandardItem = om.readValue(
            restMaintenanceStandardItemMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceStandardItem))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MaintenanceStandardItem.class
        );

        // Validate the MaintenanceStandardItem in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertMaintenanceStandardItemUpdatableFieldsEquals(
            returnedMaintenanceStandardItem,
            getPersistedMaintenanceStandardItem(returnedMaintenanceStandardItem)
        );

        insertedMaintenanceStandardItem = returnedMaintenanceStandardItem;
    }

    @Test
    @Transactional
    void createMaintenanceStandardItemWithExistingId() throws Exception {
        // Create the MaintenanceStandardItem with an existing ID
        maintenanceStandardItem.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMaintenanceStandardItemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceStandardItem)))
            .andExpect(status().isBadRequest());

        // Validate the MaintenanceStandardItem in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkItemCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        maintenanceStandardItem.setItemCode(null);

        // Create the MaintenanceStandardItem, which fails.

        restMaintenanceStandardItemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceStandardItem)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkSequenceNumberIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        maintenanceStandardItem.setSequenceNumber(null);

        // Create the MaintenanceStandardItem, which fails.

        restMaintenanceStandardItemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceStandardItem)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkActionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        maintenanceStandardItem.setAction(null);

        // Create the MaintenanceStandardItem, which fails.

        restMaintenanceStandardItemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceStandardItem)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkMandatoryIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        maintenanceStandardItem.setMandatory(null);

        // Create the MaintenanceStandardItem, which fails.

        restMaintenanceStandardItemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceStandardItem)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllMaintenanceStandardItems() throws Exception {
        // Initialize the database
        insertedMaintenanceStandardItem = maintenanceStandardItemRepository.saveAndFlush(maintenanceStandardItem);

        // Get all the maintenanceStandardItemList
        restMaintenanceStandardItemMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(maintenanceStandardItem.getId().intValue())))
            .andExpect(jsonPath("$.[*].itemCode").value(hasItem(DEFAULT_ITEM_CODE)))
            .andExpect(jsonPath("$.[*].sequenceNumber").value(hasItem(DEFAULT_SEQUENCE_NUMBER)))
            .andExpect(jsonPath("$.[*].action").value(hasItem(DEFAULT_ACTION)))
            .andExpect(jsonPath("$.[*].acceptanceCriteria").value(hasItem(DEFAULT_ACCEPTANCE_CRITERIA)))
            .andExpect(jsonPath("$.[*].mandatory").value(hasItem(DEFAULT_MANDATORY)))
            .andExpect(jsonPath("$.[*].estimatedDurationHours").value(hasItem(sameNumber(DEFAULT_ESTIMATED_DURATION_HOURS))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMaintenanceStandardItemsWithEagerRelationshipsIsEnabled() throws Exception {
        when(maintenanceStandardItemRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restMaintenanceStandardItemMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(maintenanceStandardItemRepositoryMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMaintenanceStandardItemsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(maintenanceStandardItemRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restMaintenanceStandardItemMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(maintenanceStandardItemRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getMaintenanceStandardItem() throws Exception {
        // Initialize the database
        insertedMaintenanceStandardItem = maintenanceStandardItemRepository.saveAndFlush(maintenanceStandardItem);

        // Get the maintenanceStandardItem
        restMaintenanceStandardItemMockMvc
            .perform(get(ENTITY_API_URL_ID, maintenanceStandardItem.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(maintenanceStandardItem.getId().intValue()))
            .andExpect(jsonPath("$.itemCode").value(DEFAULT_ITEM_CODE))
            .andExpect(jsonPath("$.sequenceNumber").value(DEFAULT_SEQUENCE_NUMBER))
            .andExpect(jsonPath("$.action").value(DEFAULT_ACTION))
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
    void getNonExistingMaintenanceStandardItem() throws Exception {
        // Get the maintenanceStandardItem
        restMaintenanceStandardItemMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMaintenanceStandardItem() throws Exception {
        // Initialize the database
        insertedMaintenanceStandardItem = maintenanceStandardItemRepository.saveAndFlush(maintenanceStandardItem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the maintenanceStandardItem
        MaintenanceStandardItem updatedMaintenanceStandardItem = maintenanceStandardItemRepository
            .findById(maintenanceStandardItem.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedMaintenanceStandardItem are not directly saved in db
        em.detach(updatedMaintenanceStandardItem);
        updatedMaintenanceStandardItem
            .itemCode(UPDATED_ITEM_CODE)
            .sequenceNumber(UPDATED_SEQUENCE_NUMBER)
            .action(UPDATED_ACTION)
            .acceptanceCriteria(UPDATED_ACCEPTANCE_CRITERIA)
            .mandatory(UPDATED_MANDATORY)
            .estimatedDurationHours(UPDATED_ESTIMATED_DURATION_HOURS)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restMaintenanceStandardItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedMaintenanceStandardItem.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedMaintenanceStandardItem))
            )
            .andExpect(status().isOk());

        // Validate the MaintenanceStandardItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMaintenanceStandardItemToMatchAllProperties(updatedMaintenanceStandardItem);
    }

    @Test
    @Transactional
    void putNonExistingMaintenanceStandardItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceStandardItem.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaintenanceStandardItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, maintenanceStandardItem.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(maintenanceStandardItem))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaintenanceStandardItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMaintenanceStandardItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceStandardItem.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaintenanceStandardItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(maintenanceStandardItem))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaintenanceStandardItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMaintenanceStandardItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceStandardItem.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaintenanceStandardItemMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceStandardItem)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaintenanceStandardItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMaintenanceStandardItemWithPatch() throws Exception {
        // Initialize the database
        insertedMaintenanceStandardItem = maintenanceStandardItemRepository.saveAndFlush(maintenanceStandardItem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the maintenanceStandardItem using partial update
        MaintenanceStandardItem partialUpdatedMaintenanceStandardItem = new MaintenanceStandardItem();
        partialUpdatedMaintenanceStandardItem.setId(maintenanceStandardItem.getId());

        partialUpdatedMaintenanceStandardItem
            .itemCode(UPDATED_ITEM_CODE)
            .mandatory(UPDATED_MANDATORY)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restMaintenanceStandardItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaintenanceStandardItem.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaintenanceStandardItem))
            )
            .andExpect(status().isOk());

        // Validate the MaintenanceStandardItem in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaintenanceStandardItemUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMaintenanceStandardItem, maintenanceStandardItem),
            getPersistedMaintenanceStandardItem(maintenanceStandardItem)
        );
    }

    @Test
    @Transactional
    void fullUpdateMaintenanceStandardItemWithPatch() throws Exception {
        // Initialize the database
        insertedMaintenanceStandardItem = maintenanceStandardItemRepository.saveAndFlush(maintenanceStandardItem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the maintenanceStandardItem using partial update
        MaintenanceStandardItem partialUpdatedMaintenanceStandardItem = new MaintenanceStandardItem();
        partialUpdatedMaintenanceStandardItem.setId(maintenanceStandardItem.getId());

        partialUpdatedMaintenanceStandardItem
            .itemCode(UPDATED_ITEM_CODE)
            .sequenceNumber(UPDATED_SEQUENCE_NUMBER)
            .action(UPDATED_ACTION)
            .acceptanceCriteria(UPDATED_ACCEPTANCE_CRITERIA)
            .mandatory(UPDATED_MANDATORY)
            .estimatedDurationHours(UPDATED_ESTIMATED_DURATION_HOURS)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restMaintenanceStandardItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaintenanceStandardItem.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaintenanceStandardItem))
            )
            .andExpect(status().isOk());

        // Validate the MaintenanceStandardItem in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaintenanceStandardItemUpdatableFieldsEquals(
            partialUpdatedMaintenanceStandardItem,
            getPersistedMaintenanceStandardItem(partialUpdatedMaintenanceStandardItem)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMaintenanceStandardItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceStandardItem.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaintenanceStandardItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, maintenanceStandardItem.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(maintenanceStandardItem))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaintenanceStandardItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMaintenanceStandardItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceStandardItem.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaintenanceStandardItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(maintenanceStandardItem))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaintenanceStandardItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMaintenanceStandardItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceStandardItem.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaintenanceStandardItemMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(maintenanceStandardItem))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaintenanceStandardItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMaintenanceStandardItem() throws Exception {
        // Initialize the database
        insertedMaintenanceStandardItem = maintenanceStandardItemRepository.saveAndFlush(maintenanceStandardItem);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the maintenanceStandardItem
        restMaintenanceStandardItemMockMvc
            .perform(delete(ENTITY_API_URL_ID, maintenanceStandardItem.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return maintenanceStandardItemRepository.count();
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

    protected MaintenanceStandardItem getPersistedMaintenanceStandardItem(MaintenanceStandardItem maintenanceStandardItem) {
        return maintenanceStandardItemRepository.findById(maintenanceStandardItem.getId()).orElseThrow();
    }

    protected void assertPersistedMaintenanceStandardItemToMatchAllProperties(MaintenanceStandardItem expectedMaintenanceStandardItem) {
        assertMaintenanceStandardItemAllPropertiesEquals(
            expectedMaintenanceStandardItem,
            getPersistedMaintenanceStandardItem(expectedMaintenanceStandardItem)
        );
    }

    protected void assertPersistedMaintenanceStandardItemToMatchUpdatableProperties(
        MaintenanceStandardItem expectedMaintenanceStandardItem
    ) {
        assertMaintenanceStandardItemAllUpdatablePropertiesEquals(
            expectedMaintenanceStandardItem,
            getPersistedMaintenanceStandardItem(expectedMaintenanceStandardItem)
        );
    }
}
