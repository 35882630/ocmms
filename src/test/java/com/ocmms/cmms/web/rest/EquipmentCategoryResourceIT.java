package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.EquipmentCategoryAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.EquipmentCategory;
import com.ocmms.cmms.repository.EquipmentCategoryRepository;
import com.ocmms.cmms.service.dto.EquipmentCategoryDTO;
import com.ocmms.cmms.service.mapper.EquipmentCategoryMapper;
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
 * Integration tests for the {@link EquipmentCategoryResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class EquipmentCategoryResourceIT {

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/equipment-categories";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private EquipmentCategoryRepository equipmentCategoryRepository;

    @Autowired
    private EquipmentCategoryMapper equipmentCategoryMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restEquipmentCategoryMockMvc;

    private EquipmentCategory equipmentCategory;

    private EquipmentCategory insertedEquipmentCategory;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EquipmentCategory createEntity() {
        return new EquipmentCategory().description(DEFAULT_DESCRIPTION).code(DEFAULT_CODE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EquipmentCategory createUpdatedEntity() {
        return new EquipmentCategory().description(UPDATED_DESCRIPTION).code(UPDATED_CODE);
    }

    @BeforeEach
    void initTest() {
        equipmentCategory = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedEquipmentCategory != null) {
            equipmentCategoryRepository.delete(insertedEquipmentCategory);
            insertedEquipmentCategory = null;
        }
    }

    @Test
    @Transactional
    void createEquipmentCategory() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the EquipmentCategory
        EquipmentCategoryDTO equipmentCategoryDTO = equipmentCategoryMapper.toDto(equipmentCategory);
        var returnedEquipmentCategoryDTO = om.readValue(
            restEquipmentCategoryMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(equipmentCategoryDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            EquipmentCategoryDTO.class
        );

        // Validate the EquipmentCategory in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedEquipmentCategory = equipmentCategoryMapper.toEntity(returnedEquipmentCategoryDTO);
        assertEquipmentCategoryUpdatableFieldsEquals(returnedEquipmentCategory, getPersistedEquipmentCategory(returnedEquipmentCategory));

        insertedEquipmentCategory = returnedEquipmentCategory;
    }

    @Test
    @Transactional
    void createEquipmentCategoryWithExistingId() throws Exception {
        // Create the EquipmentCategory with an existing ID
        equipmentCategory.setId(1L);
        EquipmentCategoryDTO equipmentCategoryDTO = equipmentCategoryMapper.toDto(equipmentCategory);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restEquipmentCategoryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(equipmentCategoryDTO)))
            .andExpect(status().isBadRequest());

        // Validate the EquipmentCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllEquipmentCategories() throws Exception {
        // Initialize the database
        insertedEquipmentCategory = equipmentCategoryRepository.saveAndFlush(equipmentCategory);

        // Get all the equipmentCategoryList
        restEquipmentCategoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(equipmentCategory.getId().intValue())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)));
    }

    @Test
    @Transactional
    void getEquipmentCategory() throws Exception {
        // Initialize the database
        insertedEquipmentCategory = equipmentCategoryRepository.saveAndFlush(equipmentCategory);

        // Get the equipmentCategory
        restEquipmentCategoryMockMvc
            .perform(get(ENTITY_API_URL_ID, equipmentCategory.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(equipmentCategory.getId().intValue()))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE));
    }

    @Test
    @Transactional
    void getEquipmentCategoriesByIdFiltering() throws Exception {
        // Initialize the database
        insertedEquipmentCategory = equipmentCategoryRepository.saveAndFlush(equipmentCategory);

        Long id = equipmentCategory.getId();

        defaultEquipmentCategoryFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultEquipmentCategoryFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultEquipmentCategoryFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllEquipmentCategoriesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipmentCategory = equipmentCategoryRepository.saveAndFlush(equipmentCategory);

        // Get all the equipmentCategoryList where description equals to
        defaultEquipmentCategoryFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllEquipmentCategoriesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipmentCategory = equipmentCategoryRepository.saveAndFlush(equipmentCategory);

        // Get all the equipmentCategoryList where description in
        defaultEquipmentCategoryFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllEquipmentCategoriesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipmentCategory = equipmentCategoryRepository.saveAndFlush(equipmentCategory);

        // Get all the equipmentCategoryList where description is not null
        defaultEquipmentCategoryFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentCategoriesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipmentCategory = equipmentCategoryRepository.saveAndFlush(equipmentCategory);

        // Get all the equipmentCategoryList where description contains
        defaultEquipmentCategoryFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllEquipmentCategoriesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipmentCategory = equipmentCategoryRepository.saveAndFlush(equipmentCategory);

        // Get all the equipmentCategoryList where description does not contain
        defaultEquipmentCategoryFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllEquipmentCategoriesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipmentCategory = equipmentCategoryRepository.saveAndFlush(equipmentCategory);

        // Get all the equipmentCategoryList where code equals to
        defaultEquipmentCategoryFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllEquipmentCategoriesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipmentCategory = equipmentCategoryRepository.saveAndFlush(equipmentCategory);

        // Get all the equipmentCategoryList where code in
        defaultEquipmentCategoryFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllEquipmentCategoriesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipmentCategory = equipmentCategoryRepository.saveAndFlush(equipmentCategory);

        // Get all the equipmentCategoryList where code is not null
        defaultEquipmentCategoryFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentCategoriesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipmentCategory = equipmentCategoryRepository.saveAndFlush(equipmentCategory);

        // Get all the equipmentCategoryList where code contains
        defaultEquipmentCategoryFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllEquipmentCategoriesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipmentCategory = equipmentCategoryRepository.saveAndFlush(equipmentCategory);

        // Get all the equipmentCategoryList where code does not contain
        defaultEquipmentCategoryFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    private void defaultEquipmentCategoryFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultEquipmentCategoryShouldBeFound(shouldBeFound);
        defaultEquipmentCategoryShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultEquipmentCategoryShouldBeFound(String filter) throws Exception {
        restEquipmentCategoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(equipmentCategory.getId().intValue())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)));

        // Check, that the count call also returns 1
        restEquipmentCategoryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultEquipmentCategoryShouldNotBeFound(String filter) throws Exception {
        restEquipmentCategoryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restEquipmentCategoryMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingEquipmentCategory() throws Exception {
        // Get the equipmentCategory
        restEquipmentCategoryMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingEquipmentCategory() throws Exception {
        // Initialize the database
        insertedEquipmentCategory = equipmentCategoryRepository.saveAndFlush(equipmentCategory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the equipmentCategory
        EquipmentCategory updatedEquipmentCategory = equipmentCategoryRepository.findById(equipmentCategory.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedEquipmentCategory are not directly saved in db
        em.detach(updatedEquipmentCategory);
        updatedEquipmentCategory.description(UPDATED_DESCRIPTION).code(UPDATED_CODE);
        EquipmentCategoryDTO equipmentCategoryDTO = equipmentCategoryMapper.toDto(updatedEquipmentCategory);

        restEquipmentCategoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, equipmentCategoryDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(equipmentCategoryDTO))
            )
            .andExpect(status().isOk());

        // Validate the EquipmentCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedEquipmentCategoryToMatchAllProperties(updatedEquipmentCategory);
    }

    @Test
    @Transactional
    void putNonExistingEquipmentCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipmentCategory.setId(longCount.incrementAndGet());

        // Create the EquipmentCategory
        EquipmentCategoryDTO equipmentCategoryDTO = equipmentCategoryMapper.toDto(equipmentCategory);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEquipmentCategoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, equipmentCategoryDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(equipmentCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EquipmentCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchEquipmentCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipmentCategory.setId(longCount.incrementAndGet());

        // Create the EquipmentCategory
        EquipmentCategoryDTO equipmentCategoryDTO = equipmentCategoryMapper.toDto(equipmentCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEquipmentCategoryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(equipmentCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EquipmentCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamEquipmentCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipmentCategory.setId(longCount.incrementAndGet());

        // Create the EquipmentCategory
        EquipmentCategoryDTO equipmentCategoryDTO = equipmentCategoryMapper.toDto(equipmentCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEquipmentCategoryMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(equipmentCategoryDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the EquipmentCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateEquipmentCategoryWithPatch() throws Exception {
        // Initialize the database
        insertedEquipmentCategory = equipmentCategoryRepository.saveAndFlush(equipmentCategory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the equipmentCategory using partial update
        EquipmentCategory partialUpdatedEquipmentCategory = new EquipmentCategory();
        partialUpdatedEquipmentCategory.setId(equipmentCategory.getId());

        partialUpdatedEquipmentCategory.code(UPDATED_CODE);

        restEquipmentCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEquipmentCategory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEquipmentCategory))
            )
            .andExpect(status().isOk());

        // Validate the EquipmentCategory in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEquipmentCategoryUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedEquipmentCategory, equipmentCategory),
            getPersistedEquipmentCategory(equipmentCategory)
        );
    }

    @Test
    @Transactional
    void fullUpdateEquipmentCategoryWithPatch() throws Exception {
        // Initialize the database
        insertedEquipmentCategory = equipmentCategoryRepository.saveAndFlush(equipmentCategory);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the equipmentCategory using partial update
        EquipmentCategory partialUpdatedEquipmentCategory = new EquipmentCategory();
        partialUpdatedEquipmentCategory.setId(equipmentCategory.getId());

        partialUpdatedEquipmentCategory.description(UPDATED_DESCRIPTION).code(UPDATED_CODE);

        restEquipmentCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEquipmentCategory.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEquipmentCategory))
            )
            .andExpect(status().isOk());

        // Validate the EquipmentCategory in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEquipmentCategoryUpdatableFieldsEquals(
            partialUpdatedEquipmentCategory,
            getPersistedEquipmentCategory(partialUpdatedEquipmentCategory)
        );
    }

    @Test
    @Transactional
    void patchNonExistingEquipmentCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipmentCategory.setId(longCount.incrementAndGet());

        // Create the EquipmentCategory
        EquipmentCategoryDTO equipmentCategoryDTO = equipmentCategoryMapper.toDto(equipmentCategory);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEquipmentCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, equipmentCategoryDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(equipmentCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EquipmentCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchEquipmentCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipmentCategory.setId(longCount.incrementAndGet());

        // Create the EquipmentCategory
        EquipmentCategoryDTO equipmentCategoryDTO = equipmentCategoryMapper.toDto(equipmentCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEquipmentCategoryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(equipmentCategoryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EquipmentCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamEquipmentCategory() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipmentCategory.setId(longCount.incrementAndGet());

        // Create the EquipmentCategory
        EquipmentCategoryDTO equipmentCategoryDTO = equipmentCategoryMapper.toDto(equipmentCategory);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEquipmentCategoryMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(equipmentCategoryDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the EquipmentCategory in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteEquipmentCategory() throws Exception {
        // Initialize the database
        insertedEquipmentCategory = equipmentCategoryRepository.saveAndFlush(equipmentCategory);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the equipmentCategory
        restEquipmentCategoryMockMvc
            .perform(delete(ENTITY_API_URL_ID, equipmentCategory.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return equipmentCategoryRepository.count();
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

    protected EquipmentCategory getPersistedEquipmentCategory(EquipmentCategory equipmentCategory) {
        return equipmentCategoryRepository.findById(equipmentCategory.getId()).orElseThrow();
    }

    protected void assertPersistedEquipmentCategoryToMatchAllProperties(EquipmentCategory expectedEquipmentCategory) {
        assertEquipmentCategoryAllPropertiesEquals(expectedEquipmentCategory, getPersistedEquipmentCategory(expectedEquipmentCategory));
    }

    protected void assertPersistedEquipmentCategoryToMatchUpdatableProperties(EquipmentCategory expectedEquipmentCategory) {
        assertEquipmentCategoryAllUpdatablePropertiesEquals(
            expectedEquipmentCategory,
            getPersistedEquipmentCategory(expectedEquipmentCategory)
        );
    }
}
