package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.VisitorRegistrationAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.AccessMember;
import com.ocmms.cmms.domain.VisitorRegistration;
import com.ocmms.cmms.repository.VisitorRegistrationRepository;
import com.ocmms.cmms.service.VisitorRegistrationService;
import com.ocmms.cmms.service.dto.VisitorRegistrationDTO;
import com.ocmms.cmms.service.mapper.VisitorRegistrationMapper;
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
 * Integration tests for the {@link VisitorRegistrationResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class VisitorRegistrationResourceIT {

    private static final String DEFAULT_VISITOR_PHONE = "AAAAAAAAAA";
    private static final String UPDATED_VISITOR_PHONE = "BBBBBBBBBB";

    private static final String DEFAULT_VISITOR_NAME = "AAAAAAAAAA";
    private static final String UPDATED_VISITOR_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_PURPOSE = "AAAAAAAAAA";
    private static final String UPDATED_PURPOSE = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/visitor-registrations";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private VisitorRegistrationRepository visitorRegistrationRepository;

    @Mock
    private VisitorRegistrationRepository visitorRegistrationRepositoryMock;

    @Autowired
    private VisitorRegistrationMapper visitorRegistrationMapper;

    @Mock
    private VisitorRegistrationService visitorRegistrationServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restVisitorRegistrationMockMvc;

    private VisitorRegistration visitorRegistration;

    private VisitorRegistration insertedVisitorRegistration;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static VisitorRegistration createEntity() {
        return new VisitorRegistration().visitorPhone(DEFAULT_VISITOR_PHONE).visitorName(DEFAULT_VISITOR_NAME).purpose(DEFAULT_PURPOSE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static VisitorRegistration createUpdatedEntity() {
        return new VisitorRegistration().visitorPhone(UPDATED_VISITOR_PHONE).visitorName(UPDATED_VISITOR_NAME).purpose(UPDATED_PURPOSE);
    }

    @BeforeEach
    void initTest() {
        visitorRegistration = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedVisitorRegistration != null) {
            visitorRegistrationRepository.delete(insertedVisitorRegistration);
            insertedVisitorRegistration = null;
        }
    }

    @Test
    @Transactional
    void createVisitorRegistration() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the VisitorRegistration
        VisitorRegistrationDTO visitorRegistrationDTO = visitorRegistrationMapper.toDto(visitorRegistration);
        var returnedVisitorRegistrationDTO = om.readValue(
            restVisitorRegistrationMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(visitorRegistrationDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            VisitorRegistrationDTO.class
        );

        // Validate the VisitorRegistration in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedVisitorRegistration = visitorRegistrationMapper.toEntity(returnedVisitorRegistrationDTO);
        assertVisitorRegistrationUpdatableFieldsEquals(
            returnedVisitorRegistration,
            getPersistedVisitorRegistration(returnedVisitorRegistration)
        );

        insertedVisitorRegistration = returnedVisitorRegistration;
    }

    @Test
    @Transactional
    void createVisitorRegistrationWithExistingId() throws Exception {
        // Create the VisitorRegistration with an existing ID
        visitorRegistration.setId(1L);
        VisitorRegistrationDTO visitorRegistrationDTO = visitorRegistrationMapper.toDto(visitorRegistration);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restVisitorRegistrationMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(visitorRegistrationDTO)))
            .andExpect(status().isBadRequest());

        // Validate the VisitorRegistration in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllVisitorRegistrations() throws Exception {
        // Initialize the database
        insertedVisitorRegistration = visitorRegistrationRepository.saveAndFlush(visitorRegistration);

        // Get all the visitorRegistrationList
        restVisitorRegistrationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(visitorRegistration.getId().intValue())))
            .andExpect(jsonPath("$.[*].visitorPhone").value(hasItem(DEFAULT_VISITOR_PHONE)))
            .andExpect(jsonPath("$.[*].visitorName").value(hasItem(DEFAULT_VISITOR_NAME)))
            .andExpect(jsonPath("$.[*].purpose").value(hasItem(DEFAULT_PURPOSE)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllVisitorRegistrationsWithEagerRelationshipsIsEnabled() throws Exception {
        when(visitorRegistrationServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restVisitorRegistrationMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(visitorRegistrationServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllVisitorRegistrationsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(visitorRegistrationServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restVisitorRegistrationMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(visitorRegistrationRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getVisitorRegistration() throws Exception {
        // Initialize the database
        insertedVisitorRegistration = visitorRegistrationRepository.saveAndFlush(visitorRegistration);

        // Get the visitorRegistration
        restVisitorRegistrationMockMvc
            .perform(get(ENTITY_API_URL_ID, visitorRegistration.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(visitorRegistration.getId().intValue()))
            .andExpect(jsonPath("$.visitorPhone").value(DEFAULT_VISITOR_PHONE))
            .andExpect(jsonPath("$.visitorName").value(DEFAULT_VISITOR_NAME))
            .andExpect(jsonPath("$.purpose").value(DEFAULT_PURPOSE));
    }

    @Test
    @Transactional
    void getVisitorRegistrationsByIdFiltering() throws Exception {
        // Initialize the database
        insertedVisitorRegistration = visitorRegistrationRepository.saveAndFlush(visitorRegistration);

        Long id = visitorRegistration.getId();

        defaultVisitorRegistrationFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultVisitorRegistrationFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultVisitorRegistrationFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllVisitorRegistrationsByVisitorPhoneIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedVisitorRegistration = visitorRegistrationRepository.saveAndFlush(visitorRegistration);

        // Get all the visitorRegistrationList where visitorPhone equals to
        defaultVisitorRegistrationFiltering("visitorPhone.equals=" + DEFAULT_VISITOR_PHONE, "visitorPhone.equals=" + UPDATED_VISITOR_PHONE);
    }

    @Test
    @Transactional
    void getAllVisitorRegistrationsByVisitorPhoneIsInShouldWork() throws Exception {
        // Initialize the database
        insertedVisitorRegistration = visitorRegistrationRepository.saveAndFlush(visitorRegistration);

        // Get all the visitorRegistrationList where visitorPhone in
        defaultVisitorRegistrationFiltering(
            "visitorPhone.in=" + DEFAULT_VISITOR_PHONE + "," + UPDATED_VISITOR_PHONE,
            "visitorPhone.in=" + UPDATED_VISITOR_PHONE
        );
    }

    @Test
    @Transactional
    void getAllVisitorRegistrationsByVisitorPhoneIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedVisitorRegistration = visitorRegistrationRepository.saveAndFlush(visitorRegistration);

        // Get all the visitorRegistrationList where visitorPhone is not null
        defaultVisitorRegistrationFiltering("visitorPhone.specified=true", "visitorPhone.specified=false");
    }

    @Test
    @Transactional
    void getAllVisitorRegistrationsByVisitorPhoneContainsSomething() throws Exception {
        // Initialize the database
        insertedVisitorRegistration = visitorRegistrationRepository.saveAndFlush(visitorRegistration);

        // Get all the visitorRegistrationList where visitorPhone contains
        defaultVisitorRegistrationFiltering(
            "visitorPhone.contains=" + DEFAULT_VISITOR_PHONE,
            "visitorPhone.contains=" + UPDATED_VISITOR_PHONE
        );
    }

    @Test
    @Transactional
    void getAllVisitorRegistrationsByVisitorPhoneNotContainsSomething() throws Exception {
        // Initialize the database
        insertedVisitorRegistration = visitorRegistrationRepository.saveAndFlush(visitorRegistration);

        // Get all the visitorRegistrationList where visitorPhone does not contain
        defaultVisitorRegistrationFiltering(
            "visitorPhone.doesNotContain=" + UPDATED_VISITOR_PHONE,
            "visitorPhone.doesNotContain=" + DEFAULT_VISITOR_PHONE
        );
    }

    @Test
    @Transactional
    void getAllVisitorRegistrationsByVisitorNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedVisitorRegistration = visitorRegistrationRepository.saveAndFlush(visitorRegistration);

        // Get all the visitorRegistrationList where visitorName equals to
        defaultVisitorRegistrationFiltering("visitorName.equals=" + DEFAULT_VISITOR_NAME, "visitorName.equals=" + UPDATED_VISITOR_NAME);
    }

    @Test
    @Transactional
    void getAllVisitorRegistrationsByVisitorNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedVisitorRegistration = visitorRegistrationRepository.saveAndFlush(visitorRegistration);

        // Get all the visitorRegistrationList where visitorName in
        defaultVisitorRegistrationFiltering(
            "visitorName.in=" + DEFAULT_VISITOR_NAME + "," + UPDATED_VISITOR_NAME,
            "visitorName.in=" + UPDATED_VISITOR_NAME
        );
    }

    @Test
    @Transactional
    void getAllVisitorRegistrationsByVisitorNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedVisitorRegistration = visitorRegistrationRepository.saveAndFlush(visitorRegistration);

        // Get all the visitorRegistrationList where visitorName is not null
        defaultVisitorRegistrationFiltering("visitorName.specified=true", "visitorName.specified=false");
    }

    @Test
    @Transactional
    void getAllVisitorRegistrationsByVisitorNameContainsSomething() throws Exception {
        // Initialize the database
        insertedVisitorRegistration = visitorRegistrationRepository.saveAndFlush(visitorRegistration);

        // Get all the visitorRegistrationList where visitorName contains
        defaultVisitorRegistrationFiltering("visitorName.contains=" + DEFAULT_VISITOR_NAME, "visitorName.contains=" + UPDATED_VISITOR_NAME);
    }

    @Test
    @Transactional
    void getAllVisitorRegistrationsByVisitorNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedVisitorRegistration = visitorRegistrationRepository.saveAndFlush(visitorRegistration);

        // Get all the visitorRegistrationList where visitorName does not contain
        defaultVisitorRegistrationFiltering(
            "visitorName.doesNotContain=" + UPDATED_VISITOR_NAME,
            "visitorName.doesNotContain=" + DEFAULT_VISITOR_NAME
        );
    }

    @Test
    @Transactional
    void getAllVisitorRegistrationsByPurposeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedVisitorRegistration = visitorRegistrationRepository.saveAndFlush(visitorRegistration);

        // Get all the visitorRegistrationList where purpose equals to
        defaultVisitorRegistrationFiltering("purpose.equals=" + DEFAULT_PURPOSE, "purpose.equals=" + UPDATED_PURPOSE);
    }

    @Test
    @Transactional
    void getAllVisitorRegistrationsByPurposeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedVisitorRegistration = visitorRegistrationRepository.saveAndFlush(visitorRegistration);

        // Get all the visitorRegistrationList where purpose in
        defaultVisitorRegistrationFiltering("purpose.in=" + DEFAULT_PURPOSE + "," + UPDATED_PURPOSE, "purpose.in=" + UPDATED_PURPOSE);
    }

    @Test
    @Transactional
    void getAllVisitorRegistrationsByPurposeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedVisitorRegistration = visitorRegistrationRepository.saveAndFlush(visitorRegistration);

        // Get all the visitorRegistrationList where purpose is not null
        defaultVisitorRegistrationFiltering("purpose.specified=true", "purpose.specified=false");
    }

    @Test
    @Transactional
    void getAllVisitorRegistrationsByPurposeContainsSomething() throws Exception {
        // Initialize the database
        insertedVisitorRegistration = visitorRegistrationRepository.saveAndFlush(visitorRegistration);

        // Get all the visitorRegistrationList where purpose contains
        defaultVisitorRegistrationFiltering("purpose.contains=" + DEFAULT_PURPOSE, "purpose.contains=" + UPDATED_PURPOSE);
    }

    @Test
    @Transactional
    void getAllVisitorRegistrationsByPurposeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedVisitorRegistration = visitorRegistrationRepository.saveAndFlush(visitorRegistration);

        // Get all the visitorRegistrationList where purpose does not contain
        defaultVisitorRegistrationFiltering("purpose.doesNotContain=" + UPDATED_PURPOSE, "purpose.doesNotContain=" + DEFAULT_PURPOSE);
    }

    @Test
    @Transactional
    void getAllVisitorRegistrationsByBaggeNumberIsEqualToSomething() throws Exception {
        AccessMember baggeNumber;
        if (TestUtil.findAll(em, AccessMember.class).isEmpty()) {
            visitorRegistrationRepository.saveAndFlush(visitorRegistration);
            baggeNumber = AccessMemberResourceIT.createEntity();
        } else {
            baggeNumber = TestUtil.findAll(em, AccessMember.class).getFirst();
        }
        em.persist(baggeNumber);
        em.flush();
        visitorRegistration.setBaggeNumber(baggeNumber);
        visitorRegistrationRepository.saveAndFlush(visitorRegistration);
        Long baggeNumberId = baggeNumber.getId();
        // Get all the visitorRegistrationList where baggeNumber equals to baggeNumberId
        defaultVisitorRegistrationShouldBeFound("baggeNumberId.equals=" + baggeNumberId);

        // Get all the visitorRegistrationList where baggeNumber equals to (baggeNumberId + 1)
        defaultVisitorRegistrationShouldNotBeFound("baggeNumberId.equals=" + (baggeNumberId + 1));
    }

    @Test
    @Transactional
    void getAllVisitorRegistrationsByHostIsEqualToSomething() throws Exception {
        AccessMember host;
        if (TestUtil.findAll(em, AccessMember.class).isEmpty()) {
            visitorRegistrationRepository.saveAndFlush(visitorRegistration);
            host = AccessMemberResourceIT.createEntity();
        } else {
            host = TestUtil.findAll(em, AccessMember.class).getFirst();
        }
        em.persist(host);
        em.flush();
        visitorRegistration.setHost(host);
        visitorRegistrationRepository.saveAndFlush(visitorRegistration);
        Long hostId = host.getId();
        // Get all the visitorRegistrationList where host equals to hostId
        defaultVisitorRegistrationShouldBeFound("hostId.equals=" + hostId);

        // Get all the visitorRegistrationList where host equals to (hostId + 1)
        defaultVisitorRegistrationShouldNotBeFound("hostId.equals=" + (hostId + 1));
    }

    private void defaultVisitorRegistrationFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultVisitorRegistrationShouldBeFound(shouldBeFound);
        defaultVisitorRegistrationShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultVisitorRegistrationShouldBeFound(String filter) throws Exception {
        restVisitorRegistrationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(visitorRegistration.getId().intValue())))
            .andExpect(jsonPath("$.[*].visitorPhone").value(hasItem(DEFAULT_VISITOR_PHONE)))
            .andExpect(jsonPath("$.[*].visitorName").value(hasItem(DEFAULT_VISITOR_NAME)))
            .andExpect(jsonPath("$.[*].purpose").value(hasItem(DEFAULT_PURPOSE)));

        // Check, that the count call also returns 1
        restVisitorRegistrationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultVisitorRegistrationShouldNotBeFound(String filter) throws Exception {
        restVisitorRegistrationMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restVisitorRegistrationMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingVisitorRegistration() throws Exception {
        // Get the visitorRegistration
        restVisitorRegistrationMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingVisitorRegistration() throws Exception {
        // Initialize the database
        insertedVisitorRegistration = visitorRegistrationRepository.saveAndFlush(visitorRegistration);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the visitorRegistration
        VisitorRegistration updatedVisitorRegistration = visitorRegistrationRepository.findById(visitorRegistration.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedVisitorRegistration are not directly saved in db
        em.detach(updatedVisitorRegistration);
        updatedVisitorRegistration.visitorPhone(UPDATED_VISITOR_PHONE).visitorName(UPDATED_VISITOR_NAME).purpose(UPDATED_PURPOSE);
        VisitorRegistrationDTO visitorRegistrationDTO = visitorRegistrationMapper.toDto(updatedVisitorRegistration);

        restVisitorRegistrationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, visitorRegistrationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(visitorRegistrationDTO))
            )
            .andExpect(status().isOk());

        // Validate the VisitorRegistration in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedVisitorRegistrationToMatchAllProperties(updatedVisitorRegistration);
    }

    @Test
    @Transactional
    void putNonExistingVisitorRegistration() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        visitorRegistration.setId(longCount.incrementAndGet());

        // Create the VisitorRegistration
        VisitorRegistrationDTO visitorRegistrationDTO = visitorRegistrationMapper.toDto(visitorRegistration);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restVisitorRegistrationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, visitorRegistrationDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(visitorRegistrationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the VisitorRegistration in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchVisitorRegistration() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        visitorRegistration.setId(longCount.incrementAndGet());

        // Create the VisitorRegistration
        VisitorRegistrationDTO visitorRegistrationDTO = visitorRegistrationMapper.toDto(visitorRegistration);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restVisitorRegistrationMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(visitorRegistrationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the VisitorRegistration in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamVisitorRegistration() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        visitorRegistration.setId(longCount.incrementAndGet());

        // Create the VisitorRegistration
        VisitorRegistrationDTO visitorRegistrationDTO = visitorRegistrationMapper.toDto(visitorRegistration);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restVisitorRegistrationMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(visitorRegistrationDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the VisitorRegistration in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateVisitorRegistrationWithPatch() throws Exception {
        // Initialize the database
        insertedVisitorRegistration = visitorRegistrationRepository.saveAndFlush(visitorRegistration);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the visitorRegistration using partial update
        VisitorRegistration partialUpdatedVisitorRegistration = new VisitorRegistration();
        partialUpdatedVisitorRegistration.setId(visitorRegistration.getId());

        partialUpdatedVisitorRegistration.visitorPhone(UPDATED_VISITOR_PHONE).purpose(UPDATED_PURPOSE);

        restVisitorRegistrationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedVisitorRegistration.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedVisitorRegistration))
            )
            .andExpect(status().isOk());

        // Validate the VisitorRegistration in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertVisitorRegistrationUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedVisitorRegistration, visitorRegistration),
            getPersistedVisitorRegistration(visitorRegistration)
        );
    }

    @Test
    @Transactional
    void fullUpdateVisitorRegistrationWithPatch() throws Exception {
        // Initialize the database
        insertedVisitorRegistration = visitorRegistrationRepository.saveAndFlush(visitorRegistration);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the visitorRegistration using partial update
        VisitorRegistration partialUpdatedVisitorRegistration = new VisitorRegistration();
        partialUpdatedVisitorRegistration.setId(visitorRegistration.getId());

        partialUpdatedVisitorRegistration.visitorPhone(UPDATED_VISITOR_PHONE).visitorName(UPDATED_VISITOR_NAME).purpose(UPDATED_PURPOSE);

        restVisitorRegistrationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedVisitorRegistration.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedVisitorRegistration))
            )
            .andExpect(status().isOk());

        // Validate the VisitorRegistration in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertVisitorRegistrationUpdatableFieldsEquals(
            partialUpdatedVisitorRegistration,
            getPersistedVisitorRegistration(partialUpdatedVisitorRegistration)
        );
    }

    @Test
    @Transactional
    void patchNonExistingVisitorRegistration() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        visitorRegistration.setId(longCount.incrementAndGet());

        // Create the VisitorRegistration
        VisitorRegistrationDTO visitorRegistrationDTO = visitorRegistrationMapper.toDto(visitorRegistration);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restVisitorRegistrationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, visitorRegistrationDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(visitorRegistrationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the VisitorRegistration in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchVisitorRegistration() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        visitorRegistration.setId(longCount.incrementAndGet());

        // Create the VisitorRegistration
        VisitorRegistrationDTO visitorRegistrationDTO = visitorRegistrationMapper.toDto(visitorRegistration);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restVisitorRegistrationMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(visitorRegistrationDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the VisitorRegistration in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamVisitorRegistration() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        visitorRegistration.setId(longCount.incrementAndGet());

        // Create the VisitorRegistration
        VisitorRegistrationDTO visitorRegistrationDTO = visitorRegistrationMapper.toDto(visitorRegistration);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restVisitorRegistrationMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(visitorRegistrationDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the VisitorRegistration in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteVisitorRegistration() throws Exception {
        // Initialize the database
        insertedVisitorRegistration = visitorRegistrationRepository.saveAndFlush(visitorRegistration);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the visitorRegistration
        restVisitorRegistrationMockMvc
            .perform(delete(ENTITY_API_URL_ID, visitorRegistration.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return visitorRegistrationRepository.count();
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

    protected VisitorRegistration getPersistedVisitorRegistration(VisitorRegistration visitorRegistration) {
        return visitorRegistrationRepository.findById(visitorRegistration.getId()).orElseThrow();
    }

    protected void assertPersistedVisitorRegistrationToMatchAllProperties(VisitorRegistration expectedVisitorRegistration) {
        assertVisitorRegistrationAllPropertiesEquals(
            expectedVisitorRegistration,
            getPersistedVisitorRegistration(expectedVisitorRegistration)
        );
    }

    protected void assertPersistedVisitorRegistrationToMatchUpdatableProperties(VisitorRegistration expectedVisitorRegistration) {
        assertVisitorRegistrationAllUpdatablePropertiesEquals(
            expectedVisitorRegistration,
            getPersistedVisitorRegistration(expectedVisitorRegistration)
        );
    }
}
