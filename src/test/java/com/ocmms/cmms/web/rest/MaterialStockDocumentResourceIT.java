package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.MaterialStockDocumentAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.MaterialStockDocument;
import com.ocmms.cmms.repository.MaterialStockDocumentRepository;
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
 * Integration tests for the {@link MaterialStockDocumentResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class MaterialStockDocumentResourceIT {

    private static final String DEFAULT_KIND = "AAAAAAAAAA";
    private static final String UPDATED_KIND = "BBBBBBBBBB";

    private static final String DEFAULT_STATUS = "AAAAAAAAAA";
    private static final String UPDATED_STATUS = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/material-stock-documents";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MaterialStockDocumentRepository materialStockDocumentRepository;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMaterialStockDocumentMockMvc;

    private MaterialStockDocument materialStockDocument;

    private MaterialStockDocument insertedMaterialStockDocument;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialStockDocument createEntity() {
        return new MaterialStockDocument().kind(DEFAULT_KIND).status(DEFAULT_STATUS);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaterialStockDocument createUpdatedEntity() {
        return new MaterialStockDocument().kind(UPDATED_KIND).status(UPDATED_STATUS);
    }

    @BeforeEach
    void initTest() {
        materialStockDocument = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMaterialStockDocument != null) {
            materialStockDocumentRepository.delete(insertedMaterialStockDocument);
            insertedMaterialStockDocument = null;
        }
    }

    @Test
    @Transactional
    void createMaterialStockDocument() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MaterialStockDocument
        var returnedMaterialStockDocument = om.readValue(
            restMaterialStockDocumentMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialStockDocument)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MaterialStockDocument.class
        );

        // Validate the MaterialStockDocument in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertMaterialStockDocumentUpdatableFieldsEquals(
            returnedMaterialStockDocument,
            getPersistedMaterialStockDocument(returnedMaterialStockDocument)
        );

        insertedMaterialStockDocument = returnedMaterialStockDocument;
    }

    @Test
    @Transactional
    void createMaterialStockDocumentWithExistingId() throws Exception {
        // Create the MaterialStockDocument with an existing ID
        materialStockDocument.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMaterialStockDocumentMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialStockDocument)))
            .andExpect(status().isBadRequest());

        // Validate the MaterialStockDocument in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkKindIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        materialStockDocument.setKind(null);

        // Create the MaterialStockDocument, which fails.

        restMaterialStockDocumentMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialStockDocument)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        materialStockDocument.setStatus(null);

        // Create the MaterialStockDocument, which fails.

        restMaterialStockDocumentMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialStockDocument)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllMaterialStockDocuments() throws Exception {
        // Initialize the database
        insertedMaterialStockDocument = materialStockDocumentRepository.saveAndFlush(materialStockDocument);

        // Get all the materialStockDocumentList
        restMaterialStockDocumentMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(materialStockDocument.getId().intValue())))
            .andExpect(jsonPath("$.[*].kind").value(hasItem(DEFAULT_KIND)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS)));
    }

    @Test
    @Transactional
    void getMaterialStockDocument() throws Exception {
        // Initialize the database
        insertedMaterialStockDocument = materialStockDocumentRepository.saveAndFlush(materialStockDocument);

        // Get the materialStockDocument
        restMaterialStockDocumentMockMvc
            .perform(get(ENTITY_API_URL_ID, materialStockDocument.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(materialStockDocument.getId().intValue()))
            .andExpect(jsonPath("$.kind").value(DEFAULT_KIND))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS));
    }

    @Test
    @Transactional
    void getNonExistingMaterialStockDocument() throws Exception {
        // Get the materialStockDocument
        restMaterialStockDocumentMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMaterialStockDocument() throws Exception {
        // Initialize the database
        insertedMaterialStockDocument = materialStockDocumentRepository.saveAndFlush(materialStockDocument);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialStockDocument
        MaterialStockDocument updatedMaterialStockDocument = materialStockDocumentRepository
            .findById(materialStockDocument.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedMaterialStockDocument are not directly saved in db
        em.detach(updatedMaterialStockDocument);
        updatedMaterialStockDocument.kind(UPDATED_KIND).status(UPDATED_STATUS);

        restMaterialStockDocumentMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedMaterialStockDocument.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedMaterialStockDocument))
            )
            .andExpect(status().isOk());

        // Validate the MaterialStockDocument in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMaterialStockDocumentToMatchAllProperties(updatedMaterialStockDocument);
    }

    @Test
    @Transactional
    void putNonExistingMaterialStockDocument() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialStockDocument.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialStockDocumentMockMvc
            .perform(
                put(ENTITY_API_URL_ID, materialStockDocument.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialStockDocument))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialStockDocument in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMaterialStockDocument() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialStockDocument.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialStockDocumentMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(materialStockDocument))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialStockDocument in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMaterialStockDocument() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialStockDocument.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialStockDocumentMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(materialStockDocument)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialStockDocument in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMaterialStockDocumentWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialStockDocument = materialStockDocumentRepository.saveAndFlush(materialStockDocument);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialStockDocument using partial update
        MaterialStockDocument partialUpdatedMaterialStockDocument = new MaterialStockDocument();
        partialUpdatedMaterialStockDocument.setId(materialStockDocument.getId());

        restMaterialStockDocumentMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialStockDocument.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialStockDocument))
            )
            .andExpect(status().isOk());

        // Validate the MaterialStockDocument in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialStockDocumentUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMaterialStockDocument, materialStockDocument),
            getPersistedMaterialStockDocument(materialStockDocument)
        );
    }

    @Test
    @Transactional
    void fullUpdateMaterialStockDocumentWithPatch() throws Exception {
        // Initialize the database
        insertedMaterialStockDocument = materialStockDocumentRepository.saveAndFlush(materialStockDocument);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the materialStockDocument using partial update
        MaterialStockDocument partialUpdatedMaterialStockDocument = new MaterialStockDocument();
        partialUpdatedMaterialStockDocument.setId(materialStockDocument.getId());

        partialUpdatedMaterialStockDocument.kind(UPDATED_KIND).status(UPDATED_STATUS);

        restMaterialStockDocumentMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaterialStockDocument.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaterialStockDocument))
            )
            .andExpect(status().isOk());

        // Validate the MaterialStockDocument in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaterialStockDocumentUpdatableFieldsEquals(
            partialUpdatedMaterialStockDocument,
            getPersistedMaterialStockDocument(partialUpdatedMaterialStockDocument)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMaterialStockDocument() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialStockDocument.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaterialStockDocumentMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, materialStockDocument.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialStockDocument))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialStockDocument in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMaterialStockDocument() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialStockDocument.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialStockDocumentMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(materialStockDocument))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaterialStockDocument in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMaterialStockDocument() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        materialStockDocument.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaterialStockDocumentMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(materialStockDocument)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaterialStockDocument in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMaterialStockDocument() throws Exception {
        // Initialize the database
        insertedMaterialStockDocument = materialStockDocumentRepository.saveAndFlush(materialStockDocument);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the materialStockDocument
        restMaterialStockDocumentMockMvc
            .perform(delete(ENTITY_API_URL_ID, materialStockDocument.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return materialStockDocumentRepository.count();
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

    protected MaterialStockDocument getPersistedMaterialStockDocument(MaterialStockDocument materialStockDocument) {
        return materialStockDocumentRepository.findById(materialStockDocument.getId()).orElseThrow();
    }

    protected void assertPersistedMaterialStockDocumentToMatchAllProperties(MaterialStockDocument expectedMaterialStockDocument) {
        assertMaterialStockDocumentAllPropertiesEquals(
            expectedMaterialStockDocument,
            getPersistedMaterialStockDocument(expectedMaterialStockDocument)
        );
    }

    protected void assertPersistedMaterialStockDocumentToMatchUpdatableProperties(MaterialStockDocument expectedMaterialStockDocument) {
        assertMaterialStockDocumentAllUpdatablePropertiesEquals(
            expectedMaterialStockDocument,
            getPersistedMaterialStockDocument(expectedMaterialStockDocument)
        );
    }
}
