package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.SolarPanelModelAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.SolarPanelModel;
import com.ocmms.cmms.repository.SolarPanelModelRepository;
import com.ocmms.cmms.service.dto.SolarPanelModelDTO;
import com.ocmms.cmms.service.mapper.SolarPanelModelMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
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
 * Integration tests for the {@link SolarPanelModelResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class SolarPanelModelResourceIT {

    private static final String DEFAULT_MODEL_CODE = "AAAAAAAAAA";
    private static final String UPDATED_MODEL_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_MANUFACTURER = "AAAAAAAAAA";
    private static final String UPDATED_MANUFACTURER = "BBBBBBBBBB";

    private static final String DEFAULT_MODEL = "AAAAAAAAAA";
    private static final String UPDATED_MODEL = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_RATED_POWER_W = new BigDecimal(1);
    private static final BigDecimal UPDATED_RATED_POWER_W = new BigDecimal(2);

    private static final BigDecimal DEFAULT_MODULE_EFFICIENCY_PCT = new BigDecimal(1);
    private static final BigDecimal UPDATED_MODULE_EFFICIENCY_PCT = new BigDecimal(2);

    private static final BigDecimal DEFAULT_OPEN_CIRCUIT_VOLTAGE_V = new BigDecimal(1);
    private static final BigDecimal UPDATED_OPEN_CIRCUIT_VOLTAGE_V = new BigDecimal(2);

    private static final BigDecimal DEFAULT_SHORT_CIRCUIT_CURRENT_A = new BigDecimal(1);
    private static final BigDecimal UPDATED_SHORT_CIRCUIT_CURRENT_A = new BigDecimal(2);

    private static final BigDecimal DEFAULT_MAX_POWER_VOLTAGE_V = new BigDecimal(1);
    private static final BigDecimal UPDATED_MAX_POWER_VOLTAGE_V = new BigDecimal(2);

    private static final BigDecimal DEFAULT_MAX_POWER_CURRENT_A = new BigDecimal(1);
    private static final BigDecimal UPDATED_MAX_POWER_CURRENT_A = new BigDecimal(2);

    private static final BigDecimal DEFAULT_POWER_TEMPERATURE_COEFFICIENT_PCT_PER_C = new BigDecimal(1);
    private static final BigDecimal UPDATED_POWER_TEMPERATURE_COEFFICIENT_PCT_PER_C = new BigDecimal(2);

    private static final Integer DEFAULT_WARRANTY_YEARS = 1;
    private static final Integer UPDATED_WARRANTY_YEARS = 2;

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/solar-panel-models";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private SolarPanelModelRepository solarPanelModelRepository;

    @Autowired
    private SolarPanelModelMapper solarPanelModelMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restSolarPanelModelMockMvc;

    private SolarPanelModel solarPanelModel;

    private SolarPanelModel insertedSolarPanelModel;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static SolarPanelModel createEntity() {
        return new SolarPanelModel()
            .modelCode(DEFAULT_MODEL_CODE)
            .manufacturer(DEFAULT_MANUFACTURER)
            .model(DEFAULT_MODEL)
            .ratedPowerW(DEFAULT_RATED_POWER_W)
            .moduleEfficiencyPct(DEFAULT_MODULE_EFFICIENCY_PCT)
            .openCircuitVoltageV(DEFAULT_OPEN_CIRCUIT_VOLTAGE_V)
            .shortCircuitCurrentA(DEFAULT_SHORT_CIRCUIT_CURRENT_A)
            .maxPowerVoltageV(DEFAULT_MAX_POWER_VOLTAGE_V)
            .maxPowerCurrentA(DEFAULT_MAX_POWER_CURRENT_A)
            .powerTemperatureCoefficientPctPerC(DEFAULT_POWER_TEMPERATURE_COEFFICIENT_PCT_PER_C)
            .warrantyYears(DEFAULT_WARRANTY_YEARS)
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
    public static SolarPanelModel createUpdatedEntity() {
        return new SolarPanelModel()
            .modelCode(UPDATED_MODEL_CODE)
            .manufacturer(UPDATED_MANUFACTURER)
            .model(UPDATED_MODEL)
            .ratedPowerW(UPDATED_RATED_POWER_W)
            .moduleEfficiencyPct(UPDATED_MODULE_EFFICIENCY_PCT)
            .openCircuitVoltageV(UPDATED_OPEN_CIRCUIT_VOLTAGE_V)
            .shortCircuitCurrentA(UPDATED_SHORT_CIRCUIT_CURRENT_A)
            .maxPowerVoltageV(UPDATED_MAX_POWER_VOLTAGE_V)
            .maxPowerCurrentA(UPDATED_MAX_POWER_CURRENT_A)
            .powerTemperatureCoefficientPctPerC(UPDATED_POWER_TEMPERATURE_COEFFICIENT_PCT_PER_C)
            .warrantyYears(UPDATED_WARRANTY_YEARS)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
    }

    @BeforeEach
    void initTest() {
        solarPanelModel = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedSolarPanelModel != null) {
            solarPanelModelRepository.delete(insertedSolarPanelModel);
            insertedSolarPanelModel = null;
        }
    }

    @Test
    @Transactional
    void createSolarPanelModel() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the SolarPanelModel
        SolarPanelModelDTO solarPanelModelDTO = solarPanelModelMapper.toDto(solarPanelModel);
        var returnedSolarPanelModelDTO = om.readValue(
            restSolarPanelModelMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarPanelModelDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            SolarPanelModelDTO.class
        );

        // Validate the SolarPanelModel in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedSolarPanelModel = solarPanelModelMapper.toEntity(returnedSolarPanelModelDTO);
        assertSolarPanelModelUpdatableFieldsEquals(returnedSolarPanelModel, getPersistedSolarPanelModel(returnedSolarPanelModel));

        insertedSolarPanelModel = returnedSolarPanelModel;
    }

    @Test
    @Transactional
    void createSolarPanelModelWithExistingId() throws Exception {
        // Create the SolarPanelModel with an existing ID
        solarPanelModel.setId(1L);
        SolarPanelModelDTO solarPanelModelDTO = solarPanelModelMapper.toDto(solarPanelModel);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restSolarPanelModelMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarPanelModelDTO)))
            .andExpect(status().isBadRequest());

        // Validate the SolarPanelModel in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkModelCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarPanelModel.setModelCode(null);

        // Create the SolarPanelModel, which fails.
        SolarPanelModelDTO solarPanelModelDTO = solarPanelModelMapper.toDto(solarPanelModel);

        restSolarPanelModelMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarPanelModelDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkModelIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarPanelModel.setModel(null);

        // Create the SolarPanelModel, which fails.
        SolarPanelModelDTO solarPanelModelDTO = solarPanelModelMapper.toDto(solarPanelModel);

        restSolarPanelModelMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarPanelModelDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkRatedPowerWIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        solarPanelModel.setRatedPowerW(null);

        // Create the SolarPanelModel, which fails.
        SolarPanelModelDTO solarPanelModelDTO = solarPanelModelMapper.toDto(solarPanelModel);

        restSolarPanelModelMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarPanelModelDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllSolarPanelModels() throws Exception {
        // Initialize the database
        insertedSolarPanelModel = solarPanelModelRepository.saveAndFlush(solarPanelModel);

        // Get all the solarPanelModelList
        restSolarPanelModelMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(solarPanelModel.getId().intValue())))
            .andExpect(jsonPath("$.[*].modelCode").value(hasItem(DEFAULT_MODEL_CODE)))
            .andExpect(jsonPath("$.[*].manufacturer").value(hasItem(DEFAULT_MANUFACTURER)))
            .andExpect(jsonPath("$.[*].model").value(hasItem(DEFAULT_MODEL)))
            .andExpect(jsonPath("$.[*].ratedPowerW").value(hasItem(sameNumber(DEFAULT_RATED_POWER_W))))
            .andExpect(jsonPath("$.[*].moduleEfficiencyPct").value(hasItem(sameNumber(DEFAULT_MODULE_EFFICIENCY_PCT))))
            .andExpect(jsonPath("$.[*].openCircuitVoltageV").value(hasItem(sameNumber(DEFAULT_OPEN_CIRCUIT_VOLTAGE_V))))
            .andExpect(jsonPath("$.[*].shortCircuitCurrentA").value(hasItem(sameNumber(DEFAULT_SHORT_CIRCUIT_CURRENT_A))))
            .andExpect(jsonPath("$.[*].maxPowerVoltageV").value(hasItem(sameNumber(DEFAULT_MAX_POWER_VOLTAGE_V))))
            .andExpect(jsonPath("$.[*].maxPowerCurrentA").value(hasItem(sameNumber(DEFAULT_MAX_POWER_CURRENT_A))))
            .andExpect(
                jsonPath("$.[*].powerTemperatureCoefficientPctPerC").value(
                    hasItem(sameNumber(DEFAULT_POWER_TEMPERATURE_COEFFICIENT_PCT_PER_C))
                )
            )
            .andExpect(jsonPath("$.[*].warrantyYears").value(hasItem(DEFAULT_WARRANTY_YEARS)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @Test
    @Transactional
    void getSolarPanelModel() throws Exception {
        // Initialize the database
        insertedSolarPanelModel = solarPanelModelRepository.saveAndFlush(solarPanelModel);

        // Get the solarPanelModel
        restSolarPanelModelMockMvc
            .perform(get(ENTITY_API_URL_ID, solarPanelModel.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(solarPanelModel.getId().intValue()))
            .andExpect(jsonPath("$.modelCode").value(DEFAULT_MODEL_CODE))
            .andExpect(jsonPath("$.manufacturer").value(DEFAULT_MANUFACTURER))
            .andExpect(jsonPath("$.model").value(DEFAULT_MODEL))
            .andExpect(jsonPath("$.ratedPowerW").value(sameNumber(DEFAULT_RATED_POWER_W)))
            .andExpect(jsonPath("$.moduleEfficiencyPct").value(sameNumber(DEFAULT_MODULE_EFFICIENCY_PCT)))
            .andExpect(jsonPath("$.openCircuitVoltageV").value(sameNumber(DEFAULT_OPEN_CIRCUIT_VOLTAGE_V)))
            .andExpect(jsonPath("$.shortCircuitCurrentA").value(sameNumber(DEFAULT_SHORT_CIRCUIT_CURRENT_A)))
            .andExpect(jsonPath("$.maxPowerVoltageV").value(sameNumber(DEFAULT_MAX_POWER_VOLTAGE_V)))
            .andExpect(jsonPath("$.maxPowerCurrentA").value(sameNumber(DEFAULT_MAX_POWER_CURRENT_A)))
            .andExpect(jsonPath("$.powerTemperatureCoefficientPctPerC").value(sameNumber(DEFAULT_POWER_TEMPERATURE_COEFFICIENT_PCT_PER_C)))
            .andExpect(jsonPath("$.warrantyYears").value(DEFAULT_WARRANTY_YEARS))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getNonExistingSolarPanelModel() throws Exception {
        // Get the solarPanelModel
        restSolarPanelModelMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingSolarPanelModel() throws Exception {
        // Initialize the database
        insertedSolarPanelModel = solarPanelModelRepository.saveAndFlush(solarPanelModel);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the solarPanelModel
        SolarPanelModel updatedSolarPanelModel = solarPanelModelRepository.findById(solarPanelModel.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedSolarPanelModel are not directly saved in db
        em.detach(updatedSolarPanelModel);
        updatedSolarPanelModel
            .modelCode(UPDATED_MODEL_CODE)
            .manufacturer(UPDATED_MANUFACTURER)
            .model(UPDATED_MODEL)
            .ratedPowerW(UPDATED_RATED_POWER_W)
            .moduleEfficiencyPct(UPDATED_MODULE_EFFICIENCY_PCT)
            .openCircuitVoltageV(UPDATED_OPEN_CIRCUIT_VOLTAGE_V)
            .shortCircuitCurrentA(UPDATED_SHORT_CIRCUIT_CURRENT_A)
            .maxPowerVoltageV(UPDATED_MAX_POWER_VOLTAGE_V)
            .maxPowerCurrentA(UPDATED_MAX_POWER_CURRENT_A)
            .powerTemperatureCoefficientPctPerC(UPDATED_POWER_TEMPERATURE_COEFFICIENT_PCT_PER_C)
            .warrantyYears(UPDATED_WARRANTY_YEARS)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        SolarPanelModelDTO solarPanelModelDTO = solarPanelModelMapper.toDto(updatedSolarPanelModel);

        restSolarPanelModelMockMvc
            .perform(
                put(ENTITY_API_URL_ID, solarPanelModelDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(solarPanelModelDTO))
            )
            .andExpect(status().isOk());

        // Validate the SolarPanelModel in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedSolarPanelModelToMatchAllProperties(updatedSolarPanelModel);
    }

    @Test
    @Transactional
    void putNonExistingSolarPanelModel() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarPanelModel.setId(longCount.incrementAndGet());

        // Create the SolarPanelModel
        SolarPanelModelDTO solarPanelModelDTO = solarPanelModelMapper.toDto(solarPanelModel);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSolarPanelModelMockMvc
            .perform(
                put(ENTITY_API_URL_ID, solarPanelModelDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(solarPanelModelDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarPanelModel in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchSolarPanelModel() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarPanelModel.setId(longCount.incrementAndGet());

        // Create the SolarPanelModel
        SolarPanelModelDTO solarPanelModelDTO = solarPanelModelMapper.toDto(solarPanelModel);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarPanelModelMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(solarPanelModelDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarPanelModel in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamSolarPanelModel() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarPanelModel.setId(longCount.incrementAndGet());

        // Create the SolarPanelModel
        SolarPanelModelDTO solarPanelModelDTO = solarPanelModelMapper.toDto(solarPanelModel);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarPanelModelMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(solarPanelModelDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the SolarPanelModel in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateSolarPanelModelWithPatch() throws Exception {
        // Initialize the database
        insertedSolarPanelModel = solarPanelModelRepository.saveAndFlush(solarPanelModel);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the solarPanelModel using partial update
        SolarPanelModel partialUpdatedSolarPanelModel = new SolarPanelModel();
        partialUpdatedSolarPanelModel.setId(solarPanelModel.getId());

        partialUpdatedSolarPanelModel
            .manufacturer(UPDATED_MANUFACTURER)
            .model(UPDATED_MODEL)
            .openCircuitVoltageV(UPDATED_OPEN_CIRCUIT_VOLTAGE_V)
            .shortCircuitCurrentA(UPDATED_SHORT_CIRCUIT_CURRENT_A)
            .maxPowerVoltageV(UPDATED_MAX_POWER_VOLTAGE_V)
            .powerTemperatureCoefficientPctPerC(UPDATED_POWER_TEMPERATURE_COEFFICIENT_PCT_PER_C)
            .createdDate(UPDATED_CREATED_DATE);

        restSolarPanelModelMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSolarPanelModel.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSolarPanelModel))
            )
            .andExpect(status().isOk());

        // Validate the SolarPanelModel in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSolarPanelModelUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedSolarPanelModel, solarPanelModel),
            getPersistedSolarPanelModel(solarPanelModel)
        );
    }

    @Test
    @Transactional
    void fullUpdateSolarPanelModelWithPatch() throws Exception {
        // Initialize the database
        insertedSolarPanelModel = solarPanelModelRepository.saveAndFlush(solarPanelModel);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the solarPanelModel using partial update
        SolarPanelModel partialUpdatedSolarPanelModel = new SolarPanelModel();
        partialUpdatedSolarPanelModel.setId(solarPanelModel.getId());

        partialUpdatedSolarPanelModel
            .modelCode(UPDATED_MODEL_CODE)
            .manufacturer(UPDATED_MANUFACTURER)
            .model(UPDATED_MODEL)
            .ratedPowerW(UPDATED_RATED_POWER_W)
            .moduleEfficiencyPct(UPDATED_MODULE_EFFICIENCY_PCT)
            .openCircuitVoltageV(UPDATED_OPEN_CIRCUIT_VOLTAGE_V)
            .shortCircuitCurrentA(UPDATED_SHORT_CIRCUIT_CURRENT_A)
            .maxPowerVoltageV(UPDATED_MAX_POWER_VOLTAGE_V)
            .maxPowerCurrentA(UPDATED_MAX_POWER_CURRENT_A)
            .powerTemperatureCoefficientPctPerC(UPDATED_POWER_TEMPERATURE_COEFFICIENT_PCT_PER_C)
            .warrantyYears(UPDATED_WARRANTY_YEARS)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restSolarPanelModelMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedSolarPanelModel.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedSolarPanelModel))
            )
            .andExpect(status().isOk());

        // Validate the SolarPanelModel in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertSolarPanelModelUpdatableFieldsEquals(
            partialUpdatedSolarPanelModel,
            getPersistedSolarPanelModel(partialUpdatedSolarPanelModel)
        );
    }

    @Test
    @Transactional
    void patchNonExistingSolarPanelModel() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarPanelModel.setId(longCount.incrementAndGet());

        // Create the SolarPanelModel
        SolarPanelModelDTO solarPanelModelDTO = solarPanelModelMapper.toDto(solarPanelModel);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restSolarPanelModelMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, solarPanelModelDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(solarPanelModelDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarPanelModel in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchSolarPanelModel() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarPanelModel.setId(longCount.incrementAndGet());

        // Create the SolarPanelModel
        SolarPanelModelDTO solarPanelModelDTO = solarPanelModelMapper.toDto(solarPanelModel);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarPanelModelMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(solarPanelModelDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the SolarPanelModel in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamSolarPanelModel() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        solarPanelModel.setId(longCount.incrementAndGet());

        // Create the SolarPanelModel
        SolarPanelModelDTO solarPanelModelDTO = solarPanelModelMapper.toDto(solarPanelModel);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restSolarPanelModelMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(solarPanelModelDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the SolarPanelModel in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteSolarPanelModel() throws Exception {
        // Initialize the database
        insertedSolarPanelModel = solarPanelModelRepository.saveAndFlush(solarPanelModel);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the solarPanelModel
        restSolarPanelModelMockMvc
            .perform(delete(ENTITY_API_URL_ID, solarPanelModel.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return solarPanelModelRepository.count();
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

    protected SolarPanelModel getPersistedSolarPanelModel(SolarPanelModel solarPanelModel) {
        return solarPanelModelRepository.findById(solarPanelModel.getId()).orElseThrow();
    }

    protected void assertPersistedSolarPanelModelToMatchAllProperties(SolarPanelModel expectedSolarPanelModel) {
        assertSolarPanelModelAllPropertiesEquals(expectedSolarPanelModel, getPersistedSolarPanelModel(expectedSolarPanelModel));
    }

    protected void assertPersistedSolarPanelModelToMatchUpdatableProperties(SolarPanelModel expectedSolarPanelModel) {
        assertSolarPanelModelAllUpdatablePropertiesEquals(expectedSolarPanelModel, getPersistedSolarPanelModel(expectedSolarPanelModel));
    }
}
