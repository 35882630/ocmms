package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.MailTemplateAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.MailTemplate;
import com.ocmms.cmms.domain.ReportTemplate;
import com.ocmms.cmms.repository.MailTemplateRepository;
import com.ocmms.cmms.service.dto.MailTemplateDTO;
import com.ocmms.cmms.service.mapper.MailTemplateMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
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
 * Integration tests for the {@link MailTemplateResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class MailTemplateResourceIT {

    private static final String DEFAULT_CONTENT = "AAAAAAAAAA";
    private static final String UPDATED_CONTENT = "BBBBBBBBBB";

    private static final String DEFAULT_TITLE = "AAAAAAAAAA";
    private static final String UPDATED_TITLE = "BBBBBBBBBB";

    private static final String DEFAULT_TEMPLATE = "AAAAAAAAAA";
    private static final String UPDATED_TEMPLATE = "BBBBBBBBBB";

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_RECEPIENT_ADDRESS = "AAAAAAAAAA";
    private static final String UPDATED_RECEPIENT_ADDRESS = "BBBBBBBBBB";

    private static final String DEFAULT_COPY_ADDRESS = "AAAAAAAAAA";
    private static final String UPDATED_COPY_ADDRESS = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/mail-templates";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MailTemplateRepository mailTemplateRepository;

    @Autowired
    private MailTemplateMapper mailTemplateMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMailTemplateMockMvc;

    private MailTemplate mailTemplate;

    private MailTemplate insertedMailTemplate;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MailTemplate createEntity() {
        return new MailTemplate()
            .content(DEFAULT_CONTENT)
            .title(DEFAULT_TITLE)
            .template(DEFAULT_TEMPLATE)
            .name(DEFAULT_NAME)
            .recepientAddress(DEFAULT_RECEPIENT_ADDRESS)
            .copyAddress(DEFAULT_COPY_ADDRESS)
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
    public static MailTemplate createUpdatedEntity() {
        return new MailTemplate()
            .content(UPDATED_CONTENT)
            .title(UPDATED_TITLE)
            .template(UPDATED_TEMPLATE)
            .name(UPDATED_NAME)
            .recepientAddress(UPDATED_RECEPIENT_ADDRESS)
            .copyAddress(UPDATED_COPY_ADDRESS)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        mailTemplate = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMailTemplate != null) {
            mailTemplateRepository.delete(insertedMailTemplate);
            insertedMailTemplate = null;
        }
    }

    @Test
    @Transactional
    void createMailTemplate() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MailTemplate
        MailTemplateDTO mailTemplateDTO = mailTemplateMapper.toDto(mailTemplate);
        var returnedMailTemplateDTO = om.readValue(
            restMailTemplateMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mailTemplateDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MailTemplateDTO.class
        );

        // Validate the MailTemplate in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMailTemplate = mailTemplateMapper.toEntity(returnedMailTemplateDTO);
        assertMailTemplateUpdatableFieldsEquals(returnedMailTemplate, getPersistedMailTemplate(returnedMailTemplate));

        insertedMailTemplate = returnedMailTemplate;
    }

    @Test
    @Transactional
    void createMailTemplateWithExistingId() throws Exception {
        // Create the MailTemplate with an existing ID
        mailTemplate.setId(1L);
        MailTemplateDTO mailTemplateDTO = mailTemplateMapper.toDto(mailTemplate);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMailTemplateMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mailTemplateDTO)))
            .andExpect(status().isBadRequest());

        // Validate the MailTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllMailTemplates() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList
        restMailTemplateMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(mailTemplate.getId().intValue())))
            .andExpect(jsonPath("$.[*].content").value(hasItem(DEFAULT_CONTENT)))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].template").value(hasItem(DEFAULT_TEMPLATE)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].recepientAddress").value(hasItem(DEFAULT_RECEPIENT_ADDRESS)))
            .andExpect(jsonPath("$.[*].copyAddress").value(hasItem(DEFAULT_COPY_ADDRESS)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getMailTemplate() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get the mailTemplate
        restMailTemplateMockMvc
            .perform(get(ENTITY_API_URL_ID, mailTemplate.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(mailTemplate.getId().intValue()))
            .andExpect(jsonPath("$.content").value(DEFAULT_CONTENT))
            .andExpect(jsonPath("$.title").value(DEFAULT_TITLE))
            .andExpect(jsonPath("$.template").value(DEFAULT_TEMPLATE))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.recepientAddress").value(DEFAULT_RECEPIENT_ADDRESS))
            .andExpect(jsonPath("$.copyAddress").value(DEFAULT_COPY_ADDRESS))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getMailTemplatesByIdFiltering() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        Long id = mailTemplate.getId();

        defaultMailTemplateFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultMailTemplateFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultMailTemplateFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllMailTemplatesByContentIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where content equals to
        defaultMailTemplateFiltering("content.equals=" + DEFAULT_CONTENT, "content.equals=" + UPDATED_CONTENT);
    }

    @Test
    @Transactional
    void getAllMailTemplatesByContentIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where content in
        defaultMailTemplateFiltering("content.in=" + DEFAULT_CONTENT + "," + UPDATED_CONTENT, "content.in=" + UPDATED_CONTENT);
    }

    @Test
    @Transactional
    void getAllMailTemplatesByContentIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where content is not null
        defaultMailTemplateFiltering("content.specified=true", "content.specified=false");
    }

    @Test
    @Transactional
    void getAllMailTemplatesByContentContainsSomething() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where content contains
        defaultMailTemplateFiltering("content.contains=" + DEFAULT_CONTENT, "content.contains=" + UPDATED_CONTENT);
    }

    @Test
    @Transactional
    void getAllMailTemplatesByContentNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where content does not contain
        defaultMailTemplateFiltering("content.doesNotContain=" + UPDATED_CONTENT, "content.doesNotContain=" + DEFAULT_CONTENT);
    }

    @Test
    @Transactional
    void getAllMailTemplatesByTitleIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where title equals to
        defaultMailTemplateFiltering("title.equals=" + DEFAULT_TITLE, "title.equals=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllMailTemplatesByTitleIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where title in
        defaultMailTemplateFiltering("title.in=" + DEFAULT_TITLE + "," + UPDATED_TITLE, "title.in=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllMailTemplatesByTitleIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where title is not null
        defaultMailTemplateFiltering("title.specified=true", "title.specified=false");
    }

    @Test
    @Transactional
    void getAllMailTemplatesByTitleContainsSomething() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where title contains
        defaultMailTemplateFiltering("title.contains=" + DEFAULT_TITLE, "title.contains=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllMailTemplatesByTitleNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where title does not contain
        defaultMailTemplateFiltering("title.doesNotContain=" + UPDATED_TITLE, "title.doesNotContain=" + DEFAULT_TITLE);
    }

    @Test
    @Transactional
    void getAllMailTemplatesByTemplateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where template equals to
        defaultMailTemplateFiltering("template.equals=" + DEFAULT_TEMPLATE, "template.equals=" + UPDATED_TEMPLATE);
    }

    @Test
    @Transactional
    void getAllMailTemplatesByTemplateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where template in
        defaultMailTemplateFiltering("template.in=" + DEFAULT_TEMPLATE + "," + UPDATED_TEMPLATE, "template.in=" + UPDATED_TEMPLATE);
    }

    @Test
    @Transactional
    void getAllMailTemplatesByTemplateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where template is not null
        defaultMailTemplateFiltering("template.specified=true", "template.specified=false");
    }

    @Test
    @Transactional
    void getAllMailTemplatesByTemplateContainsSomething() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where template contains
        defaultMailTemplateFiltering("template.contains=" + DEFAULT_TEMPLATE, "template.contains=" + UPDATED_TEMPLATE);
    }

    @Test
    @Transactional
    void getAllMailTemplatesByTemplateNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where template does not contain
        defaultMailTemplateFiltering("template.doesNotContain=" + UPDATED_TEMPLATE, "template.doesNotContain=" + DEFAULT_TEMPLATE);
    }

    @Test
    @Transactional
    void getAllMailTemplatesByNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where name equals to
        defaultMailTemplateFiltering("name.equals=" + DEFAULT_NAME, "name.equals=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllMailTemplatesByNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where name in
        defaultMailTemplateFiltering("name.in=" + DEFAULT_NAME + "," + UPDATED_NAME, "name.in=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllMailTemplatesByNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where name is not null
        defaultMailTemplateFiltering("name.specified=true", "name.specified=false");
    }

    @Test
    @Transactional
    void getAllMailTemplatesByNameContainsSomething() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where name contains
        defaultMailTemplateFiltering("name.contains=" + DEFAULT_NAME, "name.contains=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllMailTemplatesByNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where name does not contain
        defaultMailTemplateFiltering("name.doesNotContain=" + UPDATED_NAME, "name.doesNotContain=" + DEFAULT_NAME);
    }

    @Test
    @Transactional
    void getAllMailTemplatesByRecepientAddressIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where recepientAddress equals to
        defaultMailTemplateFiltering(
            "recepientAddress.equals=" + DEFAULT_RECEPIENT_ADDRESS,
            "recepientAddress.equals=" + UPDATED_RECEPIENT_ADDRESS
        );
    }

    @Test
    @Transactional
    void getAllMailTemplatesByRecepientAddressIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where recepientAddress in
        defaultMailTemplateFiltering(
            "recepientAddress.in=" + DEFAULT_RECEPIENT_ADDRESS + "," + UPDATED_RECEPIENT_ADDRESS,
            "recepientAddress.in=" + UPDATED_RECEPIENT_ADDRESS
        );
    }

    @Test
    @Transactional
    void getAllMailTemplatesByRecepientAddressIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where recepientAddress is not null
        defaultMailTemplateFiltering("recepientAddress.specified=true", "recepientAddress.specified=false");
    }

    @Test
    @Transactional
    void getAllMailTemplatesByRecepientAddressContainsSomething() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where recepientAddress contains
        defaultMailTemplateFiltering(
            "recepientAddress.contains=" + DEFAULT_RECEPIENT_ADDRESS,
            "recepientAddress.contains=" + UPDATED_RECEPIENT_ADDRESS
        );
    }

    @Test
    @Transactional
    void getAllMailTemplatesByRecepientAddressNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where recepientAddress does not contain
        defaultMailTemplateFiltering(
            "recepientAddress.doesNotContain=" + UPDATED_RECEPIENT_ADDRESS,
            "recepientAddress.doesNotContain=" + DEFAULT_RECEPIENT_ADDRESS
        );
    }

    @Test
    @Transactional
    void getAllMailTemplatesByCopyAddressIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where copyAddress equals to
        defaultMailTemplateFiltering("copyAddress.equals=" + DEFAULT_COPY_ADDRESS, "copyAddress.equals=" + UPDATED_COPY_ADDRESS);
    }

    @Test
    @Transactional
    void getAllMailTemplatesByCopyAddressIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where copyAddress in
        defaultMailTemplateFiltering(
            "copyAddress.in=" + DEFAULT_COPY_ADDRESS + "," + UPDATED_COPY_ADDRESS,
            "copyAddress.in=" + UPDATED_COPY_ADDRESS
        );
    }

    @Test
    @Transactional
    void getAllMailTemplatesByCopyAddressIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where copyAddress is not null
        defaultMailTemplateFiltering("copyAddress.specified=true", "copyAddress.specified=false");
    }

    @Test
    @Transactional
    void getAllMailTemplatesByCopyAddressContainsSomething() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where copyAddress contains
        defaultMailTemplateFiltering("copyAddress.contains=" + DEFAULT_COPY_ADDRESS, "copyAddress.contains=" + UPDATED_COPY_ADDRESS);
    }

    @Test
    @Transactional
    void getAllMailTemplatesByCopyAddressNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where copyAddress does not contain
        defaultMailTemplateFiltering(
            "copyAddress.doesNotContain=" + UPDATED_COPY_ADDRESS,
            "copyAddress.doesNotContain=" + DEFAULT_COPY_ADDRESS
        );
    }

    @Test
    @Transactional
    void getAllMailTemplatesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where createdBy equals to
        defaultMailTemplateFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllMailTemplatesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where createdBy in
        defaultMailTemplateFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllMailTemplatesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where createdBy is not null
        defaultMailTemplateFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllMailTemplatesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where createdBy contains
        defaultMailTemplateFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllMailTemplatesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where createdBy does not contain
        defaultMailTemplateFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllMailTemplatesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where createdDate equals to
        defaultMailTemplateFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllMailTemplatesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where createdDate in
        defaultMailTemplateFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllMailTemplatesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where createdDate is not null
        defaultMailTemplateFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllMailTemplatesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where lastModifiedBy equals to
        defaultMailTemplateFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllMailTemplatesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where lastModifiedBy in
        defaultMailTemplateFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllMailTemplatesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where lastModifiedBy is not null
        defaultMailTemplateFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllMailTemplatesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where lastModifiedBy contains
        defaultMailTemplateFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllMailTemplatesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where lastModifiedBy does not contain
        defaultMailTemplateFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllMailTemplatesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where lastModifiedDate equals to
        defaultMailTemplateFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllMailTemplatesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where lastModifiedDate in
        defaultMailTemplateFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllMailTemplatesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        // Get all the mailTemplateList where lastModifiedDate is not null
        defaultMailTemplateFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllMailTemplatesByReportTemplateIsEqualToSomething() throws Exception {
        ReportTemplate reportTemplate;
        if (TestUtil.findAll(em, ReportTemplate.class).isEmpty()) {
            mailTemplateRepository.saveAndFlush(mailTemplate);
            reportTemplate = ReportTemplateResourceIT.createEntity();
        } else {
            reportTemplate = TestUtil.findAll(em, ReportTemplate.class).getFirst();
        }
        em.persist(reportTemplate);
        em.flush();
        mailTemplate.addReportTemplate(reportTemplate);
        mailTemplateRepository.saveAndFlush(mailTemplate);
        Long reportTemplateId = reportTemplate.getId();
        // Get all the mailTemplateList where reportTemplate equals to reportTemplateId
        defaultMailTemplateShouldBeFound("reportTemplateId.equals=" + reportTemplateId);

        // Get all the mailTemplateList where reportTemplate equals to (reportTemplateId + 1)
        defaultMailTemplateShouldNotBeFound("reportTemplateId.equals=" + (reportTemplateId + 1));
    }

    private void defaultMailTemplateFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultMailTemplateShouldBeFound(shouldBeFound);
        defaultMailTemplateShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultMailTemplateShouldBeFound(String filter) throws Exception {
        restMailTemplateMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(mailTemplate.getId().intValue())))
            .andExpect(jsonPath("$.[*].content").value(hasItem(DEFAULT_CONTENT)))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].template").value(hasItem(DEFAULT_TEMPLATE)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].recepientAddress").value(hasItem(DEFAULT_RECEPIENT_ADDRESS)))
            .andExpect(jsonPath("$.[*].copyAddress").value(hasItem(DEFAULT_COPY_ADDRESS)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restMailTemplateMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultMailTemplateShouldNotBeFound(String filter) throws Exception {
        restMailTemplateMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restMailTemplateMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingMailTemplate() throws Exception {
        // Get the mailTemplate
        restMailTemplateMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMailTemplate() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mailTemplate
        MailTemplate updatedMailTemplate = mailTemplateRepository.findById(mailTemplate.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedMailTemplate are not directly saved in db
        em.detach(updatedMailTemplate);
        updatedMailTemplate
            .content(UPDATED_CONTENT)
            .title(UPDATED_TITLE)
            .template(UPDATED_TEMPLATE)
            .name(UPDATED_NAME)
            .recepientAddress(UPDATED_RECEPIENT_ADDRESS)
            .copyAddress(UPDATED_COPY_ADDRESS)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        MailTemplateDTO mailTemplateDTO = mailTemplateMapper.toDto(updatedMailTemplate);

        restMailTemplateMockMvc
            .perform(
                put(ENTITY_API_URL_ID, mailTemplateDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mailTemplateDTO))
            )
            .andExpect(status().isOk());

        // Validate the MailTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMailTemplateToMatchAllProperties(updatedMailTemplate);
    }

    @Test
    @Transactional
    void putNonExistingMailTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mailTemplate.setId(longCount.incrementAndGet());

        // Create the MailTemplate
        MailTemplateDTO mailTemplateDTO = mailTemplateMapper.toDto(mailTemplate);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMailTemplateMockMvc
            .perform(
                put(ENTITY_API_URL_ID, mailTemplateDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mailTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MailTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMailTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mailTemplate.setId(longCount.incrementAndGet());

        // Create the MailTemplate
        MailTemplateDTO mailTemplateDTO = mailTemplateMapper.toDto(mailTemplate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMailTemplateMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mailTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MailTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMailTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mailTemplate.setId(longCount.incrementAndGet());

        // Create the MailTemplate
        MailTemplateDTO mailTemplateDTO = mailTemplateMapper.toDto(mailTemplate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMailTemplateMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mailTemplateDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MailTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMailTemplateWithPatch() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mailTemplate using partial update
        MailTemplate partialUpdatedMailTemplate = new MailTemplate();
        partialUpdatedMailTemplate.setId(mailTemplate.getId());

        partialUpdatedMailTemplate.name(UPDATED_NAME).lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restMailTemplateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMailTemplate.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMailTemplate))
            )
            .andExpect(status().isOk());

        // Validate the MailTemplate in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMailTemplateUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMailTemplate, mailTemplate),
            getPersistedMailTemplate(mailTemplate)
        );
    }

    @Test
    @Transactional
    void fullUpdateMailTemplateWithPatch() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mailTemplate using partial update
        MailTemplate partialUpdatedMailTemplate = new MailTemplate();
        partialUpdatedMailTemplate.setId(mailTemplate.getId());

        partialUpdatedMailTemplate
            .content(UPDATED_CONTENT)
            .title(UPDATED_TITLE)
            .template(UPDATED_TEMPLATE)
            .name(UPDATED_NAME)
            .recepientAddress(UPDATED_RECEPIENT_ADDRESS)
            .copyAddress(UPDATED_COPY_ADDRESS)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restMailTemplateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMailTemplate.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMailTemplate))
            )
            .andExpect(status().isOk());

        // Validate the MailTemplate in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMailTemplateUpdatableFieldsEquals(partialUpdatedMailTemplate, getPersistedMailTemplate(partialUpdatedMailTemplate));
    }

    @Test
    @Transactional
    void patchNonExistingMailTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mailTemplate.setId(longCount.incrementAndGet());

        // Create the MailTemplate
        MailTemplateDTO mailTemplateDTO = mailTemplateMapper.toDto(mailTemplate);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMailTemplateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, mailTemplateDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(mailTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MailTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMailTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mailTemplate.setId(longCount.incrementAndGet());

        // Create the MailTemplate
        MailTemplateDTO mailTemplateDTO = mailTemplateMapper.toDto(mailTemplate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMailTemplateMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(mailTemplateDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MailTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMailTemplate() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mailTemplate.setId(longCount.incrementAndGet());

        // Create the MailTemplate
        MailTemplateDTO mailTemplateDTO = mailTemplateMapper.toDto(mailTemplate);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMailTemplateMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(mailTemplateDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MailTemplate in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMailTemplate() throws Exception {
        // Initialize the database
        insertedMailTemplate = mailTemplateRepository.saveAndFlush(mailTemplate);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the mailTemplate
        restMailTemplateMockMvc
            .perform(delete(ENTITY_API_URL_ID, mailTemplate.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return mailTemplateRepository.count();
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

    protected MailTemplate getPersistedMailTemplate(MailTemplate mailTemplate) {
        return mailTemplateRepository.findById(mailTemplate.getId()).orElseThrow();
    }

    protected void assertPersistedMailTemplateToMatchAllProperties(MailTemplate expectedMailTemplate) {
        assertMailTemplateAllPropertiesEquals(expectedMailTemplate, getPersistedMailTemplate(expectedMailTemplate));
    }

    protected void assertPersistedMailTemplateToMatchUpdatableProperties(MailTemplate expectedMailTemplate) {
        assertMailTemplateAllUpdatablePropertiesEquals(expectedMailTemplate, getPersistedMailTemplate(expectedMailTemplate));
    }
}
