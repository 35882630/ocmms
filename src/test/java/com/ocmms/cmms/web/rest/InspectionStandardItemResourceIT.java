package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.InspectionStandardItemAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.InspectionStandard;
import com.ocmms.cmms.domain.InspectionStandardItem;
import com.ocmms.cmms.domain.enumeration.InspectionMethod;
import com.ocmms.cmms.repository.InspectionStandardItemRepository;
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
 * Integration tests for the {@link InspectionStandardItemResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class InspectionStandardItemResourceIT {

    private static final String DEFAULT_ITEM_CODE = "AAAAAAAAAA";
    private static final String UPDATED_ITEM_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_ITEM_NAME = "AAAAAAAAAA";
    private static final String UPDATED_ITEM_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_INSPECTION_POINT = "AAAAAAAAAA";
    private static final String UPDATED_INSPECTION_POINT = "BBBBBBBBBB";

    private static final InspectionMethod DEFAULT_INSPECTION_METHOD = InspectionMethod.VISUAL;
    private static final InspectionMethod UPDATED_INSPECTION_METHOD = InspectionMethod.MEASUREMENT;

    private static final String DEFAULT_ACCEPTANCE_CRITERIA = "AAAAAAAAAA";
    private static final String UPDATED_ACCEPTANCE_CRITERIA = "BBBBBBBBBB";

    private static final String DEFAULT_UNIT = "AAAAAAAAAA";
    private static final String UPDATED_UNIT = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_LOWER_LIMIT = new BigDecimal(1);
    private static final BigDecimal UPDATED_LOWER_LIMIT = new BigDecimal(2);

    private static final BigDecimal DEFAULT_UPPER_LIMIT = new BigDecimal(1);
    private static final BigDecimal UPDATED_UPPER_LIMIT = new BigDecimal(2);

    private static final Integer DEFAULT_SEQUENCE_NUMBER = 1;
    private static final Integer UPDATED_SEQUENCE_NUMBER = 2;

    private static final Boolean DEFAULT_MANDATORY = false;
    private static final Boolean UPDATED_MANDATORY = true;

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/inspection-standard-items";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private InspectionStandardItemRepository inspectionStandardItemRepository;

    @Mock
    private InspectionStandardItemRepository inspectionStandardItemRepositoryMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restInspectionStandardItemMockMvc;

    private InspectionStandardItem inspectionStandardItem;

    private InspectionStandardItem insertedInspectionStandardItem;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static InspectionStandardItem createEntity(EntityManager em) {
        InspectionStandardItem inspectionStandardItem = new InspectionStandardItem()
            .itemCode(DEFAULT_ITEM_CODE)
            .itemName(DEFAULT_ITEM_NAME)
            .inspectionPoint(DEFAULT_INSPECTION_POINT)
            .inspectionMethod(DEFAULT_INSPECTION_METHOD)
            .acceptanceCriteria(DEFAULT_ACCEPTANCE_CRITERIA)
            .unit(DEFAULT_UNIT)
            .lowerLimit(DEFAULT_LOWER_LIMIT)
            .upperLimit(DEFAULT_UPPER_LIMIT)
            .sequenceNumber(DEFAULT_SEQUENCE_NUMBER)
            .mandatory(DEFAULT_MANDATORY)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
        // Add required entity
        InspectionStandard inspectionStandard;
        if (TestUtil.findAll(em, InspectionStandard.class).isEmpty()) {
            inspectionStandard = InspectionStandardResourceIT.createEntity();
            em.persist(inspectionStandard);
            em.flush();
        } else {
            inspectionStandard = TestUtil.findAll(em, InspectionStandard.class).getFirst();
        }
        inspectionStandardItem.setStandard(inspectionStandard);
        return inspectionStandardItem;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static InspectionStandardItem createUpdatedEntity(EntityManager em) {
        InspectionStandardItem updatedInspectionStandardItem = new InspectionStandardItem()
            .itemCode(UPDATED_ITEM_CODE)
            .itemName(UPDATED_ITEM_NAME)
            .inspectionPoint(UPDATED_INSPECTION_POINT)
            .inspectionMethod(UPDATED_INSPECTION_METHOD)
            .acceptanceCriteria(UPDATED_ACCEPTANCE_CRITERIA)
            .unit(UPDATED_UNIT)
            .lowerLimit(UPDATED_LOWER_LIMIT)
            .upperLimit(UPDATED_UPPER_LIMIT)
            .sequenceNumber(UPDATED_SEQUENCE_NUMBER)
            .mandatory(UPDATED_MANDATORY)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        // Add required entity
        InspectionStandard inspectionStandard;
        if (TestUtil.findAll(em, InspectionStandard.class).isEmpty()) {
            inspectionStandard = InspectionStandardResourceIT.createUpdatedEntity();
            em.persist(inspectionStandard);
            em.flush();
        } else {
            inspectionStandard = TestUtil.findAll(em, InspectionStandard.class).getFirst();
        }
        updatedInspectionStandardItem.setStandard(inspectionStandard);
        return updatedInspectionStandardItem;
    }

    @BeforeEach
    void initTest() {
        inspectionStandardItem = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedInspectionStandardItem != null) {
            inspectionStandardItemRepository.delete(insertedInspectionStandardItem);
            insertedInspectionStandardItem = null;
        }
    }

    @Test
    @Transactional
    void createInspectionStandardItem() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the InspectionStandardItem
        var returnedInspectionStandardItem = om.readValue(
            restInspectionStandardItemMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(inspectionStandardItem)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            InspectionStandardItem.class
        );

        // Validate the InspectionStandardItem in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertInspectionStandardItemUpdatableFieldsEquals(
            returnedInspectionStandardItem,
            getPersistedInspectionStandardItem(returnedInspectionStandardItem)
        );

        insertedInspectionStandardItem = returnedInspectionStandardItem;
    }

    @Test
    @Transactional
    void createInspectionStandardItemWithExistingId() throws Exception {
        // Create the InspectionStandardItem with an existing ID
        inspectionStandardItem.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restInspectionStandardItemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(inspectionStandardItem)))
            .andExpect(status().isBadRequest());

        // Validate the InspectionStandardItem in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkItemCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        inspectionStandardItem.setItemCode(null);

        // Create the InspectionStandardItem, which fails.

        restInspectionStandardItemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(inspectionStandardItem)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkItemNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        inspectionStandardItem.setItemName(null);

        // Create the InspectionStandardItem, which fails.

        restInspectionStandardItemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(inspectionStandardItem)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkInspectionMethodIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        inspectionStandardItem.setInspectionMethod(null);

        // Create the InspectionStandardItem, which fails.

        restInspectionStandardItemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(inspectionStandardItem)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkSequenceNumberIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        inspectionStandardItem.setSequenceNumber(null);

        // Create the InspectionStandardItem, which fails.

        restInspectionStandardItemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(inspectionStandardItem)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkMandatoryIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        inspectionStandardItem.setMandatory(null);

        // Create the InspectionStandardItem, which fails.

        restInspectionStandardItemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(inspectionStandardItem)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllInspectionStandardItems() throws Exception {
        // Initialize the database
        insertedInspectionStandardItem = inspectionStandardItemRepository.saveAndFlush(inspectionStandardItem);

        // Get all the inspectionStandardItemList
        restInspectionStandardItemMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(inspectionStandardItem.getId().intValue())))
            .andExpect(jsonPath("$.[*].itemCode").value(hasItem(DEFAULT_ITEM_CODE)))
            .andExpect(jsonPath("$.[*].itemName").value(hasItem(DEFAULT_ITEM_NAME)))
            .andExpect(jsonPath("$.[*].inspectionPoint").value(hasItem(DEFAULT_INSPECTION_POINT)))
            .andExpect(jsonPath("$.[*].inspectionMethod").value(hasItem(DEFAULT_INSPECTION_METHOD.toString())))
            .andExpect(jsonPath("$.[*].acceptanceCriteria").value(hasItem(DEFAULT_ACCEPTANCE_CRITERIA)))
            .andExpect(jsonPath("$.[*].unit").value(hasItem(DEFAULT_UNIT)))
            .andExpect(jsonPath("$.[*].lowerLimit").value(hasItem(sameNumber(DEFAULT_LOWER_LIMIT))))
            .andExpect(jsonPath("$.[*].upperLimit").value(hasItem(sameNumber(DEFAULT_UPPER_LIMIT))))
            .andExpect(jsonPath("$.[*].sequenceNumber").value(hasItem(DEFAULT_SEQUENCE_NUMBER)))
            .andExpect(jsonPath("$.[*].mandatory").value(hasItem(DEFAULT_MANDATORY)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllInspectionStandardItemsWithEagerRelationshipsIsEnabled() throws Exception {
        when(inspectionStandardItemRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restInspectionStandardItemMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(inspectionStandardItemRepositoryMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllInspectionStandardItemsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(inspectionStandardItemRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restInspectionStandardItemMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(inspectionStandardItemRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getInspectionStandardItem() throws Exception {
        // Initialize the database
        insertedInspectionStandardItem = inspectionStandardItemRepository.saveAndFlush(inspectionStandardItem);

        // Get the inspectionStandardItem
        restInspectionStandardItemMockMvc
            .perform(get(ENTITY_API_URL_ID, inspectionStandardItem.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(inspectionStandardItem.getId().intValue()))
            .andExpect(jsonPath("$.itemCode").value(DEFAULT_ITEM_CODE))
            .andExpect(jsonPath("$.itemName").value(DEFAULT_ITEM_NAME))
            .andExpect(jsonPath("$.inspectionPoint").value(DEFAULT_INSPECTION_POINT))
            .andExpect(jsonPath("$.inspectionMethod").value(DEFAULT_INSPECTION_METHOD.toString()))
            .andExpect(jsonPath("$.acceptanceCriteria").value(DEFAULT_ACCEPTANCE_CRITERIA))
            .andExpect(jsonPath("$.unit").value(DEFAULT_UNIT))
            .andExpect(jsonPath("$.lowerLimit").value(sameNumber(DEFAULT_LOWER_LIMIT)))
            .andExpect(jsonPath("$.upperLimit").value(sameNumber(DEFAULT_UPPER_LIMIT)))
            .andExpect(jsonPath("$.sequenceNumber").value(DEFAULT_SEQUENCE_NUMBER))
            .andExpect(jsonPath("$.mandatory").value(DEFAULT_MANDATORY))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getNonExistingInspectionStandardItem() throws Exception {
        // Get the inspectionStandardItem
        restInspectionStandardItemMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingInspectionStandardItem() throws Exception {
        // Initialize the database
        insertedInspectionStandardItem = inspectionStandardItemRepository.saveAndFlush(inspectionStandardItem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the inspectionStandardItem
        InspectionStandardItem updatedInspectionStandardItem = inspectionStandardItemRepository
            .findById(inspectionStandardItem.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedInspectionStandardItem are not directly saved in db
        em.detach(updatedInspectionStandardItem);
        updatedInspectionStandardItem
            .itemCode(UPDATED_ITEM_CODE)
            .itemName(UPDATED_ITEM_NAME)
            .inspectionPoint(UPDATED_INSPECTION_POINT)
            .inspectionMethod(UPDATED_INSPECTION_METHOD)
            .acceptanceCriteria(UPDATED_ACCEPTANCE_CRITERIA)
            .unit(UPDATED_UNIT)
            .lowerLimit(UPDATED_LOWER_LIMIT)
            .upperLimit(UPDATED_UPPER_LIMIT)
            .sequenceNumber(UPDATED_SEQUENCE_NUMBER)
            .mandatory(UPDATED_MANDATORY)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restInspectionStandardItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedInspectionStandardItem.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedInspectionStandardItem))
            )
            .andExpect(status().isOk());

        // Validate the InspectionStandardItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedInspectionStandardItemToMatchAllProperties(updatedInspectionStandardItem);
    }

    @Test
    @Transactional
    void putNonExistingInspectionStandardItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        inspectionStandardItem.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restInspectionStandardItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, inspectionStandardItem.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(inspectionStandardItem))
            )
            .andExpect(status().isBadRequest());

        // Validate the InspectionStandardItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchInspectionStandardItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        inspectionStandardItem.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInspectionStandardItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(inspectionStandardItem))
            )
            .andExpect(status().isBadRequest());

        // Validate the InspectionStandardItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamInspectionStandardItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        inspectionStandardItem.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInspectionStandardItemMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(inspectionStandardItem)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the InspectionStandardItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateInspectionStandardItemWithPatch() throws Exception {
        // Initialize the database
        insertedInspectionStandardItem = inspectionStandardItemRepository.saveAndFlush(inspectionStandardItem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the inspectionStandardItem using partial update
        InspectionStandardItem partialUpdatedInspectionStandardItem = new InspectionStandardItem();
        partialUpdatedInspectionStandardItem.setId(inspectionStandardItem.getId());

        partialUpdatedInspectionStandardItem
            .itemCode(UPDATED_ITEM_CODE)
            .unit(UPDATED_UNIT)
            .lowerLimit(UPDATED_LOWER_LIMIT)
            .upperLimit(UPDATED_UPPER_LIMIT)
            .sequenceNumber(UPDATED_SEQUENCE_NUMBER)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restInspectionStandardItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedInspectionStandardItem.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedInspectionStandardItem))
            )
            .andExpect(status().isOk());

        // Validate the InspectionStandardItem in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertInspectionStandardItemUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedInspectionStandardItem, inspectionStandardItem),
            getPersistedInspectionStandardItem(inspectionStandardItem)
        );
    }

    @Test
    @Transactional
    void fullUpdateInspectionStandardItemWithPatch() throws Exception {
        // Initialize the database
        insertedInspectionStandardItem = inspectionStandardItemRepository.saveAndFlush(inspectionStandardItem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the inspectionStandardItem using partial update
        InspectionStandardItem partialUpdatedInspectionStandardItem = new InspectionStandardItem();
        partialUpdatedInspectionStandardItem.setId(inspectionStandardItem.getId());

        partialUpdatedInspectionStandardItem
            .itemCode(UPDATED_ITEM_CODE)
            .itemName(UPDATED_ITEM_NAME)
            .inspectionPoint(UPDATED_INSPECTION_POINT)
            .inspectionMethod(UPDATED_INSPECTION_METHOD)
            .acceptanceCriteria(UPDATED_ACCEPTANCE_CRITERIA)
            .unit(UPDATED_UNIT)
            .lowerLimit(UPDATED_LOWER_LIMIT)
            .upperLimit(UPDATED_UPPER_LIMIT)
            .sequenceNumber(UPDATED_SEQUENCE_NUMBER)
            .mandatory(UPDATED_MANDATORY)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restInspectionStandardItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedInspectionStandardItem.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedInspectionStandardItem))
            )
            .andExpect(status().isOk());

        // Validate the InspectionStandardItem in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertInspectionStandardItemUpdatableFieldsEquals(
            partialUpdatedInspectionStandardItem,
            getPersistedInspectionStandardItem(partialUpdatedInspectionStandardItem)
        );
    }

    @Test
    @Transactional
    void patchNonExistingInspectionStandardItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        inspectionStandardItem.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restInspectionStandardItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, inspectionStandardItem.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(inspectionStandardItem))
            )
            .andExpect(status().isBadRequest());

        // Validate the InspectionStandardItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchInspectionStandardItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        inspectionStandardItem.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInspectionStandardItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(inspectionStandardItem))
            )
            .andExpect(status().isBadRequest());

        // Validate the InspectionStandardItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamInspectionStandardItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        inspectionStandardItem.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInspectionStandardItemMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(inspectionStandardItem))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the InspectionStandardItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteInspectionStandardItem() throws Exception {
        // Initialize the database
        insertedInspectionStandardItem = inspectionStandardItemRepository.saveAndFlush(inspectionStandardItem);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the inspectionStandardItem
        restInspectionStandardItemMockMvc
            .perform(delete(ENTITY_API_URL_ID, inspectionStandardItem.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return inspectionStandardItemRepository.count();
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

    protected InspectionStandardItem getPersistedInspectionStandardItem(InspectionStandardItem inspectionStandardItem) {
        return inspectionStandardItemRepository.findById(inspectionStandardItem.getId()).orElseThrow();
    }

    protected void assertPersistedInspectionStandardItemToMatchAllProperties(InspectionStandardItem expectedInspectionStandardItem) {
        assertInspectionStandardItemAllPropertiesEquals(
            expectedInspectionStandardItem,
            getPersistedInspectionStandardItem(expectedInspectionStandardItem)
        );
    }

    protected void assertPersistedInspectionStandardItemToMatchUpdatableProperties(InspectionStandardItem expectedInspectionStandardItem) {
        assertInspectionStandardItemAllUpdatablePropertiesEquals(
            expectedInspectionStandardItem,
            getPersistedInspectionStandardItem(expectedInspectionStandardItem)
        );
    }
}
