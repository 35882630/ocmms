package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ProcessAlarmDefinitionAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.Equipment;
import com.ocmms.cmms.domain.OtDevice;
import com.ocmms.cmms.domain.ProcessAlarmDefinition;
import com.ocmms.cmms.repository.ProcessAlarmDefinitionRepository;
import com.ocmms.cmms.service.ProcessAlarmDefinitionService;
import com.ocmms.cmms.service.dto.ProcessAlarmDefinitionDTO;
import com.ocmms.cmms.service.mapper.ProcessAlarmDefinitionMapper;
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
 * Integration tests for the {@link ProcessAlarmDefinitionResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ProcessAlarmDefinitionResourceIT {

    private static final BigDecimal DEFAULT_SET_VALUE = new BigDecimal(1);
    private static final BigDecimal UPDATED_SET_VALUE = new BigDecimal(2);
    private static final BigDecimal SMALLER_SET_VALUE = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_LOW_LOW = new BigDecimal(1);
    private static final BigDecimal UPDATED_LOW_LOW = new BigDecimal(2);
    private static final BigDecimal SMALLER_LOW_LOW = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_LOW = new BigDecimal(1);
    private static final BigDecimal UPDATED_LOW = new BigDecimal(2);
    private static final BigDecimal SMALLER_LOW = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_HIGH = new BigDecimal(1);
    private static final BigDecimal UPDATED_HIGH = new BigDecimal(2);
    private static final BigDecimal SMALLER_HIGH = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_HIGH_HIGH = new BigDecimal(1);
    private static final BigDecimal UPDATED_HIGH_HIGH = new BigDecimal(2);
    private static final BigDecimal SMALLER_HIGH_HIGH = new BigDecimal(1 - 1);

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_ALARM_DEADBAND = new BigDecimal(1);
    private static final BigDecimal UPDATED_ALARM_DEADBAND = new BigDecimal(2);
    private static final BigDecimal SMALLER_ALARM_DEADBAND = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_ON_DELAY = new BigDecimal(1);
    private static final BigDecimal UPDATED_ON_DELAY = new BigDecimal(2);
    private static final BigDecimal SMALLER_ON_DELAY = new BigDecimal(1 - 1);

    private static final BigDecimal DEFAULT_OFF_DELAY = new BigDecimal(1);
    private static final BigDecimal UPDATED_OFF_DELAY = new BigDecimal(2);
    private static final BigDecimal SMALLER_OFF_DELAY = new BigDecimal(1 - 1);

    private static final String DEFAULT_ALARM_GROUP = "AAAAAAAAAA";
    private static final String UPDATED_ALARM_GROUP = "BBBBBBBBBB";

    private static final String DEFAULT_ALARM_MESSAGE = "AAAAAAAAAA";
    private static final String UPDATED_ALARM_MESSAGE = "BBBBBBBBBB";

    private static final String DEFAULT_INTERLOCK_ACTION = "AAAAAAAAAA";
    private static final String UPDATED_INTERLOCK_ACTION = "BBBBBBBBBB";

    private static final String DEFAULT_RECOMMEND_ACTION = "AAAAAAAAAA";
    private static final String UPDATED_RECOMMEND_ACTION = "BBBBBBBBBB";

    private static final String DEFAULT_MEMO = "AAAAAAAAAA";
    private static final String UPDATED_MEMO = "BBBBBBBBBB";

    private static final String DEFAULT_ALARM_ACTION = "AAAAAAAAAA";
    private static final String UPDATED_ALARM_ACTION = "BBBBBBBBBB";

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/process-alarm-definitions";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ProcessAlarmDefinitionRepository processAlarmDefinitionRepository;

    @Mock
    private ProcessAlarmDefinitionRepository processAlarmDefinitionRepositoryMock;

    @Autowired
    private ProcessAlarmDefinitionMapper processAlarmDefinitionMapper;

    @Mock
    private ProcessAlarmDefinitionService processAlarmDefinitionServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restProcessAlarmDefinitionMockMvc;

    private ProcessAlarmDefinition processAlarmDefinition;

    private ProcessAlarmDefinition insertedProcessAlarmDefinition;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProcessAlarmDefinition createEntity() {
        return new ProcessAlarmDefinition()
            .setValue(DEFAULT_SET_VALUE)
            .lowLow(DEFAULT_LOW_LOW)
            .low(DEFAULT_LOW)
            .high(DEFAULT_HIGH)
            .highHigh(DEFAULT_HIGH_HIGH)
            .description(DEFAULT_DESCRIPTION)
            .alarmDeadband(DEFAULT_ALARM_DEADBAND)
            .onDelay(DEFAULT_ON_DELAY)
            .offDelay(DEFAULT_OFF_DELAY)
            .alarmGroup(DEFAULT_ALARM_GROUP)
            .alarmMessage(DEFAULT_ALARM_MESSAGE)
            .interlockAction(DEFAULT_INTERLOCK_ACTION)
            .recommendAction(DEFAULT_RECOMMEND_ACTION)
            .memo(DEFAULT_MEMO)
            .alarmAction(DEFAULT_ALARM_ACTION)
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
    public static ProcessAlarmDefinition createUpdatedEntity() {
        return new ProcessAlarmDefinition()
            .setValue(UPDATED_SET_VALUE)
            .lowLow(UPDATED_LOW_LOW)
            .low(UPDATED_LOW)
            .high(UPDATED_HIGH)
            .highHigh(UPDATED_HIGH_HIGH)
            .description(UPDATED_DESCRIPTION)
            .alarmDeadband(UPDATED_ALARM_DEADBAND)
            .onDelay(UPDATED_ON_DELAY)
            .offDelay(UPDATED_OFF_DELAY)
            .alarmGroup(UPDATED_ALARM_GROUP)
            .alarmMessage(UPDATED_ALARM_MESSAGE)
            .interlockAction(UPDATED_INTERLOCK_ACTION)
            .recommendAction(UPDATED_RECOMMEND_ACTION)
            .memo(UPDATED_MEMO)
            .alarmAction(UPDATED_ALARM_ACTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        processAlarmDefinition = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedProcessAlarmDefinition != null) {
            processAlarmDefinitionRepository.delete(insertedProcessAlarmDefinition);
            insertedProcessAlarmDefinition = null;
        }
    }

    @Test
    @Transactional
    void createProcessAlarmDefinition() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ProcessAlarmDefinition
        ProcessAlarmDefinitionDTO processAlarmDefinitionDTO = processAlarmDefinitionMapper.toDto(processAlarmDefinition);
        var returnedProcessAlarmDefinitionDTO = om.readValue(
            restProcessAlarmDefinitionMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(processAlarmDefinitionDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ProcessAlarmDefinitionDTO.class
        );

        // Validate the ProcessAlarmDefinition in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedProcessAlarmDefinition = processAlarmDefinitionMapper.toEntity(returnedProcessAlarmDefinitionDTO);
        assertProcessAlarmDefinitionUpdatableFieldsEquals(
            returnedProcessAlarmDefinition,
            getPersistedProcessAlarmDefinition(returnedProcessAlarmDefinition)
        );

        insertedProcessAlarmDefinition = returnedProcessAlarmDefinition;
    }

    @Test
    @Transactional
    void createProcessAlarmDefinitionWithExistingId() throws Exception {
        // Create the ProcessAlarmDefinition with an existing ID
        processAlarmDefinition.setId(1L);
        ProcessAlarmDefinitionDTO processAlarmDefinitionDTO = processAlarmDefinitionMapper.toDto(processAlarmDefinition);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restProcessAlarmDefinitionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(processAlarmDefinitionDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ProcessAlarmDefinition in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitions() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList
        restProcessAlarmDefinitionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(processAlarmDefinition.getId().intValue())))
            .andExpect(jsonPath("$.[*].setValue").value(hasItem(sameNumber(DEFAULT_SET_VALUE))))
            .andExpect(jsonPath("$.[*].lowLow").value(hasItem(sameNumber(DEFAULT_LOW_LOW))))
            .andExpect(jsonPath("$.[*].low").value(hasItem(sameNumber(DEFAULT_LOW))))
            .andExpect(jsonPath("$.[*].high").value(hasItem(sameNumber(DEFAULT_HIGH))))
            .andExpect(jsonPath("$.[*].highHigh").value(hasItem(sameNumber(DEFAULT_HIGH_HIGH))))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].alarmDeadband").value(hasItem(sameNumber(DEFAULT_ALARM_DEADBAND))))
            .andExpect(jsonPath("$.[*].onDelay").value(hasItem(sameNumber(DEFAULT_ON_DELAY))))
            .andExpect(jsonPath("$.[*].offDelay").value(hasItem(sameNumber(DEFAULT_OFF_DELAY))))
            .andExpect(jsonPath("$.[*].alarmGroup").value(hasItem(DEFAULT_ALARM_GROUP)))
            .andExpect(jsonPath("$.[*].alarmMessage").value(hasItem(DEFAULT_ALARM_MESSAGE)))
            .andExpect(jsonPath("$.[*].interlockAction").value(hasItem(DEFAULT_INTERLOCK_ACTION)))
            .andExpect(jsonPath("$.[*].recommendAction").value(hasItem(DEFAULT_RECOMMEND_ACTION)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].alarmAction").value(hasItem(DEFAULT_ALARM_ACTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProcessAlarmDefinitionsWithEagerRelationshipsIsEnabled() throws Exception {
        when(processAlarmDefinitionServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProcessAlarmDefinitionMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(processAlarmDefinitionServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllProcessAlarmDefinitionsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(processAlarmDefinitionServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restProcessAlarmDefinitionMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(processAlarmDefinitionRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getProcessAlarmDefinition() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get the processAlarmDefinition
        restProcessAlarmDefinitionMockMvc
            .perform(get(ENTITY_API_URL_ID, processAlarmDefinition.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(processAlarmDefinition.getId().intValue()))
            .andExpect(jsonPath("$.setValue").value(sameNumber(DEFAULT_SET_VALUE)))
            .andExpect(jsonPath("$.lowLow").value(sameNumber(DEFAULT_LOW_LOW)))
            .andExpect(jsonPath("$.low").value(sameNumber(DEFAULT_LOW)))
            .andExpect(jsonPath("$.high").value(sameNumber(DEFAULT_HIGH)))
            .andExpect(jsonPath("$.highHigh").value(sameNumber(DEFAULT_HIGH_HIGH)))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.alarmDeadband").value(sameNumber(DEFAULT_ALARM_DEADBAND)))
            .andExpect(jsonPath("$.onDelay").value(sameNumber(DEFAULT_ON_DELAY)))
            .andExpect(jsonPath("$.offDelay").value(sameNumber(DEFAULT_OFF_DELAY)))
            .andExpect(jsonPath("$.alarmGroup").value(DEFAULT_ALARM_GROUP))
            .andExpect(jsonPath("$.alarmMessage").value(DEFAULT_ALARM_MESSAGE))
            .andExpect(jsonPath("$.interlockAction").value(DEFAULT_INTERLOCK_ACTION))
            .andExpect(jsonPath("$.recommendAction").value(DEFAULT_RECOMMEND_ACTION))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.alarmAction").value(DEFAULT_ALARM_ACTION))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getProcessAlarmDefinitionsByIdFiltering() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        Long id = processAlarmDefinition.getId();

        defaultProcessAlarmDefinitionFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultProcessAlarmDefinitionFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultProcessAlarmDefinitionFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsBySetValueIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where setValue equals to
        defaultProcessAlarmDefinitionFiltering("setValue.equals=" + DEFAULT_SET_VALUE, "setValue.equals=" + UPDATED_SET_VALUE);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsBySetValueIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where setValue in
        defaultProcessAlarmDefinitionFiltering(
            "setValue.in=" + DEFAULT_SET_VALUE + "," + UPDATED_SET_VALUE,
            "setValue.in=" + UPDATED_SET_VALUE
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsBySetValueIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where setValue is not null
        defaultProcessAlarmDefinitionFiltering("setValue.specified=true", "setValue.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsBySetValueIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where setValue is greater than or equal to
        defaultProcessAlarmDefinitionFiltering(
            "setValue.greaterThanOrEqual=" + DEFAULT_SET_VALUE,
            "setValue.greaterThanOrEqual=" + UPDATED_SET_VALUE
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsBySetValueIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where setValue is less than or equal to
        defaultProcessAlarmDefinitionFiltering(
            "setValue.lessThanOrEqual=" + DEFAULT_SET_VALUE,
            "setValue.lessThanOrEqual=" + SMALLER_SET_VALUE
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsBySetValueIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where setValue is less than
        defaultProcessAlarmDefinitionFiltering("setValue.lessThan=" + UPDATED_SET_VALUE, "setValue.lessThan=" + DEFAULT_SET_VALUE);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsBySetValueIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where setValue is greater than
        defaultProcessAlarmDefinitionFiltering("setValue.greaterThan=" + SMALLER_SET_VALUE, "setValue.greaterThan=" + DEFAULT_SET_VALUE);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByLowLowIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where lowLow equals to
        defaultProcessAlarmDefinitionFiltering("lowLow.equals=" + DEFAULT_LOW_LOW, "lowLow.equals=" + UPDATED_LOW_LOW);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByLowLowIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where lowLow in
        defaultProcessAlarmDefinitionFiltering("lowLow.in=" + DEFAULT_LOW_LOW + "," + UPDATED_LOW_LOW, "lowLow.in=" + UPDATED_LOW_LOW);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByLowLowIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where lowLow is not null
        defaultProcessAlarmDefinitionFiltering("lowLow.specified=true", "lowLow.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByLowLowIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where lowLow is greater than or equal to
        defaultProcessAlarmDefinitionFiltering(
            "lowLow.greaterThanOrEqual=" + DEFAULT_LOW_LOW,
            "lowLow.greaterThanOrEqual=" + UPDATED_LOW_LOW
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByLowLowIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where lowLow is less than or equal to
        defaultProcessAlarmDefinitionFiltering("lowLow.lessThanOrEqual=" + DEFAULT_LOW_LOW, "lowLow.lessThanOrEqual=" + SMALLER_LOW_LOW);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByLowLowIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where lowLow is less than
        defaultProcessAlarmDefinitionFiltering("lowLow.lessThan=" + UPDATED_LOW_LOW, "lowLow.lessThan=" + DEFAULT_LOW_LOW);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByLowLowIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where lowLow is greater than
        defaultProcessAlarmDefinitionFiltering("lowLow.greaterThan=" + SMALLER_LOW_LOW, "lowLow.greaterThan=" + DEFAULT_LOW_LOW);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByLowIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where low equals to
        defaultProcessAlarmDefinitionFiltering("low.equals=" + DEFAULT_LOW, "low.equals=" + UPDATED_LOW);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByLowIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where low in
        defaultProcessAlarmDefinitionFiltering("low.in=" + DEFAULT_LOW + "," + UPDATED_LOW, "low.in=" + UPDATED_LOW);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByLowIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where low is not null
        defaultProcessAlarmDefinitionFiltering("low.specified=true", "low.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByLowIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where low is greater than or equal to
        defaultProcessAlarmDefinitionFiltering("low.greaterThanOrEqual=" + DEFAULT_LOW, "low.greaterThanOrEqual=" + UPDATED_LOW);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByLowIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where low is less than or equal to
        defaultProcessAlarmDefinitionFiltering("low.lessThanOrEqual=" + DEFAULT_LOW, "low.lessThanOrEqual=" + SMALLER_LOW);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByLowIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where low is less than
        defaultProcessAlarmDefinitionFiltering("low.lessThan=" + UPDATED_LOW, "low.lessThan=" + DEFAULT_LOW);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByLowIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where low is greater than
        defaultProcessAlarmDefinitionFiltering("low.greaterThan=" + SMALLER_LOW, "low.greaterThan=" + DEFAULT_LOW);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByHighIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where high equals to
        defaultProcessAlarmDefinitionFiltering("high.equals=" + DEFAULT_HIGH, "high.equals=" + UPDATED_HIGH);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByHighIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where high in
        defaultProcessAlarmDefinitionFiltering("high.in=" + DEFAULT_HIGH + "," + UPDATED_HIGH, "high.in=" + UPDATED_HIGH);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByHighIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where high is not null
        defaultProcessAlarmDefinitionFiltering("high.specified=true", "high.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByHighIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where high is greater than or equal to
        defaultProcessAlarmDefinitionFiltering("high.greaterThanOrEqual=" + DEFAULT_HIGH, "high.greaterThanOrEqual=" + UPDATED_HIGH);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByHighIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where high is less than or equal to
        defaultProcessAlarmDefinitionFiltering("high.lessThanOrEqual=" + DEFAULT_HIGH, "high.lessThanOrEqual=" + SMALLER_HIGH);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByHighIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where high is less than
        defaultProcessAlarmDefinitionFiltering("high.lessThan=" + UPDATED_HIGH, "high.lessThan=" + DEFAULT_HIGH);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByHighIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where high is greater than
        defaultProcessAlarmDefinitionFiltering("high.greaterThan=" + SMALLER_HIGH, "high.greaterThan=" + DEFAULT_HIGH);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByHighHighIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where highHigh equals to
        defaultProcessAlarmDefinitionFiltering("highHigh.equals=" + DEFAULT_HIGH_HIGH, "highHigh.equals=" + UPDATED_HIGH_HIGH);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByHighHighIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where highHigh in
        defaultProcessAlarmDefinitionFiltering(
            "highHigh.in=" + DEFAULT_HIGH_HIGH + "," + UPDATED_HIGH_HIGH,
            "highHigh.in=" + UPDATED_HIGH_HIGH
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByHighHighIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where highHigh is not null
        defaultProcessAlarmDefinitionFiltering("highHigh.specified=true", "highHigh.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByHighHighIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where highHigh is greater than or equal to
        defaultProcessAlarmDefinitionFiltering(
            "highHigh.greaterThanOrEqual=" + DEFAULT_HIGH_HIGH,
            "highHigh.greaterThanOrEqual=" + UPDATED_HIGH_HIGH
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByHighHighIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where highHigh is less than or equal to
        defaultProcessAlarmDefinitionFiltering(
            "highHigh.lessThanOrEqual=" + DEFAULT_HIGH_HIGH,
            "highHigh.lessThanOrEqual=" + SMALLER_HIGH_HIGH
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByHighHighIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where highHigh is less than
        defaultProcessAlarmDefinitionFiltering("highHigh.lessThan=" + UPDATED_HIGH_HIGH, "highHigh.lessThan=" + DEFAULT_HIGH_HIGH);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByHighHighIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where highHigh is greater than
        defaultProcessAlarmDefinitionFiltering("highHigh.greaterThan=" + SMALLER_HIGH_HIGH, "highHigh.greaterThan=" + DEFAULT_HIGH_HIGH);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where description equals to
        defaultProcessAlarmDefinitionFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where description in
        defaultProcessAlarmDefinitionFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where description is not null
        defaultProcessAlarmDefinitionFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where description contains
        defaultProcessAlarmDefinitionFiltering(
            "description.contains=" + DEFAULT_DESCRIPTION,
            "description.contains=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where description does not contain
        defaultProcessAlarmDefinitionFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByAlarmDeadbandIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where alarmDeadband equals to
        defaultProcessAlarmDefinitionFiltering(
            "alarmDeadband.equals=" + DEFAULT_ALARM_DEADBAND,
            "alarmDeadband.equals=" + UPDATED_ALARM_DEADBAND
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByAlarmDeadbandIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where alarmDeadband in
        defaultProcessAlarmDefinitionFiltering(
            "alarmDeadband.in=" + DEFAULT_ALARM_DEADBAND + "," + UPDATED_ALARM_DEADBAND,
            "alarmDeadband.in=" + UPDATED_ALARM_DEADBAND
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByAlarmDeadbandIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where alarmDeadband is not null
        defaultProcessAlarmDefinitionFiltering("alarmDeadband.specified=true", "alarmDeadband.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByAlarmDeadbandIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where alarmDeadband is greater than or equal to
        defaultProcessAlarmDefinitionFiltering(
            "alarmDeadband.greaterThanOrEqual=" + DEFAULT_ALARM_DEADBAND,
            "alarmDeadband.greaterThanOrEqual=" + UPDATED_ALARM_DEADBAND
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByAlarmDeadbandIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where alarmDeadband is less than or equal to
        defaultProcessAlarmDefinitionFiltering(
            "alarmDeadband.lessThanOrEqual=" + DEFAULT_ALARM_DEADBAND,
            "alarmDeadband.lessThanOrEqual=" + SMALLER_ALARM_DEADBAND
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByAlarmDeadbandIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where alarmDeadband is less than
        defaultProcessAlarmDefinitionFiltering(
            "alarmDeadband.lessThan=" + UPDATED_ALARM_DEADBAND,
            "alarmDeadband.lessThan=" + DEFAULT_ALARM_DEADBAND
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByAlarmDeadbandIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where alarmDeadband is greater than
        defaultProcessAlarmDefinitionFiltering(
            "alarmDeadband.greaterThan=" + SMALLER_ALARM_DEADBAND,
            "alarmDeadband.greaterThan=" + DEFAULT_ALARM_DEADBAND
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByOnDelayIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where onDelay equals to
        defaultProcessAlarmDefinitionFiltering("onDelay.equals=" + DEFAULT_ON_DELAY, "onDelay.equals=" + UPDATED_ON_DELAY);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByOnDelayIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where onDelay in
        defaultProcessAlarmDefinitionFiltering("onDelay.in=" + DEFAULT_ON_DELAY + "," + UPDATED_ON_DELAY, "onDelay.in=" + UPDATED_ON_DELAY);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByOnDelayIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where onDelay is not null
        defaultProcessAlarmDefinitionFiltering("onDelay.specified=true", "onDelay.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByOnDelayIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where onDelay is greater than or equal to
        defaultProcessAlarmDefinitionFiltering(
            "onDelay.greaterThanOrEqual=" + DEFAULT_ON_DELAY,
            "onDelay.greaterThanOrEqual=" + UPDATED_ON_DELAY
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByOnDelayIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where onDelay is less than or equal to
        defaultProcessAlarmDefinitionFiltering(
            "onDelay.lessThanOrEqual=" + DEFAULT_ON_DELAY,
            "onDelay.lessThanOrEqual=" + SMALLER_ON_DELAY
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByOnDelayIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where onDelay is less than
        defaultProcessAlarmDefinitionFiltering("onDelay.lessThan=" + UPDATED_ON_DELAY, "onDelay.lessThan=" + DEFAULT_ON_DELAY);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByOnDelayIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where onDelay is greater than
        defaultProcessAlarmDefinitionFiltering("onDelay.greaterThan=" + SMALLER_ON_DELAY, "onDelay.greaterThan=" + DEFAULT_ON_DELAY);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByOffDelayIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where offDelay equals to
        defaultProcessAlarmDefinitionFiltering("offDelay.equals=" + DEFAULT_OFF_DELAY, "offDelay.equals=" + UPDATED_OFF_DELAY);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByOffDelayIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where offDelay in
        defaultProcessAlarmDefinitionFiltering(
            "offDelay.in=" + DEFAULT_OFF_DELAY + "," + UPDATED_OFF_DELAY,
            "offDelay.in=" + UPDATED_OFF_DELAY
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByOffDelayIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where offDelay is not null
        defaultProcessAlarmDefinitionFiltering("offDelay.specified=true", "offDelay.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByOffDelayIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where offDelay is greater than or equal to
        defaultProcessAlarmDefinitionFiltering(
            "offDelay.greaterThanOrEqual=" + DEFAULT_OFF_DELAY,
            "offDelay.greaterThanOrEqual=" + UPDATED_OFF_DELAY
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByOffDelayIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where offDelay is less than or equal to
        defaultProcessAlarmDefinitionFiltering(
            "offDelay.lessThanOrEqual=" + DEFAULT_OFF_DELAY,
            "offDelay.lessThanOrEqual=" + SMALLER_OFF_DELAY
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByOffDelayIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where offDelay is less than
        defaultProcessAlarmDefinitionFiltering("offDelay.lessThan=" + UPDATED_OFF_DELAY, "offDelay.lessThan=" + DEFAULT_OFF_DELAY);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByOffDelayIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where offDelay is greater than
        defaultProcessAlarmDefinitionFiltering("offDelay.greaterThan=" + SMALLER_OFF_DELAY, "offDelay.greaterThan=" + DEFAULT_OFF_DELAY);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByAlarmGroupIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where alarmGroup equals to
        defaultProcessAlarmDefinitionFiltering("alarmGroup.equals=" + DEFAULT_ALARM_GROUP, "alarmGroup.equals=" + UPDATED_ALARM_GROUP);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByAlarmGroupIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where alarmGroup in
        defaultProcessAlarmDefinitionFiltering(
            "alarmGroup.in=" + DEFAULT_ALARM_GROUP + "," + UPDATED_ALARM_GROUP,
            "alarmGroup.in=" + UPDATED_ALARM_GROUP
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByAlarmGroupIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where alarmGroup is not null
        defaultProcessAlarmDefinitionFiltering("alarmGroup.specified=true", "alarmGroup.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByAlarmGroupContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where alarmGroup contains
        defaultProcessAlarmDefinitionFiltering("alarmGroup.contains=" + DEFAULT_ALARM_GROUP, "alarmGroup.contains=" + UPDATED_ALARM_GROUP);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByAlarmGroupNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where alarmGroup does not contain
        defaultProcessAlarmDefinitionFiltering(
            "alarmGroup.doesNotContain=" + UPDATED_ALARM_GROUP,
            "alarmGroup.doesNotContain=" + DEFAULT_ALARM_GROUP
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByAlarmMessageIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where alarmMessage equals to
        defaultProcessAlarmDefinitionFiltering(
            "alarmMessage.equals=" + DEFAULT_ALARM_MESSAGE,
            "alarmMessage.equals=" + UPDATED_ALARM_MESSAGE
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByAlarmMessageIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where alarmMessage in
        defaultProcessAlarmDefinitionFiltering(
            "alarmMessage.in=" + DEFAULT_ALARM_MESSAGE + "," + UPDATED_ALARM_MESSAGE,
            "alarmMessage.in=" + UPDATED_ALARM_MESSAGE
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByAlarmMessageIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where alarmMessage is not null
        defaultProcessAlarmDefinitionFiltering("alarmMessage.specified=true", "alarmMessage.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByAlarmMessageContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where alarmMessage contains
        defaultProcessAlarmDefinitionFiltering(
            "alarmMessage.contains=" + DEFAULT_ALARM_MESSAGE,
            "alarmMessage.contains=" + UPDATED_ALARM_MESSAGE
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByAlarmMessageNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where alarmMessage does not contain
        defaultProcessAlarmDefinitionFiltering(
            "alarmMessage.doesNotContain=" + UPDATED_ALARM_MESSAGE,
            "alarmMessage.doesNotContain=" + DEFAULT_ALARM_MESSAGE
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByInterlockActionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where interlockAction equals to
        defaultProcessAlarmDefinitionFiltering(
            "interlockAction.equals=" + DEFAULT_INTERLOCK_ACTION,
            "interlockAction.equals=" + UPDATED_INTERLOCK_ACTION
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByInterlockActionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where interlockAction in
        defaultProcessAlarmDefinitionFiltering(
            "interlockAction.in=" + DEFAULT_INTERLOCK_ACTION + "," + UPDATED_INTERLOCK_ACTION,
            "interlockAction.in=" + UPDATED_INTERLOCK_ACTION
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByInterlockActionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where interlockAction is not null
        defaultProcessAlarmDefinitionFiltering("interlockAction.specified=true", "interlockAction.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByInterlockActionContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where interlockAction contains
        defaultProcessAlarmDefinitionFiltering(
            "interlockAction.contains=" + DEFAULT_INTERLOCK_ACTION,
            "interlockAction.contains=" + UPDATED_INTERLOCK_ACTION
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByInterlockActionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where interlockAction does not contain
        defaultProcessAlarmDefinitionFiltering(
            "interlockAction.doesNotContain=" + UPDATED_INTERLOCK_ACTION,
            "interlockAction.doesNotContain=" + DEFAULT_INTERLOCK_ACTION
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByRecommendActionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where recommendAction equals to
        defaultProcessAlarmDefinitionFiltering(
            "recommendAction.equals=" + DEFAULT_RECOMMEND_ACTION,
            "recommendAction.equals=" + UPDATED_RECOMMEND_ACTION
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByRecommendActionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where recommendAction in
        defaultProcessAlarmDefinitionFiltering(
            "recommendAction.in=" + DEFAULT_RECOMMEND_ACTION + "," + UPDATED_RECOMMEND_ACTION,
            "recommendAction.in=" + UPDATED_RECOMMEND_ACTION
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByRecommendActionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where recommendAction is not null
        defaultProcessAlarmDefinitionFiltering("recommendAction.specified=true", "recommendAction.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByRecommendActionContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where recommendAction contains
        defaultProcessAlarmDefinitionFiltering(
            "recommendAction.contains=" + DEFAULT_RECOMMEND_ACTION,
            "recommendAction.contains=" + UPDATED_RECOMMEND_ACTION
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByRecommendActionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where recommendAction does not contain
        defaultProcessAlarmDefinitionFiltering(
            "recommendAction.doesNotContain=" + UPDATED_RECOMMEND_ACTION,
            "recommendAction.doesNotContain=" + DEFAULT_RECOMMEND_ACTION
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByMemoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where memo equals to
        defaultProcessAlarmDefinitionFiltering("memo.equals=" + DEFAULT_MEMO, "memo.equals=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByMemoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where memo in
        defaultProcessAlarmDefinitionFiltering("memo.in=" + DEFAULT_MEMO + "," + UPDATED_MEMO, "memo.in=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByMemoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where memo is not null
        defaultProcessAlarmDefinitionFiltering("memo.specified=true", "memo.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByMemoContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where memo contains
        defaultProcessAlarmDefinitionFiltering("memo.contains=" + DEFAULT_MEMO, "memo.contains=" + UPDATED_MEMO);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByMemoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where memo does not contain
        defaultProcessAlarmDefinitionFiltering("memo.doesNotContain=" + UPDATED_MEMO, "memo.doesNotContain=" + DEFAULT_MEMO);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByAlarmActionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where alarmAction equals to
        defaultProcessAlarmDefinitionFiltering("alarmAction.equals=" + DEFAULT_ALARM_ACTION, "alarmAction.equals=" + UPDATED_ALARM_ACTION);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByAlarmActionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where alarmAction in
        defaultProcessAlarmDefinitionFiltering(
            "alarmAction.in=" + DEFAULT_ALARM_ACTION + "," + UPDATED_ALARM_ACTION,
            "alarmAction.in=" + UPDATED_ALARM_ACTION
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByAlarmActionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where alarmAction is not null
        defaultProcessAlarmDefinitionFiltering("alarmAction.specified=true", "alarmAction.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByAlarmActionContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where alarmAction contains
        defaultProcessAlarmDefinitionFiltering(
            "alarmAction.contains=" + DEFAULT_ALARM_ACTION,
            "alarmAction.contains=" + UPDATED_ALARM_ACTION
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByAlarmActionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where alarmAction does not contain
        defaultProcessAlarmDefinitionFiltering(
            "alarmAction.doesNotContain=" + UPDATED_ALARM_ACTION,
            "alarmAction.doesNotContain=" + DEFAULT_ALARM_ACTION
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where createdBy equals to
        defaultProcessAlarmDefinitionFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where createdBy in
        defaultProcessAlarmDefinitionFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where createdBy is not null
        defaultProcessAlarmDefinitionFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where createdBy contains
        defaultProcessAlarmDefinitionFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where createdBy does not contain
        defaultProcessAlarmDefinitionFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where createdDate equals to
        defaultProcessAlarmDefinitionFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where createdDate in
        defaultProcessAlarmDefinitionFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where createdDate is not null
        defaultProcessAlarmDefinitionFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where lastModifiedBy equals to
        defaultProcessAlarmDefinitionFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where lastModifiedBy in
        defaultProcessAlarmDefinitionFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where lastModifiedBy is not null
        defaultProcessAlarmDefinitionFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where lastModifiedBy contains
        defaultProcessAlarmDefinitionFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where lastModifiedBy does not contain
        defaultProcessAlarmDefinitionFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where lastModifiedDate equals to
        defaultProcessAlarmDefinitionFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where lastModifiedDate in
        defaultProcessAlarmDefinitionFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        // Get all the processAlarmDefinitionList where lastModifiedDate is not null
        defaultProcessAlarmDefinitionFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByOtDeviceIsEqualToSomething() throws Exception {
        OtDevice otDevice;
        if (TestUtil.findAll(em, OtDevice.class).isEmpty()) {
            processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);
            otDevice = OtDeviceResourceIT.createEntity();
        } else {
            otDevice = TestUtil.findAll(em, OtDevice.class).getFirst();
        }
        em.persist(otDevice);
        em.flush();
        processAlarmDefinition.setOtDevice(otDevice);
        processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);
        Long otDeviceId = otDevice.getId();
        // Get all the processAlarmDefinitionList where otDevice equals to otDeviceId
        defaultProcessAlarmDefinitionShouldBeFound("otDeviceId.equals=" + otDeviceId);

        // Get all the processAlarmDefinitionList where otDevice equals to (otDeviceId + 1)
        defaultProcessAlarmDefinitionShouldNotBeFound("otDeviceId.equals=" + (otDeviceId + 1));
    }

    @Test
    @Transactional
    void getAllProcessAlarmDefinitionsByEquipmentIsEqualToSomething() throws Exception {
        Equipment equipment;
        if (TestUtil.findAll(em, Equipment.class).isEmpty()) {
            processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);
            equipment = EquipmentResourceIT.createEntity();
        } else {
            equipment = TestUtil.findAll(em, Equipment.class).getFirst();
        }
        em.persist(equipment);
        em.flush();
        processAlarmDefinition.setEquipment(equipment);
        processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);
        Long equipmentId = equipment.getId();
        // Get all the processAlarmDefinitionList where equipment equals to equipmentId
        defaultProcessAlarmDefinitionShouldBeFound("equipmentId.equals=" + equipmentId);

        // Get all the processAlarmDefinitionList where equipment equals to (equipmentId + 1)
        defaultProcessAlarmDefinitionShouldNotBeFound("equipmentId.equals=" + (equipmentId + 1));
    }

    private void defaultProcessAlarmDefinitionFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultProcessAlarmDefinitionShouldBeFound(shouldBeFound);
        defaultProcessAlarmDefinitionShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultProcessAlarmDefinitionShouldBeFound(String filter) throws Exception {
        restProcessAlarmDefinitionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(processAlarmDefinition.getId().intValue())))
            .andExpect(jsonPath("$.[*].setValue").value(hasItem(sameNumber(DEFAULT_SET_VALUE))))
            .andExpect(jsonPath("$.[*].lowLow").value(hasItem(sameNumber(DEFAULT_LOW_LOW))))
            .andExpect(jsonPath("$.[*].low").value(hasItem(sameNumber(DEFAULT_LOW))))
            .andExpect(jsonPath("$.[*].high").value(hasItem(sameNumber(DEFAULT_HIGH))))
            .andExpect(jsonPath("$.[*].highHigh").value(hasItem(sameNumber(DEFAULT_HIGH_HIGH))))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].alarmDeadband").value(hasItem(sameNumber(DEFAULT_ALARM_DEADBAND))))
            .andExpect(jsonPath("$.[*].onDelay").value(hasItem(sameNumber(DEFAULT_ON_DELAY))))
            .andExpect(jsonPath("$.[*].offDelay").value(hasItem(sameNumber(DEFAULT_OFF_DELAY))))
            .andExpect(jsonPath("$.[*].alarmGroup").value(hasItem(DEFAULT_ALARM_GROUP)))
            .andExpect(jsonPath("$.[*].alarmMessage").value(hasItem(DEFAULT_ALARM_MESSAGE)))
            .andExpect(jsonPath("$.[*].interlockAction").value(hasItem(DEFAULT_INTERLOCK_ACTION)))
            .andExpect(jsonPath("$.[*].recommendAction").value(hasItem(DEFAULT_RECOMMEND_ACTION)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].alarmAction").value(hasItem(DEFAULT_ALARM_ACTION)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));

        // Check, that the count call also returns 1
        restProcessAlarmDefinitionMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultProcessAlarmDefinitionShouldNotBeFound(String filter) throws Exception {
        restProcessAlarmDefinitionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restProcessAlarmDefinitionMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingProcessAlarmDefinition() throws Exception {
        // Get the processAlarmDefinition
        restProcessAlarmDefinitionMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingProcessAlarmDefinition() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the processAlarmDefinition
        ProcessAlarmDefinition updatedProcessAlarmDefinition = processAlarmDefinitionRepository
            .findById(processAlarmDefinition.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedProcessAlarmDefinition are not directly saved in db
        em.detach(updatedProcessAlarmDefinition);
        updatedProcessAlarmDefinition
            .setValue(UPDATED_SET_VALUE)
            .lowLow(UPDATED_LOW_LOW)
            .low(UPDATED_LOW)
            .high(UPDATED_HIGH)
            .highHigh(UPDATED_HIGH_HIGH)
            .description(UPDATED_DESCRIPTION)
            .alarmDeadband(UPDATED_ALARM_DEADBAND)
            .onDelay(UPDATED_ON_DELAY)
            .offDelay(UPDATED_OFF_DELAY)
            .alarmGroup(UPDATED_ALARM_GROUP)
            .alarmMessage(UPDATED_ALARM_MESSAGE)
            .interlockAction(UPDATED_INTERLOCK_ACTION)
            .recommendAction(UPDATED_RECOMMEND_ACTION)
            .memo(UPDATED_MEMO)
            .alarmAction(UPDATED_ALARM_ACTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        ProcessAlarmDefinitionDTO processAlarmDefinitionDTO = processAlarmDefinitionMapper.toDto(updatedProcessAlarmDefinition);

        restProcessAlarmDefinitionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, processAlarmDefinitionDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(processAlarmDefinitionDTO))
            )
            .andExpect(status().isOk());

        // Validate the ProcessAlarmDefinition in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedProcessAlarmDefinitionToMatchAllProperties(updatedProcessAlarmDefinition);
    }

    @Test
    @Transactional
    void putNonExistingProcessAlarmDefinition() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        processAlarmDefinition.setId(longCount.incrementAndGet());

        // Create the ProcessAlarmDefinition
        ProcessAlarmDefinitionDTO processAlarmDefinitionDTO = processAlarmDefinitionMapper.toDto(processAlarmDefinition);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProcessAlarmDefinitionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, processAlarmDefinitionDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(processAlarmDefinitionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProcessAlarmDefinition in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchProcessAlarmDefinition() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        processAlarmDefinition.setId(longCount.incrementAndGet());

        // Create the ProcessAlarmDefinition
        ProcessAlarmDefinitionDTO processAlarmDefinitionDTO = processAlarmDefinitionMapper.toDto(processAlarmDefinition);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProcessAlarmDefinitionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(processAlarmDefinitionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProcessAlarmDefinition in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamProcessAlarmDefinition() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        processAlarmDefinition.setId(longCount.incrementAndGet());

        // Create the ProcessAlarmDefinition
        ProcessAlarmDefinitionDTO processAlarmDefinitionDTO = processAlarmDefinitionMapper.toDto(processAlarmDefinition);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProcessAlarmDefinitionMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(processAlarmDefinitionDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProcessAlarmDefinition in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateProcessAlarmDefinitionWithPatch() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the processAlarmDefinition using partial update
        ProcessAlarmDefinition partialUpdatedProcessAlarmDefinition = new ProcessAlarmDefinition();
        partialUpdatedProcessAlarmDefinition.setId(processAlarmDefinition.getId());

        partialUpdatedProcessAlarmDefinition
            .lowLow(UPDATED_LOW_LOW)
            .low(UPDATED_LOW)
            .description(UPDATED_DESCRIPTION)
            .onDelay(UPDATED_ON_DELAY)
            .alarmGroup(UPDATED_ALARM_GROUP)
            .interlockAction(UPDATED_INTERLOCK_ACTION)
            .memo(UPDATED_MEMO)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restProcessAlarmDefinitionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProcessAlarmDefinition.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProcessAlarmDefinition))
            )
            .andExpect(status().isOk());

        // Validate the ProcessAlarmDefinition in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProcessAlarmDefinitionUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedProcessAlarmDefinition, processAlarmDefinition),
            getPersistedProcessAlarmDefinition(processAlarmDefinition)
        );
    }

    @Test
    @Transactional
    void fullUpdateProcessAlarmDefinitionWithPatch() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the processAlarmDefinition using partial update
        ProcessAlarmDefinition partialUpdatedProcessAlarmDefinition = new ProcessAlarmDefinition();
        partialUpdatedProcessAlarmDefinition.setId(processAlarmDefinition.getId());

        partialUpdatedProcessAlarmDefinition
            .setValue(UPDATED_SET_VALUE)
            .lowLow(UPDATED_LOW_LOW)
            .low(UPDATED_LOW)
            .high(UPDATED_HIGH)
            .highHigh(UPDATED_HIGH_HIGH)
            .description(UPDATED_DESCRIPTION)
            .alarmDeadband(UPDATED_ALARM_DEADBAND)
            .onDelay(UPDATED_ON_DELAY)
            .offDelay(UPDATED_OFF_DELAY)
            .alarmGroup(UPDATED_ALARM_GROUP)
            .alarmMessage(UPDATED_ALARM_MESSAGE)
            .interlockAction(UPDATED_INTERLOCK_ACTION)
            .recommendAction(UPDATED_RECOMMEND_ACTION)
            .memo(UPDATED_MEMO)
            .alarmAction(UPDATED_ALARM_ACTION)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restProcessAlarmDefinitionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProcessAlarmDefinition.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProcessAlarmDefinition))
            )
            .andExpect(status().isOk());

        // Validate the ProcessAlarmDefinition in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProcessAlarmDefinitionUpdatableFieldsEquals(
            partialUpdatedProcessAlarmDefinition,
            getPersistedProcessAlarmDefinition(partialUpdatedProcessAlarmDefinition)
        );
    }

    @Test
    @Transactional
    void patchNonExistingProcessAlarmDefinition() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        processAlarmDefinition.setId(longCount.incrementAndGet());

        // Create the ProcessAlarmDefinition
        ProcessAlarmDefinitionDTO processAlarmDefinitionDTO = processAlarmDefinitionMapper.toDto(processAlarmDefinition);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProcessAlarmDefinitionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, processAlarmDefinitionDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(processAlarmDefinitionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProcessAlarmDefinition in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchProcessAlarmDefinition() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        processAlarmDefinition.setId(longCount.incrementAndGet());

        // Create the ProcessAlarmDefinition
        ProcessAlarmDefinitionDTO processAlarmDefinitionDTO = processAlarmDefinitionMapper.toDto(processAlarmDefinition);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProcessAlarmDefinitionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(processAlarmDefinitionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProcessAlarmDefinition in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamProcessAlarmDefinition() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        processAlarmDefinition.setId(longCount.incrementAndGet());

        // Create the ProcessAlarmDefinition
        ProcessAlarmDefinitionDTO processAlarmDefinitionDTO = processAlarmDefinitionMapper.toDto(processAlarmDefinition);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProcessAlarmDefinitionMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(processAlarmDefinitionDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProcessAlarmDefinition in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteProcessAlarmDefinition() throws Exception {
        // Initialize the database
        insertedProcessAlarmDefinition = processAlarmDefinitionRepository.saveAndFlush(processAlarmDefinition);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the processAlarmDefinition
        restProcessAlarmDefinitionMockMvc
            .perform(delete(ENTITY_API_URL_ID, processAlarmDefinition.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return processAlarmDefinitionRepository.count();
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

    protected ProcessAlarmDefinition getPersistedProcessAlarmDefinition(ProcessAlarmDefinition processAlarmDefinition) {
        return processAlarmDefinitionRepository.findById(processAlarmDefinition.getId()).orElseThrow();
    }

    protected void assertPersistedProcessAlarmDefinitionToMatchAllProperties(ProcessAlarmDefinition expectedProcessAlarmDefinition) {
        assertProcessAlarmDefinitionAllPropertiesEquals(
            expectedProcessAlarmDefinition,
            getPersistedProcessAlarmDefinition(expectedProcessAlarmDefinition)
        );
    }

    protected void assertPersistedProcessAlarmDefinitionToMatchUpdatableProperties(ProcessAlarmDefinition expectedProcessAlarmDefinition) {
        assertProcessAlarmDefinitionAllUpdatablePropertiesEquals(
            expectedProcessAlarmDefinition,
            getPersistedProcessAlarmDefinition(expectedProcessAlarmDefinition)
        );
    }
}
