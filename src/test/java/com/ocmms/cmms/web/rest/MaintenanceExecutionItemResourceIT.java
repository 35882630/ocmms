package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.MaintenanceExecutionItemAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.MaintenanceExecution;
import com.ocmms.cmms.domain.MaintenanceExecutionItem;
import com.ocmms.cmms.domain.enumeration.MaintenanceResultStatus;
import com.ocmms.cmms.repository.MaintenanceExecutionItemRepository;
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
 * Integration tests for the {@link MaintenanceExecutionItemResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class MaintenanceExecutionItemResourceIT {

    private static final Integer DEFAULT_SEQUENCE_NUMBER = 1;
    private static final Integer UPDATED_SEQUENCE_NUMBER = 2;

    private static final String DEFAULT_ITEM_NAME = "AAAAAAAAAA";
    private static final String UPDATED_ITEM_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_EXPECTED_CRITERIA = "AAAAAAAAAA";
    private static final String UPDATED_EXPECTED_CRITERIA = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_MEASURED_VALUE = new BigDecimal(1);
    private static final BigDecimal UPDATED_MEASURED_VALUE = new BigDecimal(2);

    private static final String DEFAULT_MEASURED_TEXT = "AAAAAAAAAA";
    private static final String UPDATED_MEASURED_TEXT = "BBBBBBBBBB";

    private static final String DEFAULT_ACTUAL_RESULT = "AAAAAAAAAA";
    private static final String UPDATED_ACTUAL_RESULT = "BBBBBBBBBB";

    private static final MaintenanceResultStatus DEFAULT_RESULT_STATUS = MaintenanceResultStatus.PASS;
    private static final MaintenanceResultStatus UPDATED_RESULT_STATUS = MaintenanceResultStatus.FAIL;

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

    private static final String ENTITY_API_URL = "/api/maintenance-execution-items";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MaintenanceExecutionItemRepository maintenanceExecutionItemRepository;

    @Mock
    private MaintenanceExecutionItemRepository maintenanceExecutionItemRepositoryMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMaintenanceExecutionItemMockMvc;

    private MaintenanceExecutionItem maintenanceExecutionItem;

    private MaintenanceExecutionItem insertedMaintenanceExecutionItem;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaintenanceExecutionItem createEntity(EntityManager em) {
        MaintenanceExecutionItem maintenanceExecutionItem = new MaintenanceExecutionItem()
            .sequenceNumber(DEFAULT_SEQUENCE_NUMBER)
            .itemName(DEFAULT_ITEM_NAME)
            .expectedCriteria(DEFAULT_EXPECTED_CRITERIA)
            .measuredValue(DEFAULT_MEASURED_VALUE)
            .measuredText(DEFAULT_MEASURED_TEXT)
            .actualResult(DEFAULT_ACTUAL_RESULT)
            .resultStatus(DEFAULT_RESULT_STATUS)
            .notes(DEFAULT_NOTES)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
        // Add required entity
        MaintenanceExecution maintenanceExecution;
        if (TestUtil.findAll(em, MaintenanceExecution.class).isEmpty()) {
            maintenanceExecution = MaintenanceExecutionResourceIT.createEntity(em);
            em.persist(maintenanceExecution);
            em.flush();
        } else {
            maintenanceExecution = TestUtil.findAll(em, MaintenanceExecution.class).getFirst();
        }
        maintenanceExecutionItem.setExecution(maintenanceExecution);
        return maintenanceExecutionItem;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaintenanceExecutionItem createUpdatedEntity(EntityManager em) {
        MaintenanceExecutionItem updatedMaintenanceExecutionItem = new MaintenanceExecutionItem()
            .sequenceNumber(UPDATED_SEQUENCE_NUMBER)
            .itemName(UPDATED_ITEM_NAME)
            .expectedCriteria(UPDATED_EXPECTED_CRITERIA)
            .measuredValue(UPDATED_MEASURED_VALUE)
            .measuredText(UPDATED_MEASURED_TEXT)
            .actualResult(UPDATED_ACTUAL_RESULT)
            .resultStatus(UPDATED_RESULT_STATUS)
            .notes(UPDATED_NOTES)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        // Add required entity
        MaintenanceExecution maintenanceExecution;
        if (TestUtil.findAll(em, MaintenanceExecution.class).isEmpty()) {
            maintenanceExecution = MaintenanceExecutionResourceIT.createUpdatedEntity(em);
            em.persist(maintenanceExecution);
            em.flush();
        } else {
            maintenanceExecution = TestUtil.findAll(em, MaintenanceExecution.class).getFirst();
        }
        updatedMaintenanceExecutionItem.setExecution(maintenanceExecution);
        return updatedMaintenanceExecutionItem;
    }

    @BeforeEach
    void initTest() {
        maintenanceExecutionItem = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedMaintenanceExecutionItem != null) {
            maintenanceExecutionItemRepository.delete(insertedMaintenanceExecutionItem);
            insertedMaintenanceExecutionItem = null;
        }
    }

    @Test
    @Transactional
    void createMaintenanceExecutionItem() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MaintenanceExecutionItem
        var returnedMaintenanceExecutionItem = om.readValue(
            restMaintenanceExecutionItemMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceExecutionItem))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MaintenanceExecutionItem.class
        );

        // Validate the MaintenanceExecutionItem in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertMaintenanceExecutionItemUpdatableFieldsEquals(
            returnedMaintenanceExecutionItem,
            getPersistedMaintenanceExecutionItem(returnedMaintenanceExecutionItem)
        );

        insertedMaintenanceExecutionItem = returnedMaintenanceExecutionItem;
    }

    @Test
    @Transactional
    void createMaintenanceExecutionItemWithExistingId() throws Exception {
        // Create the MaintenanceExecutionItem with an existing ID
        maintenanceExecutionItem.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMaintenanceExecutionItemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceExecutionItem)))
            .andExpect(status().isBadRequest());

        // Validate the MaintenanceExecutionItem in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkSequenceNumberIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        maintenanceExecutionItem.setSequenceNumber(null);

        // Create the MaintenanceExecutionItem, which fails.

        restMaintenanceExecutionItemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceExecutionItem)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkItemNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        maintenanceExecutionItem.setItemName(null);

        // Create the MaintenanceExecutionItem, which fails.

        restMaintenanceExecutionItemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceExecutionItem)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkResultStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        maintenanceExecutionItem.setResultStatus(null);

        // Create the MaintenanceExecutionItem, which fails.

        restMaintenanceExecutionItemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceExecutionItem)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllMaintenanceExecutionItems() throws Exception {
        // Initialize the database
        insertedMaintenanceExecutionItem = maintenanceExecutionItemRepository.saveAndFlush(maintenanceExecutionItem);

        // Get all the maintenanceExecutionItemList
        restMaintenanceExecutionItemMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(maintenanceExecutionItem.getId().intValue())))
            .andExpect(jsonPath("$.[*].sequenceNumber").value(hasItem(DEFAULT_SEQUENCE_NUMBER)))
            .andExpect(jsonPath("$.[*].itemName").value(hasItem(DEFAULT_ITEM_NAME)))
            .andExpect(jsonPath("$.[*].expectedCriteria").value(hasItem(DEFAULT_EXPECTED_CRITERIA)))
            .andExpect(jsonPath("$.[*].measuredValue").value(hasItem(sameNumber(DEFAULT_MEASURED_VALUE))))
            .andExpect(jsonPath("$.[*].measuredText").value(hasItem(DEFAULT_MEASURED_TEXT)))
            .andExpect(jsonPath("$.[*].actualResult").value(hasItem(DEFAULT_ACTUAL_RESULT)))
            .andExpect(jsonPath("$.[*].resultStatus").value(hasItem(DEFAULT_RESULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMaintenanceExecutionItemsWithEagerRelationshipsIsEnabled() throws Exception {
        when(maintenanceExecutionItemRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restMaintenanceExecutionItemMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(maintenanceExecutionItemRepositoryMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMaintenanceExecutionItemsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(maintenanceExecutionItemRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restMaintenanceExecutionItemMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(maintenanceExecutionItemRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getMaintenanceExecutionItem() throws Exception {
        // Initialize the database
        insertedMaintenanceExecutionItem = maintenanceExecutionItemRepository.saveAndFlush(maintenanceExecutionItem);

        // Get the maintenanceExecutionItem
        restMaintenanceExecutionItemMockMvc
            .perform(get(ENTITY_API_URL_ID, maintenanceExecutionItem.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(maintenanceExecutionItem.getId().intValue()))
            .andExpect(jsonPath("$.sequenceNumber").value(DEFAULT_SEQUENCE_NUMBER))
            .andExpect(jsonPath("$.itemName").value(DEFAULT_ITEM_NAME))
            .andExpect(jsonPath("$.expectedCriteria").value(DEFAULT_EXPECTED_CRITERIA))
            .andExpect(jsonPath("$.measuredValue").value(sameNumber(DEFAULT_MEASURED_VALUE)))
            .andExpect(jsonPath("$.measuredText").value(DEFAULT_MEASURED_TEXT))
            .andExpect(jsonPath("$.actualResult").value(DEFAULT_ACTUAL_RESULT))
            .andExpect(jsonPath("$.resultStatus").value(DEFAULT_RESULT_STATUS.toString()))
            .andExpect(jsonPath("$.notes").value(DEFAULT_NOTES))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getNonExistingMaintenanceExecutionItem() throws Exception {
        // Get the maintenanceExecutionItem
        restMaintenanceExecutionItemMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMaintenanceExecutionItem() throws Exception {
        // Initialize the database
        insertedMaintenanceExecutionItem = maintenanceExecutionItemRepository.saveAndFlush(maintenanceExecutionItem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the maintenanceExecutionItem
        MaintenanceExecutionItem updatedMaintenanceExecutionItem = maintenanceExecutionItemRepository
            .findById(maintenanceExecutionItem.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedMaintenanceExecutionItem are not directly saved in db
        em.detach(updatedMaintenanceExecutionItem);
        updatedMaintenanceExecutionItem
            .sequenceNumber(UPDATED_SEQUENCE_NUMBER)
            .itemName(UPDATED_ITEM_NAME)
            .expectedCriteria(UPDATED_EXPECTED_CRITERIA)
            .measuredValue(UPDATED_MEASURED_VALUE)
            .measuredText(UPDATED_MEASURED_TEXT)
            .actualResult(UPDATED_ACTUAL_RESULT)
            .resultStatus(UPDATED_RESULT_STATUS)
            .notes(UPDATED_NOTES)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restMaintenanceExecutionItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedMaintenanceExecutionItem.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedMaintenanceExecutionItem))
            )
            .andExpect(status().isOk());

        // Validate the MaintenanceExecutionItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMaintenanceExecutionItemToMatchAllProperties(updatedMaintenanceExecutionItem);
    }

    @Test
    @Transactional
    void putNonExistingMaintenanceExecutionItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceExecutionItem.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaintenanceExecutionItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, maintenanceExecutionItem.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(maintenanceExecutionItem))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaintenanceExecutionItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMaintenanceExecutionItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceExecutionItem.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaintenanceExecutionItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(maintenanceExecutionItem))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaintenanceExecutionItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMaintenanceExecutionItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceExecutionItem.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaintenanceExecutionItemMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceExecutionItem)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaintenanceExecutionItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMaintenanceExecutionItemWithPatch() throws Exception {
        // Initialize the database
        insertedMaintenanceExecutionItem = maintenanceExecutionItemRepository.saveAndFlush(maintenanceExecutionItem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the maintenanceExecutionItem using partial update
        MaintenanceExecutionItem partialUpdatedMaintenanceExecutionItem = new MaintenanceExecutionItem();
        partialUpdatedMaintenanceExecutionItem.setId(maintenanceExecutionItem.getId());

        partialUpdatedMaintenanceExecutionItem
            .sequenceNumber(UPDATED_SEQUENCE_NUMBER)
            .expectedCriteria(UPDATED_EXPECTED_CRITERIA)
            .measuredText(UPDATED_MEASURED_TEXT)
            .notes(UPDATED_NOTES)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restMaintenanceExecutionItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaintenanceExecutionItem.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaintenanceExecutionItem))
            )
            .andExpect(status().isOk());

        // Validate the MaintenanceExecutionItem in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaintenanceExecutionItemUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMaintenanceExecutionItem, maintenanceExecutionItem),
            getPersistedMaintenanceExecutionItem(maintenanceExecutionItem)
        );
    }

    @Test
    @Transactional
    void fullUpdateMaintenanceExecutionItemWithPatch() throws Exception {
        // Initialize the database
        insertedMaintenanceExecutionItem = maintenanceExecutionItemRepository.saveAndFlush(maintenanceExecutionItem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the maintenanceExecutionItem using partial update
        MaintenanceExecutionItem partialUpdatedMaintenanceExecutionItem = new MaintenanceExecutionItem();
        partialUpdatedMaintenanceExecutionItem.setId(maintenanceExecutionItem.getId());

        partialUpdatedMaintenanceExecutionItem
            .sequenceNumber(UPDATED_SEQUENCE_NUMBER)
            .itemName(UPDATED_ITEM_NAME)
            .expectedCriteria(UPDATED_EXPECTED_CRITERIA)
            .measuredValue(UPDATED_MEASURED_VALUE)
            .measuredText(UPDATED_MEASURED_TEXT)
            .actualResult(UPDATED_ACTUAL_RESULT)
            .resultStatus(UPDATED_RESULT_STATUS)
            .notes(UPDATED_NOTES)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restMaintenanceExecutionItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaintenanceExecutionItem.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaintenanceExecutionItem))
            )
            .andExpect(status().isOk());

        // Validate the MaintenanceExecutionItem in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaintenanceExecutionItemUpdatableFieldsEquals(
            partialUpdatedMaintenanceExecutionItem,
            getPersistedMaintenanceExecutionItem(partialUpdatedMaintenanceExecutionItem)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMaintenanceExecutionItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceExecutionItem.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaintenanceExecutionItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, maintenanceExecutionItem.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(maintenanceExecutionItem))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaintenanceExecutionItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMaintenanceExecutionItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceExecutionItem.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaintenanceExecutionItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(maintenanceExecutionItem))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaintenanceExecutionItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMaintenanceExecutionItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceExecutionItem.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaintenanceExecutionItemMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(maintenanceExecutionItem))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaintenanceExecutionItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMaintenanceExecutionItem() throws Exception {
        // Initialize the database
        insertedMaintenanceExecutionItem = maintenanceExecutionItemRepository.saveAndFlush(maintenanceExecutionItem);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the maintenanceExecutionItem
        restMaintenanceExecutionItemMockMvc
            .perform(delete(ENTITY_API_URL_ID, maintenanceExecutionItem.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return maintenanceExecutionItemRepository.count();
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

    protected MaintenanceExecutionItem getPersistedMaintenanceExecutionItem(MaintenanceExecutionItem maintenanceExecutionItem) {
        return maintenanceExecutionItemRepository.findById(maintenanceExecutionItem.getId()).orElseThrow();
    }

    protected void assertPersistedMaintenanceExecutionItemToMatchAllProperties(MaintenanceExecutionItem expectedMaintenanceExecutionItem) {
        assertMaintenanceExecutionItemAllPropertiesEquals(
            expectedMaintenanceExecutionItem,
            getPersistedMaintenanceExecutionItem(expectedMaintenanceExecutionItem)
        );
    }

    protected void assertPersistedMaintenanceExecutionItemToMatchUpdatableProperties(
        MaintenanceExecutionItem expectedMaintenanceExecutionItem
    ) {
        assertMaintenanceExecutionItemAllUpdatablePropertiesEquals(
            expectedMaintenanceExecutionItem,
            getPersistedMaintenanceExecutionItem(expectedMaintenanceExecutionItem)
        );
    }
}
