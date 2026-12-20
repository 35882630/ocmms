package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.LanguageTranslationAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.LanguageTranslation;
import com.ocmms.cmms.repository.LanguageTranslationRepository;
import com.ocmms.cmms.service.dto.LanguageTranslationDTO;
import com.ocmms.cmms.service.mapper.LanguageTranslationMapper;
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
 * Integration tests for the {@link LanguageTranslationResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class LanguageTranslationResourceIT {

    private static final String DEFAULT_KET = "AAAAAAAAAA";
    private static final String UPDATED_KET = "BBBBBBBBBB";

    private static final String DEFAULT_KEY = "AAAAAAAAAA";
    private static final String UPDATED_KEY = "BBBBBBBBBB";

    private static final String DEFAULT_ZH = "AAAAAAAAAA";
    private static final String UPDATED_ZH = "BBBBBBBBBB";

    private static final String DEFAULT_EN = "AAAAAAAAAA";
    private static final String UPDATED_EN = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/language-translations";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private LanguageTranslationRepository languageTranslationRepository;

    @Autowired
    private LanguageTranslationMapper languageTranslationMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restLanguageTranslationMockMvc;

    private LanguageTranslation languageTranslation;

    private LanguageTranslation insertedLanguageTranslation;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static LanguageTranslation createEntity() {
        return new LanguageTranslation().ket(DEFAULT_KET).key(DEFAULT_KEY).zh(DEFAULT_ZH).en(DEFAULT_EN);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static LanguageTranslation createUpdatedEntity() {
        return new LanguageTranslation().ket(UPDATED_KET).key(UPDATED_KEY).zh(UPDATED_ZH).en(UPDATED_EN);
    }

    @BeforeEach
    void initTest() {
        languageTranslation = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedLanguageTranslation != null) {
            languageTranslationRepository.delete(insertedLanguageTranslation);
            insertedLanguageTranslation = null;
        }
    }

    @Test
    @Transactional
    void createLanguageTranslation() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the LanguageTranslation
        LanguageTranslationDTO languageTranslationDTO = languageTranslationMapper.toDto(languageTranslation);
        var returnedLanguageTranslationDTO = om.readValue(
            restLanguageTranslationMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(languageTranslationDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            LanguageTranslationDTO.class
        );

        // Validate the LanguageTranslation in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedLanguageTranslation = languageTranslationMapper.toEntity(returnedLanguageTranslationDTO);
        assertLanguageTranslationUpdatableFieldsEquals(
            returnedLanguageTranslation,
            getPersistedLanguageTranslation(returnedLanguageTranslation)
        );

        insertedLanguageTranslation = returnedLanguageTranslation;
    }

    @Test
    @Transactional
    void createLanguageTranslationWithExistingId() throws Exception {
        // Create the LanguageTranslation with an existing ID
        languageTranslation.setId(1L);
        LanguageTranslationDTO languageTranslationDTO = languageTranslationMapper.toDto(languageTranslation);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restLanguageTranslationMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(languageTranslationDTO)))
            .andExpect(status().isBadRequest());

        // Validate the LanguageTranslation in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllLanguageTranslations() throws Exception {
        // Initialize the database
        insertedLanguageTranslation = languageTranslationRepository.saveAndFlush(languageTranslation);

        // Get all the languageTranslationList
        restLanguageTranslationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(languageTranslation.getId().intValue())))
            .andExpect(jsonPath("$.[*].ket").value(hasItem(DEFAULT_KET)))
            .andExpect(jsonPath("$.[*].key").value(hasItem(DEFAULT_KEY)))
            .andExpect(jsonPath("$.[*].zh").value(hasItem(DEFAULT_ZH)))
            .andExpect(jsonPath("$.[*].en").value(hasItem(DEFAULT_EN)));
    }

    @Test
    @Transactional
    void getLanguageTranslation() throws Exception {
        // Initialize the database
        insertedLanguageTranslation = languageTranslationRepository.saveAndFlush(languageTranslation);

        // Get the languageTranslation
        restLanguageTranslationMockMvc
            .perform(get(ENTITY_API_URL_ID, languageTranslation.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(languageTranslation.getId().intValue()))
            .andExpect(jsonPath("$.ket").value(DEFAULT_KET))
            .andExpect(jsonPath("$.key").value(DEFAULT_KEY))
            .andExpect(jsonPath("$.zh").value(DEFAULT_ZH))
            .andExpect(jsonPath("$.en").value(DEFAULT_EN));
    }

    @Test
    @Transactional
    void getLanguageTranslationsByIdFiltering() throws Exception {
        // Initialize the database
        insertedLanguageTranslation = languageTranslationRepository.saveAndFlush(languageTranslation);

        Long id = languageTranslation.getId();

        defaultLanguageTranslationFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultLanguageTranslationFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultLanguageTranslationFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllLanguageTranslationsByKetIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLanguageTranslation = languageTranslationRepository.saveAndFlush(languageTranslation);

        // Get all the languageTranslationList where ket equals to
        defaultLanguageTranslationFiltering("ket.equals=" + DEFAULT_KET, "ket.equals=" + UPDATED_KET);
    }

    @Test
    @Transactional
    void getAllLanguageTranslationsByKetIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLanguageTranslation = languageTranslationRepository.saveAndFlush(languageTranslation);

        // Get all the languageTranslationList where ket in
        defaultLanguageTranslationFiltering("ket.in=" + DEFAULT_KET + "," + UPDATED_KET, "ket.in=" + UPDATED_KET);
    }

    @Test
    @Transactional
    void getAllLanguageTranslationsByKetIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLanguageTranslation = languageTranslationRepository.saveAndFlush(languageTranslation);

        // Get all the languageTranslationList where ket is not null
        defaultLanguageTranslationFiltering("ket.specified=true", "ket.specified=false");
    }

    @Test
    @Transactional
    void getAllLanguageTranslationsByKetContainsSomething() throws Exception {
        // Initialize the database
        insertedLanguageTranslation = languageTranslationRepository.saveAndFlush(languageTranslation);

        // Get all the languageTranslationList where ket contains
        defaultLanguageTranslationFiltering("ket.contains=" + DEFAULT_KET, "ket.contains=" + UPDATED_KET);
    }

    @Test
    @Transactional
    void getAllLanguageTranslationsByKetNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLanguageTranslation = languageTranslationRepository.saveAndFlush(languageTranslation);

        // Get all the languageTranslationList where ket does not contain
        defaultLanguageTranslationFiltering("ket.doesNotContain=" + UPDATED_KET, "ket.doesNotContain=" + DEFAULT_KET);
    }

    @Test
    @Transactional
    void getAllLanguageTranslationsByKeyIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLanguageTranslation = languageTranslationRepository.saveAndFlush(languageTranslation);

        // Get all the languageTranslationList where key equals to
        defaultLanguageTranslationFiltering("key.equals=" + DEFAULT_KEY, "key.equals=" + UPDATED_KEY);
    }

    @Test
    @Transactional
    void getAllLanguageTranslationsByKeyIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLanguageTranslation = languageTranslationRepository.saveAndFlush(languageTranslation);

        // Get all the languageTranslationList where key in
        defaultLanguageTranslationFiltering("key.in=" + DEFAULT_KEY + "," + UPDATED_KEY, "key.in=" + UPDATED_KEY);
    }

    @Test
    @Transactional
    void getAllLanguageTranslationsByKeyIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLanguageTranslation = languageTranslationRepository.saveAndFlush(languageTranslation);

        // Get all the languageTranslationList where key is not null
        defaultLanguageTranslationFiltering("key.specified=true", "key.specified=false");
    }

    @Test
    @Transactional
    void getAllLanguageTranslationsByKeyContainsSomething() throws Exception {
        // Initialize the database
        insertedLanguageTranslation = languageTranslationRepository.saveAndFlush(languageTranslation);

        // Get all the languageTranslationList where key contains
        defaultLanguageTranslationFiltering("key.contains=" + DEFAULT_KEY, "key.contains=" + UPDATED_KEY);
    }

    @Test
    @Transactional
    void getAllLanguageTranslationsByKeyNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLanguageTranslation = languageTranslationRepository.saveAndFlush(languageTranslation);

        // Get all the languageTranslationList where key does not contain
        defaultLanguageTranslationFiltering("key.doesNotContain=" + UPDATED_KEY, "key.doesNotContain=" + DEFAULT_KEY);
    }

    @Test
    @Transactional
    void getAllLanguageTranslationsByZhIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLanguageTranslation = languageTranslationRepository.saveAndFlush(languageTranslation);

        // Get all the languageTranslationList where zh equals to
        defaultLanguageTranslationFiltering("zh.equals=" + DEFAULT_ZH, "zh.equals=" + UPDATED_ZH);
    }

    @Test
    @Transactional
    void getAllLanguageTranslationsByZhIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLanguageTranslation = languageTranslationRepository.saveAndFlush(languageTranslation);

        // Get all the languageTranslationList where zh in
        defaultLanguageTranslationFiltering("zh.in=" + DEFAULT_ZH + "," + UPDATED_ZH, "zh.in=" + UPDATED_ZH);
    }

    @Test
    @Transactional
    void getAllLanguageTranslationsByZhIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLanguageTranslation = languageTranslationRepository.saveAndFlush(languageTranslation);

        // Get all the languageTranslationList where zh is not null
        defaultLanguageTranslationFiltering("zh.specified=true", "zh.specified=false");
    }

    @Test
    @Transactional
    void getAllLanguageTranslationsByZhContainsSomething() throws Exception {
        // Initialize the database
        insertedLanguageTranslation = languageTranslationRepository.saveAndFlush(languageTranslation);

        // Get all the languageTranslationList where zh contains
        defaultLanguageTranslationFiltering("zh.contains=" + DEFAULT_ZH, "zh.contains=" + UPDATED_ZH);
    }

    @Test
    @Transactional
    void getAllLanguageTranslationsByZhNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLanguageTranslation = languageTranslationRepository.saveAndFlush(languageTranslation);

        // Get all the languageTranslationList where zh does not contain
        defaultLanguageTranslationFiltering("zh.doesNotContain=" + UPDATED_ZH, "zh.doesNotContain=" + DEFAULT_ZH);
    }

    @Test
    @Transactional
    void getAllLanguageTranslationsByEnIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedLanguageTranslation = languageTranslationRepository.saveAndFlush(languageTranslation);

        // Get all the languageTranslationList where en equals to
        defaultLanguageTranslationFiltering("en.equals=" + DEFAULT_EN, "en.equals=" + UPDATED_EN);
    }

    @Test
    @Transactional
    void getAllLanguageTranslationsByEnIsInShouldWork() throws Exception {
        // Initialize the database
        insertedLanguageTranslation = languageTranslationRepository.saveAndFlush(languageTranslation);

        // Get all the languageTranslationList where en in
        defaultLanguageTranslationFiltering("en.in=" + DEFAULT_EN + "," + UPDATED_EN, "en.in=" + UPDATED_EN);
    }

    @Test
    @Transactional
    void getAllLanguageTranslationsByEnIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedLanguageTranslation = languageTranslationRepository.saveAndFlush(languageTranslation);

        // Get all the languageTranslationList where en is not null
        defaultLanguageTranslationFiltering("en.specified=true", "en.specified=false");
    }

    @Test
    @Transactional
    void getAllLanguageTranslationsByEnContainsSomething() throws Exception {
        // Initialize the database
        insertedLanguageTranslation = languageTranslationRepository.saveAndFlush(languageTranslation);

        // Get all the languageTranslationList where en contains
        defaultLanguageTranslationFiltering("en.contains=" + DEFAULT_EN, "en.contains=" + UPDATED_EN);
    }

    @Test
    @Transactional
    void getAllLanguageTranslationsByEnNotContainsSomething() throws Exception {
        // Initialize the database
        insertedLanguageTranslation = languageTranslationRepository.saveAndFlush(languageTranslation);

        // Get all the languageTranslationList where en does not contain
        defaultLanguageTranslationFiltering("en.doesNotContain=" + UPDATED_EN, "en.doesNotContain=" + DEFAULT_EN);
    }

    private void defaultLanguageTranslationFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultLanguageTranslationShouldBeFound(shouldBeFound);
        defaultLanguageTranslationShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultLanguageTranslationShouldBeFound(String filter) throws Exception {
        restLanguageTranslationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(languageTranslation.getId().intValue())))
            .andExpect(jsonPath("$.[*].ket").value(hasItem(DEFAULT_KET)))
            .andExpect(jsonPath("$.[*].key").value(hasItem(DEFAULT_KEY)))
            .andExpect(jsonPath("$.[*].zh").value(hasItem(DEFAULT_ZH)))
            .andExpect(jsonPath("$.[*].en").value(hasItem(DEFAULT_EN)));

        // Check, that the count call also returns 1
        restLanguageTranslationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultLanguageTranslationShouldNotBeFound(String filter) throws Exception {
        restLanguageTranslationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restLanguageTranslationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingLanguageTranslation() throws Exception {
        // Get the languageTranslation
        restLanguageTranslationMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingLanguageTranslation() throws Exception {
        // Initialize the database
        insertedLanguageTranslation = languageTranslationRepository.saveAndFlush(languageTranslation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the languageTranslation
        LanguageTranslation updatedLanguageTranslation = languageTranslationRepository.findById(languageTranslation.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedLanguageTranslation are not directly saved in db
        em.detach(updatedLanguageTranslation);
        updatedLanguageTranslation.ket(UPDATED_KET).key(UPDATED_KEY).zh(UPDATED_ZH).en(UPDATED_EN);
        LanguageTranslationDTO languageTranslationDTO = languageTranslationMapper.toDto(updatedLanguageTranslation);

        restLanguageTranslationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, languageTranslationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(languageTranslationDTO))
            )
            .andExpect(status().isOk());

        // Validate the LanguageTranslation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedLanguageTranslationToMatchAllProperties(updatedLanguageTranslation);
    }

    @Test
    @Transactional
    void putNonExistingLanguageTranslation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        languageTranslation.setId(longCount.incrementAndGet());

        // Create the LanguageTranslation
        LanguageTranslationDTO languageTranslationDTO = languageTranslationMapper.toDto(languageTranslation);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restLanguageTranslationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, languageTranslationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(languageTranslationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LanguageTranslation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchLanguageTranslation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        languageTranslation.setId(longCount.incrementAndGet());

        // Create the LanguageTranslation
        LanguageTranslationDTO languageTranslationDTO = languageTranslationMapper.toDto(languageTranslation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLanguageTranslationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(languageTranslationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LanguageTranslation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamLanguageTranslation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        languageTranslation.setId(longCount.incrementAndGet());

        // Create the LanguageTranslation
        LanguageTranslationDTO languageTranslationDTO = languageTranslationMapper.toDto(languageTranslation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLanguageTranslationMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(languageTranslationDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the LanguageTranslation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateLanguageTranslationWithPatch() throws Exception {
        // Initialize the database
        insertedLanguageTranslation = languageTranslationRepository.saveAndFlush(languageTranslation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the languageTranslation using partial update
        LanguageTranslation partialUpdatedLanguageTranslation = new LanguageTranslation();
        partialUpdatedLanguageTranslation.setId(languageTranslation.getId());

        restLanguageTranslationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedLanguageTranslation.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedLanguageTranslation))
            )
            .andExpect(status().isOk());

        // Validate the LanguageTranslation in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertLanguageTranslationUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedLanguageTranslation, languageTranslation),
            getPersistedLanguageTranslation(languageTranslation)
        );
    }

    @Test
    @Transactional
    void fullUpdateLanguageTranslationWithPatch() throws Exception {
        // Initialize the database
        insertedLanguageTranslation = languageTranslationRepository.saveAndFlush(languageTranslation);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the languageTranslation using partial update
        LanguageTranslation partialUpdatedLanguageTranslation = new LanguageTranslation();
        partialUpdatedLanguageTranslation.setId(languageTranslation.getId());

        partialUpdatedLanguageTranslation.ket(UPDATED_KET).key(UPDATED_KEY).zh(UPDATED_ZH).en(UPDATED_EN);

        restLanguageTranslationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedLanguageTranslation.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedLanguageTranslation))
            )
            .andExpect(status().isOk());

        // Validate the LanguageTranslation in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertLanguageTranslationUpdatableFieldsEquals(
            partialUpdatedLanguageTranslation,
            getPersistedLanguageTranslation(partialUpdatedLanguageTranslation)
        );
    }

    @Test
    @Transactional
    void patchNonExistingLanguageTranslation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        languageTranslation.setId(longCount.incrementAndGet());

        // Create the LanguageTranslation
        LanguageTranslationDTO languageTranslationDTO = languageTranslationMapper.toDto(languageTranslation);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restLanguageTranslationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, languageTranslationDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(languageTranslationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LanguageTranslation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchLanguageTranslation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        languageTranslation.setId(longCount.incrementAndGet());

        // Create the LanguageTranslation
        LanguageTranslationDTO languageTranslationDTO = languageTranslationMapper.toDto(languageTranslation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLanguageTranslationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(languageTranslationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the LanguageTranslation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamLanguageTranslation() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        languageTranslation.setId(longCount.incrementAndGet());

        // Create the LanguageTranslation
        LanguageTranslationDTO languageTranslationDTO = languageTranslationMapper.toDto(languageTranslation);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restLanguageTranslationMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(languageTranslationDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the LanguageTranslation in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteLanguageTranslation() throws Exception {
        // Initialize the database
        insertedLanguageTranslation = languageTranslationRepository.saveAndFlush(languageTranslation);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the languageTranslation
        restLanguageTranslationMockMvc
            .perform(delete(ENTITY_API_URL_ID, languageTranslation.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return languageTranslationRepository.count();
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

    protected LanguageTranslation getPersistedLanguageTranslation(LanguageTranslation languageTranslation) {
        return languageTranslationRepository.findById(languageTranslation.getId()).orElseThrow();
    }

    protected void assertPersistedLanguageTranslationToMatchAllProperties(LanguageTranslation expectedLanguageTranslation) {
        assertLanguageTranslationAllPropertiesEquals(
            expectedLanguageTranslation,
            getPersistedLanguageTranslation(expectedLanguageTranslation)
        );
    }

    protected void assertPersistedLanguageTranslationToMatchUpdatableProperties(LanguageTranslation expectedLanguageTranslation) {
        assertLanguageTranslationAllUpdatablePropertiesEquals(
            expectedLanguageTranslation,
            getPersistedLanguageTranslation(expectedLanguageTranslation)
        );
    }
}
