package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.DocumentChangeAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.Document;
import com.ocmms.cmms.domain.DocumentChange;
import com.ocmms.cmms.domain.DocumentVersion;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.enumeration.DocumentChangeType;
import com.ocmms.cmms.repository.DocumentChangeRepository;
import com.ocmms.cmms.service.DocumentChangeService;
import com.ocmms.cmms.service.dto.DocumentChangeDTO;
import com.ocmms.cmms.service.mapper.DocumentChangeMapper;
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
 * Integration tests for the {@link DocumentChangeResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class DocumentChangeResourceIT {

    private static final DocumentChangeType DEFAULT_CHANGE_TYPE = DocumentChangeType.CREATED;
    private static final DocumentChangeType UPDATED_CHANGE_TYPE = DocumentChangeType.CONTENT_UPDATED;

    private static final ZonedDateTime DEFAULT_CHANGED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_CHANGED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_CHANGED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final String DEFAULT_SUMMARY = "AAAAAAAAAA";
    private static final String UPDATED_SUMMARY = "BBBBBBBBBB";

    private static final String DEFAULT_CHANGED_FIELDS = "AAAAAAAAAA";
    private static final String UPDATED_CHANGED_FIELDS = "BBBBBBBBBB";

    private static final String DEFAULT_PREVIOUS_TITLE = "AAAAAAAAAA";
    private static final String UPDATED_PREVIOUS_TITLE = "BBBBBBBBBB";

    private static final String DEFAULT_CURRENT_TITLE = "AAAAAAAAAA";
    private static final String UPDATED_CURRENT_TITLE = "BBBBBBBBBB";

    private static final String DEFAULT_PREVIOUS_PARENT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_PREVIOUS_PARENT_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_CURRENT_PARENT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CURRENT_PARENT_CODE = "BBBBBBBBBB";

    private static final Integer DEFAULT_PREVIOUS_VERSION_NUMBER = 1;
    private static final Integer UPDATED_PREVIOUS_VERSION_NUMBER = 2;
    private static final Integer SMALLER_PREVIOUS_VERSION_NUMBER = 1 - 1;

    private static final Integer DEFAULT_CURRENT_VERSION_NUMBER = 1;
    private static final Integer UPDATED_CURRENT_VERSION_NUMBER = 2;
    private static final Integer SMALLER_CURRENT_VERSION_NUMBER = 1 - 1;

    private static final String DEFAULT_PREVIOUS_CONTENT_HASH = "AAAAAAAAAA";
    private static final String UPDATED_PREVIOUS_CONTENT_HASH = "BBBBBBBBBB";

    private static final String DEFAULT_CURRENT_CONTENT_HASH = "AAAAAAAAAA";
    private static final String UPDATED_CURRENT_CONTENT_HASH = "BBBBBBBBBB";

    private static final String DEFAULT_BEFORE_METADATA = "AAAAAAAAAA";
    private static final String UPDATED_BEFORE_METADATA = "BBBBBBBBBB";

    private static final String DEFAULT_AFTER_METADATA = "AAAAAAAAAA";
    private static final String UPDATED_AFTER_METADATA = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/document-changes";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private DocumentChangeRepository documentChangeRepository;

    @Mock
    private DocumentChangeRepository documentChangeRepositoryMock;

    @Autowired
    private DocumentChangeMapper documentChangeMapper;

    @Mock
    private DocumentChangeService documentChangeServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restDocumentChangeMockMvc;

    private DocumentChange documentChange;

    private DocumentChange insertedDocumentChange;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DocumentChange createEntity(EntityManager em) {
        DocumentChange documentChange = new DocumentChange()
            .changeType(DEFAULT_CHANGE_TYPE)
            .changedAt(DEFAULT_CHANGED_AT)
            .summary(DEFAULT_SUMMARY)
            .changedFields(DEFAULT_CHANGED_FIELDS)
            .previousTitle(DEFAULT_PREVIOUS_TITLE)
            .currentTitle(DEFAULT_CURRENT_TITLE)
            .previousParentCode(DEFAULT_PREVIOUS_PARENT_CODE)
            .currentParentCode(DEFAULT_CURRENT_PARENT_CODE)
            .previousVersionNumber(DEFAULT_PREVIOUS_VERSION_NUMBER)
            .currentVersionNumber(DEFAULT_CURRENT_VERSION_NUMBER)
            .previousContentHash(DEFAULT_PREVIOUS_CONTENT_HASH)
            .currentContentHash(DEFAULT_CURRENT_CONTENT_HASH)
            .beforeMetadata(DEFAULT_BEFORE_METADATA)
            .afterMetadata(DEFAULT_AFTER_METADATA)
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
        documentChange.setDocument(document);
        // Add required entity
        OrganizationMember organizationMember;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            organizationMember = OrganizationMemberResourceIT.createEntity();
            em.persist(organizationMember);
            em.flush();
        } else {
            organizationMember = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        documentChange.setChangedBy(organizationMember);
        return documentChange;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DocumentChange createUpdatedEntity(EntityManager em) {
        DocumentChange updatedDocumentChange = new DocumentChange()
            .changeType(UPDATED_CHANGE_TYPE)
            .changedAt(UPDATED_CHANGED_AT)
            .summary(UPDATED_SUMMARY)
            .changedFields(UPDATED_CHANGED_FIELDS)
            .previousTitle(UPDATED_PREVIOUS_TITLE)
            .currentTitle(UPDATED_CURRENT_TITLE)
            .previousParentCode(UPDATED_PREVIOUS_PARENT_CODE)
            .currentParentCode(UPDATED_CURRENT_PARENT_CODE)
            .previousVersionNumber(UPDATED_PREVIOUS_VERSION_NUMBER)
            .currentVersionNumber(UPDATED_CURRENT_VERSION_NUMBER)
            .previousContentHash(UPDATED_PREVIOUS_CONTENT_HASH)
            .currentContentHash(UPDATED_CURRENT_CONTENT_HASH)
            .beforeMetadata(UPDATED_BEFORE_METADATA)
            .afterMetadata(UPDATED_AFTER_METADATA)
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
        updatedDocumentChange.setDocument(document);
        // Add required entity
        OrganizationMember organizationMember;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            organizationMember = OrganizationMemberResourceIT.createUpdatedEntity();
            em.persist(organizationMember);
            em.flush();
        } else {
            organizationMember = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        updatedDocumentChange.setChangedBy(organizationMember);
        return updatedDocumentChange;
    }

    @BeforeEach
    void initTest() {
        documentChange = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedDocumentChange != null) {
            documentChangeRepository.delete(insertedDocumentChange);
            insertedDocumentChange = null;
        }
    }

    @Test
    @Transactional
    void createDocumentChange() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the DocumentChange
        DocumentChangeDTO documentChangeDTO = documentChangeMapper.toDto(documentChange);
        var returnedDocumentChangeDTO = om.readValue(
            restDocumentChangeMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(documentChangeDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            DocumentChangeDTO.class
        );

        // Validate the DocumentChange in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedDocumentChange = documentChangeMapper.toEntity(returnedDocumentChangeDTO);
        assertDocumentChangeUpdatableFieldsEquals(returnedDocumentChange, getPersistedDocumentChange(returnedDocumentChange));

        insertedDocumentChange = returnedDocumentChange;
    }

    @Test
    @Transactional
    void createDocumentChangeWithExistingId() throws Exception {
        // Create the DocumentChange with an existing ID
        documentChange.setId(1L);
        DocumentChangeDTO documentChangeDTO = documentChangeMapper.toDto(documentChange);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restDocumentChangeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(documentChangeDTO)))
            .andExpect(status().isBadRequest());

        // Validate the DocumentChange in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkChangeTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        documentChange.setChangeType(null);

        // Create the DocumentChange, which fails.
        DocumentChangeDTO documentChangeDTO = documentChangeMapper.toDto(documentChange);

        restDocumentChangeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(documentChangeDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkChangedAtIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        documentChange.setChangedAt(null);

        // Create the DocumentChange, which fails.
        DocumentChangeDTO documentChangeDTO = documentChangeMapper.toDto(documentChange);

        restDocumentChangeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(documentChangeDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkSummaryIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        documentChange.setSummary(null);

        // Create the DocumentChange, which fails.
        DocumentChangeDTO documentChangeDTO = documentChangeMapper.toDto(documentChange);

        restDocumentChangeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(documentChangeDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllDocumentChanges() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList
        restDocumentChangeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(documentChange.getId().intValue())))
            .andExpect(jsonPath("$.[*].changeType").value(hasItem(DEFAULT_CHANGE_TYPE.toString())))
            .andExpect(jsonPath("$.[*].changedAt").value(hasItem(sameInstant(DEFAULT_CHANGED_AT))))
            .andExpect(jsonPath("$.[*].summary").value(hasItem(DEFAULT_SUMMARY)))
            .andExpect(jsonPath("$.[*].changedFields").value(hasItem(DEFAULT_CHANGED_FIELDS)))
            .andExpect(jsonPath("$.[*].previousTitle").value(hasItem(DEFAULT_PREVIOUS_TITLE)))
            .andExpect(jsonPath("$.[*].currentTitle").value(hasItem(DEFAULT_CURRENT_TITLE)))
            .andExpect(jsonPath("$.[*].previousParentCode").value(hasItem(DEFAULT_PREVIOUS_PARENT_CODE)))
            .andExpect(jsonPath("$.[*].currentParentCode").value(hasItem(DEFAULT_CURRENT_PARENT_CODE)))
            .andExpect(jsonPath("$.[*].previousVersionNumber").value(hasItem(DEFAULT_PREVIOUS_VERSION_NUMBER)))
            .andExpect(jsonPath("$.[*].currentVersionNumber").value(hasItem(DEFAULT_CURRENT_VERSION_NUMBER)))
            .andExpect(jsonPath("$.[*].previousContentHash").value(hasItem(DEFAULT_PREVIOUS_CONTENT_HASH)))
            .andExpect(jsonPath("$.[*].currentContentHash").value(hasItem(DEFAULT_CURRENT_CONTENT_HASH)))
            .andExpect(jsonPath("$.[*].beforeMetadata").value(hasItem(DEFAULT_BEFORE_METADATA)))
            .andExpect(jsonPath("$.[*].afterMetadata").value(hasItem(DEFAULT_AFTER_METADATA)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllDocumentChangesWithEagerRelationshipsIsEnabled() throws Exception {
        when(documentChangeServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restDocumentChangeMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(documentChangeServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllDocumentChangesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(documentChangeServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restDocumentChangeMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(documentChangeRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getDocumentChange() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get the documentChange
        restDocumentChangeMockMvc
            .perform(get(ENTITY_API_URL_ID, documentChange.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(documentChange.getId().intValue()))
            .andExpect(jsonPath("$.changeType").value(DEFAULT_CHANGE_TYPE.toString()))
            .andExpect(jsonPath("$.changedAt").value(sameInstant(DEFAULT_CHANGED_AT)))
            .andExpect(jsonPath("$.summary").value(DEFAULT_SUMMARY))
            .andExpect(jsonPath("$.changedFields").value(DEFAULT_CHANGED_FIELDS))
            .andExpect(jsonPath("$.previousTitle").value(DEFAULT_PREVIOUS_TITLE))
            .andExpect(jsonPath("$.currentTitle").value(DEFAULT_CURRENT_TITLE))
            .andExpect(jsonPath("$.previousParentCode").value(DEFAULT_PREVIOUS_PARENT_CODE))
            .andExpect(jsonPath("$.currentParentCode").value(DEFAULT_CURRENT_PARENT_CODE))
            .andExpect(jsonPath("$.previousVersionNumber").value(DEFAULT_PREVIOUS_VERSION_NUMBER))
            .andExpect(jsonPath("$.currentVersionNumber").value(DEFAULT_CURRENT_VERSION_NUMBER))
            .andExpect(jsonPath("$.previousContentHash").value(DEFAULT_PREVIOUS_CONTENT_HASH))
            .andExpect(jsonPath("$.currentContentHash").value(DEFAULT_CURRENT_CONTENT_HASH))
            .andExpect(jsonPath("$.beforeMetadata").value(DEFAULT_BEFORE_METADATA))
            .andExpect(jsonPath("$.afterMetadata").value(DEFAULT_AFTER_METADATA))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getDocumentChangesByIdFiltering() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        Long id = documentChange.getId();

        defaultDocumentChangeFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultDocumentChangeFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultDocumentChangeFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllDocumentChangesByChangeTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where changeType equals to
        defaultDocumentChangeFiltering("changeType.equals=" + DEFAULT_CHANGE_TYPE, "changeType.equals=" + UPDATED_CHANGE_TYPE);
    }

    @Test
    @Transactional
    void getAllDocumentChangesByChangeTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where changeType in
        defaultDocumentChangeFiltering(
            "changeType.in=" + DEFAULT_CHANGE_TYPE + "," + UPDATED_CHANGE_TYPE,
            "changeType.in=" + UPDATED_CHANGE_TYPE
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByChangeTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where changeType is not null
        defaultDocumentChangeFiltering("changeType.specified=true", "changeType.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentChangesByChangedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where changedAt equals to
        defaultDocumentChangeFiltering("changedAt.equals=" + DEFAULT_CHANGED_AT, "changedAt.equals=" + UPDATED_CHANGED_AT);
    }

    @Test
    @Transactional
    void getAllDocumentChangesByChangedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where changedAt in
        defaultDocumentChangeFiltering(
            "changedAt.in=" + DEFAULT_CHANGED_AT + "," + UPDATED_CHANGED_AT,
            "changedAt.in=" + UPDATED_CHANGED_AT
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByChangedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where changedAt is not null
        defaultDocumentChangeFiltering("changedAt.specified=true", "changedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentChangesByChangedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where changedAt is greater than or equal to
        defaultDocumentChangeFiltering(
            "changedAt.greaterThanOrEqual=" + DEFAULT_CHANGED_AT,
            "changedAt.greaterThanOrEqual=" + UPDATED_CHANGED_AT
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByChangedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where changedAt is less than or equal to
        defaultDocumentChangeFiltering(
            "changedAt.lessThanOrEqual=" + DEFAULT_CHANGED_AT,
            "changedAt.lessThanOrEqual=" + SMALLER_CHANGED_AT
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByChangedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where changedAt is less than
        defaultDocumentChangeFiltering("changedAt.lessThan=" + UPDATED_CHANGED_AT, "changedAt.lessThan=" + DEFAULT_CHANGED_AT);
    }

    @Test
    @Transactional
    void getAllDocumentChangesByChangedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where changedAt is greater than
        defaultDocumentChangeFiltering("changedAt.greaterThan=" + SMALLER_CHANGED_AT, "changedAt.greaterThan=" + DEFAULT_CHANGED_AT);
    }

    @Test
    @Transactional
    void getAllDocumentChangesBySummaryIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where summary equals to
        defaultDocumentChangeFiltering("summary.equals=" + DEFAULT_SUMMARY, "summary.equals=" + UPDATED_SUMMARY);
    }

    @Test
    @Transactional
    void getAllDocumentChangesBySummaryIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where summary in
        defaultDocumentChangeFiltering("summary.in=" + DEFAULT_SUMMARY + "," + UPDATED_SUMMARY, "summary.in=" + UPDATED_SUMMARY);
    }

    @Test
    @Transactional
    void getAllDocumentChangesBySummaryIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where summary is not null
        defaultDocumentChangeFiltering("summary.specified=true", "summary.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentChangesBySummaryContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where summary contains
        defaultDocumentChangeFiltering("summary.contains=" + DEFAULT_SUMMARY, "summary.contains=" + UPDATED_SUMMARY);
    }

    @Test
    @Transactional
    void getAllDocumentChangesBySummaryNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where summary does not contain
        defaultDocumentChangeFiltering("summary.doesNotContain=" + UPDATED_SUMMARY, "summary.doesNotContain=" + DEFAULT_SUMMARY);
    }

    @Test
    @Transactional
    void getAllDocumentChangesByChangedFieldsIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where changedFields equals to
        defaultDocumentChangeFiltering("changedFields.equals=" + DEFAULT_CHANGED_FIELDS, "changedFields.equals=" + UPDATED_CHANGED_FIELDS);
    }

    @Test
    @Transactional
    void getAllDocumentChangesByChangedFieldsIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where changedFields in
        defaultDocumentChangeFiltering(
            "changedFields.in=" + DEFAULT_CHANGED_FIELDS + "," + UPDATED_CHANGED_FIELDS,
            "changedFields.in=" + UPDATED_CHANGED_FIELDS
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByChangedFieldsIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where changedFields is not null
        defaultDocumentChangeFiltering("changedFields.specified=true", "changedFields.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentChangesByChangedFieldsContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where changedFields contains
        defaultDocumentChangeFiltering(
            "changedFields.contains=" + DEFAULT_CHANGED_FIELDS,
            "changedFields.contains=" + UPDATED_CHANGED_FIELDS
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByChangedFieldsNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where changedFields does not contain
        defaultDocumentChangeFiltering(
            "changedFields.doesNotContain=" + UPDATED_CHANGED_FIELDS,
            "changedFields.doesNotContain=" + DEFAULT_CHANGED_FIELDS
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByPreviousTitleIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where previousTitle equals to
        defaultDocumentChangeFiltering("previousTitle.equals=" + DEFAULT_PREVIOUS_TITLE, "previousTitle.equals=" + UPDATED_PREVIOUS_TITLE);
    }

    @Test
    @Transactional
    void getAllDocumentChangesByPreviousTitleIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where previousTitle in
        defaultDocumentChangeFiltering(
            "previousTitle.in=" + DEFAULT_PREVIOUS_TITLE + "," + UPDATED_PREVIOUS_TITLE,
            "previousTitle.in=" + UPDATED_PREVIOUS_TITLE
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByPreviousTitleIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where previousTitle is not null
        defaultDocumentChangeFiltering("previousTitle.specified=true", "previousTitle.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentChangesByPreviousTitleContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where previousTitle contains
        defaultDocumentChangeFiltering(
            "previousTitle.contains=" + DEFAULT_PREVIOUS_TITLE,
            "previousTitle.contains=" + UPDATED_PREVIOUS_TITLE
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByPreviousTitleNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where previousTitle does not contain
        defaultDocumentChangeFiltering(
            "previousTitle.doesNotContain=" + UPDATED_PREVIOUS_TITLE,
            "previousTitle.doesNotContain=" + DEFAULT_PREVIOUS_TITLE
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCurrentTitleIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where currentTitle equals to
        defaultDocumentChangeFiltering("currentTitle.equals=" + DEFAULT_CURRENT_TITLE, "currentTitle.equals=" + UPDATED_CURRENT_TITLE);
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCurrentTitleIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where currentTitle in
        defaultDocumentChangeFiltering(
            "currentTitle.in=" + DEFAULT_CURRENT_TITLE + "," + UPDATED_CURRENT_TITLE,
            "currentTitle.in=" + UPDATED_CURRENT_TITLE
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCurrentTitleIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where currentTitle is not null
        defaultDocumentChangeFiltering("currentTitle.specified=true", "currentTitle.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCurrentTitleContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where currentTitle contains
        defaultDocumentChangeFiltering("currentTitle.contains=" + DEFAULT_CURRENT_TITLE, "currentTitle.contains=" + UPDATED_CURRENT_TITLE);
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCurrentTitleNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where currentTitle does not contain
        defaultDocumentChangeFiltering(
            "currentTitle.doesNotContain=" + UPDATED_CURRENT_TITLE,
            "currentTitle.doesNotContain=" + DEFAULT_CURRENT_TITLE
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByPreviousParentCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where previousParentCode equals to
        defaultDocumentChangeFiltering(
            "previousParentCode.equals=" + DEFAULT_PREVIOUS_PARENT_CODE,
            "previousParentCode.equals=" + UPDATED_PREVIOUS_PARENT_CODE
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByPreviousParentCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where previousParentCode in
        defaultDocumentChangeFiltering(
            "previousParentCode.in=" + DEFAULT_PREVIOUS_PARENT_CODE + "," + UPDATED_PREVIOUS_PARENT_CODE,
            "previousParentCode.in=" + UPDATED_PREVIOUS_PARENT_CODE
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByPreviousParentCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where previousParentCode is not null
        defaultDocumentChangeFiltering("previousParentCode.specified=true", "previousParentCode.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentChangesByPreviousParentCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where previousParentCode contains
        defaultDocumentChangeFiltering(
            "previousParentCode.contains=" + DEFAULT_PREVIOUS_PARENT_CODE,
            "previousParentCode.contains=" + UPDATED_PREVIOUS_PARENT_CODE
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByPreviousParentCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where previousParentCode does not contain
        defaultDocumentChangeFiltering(
            "previousParentCode.doesNotContain=" + UPDATED_PREVIOUS_PARENT_CODE,
            "previousParentCode.doesNotContain=" + DEFAULT_PREVIOUS_PARENT_CODE
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCurrentParentCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where currentParentCode equals to
        defaultDocumentChangeFiltering(
            "currentParentCode.equals=" + DEFAULT_CURRENT_PARENT_CODE,
            "currentParentCode.equals=" + UPDATED_CURRENT_PARENT_CODE
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCurrentParentCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where currentParentCode in
        defaultDocumentChangeFiltering(
            "currentParentCode.in=" + DEFAULT_CURRENT_PARENT_CODE + "," + UPDATED_CURRENT_PARENT_CODE,
            "currentParentCode.in=" + UPDATED_CURRENT_PARENT_CODE
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCurrentParentCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where currentParentCode is not null
        defaultDocumentChangeFiltering("currentParentCode.specified=true", "currentParentCode.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCurrentParentCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where currentParentCode contains
        defaultDocumentChangeFiltering(
            "currentParentCode.contains=" + DEFAULT_CURRENT_PARENT_CODE,
            "currentParentCode.contains=" + UPDATED_CURRENT_PARENT_CODE
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCurrentParentCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where currentParentCode does not contain
        defaultDocumentChangeFiltering(
            "currentParentCode.doesNotContain=" + UPDATED_CURRENT_PARENT_CODE,
            "currentParentCode.doesNotContain=" + DEFAULT_CURRENT_PARENT_CODE
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByPreviousVersionNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where previousVersionNumber equals to
        defaultDocumentChangeFiltering(
            "previousVersionNumber.equals=" + DEFAULT_PREVIOUS_VERSION_NUMBER,
            "previousVersionNumber.equals=" + UPDATED_PREVIOUS_VERSION_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByPreviousVersionNumberIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where previousVersionNumber in
        defaultDocumentChangeFiltering(
            "previousVersionNumber.in=" + DEFAULT_PREVIOUS_VERSION_NUMBER + "," + UPDATED_PREVIOUS_VERSION_NUMBER,
            "previousVersionNumber.in=" + UPDATED_PREVIOUS_VERSION_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByPreviousVersionNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where previousVersionNumber is not null
        defaultDocumentChangeFiltering("previousVersionNumber.specified=true", "previousVersionNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentChangesByPreviousVersionNumberIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where previousVersionNumber is greater than or equal to
        defaultDocumentChangeFiltering(
            "previousVersionNumber.greaterThanOrEqual=" + DEFAULT_PREVIOUS_VERSION_NUMBER,
            "previousVersionNumber.greaterThanOrEqual=" + UPDATED_PREVIOUS_VERSION_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByPreviousVersionNumberIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where previousVersionNumber is less than or equal to
        defaultDocumentChangeFiltering(
            "previousVersionNumber.lessThanOrEqual=" + DEFAULT_PREVIOUS_VERSION_NUMBER,
            "previousVersionNumber.lessThanOrEqual=" + SMALLER_PREVIOUS_VERSION_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByPreviousVersionNumberIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where previousVersionNumber is less than
        defaultDocumentChangeFiltering(
            "previousVersionNumber.lessThan=" + UPDATED_PREVIOUS_VERSION_NUMBER,
            "previousVersionNumber.lessThan=" + DEFAULT_PREVIOUS_VERSION_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByPreviousVersionNumberIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where previousVersionNumber is greater than
        defaultDocumentChangeFiltering(
            "previousVersionNumber.greaterThan=" + SMALLER_PREVIOUS_VERSION_NUMBER,
            "previousVersionNumber.greaterThan=" + DEFAULT_PREVIOUS_VERSION_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCurrentVersionNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where currentVersionNumber equals to
        defaultDocumentChangeFiltering(
            "currentVersionNumber.equals=" + DEFAULT_CURRENT_VERSION_NUMBER,
            "currentVersionNumber.equals=" + UPDATED_CURRENT_VERSION_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCurrentVersionNumberIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where currentVersionNumber in
        defaultDocumentChangeFiltering(
            "currentVersionNumber.in=" + DEFAULT_CURRENT_VERSION_NUMBER + "," + UPDATED_CURRENT_VERSION_NUMBER,
            "currentVersionNumber.in=" + UPDATED_CURRENT_VERSION_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCurrentVersionNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where currentVersionNumber is not null
        defaultDocumentChangeFiltering("currentVersionNumber.specified=true", "currentVersionNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCurrentVersionNumberIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where currentVersionNumber is greater than or equal to
        defaultDocumentChangeFiltering(
            "currentVersionNumber.greaterThanOrEqual=" + DEFAULT_CURRENT_VERSION_NUMBER,
            "currentVersionNumber.greaterThanOrEqual=" + UPDATED_CURRENT_VERSION_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCurrentVersionNumberIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where currentVersionNumber is less than or equal to
        defaultDocumentChangeFiltering(
            "currentVersionNumber.lessThanOrEqual=" + DEFAULT_CURRENT_VERSION_NUMBER,
            "currentVersionNumber.lessThanOrEqual=" + SMALLER_CURRENT_VERSION_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCurrentVersionNumberIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where currentVersionNumber is less than
        defaultDocumentChangeFiltering(
            "currentVersionNumber.lessThan=" + UPDATED_CURRENT_VERSION_NUMBER,
            "currentVersionNumber.lessThan=" + DEFAULT_CURRENT_VERSION_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCurrentVersionNumberIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where currentVersionNumber is greater than
        defaultDocumentChangeFiltering(
            "currentVersionNumber.greaterThan=" + SMALLER_CURRENT_VERSION_NUMBER,
            "currentVersionNumber.greaterThan=" + DEFAULT_CURRENT_VERSION_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByPreviousContentHashIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where previousContentHash equals to
        defaultDocumentChangeFiltering(
            "previousContentHash.equals=" + DEFAULT_PREVIOUS_CONTENT_HASH,
            "previousContentHash.equals=" + UPDATED_PREVIOUS_CONTENT_HASH
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByPreviousContentHashIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where previousContentHash in
        defaultDocumentChangeFiltering(
            "previousContentHash.in=" + DEFAULT_PREVIOUS_CONTENT_HASH + "," + UPDATED_PREVIOUS_CONTENT_HASH,
            "previousContentHash.in=" + UPDATED_PREVIOUS_CONTENT_HASH
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByPreviousContentHashIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where previousContentHash is not null
        defaultDocumentChangeFiltering("previousContentHash.specified=true", "previousContentHash.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentChangesByPreviousContentHashContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where previousContentHash contains
        defaultDocumentChangeFiltering(
            "previousContentHash.contains=" + DEFAULT_PREVIOUS_CONTENT_HASH,
            "previousContentHash.contains=" + UPDATED_PREVIOUS_CONTENT_HASH
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByPreviousContentHashNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where previousContentHash does not contain
        defaultDocumentChangeFiltering(
            "previousContentHash.doesNotContain=" + UPDATED_PREVIOUS_CONTENT_HASH,
            "previousContentHash.doesNotContain=" + DEFAULT_PREVIOUS_CONTENT_HASH
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCurrentContentHashIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where currentContentHash equals to
        defaultDocumentChangeFiltering(
            "currentContentHash.equals=" + DEFAULT_CURRENT_CONTENT_HASH,
            "currentContentHash.equals=" + UPDATED_CURRENT_CONTENT_HASH
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCurrentContentHashIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where currentContentHash in
        defaultDocumentChangeFiltering(
            "currentContentHash.in=" + DEFAULT_CURRENT_CONTENT_HASH + "," + UPDATED_CURRENT_CONTENT_HASH,
            "currentContentHash.in=" + UPDATED_CURRENT_CONTENT_HASH
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCurrentContentHashIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where currentContentHash is not null
        defaultDocumentChangeFiltering("currentContentHash.specified=true", "currentContentHash.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCurrentContentHashContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where currentContentHash contains
        defaultDocumentChangeFiltering(
            "currentContentHash.contains=" + DEFAULT_CURRENT_CONTENT_HASH,
            "currentContentHash.contains=" + UPDATED_CURRENT_CONTENT_HASH
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCurrentContentHashNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where currentContentHash does not contain
        defaultDocumentChangeFiltering(
            "currentContentHash.doesNotContain=" + UPDATED_CURRENT_CONTENT_HASH,
            "currentContentHash.doesNotContain=" + DEFAULT_CURRENT_CONTENT_HASH
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where createdBy equals to
        defaultDocumentChangeFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where createdBy in
        defaultDocumentChangeFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where createdBy is not null
        defaultDocumentChangeFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where createdBy contains
        defaultDocumentChangeFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where createdBy does not contain
        defaultDocumentChangeFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where createdDate equals to
        defaultDocumentChangeFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where createdDate in
        defaultDocumentChangeFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where createdDate is not null
        defaultDocumentChangeFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentChangesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where lastModifiedBy equals to
        defaultDocumentChangeFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where lastModifiedBy in
        defaultDocumentChangeFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where lastModifiedBy is not null
        defaultDocumentChangeFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentChangesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where lastModifiedBy contains
        defaultDocumentChangeFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where lastModifiedBy does not contain
        defaultDocumentChangeFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where lastModifiedDate equals to
        defaultDocumentChangeFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where lastModifiedDate in
        defaultDocumentChangeFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllDocumentChangesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        // Get all the documentChangeList where lastModifiedDate is not null
        defaultDocumentChangeFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentChangesByDocumentIsEqualToSomething() throws Exception {
        Document document;
        if (TestUtil.findAll(em, Document.class).isEmpty()) {
            documentChangeRepository.saveAndFlush(documentChange);
            document = DocumentResourceIT.createEntity(em);
        } else {
            document = TestUtil.findAll(em, Document.class).getFirst();
        }
        em.persist(document);
        em.flush();
        documentChange.setDocument(document);
        documentChangeRepository.saveAndFlush(documentChange);
        Long documentId = document.getId();
        // Get all the documentChangeList where document equals to documentId
        defaultDocumentChangeShouldBeFound("documentId.equals=" + documentId);

        // Get all the documentChangeList where document equals to (documentId + 1)
        defaultDocumentChangeShouldNotBeFound("documentId.equals=" + (documentId + 1));
    }

    @Test
    @Transactional
    void getAllDocumentChangesByDocumentVersionIsEqualToSomething() throws Exception {
        DocumentVersion documentVersion;
        if (TestUtil.findAll(em, DocumentVersion.class).isEmpty()) {
            documentChangeRepository.saveAndFlush(documentChange);
            documentVersion = DocumentVersionResourceIT.createEntity(em);
        } else {
            documentVersion = TestUtil.findAll(em, DocumentVersion.class).getFirst();
        }
        em.persist(documentVersion);
        em.flush();
        documentChange.setDocumentVersion(documentVersion);
        documentChangeRepository.saveAndFlush(documentChange);
        Long documentVersionId = documentVersion.getId();
        // Get all the documentChangeList where documentVersion equals to documentVersionId
        defaultDocumentChangeShouldBeFound("documentVersionId.equals=" + documentVersionId);

        // Get all the documentChangeList where documentVersion equals to (documentVersionId + 1)
        defaultDocumentChangeShouldNotBeFound("documentVersionId.equals=" + (documentVersionId + 1));
    }

    @Test
    @Transactional
    void getAllDocumentChangesByChangedByIsEqualToSomething() throws Exception {
        OrganizationMember changedBy;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            documentChangeRepository.saveAndFlush(documentChange);
            changedBy = OrganizationMemberResourceIT.createEntity();
        } else {
            changedBy = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(changedBy);
        em.flush();
        documentChange.setChangedBy(changedBy);
        documentChangeRepository.saveAndFlush(documentChange);
        Long changedById = changedBy.getId();
        // Get all the documentChangeList where changedBy equals to changedById
        defaultDocumentChangeShouldBeFound("changedById.equals=" + changedById);

        // Get all the documentChangeList where changedBy equals to (changedById + 1)
        defaultDocumentChangeShouldNotBeFound("changedById.equals=" + (changedById + 1));
    }

    private void defaultDocumentChangeFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultDocumentChangeShouldBeFound(shouldBeFound);
        defaultDocumentChangeShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultDocumentChangeShouldBeFound(String filter) throws Exception {
        restDocumentChangeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(documentChange.getId().intValue())))
            .andExpect(jsonPath("$.[*].changeType").value(hasItem(DEFAULT_CHANGE_TYPE.toString())))
            .andExpect(jsonPath("$.[*].changedAt").value(hasItem(sameInstant(DEFAULT_CHANGED_AT))))
            .andExpect(jsonPath("$.[*].summary").value(hasItem(DEFAULT_SUMMARY)))
            .andExpect(jsonPath("$.[*].changedFields").value(hasItem(DEFAULT_CHANGED_FIELDS)))
            .andExpect(jsonPath("$.[*].previousTitle").value(hasItem(DEFAULT_PREVIOUS_TITLE)))
            .andExpect(jsonPath("$.[*].currentTitle").value(hasItem(DEFAULT_CURRENT_TITLE)))
            .andExpect(jsonPath("$.[*].previousParentCode").value(hasItem(DEFAULT_PREVIOUS_PARENT_CODE)))
            .andExpect(jsonPath("$.[*].currentParentCode").value(hasItem(DEFAULT_CURRENT_PARENT_CODE)))
            .andExpect(jsonPath("$.[*].previousVersionNumber").value(hasItem(DEFAULT_PREVIOUS_VERSION_NUMBER)))
            .andExpect(jsonPath("$.[*].currentVersionNumber").value(hasItem(DEFAULT_CURRENT_VERSION_NUMBER)))
            .andExpect(jsonPath("$.[*].previousContentHash").value(hasItem(DEFAULT_PREVIOUS_CONTENT_HASH)))
            .andExpect(jsonPath("$.[*].currentContentHash").value(hasItem(DEFAULT_CURRENT_CONTENT_HASH)))
            .andExpect(jsonPath("$.[*].beforeMetadata").value(hasItem(DEFAULT_BEFORE_METADATA)))
            .andExpect(jsonPath("$.[*].afterMetadata").value(hasItem(DEFAULT_AFTER_METADATA)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restDocumentChangeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultDocumentChangeShouldNotBeFound(String filter) throws Exception {
        restDocumentChangeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restDocumentChangeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingDocumentChange() throws Exception {
        // Get the documentChange
        restDocumentChangeMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingDocumentChange() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the documentChange
        DocumentChange updatedDocumentChange = documentChangeRepository.findById(documentChange.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedDocumentChange are not directly saved in db
        em.detach(updatedDocumentChange);
        updatedDocumentChange
            .changeType(UPDATED_CHANGE_TYPE)
            .changedAt(UPDATED_CHANGED_AT)
            .summary(UPDATED_SUMMARY)
            .changedFields(UPDATED_CHANGED_FIELDS)
            .previousTitle(UPDATED_PREVIOUS_TITLE)
            .currentTitle(UPDATED_CURRENT_TITLE)
            .previousParentCode(UPDATED_PREVIOUS_PARENT_CODE)
            .currentParentCode(UPDATED_CURRENT_PARENT_CODE)
            .previousVersionNumber(UPDATED_PREVIOUS_VERSION_NUMBER)
            .currentVersionNumber(UPDATED_CURRENT_VERSION_NUMBER)
            .previousContentHash(UPDATED_PREVIOUS_CONTENT_HASH)
            .currentContentHash(UPDATED_CURRENT_CONTENT_HASH)
            .beforeMetadata(UPDATED_BEFORE_METADATA)
            .afterMetadata(UPDATED_AFTER_METADATA)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        DocumentChangeDTO documentChangeDTO = documentChangeMapper.toDto(updatedDocumentChange);

        restDocumentChangeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, documentChangeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(documentChangeDTO))
            )
            .andExpect(status().isOk());

        // Validate the DocumentChange in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedDocumentChangeToMatchAllProperties(updatedDocumentChange);
    }

    @Test
    @Transactional
    void putNonExistingDocumentChange() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        documentChange.setId(longCount.incrementAndGet());

        // Create the DocumentChange
        DocumentChangeDTO documentChangeDTO = documentChangeMapper.toDto(documentChange);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDocumentChangeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, documentChangeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(documentChangeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DocumentChange in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchDocumentChange() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        documentChange.setId(longCount.incrementAndGet());

        // Create the DocumentChange
        DocumentChangeDTO documentChangeDTO = documentChangeMapper.toDto(documentChange);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDocumentChangeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(documentChangeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DocumentChange in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamDocumentChange() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        documentChange.setId(longCount.incrementAndGet());

        // Create the DocumentChange
        DocumentChangeDTO documentChangeDTO = documentChangeMapper.toDto(documentChange);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDocumentChangeMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(documentChangeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DocumentChange in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateDocumentChangeWithPatch() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the documentChange using partial update
        DocumentChange partialUpdatedDocumentChange = new DocumentChange();
        partialUpdatedDocumentChange.setId(documentChange.getId());

        partialUpdatedDocumentChange
            .changedAt(UPDATED_CHANGED_AT)
            .changedFields(UPDATED_CHANGED_FIELDS)
            .previousTitle(UPDATED_PREVIOUS_TITLE)
            .currentTitle(UPDATED_CURRENT_TITLE)
            .previousParentCode(UPDATED_PREVIOUS_PARENT_CODE)
            .currentContentHash(UPDATED_CURRENT_CONTENT_HASH)
            .beforeMetadata(UPDATED_BEFORE_METADATA)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restDocumentChangeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDocumentChange.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDocumentChange))
            )
            .andExpect(status().isOk());

        // Validate the DocumentChange in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDocumentChangeUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedDocumentChange, documentChange),
            getPersistedDocumentChange(documentChange)
        );
    }

    @Test
    @Transactional
    void fullUpdateDocumentChangeWithPatch() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the documentChange using partial update
        DocumentChange partialUpdatedDocumentChange = new DocumentChange();
        partialUpdatedDocumentChange.setId(documentChange.getId());

        partialUpdatedDocumentChange
            .changeType(UPDATED_CHANGE_TYPE)
            .changedAt(UPDATED_CHANGED_AT)
            .summary(UPDATED_SUMMARY)
            .changedFields(UPDATED_CHANGED_FIELDS)
            .previousTitle(UPDATED_PREVIOUS_TITLE)
            .currentTitle(UPDATED_CURRENT_TITLE)
            .previousParentCode(UPDATED_PREVIOUS_PARENT_CODE)
            .currentParentCode(UPDATED_CURRENT_PARENT_CODE)
            .previousVersionNumber(UPDATED_PREVIOUS_VERSION_NUMBER)
            .currentVersionNumber(UPDATED_CURRENT_VERSION_NUMBER)
            .previousContentHash(UPDATED_PREVIOUS_CONTENT_HASH)
            .currentContentHash(UPDATED_CURRENT_CONTENT_HASH)
            .beforeMetadata(UPDATED_BEFORE_METADATA)
            .afterMetadata(UPDATED_AFTER_METADATA)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restDocumentChangeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDocumentChange.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDocumentChange))
            )
            .andExpect(status().isOk());

        // Validate the DocumentChange in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDocumentChangeUpdatableFieldsEquals(partialUpdatedDocumentChange, getPersistedDocumentChange(partialUpdatedDocumentChange));
    }

    @Test
    @Transactional
    void patchNonExistingDocumentChange() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        documentChange.setId(longCount.incrementAndGet());

        // Create the DocumentChange
        DocumentChangeDTO documentChangeDTO = documentChangeMapper.toDto(documentChange);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDocumentChangeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, documentChangeDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(documentChangeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DocumentChange in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchDocumentChange() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        documentChange.setId(longCount.incrementAndGet());

        // Create the DocumentChange
        DocumentChangeDTO documentChangeDTO = documentChangeMapper.toDto(documentChange);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDocumentChangeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(documentChangeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DocumentChange in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamDocumentChange() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        documentChange.setId(longCount.incrementAndGet());

        // Create the DocumentChange
        DocumentChangeDTO documentChangeDTO = documentChangeMapper.toDto(documentChange);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDocumentChangeMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(documentChangeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DocumentChange in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteDocumentChange() throws Exception {
        // Initialize the database
        insertedDocumentChange = documentChangeRepository.saveAndFlush(documentChange);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the documentChange
        restDocumentChangeMockMvc
            .perform(delete(ENTITY_API_URL_ID, documentChange.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return documentChangeRepository.count();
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

    protected DocumentChange getPersistedDocumentChange(DocumentChange documentChange) {
        return documentChangeRepository.findById(documentChange.getId()).orElseThrow();
    }

    protected void assertPersistedDocumentChangeToMatchAllProperties(DocumentChange expectedDocumentChange) {
        assertDocumentChangeAllPropertiesEquals(expectedDocumentChange, getPersistedDocumentChange(expectedDocumentChange));
    }

    protected void assertPersistedDocumentChangeToMatchUpdatableProperties(DocumentChange expectedDocumentChange) {
        assertDocumentChangeAllUpdatablePropertiesEquals(expectedDocumentChange, getPersistedDocumentChange(expectedDocumentChange));
    }
}
