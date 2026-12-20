package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ReportTemplateAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.MailTemplate;
import com.ocmms.cmms.domain.ReportDefine;
import com.ocmms.cmms.domain.ReportTemplate;
import com.ocmms.cmms.repository.ReportTemplateRepository;
import com.ocmms.cmms.service.ReportTemplateService;
import com.ocmms.cmms.service.dto.ReportTemplateDTO;
import com.ocmms.cmms.service.mapper.ReportTemplateMapper;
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
 * Integration tests for the {@link ReportTemplateResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ReportTemplateResourceIT {

    private static final String DEFAULT_ENTITY_NAME = "AAAAAAAAAA";
    private static final String UPDATED_ENTITY_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_PARAMETERS = "AAAAAAAAAA";
    private static final String UPDATED_PARAMETERS = "BBBBBBBBBB";

    private static final String DEFAULT_SQL_QUERY = "AAAAAAAAAA";
    private static final String UPDATED_SQL_QUERY = "BBBBBBBBBB";

    private static final String DEFAULT_REPORT_TEMPLATE = "AAAAAAAAAA";
    private static final String UPDATED_REPORT_TEMPLATE = "BBBBBBBBBB";

    private static final String DEFAULT_TITLE = "AAAAAAAAAA";
    private static final String UPDATED_TITLE = "BBBBBBBBBB";

    private static final String DEFAULT_SUB_REPORT = "AAAAAAAAAA";
    private static final String UPDATED_SUB_REPORT = "BBBBBBBBBB";

    private static final String DEFAULT_SUB_REPORT_ENTITY_NAME = "AAAAAAAAAA";
    private static final String UPDATED_SUB_REPORT_ENTITY_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/report-templates";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ReportTemplateRepository reportTemplateRepository;

    @Mock
    private ReportTemplateRepository reportTemplateRepositoryMock;

    @Autowired
    private ReportTemplateMapper reportTemplateMapper;

    @Mock
    private ReportTemplateService reportTemplateServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restReportTemplateMockMvc;

    private ReportTemplate reportTemplate;

    private ReportTemplate insertedReportTemplate;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ReportTemplate createEntity() {
        return new ReportTemplate()
            .entityName(DEFAULT_ENTITY_NAME)
            .description(DEFAULT_DESCRIPTION)
            .parameters(DEFAULT_PARAMETERS)
            .sqlQuery(DEFAULT_SQL_QUERY)
            .reportTemplate(DEFAULT_REPORT_TEMPLATE)
            .title(DEFAULT_TITLE)
            .subReport(DEFAULT_SUB_REPORT)
            .subReportEntityName(DEFAULT_SUB_REPORT_ENTITY_NAME)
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
    public static ReportTemplate createUpdatedEntity() {
        return new ReportTemplate()
            .entityName(UPDATED_ENTITY_NAME)
            .description(UPDATED_DESCRIPTION)
            .parameters(UPDATED_PARAMETERS)
            .sqlQuery(UPDATED_SQL_QUERY)
            .reportTemplate(UPDATED_REPORT_TEMPLATE)
            .title(UPDATED_TITLE)
            .subReport(UPDATED_SUB_REPORT)
            .subReportEntityName(UPDATED_SUB_REPORT_ENTITY_NAME)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        reportTemplate = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedReportTemplate != null) {
            reportTemplateRepository.delete(insertedReportTemplate);
            insertedReportTemplate = null;
        }
    }

    @Test
    @Transactional
    void createReportTemplate() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ReportTemplate
        ReportTemplateDTO reportTemplateDTO = reportTemplateMapper.toDto(reportTemplate);
        var returnedReportTemplateDTO = om.readValue(
            restReportTemplateMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(reportTemplateDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ReportTemplateDTO.class
        );

        // Validate the ReportTemplate in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedReportTemplate = reportTemplateMapper.toEntity(returnedReportTemplateDTO);
        assertReportTemplateUpdatableFieldsEquals(returnedReportTemplate, getPersistedReportTemplate(returnedReportTemplate));

        insertedReportTemplate = returnedReportTemplate;
    }

    @Test
    @Transactional
    void createReportTemplateWithExistingId() throws Exception {
        // Create the ReportTemplate with an existing ID
        reportTemplate.setId(1L);
        ReportTemplateDTO reportTemplateDTO = reportTemplateMapper.toDto(reportTemplate);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restReportTemplateMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(reportTemplateDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ReportTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllReportTemplates() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList
        restReportTemplateMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(reportTemplate.getId().intValue())))
            .andExpect(jsonPath("$.[*].entityName").value(hasItem(DEFAULT_ENTITY_NAME)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].parameters").value(hasItem(DEFAULT_PARAMETERS)))
            .andExpect(jsonPath("$.[*].sqlQuery").value(hasItem(DEFAULT_SQL_QUERY)))
            .andExpect(jsonPath("$.[*].reportTemplate").value(hasItem(DEFAULT_REPORT_TEMPLATE)))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].subReport").value(hasItem(DEFAULT_SUB_REPORT)))
            .andExpect(jsonPath("$.[*].subReportEntityName").value(hasItem(DEFAULT_SUB_REPORT_ENTITY_NAME)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllReportTemplatesWithEagerRelationshipsIsEnabled() throws Exception {
        when(reportTemplateServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restReportTemplateMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(reportTemplateServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllReportTemplatesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(reportTemplateServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restReportTemplateMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(reportTemplateRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getReportTemplate() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get the reportTemplate
        restReportTemplateMockMvc
            .perform(get(ENTITY_API_URL_ID, reportTemplate.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(reportTemplate.getId().intValue()))
            .andExpect(jsonPath("$.entityName").value(DEFAULT_ENTITY_NAME))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.parameters").value(DEFAULT_PARAMETERS))
            .andExpect(jsonPath("$.sqlQuery").value(DEFAULT_SQL_QUERY))
            .andExpect(jsonPath("$.reportTemplate").value(DEFAULT_REPORT_TEMPLATE))
            .andExpect(jsonPath("$.title").value(DEFAULT_TITLE))
            .andExpect(jsonPath("$.subReport").value(DEFAULT_SUB_REPORT))
            .andExpect(jsonPath("$.subReportEntityName").value(DEFAULT_SUB_REPORT_ENTITY_NAME))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getReportTemplatesByIdFiltering() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        Long id = reportTemplate.getId();

        defaultReportTemplateFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultReportTemplateFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultReportTemplateFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllReportTemplatesByEntityNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where entityName equals to
        defaultReportTemplateFiltering("entityName.equals=" + DEFAULT_ENTITY_NAME, "entityName.equals=" + UPDATED_ENTITY_NAME);
    }

    @Test
    @Transactional
    void getAllReportTemplatesByEntityNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where entityName in
        defaultReportTemplateFiltering(
            "entityName.in=" + DEFAULT_ENTITY_NAME + "," + UPDATED_ENTITY_NAME,
            "entityName.in=" + UPDATED_ENTITY_NAME
        );
    }

    @Test
    @Transactional
    void getAllReportTemplatesByEntityNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where entityName is not null
        defaultReportTemplateFiltering("entityName.specified=true", "entityName.specified=false");
    }

    @Test
    @Transactional
    void getAllReportTemplatesByEntityNameContainsSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where entityName contains
        defaultReportTemplateFiltering("entityName.contains=" + DEFAULT_ENTITY_NAME, "entityName.contains=" + UPDATED_ENTITY_NAME);
    }

    @Test
    @Transactional
    void getAllReportTemplatesByEntityNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where entityName does not contain
        defaultReportTemplateFiltering(
            "entityName.doesNotContain=" + UPDATED_ENTITY_NAME,
            "entityName.doesNotContain=" + DEFAULT_ENTITY_NAME
        );
    }

    @Test
    @Transactional
    void getAllReportTemplatesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where description equals to
        defaultReportTemplateFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllReportTemplatesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where description in
        defaultReportTemplateFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllReportTemplatesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where description is not null
        defaultReportTemplateFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllReportTemplatesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where description contains
        defaultReportTemplateFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllReportTemplatesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where description does not contain
        defaultReportTemplateFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllReportTemplatesByParametersIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where parameters equals to
        defaultReportTemplateFiltering("parameters.equals=" + DEFAULT_PARAMETERS, "parameters.equals=" + UPDATED_PARAMETERS);
    }

    @Test
    @Transactional
    void getAllReportTemplatesByParametersIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where parameters in
        defaultReportTemplateFiltering(
            "parameters.in=" + DEFAULT_PARAMETERS + "," + UPDATED_PARAMETERS,
            "parameters.in=" + UPDATED_PARAMETERS
        );
    }

    @Test
    @Transactional
    void getAllReportTemplatesByParametersIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where parameters is not null
        defaultReportTemplateFiltering("parameters.specified=true", "parameters.specified=false");
    }

    @Test
    @Transactional
    void getAllReportTemplatesByParametersContainsSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where parameters contains
        defaultReportTemplateFiltering("parameters.contains=" + DEFAULT_PARAMETERS, "parameters.contains=" + UPDATED_PARAMETERS);
    }

    @Test
    @Transactional
    void getAllReportTemplatesByParametersNotContainsSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where parameters does not contain
        defaultReportTemplateFiltering(
            "parameters.doesNotContain=" + UPDATED_PARAMETERS,
            "parameters.doesNotContain=" + DEFAULT_PARAMETERS
        );
    }

    @Test
    @Transactional
    void getAllReportTemplatesBySqlQueryIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where sqlQuery equals to
        defaultReportTemplateFiltering("sqlQuery.equals=" + DEFAULT_SQL_QUERY, "sqlQuery.equals=" + UPDATED_SQL_QUERY);
    }

    @Test
    @Transactional
    void getAllReportTemplatesBySqlQueryIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where sqlQuery in
        defaultReportTemplateFiltering("sqlQuery.in=" + DEFAULT_SQL_QUERY + "," + UPDATED_SQL_QUERY, "sqlQuery.in=" + UPDATED_SQL_QUERY);
    }

    @Test
    @Transactional
    void getAllReportTemplatesBySqlQueryIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where sqlQuery is not null
        defaultReportTemplateFiltering("sqlQuery.specified=true", "sqlQuery.specified=false");
    }

    @Test
    @Transactional
    void getAllReportTemplatesBySqlQueryContainsSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where sqlQuery contains
        defaultReportTemplateFiltering("sqlQuery.contains=" + DEFAULT_SQL_QUERY, "sqlQuery.contains=" + UPDATED_SQL_QUERY);
    }

    @Test
    @Transactional
    void getAllReportTemplatesBySqlQueryNotContainsSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where sqlQuery does not contain
        defaultReportTemplateFiltering("sqlQuery.doesNotContain=" + UPDATED_SQL_QUERY, "sqlQuery.doesNotContain=" + DEFAULT_SQL_QUERY);
    }

    @Test
    @Transactional
    void getAllReportTemplatesByReportTemplateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where reportTemplate equals to
        defaultReportTemplateFiltering(
            "reportTemplate.equals=" + DEFAULT_REPORT_TEMPLATE,
            "reportTemplate.equals=" + UPDATED_REPORT_TEMPLATE
        );
    }

    @Test
    @Transactional
    void getAllReportTemplatesByReportTemplateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where reportTemplate in
        defaultReportTemplateFiltering(
            "reportTemplate.in=" + DEFAULT_REPORT_TEMPLATE + "," + UPDATED_REPORT_TEMPLATE,
            "reportTemplate.in=" + UPDATED_REPORT_TEMPLATE
        );
    }

    @Test
    @Transactional
    void getAllReportTemplatesByReportTemplateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where reportTemplate is not null
        defaultReportTemplateFiltering("reportTemplate.specified=true", "reportTemplate.specified=false");
    }

    @Test
    @Transactional
    void getAllReportTemplatesByReportTemplateContainsSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where reportTemplate contains
        defaultReportTemplateFiltering(
            "reportTemplate.contains=" + DEFAULT_REPORT_TEMPLATE,
            "reportTemplate.contains=" + UPDATED_REPORT_TEMPLATE
        );
    }

    @Test
    @Transactional
    void getAllReportTemplatesByReportTemplateNotContainsSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where reportTemplate does not contain
        defaultReportTemplateFiltering(
            "reportTemplate.doesNotContain=" + UPDATED_REPORT_TEMPLATE,
            "reportTemplate.doesNotContain=" + DEFAULT_REPORT_TEMPLATE
        );
    }

    @Test
    @Transactional
    void getAllReportTemplatesByTitleIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where title equals to
        defaultReportTemplateFiltering("title.equals=" + DEFAULT_TITLE, "title.equals=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllReportTemplatesByTitleIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where title in
        defaultReportTemplateFiltering("title.in=" + DEFAULT_TITLE + "," + UPDATED_TITLE, "title.in=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllReportTemplatesByTitleIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where title is not null
        defaultReportTemplateFiltering("title.specified=true", "title.specified=false");
    }

    @Test
    @Transactional
    void getAllReportTemplatesByTitleContainsSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where title contains
        defaultReportTemplateFiltering("title.contains=" + DEFAULT_TITLE, "title.contains=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllReportTemplatesByTitleNotContainsSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where title does not contain
        defaultReportTemplateFiltering("title.doesNotContain=" + UPDATED_TITLE, "title.doesNotContain=" + DEFAULT_TITLE);
    }

    @Test
    @Transactional
    void getAllReportTemplatesBySubReportIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where subReport equals to
        defaultReportTemplateFiltering("subReport.equals=" + DEFAULT_SUB_REPORT, "subReport.equals=" + UPDATED_SUB_REPORT);
    }

    @Test
    @Transactional
    void getAllReportTemplatesBySubReportIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where subReport in
        defaultReportTemplateFiltering(
            "subReport.in=" + DEFAULT_SUB_REPORT + "," + UPDATED_SUB_REPORT,
            "subReport.in=" + UPDATED_SUB_REPORT
        );
    }

    @Test
    @Transactional
    void getAllReportTemplatesBySubReportIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where subReport is not null
        defaultReportTemplateFiltering("subReport.specified=true", "subReport.specified=false");
    }

    @Test
    @Transactional
    void getAllReportTemplatesBySubReportContainsSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where subReport contains
        defaultReportTemplateFiltering("subReport.contains=" + DEFAULT_SUB_REPORT, "subReport.contains=" + UPDATED_SUB_REPORT);
    }

    @Test
    @Transactional
    void getAllReportTemplatesBySubReportNotContainsSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where subReport does not contain
        defaultReportTemplateFiltering("subReport.doesNotContain=" + UPDATED_SUB_REPORT, "subReport.doesNotContain=" + DEFAULT_SUB_REPORT);
    }

    @Test
    @Transactional
    void getAllReportTemplatesBySubReportEntityNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where subReportEntityName equals to
        defaultReportTemplateFiltering(
            "subReportEntityName.equals=" + DEFAULT_SUB_REPORT_ENTITY_NAME,
            "subReportEntityName.equals=" + UPDATED_SUB_REPORT_ENTITY_NAME
        );
    }

    @Test
    @Transactional
    void getAllReportTemplatesBySubReportEntityNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where subReportEntityName in
        defaultReportTemplateFiltering(
            "subReportEntityName.in=" + DEFAULT_SUB_REPORT_ENTITY_NAME + "," + UPDATED_SUB_REPORT_ENTITY_NAME,
            "subReportEntityName.in=" + UPDATED_SUB_REPORT_ENTITY_NAME
        );
    }

    @Test
    @Transactional
    void getAllReportTemplatesBySubReportEntityNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where subReportEntityName is not null
        defaultReportTemplateFiltering("subReportEntityName.specified=true", "subReportEntityName.specified=false");
    }

    @Test
    @Transactional
    void getAllReportTemplatesBySubReportEntityNameContainsSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where subReportEntityName contains
        defaultReportTemplateFiltering(
            "subReportEntityName.contains=" + DEFAULT_SUB_REPORT_ENTITY_NAME,
            "subReportEntityName.contains=" + UPDATED_SUB_REPORT_ENTITY_NAME
        );
    }

    @Test
    @Transactional
    void getAllReportTemplatesBySubReportEntityNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where subReportEntityName does not contain
        defaultReportTemplateFiltering(
            "subReportEntityName.doesNotContain=" + UPDATED_SUB_REPORT_ENTITY_NAME,
            "subReportEntityName.doesNotContain=" + DEFAULT_SUB_REPORT_ENTITY_NAME
        );
    }

    @Test
    @Transactional
    void getAllReportTemplatesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where createdBy equals to
        defaultReportTemplateFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllReportTemplatesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where createdBy in
        defaultReportTemplateFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllReportTemplatesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where createdBy is not null
        defaultReportTemplateFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllReportTemplatesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where createdBy contains
        defaultReportTemplateFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllReportTemplatesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where createdBy does not contain
        defaultReportTemplateFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllReportTemplatesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where createdDate equals to
        defaultReportTemplateFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllReportTemplatesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where createdDate in
        defaultReportTemplateFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllReportTemplatesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where createdDate is not null
        defaultReportTemplateFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllReportTemplatesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where lastModifiedBy equals to
        defaultReportTemplateFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllReportTemplatesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where lastModifiedBy in
        defaultReportTemplateFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllReportTemplatesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where lastModifiedBy is not null
        defaultReportTemplateFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllReportTemplatesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where lastModifiedBy contains
        defaultReportTemplateFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllReportTemplatesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where lastModifiedBy does not contain
        defaultReportTemplateFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllReportTemplatesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where lastModifiedDate equals to
        defaultReportTemplateFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllReportTemplatesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where lastModifiedDate in
        defaultReportTemplateFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllReportTemplatesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        // Get all the reportTemplateList where lastModifiedDate is not null
        defaultReportTemplateFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllReportTemplatesByMailTemplateIsEqualToSomething() throws Exception {
        MailTemplate mailTemplate;
        if (TestUtil.findAll(em, MailTemplate.class).isEmpty()) {
            reportTemplateRepository.saveAndFlush(reportTemplate);
            mailTemplate = MailTemplateResourceIT.createEntity();
        } else {
            mailTemplate = TestUtil.findAll(em, MailTemplate.class).getFirst();
        }
        em.persist(mailTemplate);
        em.flush();
        reportTemplate.addMailTemplate(mailTemplate);
        reportTemplateRepository.saveAndFlush(reportTemplate);
        Long mailTemplateId = mailTemplate.getId();
        // Get all the reportTemplateList where mailTemplate equals to mailTemplateId
        defaultReportTemplateShouldBeFound("mailTemplateId.equals=" + mailTemplateId);

        // Get all the reportTemplateList where mailTemplate equals to (mailTemplateId + 1)
        defaultReportTemplateShouldNotBeFound("mailTemplateId.equals=" + (mailTemplateId + 1));
    }

    @Test
    @Transactional
    void getAllReportTemplatesByReportDefineIsEqualToSomething() throws Exception {
        ReportDefine reportDefine;
        if (TestUtil.findAll(em, ReportDefine.class).isEmpty()) {
            reportTemplateRepository.saveAndFlush(reportTemplate);
            reportDefine = ReportDefineResourceIT.createEntity();
        } else {
            reportDefine = TestUtil.findAll(em, ReportDefine.class).getFirst();
        }
        em.persist(reportDefine);
        em.flush();
        reportTemplate.addReportDefine(reportDefine);
        reportTemplateRepository.saveAndFlush(reportTemplate);
        Long reportDefineId = reportDefine.getId();
        // Get all the reportTemplateList where reportDefine equals to reportDefineId
        defaultReportTemplateShouldBeFound("reportDefineId.equals=" + reportDefineId);

        // Get all the reportTemplateList where reportDefine equals to (reportDefineId + 1)
        defaultReportTemplateShouldNotBeFound("reportDefineId.equals=" + (reportDefineId + 1));
    }

    private void defaultReportTemplateFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultReportTemplateShouldBeFound(shouldBeFound);
        defaultReportTemplateShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultReportTemplateShouldBeFound(String filter) throws Exception {
        restReportTemplateMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(reportTemplate.getId().intValue())))
            .andExpect(jsonPath("$.[*].entityName").value(hasItem(DEFAULT_ENTITY_NAME)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].parameters").value(hasItem(DEFAULT_PARAMETERS)))
            .andExpect(jsonPath("$.[*].sqlQuery").value(hasItem(DEFAULT_SQL_QUERY)))
            .andExpect(jsonPath("$.[*].reportTemplate").value(hasItem(DEFAULT_REPORT_TEMPLATE)))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].subReport").value(hasItem(DEFAULT_SUB_REPORT)))
            .andExpect(jsonPath("$.[*].subReportEntityName").value(hasItem(DEFAULT_SUB_REPORT_ENTITY_NAME)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restReportTemplateMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultReportTemplateShouldNotBeFound(String filter) throws Exception {
        restReportTemplateMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restReportTemplateMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingReportTemplate() throws Exception {
        // Get the reportTemplate
        restReportTemplateMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingReportTemplate() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the reportTemplate
        ReportTemplate updatedReportTemplate = reportTemplateRepository.findById(reportTemplate.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedReportTemplate are not directly saved in db
        em.detach(updatedReportTemplate);
        updatedReportTemplate
            .entityName(UPDATED_ENTITY_NAME)
            .description(UPDATED_DESCRIPTION)
            .parameters(UPDATED_PARAMETERS)
            .sqlQuery(UPDATED_SQL_QUERY)
            .reportTemplate(UPDATED_REPORT_TEMPLATE)
            .title(UPDATED_TITLE)
            .subReport(UPDATED_SUB_REPORT)
            .subReportEntityName(UPDATED_SUB_REPORT_ENTITY_NAME)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        ReportTemplateDTO reportTemplateDTO = reportTemplateMapper.toDto(updatedReportTemplate);

        restReportTemplateMockMvc
            .perform(
                put(ENTITY_API_URL_ID, reportTemplateDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(reportTemplateDTO))
            )
            .andExpect(status().isOk());

        // Validate the ReportTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedReportTemplateToMatchAllProperties(updatedReportTemplate);
    }

    @Test
    @Transactional
    void putNonExistingReportTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reportTemplate.setId(longCount.incrementAndGet());

        // Create the ReportTemplate
        ReportTemplateDTO reportTemplateDTO = reportTemplateMapper.toDto(reportTemplate);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restReportTemplateMockMvc
            .perform(
                put(ENTITY_API_URL_ID, reportTemplateDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(reportTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ReportTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchReportTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reportTemplate.setId(longCount.incrementAndGet());

        // Create the ReportTemplate
        ReportTemplateDTO reportTemplateDTO = reportTemplateMapper.toDto(reportTemplate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restReportTemplateMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(reportTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ReportTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamReportTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reportTemplate.setId(longCount.incrementAndGet());

        // Create the ReportTemplate
        ReportTemplateDTO reportTemplateDTO = reportTemplateMapper.toDto(reportTemplate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restReportTemplateMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(reportTemplateDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ReportTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateReportTemplateWithPatch() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the reportTemplate using partial update
        ReportTemplate partialUpdatedReportTemplate = new ReportTemplate();
        partialUpdatedReportTemplate.setId(reportTemplate.getId());

        partialUpdatedReportTemplate
            .entityName(UPDATED_ENTITY_NAME)
            .sqlQuery(UPDATED_SQL_QUERY)
            .reportTemplate(UPDATED_REPORT_TEMPLATE)
            .subReport(UPDATED_SUB_REPORT)
            .createdBy(UPDATED_CREATED_BY);

        restReportTemplateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedReportTemplate.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedReportTemplate))
            )
            .andExpect(status().isOk());

        // Validate the ReportTemplate in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertReportTemplateUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedReportTemplate, reportTemplate),
            getPersistedReportTemplate(reportTemplate)
        );
    }

    @Test
    @Transactional
    void fullUpdateReportTemplateWithPatch() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the reportTemplate using partial update
        ReportTemplate partialUpdatedReportTemplate = new ReportTemplate();
        partialUpdatedReportTemplate.setId(reportTemplate.getId());

        partialUpdatedReportTemplate
            .entityName(UPDATED_ENTITY_NAME)
            .description(UPDATED_DESCRIPTION)
            .parameters(UPDATED_PARAMETERS)
            .sqlQuery(UPDATED_SQL_QUERY)
            .reportTemplate(UPDATED_REPORT_TEMPLATE)
            .title(UPDATED_TITLE)
            .subReport(UPDATED_SUB_REPORT)
            .subReportEntityName(UPDATED_SUB_REPORT_ENTITY_NAME)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restReportTemplateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedReportTemplate.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedReportTemplate))
            )
            .andExpect(status().isOk());

        // Validate the ReportTemplate in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertReportTemplateUpdatableFieldsEquals(partialUpdatedReportTemplate, getPersistedReportTemplate(partialUpdatedReportTemplate));
    }

    @Test
    @Transactional
    void patchNonExistingReportTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reportTemplate.setId(longCount.incrementAndGet());

        // Create the ReportTemplate
        ReportTemplateDTO reportTemplateDTO = reportTemplateMapper.toDto(reportTemplate);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restReportTemplateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, reportTemplateDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(reportTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ReportTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchReportTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reportTemplate.setId(longCount.incrementAndGet());

        // Create the ReportTemplate
        ReportTemplateDTO reportTemplateDTO = reportTemplateMapper.toDto(reportTemplate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restReportTemplateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(reportTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ReportTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamReportTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reportTemplate.setId(longCount.incrementAndGet());

        // Create the ReportTemplate
        ReportTemplateDTO reportTemplateDTO = reportTemplateMapper.toDto(reportTemplate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restReportTemplateMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(reportTemplateDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ReportTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteReportTemplate() throws Exception {
        // Initialize the database
        insertedReportTemplate = reportTemplateRepository.saveAndFlush(reportTemplate);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the reportTemplate
        restReportTemplateMockMvc
            .perform(delete(ENTITY_API_URL_ID, reportTemplate.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return reportTemplateRepository.count();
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

    protected ReportTemplate getPersistedReportTemplate(ReportTemplate reportTemplate) {
        return reportTemplateRepository.findById(reportTemplate.getId()).orElseThrow();
    }

    protected void assertPersistedReportTemplateToMatchAllProperties(ReportTemplate expectedReportTemplate) {
        assertReportTemplateAllPropertiesEquals(expectedReportTemplate, getPersistedReportTemplate(expectedReportTemplate));
    }

    protected void assertPersistedReportTemplateToMatchUpdatableProperties(ReportTemplate expectedReportTemplate) {
        assertReportTemplateAllUpdatablePropertiesEquals(expectedReportTemplate, getPersistedReportTemplate(expectedReportTemplate));
    }
}
