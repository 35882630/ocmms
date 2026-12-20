package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.EhssCriticalTypeAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.EhssCriticalType;
import com.ocmms.cmms.domain.EhssCriticalType;
import com.ocmms.cmms.repository.EhssCriticalTypeRepository;
import com.ocmms.cmms.service.EhssCriticalTypeService;
import com.ocmms.cmms.service.dto.EhssCriticalTypeDTO;
import com.ocmms.cmms.service.mapper.EhssCriticalTypeMapper;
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
 * Integration tests for the {@link EhssCriticalTypeResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class EhssCriticalTypeResourceIT {

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final Boolean DEFAULT_ROOT = false;
    private static final Boolean UPDATED_ROOT = true;

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_RISK_MATRIX = "AAAAAAAAAA";
    private static final String UPDATED_RISK_MATRIX = "BBBBBBBBBB";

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

    private static final String ENTITY_API_URL = "/api/ehss-critical-types";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private EhssCriticalTypeRepository ehssCriticalTypeRepository;

    @Mock
    private EhssCriticalTypeRepository ehssCriticalTypeRepositoryMock;

    @Autowired
    private EhssCriticalTypeMapper ehssCriticalTypeMapper;

    @Mock
    private EhssCriticalTypeService ehssCriticalTypeServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restEhssCriticalTypeMockMvc;

    private EhssCriticalType ehssCriticalType;

    private EhssCriticalType insertedEhssCriticalType;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EhssCriticalType createEntity() {
        return new EhssCriticalType()
            .code(DEFAULT_CODE)
            .root(DEFAULT_ROOT)
            .description(DEFAULT_DESCRIPTION)
            .riskMatrix(DEFAULT_RISK_MATRIX)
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
    public static EhssCriticalType createUpdatedEntity() {
        return new EhssCriticalType()
            .code(UPDATED_CODE)
            .root(UPDATED_ROOT)
            .description(UPDATED_DESCRIPTION)
            .riskMatrix(UPDATED_RISK_MATRIX)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        ehssCriticalType = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedEhssCriticalType != null) {
            ehssCriticalTypeRepository.delete(insertedEhssCriticalType);
            insertedEhssCriticalType = null;
        }
    }

    @Test
    @Transactional
    void createEhssCriticalType() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the EhssCriticalType
        EhssCriticalTypeDTO ehssCriticalTypeDTO = ehssCriticalTypeMapper.toDto(ehssCriticalType);
        var returnedEhssCriticalTypeDTO = om.readValue(
            restEhssCriticalTypeMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ehssCriticalTypeDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            EhssCriticalTypeDTO.class
        );

        // Validate the EhssCriticalType in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedEhssCriticalType = ehssCriticalTypeMapper.toEntity(returnedEhssCriticalTypeDTO);
        assertEhssCriticalTypeUpdatableFieldsEquals(returnedEhssCriticalType, getPersistedEhssCriticalType(returnedEhssCriticalType));

        insertedEhssCriticalType = returnedEhssCriticalType;
    }

    @Test
    @Transactional
    void createEhssCriticalTypeWithExistingId() throws Exception {
        // Create the EhssCriticalType with an existing ID
        ehssCriticalType.setId(1L);
        EhssCriticalTypeDTO ehssCriticalTypeDTO = ehssCriticalTypeMapper.toDto(ehssCriticalType);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restEhssCriticalTypeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ehssCriticalTypeDTO)))
            .andExpect(status().isBadRequest());

        // Validate the EhssCriticalType in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypes() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList
        restEhssCriticalTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(ehssCriticalType.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].root").value(hasItem(DEFAULT_ROOT)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].riskMatrix").value(hasItem(DEFAULT_RISK_MATRIX)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllEhssCriticalTypesWithEagerRelationshipsIsEnabled() throws Exception {
        when(ehssCriticalTypeServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restEhssCriticalTypeMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(ehssCriticalTypeServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllEhssCriticalTypesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(ehssCriticalTypeServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restEhssCriticalTypeMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(ehssCriticalTypeRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getEhssCriticalType() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get the ehssCriticalType
        restEhssCriticalTypeMockMvc
            .perform(get(ENTITY_API_URL_ID, ehssCriticalType.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(ehssCriticalType.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.root").value(DEFAULT_ROOT))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.riskMatrix").value(DEFAULT_RISK_MATRIX))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getEhssCriticalTypesByIdFiltering() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        Long id = ehssCriticalType.getId();

        defaultEhssCriticalTypeFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultEhssCriticalTypeFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultEhssCriticalTypeFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where code equals to
        defaultEhssCriticalTypeFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where code in
        defaultEhssCriticalTypeFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where code is not null
        defaultEhssCriticalTypeFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where code contains
        defaultEhssCriticalTypeFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where code does not contain
        defaultEhssCriticalTypeFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByRootIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where root equals to
        defaultEhssCriticalTypeFiltering("root.equals=" + DEFAULT_ROOT, "root.equals=" + UPDATED_ROOT);
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByRootIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where root in
        defaultEhssCriticalTypeFiltering("root.in=" + DEFAULT_ROOT + "," + UPDATED_ROOT, "root.in=" + UPDATED_ROOT);
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByRootIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where root is not null
        defaultEhssCriticalTypeFiltering("root.specified=true", "root.specified=false");
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where description equals to
        defaultEhssCriticalTypeFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where description in
        defaultEhssCriticalTypeFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where description is not null
        defaultEhssCriticalTypeFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where description contains
        defaultEhssCriticalTypeFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where description does not contain
        defaultEhssCriticalTypeFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByRiskMatrixIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where riskMatrix equals to
        defaultEhssCriticalTypeFiltering("riskMatrix.equals=" + DEFAULT_RISK_MATRIX, "riskMatrix.equals=" + UPDATED_RISK_MATRIX);
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByRiskMatrixIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where riskMatrix in
        defaultEhssCriticalTypeFiltering(
            "riskMatrix.in=" + DEFAULT_RISK_MATRIX + "," + UPDATED_RISK_MATRIX,
            "riskMatrix.in=" + UPDATED_RISK_MATRIX
        );
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByRiskMatrixIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where riskMatrix is not null
        defaultEhssCriticalTypeFiltering("riskMatrix.specified=true", "riskMatrix.specified=false");
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByRiskMatrixContainsSomething() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where riskMatrix contains
        defaultEhssCriticalTypeFiltering("riskMatrix.contains=" + DEFAULT_RISK_MATRIX, "riskMatrix.contains=" + UPDATED_RISK_MATRIX);
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByRiskMatrixNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where riskMatrix does not contain
        defaultEhssCriticalTypeFiltering(
            "riskMatrix.doesNotContain=" + UPDATED_RISK_MATRIX,
            "riskMatrix.doesNotContain=" + DEFAULT_RISK_MATRIX
        );
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where memo equals to
        defaultEhssCriticalTypeFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where memo in
        defaultEhssCriticalTypeFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where memo is not null
        defaultEhssCriticalTypeFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where memo contains
        defaultEhssCriticalTypeFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where memo does not contain
        defaultEhssCriticalTypeFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where createdBy equals to
        defaultEhssCriticalTypeFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where createdBy in
        defaultEhssCriticalTypeFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where createdBy is not null
        defaultEhssCriticalTypeFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where createdBy contains
        defaultEhssCriticalTypeFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where createdBy does not contain
        defaultEhssCriticalTypeFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where createdDate equals to
        defaultEhssCriticalTypeFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where createdDate in
        defaultEhssCriticalTypeFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where createdDate is not null
        defaultEhssCriticalTypeFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where lastModifiedBy equals to
        defaultEhssCriticalTypeFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where lastModifiedBy in
        defaultEhssCriticalTypeFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where lastModifiedBy is not null
        defaultEhssCriticalTypeFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where lastModifiedBy contains
        defaultEhssCriticalTypeFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where lastModifiedBy does not contain
        defaultEhssCriticalTypeFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where lastModifiedDate equals to
        defaultEhssCriticalTypeFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where lastModifiedDate in
        defaultEhssCriticalTypeFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        // Get all the ehssCriticalTypeList where lastModifiedDate is not null
        defaultEhssCriticalTypeFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllEhssCriticalTypesByParentCriticalTypeIsEqualToSomething() throws Exception {
        EhssCriticalType parentCriticalType;
        if (TestUtil.findAll(em, EhssCriticalType.class).isEmpty()) {
            ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);
            parentCriticalType = EhssCriticalTypeResourceIT.createEntity();
        } else {
            parentCriticalType = TestUtil.findAll(em, EhssCriticalType.class).getFirst();
        }
        em.persist(parentCriticalType);
        em.flush();
        ehssCriticalType.setParentCriticalType(parentCriticalType);
        ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);
        Long parentCriticalTypeId = parentCriticalType.getId();
        // Get all the ehssCriticalTypeList where parentCriticalType equals to parentCriticalTypeId
        defaultEhssCriticalTypeShouldBeFound("parentCriticalTypeId.equals=" + parentCriticalTypeId);

        // Get all the ehssCriticalTypeList where parentCriticalType equals to (parentCriticalTypeId + 1)
        defaultEhssCriticalTypeShouldNotBeFound("parentCriticalTypeId.equals=" + (parentCriticalTypeId + 1));
    }

    private void defaultEhssCriticalTypeFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultEhssCriticalTypeShouldBeFound(shouldBeFound);
        defaultEhssCriticalTypeShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultEhssCriticalTypeShouldBeFound(String filter) throws Exception {
        restEhssCriticalTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(ehssCriticalType.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].root").value(hasItem(DEFAULT_ROOT)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].riskMatrix").value(hasItem(DEFAULT_RISK_MATRIX)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restEhssCriticalTypeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultEhssCriticalTypeShouldNotBeFound(String filter) throws Exception {
        restEhssCriticalTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restEhssCriticalTypeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingEhssCriticalType() throws Exception {
        // Get the ehssCriticalType
        restEhssCriticalTypeMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingEhssCriticalType() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the ehssCriticalType
        EhssCriticalType updatedEhssCriticalType = ehssCriticalTypeRepository.findById(ehssCriticalType.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedEhssCriticalType are not directly saved in db
        em.detach(updatedEhssCriticalType);
        updatedEhssCriticalType
            .code(UPDATED_CODE)
            .root(UPDATED_ROOT)
            .description(UPDATED_DESCRIPTION)
            .riskMatrix(UPDATED_RISK_MATRIX)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        EhssCriticalTypeDTO ehssCriticalTypeDTO = ehssCriticalTypeMapper.toDto(updatedEhssCriticalType);

        restEhssCriticalTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, ehssCriticalTypeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(ehssCriticalTypeDTO))
            )
            .andExpect(status().isOk());

        // Validate the EhssCriticalType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedEhssCriticalTypeToMatchAllProperties(updatedEhssCriticalType);
    }

    @Test
    @Transactional
    void putNonExistingEhssCriticalType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ehssCriticalType.setId(longCount.incrementAndGet());

        // Create the EhssCriticalType
        EhssCriticalTypeDTO ehssCriticalTypeDTO = ehssCriticalTypeMapper.toDto(ehssCriticalType);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEhssCriticalTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, ehssCriticalTypeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(ehssCriticalTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EhssCriticalType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchEhssCriticalType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ehssCriticalType.setId(longCount.incrementAndGet());

        // Create the EhssCriticalType
        EhssCriticalTypeDTO ehssCriticalTypeDTO = ehssCriticalTypeMapper.toDto(ehssCriticalType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEhssCriticalTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(ehssCriticalTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EhssCriticalType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamEhssCriticalType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ehssCriticalType.setId(longCount.incrementAndGet());

        // Create the EhssCriticalType
        EhssCriticalTypeDTO ehssCriticalTypeDTO = ehssCriticalTypeMapper.toDto(ehssCriticalType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEhssCriticalTypeMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ehssCriticalTypeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the EhssCriticalType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateEhssCriticalTypeWithPatch() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the ehssCriticalType using partial update
        EhssCriticalType partialUpdatedEhssCriticalType = new EhssCriticalType();
        partialUpdatedEhssCriticalType.setId(ehssCriticalType.getId());

        partialUpdatedEhssCriticalType
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE);

        restEhssCriticalTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEhssCriticalType.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEhssCriticalType))
            )
            .andExpect(status().isOk());

        // Validate the EhssCriticalType in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEhssCriticalTypeUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedEhssCriticalType, ehssCriticalType),
            getPersistedEhssCriticalType(ehssCriticalType)
        );
    }

    @Test
    @Transactional
    void fullUpdateEhssCriticalTypeWithPatch() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the ehssCriticalType using partial update
        EhssCriticalType partialUpdatedEhssCriticalType = new EhssCriticalType();
        partialUpdatedEhssCriticalType.setId(ehssCriticalType.getId());

        partialUpdatedEhssCriticalType
            .code(UPDATED_CODE)
            .root(UPDATED_ROOT)
            .description(UPDATED_DESCRIPTION)
            .riskMatrix(UPDATED_RISK_MATRIX)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restEhssCriticalTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEhssCriticalType.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEhssCriticalType))
            )
            .andExpect(status().isOk());

        // Validate the EhssCriticalType in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEhssCriticalTypeUpdatableFieldsEquals(
            partialUpdatedEhssCriticalType,
            getPersistedEhssCriticalType(partialUpdatedEhssCriticalType)
        );
    }

    @Test
    @Transactional
    void patchNonExistingEhssCriticalType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ehssCriticalType.setId(longCount.incrementAndGet());

        // Create the EhssCriticalType
        EhssCriticalTypeDTO ehssCriticalTypeDTO = ehssCriticalTypeMapper.toDto(ehssCriticalType);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEhssCriticalTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, ehssCriticalTypeDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(ehssCriticalTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EhssCriticalType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchEhssCriticalType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ehssCriticalType.setId(longCount.incrementAndGet());

        // Create the EhssCriticalType
        EhssCriticalTypeDTO ehssCriticalTypeDTO = ehssCriticalTypeMapper.toDto(ehssCriticalType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEhssCriticalTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(ehssCriticalTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EhssCriticalType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamEhssCriticalType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ehssCriticalType.setId(longCount.incrementAndGet());

        // Create the EhssCriticalType
        EhssCriticalTypeDTO ehssCriticalTypeDTO = ehssCriticalTypeMapper.toDto(ehssCriticalType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEhssCriticalTypeMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(ehssCriticalTypeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the EhssCriticalType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteEhssCriticalType() throws Exception {
        // Initialize the database
        insertedEhssCriticalType = ehssCriticalTypeRepository.saveAndFlush(ehssCriticalType);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the ehssCriticalType
        restEhssCriticalTypeMockMvc
            .perform(delete(ENTITY_API_URL_ID, ehssCriticalType.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return ehssCriticalTypeRepository.count();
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

    protected EhssCriticalType getPersistedEhssCriticalType(EhssCriticalType ehssCriticalType) {
        return ehssCriticalTypeRepository.findById(ehssCriticalType.getId()).orElseThrow();
    }

    protected void assertPersistedEhssCriticalTypeToMatchAllProperties(EhssCriticalType expectedEhssCriticalType) {
        assertEhssCriticalTypeAllPropertiesEquals(expectedEhssCriticalType, getPersistedEhssCriticalType(expectedEhssCriticalType));
    }

    protected void assertPersistedEhssCriticalTypeToMatchUpdatableProperties(EhssCriticalType expectedEhssCriticalType) {
        assertEhssCriticalTypeAllUpdatablePropertiesEquals(
            expectedEhssCriticalType,
            getPersistedEhssCriticalType(expectedEhssCriticalType)
        );
    }
}
