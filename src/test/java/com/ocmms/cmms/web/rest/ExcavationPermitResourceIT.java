package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.ExcavationPermitAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static com.ocmms.cmms.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.ExcavationPermit;
import com.ocmms.cmms.domain.WorkPermit;
import com.ocmms.cmms.repository.ExcavationPermitRepository;
import com.ocmms.cmms.service.ExcavationPermitService;
import com.ocmms.cmms.service.dto.ExcavationPermitDTO;
import com.ocmms.cmms.service.mapper.ExcavationPermitMapper;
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
 * Integration tests for the {@link ExcavationPermitResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ExcavationPermitResourceIT {

    private static final BigDecimal DEFAULT_DEPTH_METERS = new BigDecimal(1);
    private static final BigDecimal UPDATED_DEPTH_METERS = new BigDecimal(2);

    private static final String DEFAULT_SOIL_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_SOIL_TYPE = "BBBBBBBBBB";

    private static final Boolean DEFAULT_UNDERGROUND_UTILITIES_LOCATED = false;
    private static final Boolean UPDATED_UNDERGROUND_UTILITIES_LOCATED = true;

    private static final Boolean DEFAULT_SHORING_REQUIRED = false;
    private static final Boolean UPDATED_SHORING_REQUIRED = true;

    private static final Boolean DEFAULT_SHORING_INSTALLED = false;
    private static final Boolean UPDATED_SHORING_INSTALLED = true;

    private static final Boolean DEFAULT_BARRICADES_INSTALLED = false;
    private static final Boolean UPDATED_BARRICADES_INSTALLED = true;

    private static final Boolean DEFAULT_PERMIT_TO_DIG_OBTAINED = false;
    private static final Boolean UPDATED_PERMIT_TO_DIG_OBTAINED = true;

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.ofEpochMilli(1796202572775L);

    private static final String ENTITY_API_URL = "/api/excavation-permits";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ExcavationPermitRepository excavationPermitRepository;

    @Mock
    private ExcavationPermitRepository excavationPermitRepositoryMock;

    @Autowired
    private ExcavationPermitMapper excavationPermitMapper;

    @Mock
    private ExcavationPermitService excavationPermitServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restExcavationPermitMockMvc;

    private ExcavationPermit excavationPermit;

    private ExcavationPermit insertedExcavationPermit;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ExcavationPermit createEntity(EntityManager em) {
        ExcavationPermit excavationPermit = new ExcavationPermit()
            .depthMeters(DEFAULT_DEPTH_METERS)
            .soilType(DEFAULT_SOIL_TYPE)
            .undergroundUtilitiesLocated(DEFAULT_UNDERGROUND_UTILITIES_LOCATED)
            .shoringRequired(DEFAULT_SHORING_REQUIRED)
            .shoringInstalled(DEFAULT_SHORING_INSTALLED)
            .barricadesInstalled(DEFAULT_BARRICADES_INSTALLED)
            .permitToDigObtained(DEFAULT_PERMIT_TO_DIG_OBTAINED)
            .createdBy(DEFAULT_CREATED_BY)
            .createdDate(DEFAULT_CREATED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE);
        // Add required entity
        WorkPermit workPermit;
        if (TestUtil.findAll(em, WorkPermit.class).isEmpty()) {
            workPermit = WorkPermitResourceIT.createEntity(em);
            em.persist(workPermit);
            em.flush();
        } else {
            workPermit = TestUtil.findAll(em, WorkPermit.class).getFirst();
        }
        excavationPermit.setWorkPermit(workPermit);
        return excavationPermit;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ExcavationPermit createUpdatedEntity(EntityManager em) {
        ExcavationPermit updatedExcavationPermit = new ExcavationPermit()
            .depthMeters(UPDATED_DEPTH_METERS)
            .soilType(UPDATED_SOIL_TYPE)
            .undergroundUtilitiesLocated(UPDATED_UNDERGROUND_UTILITIES_LOCATED)
            .shoringRequired(UPDATED_SHORING_REQUIRED)
            .shoringInstalled(UPDATED_SHORING_INSTALLED)
            .barricadesInstalled(UPDATED_BARRICADES_INSTALLED)
            .permitToDigObtained(UPDATED_PERMIT_TO_DIG_OBTAINED)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        // Add required entity
        WorkPermit workPermit;
        if (TestUtil.findAll(em, WorkPermit.class).isEmpty()) {
            workPermit = WorkPermitResourceIT.createUpdatedEntity(em);
            em.persist(workPermit);
            em.flush();
        } else {
            workPermit = TestUtil.findAll(em, WorkPermit.class).getFirst();
        }
        updatedExcavationPermit.setWorkPermit(workPermit);
        return updatedExcavationPermit;
    }

    @BeforeEach
    void initTest() {
        excavationPermit = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedExcavationPermit != null) {
            excavationPermitRepository.delete(insertedExcavationPermit);
            insertedExcavationPermit = null;
        }
    }

    @Test
    @Transactional
    void createExcavationPermit() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ExcavationPermit
        ExcavationPermitDTO excavationPermitDTO = excavationPermitMapper.toDto(excavationPermit);
        var returnedExcavationPermitDTO = om.readValue(
            restExcavationPermitMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(excavationPermitDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ExcavationPermitDTO.class
        );

        // Validate the ExcavationPermit in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedExcavationPermit = excavationPermitMapper.toEntity(returnedExcavationPermitDTO);
        assertExcavationPermitUpdatableFieldsEquals(returnedExcavationPermit, getPersistedExcavationPermit(returnedExcavationPermit));

        insertedExcavationPermit = returnedExcavationPermit;
    }

    @Test
    @Transactional
    void createExcavationPermitWithExistingId() throws Exception {
        // Create the ExcavationPermit with an existing ID
        excavationPermit.setId(1L);
        ExcavationPermitDTO excavationPermitDTO = excavationPermitMapper.toDto(excavationPermit);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restExcavationPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(excavationPermitDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ExcavationPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkDepthMetersIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        excavationPermit.setDepthMeters(null);

        // Create the ExcavationPermit, which fails.
        ExcavationPermitDTO excavationPermitDTO = excavationPermitMapper.toDto(excavationPermit);

        restExcavationPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(excavationPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkSoilTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        excavationPermit.setSoilType(null);

        // Create the ExcavationPermit, which fails.
        ExcavationPermitDTO excavationPermitDTO = excavationPermitMapper.toDto(excavationPermit);

        restExcavationPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(excavationPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkUndergroundUtilitiesLocatedIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        excavationPermit.setUndergroundUtilitiesLocated(null);

        // Create the ExcavationPermit, which fails.
        ExcavationPermitDTO excavationPermitDTO = excavationPermitMapper.toDto(excavationPermit);

        restExcavationPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(excavationPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkShoringRequiredIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        excavationPermit.setShoringRequired(null);

        // Create the ExcavationPermit, which fails.
        ExcavationPermitDTO excavationPermitDTO = excavationPermitMapper.toDto(excavationPermit);

        restExcavationPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(excavationPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkShoringInstalledIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        excavationPermit.setShoringInstalled(null);

        // Create the ExcavationPermit, which fails.
        ExcavationPermitDTO excavationPermitDTO = excavationPermitMapper.toDto(excavationPermit);

        restExcavationPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(excavationPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkBarricadesInstalledIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        excavationPermit.setBarricadesInstalled(null);

        // Create the ExcavationPermit, which fails.
        ExcavationPermitDTO excavationPermitDTO = excavationPermitMapper.toDto(excavationPermit);

        restExcavationPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(excavationPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPermitToDigObtainedIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        excavationPermit.setPermitToDigObtained(null);

        // Create the ExcavationPermit, which fails.
        ExcavationPermitDTO excavationPermitDTO = excavationPermitMapper.toDto(excavationPermit);

        restExcavationPermitMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(excavationPermitDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllExcavationPermits() throws Exception {
        // Initialize the database
        insertedExcavationPermit = excavationPermitRepository.saveAndFlush(excavationPermit);

        // Get all the excavationPermitList
        restExcavationPermitMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(excavationPermit.getId().intValue())))
            .andExpect(jsonPath("$.[*].depthMeters").value(hasItem(sameNumber(DEFAULT_DEPTH_METERS))))
            .andExpect(jsonPath("$.[*].soilType").value(hasItem(DEFAULT_SOIL_TYPE)))
            .andExpect(jsonPath("$.[*].undergroundUtilitiesLocated").value(hasItem(DEFAULT_UNDERGROUND_UTILITIES_LOCATED)))
            .andExpect(jsonPath("$.[*].shoringRequired").value(hasItem(DEFAULT_SHORING_REQUIRED)))
            .andExpect(jsonPath("$.[*].shoringInstalled").value(hasItem(DEFAULT_SHORING_INSTALLED)))
            .andExpect(jsonPath("$.[*].barricadesInstalled").value(hasItem(DEFAULT_BARRICADES_INSTALLED)))
            .andExpect(jsonPath("$.[*].permitToDigObtained").value(hasItem(DEFAULT_PERMIT_TO_DIG_OBTAINED)))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllExcavationPermitsWithEagerRelationshipsIsEnabled() throws Exception {
        when(excavationPermitServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restExcavationPermitMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(excavationPermitServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllExcavationPermitsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(excavationPermitServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restExcavationPermitMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(excavationPermitRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getExcavationPermit() throws Exception {
        // Initialize the database
        insertedExcavationPermit = excavationPermitRepository.saveAndFlush(excavationPermit);

        // Get the excavationPermit
        restExcavationPermitMockMvc
            .perform(get(ENTITY_API_URL_ID, excavationPermit.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(excavationPermit.getId().intValue()))
            .andExpect(jsonPath("$.depthMeters").value(sameNumber(DEFAULT_DEPTH_METERS)))
            .andExpect(jsonPath("$.soilType").value(DEFAULT_SOIL_TYPE))
            .andExpect(jsonPath("$.undergroundUtilitiesLocated").value(DEFAULT_UNDERGROUND_UTILITIES_LOCATED))
            .andExpect(jsonPath("$.shoringRequired").value(DEFAULT_SHORING_REQUIRED))
            .andExpect(jsonPath("$.shoringInstalled").value(DEFAULT_SHORING_INSTALLED))
            .andExpect(jsonPath("$.barricadesInstalled").value(DEFAULT_BARRICADES_INSTALLED))
            .andExpect(jsonPath("$.permitToDigObtained").value(DEFAULT_PERMIT_TO_DIG_OBTAINED))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()));
    }

    @Test
    @Transactional
    void getNonExistingExcavationPermit() throws Exception {
        // Get the excavationPermit
        restExcavationPermitMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingExcavationPermit() throws Exception {
        // Initialize the database
        insertedExcavationPermit = excavationPermitRepository.saveAndFlush(excavationPermit);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the excavationPermit
        ExcavationPermit updatedExcavationPermit = excavationPermitRepository.findById(excavationPermit.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedExcavationPermit are not directly saved in db
        em.detach(updatedExcavationPermit);
        updatedExcavationPermit
            .depthMeters(UPDATED_DEPTH_METERS)
            .soilType(UPDATED_SOIL_TYPE)
            .undergroundUtilitiesLocated(UPDATED_UNDERGROUND_UTILITIES_LOCATED)
            .shoringRequired(UPDATED_SHORING_REQUIRED)
            .shoringInstalled(UPDATED_SHORING_INSTALLED)
            .barricadesInstalled(UPDATED_BARRICADES_INSTALLED)
            .permitToDigObtained(UPDATED_PERMIT_TO_DIG_OBTAINED)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);
        ExcavationPermitDTO excavationPermitDTO = excavationPermitMapper.toDto(updatedExcavationPermit);

        restExcavationPermitMockMvc
            .perform(
                put(ENTITY_API_URL_ID, excavationPermitDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(excavationPermitDTO))
            )
            .andExpect(status().isOk());

        // Validate the ExcavationPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedExcavationPermitToMatchAllProperties(updatedExcavationPermit);
    }

    @Test
    @Transactional
    void putNonExistingExcavationPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        excavationPermit.setId(longCount.incrementAndGet());

        // Create the ExcavationPermit
        ExcavationPermitDTO excavationPermitDTO = excavationPermitMapper.toDto(excavationPermit);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restExcavationPermitMockMvc
            .perform(
                put(ENTITY_API_URL_ID, excavationPermitDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(excavationPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ExcavationPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchExcavationPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        excavationPermit.setId(longCount.incrementAndGet());

        // Create the ExcavationPermit
        ExcavationPermitDTO excavationPermitDTO = excavationPermitMapper.toDto(excavationPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restExcavationPermitMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(excavationPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ExcavationPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamExcavationPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        excavationPermit.setId(longCount.incrementAndGet());

        // Create the ExcavationPermit
        ExcavationPermitDTO excavationPermitDTO = excavationPermitMapper.toDto(excavationPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restExcavationPermitMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(excavationPermitDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ExcavationPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateExcavationPermitWithPatch() throws Exception {
        // Initialize the database
        insertedExcavationPermit = excavationPermitRepository.saveAndFlush(excavationPermit);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the excavationPermit using partial update
        ExcavationPermit partialUpdatedExcavationPermit = new ExcavationPermit();
        partialUpdatedExcavationPermit.setId(excavationPermit.getId());

        partialUpdatedExcavationPermit
            .soilType(UPDATED_SOIL_TYPE)
            .undergroundUtilitiesLocated(UPDATED_UNDERGROUND_UTILITIES_LOCATED)
            .shoringInstalled(UPDATED_SHORING_INSTALLED)
            .permitToDigObtained(UPDATED_PERMIT_TO_DIG_OBTAINED)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restExcavationPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedExcavationPermit.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedExcavationPermit))
            )
            .andExpect(status().isOk());

        // Validate the ExcavationPermit in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertExcavationPermitUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedExcavationPermit, excavationPermit),
            getPersistedExcavationPermit(excavationPermit)
        );
    }

    @Test
    @Transactional
    void fullUpdateExcavationPermitWithPatch() throws Exception {
        // Initialize the database
        insertedExcavationPermit = excavationPermitRepository.saveAndFlush(excavationPermit);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the excavationPermit using partial update
        ExcavationPermit partialUpdatedExcavationPermit = new ExcavationPermit();
        partialUpdatedExcavationPermit.setId(excavationPermit.getId());

        partialUpdatedExcavationPermit
            .depthMeters(UPDATED_DEPTH_METERS)
            .soilType(UPDATED_SOIL_TYPE)
            .undergroundUtilitiesLocated(UPDATED_UNDERGROUND_UTILITIES_LOCATED)
            .shoringRequired(UPDATED_SHORING_REQUIRED)
            .shoringInstalled(UPDATED_SHORING_INSTALLED)
            .barricadesInstalled(UPDATED_BARRICADES_INSTALLED)
            .permitToDigObtained(UPDATED_PERMIT_TO_DIG_OBTAINED)
            .createdBy(UPDATED_CREATED_BY)
            .createdDate(UPDATED_CREATED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE);

        restExcavationPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedExcavationPermit.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedExcavationPermit))
            )
            .andExpect(status().isOk());

        // Validate the ExcavationPermit in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertExcavationPermitUpdatableFieldsEquals(
            partialUpdatedExcavationPermit,
            getPersistedExcavationPermit(partialUpdatedExcavationPermit)
        );
    }

    @Test
    @Transactional
    void patchNonExistingExcavationPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        excavationPermit.setId(longCount.incrementAndGet());

        // Create the ExcavationPermit
        ExcavationPermitDTO excavationPermitDTO = excavationPermitMapper.toDto(excavationPermit);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restExcavationPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, excavationPermitDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(excavationPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ExcavationPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchExcavationPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        excavationPermit.setId(longCount.incrementAndGet());

        // Create the ExcavationPermit
        ExcavationPermitDTO excavationPermitDTO = excavationPermitMapper.toDto(excavationPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restExcavationPermitMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(excavationPermitDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ExcavationPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamExcavationPermit() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        excavationPermit.setId(longCount.incrementAndGet());

        // Create the ExcavationPermit
        ExcavationPermitDTO excavationPermitDTO = excavationPermitMapper.toDto(excavationPermit);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restExcavationPermitMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(excavationPermitDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ExcavationPermit in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteExcavationPermit() throws Exception {
        // Initialize the database
        insertedExcavationPermit = excavationPermitRepository.saveAndFlush(excavationPermit);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the excavationPermit
        restExcavationPermitMockMvc
            .perform(delete(ENTITY_API_URL_ID, excavationPermit.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return excavationPermitRepository.count();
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

    protected ExcavationPermit getPersistedExcavationPermit(ExcavationPermit excavationPermit) {
        return excavationPermitRepository.findById(excavationPermit.getId()).orElseThrow();
    }

    protected void assertPersistedExcavationPermitToMatchAllProperties(ExcavationPermit expectedExcavationPermit) {
        assertExcavationPermitAllPropertiesEquals(expectedExcavationPermit, getPersistedExcavationPermit(expectedExcavationPermit));
    }

    protected void assertPersistedExcavationPermitToMatchUpdatableProperties(ExcavationPermit expectedExcavationPermit) {
        assertExcavationPermitAllUpdatablePropertiesEquals(
            expectedExcavationPermit,
            getPersistedExcavationPermit(expectedExcavationPermit)
        );
    }
}
