package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.MaintenanceConditionRuleAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.MaintenanceConditionRule;
import com.ocmms.cmms.domain.MaintenanceStandard;
import com.ocmms.cmms.domain.enumeration.ConditionComparisonOperator;
import com.ocmms.cmms.repository.MaintenanceConditionRuleRepository;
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
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link MaintenanceConditionRuleResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class MaintenanceConditionRuleResourceIT {

    private static final String DEFAULT_RULE_CODE = "AAAAAAAAAA";
    private static final String UPDATED_RULE_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_MONITORED_PARAMETER = "AAAAAAAAAA";
    private static final String UPDATED_MONITORED_PARAMETER = "BBBBBBBBBB";

    private static final ConditionComparisonOperator DEFAULT_COMPARISON_OPERATOR = ConditionComparisonOperator.GREATER_THAN;
    private static final ConditionComparisonOperator UPDATED_COMPARISON_OPERATOR = ConditionComparisonOperator.GREATER_THAN_OR_EQUAL;

    private static final BigDecimal DEFAULT_THRESHOLD_VALUE = new BigDecimal(1);
    private static final BigDecimal UPDATED_THRESHOLD_VALUE = new BigDecimal(2);

    private static final BigDecimal DEFAULT_UPPER_THRESHOLD_VALUE = new BigDecimal(1);
    private static final BigDecimal UPDATED_UPPER_THRESHOLD_VALUE = new BigDecimal(2);

    private static final Integer DEFAULT_PERSISTENCE_MINUTES = 1;
    private static final Integer UPDATED_PERSISTENCE_MINUTES = 2;

    private static final Boolean DEFAULT_ENABLED = false;
    private static final Boolean UPDATED_ENABLED = true;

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

    private static final String ENTITY_API_URL = "/api/maintenance-condition-rules";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MaintenanceConditionRuleRepository maintenanceConditionRuleRepository;

    @Mock
    private MaintenanceConditionRuleRepository maintenanceConditionRuleRepositoryMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMaintenanceConditionRuleMockMvc;

    private MaintenanceConditionRule maintenanceConditionRule;

    private MaintenanceConditionRule insertedMaintenanceConditionRule;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaintenanceConditionRule createEntity(EntityManager em) {
        MaintenanceConditionRule maintenanceConditionRule = new MaintenanceConditionRule()
            .ruleCode(DEFAULT_RULE_CODE)
            .name(DEFAULT_NAME)
            .monitoredParameter(DEFAULT_MONITORED_PARAMETER)
            .comparisonOperator(DEFAULT_COMPARISON_OPERATOR)
            .thresholdValue(DEFAULT_THRESHOLD_VALUE)
            .upperThresholdValue(DEFAULT_UPPER_THRESHOLD_VALUE)
            .persistenceMinutes(DEFAULT_PERSISTENCE_MINUTES)
            .enabled(DEFAULT_ENABLED)
            .memo(DEFAULT_MEMO)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
        // Add required entity
        MaintenanceStandard maintenanceStandard;
        if (TestUtil.findAll(em, MaintenanceStandard.class).isEmpty()) {
            maintenanceStandard = MaintenanceStandardResourceIT.createEntity();
            em.persist(maintenanceStandard);
            em.flush();
        } else {
            maintenanceStandard = TestUtil.findAll(em, MaintenanceStandard.class).getFirst();
        }
        maintenanceConditionRule.setStandard(maintenanceStandard);
        return maintenanceConditionRule;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MaintenanceConditionRule createUpdatedEntity(EntityManager em) {
        MaintenanceConditionRule updatedMaintenanceConditionRule = new MaintenanceConditionRule()
            .ruleCode(UPDATED_RULE_CODE)
            .name(UPDATED_NAME)
            .monitoredParameter(UPDATED_MONITORED_PARAMETER)
            .comparisonOperator(UPDATED_COMPARISON_OPERATOR)
            .thresholdValue(UPDATED_THRESHOLD_VALUE)
            .upperThresholdValue(UPDATED_UPPER_THRESHOLD_VALUE)
            .persistenceMinutes(UPDATED_PERSISTENCE_MINUTES)
            .enabled(UPDATED_ENABLED)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        // Add required entity
        MaintenanceStandard maintenanceStandard;
        if (TestUtil.findAll(em, MaintenanceStandard.class).isEmpty()) {
            maintenanceStandard = MaintenanceStandardResourceIT.createUpdatedEntity();
            em.persist(maintenanceStandard);
            em.flush();
        } else {
            maintenanceStandard = TestUtil.findAll(em, MaintenanceStandard.class).getFirst();
        }
        updatedMaintenanceConditionRule.setStandard(maintenanceStandard);
        return updatedMaintenanceConditionRule;
    }

    @BeforeEach
    void initTest() {
        maintenanceConditionRule = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedMaintenanceConditionRule != null) {
            maintenanceConditionRuleRepository.delete(insertedMaintenanceConditionRule);
            insertedMaintenanceConditionRule = null;
        }
    }

    @Test
    @Transactional
    void createMaintenanceConditionRule() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MaintenanceConditionRule
        var returnedMaintenanceConditionRule = om.readValue(
            restMaintenanceConditionRuleMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceConditionRule))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MaintenanceConditionRule.class
        );

        // Validate the MaintenanceConditionRule in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        assertMaintenanceConditionRuleUpdatableFieldsEquals(
            returnedMaintenanceConditionRule,
            getPersistedMaintenanceConditionRule(returnedMaintenanceConditionRule)
        );

        insertedMaintenanceConditionRule = returnedMaintenanceConditionRule;
    }

    @Test
    @Transactional
    void createMaintenanceConditionRuleWithExistingId() throws Exception {
        // Create the MaintenanceConditionRule with an existing ID
        maintenanceConditionRule.setId(1L);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMaintenanceConditionRuleMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceConditionRule)))
            .andExpect(status().isBadRequest());

        // Validate the MaintenanceConditionRule in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkRuleCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        maintenanceConditionRule.setRuleCode(null);

        // Create the MaintenanceConditionRule, which fails.

        restMaintenanceConditionRuleMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceConditionRule)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        maintenanceConditionRule.setName(null);

        // Create the MaintenanceConditionRule, which fails.

        restMaintenanceConditionRuleMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceConditionRule)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkMonitoredParameterIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        maintenanceConditionRule.setMonitoredParameter(null);

        // Create the MaintenanceConditionRule, which fails.

        restMaintenanceConditionRuleMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceConditionRule)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkComparisonOperatorIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        maintenanceConditionRule.setComparisonOperator(null);

        // Create the MaintenanceConditionRule, which fails.

        restMaintenanceConditionRuleMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceConditionRule)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkThresholdValueIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        maintenanceConditionRule.setThresholdValue(null);

        // Create the MaintenanceConditionRule, which fails.

        restMaintenanceConditionRuleMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceConditionRule)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEnabledIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        maintenanceConditionRule.setEnabled(null);

        // Create the MaintenanceConditionRule, which fails.

        restMaintenanceConditionRuleMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceConditionRule)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllMaintenanceConditionRules() throws Exception {
        // Initialize the database
        insertedMaintenanceConditionRule = maintenanceConditionRuleRepository.saveAndFlush(maintenanceConditionRule);

        // Get all the maintenanceConditionRuleList
        restMaintenanceConditionRuleMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(maintenanceConditionRule.getId().intValue())))
            .andExpect(jsonPath("$.[*].ruleCode").value(hasItem(DEFAULT_RULE_CODE)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].monitoredParameter").value(hasItem(DEFAULT_MONITORED_PARAMETER)))
            .andExpect(jsonPath("$.[*].comparisonOperator").value(hasItem(DEFAULT_COMPARISON_OPERATOR.toString())))
            .andExpect(jsonPath("$.[*].thresholdValue").value(hasItem(sameNumber(DEFAULT_THRESHOLD_VALUE))))
            .andExpect(jsonPath("$.[*].upperThresholdValue").value(hasItem(sameNumber(DEFAULT_UPPER_THRESHOLD_VALUE))))
            .andExpect(jsonPath("$.[*].persistenceMinutes").value(hasItem(DEFAULT_PERSISTENCE_MINUTES)))
            .andExpect(jsonPath("$.[*].enabled").value(hasItem(DEFAULT_ENABLED)))
            .andExpect(jsonPath("$.[*].memo").value(hasItem(DEFAULT_MEMO)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMaintenanceConditionRulesWithEagerRelationshipsIsEnabled() throws Exception {
        when(maintenanceConditionRuleRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restMaintenanceConditionRuleMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(maintenanceConditionRuleRepositoryMock, times(1)).findAllWithEagerRelationships();
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMaintenanceConditionRulesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(maintenanceConditionRuleRepositoryMock.findAllWithEagerRelationships()).thenReturn(new ArrayList<>());

        restMaintenanceConditionRuleMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(maintenanceConditionRuleRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getMaintenanceConditionRule() throws Exception {
        // Initialize the database
        insertedMaintenanceConditionRule = maintenanceConditionRuleRepository.saveAndFlush(maintenanceConditionRule);

        // Get the maintenanceConditionRule
        restMaintenanceConditionRuleMockMvc
            .perform(get(ENTITY_API_URL_ID, maintenanceConditionRule.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(maintenanceConditionRule.getId().intValue()))
            .andExpect(jsonPath("$.ruleCode").value(DEFAULT_RULE_CODE))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.monitoredParameter").value(DEFAULT_MONITORED_PARAMETER))
            .andExpect(jsonPath("$.comparisonOperator").value(DEFAULT_COMPARISON_OPERATOR.toString()))
            .andExpect(jsonPath("$.thresholdValue").value(sameNumber(DEFAULT_THRESHOLD_VALUE)))
            .andExpect(jsonPath("$.upperThresholdValue").value(sameNumber(DEFAULT_UPPER_THRESHOLD_VALUE)))
            .andExpect(jsonPath("$.persistenceMinutes").value(DEFAULT_PERSISTENCE_MINUTES))
            .andExpect(jsonPath("$.enabled").value(DEFAULT_ENABLED))
            .andExpect(jsonPath("$.memo").value(DEFAULT_MEMO))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getNonExistingMaintenanceConditionRule() throws Exception {
        // Get the maintenanceConditionRule
        restMaintenanceConditionRuleMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMaintenanceConditionRule() throws Exception {
        // Initialize the database
        insertedMaintenanceConditionRule = maintenanceConditionRuleRepository.saveAndFlush(maintenanceConditionRule);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the maintenanceConditionRule
        MaintenanceConditionRule updatedMaintenanceConditionRule = maintenanceConditionRuleRepository
            .findById(maintenanceConditionRule.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedMaintenanceConditionRule are not directly saved in db
        em.detach(updatedMaintenanceConditionRule);
        updatedMaintenanceConditionRule
            .ruleCode(UPDATED_RULE_CODE)
            .name(UPDATED_NAME)
            .monitoredParameter(UPDATED_MONITORED_PARAMETER)
            .comparisonOperator(UPDATED_COMPARISON_OPERATOR)
            .thresholdValue(UPDATED_THRESHOLD_VALUE)
            .upperThresholdValue(UPDATED_UPPER_THRESHOLD_VALUE)
            .persistenceMinutes(UPDATED_PERSISTENCE_MINUTES)
            .enabled(UPDATED_ENABLED)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restMaintenanceConditionRuleMockMvc
            .perform(
                put(ENTITY_API_URL_ID, updatedMaintenanceConditionRule.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(updatedMaintenanceConditionRule))
            )
            .andExpect(status().isOk());

        // Validate the MaintenanceConditionRule in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMaintenanceConditionRuleToMatchAllProperties(updatedMaintenanceConditionRule);
    }

    @Test
    @Transactional
    void putNonExistingMaintenanceConditionRule() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceConditionRule.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaintenanceConditionRuleMockMvc
            .perform(
                put(ENTITY_API_URL_ID, maintenanceConditionRule.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(maintenanceConditionRule))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaintenanceConditionRule in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMaintenanceConditionRule() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceConditionRule.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaintenanceConditionRuleMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(maintenanceConditionRule))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaintenanceConditionRule in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMaintenanceConditionRule() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceConditionRule.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaintenanceConditionRuleMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(maintenanceConditionRule)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaintenanceConditionRule in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMaintenanceConditionRuleWithPatch() throws Exception {
        // Initialize the database
        insertedMaintenanceConditionRule = maintenanceConditionRuleRepository.saveAndFlush(maintenanceConditionRule);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the maintenanceConditionRule using partial update
        MaintenanceConditionRule partialUpdatedMaintenanceConditionRule = new MaintenanceConditionRule();
        partialUpdatedMaintenanceConditionRule.setId(maintenanceConditionRule.getId());

        partialUpdatedMaintenanceConditionRule
            .name(UPDATED_NAME)
            .monitoredParameter(UPDATED_MONITORED_PARAMETER)
            .thresholdValue(UPDATED_THRESHOLD_VALUE)
            .upperThresholdValue(UPDATED_UPPER_THRESHOLD_VALUE)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restMaintenanceConditionRuleMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaintenanceConditionRule.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaintenanceConditionRule))
            )
            .andExpect(status().isOk());

        // Validate the MaintenanceConditionRule in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaintenanceConditionRuleUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMaintenanceConditionRule, maintenanceConditionRule),
            getPersistedMaintenanceConditionRule(maintenanceConditionRule)
        );
    }

    @Test
    @Transactional
    void fullUpdateMaintenanceConditionRuleWithPatch() throws Exception {
        // Initialize the database
        insertedMaintenanceConditionRule = maintenanceConditionRuleRepository.saveAndFlush(maintenanceConditionRule);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the maintenanceConditionRule using partial update
        MaintenanceConditionRule partialUpdatedMaintenanceConditionRule = new MaintenanceConditionRule();
        partialUpdatedMaintenanceConditionRule.setId(maintenanceConditionRule.getId());

        partialUpdatedMaintenanceConditionRule
            .ruleCode(UPDATED_RULE_CODE)
            .name(UPDATED_NAME)
            .monitoredParameter(UPDATED_MONITORED_PARAMETER)
            .comparisonOperator(UPDATED_COMPARISON_OPERATOR)
            .thresholdValue(UPDATED_THRESHOLD_VALUE)
            .upperThresholdValue(UPDATED_UPPER_THRESHOLD_VALUE)
            .persistenceMinutes(UPDATED_PERSISTENCE_MINUTES)
            .enabled(UPDATED_ENABLED)
            .memo(UPDATED_MEMO)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restMaintenanceConditionRuleMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMaintenanceConditionRule.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMaintenanceConditionRule))
            )
            .andExpect(status().isOk());

        // Validate the MaintenanceConditionRule in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMaintenanceConditionRuleUpdatableFieldsEquals(
            partialUpdatedMaintenanceConditionRule,
            getPersistedMaintenanceConditionRule(partialUpdatedMaintenanceConditionRule)
        );
    }

    @Test
    @Transactional
    void patchNonExistingMaintenanceConditionRule() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceConditionRule.setId(longCount.incrementAndGet());

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMaintenanceConditionRuleMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, maintenanceConditionRule.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(maintenanceConditionRule))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaintenanceConditionRule in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMaintenanceConditionRule() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceConditionRule.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaintenanceConditionRuleMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(maintenanceConditionRule))
            )
            .andExpect(status().isBadRequest());

        // Validate the MaintenanceConditionRule in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMaintenanceConditionRule() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        maintenanceConditionRule.setId(longCount.incrementAndGet());

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMaintenanceConditionRuleMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(maintenanceConditionRule))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the MaintenanceConditionRule in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMaintenanceConditionRule() throws Exception {
        // Initialize the database
        insertedMaintenanceConditionRule = maintenanceConditionRuleRepository.saveAndFlush(maintenanceConditionRule);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the maintenanceConditionRule
        restMaintenanceConditionRuleMockMvc
            .perform(delete(ENTITY_API_URL_ID, maintenanceConditionRule.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return maintenanceConditionRuleRepository.count();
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

    protected MaintenanceConditionRule getPersistedMaintenanceConditionRule(MaintenanceConditionRule maintenanceConditionRule) {
        return maintenanceConditionRuleRepository.findById(maintenanceConditionRule.getId()).orElseThrow();
    }

    protected void assertPersistedMaintenanceConditionRuleToMatchAllProperties(MaintenanceConditionRule expectedMaintenanceConditionRule) {
        assertMaintenanceConditionRuleAllPropertiesEquals(
            expectedMaintenanceConditionRule,
            getPersistedMaintenanceConditionRule(expectedMaintenanceConditionRule)
        );
    }

    protected void assertPersistedMaintenanceConditionRuleToMatchUpdatableProperties(
        MaintenanceConditionRule expectedMaintenanceConditionRule
    ) {
        assertMaintenanceConditionRuleAllUpdatablePropertiesEquals(
            expectedMaintenanceConditionRule,
            getPersistedMaintenanceConditionRule(expectedMaintenanceConditionRule)
        );
    }
}
