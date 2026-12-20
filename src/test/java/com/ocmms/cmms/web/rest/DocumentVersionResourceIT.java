package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.DocumentVersionAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameInstant;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.Document;
import com.ocmms.cmms.domain.DocumentVersion;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.enumeration.DocumentVersionChangeType;
import com.ocmms.cmms.repository.DocumentVersionRepository;
import com.ocmms.cmms.service.DocumentVersionService;
import com.ocmms.cmms.service.dto.DocumentVersionDTO;
import com.ocmms.cmms.service.mapper.DocumentVersionMapper;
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
 * Integration tests for the {@link DocumentVersionResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class DocumentVersionResourceIT {

    private static final Integer DEFAULT_VERSION_NUMBER = 1;
    private static final Integer UPDATED_VERSION_NUMBER = 2;
    private static final Integer SMALLER_VERSION_NUMBER = 1 - 1;

    private static final String DEFAULT_VERSION_LABEL = "AAAAAAAAAA";
    private static final String UPDATED_VERSION_LABEL = "BBBBBBBBBB";

    private static final DocumentVersionChangeType DEFAULT_CHANGE_TYPE = DocumentVersionChangeType.INITIAL;
    private static final DocumentVersionChangeType UPDATED_CHANGE_TYPE = DocumentVersionChangeType.CONTENT_UPDATE;

    private static final Integer DEFAULT_PREVIOUS_VERSION_NUMBER = 1;
    private static final Integer UPDATED_PREVIOUS_VERSION_NUMBER = 2;
    private static final Integer SMALLER_PREVIOUS_VERSION_NUMBER = 1 - 1;

    private static final String DEFAULT_ORIGINAL_FILE_NAME = "AAAAAAAAAA";
    private static final String UPDATED_ORIGINAL_FILE_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_STORAGE_KEY = "AAAAAAAAAA";
    private static final String UPDATED_STORAGE_KEY = "BBBBBBBBBB";

    private static final String DEFAULT_CONTENT_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_CONTENT_TYPE = "BBBBBBBBBB";

    private static final Long DEFAULT_SIZE_BYTES = 1L;
    private static final Long UPDATED_SIZE_BYTES = 2L;
    private static final Long SMALLER_SIZE_BYTES = 1L - 1L;

    private static final String DEFAULT_SHA_256 = "AAAAAAAAAA";
    private static final String UPDATED_SHA_256 = "BBBBBBBBBB";

    private static final String DEFAULT_CHANGE_SUMMARY = "AAAAAAAAAA";
    private static final String UPDATED_CHANGE_SUMMARY = "BBBBBBBBBB";

    private static final ZonedDateTime DEFAULT_CREATED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_CREATED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(1796202572775L), ZoneOffset.UTC);
    private static final ZonedDateTime SMALLER_CREATED_AT = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/document-versions";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private DocumentVersionRepository documentVersionRepository;

    @Mock
    private DocumentVersionRepository documentVersionRepositoryMock;

    @Autowired
    private DocumentVersionMapper documentVersionMapper;

    @Mock
    private DocumentVersionService documentVersionServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restDocumentVersionMockMvc;

    private DocumentVersion documentVersion;

    private DocumentVersion insertedDocumentVersion;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DocumentVersion createEntity(EntityManager em) {
        DocumentVersion documentVersion = new DocumentVersion()
            .versionNumber(DEFAULT_VERSION_NUMBER)
            .versionLabel(DEFAULT_VERSION_LABEL)
            .changeType(DEFAULT_CHANGE_TYPE)
            .previousVersionNumber(DEFAULT_PREVIOUS_VERSION_NUMBER)
            .originalFileName(DEFAULT_ORIGINAL_FILE_NAME)
            .storageKey(DEFAULT_STORAGE_KEY)
            .contentType(DEFAULT_CONTENT_TYPE)
            .sizeBytes(DEFAULT_SIZE_BYTES)
            .sha256(DEFAULT_SHA_256)
            .changeSummary(DEFAULT_CHANGE_SUMMARY)
            .createdAt(DEFAULT_CREATED_AT)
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
        documentVersion.setDocument(document);
        // Add required entity
        OrganizationMember organizationMember;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            organizationMember = OrganizationMemberResourceIT.createEntity();
            em.persist(organizationMember);
            em.flush();
        } else {
            organizationMember = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        documentVersion.setUploadedBy(organizationMember);
        return documentVersion;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DocumentVersion createUpdatedEntity(EntityManager em) {
        DocumentVersion updatedDocumentVersion = new DocumentVersion()
            .versionNumber(UPDATED_VERSION_NUMBER)
            .versionLabel(UPDATED_VERSION_LABEL)
            .changeType(UPDATED_CHANGE_TYPE)
            .previousVersionNumber(UPDATED_PREVIOUS_VERSION_NUMBER)
            .originalFileName(UPDATED_ORIGINAL_FILE_NAME)
            .storageKey(UPDATED_STORAGE_KEY)
            .contentType(UPDATED_CONTENT_TYPE)
            .sizeBytes(UPDATED_SIZE_BYTES)
            .sha256(UPDATED_SHA_256)
            .changeSummary(UPDATED_CHANGE_SUMMARY)
            .createdAt(UPDATED_CREATED_AT)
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
        updatedDocumentVersion.setDocument(document);
        // Add required entity
        OrganizationMember organizationMember;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            organizationMember = OrganizationMemberResourceIT.createUpdatedEntity();
            em.persist(organizationMember);
            em.flush();
        } else {
            organizationMember = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        updatedDocumentVersion.setUploadedBy(organizationMember);
        return updatedDocumentVersion;
    }

    @BeforeEach
    void initTest() {
        documentVersion = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedDocumentVersion != null) {
            documentVersionRepository.delete(insertedDocumentVersion);
            insertedDocumentVersion = null;
        }
    }

    @Test
    @Transactional
    void createDocumentVersion() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the DocumentVersion
        DocumentVersionDTO documentVersionDTO = documentVersionMapper.toDto(documentVersion);
        var returnedDocumentVersionDTO = om.readValue(
            restDocumentVersionMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(documentVersionDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            DocumentVersionDTO.class
        );

        // Validate the DocumentVersion in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedDocumentVersion = documentVersionMapper.toEntity(returnedDocumentVersionDTO);
        assertDocumentVersionUpdatableFieldsEquals(returnedDocumentVersion, getPersistedDocumentVersion(returnedDocumentVersion));

        insertedDocumentVersion = returnedDocumentVersion;
    }

    @Test
    @Transactional
    void createDocumentVersionWithExistingId() throws Exception {
        // Create the DocumentVersion with an existing ID
        documentVersion.setId(1L);
        DocumentVersionDTO documentVersionDTO = documentVersionMapper.toDto(documentVersion);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restDocumentVersionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(documentVersionDTO)))
            .andExpect(status().isBadRequest());

        // Validate the DocumentVersion in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkVersionNumberIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        documentVersion.setVersionNumber(null);

        // Create the DocumentVersion, which fails.
        DocumentVersionDTO documentVersionDTO = documentVersionMapper.toDto(documentVersion);

        restDocumentVersionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(documentVersionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkChangeTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        documentVersion.setChangeType(null);

        // Create the DocumentVersion, which fails.
        DocumentVersionDTO documentVersionDTO = documentVersionMapper.toDto(documentVersion);

        restDocumentVersionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(documentVersionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkOriginalFileNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        documentVersion.setOriginalFileName(null);

        // Create the DocumentVersion, which fails.
        DocumentVersionDTO documentVersionDTO = documentVersionMapper.toDto(documentVersion);

        restDocumentVersionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(documentVersionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStorageKeyIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        documentVersion.setStorageKey(null);

        // Create the DocumentVersion, which fails.
        DocumentVersionDTO documentVersionDTO = documentVersionMapper.toDto(documentVersion);

        restDocumentVersionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(documentVersionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkContentTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        documentVersion.setContentType(null);

        // Create the DocumentVersion, which fails.
        DocumentVersionDTO documentVersionDTO = documentVersionMapper.toDto(documentVersion);

        restDocumentVersionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(documentVersionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkSizeBytesIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        documentVersion.setSizeBytes(null);

        // Create the DocumentVersion, which fails.
        DocumentVersionDTO documentVersionDTO = documentVersionMapper.toDto(documentVersion);

        restDocumentVersionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(documentVersionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkSha256IsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        documentVersion.setSha256(null);

        // Create the DocumentVersion, which fails.
        DocumentVersionDTO documentVersionDTO = documentVersionMapper.toDto(documentVersion);

        restDocumentVersionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(documentVersionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCreatedAtIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        documentVersion.setCreatedAt(null);

        // Create the DocumentVersion, which fails.
        DocumentVersionDTO documentVersionDTO = documentVersionMapper.toDto(documentVersion);

        restDocumentVersionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(documentVersionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllDocumentVersions() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList
        restDocumentVersionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(documentVersion.getId().intValue())))
            .andExpect(jsonPath("$.[*].versionNumber").value(hasItem(DEFAULT_VERSION_NUMBER)))
            .andExpect(jsonPath("$.[*].versionLabel").value(hasItem(DEFAULT_VERSION_LABEL)))
            .andExpect(jsonPath("$.[*].changeType").value(hasItem(DEFAULT_CHANGE_TYPE.toString())))
            .andExpect(jsonPath("$.[*].previousVersionNumber").value(hasItem(DEFAULT_PREVIOUS_VERSION_NUMBER)))
            .andExpect(jsonPath("$.[*].originalFileName").value(hasItem(DEFAULT_ORIGINAL_FILE_NAME)))
            .andExpect(jsonPath("$.[*].storageKey").value(hasItem(DEFAULT_STORAGE_KEY)))
            .andExpect(jsonPath("$.[*].contentType").value(hasItem(DEFAULT_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].sizeBytes").value(hasItem(DEFAULT_SIZE_BYTES.intValue())))
            .andExpect(jsonPath("$.[*].sha256").value(hasItem(DEFAULT_SHA_256)))
            .andExpect(jsonPath("$.[*].changeSummary").value(hasItem(DEFAULT_CHANGE_SUMMARY)))
            .andExpect(jsonPath("$.[*].createdAt").value(hasItem(sameInstant(DEFAULT_CREATED_AT))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllDocumentVersionsWithEagerRelationshipsIsEnabled() throws Exception {
        when(documentVersionServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restDocumentVersionMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(documentVersionServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllDocumentVersionsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(documentVersionServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restDocumentVersionMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(documentVersionRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getDocumentVersion() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get the documentVersion
        restDocumentVersionMockMvc
            .perform(get(ENTITY_API_URL_ID, documentVersion.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(documentVersion.getId().intValue()))
            .andExpect(jsonPath("$.versionNumber").value(DEFAULT_VERSION_NUMBER))
            .andExpect(jsonPath("$.versionLabel").value(DEFAULT_VERSION_LABEL))
            .andExpect(jsonPath("$.changeType").value(DEFAULT_CHANGE_TYPE.toString()))
            .andExpect(jsonPath("$.previousVersionNumber").value(DEFAULT_PREVIOUS_VERSION_NUMBER))
            .andExpect(jsonPath("$.originalFileName").value(DEFAULT_ORIGINAL_FILE_NAME))
            .andExpect(jsonPath("$.storageKey").value(DEFAULT_STORAGE_KEY))
            .andExpect(jsonPath("$.contentType").value(DEFAULT_CONTENT_TYPE))
            .andExpect(jsonPath("$.sizeBytes").value(DEFAULT_SIZE_BYTES.intValue()))
            .andExpect(jsonPath("$.sha256").value(DEFAULT_SHA_256))
            .andExpect(jsonPath("$.changeSummary").value(DEFAULT_CHANGE_SUMMARY))
            .andExpect(jsonPath("$.createdAt").value(sameInstant(DEFAULT_CREATED_AT)))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getDocumentVersionsByIdFiltering() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        Long id = documentVersion.getId();

        defaultDocumentVersionFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultDocumentVersionFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultDocumentVersionFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByVersionNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where versionNumber equals to
        defaultDocumentVersionFiltering("versionNumber.equals=" + DEFAULT_VERSION_NUMBER, "versionNumber.equals=" + UPDATED_VERSION_NUMBER);
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByVersionNumberIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where versionNumber in
        defaultDocumentVersionFiltering(
            "versionNumber.in=" + DEFAULT_VERSION_NUMBER + "," + UPDATED_VERSION_NUMBER,
            "versionNumber.in=" + UPDATED_VERSION_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByVersionNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where versionNumber is not null
        defaultDocumentVersionFiltering("versionNumber.specified=true", "versionNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByVersionNumberIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where versionNumber is greater than or equal to
        defaultDocumentVersionFiltering(
            "versionNumber.greaterThanOrEqual=" + DEFAULT_VERSION_NUMBER,
            "versionNumber.greaterThanOrEqual=" + UPDATED_VERSION_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByVersionNumberIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where versionNumber is less than or equal to
        defaultDocumentVersionFiltering(
            "versionNumber.lessThanOrEqual=" + DEFAULT_VERSION_NUMBER,
            "versionNumber.lessThanOrEqual=" + SMALLER_VERSION_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByVersionNumberIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where versionNumber is less than
        defaultDocumentVersionFiltering(
            "versionNumber.lessThan=" + UPDATED_VERSION_NUMBER,
            "versionNumber.lessThan=" + DEFAULT_VERSION_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByVersionNumberIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where versionNumber is greater than
        defaultDocumentVersionFiltering(
            "versionNumber.greaterThan=" + SMALLER_VERSION_NUMBER,
            "versionNumber.greaterThan=" + DEFAULT_VERSION_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByVersionLabelIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where versionLabel equals to
        defaultDocumentVersionFiltering("versionLabel.equals=" + DEFAULT_VERSION_LABEL, "versionLabel.equals=" + UPDATED_VERSION_LABEL);
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByVersionLabelIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where versionLabel in
        defaultDocumentVersionFiltering(
            "versionLabel.in=" + DEFAULT_VERSION_LABEL + "," + UPDATED_VERSION_LABEL,
            "versionLabel.in=" + UPDATED_VERSION_LABEL
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByVersionLabelIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where versionLabel is not null
        defaultDocumentVersionFiltering("versionLabel.specified=true", "versionLabel.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByVersionLabelContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where versionLabel contains
        defaultDocumentVersionFiltering("versionLabel.contains=" + DEFAULT_VERSION_LABEL, "versionLabel.contains=" + UPDATED_VERSION_LABEL);
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByVersionLabelNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where versionLabel does not contain
        defaultDocumentVersionFiltering(
            "versionLabel.doesNotContain=" + UPDATED_VERSION_LABEL,
            "versionLabel.doesNotContain=" + DEFAULT_VERSION_LABEL
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByChangeTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where changeType equals to
        defaultDocumentVersionFiltering("changeType.equals=" + DEFAULT_CHANGE_TYPE, "changeType.equals=" + UPDATED_CHANGE_TYPE);
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByChangeTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where changeType in
        defaultDocumentVersionFiltering(
            "changeType.in=" + DEFAULT_CHANGE_TYPE + "," + UPDATED_CHANGE_TYPE,
            "changeType.in=" + UPDATED_CHANGE_TYPE
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByChangeTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where changeType is not null
        defaultDocumentVersionFiltering("changeType.specified=true", "changeType.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByPreviousVersionNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where previousVersionNumber equals to
        defaultDocumentVersionFiltering(
            "previousVersionNumber.equals=" + DEFAULT_PREVIOUS_VERSION_NUMBER,
            "previousVersionNumber.equals=" + UPDATED_PREVIOUS_VERSION_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByPreviousVersionNumberIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where previousVersionNumber in
        defaultDocumentVersionFiltering(
            "previousVersionNumber.in=" + DEFAULT_PREVIOUS_VERSION_NUMBER + "," + UPDATED_PREVIOUS_VERSION_NUMBER,
            "previousVersionNumber.in=" + UPDATED_PREVIOUS_VERSION_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByPreviousVersionNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where previousVersionNumber is not null
        defaultDocumentVersionFiltering("previousVersionNumber.specified=true", "previousVersionNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByPreviousVersionNumberIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where previousVersionNumber is greater than or equal to
        defaultDocumentVersionFiltering(
            "previousVersionNumber.greaterThanOrEqual=" + DEFAULT_PREVIOUS_VERSION_NUMBER,
            "previousVersionNumber.greaterThanOrEqual=" + UPDATED_PREVIOUS_VERSION_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByPreviousVersionNumberIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where previousVersionNumber is less than or equal to
        defaultDocumentVersionFiltering(
            "previousVersionNumber.lessThanOrEqual=" + DEFAULT_PREVIOUS_VERSION_NUMBER,
            "previousVersionNumber.lessThanOrEqual=" + SMALLER_PREVIOUS_VERSION_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByPreviousVersionNumberIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where previousVersionNumber is less than
        defaultDocumentVersionFiltering(
            "previousVersionNumber.lessThan=" + UPDATED_PREVIOUS_VERSION_NUMBER,
            "previousVersionNumber.lessThan=" + DEFAULT_PREVIOUS_VERSION_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByPreviousVersionNumberIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where previousVersionNumber is greater than
        defaultDocumentVersionFiltering(
            "previousVersionNumber.greaterThan=" + SMALLER_PREVIOUS_VERSION_NUMBER,
            "previousVersionNumber.greaterThan=" + DEFAULT_PREVIOUS_VERSION_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByOriginalFileNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where originalFileName equals to
        defaultDocumentVersionFiltering(
            "originalFileName.equals=" + DEFAULT_ORIGINAL_FILE_NAME,
            "originalFileName.equals=" + UPDATED_ORIGINAL_FILE_NAME
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByOriginalFileNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where originalFileName in
        defaultDocumentVersionFiltering(
            "originalFileName.in=" + DEFAULT_ORIGINAL_FILE_NAME + "," + UPDATED_ORIGINAL_FILE_NAME,
            "originalFileName.in=" + UPDATED_ORIGINAL_FILE_NAME
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByOriginalFileNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where originalFileName is not null
        defaultDocumentVersionFiltering("originalFileName.specified=true", "originalFileName.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByOriginalFileNameContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where originalFileName contains
        defaultDocumentVersionFiltering(
            "originalFileName.contains=" + DEFAULT_ORIGINAL_FILE_NAME,
            "originalFileName.contains=" + UPDATED_ORIGINAL_FILE_NAME
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByOriginalFileNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where originalFileName does not contain
        defaultDocumentVersionFiltering(
            "originalFileName.doesNotContain=" + UPDATED_ORIGINAL_FILE_NAME,
            "originalFileName.doesNotContain=" + DEFAULT_ORIGINAL_FILE_NAME
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByStorageKeyIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where storageKey equals to
        defaultDocumentVersionFiltering("storageKey.equals=" + DEFAULT_STORAGE_KEY, "storageKey.equals=" + UPDATED_STORAGE_KEY);
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByStorageKeyIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where storageKey in
        defaultDocumentVersionFiltering(
            "storageKey.in=" + DEFAULT_STORAGE_KEY + "," + UPDATED_STORAGE_KEY,
            "storageKey.in=" + UPDATED_STORAGE_KEY
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByStorageKeyIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where storageKey is not null
        defaultDocumentVersionFiltering("storageKey.specified=true", "storageKey.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByStorageKeyContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where storageKey contains
        defaultDocumentVersionFiltering("storageKey.contains=" + DEFAULT_STORAGE_KEY, "storageKey.contains=" + UPDATED_STORAGE_KEY);
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByStorageKeyNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where storageKey does not contain
        defaultDocumentVersionFiltering(
            "storageKey.doesNotContain=" + UPDATED_STORAGE_KEY,
            "storageKey.doesNotContain=" + DEFAULT_STORAGE_KEY
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByContentTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where contentType equals to
        defaultDocumentVersionFiltering("contentType.equals=" + DEFAULT_CONTENT_TYPE, "contentType.equals=" + UPDATED_CONTENT_TYPE);
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByContentTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where contentType in
        defaultDocumentVersionFiltering(
            "contentType.in=" + DEFAULT_CONTENT_TYPE + "," + UPDATED_CONTENT_TYPE,
            "contentType.in=" + UPDATED_CONTENT_TYPE
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByContentTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where contentType is not null
        defaultDocumentVersionFiltering("contentType.specified=true", "contentType.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByContentTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where contentType contains
        defaultDocumentVersionFiltering("contentType.contains=" + DEFAULT_CONTENT_TYPE, "contentType.contains=" + UPDATED_CONTENT_TYPE);
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByContentTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where contentType does not contain
        defaultDocumentVersionFiltering(
            "contentType.doesNotContain=" + UPDATED_CONTENT_TYPE,
            "contentType.doesNotContain=" + DEFAULT_CONTENT_TYPE
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsBySizeBytesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where sizeBytes equals to
        defaultDocumentVersionFiltering("sizeBytes.equals=" + DEFAULT_SIZE_BYTES, "sizeBytes.equals=" + UPDATED_SIZE_BYTES);
    }

    @Test
    @Transactional
    void getAllDocumentVersionsBySizeBytesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where sizeBytes in
        defaultDocumentVersionFiltering(
            "sizeBytes.in=" + DEFAULT_SIZE_BYTES + "," + UPDATED_SIZE_BYTES,
            "sizeBytes.in=" + UPDATED_SIZE_BYTES
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsBySizeBytesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where sizeBytes is not null
        defaultDocumentVersionFiltering("sizeBytes.specified=true", "sizeBytes.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentVersionsBySizeBytesIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where sizeBytes is greater than or equal to
        defaultDocumentVersionFiltering(
            "sizeBytes.greaterThanOrEqual=" + DEFAULT_SIZE_BYTES,
            "sizeBytes.greaterThanOrEqual=" + UPDATED_SIZE_BYTES
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsBySizeBytesIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where sizeBytes is less than or equal to
        defaultDocumentVersionFiltering(
            "sizeBytes.lessThanOrEqual=" + DEFAULT_SIZE_BYTES,
            "sizeBytes.lessThanOrEqual=" + SMALLER_SIZE_BYTES
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsBySizeBytesIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where sizeBytes is less than
        defaultDocumentVersionFiltering("sizeBytes.lessThan=" + UPDATED_SIZE_BYTES, "sizeBytes.lessThan=" + DEFAULT_SIZE_BYTES);
    }

    @Test
    @Transactional
    void getAllDocumentVersionsBySizeBytesIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where sizeBytes is greater than
        defaultDocumentVersionFiltering("sizeBytes.greaterThan=" + SMALLER_SIZE_BYTES, "sizeBytes.greaterThan=" + DEFAULT_SIZE_BYTES);
    }

    @Test
    @Transactional
    void getAllDocumentVersionsBySha256IsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where sha256 equals to
        defaultDocumentVersionFiltering("sha256.equals=" + DEFAULT_SHA_256, "sha256.equals=" + UPDATED_SHA_256);
    }

    @Test
    @Transactional
    void getAllDocumentVersionsBySha256IsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where sha256 in
        defaultDocumentVersionFiltering("sha256.in=" + DEFAULT_SHA_256 + "," + UPDATED_SHA_256, "sha256.in=" + UPDATED_SHA_256);
    }

    @Test
    @Transactional
    void getAllDocumentVersionsBySha256IsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where sha256 is not null
        defaultDocumentVersionFiltering("sha256.specified=true", "sha256.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentVersionsBySha256ContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where sha256 contains
        defaultDocumentVersionFiltering("sha256.contains=" + DEFAULT_SHA_256, "sha256.contains=" + UPDATED_SHA_256);
    }

    @Test
    @Transactional
    void getAllDocumentVersionsBySha256NotContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where sha256 does not contain
        defaultDocumentVersionFiltering("sha256.doesNotContain=" + UPDATED_SHA_256, "sha256.doesNotContain=" + DEFAULT_SHA_256);
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByChangeSummaryIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where changeSummary equals to
        defaultDocumentVersionFiltering("changeSummary.equals=" + DEFAULT_CHANGE_SUMMARY, "changeSummary.equals=" + UPDATED_CHANGE_SUMMARY);
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByChangeSummaryIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where changeSummary in
        defaultDocumentVersionFiltering(
            "changeSummary.in=" + DEFAULT_CHANGE_SUMMARY + "," + UPDATED_CHANGE_SUMMARY,
            "changeSummary.in=" + UPDATED_CHANGE_SUMMARY
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByChangeSummaryIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where changeSummary is not null
        defaultDocumentVersionFiltering("changeSummary.specified=true", "changeSummary.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByChangeSummaryContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where changeSummary contains
        defaultDocumentVersionFiltering(
            "changeSummary.contains=" + DEFAULT_CHANGE_SUMMARY,
            "changeSummary.contains=" + UPDATED_CHANGE_SUMMARY
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByChangeSummaryNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where changeSummary does not contain
        defaultDocumentVersionFiltering(
            "changeSummary.doesNotContain=" + UPDATED_CHANGE_SUMMARY,
            "changeSummary.doesNotContain=" + DEFAULT_CHANGE_SUMMARY
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByCreatedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where createdAt equals to
        defaultDocumentVersionFiltering("createdAt.equals=" + DEFAULT_CREATED_AT, "createdAt.equals=" + UPDATED_CREATED_AT);
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByCreatedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where createdAt in
        defaultDocumentVersionFiltering(
            "createdAt.in=" + DEFAULT_CREATED_AT + "," + UPDATED_CREATED_AT,
            "createdAt.in=" + UPDATED_CREATED_AT
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByCreatedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where createdAt is not null
        defaultDocumentVersionFiltering("createdAt.specified=true", "createdAt.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByCreatedAtIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where createdAt is greater than or equal to
        defaultDocumentVersionFiltering(
            "createdAt.greaterThanOrEqual=" + DEFAULT_CREATED_AT,
            "createdAt.greaterThanOrEqual=" + UPDATED_CREATED_AT
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByCreatedAtIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where createdAt is less than or equal to
        defaultDocumentVersionFiltering(
            "createdAt.lessThanOrEqual=" + DEFAULT_CREATED_AT,
            "createdAt.lessThanOrEqual=" + SMALLER_CREATED_AT
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByCreatedAtIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where createdAt is less than
        defaultDocumentVersionFiltering("createdAt.lessThan=" + UPDATED_CREATED_AT, "createdAt.lessThan=" + DEFAULT_CREATED_AT);
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByCreatedAtIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where createdAt is greater than
        defaultDocumentVersionFiltering("createdAt.greaterThan=" + SMALLER_CREATED_AT, "createdAt.greaterThan=" + DEFAULT_CREATED_AT);
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where createdBy equals to
        defaultDocumentVersionFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where createdBy in
        defaultDocumentVersionFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where createdBy is not null
        defaultDocumentVersionFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where createdBy contains
        defaultDocumentVersionFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where createdBy does not contain
        defaultDocumentVersionFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where createdDate equals to
        defaultDocumentVersionFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where createdDate in
        defaultDocumentVersionFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where createdDate is not null
        defaultDocumentVersionFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where lastModifiedBy equals to
        defaultDocumentVersionFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where lastModifiedBy in
        defaultDocumentVersionFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where lastModifiedBy is not null
        defaultDocumentVersionFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where lastModifiedBy contains
        defaultDocumentVersionFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where lastModifiedBy does not contain
        defaultDocumentVersionFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where lastModifiedDate equals to
        defaultDocumentVersionFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where lastModifiedDate in
        defaultDocumentVersionFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        // Get all the documentVersionList where lastModifiedDate is not null
        defaultDocumentVersionFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByDocumentIsEqualToSomething() throws Exception {
        Document document;
        if (TestUtil.findAll(em, Document.class).isEmpty()) {
            documentVersionRepository.saveAndFlush(documentVersion);
            document = DocumentResourceIT.createEntity(em);
        } else {
            document = TestUtil.findAll(em, Document.class).getFirst();
        }
        em.persist(document);
        em.flush();
        documentVersion.setDocument(document);
        documentVersionRepository.saveAndFlush(documentVersion);
        Long documentId = document.getId();
        // Get all the documentVersionList where document equals to documentId
        defaultDocumentVersionShouldBeFound("documentId.equals=" + documentId);

        // Get all the documentVersionList where document equals to (documentId + 1)
        defaultDocumentVersionShouldNotBeFound("documentId.equals=" + (documentId + 1));
    }

    @Test
    @Transactional
    void getAllDocumentVersionsByUploadedByIsEqualToSomething() throws Exception {
        OrganizationMember uploadedBy;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            documentVersionRepository.saveAndFlush(documentVersion);
            uploadedBy = OrganizationMemberResourceIT.createEntity();
        } else {
            uploadedBy = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(uploadedBy);
        em.flush();
        documentVersion.setUploadedBy(uploadedBy);
        documentVersionRepository.saveAndFlush(documentVersion);
        Long uploadedById = uploadedBy.getId();
        // Get all the documentVersionList where uploadedBy equals to uploadedById
        defaultDocumentVersionShouldBeFound("uploadedById.equals=" + uploadedById);

        // Get all the documentVersionList where uploadedBy equals to (uploadedById + 1)
        defaultDocumentVersionShouldNotBeFound("uploadedById.equals=" + (uploadedById + 1));
    }

    private void defaultDocumentVersionFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultDocumentVersionShouldBeFound(shouldBeFound);
        defaultDocumentVersionShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultDocumentVersionShouldBeFound(String filter) throws Exception {
        restDocumentVersionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(documentVersion.getId().intValue())))
            .andExpect(jsonPath("$.[*].versionNumber").value(hasItem(DEFAULT_VERSION_NUMBER)))
            .andExpect(jsonPath("$.[*].versionLabel").value(hasItem(DEFAULT_VERSION_LABEL)))
            .andExpect(jsonPath("$.[*].changeType").value(hasItem(DEFAULT_CHANGE_TYPE.toString())))
            .andExpect(jsonPath("$.[*].previousVersionNumber").value(hasItem(DEFAULT_PREVIOUS_VERSION_NUMBER)))
            .andExpect(jsonPath("$.[*].originalFileName").value(hasItem(DEFAULT_ORIGINAL_FILE_NAME)))
            .andExpect(jsonPath("$.[*].storageKey").value(hasItem(DEFAULT_STORAGE_KEY)))
            .andExpect(jsonPath("$.[*].contentType").value(hasItem(DEFAULT_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].sizeBytes").value(hasItem(DEFAULT_SIZE_BYTES.intValue())))
            .andExpect(jsonPath("$.[*].sha256").value(hasItem(DEFAULT_SHA_256)))
            .andExpect(jsonPath("$.[*].changeSummary").value(hasItem(DEFAULT_CHANGE_SUMMARY)))
            .andExpect(jsonPath("$.[*].createdAt").value(hasItem(sameInstant(DEFAULT_CREATED_AT))))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restDocumentVersionMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultDocumentVersionShouldNotBeFound(String filter) throws Exception {
        restDocumentVersionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restDocumentVersionMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingDocumentVersion() throws Exception {
        // Get the documentVersion
        restDocumentVersionMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingDocumentVersion() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the documentVersion
        DocumentVersion updatedDocumentVersion = documentVersionRepository.findById(documentVersion.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedDocumentVersion are not directly saved in db
        em.detach(updatedDocumentVersion);
        updatedDocumentVersion
            .versionNumber(UPDATED_VERSION_NUMBER)
            .versionLabel(UPDATED_VERSION_LABEL)
            .changeType(UPDATED_CHANGE_TYPE)
            .previousVersionNumber(UPDATED_PREVIOUS_VERSION_NUMBER)
            .originalFileName(UPDATED_ORIGINAL_FILE_NAME)
            .storageKey(UPDATED_STORAGE_KEY)
            .contentType(UPDATED_CONTENT_TYPE)
            .sizeBytes(UPDATED_SIZE_BYTES)
            .sha256(UPDATED_SHA_256)
            .changeSummary(UPDATED_CHANGE_SUMMARY)
            .createdAt(UPDATED_CREATED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        DocumentVersionDTO documentVersionDTO = documentVersionMapper.toDto(updatedDocumentVersion);

        restDocumentVersionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, documentVersionDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(documentVersionDTO))
            )
            .andExpect(status().isOk());

        // Validate the DocumentVersion in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedDocumentVersionToMatchAllProperties(updatedDocumentVersion);
    }

    @Test
    @Transactional
    void putNonExistingDocumentVersion() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        documentVersion.setId(longCount.incrementAndGet());

        // Create the DocumentVersion
        DocumentVersionDTO documentVersionDTO = documentVersionMapper.toDto(documentVersion);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDocumentVersionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, documentVersionDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(documentVersionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DocumentVersion in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchDocumentVersion() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        documentVersion.setId(longCount.incrementAndGet());

        // Create the DocumentVersion
        DocumentVersionDTO documentVersionDTO = documentVersionMapper.toDto(documentVersion);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDocumentVersionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(documentVersionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DocumentVersion in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamDocumentVersion() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        documentVersion.setId(longCount.incrementAndGet());

        // Create the DocumentVersion
        DocumentVersionDTO documentVersionDTO = documentVersionMapper.toDto(documentVersion);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDocumentVersionMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(documentVersionDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DocumentVersion in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateDocumentVersionWithPatch() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the documentVersion using partial update
        DocumentVersion partialUpdatedDocumentVersion = new DocumentVersion();
        partialUpdatedDocumentVersion.setId(documentVersion.getId());

        partialUpdatedDocumentVersion
            .versionNumber(UPDATED_VERSION_NUMBER)
            .originalFileName(UPDATED_ORIGINAL_FILE_NAME)
            .storageKey(UPDATED_STORAGE_KEY)
            .contentType(UPDATED_CONTENT_TYPE)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restDocumentVersionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDocumentVersion.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDocumentVersion))
            )
            .andExpect(status().isOk());

        // Validate the DocumentVersion in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDocumentVersionUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedDocumentVersion, documentVersion),
            getPersistedDocumentVersion(documentVersion)
        );
    }

    @Test
    @Transactional
    void fullUpdateDocumentVersionWithPatch() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the documentVersion using partial update
        DocumentVersion partialUpdatedDocumentVersion = new DocumentVersion();
        partialUpdatedDocumentVersion.setId(documentVersion.getId());

        partialUpdatedDocumentVersion
            .versionNumber(UPDATED_VERSION_NUMBER)
            .versionLabel(UPDATED_VERSION_LABEL)
            .changeType(UPDATED_CHANGE_TYPE)
            .previousVersionNumber(UPDATED_PREVIOUS_VERSION_NUMBER)
            .originalFileName(UPDATED_ORIGINAL_FILE_NAME)
            .storageKey(UPDATED_STORAGE_KEY)
            .contentType(UPDATED_CONTENT_TYPE)
            .sizeBytes(UPDATED_SIZE_BYTES)
            .sha256(UPDATED_SHA_256)
            .changeSummary(UPDATED_CHANGE_SUMMARY)
            .createdAt(UPDATED_CREATED_AT)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restDocumentVersionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDocumentVersion.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDocumentVersion))
            )
            .andExpect(status().isOk());

        // Validate the DocumentVersion in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDocumentVersionUpdatableFieldsEquals(
            partialUpdatedDocumentVersion,
            getPersistedDocumentVersion(partialUpdatedDocumentVersion)
        );
    }

    @Test
    @Transactional
    void patchNonExistingDocumentVersion() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        documentVersion.setId(longCount.incrementAndGet());

        // Create the DocumentVersion
        DocumentVersionDTO documentVersionDTO = documentVersionMapper.toDto(documentVersion);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDocumentVersionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, documentVersionDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(documentVersionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DocumentVersion in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchDocumentVersion() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        documentVersion.setId(longCount.incrementAndGet());

        // Create the DocumentVersion
        DocumentVersionDTO documentVersionDTO = documentVersionMapper.toDto(documentVersion);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDocumentVersionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(documentVersionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DocumentVersion in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamDocumentVersion() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        documentVersion.setId(longCount.incrementAndGet());

        // Create the DocumentVersion
        DocumentVersionDTO documentVersionDTO = documentVersionMapper.toDto(documentVersion);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDocumentVersionMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(documentVersionDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DocumentVersion in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteDocumentVersion() throws Exception {
        // Initialize the database
        insertedDocumentVersion = documentVersionRepository.saveAndFlush(documentVersion);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the documentVersion
        restDocumentVersionMockMvc
            .perform(delete(ENTITY_API_URL_ID, documentVersion.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return documentVersionRepository.count();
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

    protected DocumentVersion getPersistedDocumentVersion(DocumentVersion documentVersion) {
        return documentVersionRepository.findById(documentVersion.getId()).orElseThrow();
    }

    protected void assertPersistedDocumentVersionToMatchAllProperties(DocumentVersion expectedDocumentVersion) {
        assertDocumentVersionAllPropertiesEquals(expectedDocumentVersion, getPersistedDocumentVersion(expectedDocumentVersion));
    }

    protected void assertPersistedDocumentVersionToMatchUpdatableProperties(DocumentVersion expectedDocumentVersion) {
        assertDocumentVersionAllUpdatablePropertiesEquals(expectedDocumentVersion, getPersistedDocumentVersion(expectedDocumentVersion));
    }
}
