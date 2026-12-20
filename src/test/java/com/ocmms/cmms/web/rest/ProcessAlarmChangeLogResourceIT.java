package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ProcessAlarmChangeLogAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.ProcessAlarmChangeLog;
import com.ocmms.cmms.domain.ProcessAlarmDefinition;
import com.ocmms.cmms.repository.ProcessAlarmChangeLogRepository;
import com.ocmms.cmms.service.ProcessAlarmChangeLogService;
import com.ocmms.cmms.service.dto.ProcessAlarmChangeLogDTO;
import com.ocmms.cmms.service.mapper.ProcessAlarmChangeLogMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.LocalDate;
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
 * Integration tests for the {@link ProcessAlarmChangeLogResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ProcessAlarmChangeLogResourceIT {

    private static final String DEFAULT_CHANGED_ATTRIBUTE = "AAAAAAAAAA";
    private static final String UPDATED_CHANGED_ATTRIBUTE = "BBBBBBBBBB";

    private static final String DEFAULT_BEFORE_VALUE = "AAAAAAAAAA";
    private static final String UPDATED_BEFORE_VALUE = "BBBBBBBBBB";

    private static final String DEFAULT_NEW_VALUE = "AAAAAAAAAA";
    private static final String UPDATED_NEW_VALUE = "BBBBBBBBBB";

    private static final String DEFAULT_CHANGE_REASON = "AAAAAAAAAA";
    private static final String UPDATED_CHANGE_REASON = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_CHANGE_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_CHANGE_DATE = LocalDate.parse("2026-12-02");
    private static final LocalDate SMALLER_CHANGE_DATE = LocalDate.ofEpochDay(-1L);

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

    private static final String ENTITY_API_URL = "/api/process-alarm-change-logs";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ProcessAlarmChangeLogRepository processAlarmChangeLogRepository;

    @Mock
    private ProcessAlarmChangeLogRepository processAlarmChangeLogRepositoryMock;

    @Autowired
    private ProcessAlarmChangeLogMapper processAlarmChangeLogMapper;

    @Mock
    private ProcessAlarmChangeLogService processAlarmChangeLogServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restProcessAlarmChangeLogMockMvc;

    private ProcessAlarmChangeLog processAlarmChangeLog;

    private ProcessAlarmChangeLog insertedProcessAlarmChangeLog;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProcessAlarmChangeLog createEntity() {
        return new ProcessAlarmChangeLog()
            .changedAttribute(DEFAULT_CHANGED_ATTRIBUTE)
            .beforeValue(DEFAULT_BEFORE_VALUE)
            .newValue(DEFAULT_NEW_VALUE)
            .changeReason(DEFAULT_CHANGE_REASON)
            .changeDate(DEFAULT_CHANGE_DATE)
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
    public static ProcessAlarmChangeLog createUpdatedEntity() {
        return new ProcessAlarmChangeLog()
            .changedAttribute(UPDATED_CHANGED_ATTRIBUTE)
            .beforeValue(UPDATED_BEFORE_VALUE)
            .newValue(UPDATED_NEW_VALUE)
            .changeReason(UPDATED_CHANGE_REASON)
            .changeDate(UPDATED_CHANGE_DATE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        processAlarmChangeLog = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedProcessAlarmChangeLog != null) {
            processAlarmChangeLogRepository.delete(insertedProcessAlarmChangeLog);
            insertedProcessAlarmChangeLog = null;
        }
    }

    @Test
    @Transactional
    void createProcessAlarmChangeLog() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ProcessAlarmChangeLog
        ProcessAlarmChangeLogDTO processAlarmChangeLogDTO = processAlarmChangeLogMapper.toDto(processAlarmChangeLog);
        var returnedProcessAlarmChangeLogDTO = om.readValue(
            restProcessAlarmChangeLogMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(processAlarmChangeLogDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ProcessAlarmChangeLogDTO.class
        );

        // Validate the ProcessAlarmChangeLog in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedProcessAlarmChangeLog = processAlarmChangeLogMapper.toEntity(returnedProcessAlarmChangeLogDTO);
        assertProcessAlarmChangeLogUpdatableFieldsEquals(
            returnedProcessAlarmChangeLog,
            getPersistedProcessAlarmChangeLog(returnedProcessAlarmChangeLog)
        );

        insertedProcessAlarmChangeLog = returnedProcessAlarmChangeLog;
    }

    @Test
    @Transactional
    void createProcessAlarmChangeLogWithExistingId() throws Exception {
        // Create the ProcessAlarmChangeLog with an existing ID
        processAlarmChangeLog.setId(1L);
        ProcessAlarmChangeLogDTO processAlarmChangeLogDTO = processAlarmChangeLogMapper.toDto(processAlarmChangeLog);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restProcessAlarmChangeLogMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(processAlarmChangeLogDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ProcessAlarmChangeLog in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogs() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList
        restProcessAlarmChangeLogMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(processAlarmChangeLog.getId().intValue())))
            .andExpect(jsonPath("$.[*].changedAttribute").value(hasItem(DEFAULT_CHANGED_ATTRIBUTE)))
            .andExpect(jsonPath("$.[*].beforeValue").value(hasItem(DEFAULT_BEFORE_VALUE)))
            .andExpect(jsonPath("$.[*].newValue").value(hasItem(DEFAULT_NEW_VALUE)))
            .andExpect(jsonPath("$.[*].changeReason").value(hasItem(DEFAULT_CHANGE_REASON)))
            .andExpect(jsonPath("$.[*].changeDate").value(hasItem(DEFAULT_CHANGE_DATE.toString())))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProcessAlarmChangeLogsWithEagerRelationshipsIsEnabled() throws Exception {
        when(processAlarmChangeLogServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProcessAlarmChangeLogMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(processAlarmChangeLogServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProcessAlarmChangeLogsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(processAlarmChangeLogServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProcessAlarmChangeLogMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(processAlarmChangeLogRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getProcessAlarmChangeLog() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get the processAlarmChangeLog
        restProcessAlarmChangeLogMockMvc
            .perform(get(ENTITY_API_URL_ID, processAlarmChangeLog.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(processAlarmChangeLog.getId().intValue()))
            .andExpect(jsonPath("$.changedAttribute").value(DEFAULT_CHANGED_ATTRIBUTE))
            .andExpect(jsonPath("$.beforeValue").value(DEFAULT_BEFORE_VALUE))
            .andExpect(jsonPath("$.newValue").value(DEFAULT_NEW_VALUE))
            .andExpect(jsonPath("$.changeReason").value(DEFAULT_CHANGE_REASON))
            .andExpect(jsonPath("$.changeDate").value(DEFAULT_CHANGE_DATE.toString()))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getProcessAlarmChangeLogsByIdFiltering() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        Long id = processAlarmChangeLog.getId();

        defaultProcessAlarmChangeLogFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultProcessAlarmChangeLogFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultProcessAlarmChangeLogFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByChangedAttributeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where changedAttribute equals to
        defaultProcessAlarmChangeLogFiltering(
            "changedAttribute.equals=" + DEFAULT_CHANGED_ATTRIBUTE,
            "changedAttribute.equals=" + UPDATED_CHANGED_ATTRIBUTE
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByChangedAttributeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where changedAttribute in
        defaultProcessAlarmChangeLogFiltering(
            "changedAttribute.in=" + DEFAULT_CHANGED_ATTRIBUTE + "," + UPDATED_CHANGED_ATTRIBUTE,
            "changedAttribute.in=" + UPDATED_CHANGED_ATTRIBUTE
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByChangedAttributeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where changedAttribute is not null
        defaultProcessAlarmChangeLogFiltering("changedAttribute.specified=true", "changedAttribute.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByChangedAttributeContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where changedAttribute contains
        defaultProcessAlarmChangeLogFiltering(
            "changedAttribute.contains=" + DEFAULT_CHANGED_ATTRIBUTE,
            "changedAttribute.contains=" + UPDATED_CHANGED_ATTRIBUTE
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByChangedAttributeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where changedAttribute does not contain
        defaultProcessAlarmChangeLogFiltering(
            "changedAttribute.doesNotContain=" + UPDATED_CHANGED_ATTRIBUTE,
            "changedAttribute.doesNotContain=" + DEFAULT_CHANGED_ATTRIBUTE
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByBeforeValueIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where beforeValue equals to
        defaultProcessAlarmChangeLogFiltering("beforeValue.equals=" + DEFAULT_BEFORE_VALUE, "beforeValue.equals=" + UPDATED_BEFORE_VALUE);
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByBeforeValueIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where beforeValue in
        defaultProcessAlarmChangeLogFiltering(
            "beforeValue.in=" + DEFAULT_BEFORE_VALUE + "," + UPDATED_BEFORE_VALUE,
            "beforeValue.in=" + UPDATED_BEFORE_VALUE
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByBeforeValueIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where beforeValue is not null
        defaultProcessAlarmChangeLogFiltering("beforeValue.specified=true", "beforeValue.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByBeforeValueContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where beforeValue contains
        defaultProcessAlarmChangeLogFiltering(
            "beforeValue.contains=" + DEFAULT_BEFORE_VALUE,
            "beforeValue.contains=" + UPDATED_BEFORE_VALUE
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByBeforeValueNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where beforeValue does not contain
        defaultProcessAlarmChangeLogFiltering(
            "beforeValue.doesNotContain=" + UPDATED_BEFORE_VALUE,
            "beforeValue.doesNotContain=" + DEFAULT_BEFORE_VALUE
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByNewValueIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where newValue equals to
        defaultProcessAlarmChangeLogFiltering("newValue.equals=" + DEFAULT_NEW_VALUE, "newValue.equals=" + UPDATED_NEW_VALUE);
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByNewValueIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where newValue in
        defaultProcessAlarmChangeLogFiltering(
            "newValue.in=" + DEFAULT_NEW_VALUE + "," + UPDATED_NEW_VALUE,
            "newValue.in=" + UPDATED_NEW_VALUE
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByNewValueIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where newValue is not null
        defaultProcessAlarmChangeLogFiltering("newValue.specified=true", "newValue.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByNewValueContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where newValue contains
        defaultProcessAlarmChangeLogFiltering("newValue.contains=" + DEFAULT_NEW_VALUE, "newValue.contains=" + UPDATED_NEW_VALUE);
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByNewValueNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where newValue does not contain
        defaultProcessAlarmChangeLogFiltering(
            "newValue.doesNotContain=" + UPDATED_NEW_VALUE,
            "newValue.doesNotContain=" + DEFAULT_NEW_VALUE
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByChangeReasonIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where changeReason equals to
        defaultProcessAlarmChangeLogFiltering(
            "changeReason.equals=" + DEFAULT_CHANGE_REASON,
            "changeReason.equals=" + UPDATED_CHANGE_REASON
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByChangeReasonIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where changeReason in
        defaultProcessAlarmChangeLogFiltering(
            "changeReason.in=" + DEFAULT_CHANGE_REASON + "," + UPDATED_CHANGE_REASON,
            "changeReason.in=" + UPDATED_CHANGE_REASON
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByChangeReasonIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where changeReason is not null
        defaultProcessAlarmChangeLogFiltering("changeReason.specified=true", "changeReason.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByChangeReasonContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where changeReason contains
        defaultProcessAlarmChangeLogFiltering(
            "changeReason.contains=" + DEFAULT_CHANGE_REASON,
            "changeReason.contains=" + UPDATED_CHANGE_REASON
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByChangeReasonNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where changeReason does not contain
        defaultProcessAlarmChangeLogFiltering(
            "changeReason.doesNotContain=" + UPDATED_CHANGE_REASON,
            "changeReason.doesNotContain=" + DEFAULT_CHANGE_REASON
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByChangeDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where changeDate equals to
        defaultProcessAlarmChangeLogFiltering("changeDate.equals=" + DEFAULT_CHANGE_DATE, "changeDate.equals=" + UPDATED_CHANGE_DATE);
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByChangeDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where changeDate in
        defaultProcessAlarmChangeLogFiltering(
            "changeDate.in=" + DEFAULT_CHANGE_DATE + "," + UPDATED_CHANGE_DATE,
            "changeDate.in=" + UPDATED_CHANGE_DATE
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByChangeDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where changeDate is not null
        defaultProcessAlarmChangeLogFiltering("changeDate.specified=true", "changeDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByChangeDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where changeDate is greater than or equal to
        defaultProcessAlarmChangeLogFiltering(
            "changeDate.greaterThanOrEqual=" + DEFAULT_CHANGE_DATE,
            "changeDate.greaterThanOrEqual=" + UPDATED_CHANGE_DATE
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByChangeDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where changeDate is less than or equal to
        defaultProcessAlarmChangeLogFiltering(
            "changeDate.lessThanOrEqual=" + DEFAULT_CHANGE_DATE,
            "changeDate.lessThanOrEqual=" + SMALLER_CHANGE_DATE
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByChangeDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where changeDate is less than
        defaultProcessAlarmChangeLogFiltering("changeDate.lessThan=" + UPDATED_CHANGE_DATE, "changeDate.lessThan=" + DEFAULT_CHANGE_DATE);
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByChangeDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where changeDate is greater than
        defaultProcessAlarmChangeLogFiltering(
            "changeDate.greaterThan=" + SMALLER_CHANGE_DATE,
            "changeDate.greaterThan=" + DEFAULT_CHANGE_DATE
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where memo equals to
        defaultProcessAlarmChangeLogFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where memo in
        defaultProcessAlarmChangeLogFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where memo is not null
        defaultProcessAlarmChangeLogFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where memo contains
        defaultProcessAlarmChangeLogFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where memo does not contain
        defaultProcessAlarmChangeLogFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where createdBy equals to
        defaultProcessAlarmChangeLogFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where createdBy in
        defaultProcessAlarmChangeLogFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where createdBy is not null
        defaultProcessAlarmChangeLogFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where createdBy contains
        defaultProcessAlarmChangeLogFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where createdBy does not contain
        defaultProcessAlarmChangeLogFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where createdDate equals to
        defaultProcessAlarmChangeLogFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where createdDate in
        defaultProcessAlarmChangeLogFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where createdDate is not null
        defaultProcessAlarmChangeLogFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where lastModifiedBy equals to
        defaultProcessAlarmChangeLogFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where lastModifiedBy in
        defaultProcessAlarmChangeLogFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where lastModifiedBy is not null
        defaultProcessAlarmChangeLogFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where lastModifiedBy contains
        defaultProcessAlarmChangeLogFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where lastModifiedBy does not contain
        defaultProcessAlarmChangeLogFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where lastModifiedDate equals to
        defaultProcessAlarmChangeLogFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where lastModifiedDate in
        defaultProcessAlarmChangeLogFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        // Get all the processAlarmChangeLogList where lastModifiedDate is not null
        defaultProcessAlarmChangeLogFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByReleasedByIsEqualToSomething() throws Exception {
        OrganizationMember releasedBy;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);
            releasedBy = OrganizationMemberResourceIT.createEntity();
        } else {
            releasedBy = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(releasedBy);
        em.flush();
        processAlarmChangeLog.setReleasedBy(releasedBy);
        processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);
        Long releasedById = releasedBy.getId();
        // Get all the processAlarmChangeLogList where releasedBy equals to releasedById
        defaultProcessAlarmChangeLogShouldBeFound("releasedById.equals=" + releasedById);

        // Get all the processAlarmChangeLogList where releasedBy equals to (releasedById + 1)
        defaultProcessAlarmChangeLogShouldNotBeFound("releasedById.equals=" + (releasedById + 1));
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByReviewedByIsEqualToSomething() throws Exception {
        OrganizationMember reviewedBy;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);
            reviewedBy = OrganizationMemberResourceIT.createEntity();
        } else {
            reviewedBy = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(reviewedBy);
        em.flush();
        processAlarmChangeLog.setReviewedBy(reviewedBy);
        processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);
        Long reviewedById = reviewedBy.getId();
        // Get all the processAlarmChangeLogList where reviewedBy equals to reviewedById
        defaultProcessAlarmChangeLogShouldBeFound("reviewedById.equals=" + reviewedById);

        // Get all the processAlarmChangeLogList where reviewedBy equals to (reviewedById + 1)
        defaultProcessAlarmChangeLogShouldNotBeFound("reviewedById.equals=" + (reviewedById + 1));
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByDevelopedByIsEqualToSomething() throws Exception {
        OrganizationMember developedBy;
        if (TestUtil.findAll(em, OrganizationMember.class).isEmpty()) {
            processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);
            developedBy = OrganizationMemberResourceIT.createEntity();
        } else {
            developedBy = TestUtil.findAll(em, OrganizationMember.class).getFirst();
        }
        em.persist(developedBy);
        em.flush();
        processAlarmChangeLog.setDevelopedBy(developedBy);
        processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);
        Long developedById = developedBy.getId();
        // Get all the processAlarmChangeLogList where developedBy equals to developedById
        defaultProcessAlarmChangeLogShouldBeFound("developedById.equals=" + developedById);

        // Get all the processAlarmChangeLogList where developedBy equals to (developedById + 1)
        defaultProcessAlarmChangeLogShouldNotBeFound("developedById.equals=" + (developedById + 1));
    }

    @Test
    @Transactional
    void getAllProcessAlarmChangeLogsByProcessAlarmDefinitionIsEqualToSomething() throws Exception {
        ProcessAlarmDefinition processAlarmDefinition;
        if (TestUtil.findAll(em, ProcessAlarmDefinition.class).isEmpty()) {
            processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);
            processAlarmDefinition = ProcessAlarmDefinitionResourceIT.createEntity();
        } else {
            processAlarmDefinition = TestUtil.findAll(em, ProcessAlarmDefinition.class).getFirst();
        }
        em.persist(processAlarmDefinition);
        em.flush();
        processAlarmChangeLog.setProcessAlarmDefinition(processAlarmDefinition);
        processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);
        Long processAlarmDefinitionId = processAlarmDefinition.getId();
        // Get all the processAlarmChangeLogList where processAlarmDefinition equals to processAlarmDefinitionId
        defaultProcessAlarmChangeLogShouldBeFound("processAlarmDefinitionId.equals=" + processAlarmDefinitionId);

        // Get all the processAlarmChangeLogList where processAlarmDefinition equals to (processAlarmDefinitionId + 1)
        defaultProcessAlarmChangeLogShouldNotBeFound("processAlarmDefinitionId.equals=" + (processAlarmDefinitionId + 1));
    }

    private void defaultProcessAlarmChangeLogFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultProcessAlarmChangeLogShouldBeFound(shouldBeFound);
        defaultProcessAlarmChangeLogShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultProcessAlarmChangeLogShouldBeFound(String filter) throws Exception {
        restProcessAlarmChangeLogMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(processAlarmChangeLog.getId().intValue())))
            .andExpect(jsonPath("$.[*].changedAttribute").value(hasItem(DEFAULT_CHANGED_ATTRIBUTE)))
            .andExpect(jsonPath("$.[*].beforeValue").value(hasItem(DEFAULT_BEFORE_VALUE)))
            .andExpect(jsonPath("$.[*].newValue").value(hasItem(DEFAULT_NEW_VALUE)))
            .andExpect(jsonPath("$.[*].changeReason").value(hasItem(DEFAULT_CHANGE_REASON)))
            .andExpect(jsonPath("$.[*].changeDate").value(hasItem(DEFAULT_CHANGE_DATE.toString())))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restProcessAlarmChangeLogMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultProcessAlarmChangeLogShouldNotBeFound(String filter) throws Exception {
        restProcessAlarmChangeLogMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restProcessAlarmChangeLogMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingProcessAlarmChangeLog() throws Exception {
        // Get the processAlarmChangeLog
        restProcessAlarmChangeLogMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingProcessAlarmChangeLog() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the processAlarmChangeLog
        ProcessAlarmChangeLog updatedProcessAlarmChangeLog = processAlarmChangeLogRepository
            .findById(processAlarmChangeLog.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedProcessAlarmChangeLog are not directly saved in db
        em.detach(updatedProcessAlarmChangeLog);
        updatedProcessAlarmChangeLog
            .changedAttribute(UPDATED_CHANGED_ATTRIBUTE)
            .beforeValue(UPDATED_BEFORE_VALUE)
            .newValue(UPDATED_NEW_VALUE)
            .changeReason(UPDATED_CHANGE_REASON)
            .changeDate(UPDATED_CHANGE_DATE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        ProcessAlarmChangeLogDTO processAlarmChangeLogDTO = processAlarmChangeLogMapper.toDto(updatedProcessAlarmChangeLog);

        restProcessAlarmChangeLogMockMvc
            .perform(
                put(ENTITY_API_URL_ID, processAlarmChangeLogDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(processAlarmChangeLogDTO))
            )
            .andExpect(status().isOk());

        // Validate the ProcessAlarmChangeLog in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedProcessAlarmChangeLogToMatchAllProperties(updatedProcessAlarmChangeLog);
    }

    @Test
    @Transactional
    void putNonExistingProcessAlarmChangeLog() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        processAlarmChangeLog.setId(longCount.incrementAndGet());

        // Create the ProcessAlarmChangeLog
        ProcessAlarmChangeLogDTO processAlarmChangeLogDTO = processAlarmChangeLogMapper.toDto(processAlarmChangeLog);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProcessAlarmChangeLogMockMvc
            .perform(
                put(ENTITY_API_URL_ID, processAlarmChangeLogDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(processAlarmChangeLogDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProcessAlarmChangeLog in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchProcessAlarmChangeLog() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        processAlarmChangeLog.setId(longCount.incrementAndGet());

        // Create the ProcessAlarmChangeLog
        ProcessAlarmChangeLogDTO processAlarmChangeLogDTO = processAlarmChangeLogMapper.toDto(processAlarmChangeLog);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProcessAlarmChangeLogMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(processAlarmChangeLogDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProcessAlarmChangeLog in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamProcessAlarmChangeLog() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        processAlarmChangeLog.setId(longCount.incrementAndGet());

        // Create the ProcessAlarmChangeLog
        ProcessAlarmChangeLogDTO processAlarmChangeLogDTO = processAlarmChangeLogMapper.toDto(processAlarmChangeLog);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProcessAlarmChangeLogMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(processAlarmChangeLogDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProcessAlarmChangeLog in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateProcessAlarmChangeLogWithPatch() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the processAlarmChangeLog using partial update
        ProcessAlarmChangeLog partialUpdatedProcessAlarmChangeLog = new ProcessAlarmChangeLog();
        partialUpdatedProcessAlarmChangeLog.setId(processAlarmChangeLog.getId());

        partialUpdatedProcessAlarmChangeLog.changedAttribute(UPDATED_CHANGED_ATTRIBUTE).createdBy(UPDATED_CREATED_BY);

        restProcessAlarmChangeLogMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProcessAlarmChangeLog.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProcessAlarmChangeLog))
            )
            .andExpect(status().isOk());

        // Validate the ProcessAlarmChangeLog in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProcessAlarmChangeLogUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedProcessAlarmChangeLog, processAlarmChangeLog),
            getPersistedProcessAlarmChangeLog(processAlarmChangeLog)
        );
    }

    @Test
    @Transactional
    void fullUpdateProcessAlarmChangeLogWithPatch() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the processAlarmChangeLog using partial update
        ProcessAlarmChangeLog partialUpdatedProcessAlarmChangeLog = new ProcessAlarmChangeLog();
        partialUpdatedProcessAlarmChangeLog.setId(processAlarmChangeLog.getId());

        partialUpdatedProcessAlarmChangeLog
            .changedAttribute(UPDATED_CHANGED_ATTRIBUTE)
            .beforeValue(UPDATED_BEFORE_VALUE)
            .newValue(UPDATED_NEW_VALUE)
            .changeReason(UPDATED_CHANGE_REASON)
            .changeDate(UPDATED_CHANGE_DATE)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restProcessAlarmChangeLogMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProcessAlarmChangeLog.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProcessAlarmChangeLog))
            )
            .andExpect(status().isOk());

        // Validate the ProcessAlarmChangeLog in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProcessAlarmChangeLogUpdatableFieldsEquals(
            partialUpdatedProcessAlarmChangeLog,
            getPersistedProcessAlarmChangeLog(partialUpdatedProcessAlarmChangeLog)
        );
    }

    @Test
    @Transactional
    void patchNonExistingProcessAlarmChangeLog() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        processAlarmChangeLog.setId(longCount.incrementAndGet());

        // Create the ProcessAlarmChangeLog
        ProcessAlarmChangeLogDTO processAlarmChangeLogDTO = processAlarmChangeLogMapper.toDto(processAlarmChangeLog);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProcessAlarmChangeLogMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, processAlarmChangeLogDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(processAlarmChangeLogDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProcessAlarmChangeLog in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchProcessAlarmChangeLog() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        processAlarmChangeLog.setId(longCount.incrementAndGet());

        // Create the ProcessAlarmChangeLog
        ProcessAlarmChangeLogDTO processAlarmChangeLogDTO = processAlarmChangeLogMapper.toDto(processAlarmChangeLog);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProcessAlarmChangeLogMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(processAlarmChangeLogDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProcessAlarmChangeLog in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamProcessAlarmChangeLog() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        processAlarmChangeLog.setId(longCount.incrementAndGet());

        // Create the ProcessAlarmChangeLog
        ProcessAlarmChangeLogDTO processAlarmChangeLogDTO = processAlarmChangeLogMapper.toDto(processAlarmChangeLog);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProcessAlarmChangeLogMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(processAlarmChangeLogDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProcessAlarmChangeLog in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteProcessAlarmChangeLog() throws Exception {
        // Initialize the database
        insertedProcessAlarmChangeLog = processAlarmChangeLogRepository.saveAndFlush(processAlarmChangeLog);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the processAlarmChangeLog
        restProcessAlarmChangeLogMockMvc
            .perform(delete(ENTITY_API_URL_ID, processAlarmChangeLog.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return processAlarmChangeLogRepository.count();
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

    protected ProcessAlarmChangeLog getPersistedProcessAlarmChangeLog(ProcessAlarmChangeLog processAlarmChangeLog) {
        return processAlarmChangeLogRepository.findById(processAlarmChangeLog.getId()).orElseThrow();
    }

    protected void assertPersistedProcessAlarmChangeLogToMatchAllProperties(ProcessAlarmChangeLog expectedProcessAlarmChangeLog) {
        assertProcessAlarmChangeLogAllPropertiesEquals(
            expectedProcessAlarmChangeLog,
            getPersistedProcessAlarmChangeLog(expectedProcessAlarmChangeLog)
        );
    }

    protected void assertPersistedProcessAlarmChangeLogToMatchUpdatableProperties(ProcessAlarmChangeLog expectedProcessAlarmChangeLog) {
        assertProcessAlarmChangeLogAllUpdatablePropertiesEquals(
            expectedProcessAlarmChangeLog,
            getPersistedProcessAlarmChangeLog(expectedProcessAlarmChangeLog)
        );
    }
}
