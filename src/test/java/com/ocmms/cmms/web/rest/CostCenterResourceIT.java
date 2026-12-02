package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.CostCenterAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.CostCenter;
import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.repository.CostCenterRepository;
import com.ocmms.cmms.service.CostCenterService;
import com.ocmms.cmms.service.dto.CostCenterDTO;
import com.ocmms.cmms.service.mapper.CostCenterMapper;
import jakarta.persistence.EntityManager;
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
 * Integration tests for the {@link CostCenterResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class CostCenterResourceIT {

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/cost-centers";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private CostCenterRepository costCenterRepository;

    @Mock
    private CostCenterRepository costCenterRepositoryMock;

    @Autowired
    private CostCenterMapper costCenterMapper;

    @Mock
    private CostCenterService costCenterServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restCostCenterMockMvc;

    private CostCenter costCenter;

    private CostCenter insertedCostCenter;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static CostCenter createEntity() {
        return new CostCenter().code(DEFAULT_CODE).description(DEFAULT_DESCRIPTION);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static CostCenter createUpdatedEntity() {
        return new CostCenter().code(UPDATED_CODE).description(UPDATED_DESCRIPTION);
    }

    @BeforeEach
    void initTest() {
        costCenter = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedCostCenter != null) {
            costCenterRepository.delete(insertedCostCenter);
            insertedCostCenter = null;
        }
    }

    @Test
    @Transactional
    void createCostCenter() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the CostCenter
        CostCenterDTO costCenterDTO = costCenterMapper.toDto(costCenter);
        var returnedCostCenterDTO = om.readValue(
            restCostCenterMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(costCenterDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            CostCenterDTO.class
        );

        // Validate the CostCenter in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedCostCenter = costCenterMapper.toEntity(returnedCostCenterDTO);
        assertCostCenterUpdatableFieldsEquals(returnedCostCenter, getPersistedCostCenter(returnedCostCenter));

        insertedCostCenter = returnedCostCenter;
    }

    @Test
    @Transactional
    void createCostCenterWithExistingId() throws Exception {
        // Create the CostCenter with an existing ID
        costCenter.setId(1L);
        CostCenterDTO costCenterDTO = costCenterMapper.toDto(costCenter);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restCostCenterMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(costCenterDTO)))
            .andExpect(status().isBadRequest());

        // Validate the CostCenter in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        costCenter.setCode(null);

        // Create the CostCenter, which fails.
        CostCenterDTO costCenterDTO = costCenterMapper.toDto(costCenter);

        restCostCenterMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(costCenterDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllCostCenters() throws Exception {
        // Initialize the database
        insertedCostCenter = costCenterRepository.saveAndFlush(costCenter);

        // Get all the costCenterList
        restCostCenterMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(costCenter.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllCostCentersWithEagerRelationshipsIsEnabled() throws Exception {
        when(costCenterServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restCostCenterMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(costCenterServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllCostCentersWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(costCenterServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restCostCenterMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(costCenterRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getCostCenter() throws Exception {
        // Initialize the database
        insertedCostCenter = costCenterRepository.saveAndFlush(costCenter);

        // Get the costCenter
        restCostCenterMockMvc
            .perform(get(ENTITY_API_URL_ID, costCenter.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(costCenter.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION));
    }

    @Test
    @Transactional
    void getCostCentersByIdFiltering() throws Exception {
        // Initialize the database
        insertedCostCenter = costCenterRepository.saveAndFlush(costCenter);

        Long id = costCenter.getId();

        defaultCostCenterFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultCostCenterFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultCostCenterFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllCostCentersByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCostCenter = costCenterRepository.saveAndFlush(costCenter);

        // Get all the costCenterList where code equals to
        defaultCostCenterFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllCostCentersByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCostCenter = costCenterRepository.saveAndFlush(costCenter);

        // Get all the costCenterList where code in
        defaultCostCenterFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllCostCentersByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCostCenter = costCenterRepository.saveAndFlush(costCenter);

        // Get all the costCenterList where code is not null
        defaultCostCenterFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllCostCentersByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedCostCenter = costCenterRepository.saveAndFlush(costCenter);

        // Get all the costCenterList where code contains
        defaultCostCenterFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllCostCentersByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCostCenter = costCenterRepository.saveAndFlush(costCenter);

        // Get all the costCenterList where code does not contain
        defaultCostCenterFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllCostCentersByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCostCenter = costCenterRepository.saveAndFlush(costCenter);

        // Get all the costCenterList where description equals to
        defaultCostCenterFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllCostCentersByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCostCenter = costCenterRepository.saveAndFlush(costCenter);

        // Get all the costCenterList where description in
        defaultCostCenterFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllCostCentersByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCostCenter = costCenterRepository.saveAndFlush(costCenter);

        // Get all the costCenterList where description is not null
        defaultCostCenterFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllCostCentersByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedCostCenter = costCenterRepository.saveAndFlush(costCenter);

        // Get all the costCenterList where description contains
        defaultCostCenterFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllCostCentersByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCostCenter = costCenterRepository.saveAndFlush(costCenter);

        // Get all the costCenterList where description does not contain
        defaultCostCenterFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllCostCentersByOrganizationIsEqualToSomething() throws Exception {
        Organization organization;
        if (TestUtil.findAll(em, Organization.class).isEmpty()) {
            costCenterRepository.saveAndFlush(costCenter);
            organization = OrganizationResourceIT.createEntity();
        } else {
            organization = TestUtil.findAll(em, Organization.class).getFirst();
        }
        em.persist(organization);
        em.flush();
        costCenter.setOrganization(organization);
        costCenterRepository.saveAndFlush(costCenter);
        Long organizationId = organization.getId();
        // Get all the costCenterList where organization equals to organizationId
        defaultCostCenterShouldBeFound("organizationId.equals=" + organizationId);

        // Get all the costCenterList where organization equals to (organizationId + 1)
        defaultCostCenterShouldNotBeFound("organizationId.equals=" + (organizationId + 1));
    }

    private void defaultCostCenterFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultCostCenterShouldBeFound(shouldBeFound);
        defaultCostCenterShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultCostCenterShouldBeFound(String filter) throws Exception {
        restCostCenterMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(costCenter.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)));

        // Check, that the count call also returns 1
        restCostCenterMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultCostCenterShouldNotBeFound(String filter) throws Exception {
        restCostCenterMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restCostCenterMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingCostCenter() throws Exception {
        // Get the costCenter
        restCostCenterMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingCostCenter() throws Exception {
        // Initialize the database
        insertedCostCenter = costCenterRepository.saveAndFlush(costCenter);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the costCenter
        CostCenter updatedCostCenter = costCenterRepository.findById(costCenter.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedCostCenter are not directly saved in db
        em.detach(updatedCostCenter);
        updatedCostCenter.code(UPDATED_CODE).description(UPDATED_DESCRIPTION);
        CostCenterDTO costCenterDTO = costCenterMapper.toDto(updatedCostCenter);

        restCostCenterMockMvc
            .perform(
                put(ENTITY_API_URL_ID, costCenterDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(costCenterDTO))
            )
            .andExpect(status().isOk());

        // Validate the CostCenter in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedCostCenterToMatchAllProperties(updatedCostCenter);
    }

    @Test
    @Transactional
    void putNonExistingCostCenter() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        costCenter.setId(longCount.incrementAndGet());

        // Create the CostCenter
        CostCenterDTO costCenterDTO = costCenterMapper.toDto(costCenter);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCostCenterMockMvc
            .perform(
                put(ENTITY_API_URL_ID, costCenterDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(costCenterDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CostCenter in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchCostCenter() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        costCenter.setId(longCount.incrementAndGet());

        // Create the CostCenter
        CostCenterDTO costCenterDTO = costCenterMapper.toDto(costCenter);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCostCenterMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(costCenterDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CostCenter in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamCostCenter() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        costCenter.setId(longCount.incrementAndGet());

        // Create the CostCenter
        CostCenterDTO costCenterDTO = costCenterMapper.toDto(costCenter);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCostCenterMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(costCenterDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the CostCenter in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateCostCenterWithPatch() throws Exception {
        // Initialize the database
        insertedCostCenter = costCenterRepository.saveAndFlush(costCenter);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the costCenter using partial update
        CostCenter partialUpdatedCostCenter = new CostCenter();
        partialUpdatedCostCenter.setId(costCenter.getId());

        partialUpdatedCostCenter.code(UPDATED_CODE).description(UPDATED_DESCRIPTION);

        restCostCenterMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCostCenter.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCostCenter))
            )
            .andExpect(status().isOk());

        // Validate the CostCenter in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCostCenterUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedCostCenter, costCenter),
            getPersistedCostCenter(costCenter)
        );
    }

    @Test
    @Transactional
    void fullUpdateCostCenterWithPatch() throws Exception {
        // Initialize the database
        insertedCostCenter = costCenterRepository.saveAndFlush(costCenter);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the costCenter using partial update
        CostCenter partialUpdatedCostCenter = new CostCenter();
        partialUpdatedCostCenter.setId(costCenter.getId());

        partialUpdatedCostCenter.code(UPDATED_CODE).description(UPDATED_DESCRIPTION);

        restCostCenterMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCostCenter.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCostCenter))
            )
            .andExpect(status().isOk());

        // Validate the CostCenter in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCostCenterUpdatableFieldsEquals(partialUpdatedCostCenter, getPersistedCostCenter(partialUpdatedCostCenter));
    }

    @Test
    @Transactional
    void patchNonExistingCostCenter() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        costCenter.setId(longCount.incrementAndGet());

        // Create the CostCenter
        CostCenterDTO costCenterDTO = costCenterMapper.toDto(costCenter);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCostCenterMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, costCenterDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(costCenterDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CostCenter in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchCostCenter() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        costCenter.setId(longCount.incrementAndGet());

        // Create the CostCenter
        CostCenterDTO costCenterDTO = costCenterMapper.toDto(costCenter);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCostCenterMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(costCenterDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CostCenter in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamCostCenter() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        costCenter.setId(longCount.incrementAndGet());

        // Create the CostCenter
        CostCenterDTO costCenterDTO = costCenterMapper.toDto(costCenter);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCostCenterMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(costCenterDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the CostCenter in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteCostCenter() throws Exception {
        // Initialize the database
        insertedCostCenter = costCenterRepository.saveAndFlush(costCenter);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the costCenter
        restCostCenterMockMvc
            .perform(delete(ENTITY_API_URL_ID, costCenter.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return costCenterRepository.count();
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

    protected CostCenter getPersistedCostCenter(CostCenter costCenter) {
        return costCenterRepository.findById(costCenter.getId()).orElseThrow();
    }

    protected void assertPersistedCostCenterToMatchAllProperties(CostCenter expectedCostCenter) {
        assertCostCenterAllPropertiesEquals(expectedCostCenter, getPersistedCostCenter(expectedCostCenter));
    }

    protected void assertPersistedCostCenterToMatchUpdatableProperties(CostCenter expectedCostCenter) {
        assertCostCenterAllUpdatablePropertiesEquals(expectedCostCenter, getPersistedCostCenter(expectedCostCenter));
    }
}
