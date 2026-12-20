package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ProcessOrderAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.domain.ProcessOrder;
import com.ocmms.cmms.domain.ProductLabelTemplate;
import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.repository.ProcessOrderRepository;
import com.ocmms.cmms.service.ProcessOrderService;
import com.ocmms.cmms.service.dto.ProcessOrderDTO;
import com.ocmms.cmms.service.mapper.ProcessOrderMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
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
 * Integration tests for the {@link ProcessOrderResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ProcessOrderResourceIT {

    private static final String DEFAULT_PROCESS_ORDER = "AAAAAAAAAA";
    private static final String UPDATED_PROCESS_ORDER = "BBBBBBBBBB";

    private static final String DEFAULT_RECIPE_GROUP = "AAAAAAAAAA";
    private static final String UPDATED_RECIPE_GROUP = "BBBBBBBBBB";

    private static final String DEFAULT_RECIPE_GROUP_DESC = "AAAAAAAAAA";
    private static final String UPDATED_RECIPE_GROUP_DESC = "BBBBBBBBBB";

    private static final String DEFAULT_PRODUCT_MATERIAL = "AAAAAAAAAA";
    private static final String UPDATED_PRODUCT_MATERIAL = "BBBBBBBBBB";

    private static final String DEFAULT_PRODUCT_MATERIAL_DESC = "AAAAAAAAAA";
    private static final String UPDATED_PRODUCT_MATERIAL_DESC = "BBBBBBBBBB";

    private static final String DEFAULT_PRODUCT_BATCH = "AAAAAAAAAA";
    private static final String UPDATED_PRODUCT_BATCH = "BBBBBBBBBB";

    private static final String DEFAULT_GRADE = "AAAAAAAAAA";
    private static final String UPDATED_GRADE = "BBBBBBBBBB";

    private static final String DEFAULT_COLOR = "AAAAAAAAAA";
    private static final String UPDATED_COLOR = "BBBBBBBBBB";

    private static final String DEFAULT_MRP_CONTROLLER = "AAAAAAAAAA";
    private static final String UPDATED_MRP_CONTROLLER = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_QUANTITY = new BigDecimal(1);
    private static final BigDecimal UPDATED_QUANTITY = new BigDecimal(2);
    private static final BigDecimal SMALLER_QUANTITY = new BigDecimal(1 - 1);

    private static final String DEFAULT_TRADEMARK = "AAAAAAAAAA";
    private static final String UPDATED_TRADEMARK = "BBBBBBBBBB";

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

    private static final String ENTITY_API_URL = "/api/process-orders";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ProcessOrderRepository processOrderRepository;

    @Mock
    private ProcessOrderRepository processOrderRepositoryMock;

    @Autowired
    private ProcessOrderMapper processOrderMapper;

    @Mock
    private ProcessOrderService processOrderServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restProcessOrderMockMvc;

    private ProcessOrder processOrder;

    private ProcessOrder insertedProcessOrder;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProcessOrder createEntity() {
        return new ProcessOrder()
            .processOrder(DEFAULT_PROCESS_ORDER)
            .recipeGroup(DEFAULT_RECIPE_GROUP)
            .recipeGroupDesc(DEFAULT_RECIPE_GROUP_DESC)
            .productMaterial(DEFAULT_PRODUCT_MATERIAL)
            .productMaterialDesc(DEFAULT_PRODUCT_MATERIAL_DESC)
            .productBatch(DEFAULT_PRODUCT_BATCH)
            .grade(DEFAULT_GRADE)
            .color(DEFAULT_COLOR)
            .mrpController(DEFAULT_MRP_CONTROLLER)
            .quantity(DEFAULT_QUANTITY)
            .trademark(DEFAULT_TRADEMARK)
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
    public static ProcessOrder createUpdatedEntity() {
        return new ProcessOrder()
            .processOrder(UPDATED_PROCESS_ORDER)
            .recipeGroup(UPDATED_RECIPE_GROUP)
            .recipeGroupDesc(UPDATED_RECIPE_GROUP_DESC)
            .productMaterial(UPDATED_PRODUCT_MATERIAL)
            .productMaterialDesc(UPDATED_PRODUCT_MATERIAL_DESC)
            .productBatch(UPDATED_PRODUCT_BATCH)
            .grade(UPDATED_GRADE)
            .color(UPDATED_COLOR)
            .mrpController(UPDATED_MRP_CONTROLLER)
            .quantity(UPDATED_QUANTITY)
            .trademark(UPDATED_TRADEMARK)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        processOrder = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedProcessOrder != null) {
            processOrderRepository.delete(insertedProcessOrder);
            insertedProcessOrder = null;
        }
    }

    @Test
    @Transactional
    void createProcessOrder() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ProcessOrder
        ProcessOrderDTO processOrderDTO = processOrderMapper.toDto(processOrder);
        var returnedProcessOrderDTO = om.readValue(
            restProcessOrderMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(processOrderDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ProcessOrderDTO.class
        );

        // Validate the ProcessOrder in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedProcessOrder = processOrderMapper.toEntity(returnedProcessOrderDTO);
        assertProcessOrderUpdatableFieldsEquals(returnedProcessOrder, getPersistedProcessOrder(returnedProcessOrder));

        insertedProcessOrder = returnedProcessOrder;
    }

    @Test
    @Transactional
    void createProcessOrderWithExistingId() throws Exception {
        // Create the ProcessOrder with an existing ID
        processOrder.setId(1L);
        ProcessOrderDTO processOrderDTO = processOrderMapper.toDto(processOrder);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restProcessOrderMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(processOrderDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ProcessOrder in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllProcessOrders() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList
        restProcessOrderMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(processOrder.getId().intValue())))
            .andExpect(jsonPath("$.[*].processOrder").value(hasItem(DEFAULT_PROCESS_ORDER)))
            .andExpect(jsonPath("$.[*].recipeGroup").value(hasItem(DEFAULT_RECIPE_GROUP)))
            .andExpect(jsonPath("$.[*].recipeGroupDesc").value(hasItem(DEFAULT_RECIPE_GROUP_DESC)))
            .andExpect(jsonPath("$.[*].productMaterial").value(hasItem(DEFAULT_PRODUCT_MATERIAL)))
            .andExpect(jsonPath("$.[*].productMaterialDesc").value(hasItem(DEFAULT_PRODUCT_MATERIAL_DESC)))
            .andExpect(jsonPath("$.[*].productBatch").value(hasItem(DEFAULT_PRODUCT_BATCH)))
            .andExpect(jsonPath("$.[*].grade").value(hasItem(DEFAULT_GRADE)))
            .andExpect(jsonPath("$.[*].color").value(hasItem(DEFAULT_COLOR)))
            .andExpect(jsonPath("$.[*].mrpController").value(hasItem(DEFAULT_MRP_CONTROLLER)))
            .andExpect(jsonPath("$.[*].quantity").value(hasItem(sameNumber(DEFAULT_QUANTITY))))
            .andExpect(jsonPath("$.[*].trademark").value(hasItem(DEFAULT_TRADEMARK)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProcessOrdersWithEagerRelationshipsIsEnabled() throws Exception {
        when(processOrderServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProcessOrderMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(processOrderServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProcessOrdersWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(processOrderServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProcessOrderMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(processOrderRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getProcessOrder() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get the processOrder
        restProcessOrderMockMvc
            .perform(get(ENTITY_API_URL_ID, processOrder.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(processOrder.getId().intValue()))
            .andExpect(jsonPath("$.processOrder").value(DEFAULT_PROCESS_ORDER))
            .andExpect(jsonPath("$.recipeGroup").value(DEFAULT_RECIPE_GROUP))
            .andExpect(jsonPath("$.recipeGroupDesc").value(DEFAULT_RECIPE_GROUP_DESC))
            .andExpect(jsonPath("$.productMaterial").value(DEFAULT_PRODUCT_MATERIAL))
            .andExpect(jsonPath("$.productMaterialDesc").value(DEFAULT_PRODUCT_MATERIAL_DESC))
            .andExpect(jsonPath("$.productBatch").value(DEFAULT_PRODUCT_BATCH))
            .andExpect(jsonPath("$.grade").value(DEFAULT_GRADE))
            .andExpect(jsonPath("$.color").value(DEFAULT_COLOR))
            .andExpect(jsonPath("$.mrpController").value(DEFAULT_MRP_CONTROLLER))
            .andExpect(jsonPath("$.quantity").value(sameNumber(DEFAULT_QUANTITY)))
            .andExpect(jsonPath("$.trademark").value(DEFAULT_TRADEMARK))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getProcessOrdersByIdFiltering() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        Long id = processOrder.getId();

        defaultProcessOrderFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultProcessOrderFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultProcessOrderFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByProcessOrderIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where processOrder equals to
        defaultProcessOrderFiltering("processOrder.equals=" + DEFAULT_PROCESS_ORDER, "processOrder.equals=" + UPDATED_PROCESS_ORDER);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByProcessOrderIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where processOrder in
        defaultProcessOrderFiltering(
            "processOrder.in=" + DEFAULT_PROCESS_ORDER + "," + UPDATED_PROCESS_ORDER,
            "processOrder.in=" + UPDATED_PROCESS_ORDER
        );
    }

    @Test
    @Transactional
    void getAllProcessOrdersByProcessOrderIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where processOrder is not null
        defaultProcessOrderFiltering("processOrder.specified=true", "processOrder.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessOrdersByProcessOrderContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where processOrder contains
        defaultProcessOrderFiltering("processOrder.contains=" + DEFAULT_PROCESS_ORDER, "processOrder.contains=" + UPDATED_PROCESS_ORDER);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByProcessOrderNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where processOrder does not contain
        defaultProcessOrderFiltering(
            "processOrder.doesNotContain=" + UPDATED_PROCESS_ORDER,
            "processOrder.doesNotContain=" + DEFAULT_PROCESS_ORDER
        );
    }

    @Test
    @Transactional
    void getAllProcessOrdersByRecipeGroupIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where recipeGroup equals to
        defaultProcessOrderFiltering("recipeGroup.equals=" + DEFAULT_RECIPE_GROUP, "recipeGroup.equals=" + UPDATED_RECIPE_GROUP);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByRecipeGroupIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where recipeGroup in
        defaultProcessOrderFiltering(
            "recipeGroup.in=" + DEFAULT_RECIPE_GROUP + "," + UPDATED_RECIPE_GROUP,
            "recipeGroup.in=" + UPDATED_RECIPE_GROUP
        );
    }

    @Test
    @Transactional
    void getAllProcessOrdersByRecipeGroupIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where recipeGroup is not null
        defaultProcessOrderFiltering("recipeGroup.specified=true", "recipeGroup.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessOrdersByRecipeGroupContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where recipeGroup contains
        defaultProcessOrderFiltering("recipeGroup.contains=" + DEFAULT_RECIPE_GROUP, "recipeGroup.contains=" + UPDATED_RECIPE_GROUP);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByRecipeGroupNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where recipeGroup does not contain
        defaultProcessOrderFiltering(
            "recipeGroup.doesNotContain=" + UPDATED_RECIPE_GROUP,
            "recipeGroup.doesNotContain=" + DEFAULT_RECIPE_GROUP
        );
    }

    @Test
    @Transactional
    void getAllProcessOrdersByRecipeGroupDescIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where recipeGroupDesc equals to
        defaultProcessOrderFiltering(
            "recipeGroupDesc.equals=" + DEFAULT_RECIPE_GROUP_DESC,
            "recipeGroupDesc.equals=" + UPDATED_RECIPE_GROUP_DESC
        );
    }

    @Test
    @Transactional
    void getAllProcessOrdersByRecipeGroupDescIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where recipeGroupDesc in
        defaultProcessOrderFiltering(
            "recipeGroupDesc.in=" + DEFAULT_RECIPE_GROUP_DESC + "," + UPDATED_RECIPE_GROUP_DESC,
            "recipeGroupDesc.in=" + UPDATED_RECIPE_GROUP_DESC
        );
    }

    @Test
    @Transactional
    void getAllProcessOrdersByRecipeGroupDescIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where recipeGroupDesc is not null
        defaultProcessOrderFiltering("recipeGroupDesc.specified=true", "recipeGroupDesc.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessOrdersByRecipeGroupDescContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where recipeGroupDesc contains
        defaultProcessOrderFiltering(
            "recipeGroupDesc.contains=" + DEFAULT_RECIPE_GROUP_DESC,
            "recipeGroupDesc.contains=" + UPDATED_RECIPE_GROUP_DESC
        );
    }

    @Test
    @Transactional
    void getAllProcessOrdersByRecipeGroupDescNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where recipeGroupDesc does not contain
        defaultProcessOrderFiltering(
            "recipeGroupDesc.doesNotContain=" + UPDATED_RECIPE_GROUP_DESC,
            "recipeGroupDesc.doesNotContain=" + DEFAULT_RECIPE_GROUP_DESC
        );
    }

    @Test
    @Transactional
    void getAllProcessOrdersByProductMaterialIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where productMaterial equals to
        defaultProcessOrderFiltering(
            "productMaterial.equals=" + DEFAULT_PRODUCT_MATERIAL,
            "productMaterial.equals=" + UPDATED_PRODUCT_MATERIAL
        );
    }

    @Test
    @Transactional
    void getAllProcessOrdersByProductMaterialIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where productMaterial in
        defaultProcessOrderFiltering(
            "productMaterial.in=" + DEFAULT_PRODUCT_MATERIAL + "," + UPDATED_PRODUCT_MATERIAL,
            "productMaterial.in=" + UPDATED_PRODUCT_MATERIAL
        );
    }

    @Test
    @Transactional
    void getAllProcessOrdersByProductMaterialIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where productMaterial is not null
        defaultProcessOrderFiltering("productMaterial.specified=true", "productMaterial.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessOrdersByProductMaterialContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where productMaterial contains
        defaultProcessOrderFiltering(
            "productMaterial.contains=" + DEFAULT_PRODUCT_MATERIAL,
            "productMaterial.contains=" + UPDATED_PRODUCT_MATERIAL
        );
    }

    @Test
    @Transactional
    void getAllProcessOrdersByProductMaterialNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where productMaterial does not contain
        defaultProcessOrderFiltering(
            "productMaterial.doesNotContain=" + UPDATED_PRODUCT_MATERIAL,
            "productMaterial.doesNotContain=" + DEFAULT_PRODUCT_MATERIAL
        );
    }

    @Test
    @Transactional
    void getAllProcessOrdersByProductMaterialDescIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where productMaterialDesc equals to
        defaultProcessOrderFiltering(
            "productMaterialDesc.equals=" + DEFAULT_PRODUCT_MATERIAL_DESC,
            "productMaterialDesc.equals=" + UPDATED_PRODUCT_MATERIAL_DESC
        );
    }

    @Test
    @Transactional
    void getAllProcessOrdersByProductMaterialDescIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where productMaterialDesc in
        defaultProcessOrderFiltering(
            "productMaterialDesc.in=" + DEFAULT_PRODUCT_MATERIAL_DESC + "," + UPDATED_PRODUCT_MATERIAL_DESC,
            "productMaterialDesc.in=" + UPDATED_PRODUCT_MATERIAL_DESC
        );
    }

    @Test
    @Transactional
    void getAllProcessOrdersByProductMaterialDescIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where productMaterialDesc is not null
        defaultProcessOrderFiltering("productMaterialDesc.specified=true", "productMaterialDesc.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessOrdersByProductMaterialDescContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where productMaterialDesc contains
        defaultProcessOrderFiltering(
            "productMaterialDesc.contains=" + DEFAULT_PRODUCT_MATERIAL_DESC,
            "productMaterialDesc.contains=" + UPDATED_PRODUCT_MATERIAL_DESC
        );
    }

    @Test
    @Transactional
    void getAllProcessOrdersByProductMaterialDescNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where productMaterialDesc does not contain
        defaultProcessOrderFiltering(
            "productMaterialDesc.doesNotContain=" + UPDATED_PRODUCT_MATERIAL_DESC,
            "productMaterialDesc.doesNotContain=" + DEFAULT_PRODUCT_MATERIAL_DESC
        );
    }

    @Test
    @Transactional
    void getAllProcessOrdersByProductBatchIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where productBatch equals to
        defaultProcessOrderFiltering("productBatch.equals=" + DEFAULT_PRODUCT_BATCH, "productBatch.equals=" + UPDATED_PRODUCT_BATCH);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByProductBatchIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where productBatch in
        defaultProcessOrderFiltering(
            "productBatch.in=" + DEFAULT_PRODUCT_BATCH + "," + UPDATED_PRODUCT_BATCH,
            "productBatch.in=" + UPDATED_PRODUCT_BATCH
        );
    }

    @Test
    @Transactional
    void getAllProcessOrdersByProductBatchIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where productBatch is not null
        defaultProcessOrderFiltering("productBatch.specified=true", "productBatch.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessOrdersByProductBatchContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where productBatch contains
        defaultProcessOrderFiltering("productBatch.contains=" + DEFAULT_PRODUCT_BATCH, "productBatch.contains=" + UPDATED_PRODUCT_BATCH);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByProductBatchNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where productBatch does not contain
        defaultProcessOrderFiltering(
            "productBatch.doesNotContain=" + UPDATED_PRODUCT_BATCH,
            "productBatch.doesNotContain=" + DEFAULT_PRODUCT_BATCH
        );
    }

    @Test
    @Transactional
    void getAllProcessOrdersByGradeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where grade equals to
        defaultProcessOrderFiltering("grade.equals=" + DEFAULT_GRADE, "grade.equals=" + UPDATED_GRADE);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByGradeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where grade in
        defaultProcessOrderFiltering("grade.in=" + DEFAULT_GRADE + "," + UPDATED_GRADE, "grade.in=" + UPDATED_GRADE);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByGradeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where grade is not null
        defaultProcessOrderFiltering("grade.specified=true", "grade.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessOrdersByGradeContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where grade contains
        defaultProcessOrderFiltering("grade.contains=" + DEFAULT_GRADE, "grade.contains=" + UPDATED_GRADE);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByGradeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where grade does not contain
        defaultProcessOrderFiltering("grade.doesNotContain=" + UPDATED_GRADE, "grade.doesNotContain=" + DEFAULT_GRADE);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByColorIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where color equals to
        defaultProcessOrderFiltering("color.equals=" + DEFAULT_COLOR, "color.equals=" + UPDATED_COLOR);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByColorIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where color in
        defaultProcessOrderFiltering("color.in=" + DEFAULT_COLOR + "," + UPDATED_COLOR, "color.in=" + UPDATED_COLOR);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByColorIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where color is not null
        defaultProcessOrderFiltering("color.specified=true", "color.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessOrdersByColorContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where color contains
        defaultProcessOrderFiltering("color.contains=" + DEFAULT_COLOR, "color.contains=" + UPDATED_COLOR);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByColorNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where color does not contain
        defaultProcessOrderFiltering("color.doesNotContain=" + UPDATED_COLOR, "color.doesNotContain=" + DEFAULT_COLOR);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByMrpControllerIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where mrpController equals to
        defaultProcessOrderFiltering("mrpController.equals=" + DEFAULT_MRP_CONTROLLER, "mrpController.equals=" + UPDATED_MRP_CONTROLLER);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByMrpControllerIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where mrpController in
        defaultProcessOrderFiltering(
            "mrpController.in=" + DEFAULT_MRP_CONTROLLER + "," + UPDATED_MRP_CONTROLLER,
            "mrpController.in=" + UPDATED_MRP_CONTROLLER
        );
    }

    @Test
    @Transactional
    void getAllProcessOrdersByMrpControllerIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where mrpController is not null
        defaultProcessOrderFiltering("mrpController.specified=true", "mrpController.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessOrdersByMrpControllerContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where mrpController contains
        defaultProcessOrderFiltering(
            "mrpController.contains=" + DEFAULT_MRP_CONTROLLER,
            "mrpController.contains=" + UPDATED_MRP_CONTROLLER
        );
    }

    @Test
    @Transactional
    void getAllProcessOrdersByMrpControllerNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where mrpController does not contain
        defaultProcessOrderFiltering(
            "mrpController.doesNotContain=" + UPDATED_MRP_CONTROLLER,
            "mrpController.doesNotContain=" + DEFAULT_MRP_CONTROLLER
        );
    }

    @Test
    @Transactional
    void getAllProcessOrdersByQuantityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where quantity equals to
        defaultProcessOrderFiltering("quantity.equals=" + DEFAULT_QUANTITY, "quantity.equals=" + UPDATED_QUANTITY);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByQuantityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where quantity in
        defaultProcessOrderFiltering("quantity.in=" + DEFAULT_QUANTITY + "," + UPDATED_QUANTITY, "quantity.in=" + UPDATED_QUANTITY);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByQuantityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where quantity is not null
        defaultProcessOrderFiltering("quantity.specified=true", "quantity.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessOrdersByQuantityIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where quantity is greater than or equal to
        defaultProcessOrderFiltering("quantity.greaterThanOrEqual=" + DEFAULT_QUANTITY, "quantity.greaterThanOrEqual=" + UPDATED_QUANTITY);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByQuantityIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where quantity is less than or equal to
        defaultProcessOrderFiltering("quantity.lessThanOrEqual=" + DEFAULT_QUANTITY, "quantity.lessThanOrEqual=" + SMALLER_QUANTITY);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByQuantityIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where quantity is less than
        defaultProcessOrderFiltering("quantity.lessThan=" + UPDATED_QUANTITY, "quantity.lessThan=" + DEFAULT_QUANTITY);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByQuantityIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where quantity is greater than
        defaultProcessOrderFiltering("quantity.greaterThan=" + SMALLER_QUANTITY, "quantity.greaterThan=" + DEFAULT_QUANTITY);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByTrademarkIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where trademark equals to
        defaultProcessOrderFiltering("trademark.equals=" + DEFAULT_TRADEMARK, "trademark.equals=" + UPDATED_TRADEMARK);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByTrademarkIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where trademark in
        defaultProcessOrderFiltering("trademark.in=" + DEFAULT_TRADEMARK + "," + UPDATED_TRADEMARK, "trademark.in=" + UPDATED_TRADEMARK);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByTrademarkIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where trademark is not null
        defaultProcessOrderFiltering("trademark.specified=true", "trademark.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessOrdersByTrademarkContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where trademark contains
        defaultProcessOrderFiltering("trademark.contains=" + DEFAULT_TRADEMARK, "trademark.contains=" + UPDATED_TRADEMARK);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByTrademarkNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where trademark does not contain
        defaultProcessOrderFiltering("trademark.doesNotContain=" + UPDATED_TRADEMARK, "trademark.doesNotContain=" + DEFAULT_TRADEMARK);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where memo equals to
        defaultProcessOrderFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where memo in
        defaultProcessOrderFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where memo is not null
        defaultProcessOrderFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessOrdersByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where memo contains
        defaultProcessOrderFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where memo does not contain
        defaultProcessOrderFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where createdBy equals to
        defaultProcessOrderFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where createdBy in
        defaultProcessOrderFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where createdBy is not null
        defaultProcessOrderFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessOrdersByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where createdBy contains
        defaultProcessOrderFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where createdBy does not contain
        defaultProcessOrderFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where createdDate equals to
        defaultProcessOrderFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllProcessOrdersByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where createdDate in
        defaultProcessOrderFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProcessOrdersByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where createdDate is not null
        defaultProcessOrderFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessOrdersByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where lastModifiedBy equals to
        defaultProcessOrderFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProcessOrdersByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where lastModifiedBy in
        defaultProcessOrderFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProcessOrdersByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where lastModifiedBy is not null
        defaultProcessOrderFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessOrdersByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where lastModifiedBy contains
        defaultProcessOrderFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProcessOrdersByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where lastModifiedBy does not contain
        defaultProcessOrderFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProcessOrdersByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where lastModifiedDate equals to
        defaultProcessOrderFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProcessOrdersByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where lastModifiedDate in
        defaultProcessOrderFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProcessOrdersByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        // Get all the processOrderList where lastModifiedDate is not null
        defaultProcessOrderFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessOrdersByUnitOfMeasureIsEqualToSomething() throws Exception {
        UnitOfMeasure unitOfMeasure;
        if (TestUtil.findAll(em, UnitOfMeasure.class).isEmpty()) {
            processOrderRepository.saveAndFlush(processOrder);
            unitOfMeasure = UnitOfMeasureResourceIT.createEntity();
        } else {
            unitOfMeasure = TestUtil.findAll(em, UnitOfMeasure.class).getFirst();
        }
        em.persist(unitOfMeasure);
        em.flush();
        processOrder.setUnitOfMeasure(unitOfMeasure);
        processOrderRepository.saveAndFlush(processOrder);
        Long unitOfMeasureId = unitOfMeasure.getId();
        // Get all the processOrderList where unitOfMeasure equals to unitOfMeasureId
        defaultProcessOrderShouldBeFound("unitOfMeasureId.equals=" + unitOfMeasureId);

        // Get all the processOrderList where unitOfMeasure equals to (unitOfMeasureId + 1)
        defaultProcessOrderShouldNotBeFound("unitOfMeasureId.equals=" + (unitOfMeasureId + 1));
    }

    @Test
    @Transactional
    void getAllProcessOrdersByCustomerIsEqualToSomething() throws Exception {
        Organization customer;
        if (TestUtil.findAll(em, Organization.class).isEmpty()) {
            processOrderRepository.saveAndFlush(processOrder);
            customer = OrganizationResourceIT.createEntity();
        } else {
            customer = TestUtil.findAll(em, Organization.class).getFirst();
        }
        em.persist(customer);
        em.flush();
        processOrder.setCustomer(customer);
        processOrderRepository.saveAndFlush(processOrder);
        Long customerId = customer.getId();
        // Get all the processOrderList where customer equals to customerId
        defaultProcessOrderShouldBeFound("customerId.equals=" + customerId);

        // Get all the processOrderList where customer equals to (customerId + 1)
        defaultProcessOrderShouldNotBeFound("customerId.equals=" + (customerId + 1));
    }

    @Test
    @Transactional
    void getAllProcessOrdersByProductLabelTemplateIsEqualToSomething() throws Exception {
        ProductLabelTemplate productLabelTemplate;
        if (TestUtil.findAll(em, ProductLabelTemplate.class).isEmpty()) {
            processOrderRepository.saveAndFlush(processOrder);
            productLabelTemplate = ProductLabelTemplateResourceIT.createEntity();
        } else {
            productLabelTemplate = TestUtil.findAll(em, ProductLabelTemplate.class).getFirst();
        }
        em.persist(productLabelTemplate);
        em.flush();
        processOrder.setProductLabelTemplate(productLabelTemplate);
        processOrderRepository.saveAndFlush(processOrder);
        Long productLabelTemplateId = productLabelTemplate.getId();
        // Get all the processOrderList where productLabelTemplate equals to productLabelTemplateId
        defaultProcessOrderShouldBeFound("productLabelTemplateId.equals=" + productLabelTemplateId);

        // Get all the processOrderList where productLabelTemplate equals to (productLabelTemplateId + 1)
        defaultProcessOrderShouldNotBeFound("productLabelTemplateId.equals=" + (productLabelTemplateId + 1));
    }

    private void defaultProcessOrderFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultProcessOrderShouldBeFound(shouldBeFound);
        defaultProcessOrderShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultProcessOrderShouldBeFound(String filter) throws Exception {
        restProcessOrderMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(processOrder.getId().intValue())))
            .andExpect(jsonPath("$.[*].processOrder").value(hasItem(DEFAULT_PROCESS_ORDER)))
            .andExpect(jsonPath("$.[*].recipeGroup").value(hasItem(DEFAULT_RECIPE_GROUP)))
            .andExpect(jsonPath("$.[*].recipeGroupDesc").value(hasItem(DEFAULT_RECIPE_GROUP_DESC)))
            .andExpect(jsonPath("$.[*].productMaterial").value(hasItem(DEFAULT_PRODUCT_MATERIAL)))
            .andExpect(jsonPath("$.[*].productMaterialDesc").value(hasItem(DEFAULT_PRODUCT_MATERIAL_DESC)))
            .andExpect(jsonPath("$.[*].productBatch").value(hasItem(DEFAULT_PRODUCT_BATCH)))
            .andExpect(jsonPath("$.[*].grade").value(hasItem(DEFAULT_GRADE)))
            .andExpect(jsonPath("$.[*].color").value(hasItem(DEFAULT_COLOR)))
            .andExpect(jsonPath("$.[*].mrpController").value(hasItem(DEFAULT_MRP_CONTROLLER)))
            .andExpect(jsonPath("$.[*].quantity").value(hasItem(sameNumber(DEFAULT_QUANTITY))))
            .andExpect(jsonPath("$.[*].trademark").value(hasItem(DEFAULT_TRADEMARK)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restProcessOrderMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultProcessOrderShouldNotBeFound(String filter) throws Exception {
        restProcessOrderMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restProcessOrderMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingProcessOrder() throws Exception {
        // Get the processOrder
        restProcessOrderMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingProcessOrder() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the processOrder
        ProcessOrder updatedProcessOrder = processOrderRepository.findById(processOrder.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedProcessOrder are not directly saved in db
        em.detach(updatedProcessOrder);
        updatedProcessOrder
            .processOrder(UPDATED_PROCESS_ORDER)
            .recipeGroup(UPDATED_RECIPE_GROUP)
            .recipeGroupDesc(UPDATED_RECIPE_GROUP_DESC)
            .productMaterial(UPDATED_PRODUCT_MATERIAL)
            .productMaterialDesc(UPDATED_PRODUCT_MATERIAL_DESC)
            .productBatch(UPDATED_PRODUCT_BATCH)
            .grade(UPDATED_GRADE)
            .color(UPDATED_COLOR)
            .mrpController(UPDATED_MRP_CONTROLLER)
            .quantity(UPDATED_QUANTITY)
            .trademark(UPDATED_TRADEMARK)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        ProcessOrderDTO processOrderDTO = processOrderMapper.toDto(updatedProcessOrder);

        restProcessOrderMockMvc
            .perform(
                put(ENTITY_API_URL_ID, processOrderDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(processOrderDTO))
            )
            .andExpect(status().isOk());

        // Validate the ProcessOrder in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedProcessOrderToMatchAllProperties(updatedProcessOrder);
    }

    @Test
    @Transactional
    void putNonExistingProcessOrder() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        processOrder.setId(longCount.incrementAndGet());

        // Create the ProcessOrder
        ProcessOrderDTO processOrderDTO = processOrderMapper.toDto(processOrder);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProcessOrderMockMvc
            .perform(
                put(ENTITY_API_URL_ID, processOrderDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(processOrderDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProcessOrder in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchProcessOrder() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        processOrder.setId(longCount.incrementAndGet());

        // Create the ProcessOrder
        ProcessOrderDTO processOrderDTO = processOrderMapper.toDto(processOrder);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProcessOrderMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(processOrderDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProcessOrder in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamProcessOrder() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        processOrder.setId(longCount.incrementAndGet());

        // Create the ProcessOrder
        ProcessOrderDTO processOrderDTO = processOrderMapper.toDto(processOrder);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProcessOrderMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(processOrderDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProcessOrder in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateProcessOrderWithPatch() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the processOrder using partial update
        ProcessOrder partialUpdatedProcessOrder = new ProcessOrder();
        partialUpdatedProcessOrder.setId(processOrder.getId());

        partialUpdatedProcessOrder
            .processOrder(UPDATED_PROCESS_ORDER)
            .color(UPDATED_COLOR)
            .mrpController(UPDATED_MRP_CONTROLLER)
            .quantity(UPDATED_QUANTITY)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restProcessOrderMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProcessOrder.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProcessOrder))
            )
            .andExpect(status().isOk());

        // Validate the ProcessOrder in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProcessOrderUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedProcessOrder, processOrder),
            getPersistedProcessOrder(processOrder)
        );
    }

    @Test
    @Transactional
    void fullUpdateProcessOrderWithPatch() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the processOrder using partial update
        ProcessOrder partialUpdatedProcessOrder = new ProcessOrder();
        partialUpdatedProcessOrder.setId(processOrder.getId());

        partialUpdatedProcessOrder
            .processOrder(UPDATED_PROCESS_ORDER)
            .recipeGroup(UPDATED_RECIPE_GROUP)
            .recipeGroupDesc(UPDATED_RECIPE_GROUP_DESC)
            .productMaterial(UPDATED_PRODUCT_MATERIAL)
            .productMaterialDesc(UPDATED_PRODUCT_MATERIAL_DESC)
            .productBatch(UPDATED_PRODUCT_BATCH)
            .grade(UPDATED_GRADE)
            .color(UPDATED_COLOR)
            .mrpController(UPDATED_MRP_CONTROLLER)
            .quantity(UPDATED_QUANTITY)
            .trademark(UPDATED_TRADEMARK)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restProcessOrderMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProcessOrder.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProcessOrder))
            )
            .andExpect(status().isOk());

        // Validate the ProcessOrder in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProcessOrderUpdatableFieldsEquals(partialUpdatedProcessOrder, getPersistedProcessOrder(partialUpdatedProcessOrder));
    }

    @Test
    @Transactional
    void patchNonExistingProcessOrder() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        processOrder.setId(longCount.incrementAndGet());

        // Create the ProcessOrder
        ProcessOrderDTO processOrderDTO = processOrderMapper.toDto(processOrder);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProcessOrderMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, processOrderDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(processOrderDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProcessOrder in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchProcessOrder() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        processOrder.setId(longCount.incrementAndGet());

        // Create the ProcessOrder
        ProcessOrderDTO processOrderDTO = processOrderMapper.toDto(processOrder);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProcessOrderMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(processOrderDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProcessOrder in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamProcessOrder() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        processOrder.setId(longCount.incrementAndGet());

        // Create the ProcessOrder
        ProcessOrderDTO processOrderDTO = processOrderMapper.toDto(processOrder);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProcessOrderMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(processOrderDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProcessOrder in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteProcessOrder() throws Exception {
        // Initialize the database
        insertedProcessOrder = processOrderRepository.saveAndFlush(processOrder);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the processOrder
        restProcessOrderMockMvc
            .perform(delete(ENTITY_API_URL_ID, processOrder.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return processOrderRepository.count();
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

    protected ProcessOrder getPersistedProcessOrder(ProcessOrder processOrder) {
        return processOrderRepository.findById(processOrder.getId()).orElseThrow();
    }

    protected void assertPersistedProcessOrderToMatchAllProperties(ProcessOrder expectedProcessOrder) {
        assertProcessOrderAllPropertiesEquals(expectedProcessOrder, getPersistedProcessOrder(expectedProcessOrder));
    }

    protected void assertPersistedProcessOrderToMatchUpdatableProperties(ProcessOrder expectedProcessOrder) {
        assertProcessOrderAllUpdatablePropertiesEquals(expectedProcessOrder, getPersistedProcessOrder(expectedProcessOrder));
    }
}
