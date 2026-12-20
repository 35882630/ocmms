package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.DocumentAccessAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.Document;
import com.ocmms.cmms.domain.DocumentAccess;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.enumeration.AccessPermission;
import com.ocmms.cmms.repository.DocumentAccessRepository;
import com.ocmms.cmms.service.DocumentAccessService;
import com.ocmms.cmms.service.dto.DocumentAccessDTO;
import com.ocmms.cmms.service.mapper.DocumentAccessMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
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
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link DocumentAccessResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class DocumentAccessResourceIT {

    private static final AccessPermission DEFAULT_PERMISSION = AccessPermission.READ;
    private static final AccessPermission UPDATED_PERMISSION = AccessPermission.EDIT;

    private static final ZonedDateTime DEFAULT_GRANTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_GRANTED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/document-accesses";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private DocumentAccessRepository documentAccessRepository;

    @Mock
    private DocumentAccessRepository documentAccessRepositoryMock;

    @Autowired
    private DocumentAccessMapper documentAccessMapper;

    @Mock
    private DocumentAccessService documentAccessServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restDocumentAccessMockMvc;

    private DocumentAccess documentAccess;

    private DocumentAccess insertedDocumentAccess;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DocumentAccess createEntity(EntityManager em) {
        DocumentAccess documentAccess = new DocumentAccess()
            .permission(DEFAULT_PERMISSION)
            .grantedAt(DEFAULT_GRANTED_AT)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
        // Add required entity
        Document document;
        if (TestUtil.findAll(em, Document.class).isEmpty()) {
            document = DocumentResourceIT.createEntity(em);
            em.persist(document);
            em.flush();
        } else {
            document = TestUtil.findAll(em, Document.class).getFirst();
        }
        documentAccess.setDocument(document);
        // Add required entity
        OrganizationMember organizationMember;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            organizationMember = OrganizationMemberResourceIT.createEntity();
            em.persist(organizationMember);
            em.flush();
        } else {
            organizationMember = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        documentAccess.setMember(organizationMember);
        return documentAccess;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DocumentAccess createUpdatedEntity(EntityManager em) {
        DocumentAccess updatedDocumentAccess = new DocumentAccess()
            .permission(UPDATED_PERMISSION)
            .grantedAt(UPDATED_GRANTED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        // Add required entity
        Document document;
        if (TestUtil.findAll(em, Document.class).isEmpty()) {
            document = DocumentResourceIT.createUpdatedEntity(em);
            em.persist(document);
            em.flush();
        } else {
            document = TestUtil.findAll(em, Document.class).getFirst();
        }
        updatedDocumentAccess.setDocument(document);
        // Add required entity
        OrganizationMember organizationMember;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            organizationMember = OrganizationMemberResourceIT.createUpdatedEntity();
            em.persist(organizationMember);
            em.flush();
        } else {
            organizationMember = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        updatedDocumentAccess.setMember(organizationMember);
        return updatedDocumentAccess;
    }

    @BeforeEach
    void initTest() {
        documentAccess = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedDocumentAccess != null) {
            documentAccessRepository.delete(insertedDocumentAccess);
            insertedDocumentAccess = null;
        }
    }

    @Test
    @Transactional
    void createDocumentAccess() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the DocumentAccess
        DocumentAccessDTO documentAccessDTO = documentAccessMapper.toDto(documentAccess);
        var returnedDocumentAccessDTO = om.readValue(
            restDocumentAccessMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(documentAccessDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            DocumentAccessDTO.class
        );

        // Validate the DocumentAccess in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedDocumentAccess = documentAccessMapper.toEntity(returnedDocumentAccessDTO);
        assertDocumentAccessUpdatableFieldsEquals(returnedDocumentAccess, getPersistedDocumentAccess(returnedDocumentAccess));

        insertedDocumentAccess = returnedDocumentAccess;
    }

    @Test
    @Transactional
    void createDocumentAccessWithExistingId() throws Exception {
        // Create the DocumentAccess with an existing ID
        documentAccess.setId(1L);
        DocumentAccessDTO documentAccessDTO = documentAccessMapper.toDto(documentAccess);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restDocumentAccessMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(documentAccessDTO)))
            .andExpect(status().isBadRequest());

        // Validate the DocumentAccess in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkPermissionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        documentAccess.setPermission(null);

        // Create the DocumentAccess, which fails.
        DocumentAccessDTO documentAccessDTO = documentAccessMapper.toDto(documentAccess);

        restDocumentAccessMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(documentAccessDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkGrantedAtIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        documentAccess.setGrantedAt(null);

        // Create the DocumentAccess, which fails.
        DocumentAccessDTO documentAccessDTO = documentAccessMapper.toDto(documentAccess);

        restDocumentAccessMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(documentAccessDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllDocumentAccesses() throws Exception {
        // Initialize the database
        insertedDocumentAccess = documentAccessRepository.saveAndFlush(documentAccess);

        // Get all the documentAccessList
        restDocumentAccessMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(documentAccess.getId().intValue())))
            .andExpect(jsonPath("$.[*].permission").value(hasItem(DEFAULT_PERMISSION.toString())))
            .andExpect(jsonPath("$.[*].grantedAt").value(hasItem(sameInstant(DEFAULT_GRANTED_AT))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllDocumentAccessesWithEagerRelationshipsIsEnabled() throws Exception {
        when(documentAccessServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restDocumentAccessMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(documentAccessServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllDocumentAccessesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(documentAccessServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restDocumentAccessMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(documentAccessRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getDocumentAccess() throws Exception {
        // Initialize the database
        insertedDocumentAccess = documentAccessRepository.saveAndFlush(documentAccess);

        // Get the documentAccess
        restDocumentAccessMockMvc
            .perform(get(ENTITY_API_URL_ID, documentAccess.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(documentAccess.getId().intValue()))
            .andExpect(jsonPath("$.permission").value(DEFAULT_PERMISSION.toString()))
            .andExpect(jsonPath("$.grantedAt").value(sameInstant(DEFAULT_GRANTED_AT)))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getNonExistingDocumentAccess() throws Exception {
        // Get the documentAccess
        restDocumentAccessMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingDocumentAccess() throws Exception {
        // Initialize the database
        insertedDocumentAccess = documentAccessRepository.saveAndFlush(documentAccess);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the documentAccess
        DocumentAccess updatedDocumentAccess = documentAccessRepository.findById(documentAccess.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedDocumentAccess are not directly saved in db
        em.detach(updatedDocumentAccess);
        updatedDocumentAccess
            .permission(UPDATED_PERMISSION)
            .grantedAt(UPDATED_GRANTED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        DocumentAccessDTO documentAccessDTO = documentAccessMapper.toDto(updatedDocumentAccess);

        restDocumentAccessMockMvc
            .perform(
                put(ENTITY_API_URL_ID, documentAccessDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(documentAccessDTO))
            )
            .andExpect(status().isOk());

        // Validate the DocumentAccess in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedDocumentAccessToMatchAllProperties(updatedDocumentAccess);
    }

    @Test
    @Transactional
    void putNonExistingDocumentAccess() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        documentAccess.setId(longCount.incrementAndGet());

        // Create the DocumentAccess
        DocumentAccessDTO documentAccessDTO = documentAccessMapper.toDto(documentAccess);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDocumentAccessMockMvc
            .perform(
                put(ENTITY_API_URL_ID, documentAccessDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(documentAccessDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DocumentAccess in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchDocumentAccess() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        documentAccess.setId(longCount.incrementAndGet());

        // Create the DocumentAccess
        DocumentAccessDTO documentAccessDTO = documentAccessMapper.toDto(documentAccess);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDocumentAccessMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(documentAccessDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DocumentAccess in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamDocumentAccess() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        documentAccess.setId(longCount.incrementAndGet());

        // Create the DocumentAccess
        DocumentAccessDTO documentAccessDTO = documentAccessMapper.toDto(documentAccess);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDocumentAccessMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(documentAccessDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DocumentAccess in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateDocumentAccessWithPatch() throws Exception {
        // Initialize the database
        insertedDocumentAccess = documentAccessRepository.saveAndFlush(documentAccess);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the documentAccess using partial update
        DocumentAccess partialUpdatedDocumentAccess = new DocumentAccess();
        partialUpdatedDocumentAccess.setId(documentAccess.getId());

        partialUpdatedDocumentAccess
            .grantedAt(UPDATED_GRANTED_AT)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restDocumentAccessMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDocumentAccess.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDocumentAccess))
            )
            .andExpect(status().isOk());

        // Validate the DocumentAccess in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDocumentAccessUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedDocumentAccess, documentAccess),
            getPersistedDocumentAccess(documentAccess)
        );
    }

    @Test
    @Transactional
    void fullUpdateDocumentAccessWithPatch() throws Exception {
        // Initialize the database
        insertedDocumentAccess = documentAccessRepository.saveAndFlush(documentAccess);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the documentAccess using partial update
        DocumentAccess partialUpdatedDocumentAccess = new DocumentAccess();
        partialUpdatedDocumentAccess.setId(documentAccess.getId());

        partialUpdatedDocumentAccess
            .permission(UPDATED_PERMISSION)
            .grantedAt(UPDATED_GRANTED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restDocumentAccessMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDocumentAccess.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDocumentAccess))
            )
            .andExpect(status().isOk());

        // Validate the DocumentAccess in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDocumentAccessUpdatableFieldsEquals(partialUpdatedDocumentAccess, getPersistedDocumentAccess(partialUpdatedDocumentAccess));
    }

    @Test
    @Transactional
    void patchNonExistingDocumentAccess() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        documentAccess.setId(longCount.incrementAndGet());

        // Create the DocumentAccess
        DocumentAccessDTO documentAccessDTO = documentAccessMapper.toDto(documentAccess);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDocumentAccessMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, documentAccessDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(documentAccessDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DocumentAccess in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchDocumentAccess() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        documentAccess.setId(longCount.incrementAndGet());

        // Create the DocumentAccess
        DocumentAccessDTO documentAccessDTO = documentAccessMapper.toDto(documentAccess);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDocumentAccessMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(documentAccessDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DocumentAccess in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamDocumentAccess() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        documentAccess.setId(longCount.incrementAndGet());

        // Create the DocumentAccess
        DocumentAccessDTO documentAccessDTO = documentAccessMapper.toDto(documentAccess);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDocumentAccessMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(documentAccessDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DocumentAccess in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteDocumentAccess() throws Exception {
        // Initialize the database
        insertedDocumentAccess = documentAccessRepository.saveAndFlush(documentAccess);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the documentAccess
        restDocumentAccessMockMvc
            .perform(delete(ENTITY_API_URL_ID, documentAccess.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return documentAccessRepository.count();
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

    protected DocumentAccess getPersistedDocumentAccess(DocumentAccess documentAccess) {
        return documentAccessRepository.findById(documentAccess.getId()).orElseThrow();
    }

    protected void assertPersistedDocumentAccessToMatchAllProperties(DocumentAccess expectedDocumentAccess) {
        assertDocumentAccessAllPropertiesEquals(expectedDocumentAccess, getPersistedDocumentAccess(expectedDocumentAccess));
    }

    protected void assertPersistedDocumentAccessToMatchUpdatableProperties(DocumentAccess expectedDocumentAccess) {
        assertDocumentAccessAllUpdatablePropertiesEquals(expectedDocumentAccess, getPersistedDocumentAccess(expectedDocumentAccess));
    }
}
