package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ProductLabelTemplateAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.ProductLabelTemplate;
import com.ocmms.cmms.repository.ProductLabelTemplateRepository;
import com.ocmms.cmms.service.ProductLabelTemplateService;
import com.ocmms.cmms.service.dto.ProductLabelTemplateDTO;
import com.ocmms.cmms.service.mapper.ProductLabelTemplateMapper;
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
 * Integration tests for the {@link ProductLabelTemplateResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ProductLabelTemplateResourceIT {

    private static final String DEFAULT_LABEL_TEXT_FIRST_LINE = "AAAAAAAAAA";
    private static final String UPDATED_LABEL_TEXT_FIRST_LINE = "BBBBBBBBBB";

    private static final String DEFAULT_LABEL_TEXT_SECOND_LINE = "AAAAAAAAAA";
    private static final String UPDATED_LABEL_TEXT_SECOND_LINE = "BBBBBBBBBB";

    private static final String DEFAULT_LABEL_BARCODE_TEXT = "AAAAAAAAAA";
    private static final String UPDATED_LABEL_BARCODE_TEXT = "BBBBBBBBBB";

    private static final String DEFAULT_LABEL_DESC = "AAAAAAAAAA";
    private static final String UPDATED_LABEL_DESC = "BBBBBBBBBB";

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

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

    private static final String ENTITY_API_URL = "/api/product-label-templates";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ProductLabelTemplateRepository productLabelTemplateRepository;

    @Mock
    private ProductLabelTemplateRepository productLabelTemplateRepositoryMock;

    @Autowired
    private ProductLabelTemplateMapper productLabelTemplateMapper;

    @Mock
    private ProductLabelTemplateService productLabelTemplateServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restProductLabelTemplateMockMvc;

    private ProductLabelTemplate productLabelTemplate;

    private ProductLabelTemplate insertedProductLabelTemplate;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProductLabelTemplate createEntity() {
        return new ProductLabelTemplate()
            .labelTextFirstLine(DEFAULT_LABEL_TEXT_FIRST_LINE)
            .labelTextSecondLine(DEFAULT_LABEL_TEXT_SECOND_LINE)
            .labelBarcodeText(DEFAULT_LABEL_BARCODE_TEXT)
            .labelDesc(DEFAULT_LABEL_DESC)
            .code(DEFAULT_CODE)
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
    public static ProductLabelTemplate createUpdatedEntity() {
        return new ProductLabelTemplate()
            .labelTextFirstLine(UPDATED_LABEL_TEXT_FIRST_LINE)
            .labelTextSecondLine(UPDATED_LABEL_TEXT_SECOND_LINE)
            .labelBarcodeText(UPDATED_LABEL_BARCODE_TEXT)
            .labelDesc(UPDATED_LABEL_DESC)
            .code(UPDATED_CODE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        productLabelTemplate = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedProductLabelTemplate != null) {
            productLabelTemplateRepository.delete(insertedProductLabelTemplate);
            insertedProductLabelTemplate = null;
        }
    }

    @Test
    @Transactional
    void createProductLabelTemplate() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ProductLabelTemplate
        ProductLabelTemplateDTO productLabelTemplateDTO = productLabelTemplateMapper.toDto(productLabelTemplate);
        var returnedProductLabelTemplateDTO = om.readValue(
            restProductLabelTemplateMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productLabelTemplateDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ProductLabelTemplateDTO.class
        );

        // Validate the ProductLabelTemplate in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedProductLabelTemplate = productLabelTemplateMapper.toEntity(returnedProductLabelTemplateDTO);
        assertProductLabelTemplateUpdatableFieldsEquals(
            returnedProductLabelTemplate,
            getPersistedProductLabelTemplate(returnedProductLabelTemplate)
        );

        insertedProductLabelTemplate = returnedProductLabelTemplate;
    }

    @Test
    @Transactional
    void createProductLabelTemplateWithExistingId() throws Exception {
        // Create the ProductLabelTemplate with an existing ID
        productLabelTemplate.setId(1L);
        ProductLabelTemplateDTO productLabelTemplateDTO = productLabelTemplateMapper.toDto(productLabelTemplate);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restProductLabelTemplateMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productLabelTemplateDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ProductLabelTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllProductLabelTemplates() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList
        restProductLabelTemplateMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(productLabelTemplate.getId().intValue())))
            .andExpect(jsonPath("$.[*].labelTextFirstLine").value(hasItem(DEFAULT_LABEL_TEXT_FIRST_LINE)))
            .andExpect(jsonPath("$.[*].labelTextSecondLine").value(hasItem(DEFAULT_LABEL_TEXT_SECOND_LINE)))
            .andExpect(jsonPath("$.[*].labelBarcodeText").value(hasItem(DEFAULT_LABEL_BARCODE_TEXT)))
            .andExpect(jsonPath("$.[*].labelDesc").value(hasItem(DEFAULT_LABEL_DESC)))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProductLabelTemplatesWithEagerRelationshipsIsEnabled() throws Exception {
        when(productLabelTemplateServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProductLabelTemplateMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(productLabelTemplateServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProductLabelTemplatesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(productLabelTemplateServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProductLabelTemplateMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(productLabelTemplateRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getProductLabelTemplate() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get the productLabelTemplate
        restProductLabelTemplateMockMvc
            .perform(get(ENTITY_API_URL_ID, productLabelTemplate.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(productLabelTemplate.getId().intValue()))
            .andExpect(jsonPath("$.labelTextFirstLine").value(DEFAULT_LABEL_TEXT_FIRST_LINE))
            .andExpect(jsonPath("$.labelTextSecondLine").value(DEFAULT_LABEL_TEXT_SECOND_LINE))
            .andExpect(jsonPath("$.labelBarcodeText").value(DEFAULT_LABEL_BARCODE_TEXT))
            .andExpect(jsonPath("$.labelDesc").value(DEFAULT_LABEL_DESC))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getProductLabelTemplatesByIdFiltering() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        Long id = productLabelTemplate.getId();

        defaultProductLabelTemplateFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultProductLabelTemplateFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultProductLabelTemplateFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByLabelTextFirstLineIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where labelTextFirstLine equals to
        defaultProductLabelTemplateFiltering(
            "labelTextFirstLine.equals=" + DEFAULT_LABEL_TEXT_FIRST_LINE,
            "labelTextFirstLine.equals=" + UPDATED_LABEL_TEXT_FIRST_LINE
        );
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByLabelTextFirstLineIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where labelTextFirstLine in
        defaultProductLabelTemplateFiltering(
            "labelTextFirstLine.in=" + DEFAULT_LABEL_TEXT_FIRST_LINE + "," + UPDATED_LABEL_TEXT_FIRST_LINE,
            "labelTextFirstLine.in=" + UPDATED_LABEL_TEXT_FIRST_LINE
        );
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByLabelTextFirstLineIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where labelTextFirstLine is not null
        defaultProductLabelTemplateFiltering("labelTextFirstLine.specified=true", "labelTextFirstLine.specified=false");
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByLabelTextFirstLineContainsSomething() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where labelTextFirstLine contains
        defaultProductLabelTemplateFiltering(
            "labelTextFirstLine.contains=" + DEFAULT_LABEL_TEXT_FIRST_LINE,
            "labelTextFirstLine.contains=" + UPDATED_LABEL_TEXT_FIRST_LINE
        );
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByLabelTextFirstLineNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where labelTextFirstLine does not contain
        defaultProductLabelTemplateFiltering(
            "labelTextFirstLine.doesNotContain=" + UPDATED_LABEL_TEXT_FIRST_LINE,
            "labelTextFirstLine.doesNotContain=" + DEFAULT_LABEL_TEXT_FIRST_LINE
        );
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByLabelTextSecondLineIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where labelTextSecondLine equals to
        defaultProductLabelTemplateFiltering(
            "labelTextSecondLine.equals=" + DEFAULT_LABEL_TEXT_SECOND_LINE,
            "labelTextSecondLine.equals=" + UPDATED_LABEL_TEXT_SECOND_LINE
        );
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByLabelTextSecondLineIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where labelTextSecondLine in
        defaultProductLabelTemplateFiltering(
            "labelTextSecondLine.in=" + DEFAULT_LABEL_TEXT_SECOND_LINE + "," + UPDATED_LABEL_TEXT_SECOND_LINE,
            "labelTextSecondLine.in=" + UPDATED_LABEL_TEXT_SECOND_LINE
        );
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByLabelTextSecondLineIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where labelTextSecondLine is not null
        defaultProductLabelTemplateFiltering("labelTextSecondLine.specified=true", "labelTextSecondLine.specified=false");
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByLabelTextSecondLineContainsSomething() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where labelTextSecondLine contains
        defaultProductLabelTemplateFiltering(
            "labelTextSecondLine.contains=" + DEFAULT_LABEL_TEXT_SECOND_LINE,
            "labelTextSecondLine.contains=" + UPDATED_LABEL_TEXT_SECOND_LINE
        );
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByLabelTextSecondLineNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where labelTextSecondLine does not contain
        defaultProductLabelTemplateFiltering(
            "labelTextSecondLine.doesNotContain=" + UPDATED_LABEL_TEXT_SECOND_LINE,
            "labelTextSecondLine.doesNotContain=" + DEFAULT_LABEL_TEXT_SECOND_LINE
        );
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByLabelBarcodeTextIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where labelBarcodeText equals to
        defaultProductLabelTemplateFiltering(
            "labelBarcodeText.equals=" + DEFAULT_LABEL_BARCODE_TEXT,
            "labelBarcodeText.equals=" + UPDATED_LABEL_BARCODE_TEXT
        );
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByLabelBarcodeTextIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where labelBarcodeText in
        defaultProductLabelTemplateFiltering(
            "labelBarcodeText.in=" + DEFAULT_LABEL_BARCODE_TEXT + "," + UPDATED_LABEL_BARCODE_TEXT,
            "labelBarcodeText.in=" + UPDATED_LABEL_BARCODE_TEXT
        );
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByLabelBarcodeTextIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where labelBarcodeText is not null
        defaultProductLabelTemplateFiltering("labelBarcodeText.specified=true", "labelBarcodeText.specified=false");
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByLabelBarcodeTextContainsSomething() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where labelBarcodeText contains
        defaultProductLabelTemplateFiltering(
            "labelBarcodeText.contains=" + DEFAULT_LABEL_BARCODE_TEXT,
            "labelBarcodeText.contains=" + UPDATED_LABEL_BARCODE_TEXT
        );
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByLabelBarcodeTextNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where labelBarcodeText does not contain
        defaultProductLabelTemplateFiltering(
            "labelBarcodeText.doesNotContain=" + UPDATED_LABEL_BARCODE_TEXT,
            "labelBarcodeText.doesNotContain=" + DEFAULT_LABEL_BARCODE_TEXT
        );
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByLabelDescIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where labelDesc equals to
        defaultProductLabelTemplateFiltering("labelDesc.equals=" + DEFAULT_LABEL_DESC, "labelDesc.equals=" + UPDATED_LABEL_DESC);
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByLabelDescIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where labelDesc in
        defaultProductLabelTemplateFiltering(
            "labelDesc.in=" + DEFAULT_LABEL_DESC + "," + UPDATED_LABEL_DESC,
            "labelDesc.in=" + UPDATED_LABEL_DESC
        );
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByLabelDescIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where labelDesc is not null
        defaultProductLabelTemplateFiltering("labelDesc.specified=true", "labelDesc.specified=false");
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByLabelDescContainsSomething() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where labelDesc contains
        defaultProductLabelTemplateFiltering("labelDesc.contains=" + DEFAULT_LABEL_DESC, "labelDesc.contains=" + UPDATED_LABEL_DESC);
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByLabelDescNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where labelDesc does not contain
        defaultProductLabelTemplateFiltering(
            "labelDesc.doesNotContain=" + UPDATED_LABEL_DESC,
            "labelDesc.doesNotContain=" + DEFAULT_LABEL_DESC
        );
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where code equals to
        defaultProductLabelTemplateFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where code in
        defaultProductLabelTemplateFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where code is not null
        defaultProductLabelTemplateFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where code contains
        defaultProductLabelTemplateFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where code does not contain
        defaultProductLabelTemplateFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where memo equals to
        defaultProductLabelTemplateFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where memo in
        defaultProductLabelTemplateFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where memo is not null
        defaultProductLabelTemplateFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where memo contains
        defaultProductLabelTemplateFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where memo does not contain
        defaultProductLabelTemplateFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where createdBy equals to
        defaultProductLabelTemplateFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where createdBy in
        defaultProductLabelTemplateFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where createdBy is not null
        defaultProductLabelTemplateFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where createdBy contains
        defaultProductLabelTemplateFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where createdBy does not contain
        defaultProductLabelTemplateFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where createdDate equals to
        defaultProductLabelTemplateFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where createdDate in
        defaultProductLabelTemplateFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where createdDate is not null
        defaultProductLabelTemplateFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where lastModifiedBy equals to
        defaultProductLabelTemplateFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where lastModifiedBy in
        defaultProductLabelTemplateFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where lastModifiedBy is not null
        defaultProductLabelTemplateFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where lastModifiedBy contains
        defaultProductLabelTemplateFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where lastModifiedBy does not contain
        defaultProductLabelTemplateFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where lastModifiedDate equals to
        defaultProductLabelTemplateFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where lastModifiedDate in
        defaultProductLabelTemplateFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        // Get all the productLabelTemplateList where lastModifiedDate is not null
        defaultProductLabelTemplateFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByDevelopedByIsEqualToSomething() throws Exception {
        OrganizationMember developedBy;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            productLabelTemplateRepository.saveAndFlush(productLabelTemplate);
            developedBy = OrganizationMemberResourceIT.createEntity();
        } else {
            developedBy = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(developedBy);
        em.flush();
        productLabelTemplate.setDevelopedBy(developedBy);
        productLabelTemplateRepository.saveAndFlush(productLabelTemplate);
        Long developedById = developedBy.getId();
        // Get all the productLabelTemplateList where developedBy equals to developedById
        defaultProductLabelTemplateShouldBeFound("developedById.equals=" + developedById);

        // Get all the productLabelTemplateList where developedBy equals to (developedById + 1)
        defaultProductLabelTemplateShouldNotBeFound("developedById.equals=" + (developedById + 1));
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByApprovedByIsEqualToSomething() throws Exception {
        OrganizationMember approvedBy;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            productLabelTemplateRepository.saveAndFlush(productLabelTemplate);
            approvedBy = OrganizationMemberResourceIT.createEntity();
        } else {
            approvedBy = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(approvedBy);
        em.flush();
        productLabelTemplate.setApprovedBy(approvedBy);
        productLabelTemplateRepository.saveAndFlush(productLabelTemplate);
        Long approvedById = approvedBy.getId();
        // Get all the productLabelTemplateList where approvedBy equals to approvedById
        defaultProductLabelTemplateShouldBeFound("approvedById.equals=" + approvedById);

        // Get all the productLabelTemplateList where approvedBy equals to (approvedById + 1)
        defaultProductLabelTemplateShouldNotBeFound("approvedById.equals=" + (approvedById + 1));
    }

    @Test
    @Transactional
    void getAllProductLabelTemplatesByOrganizationIsEqualToSomething() throws Exception {
        Organization organization;
        if (TestUtil.findAll(em, Organization.class).isEmpty()) {
            productLabelTemplateRepository.saveAndFlush(productLabelTemplate);
            organization = OrganizationResourceIT.createEntity();
        } else {
            organization = TestUtil.findAll(em, Organization.class).getFirst();
        }
        em.persist(organization);
        em.flush();
        productLabelTemplate.setOrganization(organization);
        productLabelTemplateRepository.saveAndFlush(productLabelTemplate);
        Long organizationId = organization.getId();
        // Get all the productLabelTemplateList where organization equals to organizationId
        defaultProductLabelTemplateShouldBeFound("organizationId.equals=" + organizationId);

        // Get all the productLabelTemplateList where organization equals to (organizationId + 1)
        defaultProductLabelTemplateShouldNotBeFound("organizationId.equals=" + (organizationId + 1));
    }

    private void defaultProductLabelTemplateFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultProductLabelTemplateShouldBeFound(shouldBeFound);
        defaultProductLabelTemplateShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultProductLabelTemplateShouldBeFound(String filter) throws Exception {
        restProductLabelTemplateMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(productLabelTemplate.getId().intValue())))
            .andExpect(jsonPath("$.[*].labelTextFirstLine").value(hasItem(DEFAULT_LABEL_TEXT_FIRST_LINE)))
            .andExpect(jsonPath("$.[*].labelTextSecondLine").value(hasItem(DEFAULT_LABEL_TEXT_SECOND_LINE)))
            .andExpect(jsonPath("$.[*].labelBarcodeText").value(hasItem(DEFAULT_LABEL_BARCODE_TEXT)))
            .andExpect(jsonPath("$.[*].labelDesc").value(hasItem(DEFAULT_LABEL_DESC)))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restProductLabelTemplateMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultProductLabelTemplateShouldNotBeFound(String filter) throws Exception {
        restProductLabelTemplateMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restProductLabelTemplateMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingProductLabelTemplate() throws Exception {
        // Get the productLabelTemplate
        restProductLabelTemplateMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingProductLabelTemplate() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the productLabelTemplate
        ProductLabelTemplate updatedProductLabelTemplate = productLabelTemplateRepository
            .findById(productLabelTemplate.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedProductLabelTemplate are not directly saved in db
        em.detach(updatedProductLabelTemplate);
        updatedProductLabelTemplate
            .labelTextFirstLine(UPDATED_LABEL_TEXT_FIRST_LINE)
            .labelTextSecondLine(UPDATED_LABEL_TEXT_SECOND_LINE)
            .labelBarcodeText(UPDATED_LABEL_BARCODE_TEXT)
            .labelDesc(UPDATED_LABEL_DESC)
            .code(UPDATED_CODE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        ProductLabelTemplateDTO productLabelTemplateDTO = productLabelTemplateMapper.toDto(updatedProductLabelTemplate);

        restProductLabelTemplateMockMvc
            .perform(
                put(ENTITY_API_URL_ID, productLabelTemplateDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(productLabelTemplateDTO))
            )
            .andExpect(status().isOk());

        // Validate the ProductLabelTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedProductLabelTemplateToMatchAllProperties(updatedProductLabelTemplate);
    }

    @Test
    @Transactional
    void putNonExistingProductLabelTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productLabelTemplate.setId(longCount.incrementAndGet());

        // Create the ProductLabelTemplate
        ProductLabelTemplateDTO productLabelTemplateDTO = productLabelTemplateMapper.toDto(productLabelTemplate);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProductLabelTemplateMockMvc
            .perform(
                put(ENTITY_API_URL_ID, productLabelTemplateDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(productLabelTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProductLabelTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchProductLabelTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productLabelTemplate.setId(longCount.incrementAndGet());

        // Create the ProductLabelTemplate
        ProductLabelTemplateDTO productLabelTemplateDTO = productLabelTemplateMapper.toDto(productLabelTemplate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProductLabelTemplateMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(productLabelTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProductLabelTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamProductLabelTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productLabelTemplate.setId(longCount.incrementAndGet());

        // Create the ProductLabelTemplate
        ProductLabelTemplateDTO productLabelTemplateDTO = productLabelTemplateMapper.toDto(productLabelTemplate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProductLabelTemplateMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(productLabelTemplateDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProductLabelTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateProductLabelTemplateWithPatch() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the productLabelTemplate using partial update
        ProductLabelTemplate partialUpdatedProductLabelTemplate = new ProductLabelTemplate();
        partialUpdatedProductLabelTemplate.setId(productLabelTemplate.getId());

        partialUpdatedProductLabelTemplate.labelBarcodeText(UPDATED_LABEL_BARCODE_TEXT);

        restProductLabelTemplateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProductLabelTemplate.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProductLabelTemplate))
            )
            .andExpect(status().isOk());

        // Validate the ProductLabelTemplate in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProductLabelTemplateUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedProductLabelTemplate, productLabelTemplate),
            getPersistedProductLabelTemplate(productLabelTemplate)
        );
    }

    @Test
    @Transactional
    void fullUpdateProductLabelTemplateWithPatch() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the productLabelTemplate using partial update
        ProductLabelTemplate partialUpdatedProductLabelTemplate = new ProductLabelTemplate();
        partialUpdatedProductLabelTemplate.setId(productLabelTemplate.getId());

        partialUpdatedProductLabelTemplate
            .labelTextFirstLine(UPDATED_LABEL_TEXT_FIRST_LINE)
            .labelTextSecondLine(UPDATED_LABEL_TEXT_SECOND_LINE)
            .labelBarcodeText(UPDATED_LABEL_BARCODE_TEXT)
            .labelDesc(UPDATED_LABEL_DESC)
            .code(UPDATED_CODE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restProductLabelTemplateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProductLabelTemplate.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProductLabelTemplate))
            )
            .andExpect(status().isOk());

        // Validate the ProductLabelTemplate in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProductLabelTemplateUpdatableFieldsEquals(
            partialUpdatedProductLabelTemplate,
            getPersistedProductLabelTemplate(partialUpdatedProductLabelTemplate)
        );
    }

    @Test
    @Transactional
    void patchNonExistingProductLabelTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productLabelTemplate.setId(longCount.incrementAndGet());

        // Create the ProductLabelTemplate
        ProductLabelTemplateDTO productLabelTemplateDTO = productLabelTemplateMapper.toDto(productLabelTemplate);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProductLabelTemplateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, productLabelTemplateDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(productLabelTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProductLabelTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchProductLabelTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productLabelTemplate.setId(longCount.incrementAndGet());

        // Create the ProductLabelTemplate
        ProductLabelTemplateDTO productLabelTemplateDTO = productLabelTemplateMapper.toDto(productLabelTemplate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProductLabelTemplateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(productLabelTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProductLabelTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamProductLabelTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        productLabelTemplate.setId(longCount.incrementAndGet());

        // Create the ProductLabelTemplate
        ProductLabelTemplateDTO productLabelTemplateDTO = productLabelTemplateMapper.toDto(productLabelTemplate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProductLabelTemplateMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(productLabelTemplateDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProductLabelTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteProductLabelTemplate() throws Exception {
        // Initialize the database
        insertedProductLabelTemplate = productLabelTemplateRepository.saveAndFlush(productLabelTemplate);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the productLabelTemplate
        restProductLabelTemplateMockMvc
            .perform(delete(ENTITY_API_URL_ID, productLabelTemplate.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return productLabelTemplateRepository.count();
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

    protected ProductLabelTemplate getPersistedProductLabelTemplate(ProductLabelTemplate productLabelTemplate) {
        return productLabelTemplateRepository.findById(productLabelTemplate.getId()).orElseThrow();
    }

    protected void assertPersistedProductLabelTemplateToMatchAllProperties(ProductLabelTemplate expectedProductLabelTemplate) {
        assertProductLabelTemplateAllPropertiesEquals(
            expectedProductLabelTemplate,
            getPersistedProductLabelTemplate(expectedProductLabelTemplate)
        );
    }

    protected void assertPersistedProductLabelTemplateToMatchUpdatableProperties(ProductLabelTemplate expectedProductLabelTemplate) {
        assertProductLabelTemplateAllUpdatablePropertiesEquals(
            expectedProductLabelTemplate,
            getPersistedProductLabelTemplate(expectedProductLabelTemplate)
        );
    }
}
