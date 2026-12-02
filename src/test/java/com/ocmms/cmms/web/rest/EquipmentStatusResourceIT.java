package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.EquipmentStatusAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.EquipmentStatus;
import com.ocmms.cmms.repository.EquipmentStatusRepository;
import com.ocmms.cmms.service.dto.EquipmentStatusDTO;
import com.ocmms.cmms.service.mapper.EquipmentStatusMapper;
import jakarta.persistence.EntityManager;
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
 * Integration tests for the {@link EquipmentStatusResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class EquipmentStatusResourceIT {

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_MEMO = "AAAAAAAAAA";
    private static final String UPDATED_MEMO = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/equipment-statuses";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private EquipmentStatusRepository equipmentStatusRepository;

    @Autowired
    private EquipmentStatusMapper equipmentStatusMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restEquipmentStatusMockMvc;

    private EquipmentStatus equipmentStatus;

    private EquipmentStatus insertedEquipmentStatus;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EquipmentStatus createEntity() {
        return new EquipmentStatus().code(DEFAULT_CODE).description(DEFAULT_DESCRIPTION).memo(DEFAULT_MEMO);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EquipmentStatus createUpdatedEntity() {
        return new EquipmentStatus().code(UPDATED_CODE).description(UPDATED_DESCRIPTION).memo(UPDATED_MEMO);
    }

    @BeforeEach
    void initTest() {
        equipmentStatus = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedEquipmentStatus != null) {
            equipmentStatusRepository.delete(insertedEquipmentStatus);
            insertedEquipmentStatus = null;
        }
    }

    @Test
    @Transactional
    void createEquipmentStatus() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the EquipmentStatus
        EquipmentStatusDTO equipmentStatusDTO = equipmentStatusMapper.toDto(equipmentStatus);
        var returnedEquipmentStatusDTO = om.readValue(
            restEquipmentStatusMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(equipmentStatusDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            EquipmentStatusDTO.class
        );

        // Validate the EquipmentStatus in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedEquipmentStatus = equipmentStatusMapper.toEntity(returnedEquipmentStatusDTO);
        assertEquipmentStatusUpdatableFieldsEquals(returnedEquipmentStatus, getPersistedEquipmentStatus(returnedEquipmentStatus));

        insertedEquipmentStatus = returnedEquipmentStatus;
    }

    @Test
    @Transactional
    void createEquipmentStatusWithExistingId() throws Exception {
        // Create the EquipmentStatus with an existing ID
        equipmentStatus.setId(1L);
        EquipmentStatusDTO equipmentStatusDTO = equipmentStatusMapper.toDto(equipmentStatus);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restEquipmentStatusMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(equipmentStatusDTO)))
            .andExpect(status().isBadRequest());

        // Validate the EquipmentStatus in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllEquipmentStatuses() throws Exception {
        // Initialize the database
        insertedEquipmentStatus = equipmentStatusRepository.saveAndFlush(equipmentStatus);

        // Get all the equipmentStatusList
        restEquipmentStatusMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(equipmentStatus.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)));
    }

    @Test
    @Transactional
    void getEquipmentStatus() throws Exception {
        // Initialize the database
        insertedEquipmentStatus = equipmentStatusRepository.saveAndFlush(equipmentStatus);

        // Get the equipmentStatus
        restEquipmentStatusMockMvc
            .perform(get(ENTITY_API_URL_ID, equipmentStatus.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(equipmentStatus.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO));
    }

    @Test
    @Transactional
    void getEquipmentStatusesByIdFiltering() throws Exception {
        // Initialize the database
        insertedEquipmentStatus = equipmentStatusRepository.saveAndFlush(equipmentStatus);

        Long id = equipmentStatus.getId();

        defaultEquipmentStatusFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultEquipmentStatusFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultEquipmentStatusFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllEquipmentStatusesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipmentStatus = equipmentStatusRepository.saveAndFlush(equipmentStatus);

        // Get all the equipmentStatusList where code equals to
        defaultEquipmentStatusFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllEquipmentStatusesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipmentStatus = equipmentStatusRepository.saveAndFlush(equipmentStatus);

        // Get all the equipmentStatusList where code in
        defaultEquipmentStatusFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllEquipmentStatusesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipmentStatus = equipmentStatusRepository.saveAndFlush(equipmentStatus);

        // Get all the equipmentStatusList where code is not null
        defaultEquipmentStatusFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentStatusesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipmentStatus = equipmentStatusRepository.saveAndFlush(equipmentStatus);

        // Get all the equipmentStatusList where code contains
        defaultEquipmentStatusFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllEquipmentStatusesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipmentStatus = equipmentStatusRepository.saveAndFlush(equipmentStatus);

        // Get all the equipmentStatusList where code does not contain
        defaultEquipmentStatusFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllEquipmentStatusesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipmentStatus = equipmentStatusRepository.saveAndFlush(equipmentStatus);

        // Get all the equipmentStatusList where description equals to
        defaultEquipmentStatusFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllEquipmentStatusesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipmentStatus = equipmentStatusRepository.saveAndFlush(equipmentStatus);

        // Get all the equipmentStatusList where description in
        defaultEquipmentStatusFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllEquipmentStatusesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipmentStatus = equipmentStatusRepository.saveAndFlush(equipmentStatus);

        // Get all the equipmentStatusList where description is not null
        defaultEquipmentStatusFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentStatusesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipmentStatus = equipmentStatusRepository.saveAndFlush(equipmentStatus);

        // Get all the equipmentStatusList where description contains
        defaultEquipmentStatusFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllEquipmentStatusesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipmentStatus = equipmentStatusRepository.saveAndFlush(equipmentStatus);

        // Get all the equipmentStatusList where description does not contain
        defaultEquipmentStatusFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllEquipmentStatusesByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipmentStatus = equipmentStatusRepository.saveAndFlush(equipmentStatus);

        // Get all the equipmentStatusList where memo equals to
        defaultEquipmentStatusFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllEquipmentStatusesByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipmentStatus = equipmentStatusRepository.saveAndFlush(equipmentStatus);

        // Get all the equipmentStatusList where memo in
        defaultEquipmentStatusFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllEquipmentStatusesByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipmentStatus = equipmentStatusRepository.saveAndFlush(equipmentStatus);

        // Get all the equipmentStatusList where memo is not null
        defaultEquipmentStatusFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentStatusesByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipmentStatus = equipmentStatusRepository.saveAndFlush(equipmentStatus);

        // Get all the equipmentStatusList where memo contains
        defaultEquipmentStatusFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllEquipmentStatusesByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipmentStatus = equipmentStatusRepository.saveAndFlush(equipmentStatus);

        // Get all the equipmentStatusList where memo does not contain
        defaultEquipmentStatusFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    private void defaultEquipmentStatusFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultEquipmentStatusShouldBeFound(shouldBeFound);
        defaultEquipmentStatusShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultEquipmentStatusShouldBeFound(String filter) throws Exception {
        restEquipmentStatusMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(equipmentStatus.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)));

        // Check, that the count call also returns 1
        restEquipmentStatusMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultEquipmentStatusShouldNotBeFound(String filter) throws Exception {
        restEquipmentStatusMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restEquipmentStatusMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingEquipmentStatus() throws Exception {
        // Get the equipmentStatus
        restEquipmentStatusMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingEquipmentStatus() throws Exception {
        // Initialize the database
        insertedEquipmentStatus = equipmentStatusRepository.saveAndFlush(equipmentStatus);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the equipmentStatus
        EquipmentStatus updatedEquipmentStatus = equipmentStatusRepository.findById(equipmentStatus.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedEquipmentStatus are not directly saved in db
        em.detach(updatedEquipmentStatus);
        updatedEquipmentStatus.code(UPDATED_CODE).description(UPDATED_DESCRIPTION).memo(UPDATED_MEMO);
        EquipmentStatusDTO equipmentStatusDTO = equipmentStatusMapper.toDto(updatedEquipmentStatus);

        restEquipmentStatusMockMvc
            .perform(
                put(ENTITY_API_URL_ID, equipmentStatusDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(equipmentStatusDTO))
            )
            .andExpect(status().isOk());

        // Validate the EquipmentStatus in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedEquipmentStatusToMatchAllProperties(updatedEquipmentStatus);
    }

    @Test
    @Transactional
    void putNonExistingEquipmentStatus() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipmentStatus.setId(longCount.incrementAndGet());

        // Create the EquipmentStatus
        EquipmentStatusDTO equipmentStatusDTO = equipmentStatusMapper.toDto(equipmentStatus);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEquipmentStatusMockMvc
            .perform(
                put(ENTITY_API_URL_ID, equipmentStatusDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(equipmentStatusDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EquipmentStatus in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchEquipmentStatus() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipmentStatus.setId(longCount.incrementAndGet());

        // Create the EquipmentStatus
        EquipmentStatusDTO equipmentStatusDTO = equipmentStatusMapper.toDto(equipmentStatus);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEquipmentStatusMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(equipmentStatusDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EquipmentStatus in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamEquipmentStatus() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipmentStatus.setId(longCount.incrementAndGet());

        // Create the EquipmentStatus
        EquipmentStatusDTO equipmentStatusDTO = equipmentStatusMapper.toDto(equipmentStatus);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEquipmentStatusMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(equipmentStatusDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the EquipmentStatus in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateEquipmentStatusWithPatch() throws Exception {
        // Initialize the database
        insertedEquipmentStatus = equipmentStatusRepository.saveAndFlush(equipmentStatus);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the equipmentStatus using partial update
        EquipmentStatus partialUpdatedEquipmentStatus = new EquipmentStatus();
        partialUpdatedEquipmentStatus.setId(equipmentStatus.getId());

        partialUpdatedEquipmentStatus.code(UPDATED_CODE).memo(UPDATED_MEMO);

        restEquipmentStatusMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEquipmentStatus.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEquipmentStatus))
            )
            .andExpect(status().isOk());

        // Validate the EquipmentStatus in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEquipmentStatusUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedEquipmentStatus, equipmentStatus),
            getPersistedEquipmentStatus(equipmentStatus)
        );
    }

    @Test
    @Transactional
    void fullUpdateEquipmentStatusWithPatch() throws Exception {
        // Initialize the database
        insertedEquipmentStatus = equipmentStatusRepository.saveAndFlush(equipmentStatus);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the equipmentStatus using partial update
        EquipmentStatus partialUpdatedEquipmentStatus = new EquipmentStatus();
        partialUpdatedEquipmentStatus.setId(equipmentStatus.getId());

        partialUpdatedEquipmentStatus.code(UPDATED_CODE).description(UPDATED_DESCRIPTION).memo(UPDATED_MEMO);

        restEquipmentStatusMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEquipmentStatus.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEquipmentStatus))
            )
            .andExpect(status().isOk());

        // Validate the EquipmentStatus in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEquipmentStatusUpdatableFieldsEquals(
            partialUpdatedEquipmentStatus,
            getPersistedEquipmentStatus(partialUpdatedEquipmentStatus)
        );
    }

    @Test
    @Transactional
    void patchNonExistingEquipmentStatus() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipmentStatus.setId(longCount.incrementAndGet());

        // Create the EquipmentStatus
        EquipmentStatusDTO equipmentStatusDTO = equipmentStatusMapper.toDto(equipmentStatus);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEquipmentStatusMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, equipmentStatusDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(equipmentStatusDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EquipmentStatus in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchEquipmentStatus() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipmentStatus.setId(longCount.incrementAndGet());

        // Create the EquipmentStatus
        EquipmentStatusDTO equipmentStatusDTO = equipmentStatusMapper.toDto(equipmentStatus);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEquipmentStatusMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(equipmentStatusDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EquipmentStatus in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamEquipmentStatus() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipmentStatus.setId(longCount.incrementAndGet());

        // Create the EquipmentStatus
        EquipmentStatusDTO equipmentStatusDTO = equipmentStatusMapper.toDto(equipmentStatus);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEquipmentStatusMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(equipmentStatusDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the EquipmentStatus in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteEquipmentStatus() throws Exception {
        // Initialize the database
        insertedEquipmentStatus = equipmentStatusRepository.saveAndFlush(equipmentStatus);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the equipmentStatus
        restEquipmentStatusMockMvc
            .perform(delete(ENTITY_API_URL_ID, equipmentStatus.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return equipmentStatusRepository.count();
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

    protected EquipmentStatus getPersistedEquipmentStatus(EquipmentStatus equipmentStatus) {
        return equipmentStatusRepository.findById(equipmentStatus.getId()).orElseThrow();
    }

    protected void assertPersistedEquipmentStatusToMatchAllProperties(EquipmentStatus expectedEquipmentStatus) {
        assertEquipmentStatusAllPropertiesEquals(expectedEquipmentStatus, getPersistedEquipmentStatus(expectedEquipmentStatus));
    }

    protected void assertPersistedEquipmentStatusToMatchUpdatableProperties(EquipmentStatus expectedEquipmentStatus) {
        assertEquipmentStatusAllUpdatablePropertiesEquals(expectedEquipmentStatus, getPersistedEquipmentStatus(expectedEquipmentStatus));
    }
}
