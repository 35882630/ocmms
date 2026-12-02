package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.AlarmPriorityAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.AlarmPriority;
import com.ocmms.cmms.repository.AlarmPriorityRepository;
import com.ocmms.cmms.service.dto.AlarmPriorityDTO;
import com.ocmms.cmms.service.mapper.AlarmPriorityMapper;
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
 * Integration tests for the {@link AlarmPriorityResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class AlarmPriorityResourceIT {

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/alarm-priorities";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private AlarmPriorityRepository alarmPriorityRepository;

    @Autowired
    private AlarmPriorityMapper alarmPriorityMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAlarmPriorityMockMvc;

    private AlarmPriority alarmPriority;

    private AlarmPriority insertedAlarmPriority;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AlarmPriority createEntity() {
        return new AlarmPriority().code(DEFAULT_CODE).description(DEFAULT_DESCRIPTION);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AlarmPriority createUpdatedEntity() {
        return new AlarmPriority().code(UPDATED_CODE).description(UPDATED_DESCRIPTION);
    }

    @BeforeEach
    void initTest() {
        alarmPriority = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedAlarmPriority != null) {
            alarmPriorityRepository.delete(insertedAlarmPriority);
            insertedAlarmPriority = null;
        }
    }

    @Test
    @Transactional
    void createAlarmPriority() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the AlarmPriority
        AlarmPriorityDTO alarmPriorityDTO = alarmPriorityMapper.toDto(alarmPriority);
        var returnedAlarmPriorityDTO = om.readValue(
            restAlarmPriorityMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(alarmPriorityDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            AlarmPriorityDTO.class
        );

        // Validate the AlarmPriority in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedAlarmPriority = alarmPriorityMapper.toEntity(returnedAlarmPriorityDTO);
        assertAlarmPriorityUpdatableFieldsEquals(returnedAlarmPriority, getPersistedAlarmPriority(returnedAlarmPriority));

        insertedAlarmPriority = returnedAlarmPriority;
    }

    @Test
    @Transactional
    void createAlarmPriorityWithExistingId() throws Exception {
        // Create the AlarmPriority with an existing ID
        alarmPriority.setId(1L);
        AlarmPriorityDTO alarmPriorityDTO = alarmPriorityMapper.toDto(alarmPriority);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAlarmPriorityMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(alarmPriorityDTO)))
            .andExpect(status().isBadRequest());

        // Validate the AlarmPriority in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllAlarmPriorities() throws Exception {
        // Initialize the database
        insertedAlarmPriority = alarmPriorityRepository.saveAndFlush(alarmPriority);

        // Get all the alarmPriorityList
        restAlarmPriorityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(alarmPriority.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)));
    }

    @Test
    @Transactional
    void getAlarmPriority() throws Exception {
        // Initialize the database
        insertedAlarmPriority = alarmPriorityRepository.saveAndFlush(alarmPriority);

        // Get the alarmPriority
        restAlarmPriorityMockMvc
            .perform(get(ENTITY_API_URL_ID, alarmPriority.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(alarmPriority.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION));
    }

    @Test
    @Transactional
    void getAlarmPrioritiesByIdFiltering() throws Exception {
        // Initialize the database
        insertedAlarmPriority = alarmPriorityRepository.saveAndFlush(alarmPriority);

        Long id = alarmPriority.getId();

        defaultAlarmPriorityFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultAlarmPriorityFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultAlarmPriorityFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllAlarmPrioritiesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAlarmPriority = alarmPriorityRepository.saveAndFlush(alarmPriority);

        // Get all the alarmPriorityList where code equals to
        defaultAlarmPriorityFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllAlarmPrioritiesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAlarmPriority = alarmPriorityRepository.saveAndFlush(alarmPriority);

        // Get all the alarmPriorityList where code in
        defaultAlarmPriorityFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllAlarmPrioritiesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAlarmPriority = alarmPriorityRepository.saveAndFlush(alarmPriority);

        // Get all the alarmPriorityList where code is not null
        defaultAlarmPriorityFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllAlarmPrioritiesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedAlarmPriority = alarmPriorityRepository.saveAndFlush(alarmPriority);

        // Get all the alarmPriorityList where code contains
        defaultAlarmPriorityFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllAlarmPrioritiesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAlarmPriority = alarmPriorityRepository.saveAndFlush(alarmPriority);

        // Get all the alarmPriorityList where code does not contain
        defaultAlarmPriorityFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllAlarmPrioritiesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAlarmPriority = alarmPriorityRepository.saveAndFlush(alarmPriority);

        // Get all the alarmPriorityList where description equals to
        defaultAlarmPriorityFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllAlarmPrioritiesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAlarmPriority = alarmPriorityRepository.saveAndFlush(alarmPriority);

        // Get all the alarmPriorityList where description in
        defaultAlarmPriorityFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllAlarmPrioritiesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAlarmPriority = alarmPriorityRepository.saveAndFlush(alarmPriority);

        // Get all the alarmPriorityList where description is not null
        defaultAlarmPriorityFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllAlarmPrioritiesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedAlarmPriority = alarmPriorityRepository.saveAndFlush(alarmPriority);

        // Get all the alarmPriorityList where description contains
        defaultAlarmPriorityFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllAlarmPrioritiesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAlarmPriority = alarmPriorityRepository.saveAndFlush(alarmPriority);

        // Get all the alarmPriorityList where description does not contain
        defaultAlarmPriorityFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    private void defaultAlarmPriorityFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultAlarmPriorityShouldBeFound(shouldBeFound);
        defaultAlarmPriorityShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultAlarmPriorityShouldBeFound(String filter) throws Exception {
        restAlarmPriorityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(alarmPriority.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)));

        // Check, that the count call also returns 1
        restAlarmPriorityMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultAlarmPriorityShouldNotBeFound(String filter) throws Exception {
        restAlarmPriorityMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restAlarmPriorityMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingAlarmPriority() throws Exception {
        // Get the alarmPriority
        restAlarmPriorityMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingAlarmPriority() throws Exception {
        // Initialize the database
        insertedAlarmPriority = alarmPriorityRepository.saveAndFlush(alarmPriority);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the alarmPriority
        AlarmPriority updatedAlarmPriority = alarmPriorityRepository.findById(alarmPriority.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAlarmPriority are not directly saved in db
        em.detach(updatedAlarmPriority);
        updatedAlarmPriority.code(UPDATED_CODE).description(UPDATED_DESCRIPTION);
        AlarmPriorityDTO alarmPriorityDTO = alarmPriorityMapper.toDto(updatedAlarmPriority);

        restAlarmPriorityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, alarmPriorityDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(alarmPriorityDTO))
            )
            .andExpect(status().isOk());

        // Validate the AlarmPriority in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedAlarmPriorityToMatchAllProperties(updatedAlarmPriority);
    }

    @Test
    @Transactional
    void putNonExistingAlarmPriority() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        alarmPriority.setId(longCount.incrementAndGet());

        // Create the AlarmPriority
        AlarmPriorityDTO alarmPriorityDTO = alarmPriorityMapper.toDto(alarmPriority);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAlarmPriorityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, alarmPriorityDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(alarmPriorityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AlarmPriority in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAlarmPriority() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        alarmPriority.setId(longCount.incrementAndGet());

        // Create the AlarmPriority
        AlarmPriorityDTO alarmPriorityDTO = alarmPriorityMapper.toDto(alarmPriority);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAlarmPriorityMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(alarmPriorityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AlarmPriority in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAlarmPriority() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        alarmPriority.setId(longCount.incrementAndGet());

        // Create the AlarmPriority
        AlarmPriorityDTO alarmPriorityDTO = alarmPriorityMapper.toDto(alarmPriority);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAlarmPriorityMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(alarmPriorityDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AlarmPriority in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAlarmPriorityWithPatch() throws Exception {
        // Initialize the database
        insertedAlarmPriority = alarmPriorityRepository.saveAndFlush(alarmPriority);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the alarmPriority using partial update
        AlarmPriority partialUpdatedAlarmPriority = new AlarmPriority();
        partialUpdatedAlarmPriority.setId(alarmPriority.getId());

        partialUpdatedAlarmPriority.description(UPDATED_DESCRIPTION);

        restAlarmPriorityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAlarmPriority.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAlarmPriority))
            )
            .andExpect(status().isOk());

        // Validate the AlarmPriority in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAlarmPriorityUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedAlarmPriority, alarmPriority),
            getPersistedAlarmPriority(alarmPriority)
        );
    }

    @Test
    @Transactional
    void fullUpdateAlarmPriorityWithPatch() throws Exception {
        // Initialize the database
        insertedAlarmPriority = alarmPriorityRepository.saveAndFlush(alarmPriority);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the alarmPriority using partial update
        AlarmPriority partialUpdatedAlarmPriority = new AlarmPriority();
        partialUpdatedAlarmPriority.setId(alarmPriority.getId());

        partialUpdatedAlarmPriority.code(UPDATED_CODE).description(UPDATED_DESCRIPTION);

        restAlarmPriorityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAlarmPriority.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAlarmPriority))
            )
            .andExpect(status().isOk());

        // Validate the AlarmPriority in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAlarmPriorityUpdatableFieldsEquals(partialUpdatedAlarmPriority, getPersistedAlarmPriority(partialUpdatedAlarmPriority));
    }

    @Test
    @Transactional
    void patchNonExistingAlarmPriority() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        alarmPriority.setId(longCount.incrementAndGet());

        // Create the AlarmPriority
        AlarmPriorityDTO alarmPriorityDTO = alarmPriorityMapper.toDto(alarmPriority);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAlarmPriorityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, alarmPriorityDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(alarmPriorityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AlarmPriority in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAlarmPriority() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        alarmPriority.setId(longCount.incrementAndGet());

        // Create the AlarmPriority
        AlarmPriorityDTO alarmPriorityDTO = alarmPriorityMapper.toDto(alarmPriority);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAlarmPriorityMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(alarmPriorityDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AlarmPriority in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAlarmPriority() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        alarmPriority.setId(longCount.incrementAndGet());

        // Create the AlarmPriority
        AlarmPriorityDTO alarmPriorityDTO = alarmPriorityMapper.toDto(alarmPriority);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAlarmPriorityMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(alarmPriorityDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AlarmPriority in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAlarmPriority() throws Exception {
        // Initialize the database
        insertedAlarmPriority = alarmPriorityRepository.saveAndFlush(alarmPriority);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the alarmPriority
        restAlarmPriorityMockMvc
            .perform(delete(ENTITY_API_URL_ID, alarmPriority.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return alarmPriorityRepository.count();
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

    protected AlarmPriority getPersistedAlarmPriority(AlarmPriority alarmPriority) {
        return alarmPriorityRepository.findById(alarmPriority.getId()).orElseThrow();
    }

    protected void assertPersistedAlarmPriorityToMatchAllProperties(AlarmPriority expectedAlarmPriority) {
        assertAlarmPriorityAllPropertiesEquals(expectedAlarmPriority, getPersistedAlarmPriority(expectedAlarmPriority));
    }

    protected void assertPersistedAlarmPriorityToMatchUpdatableProperties(AlarmPriority expectedAlarmPriority) {
        assertAlarmPriorityAllUpdatablePropertiesEquals(expectedAlarmPriority, getPersistedAlarmPriority(expectedAlarmPriority));
    }
}
