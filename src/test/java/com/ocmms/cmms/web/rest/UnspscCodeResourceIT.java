package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.UnspscCodeAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.UnspscCode;
import com.ocmms.cmms.repository.UnspscCodeRepository;
import com.ocmms.cmms.service.dto.UnspscCodeDTO;
import com.ocmms.cmms.service.mapper.UnspscCodeMapper;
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
 * Integration tests for the {@link UnspscCodeResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class UnspscCodeResourceIT {

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_CHINESE_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_CHINESE_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_ENGLISH_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_ENGLISH_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_MEMO = "AAAAAAAAAA";
    private static final String UPDATED_MEMO = "BBBBBBBBBB";

    private static final Boolean DEFAULT_ROOT = false;
    private static final Boolean UPDATED_ROOT = true;

    private static final String ENTITY_API_URL = "/api/unspsc-codes";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private UnspscCodeRepository unspscCodeRepository;

    @Autowired
    private UnspscCodeMapper unspscCodeMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restUnspscCodeMockMvc;

    private UnspscCode unspscCode;

    private UnspscCode insertedUnspscCode;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static UnspscCode createEntity() {
        return new UnspscCode()
            .code(DEFAULT_CODE)
            .chineseDescription(DEFAULT_CHINESE_DESCRIPTION)
            .englishDescription(DEFAULT_ENGLISH_DESCRIPTION)
            .memo(DEFAULT_MEMO)
            .root(DEFAULT_ROOT);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static UnspscCode createUpdatedEntity() {
        return new UnspscCode()
            .code(UPDATED_CODE)
            .chineseDescription(UPDATED_CHINESE_DESCRIPTION)
            .englishDescription(UPDATED_ENGLISH_DESCRIPTION)
            .memo(UPDATED_MEMO)
            .root(UPDATED_ROOT);
    }

    @BeforeEach
    void initTest() {
        unspscCode = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedUnspscCode != null) {
            unspscCodeRepository.delete(insertedUnspscCode);
            insertedUnspscCode = null;
        }
    }

    @Test
    @Transactional
    void createUnspscCode() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the UnspscCode
        UnspscCodeDTO unspscCodeDTO = unspscCodeMapper.toDto(unspscCode);
        var returnedUnspscCodeDTO = om.readValue(
            restUnspscCodeMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(unspscCodeDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            UnspscCodeDTO.class
        );

        // Validate the UnspscCode in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedUnspscCode = unspscCodeMapper.toEntity(returnedUnspscCodeDTO);
        assertUnspscCodeUpdatableFieldsEquals(returnedUnspscCode, getPersistedUnspscCode(returnedUnspscCode));

        insertedUnspscCode = returnedUnspscCode;
    }

    @Test
    @Transactional
    void createUnspscCodeWithExistingId() throws Exception {
        // Create the UnspscCode with an existing ID
        unspscCode.setId(1L);
        UnspscCodeDTO unspscCodeDTO = unspscCodeMapper.toDto(unspscCode);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restUnspscCodeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(unspscCodeDTO)))
            .andExpect(status().isBadRequest());

        // Validate the UnspscCode in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllUnspscCodes() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        // Get all the unspscCodeList
        restUnspscCodeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(unspscCode.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].chineseDescription").value(hasItem(DEFAULT_CHINESE_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].englishDescription").value(hasItem(DEFAULT_ENGLISH_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].root").value(hasItem(DEFAULT_ROOT)));
    }

    @Test
    @Transactional
    void getUnspscCode() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        // Get the unspscCode
        restUnspscCodeMockMvc
            .perform(get(ENTITY_API_URL_ID, unspscCode.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(unspscCode.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.chineseDescription").value(DEFAULT_CHINESE_DESCRIPTION))
            .andExpect(jsonPath("$.englishDescription").value(DEFAULT_ENGLISH_DESCRIPTION))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.root").value(DEFAULT_ROOT));
    }

    @Test
    @Transactional
    void getUnspscCodesByIdFiltering() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        Long id = unspscCode.getId();

        defaultUnspscCodeFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultUnspscCodeFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultUnspscCodeFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllUnspscCodesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        // Get all the unspscCodeList where code equals to
        defaultUnspscCodeFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllUnspscCodesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        // Get all the unspscCodeList where code in
        defaultUnspscCodeFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllUnspscCodesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        // Get all the unspscCodeList where code is not null
        defaultUnspscCodeFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllUnspscCodesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        // Get all the unspscCodeList where code contains
        defaultUnspscCodeFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllUnspscCodesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        // Get all the unspscCodeList where code does not contain
        defaultUnspscCodeFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllUnspscCodesByChineseDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        // Get all the unspscCodeList where chineseDescription equals to
        defaultUnspscCodeFiltering(
            "chineseDescription.equals=" + DEFAULT_CHINESE_DESCRIPTION,
            "chineseDescription.equals=" + UPDATED_CHINESE_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllUnspscCodesByChineseDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        // Get all the unspscCodeList where chineseDescription in
        defaultUnspscCodeFiltering(
            "chineseDescription.in=" + DEFAULT_CHINESE_DESCRIPTION + "," + UPDATED_CHINESE_DESCRIPTION,
            "chineseDescription.in=" + UPDATED_CHINESE_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllUnspscCodesByChineseDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        // Get all the unspscCodeList where chineseDescription is not null
        defaultUnspscCodeFiltering("chineseDescription.specified=true", "chineseDescription.specified=false");
    }

    @Test
    @Transactional
    void getAllUnspscCodesByChineseDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        // Get all the unspscCodeList where chineseDescription contains
        defaultUnspscCodeFiltering(
            "chineseDescription.contains=" + DEFAULT_CHINESE_DESCRIPTION,
            "chineseDescription.contains=" + UPDATED_CHINESE_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllUnspscCodesByChineseDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        // Get all the unspscCodeList where chineseDescription does not contain
        defaultUnspscCodeFiltering(
            "chineseDescription.doesNotContain=" + UPDATED_CHINESE_DESCRIPTION,
            "chineseDescription.doesNotContain=" + DEFAULT_CHINESE_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllUnspscCodesByEnglishDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        // Get all the unspscCodeList where englishDescription equals to
        defaultUnspscCodeFiltering(
            "englishDescription.equals=" + DEFAULT_ENGLISH_DESCRIPTION,
            "englishDescription.equals=" + UPDATED_ENGLISH_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllUnspscCodesByEnglishDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        // Get all the unspscCodeList where englishDescription in
        defaultUnspscCodeFiltering(
            "englishDescription.in=" + DEFAULT_ENGLISH_DESCRIPTION + "," + UPDATED_ENGLISH_DESCRIPTION,
            "englishDescription.in=" + UPDATED_ENGLISH_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllUnspscCodesByEnglishDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        // Get all the unspscCodeList where englishDescription is not null
        defaultUnspscCodeFiltering("englishDescription.specified=true", "englishDescription.specified=false");
    }

    @Test
    @Transactional
    void getAllUnspscCodesByEnglishDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        // Get all the unspscCodeList where englishDescription contains
        defaultUnspscCodeFiltering(
            "englishDescription.contains=" + DEFAULT_ENGLISH_DESCRIPTION,
            "englishDescription.contains=" + UPDATED_ENGLISH_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllUnspscCodesByEnglishDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        // Get all the unspscCodeList where englishDescription does not contain
        defaultUnspscCodeFiltering(
            "englishDescription.doesNotContain=" + UPDATED_ENGLISH_DESCRIPTION,
            "englishDescription.doesNotContain=" + DEFAULT_ENGLISH_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllUnspscCodesByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        // Get all the unspscCodeList where memo equals to
        defaultUnspscCodeFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllUnspscCodesByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        // Get all the unspscCodeList where memo in
        defaultUnspscCodeFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllUnspscCodesByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        // Get all the unspscCodeList where memo is not null
        defaultUnspscCodeFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllUnspscCodesByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        // Get all the unspscCodeList where memo contains
        defaultUnspscCodeFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllUnspscCodesByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        // Get all the unspscCodeList where memo does not contain
        defaultUnspscCodeFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllUnspscCodesByRootIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        // Get all the unspscCodeList where root equals to
        defaultUnspscCodeFiltering("root.equals=" + DEFAULT_ROOT, "root.equals=" + UPDATED_ROOT);
    }

    @Test
    @Transactional
    void getAllUnspscCodesByRootIsInShouldWork() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        // Get all the unspscCodeList where root in
        defaultUnspscCodeFiltering("root.in=" + DEFAULT_ROOT + "," + UPDATED_ROOT, "root.in=" + UPDATED_ROOT);
    }

    @Test
    @Transactional
    void getAllUnspscCodesByRootIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        // Get all the unspscCodeList where root is not null
        defaultUnspscCodeFiltering("root.specified=true", "root.specified=false");
    }

    private void defaultUnspscCodeFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultUnspscCodeShouldBeFound(shouldBeFound);
        defaultUnspscCodeShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultUnspscCodeShouldBeFound(String filter) throws Exception {
        restUnspscCodeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(unspscCode.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].chineseDescription").value(hasItem(DEFAULT_CHINESE_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].englishDescription").value(hasItem(DEFAULT_ENGLISH_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].root").value(hasItem(DEFAULT_ROOT)));

        // Check, that the count call also returns 1
        restUnspscCodeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultUnspscCodeShouldNotBeFound(String filter) throws Exception {
        restUnspscCodeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restUnspscCodeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingUnspscCode() throws Exception {
        // Get the unspscCode
        restUnspscCodeMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingUnspscCode() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the unspscCode
        UnspscCode updatedUnspscCode = unspscCodeRepository.findById(unspscCode.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedUnspscCode are not directly saved in db
        em.detach(updatedUnspscCode);
        updatedUnspscCode
            .code(UPDATED_CODE)
            .chineseDescription(UPDATED_CHINESE_DESCRIPTION)
            .englishDescription(UPDATED_ENGLISH_DESCRIPTION)
            .memo(UPDATED_MEMO)
            .root(UPDATED_ROOT);
        UnspscCodeDTO unspscCodeDTO = unspscCodeMapper.toDto(updatedUnspscCode);

        restUnspscCodeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, unspscCodeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(unspscCodeDTO))
            )
            .andExpect(status().isOk());

        // Validate the UnspscCode in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedUnspscCodeToMatchAllProperties(updatedUnspscCode);
    }

    @Test
    @Transactional
    void putNonExistingUnspscCode() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        unspscCode.setId(longCount.incrementAndGet());

        // Create the UnspscCode
        UnspscCodeDTO unspscCodeDTO = unspscCodeMapper.toDto(unspscCode);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restUnspscCodeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, unspscCodeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(unspscCodeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the UnspscCode in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchUnspscCode() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        unspscCode.setId(longCount.incrementAndGet());

        // Create the UnspscCode
        UnspscCodeDTO unspscCodeDTO = unspscCodeMapper.toDto(unspscCode);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restUnspscCodeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(unspscCodeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the UnspscCode in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamUnspscCode() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        unspscCode.setId(longCount.incrementAndGet());

        // Create the UnspscCode
        UnspscCodeDTO unspscCodeDTO = unspscCodeMapper.toDto(unspscCode);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restUnspscCodeMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(unspscCodeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the UnspscCode in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateUnspscCodeWithPatch() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the unspscCode using partial update
        UnspscCode partialUpdatedUnspscCode = new UnspscCode();
        partialUpdatedUnspscCode.setId(unspscCode.getId());

        partialUpdatedUnspscCode.root(UPDATED_ROOT);

        restUnspscCodeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedUnspscCode.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedUnspscCode))
            )
            .andExpect(status().isOk());

        // Validate the UnspscCode in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertUnspscCodeUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedUnspscCode, unspscCode),
            getPersistedUnspscCode(unspscCode)
        );
    }

    @Test
    @Transactional
    void fullUpdateUnspscCodeWithPatch() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the unspscCode using partial update
        UnspscCode partialUpdatedUnspscCode = new UnspscCode();
        partialUpdatedUnspscCode.setId(unspscCode.getId());

        partialUpdatedUnspscCode
            .code(UPDATED_CODE)
            .chineseDescription(UPDATED_CHINESE_DESCRIPTION)
            .englishDescription(UPDATED_ENGLISH_DESCRIPTION)
            .memo(UPDATED_MEMO)
            .root(UPDATED_ROOT);

        restUnspscCodeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedUnspscCode.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedUnspscCode))
            )
            .andExpect(status().isOk());

        // Validate the UnspscCode in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertUnspscCodeUpdatableFieldsEquals(partialUpdatedUnspscCode, getPersistedUnspscCode(partialUpdatedUnspscCode));
    }

    @Test
    @Transactional
    void patchNonExistingUnspscCode() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        unspscCode.setId(longCount.incrementAndGet());

        // Create the UnspscCode
        UnspscCodeDTO unspscCodeDTO = unspscCodeMapper.toDto(unspscCode);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restUnspscCodeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, unspscCodeDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(unspscCodeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the UnspscCode in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchUnspscCode() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        unspscCode.setId(longCount.incrementAndGet());

        // Create the UnspscCode
        UnspscCodeDTO unspscCodeDTO = unspscCodeMapper.toDto(unspscCode);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restUnspscCodeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(unspscCodeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the UnspscCode in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamUnspscCode() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        unspscCode.setId(longCount.incrementAndGet());

        // Create the UnspscCode
        UnspscCodeDTO unspscCodeDTO = unspscCodeMapper.toDto(unspscCode);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restUnspscCodeMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(unspscCodeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the UnspscCode in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteUnspscCode() throws Exception {
        // Initialize the database
        insertedUnspscCode = unspscCodeRepository.saveAndFlush(unspscCode);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the unspscCode
        restUnspscCodeMockMvc
            .perform(delete(ENTITY_API_URL_ID, unspscCode.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return unspscCodeRepository.count();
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

    protected UnspscCode getPersistedUnspscCode(UnspscCode unspscCode) {
        return unspscCodeRepository.findById(unspscCode.getId()).orElseThrow();
    }

    protected void assertPersistedUnspscCodeToMatchAllProperties(UnspscCode expectedUnspscCode) {
        assertUnspscCodeAllPropertiesEquals(expectedUnspscCode, getPersistedUnspscCode(expectedUnspscCode));
    }

    protected void assertPersistedUnspscCodeToMatchUpdatableProperties(UnspscCode expectedUnspscCode) {
        assertUnspscCodeAllUpdatablePropertiesEquals(expectedUnspscCode, getPersistedUnspscCode(expectedUnspscCode));
    }
}
