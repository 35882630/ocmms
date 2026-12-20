package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.EquipmentTypeAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.EquipmentType;
import com.ocmms.cmms.domain.EquipmentType;
import com.ocmms.cmms.repository.EquipmentTypeRepository;
import com.ocmms.cmms.service.EquipmentTypeService;
import com.ocmms.cmms.service.dto.EquipmentTypeDTO;
import com.ocmms.cmms.service.mapper.EquipmentTypeMapper;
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
 * Integration tests for the {@link EquipmentTypeResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class EquipmentTypeResourceIT {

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

    private static final String ENTITY_API_URL = "/api/equipment-types";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private EquipmentTypeRepository equipmentTypeRepository;

    @Mock
    private EquipmentTypeRepository equipmentTypeRepositoryMock;

    @Autowired
    private EquipmentTypeMapper equipmentTypeMapper;

    @Mock
    private EquipmentTypeService equipmentTypeServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restEquipmentTypeMockMvc;

    private EquipmentType equipmentType;

    private EquipmentType insertedEquipmentType;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static EquipmentType createEntity() {
        return new EquipmentType()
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
    public static EquipmentType createUpdatedEntity() {
        return new EquipmentType()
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
        equipmentType = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedEquipmentType != null) {
            equipmentTypeRepository.delete(insertedEquipmentType);
            insertedEquipmentType = null;
        }
    }

    @Test
    @Transactional
    void createEquipmentType() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the EquipmentType
        EquipmentTypeDTO equipmentTypeDTO = equipmentTypeMapper.toDto(equipmentType);
        var returnedEquipmentTypeDTO = om.readValue(
            restEquipmentTypeMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(equipmentTypeDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            EquipmentTypeDTO.class
        );

        // Validate the EquipmentType in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedEquipmentType = equipmentTypeMapper.toEntity(returnedEquipmentTypeDTO);
        assertEquipmentTypeUpdatableFieldsEquals(returnedEquipmentType, getPersistedEquipmentType(returnedEquipmentType));

        insertedEquipmentType = returnedEquipmentType;
    }

    @Test
    @Transactional
    void createEquipmentTypeWithExistingId() throws Exception {
        // Create the EquipmentType with an existing ID
        equipmentType.setId(1L);
        EquipmentTypeDTO equipmentTypeDTO = equipmentTypeMapper.toDto(equipmentType);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restEquipmentTypeMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(equipmentTypeDTO)))
            .andExpect(status().isBadRequest());

        // Validate the EquipmentType in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllEquipmentTypes() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList
        restEquipmentTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(equipmentType.getId().intValue())))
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
    void getAllEquipmentTypesWithEagerRelationshipsIsEnabled() throws Exception {
        when(equipmentTypeServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restEquipmentTypeMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(equipmentTypeServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllEquipmentTypesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(equipmentTypeServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restEquipmentTypeMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(equipmentTypeRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getEquipmentType() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get the equipmentType
        restEquipmentTypeMockMvc
            .perform(get(ENTITY_API_URL_ID, equipmentType.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(equipmentType.getId().intValue()))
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
    void getEquipmentTypesByIdFiltering() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        Long id = equipmentType.getId();

        defaultEquipmentTypeFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultEquipmentTypeFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultEquipmentTypeFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where code equals to
        defaultEquipmentTypeFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where code in
        defaultEquipmentTypeFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where code is not null
        defaultEquipmentTypeFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where code contains
        defaultEquipmentTypeFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where code does not contain
        defaultEquipmentTypeFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where description equals to
        defaultEquipmentTypeFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where description in
        defaultEquipmentTypeFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where description is not null
        defaultEquipmentTypeFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where description contains
        defaultEquipmentTypeFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where description does not contain
        defaultEquipmentTypeFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByRootIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where root equals to
        defaultEquipmentTypeFiltering("root.equals=" + DEFAULT_ROOT, "root.equals=" + UPDATED_ROOT);
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByRootIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where root in
        defaultEquipmentTypeFiltering("root.in=" + DEFAULT_ROOT + "," + UPDATED_ROOT, "root.in=" + UPDATED_ROOT);
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByRootIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where root is not null
        defaultEquipmentTypeFiltering("root.specified=true", "root.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where memo equals to
        defaultEquipmentTypeFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where memo in
        defaultEquipmentTypeFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where memo is not null
        defaultEquipmentTypeFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where memo contains
        defaultEquipmentTypeFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where memo does not contain
        defaultEquipmentTypeFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where createdBy equals to
        defaultEquipmentTypeFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where createdBy in
        defaultEquipmentTypeFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where createdBy is not null
        defaultEquipmentTypeFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where createdBy contains
        defaultEquipmentTypeFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where createdBy does not contain
        defaultEquipmentTypeFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where createdDate equals to
        defaultEquipmentTypeFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where createdDate in
        defaultEquipmentTypeFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where createdDate is not null
        defaultEquipmentTypeFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where lastModifiedBy equals to
        defaultEquipmentTypeFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where lastModifiedBy in
        defaultEquipmentTypeFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where lastModifiedBy is not null
        defaultEquipmentTypeFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where lastModifiedBy contains
        defaultEquipmentTypeFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where lastModifiedBy does not contain
        defaultEquipmentTypeFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where lastModifiedDate equals to
        defaultEquipmentTypeFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where lastModifiedDate in
        defaultEquipmentTypeFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        // Get all the equipmentTypeList where lastModifiedDate is not null
        defaultEquipmentTypeFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllEquipmentTypesByParentEquipmentTypeIsEqualToSomething() throws Exception {
        EquipmentType parentEquipmentType;
        if (TestUtil.findAll(em, EquipmentType.class).isEmpty()) {
            equipmentTypeRepository.saveAndFlush(equipmentType);
            parentEquipmentType = EquipmentTypeResourceIT.createEntity();
        } else {
            parentEquipmentType = TestUtil.findAll(em, EquipmentType.class).getFirst();
        }
        em.persist(parentEquipmentType);
        em.flush();
        equipmentType.setParentEquipmentType(parentEquipmentType);
        equipmentTypeRepository.saveAndFlush(equipmentType);
        Long parentEquipmentTypeId = parentEquipmentType.getId();
        // Get all the equipmentTypeList where parentEquipmentType equals to parentEquipmentTypeId
        defaultEquipmentTypeShouldBeFound("parentEquipmentTypeId.equals=" + parentEquipmentTypeId);

        // Get all the equipmentTypeList where parentEquipmentType equals to (parentEquipmentTypeId + 1)
        defaultEquipmentTypeShouldNotBeFound("parentEquipmentTypeId.equals=" + (parentEquipmentTypeId + 1));
    }

    private void defaultEquipmentTypeFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultEquipmentTypeShouldBeFound(shouldBeFound);
        defaultEquipmentTypeShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultEquipmentTypeShouldBeFound(String filter) throws Exception {
        restEquipmentTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(equipmentType.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].root").value(hasItem(DEFAULT_ROOT)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restEquipmentTypeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultEquipmentTypeShouldNotBeFound(String filter) throws Exception {
        restEquipmentTypeMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restEquipmentTypeMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingEquipmentType() throws Exception {
        // Get the equipmentType
        restEquipmentTypeMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingEquipmentType() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the equipmentType
        EquipmentType updatedEquipmentType = equipmentTypeRepository.findById(equipmentType.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedEquipmentType are not directly saved in db
        em.detach(updatedEquipmentType);
        updatedEquipmentType
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .root(UPDATED_ROOT)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        EquipmentTypeDTO equipmentTypeDTO = equipmentTypeMapper.toDto(updatedEquipmentType);

        restEquipmentTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, equipmentTypeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(equipmentTypeDTO))
            )
            .andExpect(status().isOk());

        // Validate the EquipmentType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedEquipmentTypeToMatchAllProperties(updatedEquipmentType);
    }

    @Test
    @Transactional
    void putNonExistingEquipmentType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipmentType.setId(longCount.incrementAndGet());

        // Create the EquipmentType
        EquipmentTypeDTO equipmentTypeDTO = equipmentTypeMapper.toDto(equipmentType);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEquipmentTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, equipmentTypeDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(equipmentTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EquipmentType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchEquipmentType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipmentType.setId(longCount.incrementAndGet());

        // Create the EquipmentType
        EquipmentTypeDTO equipmentTypeDTO = equipmentTypeMapper.toDto(equipmentType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEquipmentTypeMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(equipmentTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EquipmentType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamEquipmentType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipmentType.setId(longCount.incrementAndGet());

        // Create the EquipmentType
        EquipmentTypeDTO equipmentTypeDTO = equipmentTypeMapper.toDto(equipmentType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEquipmentTypeMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(equipmentTypeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the EquipmentType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateEquipmentTypeWithPatch() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the equipmentType using partial update
        EquipmentType partialUpdatedEquipmentType = new EquipmentType();
        partialUpdatedEquipmentType.setId(equipmentType.getId());

        partialUpdatedEquipmentType
            .description(UPDATED_DESCRIPTION)
            .root(UPDATED_ROOT)
            .memo(UPDATED_MEMO)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restEquipmentTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEquipmentType.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEquipmentType))
            )
            .andExpect(status().isOk());

        // Validate the EquipmentType in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEquipmentTypeUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedEquipmentType, equipmentType),
            getPersistedEquipmentType(equipmentType)
        );
    }

    @Test
    @Transactional
    void fullUpdateEquipmentTypeWithPatch() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the equipmentType using partial update
        EquipmentType partialUpdatedEquipmentType = new EquipmentType();
        partialUpdatedEquipmentType.setId(equipmentType.getId());

        partialUpdatedEquipmentType
            .code(UPDATED_CODE)
            .description(UPDATED_DESCRIPTION)
            .root(UPDATED_ROOT)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restEquipmentTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedEquipmentType.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedEquipmentType))
            )
            .andExpect(status().isOk());

        // Validate the EquipmentType in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertEquipmentTypeUpdatableFieldsEquals(partialUpdatedEquipmentType, getPersistedEquipmentType(partialUpdatedEquipmentType));
    }

    @Test
    @Transactional
    void patchNonExistingEquipmentType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipmentType.setId(longCount.incrementAndGet());

        // Create the EquipmentType
        EquipmentTypeDTO equipmentTypeDTO = equipmentTypeMapper.toDto(equipmentType);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restEquipmentTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, equipmentTypeDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(equipmentTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EquipmentType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchEquipmentType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipmentType.setId(longCount.incrementAndGet());

        // Create the EquipmentType
        EquipmentTypeDTO equipmentTypeDTO = equipmentTypeMapper.toDto(equipmentType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEquipmentTypeMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(equipmentTypeDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the EquipmentType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamEquipmentType() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        equipmentType.setId(longCount.incrementAndGet());

        // Create the EquipmentType
        EquipmentTypeDTO equipmentTypeDTO = equipmentTypeMapper.toDto(equipmentType);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restEquipmentTypeMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(equipmentTypeDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the EquipmentType in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteEquipmentType() throws Exception {
        // Initialize the database
        insertedEquipmentType = equipmentTypeRepository.saveAndFlush(equipmentType);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the equipmentType
        restEquipmentTypeMockMvc
            .perform(delete(ENTITY_API_URL_ID, equipmentType.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return equipmentTypeRepository.count();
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

    protected EquipmentType getPersistedEquipmentType(EquipmentType equipmentType) {
        return equipmentTypeRepository.findById(equipmentType.getId()).orElseThrow();
    }

    protected void assertPersistedEquipmentTypeToMatchAllProperties(EquipmentType expectedEquipmentType) {
        assertEquipmentTypeAllPropertiesEquals(expectedEquipmentType, getPersistedEquipmentType(expectedEquipmentType));
    }

    protected void assertPersistedEquipmentTypeToMatchUpdatableProperties(EquipmentType expectedEquipmentType) {
        assertEquipmentTypeAllUpdatablePropertiesEquals(expectedEquipmentType, getPersistedEquipmentType(expectedEquipmentType));
    }
}
