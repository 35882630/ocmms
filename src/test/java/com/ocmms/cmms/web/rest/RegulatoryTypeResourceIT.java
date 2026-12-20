package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.RegulatoryTypeAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.RegulatoryType;
import com.ocmms.cmms.domain.RegulatoryType;
import com.ocmms.cmms.repository.RegulatoryTypeRepository;
import com.ocmms.cmms.service.RegulatoryTypeService;
import com.ocmms.cmms.service.dto.RegulatoryTypeDTO;
import com.ocmms.cmms.service.mapper.RegulatoryTypeMapper;
import jakarta.persistence.EntityManager;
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
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link RegulatoryTypeResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class RegulatoryTypeResourceIT {

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final Boolean DEFAULT_ROOT = false;
    private static final Boolean UPDATED_ROOT = true;

    private static final String DEFAULT_MEMO = "AAAAAAAAAA";
    private static final String UPDATED_MEMO = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/regulatory-types";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private RegulatoryTypeRepository regulatoryTypeRepository;

    @Mock
    private RegulatoryTypeRepository regulatoryTypeRepositoryMock;

    @Autowired
    private RegulatoryTypeMapper regulatoryTypeMapper;

    @Mock
    private RegulatoryTypeService regulatoryTypeServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restRegulatoryTypeMockMvc;

    private RegulatoryType regulatoryType;

    private RegulatoryType insertedRegulatoryType;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static RegulatoryType createEntity() {
        return new RegulatoryType()
            .code(DEFAULT_CODE)
            .description(DEFAULT_DESCRIPTION)
            .root(DEFAULT_ROOT)
            .memo(DEFAULT_MEMO)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static RegulatoryType createUpdatedEntity() {
        return new RegulatoryType()
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .root(UPDATED_ROOT)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        regulatoryType = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedRegulatoryType != null) {
            regulatoryTypeRepository.delete(insertedRegulatoryType);
            insertedRegulatoryType = null;
        }
    }

    @Test
    @Transactional
    void createRegulatoryType() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the RegulatoryType
        RegulatoryTypeDTO regulatoryTypeDTO = regulatoryTypeMapper.toDto(regulatoryType);
        var returnedRegulatoryTypeDTO = om.readValue(
            restRegulatoryTypeMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(regulatoryTypeDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            RegulatoryTypeDTO.class
        );

        // Validate the RegulatoryType in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedRegulatoryType = regulatoryTypeMapper.toEntity(returnedRegulatoryTypeDTO);
        assertRegulatoryTypeUpdatableFieldsEquals(returnedRegulatoryType, getPersistedRegulatoryType(returnedRegulatoryType));

        insertedRegulatoryType = returnedRegulatoryType;
    }

    @Test
    @Transactional
    void createRegulatoryTypeWithExistingId() throws Exception {
        // Create the RegulatoryType with an existing ID
        regulatoryType.setId(1L);
        RegulatoryTypeDTO regulatoryTypeDTO = regulatoryTypeMapper.toDto(regulatoryType);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restRegulatoryTypeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(regulatoryTypeDTO)))
            .andExpect(status().isBadRequest());

        // Validate the RegulatoryType in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllRegulatoryTypes() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList
        restRegulatoryTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(regulatoryType.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].root").value(hasItem(DEFAULT_ROOT)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllRegulatoryTypesWithEagerRelationshipsIsEnabled() throws Exception {
        when(regulatoryTypeServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restRegulatoryTypeMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(regulatoryTypeServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllRegulatoryTypesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(regulatoryTypeServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restRegulatoryTypeMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(regulatoryTypeRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getRegulatoryType() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get the regulatoryType
        restRegulatoryTypeMockMvc
            .perform(get(ENTITY_API_URL_ID, regulatoryType.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(regulatoryType.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.root").value(DEFAULT_ROOT))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getRegulatoryTypesByIdFiltering() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        Long id = regulatoryType.getId();

        defaultRegulatoryTypeFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultRegulatoryTypeFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultRegulatoryTypeFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where code equals to
        defaultRegulatoryTypeFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where code in
        defaultRegulatoryTypeFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where code is not null
        defaultRegulatoryTypeFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where code contains
        defaultRegulatoryTypeFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where code does not contain
        defaultRegulatoryTypeFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where description equals to
        defaultRegulatoryTypeFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where description in
        defaultRegulatoryTypeFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where description is not null
        defaultRegulatoryTypeFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where description contains
        defaultRegulatoryTypeFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where description does not contain
        defaultRegulatoryTypeFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByRootIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where root equals to
        defaultRegulatoryTypeFiltering("root.equals=" + DEFAULT_ROOT, "root.equals=" + UPDATED_ROOT);
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByRootIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where root in
        defaultRegulatoryTypeFiltering("root.in=" + DEFAULT_ROOT + "," + UPDATED_ROOT, "root.in=" + UPDATED_ROOT);
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByRootIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where root is not null
        defaultRegulatoryTypeFiltering("root.specified=true", "root.specified=false");
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where memo equals to
        defaultRegulatoryTypeFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where memo in
        defaultRegulatoryTypeFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where memo is not null
        defaultRegulatoryTypeFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where memo contains
        defaultRegulatoryTypeFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where memo does not contain
        defaultRegulatoryTypeFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where createdBy equals to
        defaultRegulatoryTypeFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where createdBy in
        defaultRegulatoryTypeFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where createdBy is not null
        defaultRegulatoryTypeFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where createdBy contains
        defaultRegulatoryTypeFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where createdBy does not contain
        defaultRegulatoryTypeFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where createdDate equals to
        defaultRegulatoryTypeFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where createdDate in
        defaultRegulatoryTypeFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where createdDate is not null
        defaultRegulatoryTypeFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where lastModifiedBy equals to
        defaultRegulatoryTypeFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where lastModifiedBy in
        defaultRegulatoryTypeFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where lastModifiedBy is not null
        defaultRegulatoryTypeFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where lastModifiedBy contains
        defaultRegulatoryTypeFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where lastModifiedBy does not contain
        defaultRegulatoryTypeFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where lastModifiedDate equals to
        defaultRegulatoryTypeFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where lastModifiedDate in
        defaultRegulatoryTypeFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        // Get all the regulatoryTypeList where lastModifiedDate is not null
        defaultRegulatoryTypeFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllRegulatoryTypesByParentTypeIsEqualToSomething() throws Exception {
        RegulatoryType parentType;
        if (TestUtil.findAll(em, RegulatoryType.class).isEmpty()) {
            regulatoryTypeRepository.saveAndFlush(regulatoryType);
            parentType = RegulatoryTypeResourceIT.createEntity();
        } else {
            parentType = TestUtil.findAll(em, RegulatoryType.class).getFirst();
        }
        em.persist(parentType);
        em.flush();
        regulatoryType.setParentType(parentType);
        regulatoryTypeRepository.saveAndFlush(regulatoryType);
        Long parentTypeId = parentType.getId();
        // Get all the regulatoryTypeList where parentType equals to parentTypeId
        defaultRegulatoryTypeShouldBeFound("parentTypeId.equals=" + parentTypeId);

        // Get all the regulatoryTypeList where parentType equals to (parentTypeId + 1)
        defaultRegulatoryTypeShouldNotBeFound("parentTypeId.equals=" + (parentTypeId + 1));
    }

    private void defaultRegulatoryTypeFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultRegulatoryTypeShouldBeFound(shouldBeFound);
        defaultRegulatoryTypeShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultRegulatoryTypeShouldBeFound(String filter) throws Exception {
        restRegulatoryTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(regulatoryType.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].root").value(hasItem(DEFAULT_ROOT)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restRegulatoryTypeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultRegulatoryTypeShouldNotBeFound(String filter) throws Exception {
        restRegulatoryTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restRegulatoryTypeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingRegulatoryType() throws Exception {
        // Get the regulatoryType
        restRegulatoryTypeMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingRegulatoryType() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the regulatoryType
        RegulatoryType updatedRegulatoryType = regulatoryTypeRepository.findById(regulatoryType.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedRegulatoryType are not directly saved in db
        em.detach(updatedRegulatoryType);
        updatedRegulatoryType
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .root(UPDATED_ROOT)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        RegulatoryTypeDTO regulatoryTypeDTO = regulatoryTypeMapper.toDto(updatedRegulatoryType);

        restRegulatoryTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, regulatoryTypeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(regulatoryTypeDTO))
            )
            .andExpect(status().isOk());

        // Validate the RegulatoryType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedRegulatoryTypeToMatchAllProperties(updatedRegulatoryType);
    }

    @Test
    @Transactional
    void putNonExistingRegulatoryType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        regulatoryType.setId(longCount.incrementAndGet());

        // Create the RegulatoryType
        RegulatoryTypeDTO regulatoryTypeDTO = regulatoryTypeMapper.toDto(regulatoryType);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRegulatoryTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, regulatoryTypeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(regulatoryTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RegulatoryType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchRegulatoryType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        regulatoryType.setId(longCount.incrementAndGet());

        // Create the RegulatoryType
        RegulatoryTypeDTO regulatoryTypeDTO = regulatoryTypeMapper.toDto(regulatoryType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRegulatoryTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(regulatoryTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RegulatoryType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamRegulatoryType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        regulatoryType.setId(longCount.incrementAndGet());

        // Create the RegulatoryType
        RegulatoryTypeDTO regulatoryTypeDTO = regulatoryTypeMapper.toDto(regulatoryType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRegulatoryTypeMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(regulatoryTypeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the RegulatoryType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateRegulatoryTypeWithPatch() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the regulatoryType using partial update
        RegulatoryType partialUpdatedRegulatoryType = new RegulatoryType();
        partialUpdatedRegulatoryType.setId(regulatoryType.getId());

        partialUpdatedRegulatoryType.code(UPDATED_CODE).description(UPDATED_DESCRIPTION).memo(UPDATED_MEMO);

        restRegulatoryTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRegulatoryType.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedRegulatoryType))
            )
            .andExpect(status().isOk());

        // Validate the RegulatoryType in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertRegulatoryTypeUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedRegulatoryType, regulatoryType),
            getPersistedRegulatoryType(regulatoryType)
        );
    }

    @Test
    @Transactional
    void fullUpdateRegulatoryTypeWithPatch() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the regulatoryType using partial update
        RegulatoryType partialUpdatedRegulatoryType = new RegulatoryType();
        partialUpdatedRegulatoryType.setId(regulatoryType.getId());

        partialUpdatedRegulatoryType
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .root(UPDATED_ROOT)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restRegulatoryTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRegulatoryType.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedRegulatoryType))
            )
            .andExpect(status().isOk());

        // Validate the RegulatoryType in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertRegulatoryTypeUpdatableFieldsEquals(partialUpdatedRegulatoryType, getPersistedRegulatoryType(partialUpdatedRegulatoryType));
    }

    @Test
    @Transactional
    void patchNonExistingRegulatoryType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        regulatoryType.setId(longCount.incrementAndGet());

        // Create the RegulatoryType
        RegulatoryTypeDTO regulatoryTypeDTO = regulatoryTypeMapper.toDto(regulatoryType);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRegulatoryTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, regulatoryTypeDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(regulatoryTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RegulatoryType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchRegulatoryType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        regulatoryType.setId(longCount.incrementAndGet());

        // Create the RegulatoryType
        RegulatoryTypeDTO regulatoryTypeDTO = regulatoryTypeMapper.toDto(regulatoryType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRegulatoryTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(regulatoryTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the RegulatoryType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamRegulatoryType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        regulatoryType.setId(longCount.incrementAndGet());

        // Create the RegulatoryType
        RegulatoryTypeDTO regulatoryTypeDTO = regulatoryTypeMapper.toDto(regulatoryType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRegulatoryTypeMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(regulatoryTypeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the RegulatoryType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteRegulatoryType() throws Exception {
        // Initialize the database
        insertedRegulatoryType = regulatoryTypeRepository.saveAndFlush(regulatoryType);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the regulatoryType
        restRegulatoryTypeMockMvc
            .perform(delete(ENTITY_API_URL_ID, regulatoryType.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return regulatoryTypeRepository.count();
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

    protected RegulatoryType getPersistedRegulatoryType(RegulatoryType regulatoryType) {
        return regulatoryTypeRepository.findById(regulatoryType.getId()).orElseThrow();
    }

    protected void assertPersistedRegulatoryTypeToMatchAllProperties(RegulatoryType expectedRegulatoryType) {
        assertRegulatoryTypeAllPropertiesEquals(expectedRegulatoryType, getPersistedRegulatoryType(expectedRegulatoryType));
    }

    protected void assertPersistedRegulatoryTypeToMatchUpdatableProperties(RegulatoryType expectedRegulatoryType) {
        assertRegulatoryTypeAllUpdatablePropertiesEquals(expectedRegulatoryType, getPersistedRegulatoryType(expectedRegulatoryType));
    }
}
