package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.DashboardCarouselAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.DashboardCarousel;
import com.ocmms.cmms.repository.DashboardCarouselRepository;
import com.ocmms.cmms.service.dto.DashboardCarouselDTO;
import com.ocmms.cmms.service.mapper.DashboardCarouselMapper;
import jakarta.persistence.EntityManager;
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
 * Integration tests for the {@link DashboardCarouselResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class DashboardCarouselResourceIT {

    private static final Integer DEFAULT_INTERVAL_SECONDS = 1;
    private static final Integer UPDATED_INTERVAL_SECONDS = 2;
    private static final Integer SMALLER_INTERVAL_SECONDS = 1 - 1;

    private static final Integer DEFAULT_ITEM_ORDER = 1;
    private static final Integer UPDATED_ITEM_ORDER = 2;
    private static final Integer SMALLER_ITEM_ORDER = 1 - 1;

    private static final String DEFAULT_ROUTE = "AAAAAAAAAA";
    private static final String UPDATED_ROUTE = "BBBBBBBBBB";

    private static final String DEFAULT_CRON_EXPRESSION = "AAAAAAAAAA";
    private static final String UPDATED_CRON_EXPRESSION = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/dashboard-carousels";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private DashboardCarouselRepository dashboardCarouselRepository;

    @Autowired
    private DashboardCarouselMapper dashboardCarouselMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restDashboardCarouselMockMvc;

    private DashboardCarousel dashboardCarousel;

    private DashboardCarousel insertedDashboardCarousel;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DashboardCarousel createEntity() {
        return new DashboardCarousel()
            .intervalSeconds(DEFAULT_INTERVAL_SECONDS)
            .itemOrder(DEFAULT_ITEM_ORDER)
            .route(DEFAULT_ROUTE)
            .cronExpression(DEFAULT_CRON_EXPRESSION);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DashboardCarousel createUpdatedEntity() {
        return new DashboardCarousel()
            .intervalSeconds(UPDATED_INTERVAL_SECONDS)
            .itemOrder(UPDATED_ITEM_ORDER)
            .route(UPDATED_ROUTE)
            .cronExpression(UPDATED_CRON_EXPRESSION);
    }

    @BeforeEach
    void initTest() {
        dashboardCarousel = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedDashboardCarousel != null) {
            dashboardCarouselRepository.delete(insertedDashboardCarousel);
            insertedDashboardCarousel = null;
        }
    }

    @Test
    @Transactional
    void createDashboardCarousel() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the DashboardCarousel
        DashboardCarouselDTO dashboardCarouselDTO = dashboardCarouselMapper.toDto(dashboardCarousel);
        var returnedDashboardCarouselDTO = om.readValue(
            restDashboardCarouselMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(dashboardCarouselDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            DashboardCarouselDTO.class
        );

        // Validate the DashboardCarousel in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedDashboardCarousel = dashboardCarouselMapper.toEntity(returnedDashboardCarouselDTO);
        assertDashboardCarouselUpdatableFieldsEquals(returnedDashboardCarousel, getPersistedDashboardCarousel(returnedDashboardCarousel));

        insertedDashboardCarousel = returnedDashboardCarousel;
    }

    @Test
    @Transactional
    void createDashboardCarouselWithExistingId() throws Exception {
        // Create the DashboardCarousel with an existing ID
        dashboardCarousel.setId(1L);
        DashboardCarouselDTO dashboardCarouselDTO = dashboardCarouselMapper.toDto(dashboardCarousel);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restDashboardCarouselMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(dashboardCarouselDTO)))
            .andExpect(status().isBadRequest());

        // Validate the DashboardCarousel in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllDashboardCarousels() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        // Get all the dashboardCarouselList
        restDashboardCarouselMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(dashboardCarousel.getId().intValue())))
            .andExpect(jsonPath("$.[*].intervalSeconds").value(hasItem(DEFAULT_INTERVAL_SECONDS)))
            .andExpect(jsonPath("$.[*].itemOrder").value(hasItem(DEFAULT_ITEM_ORDER)))
            .andExpect(jsonPath("$.[*].route").value(hasItem(DEFAULT_ROUTE)))
            .andExpect(jsonPath("$.[*].cronExpression").value(hasItem(DEFAULT_CRON_EXPRESSION)));
    }

    @Test
    @Transactional
    void getDashboardCarousel() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        // Get the dashboardCarousel
        restDashboardCarouselMockMvc
            .perform(get(ENTITY_API_URL_ID, dashboardCarousel.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(dashboardCarousel.getId().intValue()))
            .andExpect(jsonPath("$.intervalSeconds").value(DEFAULT_INTERVAL_SECONDS))
            .andExpect(jsonPath("$.itemOrder").value(DEFAULT_ITEM_ORDER))
            .andExpect(jsonPath("$.route").value(DEFAULT_ROUTE))
            .andExpect(jsonPath("$.cronExpression").value(DEFAULT_CRON_EXPRESSION));
    }

    @Test
    @Transactional
    void getDashboardCarouselsByIdFiltering() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        Long id = dashboardCarousel.getId();

        defaultDashboardCarouselFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultDashboardCarouselFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultDashboardCarouselFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllDashboardCarouselsByIntervalSecondsIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        // Get all the dashboardCarouselList where intervalSeconds equals to
        defaultDashboardCarouselFiltering(
            "intervalSeconds.equals=" + DEFAULT_INTERVAL_SECONDS,
            "intervalSeconds.equals=" + UPDATED_INTERVAL_SECONDS
        );
    }

    @Test
    @Transactional
    void getAllDashboardCarouselsByIntervalSecondsIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        // Get all the dashboardCarouselList where intervalSeconds in
        defaultDashboardCarouselFiltering(
            "intervalSeconds.in=" + DEFAULT_INTERVAL_SECONDS + "," + UPDATED_INTERVAL_SECONDS,
            "intervalSeconds.in=" + UPDATED_INTERVAL_SECONDS
        );
    }

    @Test
    @Transactional
    void getAllDashboardCarouselsByIntervalSecondsIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        // Get all the dashboardCarouselList where intervalSeconds is not null
        defaultDashboardCarouselFiltering("intervalSeconds.specified=true", "intervalSeconds.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardCarouselsByIntervalSecondsIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        // Get all the dashboardCarouselList where intervalSeconds is greater than or equal to
        defaultDashboardCarouselFiltering(
            "intervalSeconds.greaterThanOrEqual=" + DEFAULT_INTERVAL_SECONDS,
            "intervalSeconds.greaterThanOrEqual=" + UPDATED_INTERVAL_SECONDS
        );
    }

    @Test
    @Transactional
    void getAllDashboardCarouselsByIntervalSecondsIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        // Get all the dashboardCarouselList where intervalSeconds is less than or equal to
        defaultDashboardCarouselFiltering(
            "intervalSeconds.lessThanOrEqual=" + DEFAULT_INTERVAL_SECONDS,
            "intervalSeconds.lessThanOrEqual=" + SMALLER_INTERVAL_SECONDS
        );
    }

    @Test
    @Transactional
    void getAllDashboardCarouselsByIntervalSecondsIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        // Get all the dashboardCarouselList where intervalSeconds is less than
        defaultDashboardCarouselFiltering(
            "intervalSeconds.lessThan=" + UPDATED_INTERVAL_SECONDS,
            "intervalSeconds.lessThan=" + DEFAULT_INTERVAL_SECONDS
        );
    }

    @Test
    @Transactional
    void getAllDashboardCarouselsByIntervalSecondsIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        // Get all the dashboardCarouselList where intervalSeconds is greater than
        defaultDashboardCarouselFiltering(
            "intervalSeconds.greaterThan=" + SMALLER_INTERVAL_SECONDS,
            "intervalSeconds.greaterThan=" + DEFAULT_INTERVAL_SECONDS
        );
    }

    @Test
    @Transactional
    void getAllDashboardCarouselsByItemOrderIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        // Get all the dashboardCarouselList where itemOrder equals to
        defaultDashboardCarouselFiltering("itemOrder.equals=" + DEFAULT_ITEM_ORDER, "itemOrder.equals=" + UPDATED_ITEM_ORDER);
    }

    @Test
    @Transactional
    void getAllDashboardCarouselsByItemOrderIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        // Get all the dashboardCarouselList where itemOrder in
        defaultDashboardCarouselFiltering(
            "itemOrder.in=" + DEFAULT_ITEM_ORDER + "," + UPDATED_ITEM_ORDER,
            "itemOrder.in=" + UPDATED_ITEM_ORDER
        );
    }

    @Test
    @Transactional
    void getAllDashboardCarouselsByItemOrderIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        // Get all the dashboardCarouselList where itemOrder is not null
        defaultDashboardCarouselFiltering("itemOrder.specified=true", "itemOrder.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardCarouselsByItemOrderIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        // Get all the dashboardCarouselList where itemOrder is greater than or equal to
        defaultDashboardCarouselFiltering(
            "itemOrder.greaterThanOrEqual=" + DEFAULT_ITEM_ORDER,
            "itemOrder.greaterThanOrEqual=" + UPDATED_ITEM_ORDER
        );
    }

    @Test
    @Transactional
    void getAllDashboardCarouselsByItemOrderIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        // Get all the dashboardCarouselList where itemOrder is less than or equal to
        defaultDashboardCarouselFiltering(
            "itemOrder.lessThanOrEqual=" + DEFAULT_ITEM_ORDER,
            "itemOrder.lessThanOrEqual=" + SMALLER_ITEM_ORDER
        );
    }

    @Test
    @Transactional
    void getAllDashboardCarouselsByItemOrderIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        // Get all the dashboardCarouselList where itemOrder is less than
        defaultDashboardCarouselFiltering("itemOrder.lessThan=" + UPDATED_ITEM_ORDER, "itemOrder.lessThan=" + DEFAULT_ITEM_ORDER);
    }

    @Test
    @Transactional
    void getAllDashboardCarouselsByItemOrderIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        // Get all the dashboardCarouselList where itemOrder is greater than
        defaultDashboardCarouselFiltering("itemOrder.greaterThan=" + SMALLER_ITEM_ORDER, "itemOrder.greaterThan=" + DEFAULT_ITEM_ORDER);
    }

    @Test
    @Transactional
    void getAllDashboardCarouselsByRouteIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        // Get all the dashboardCarouselList where route equals to
        defaultDashboardCarouselFiltering("route.equals=" + DEFAULT_ROUTE, "route.equals=" + UPDATED_ROUTE);
    }

    @Test
    @Transactional
    void getAllDashboardCarouselsByRouteIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        // Get all the dashboardCarouselList where route in
        defaultDashboardCarouselFiltering("route.in=" + DEFAULT_ROUTE + "," + UPDATED_ROUTE, "route.in=" + UPDATED_ROUTE);
    }

    @Test
    @Transactional
    void getAllDashboardCarouselsByRouteIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        // Get all the dashboardCarouselList where route is not null
        defaultDashboardCarouselFiltering("route.specified=true", "route.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardCarouselsByRouteContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        // Get all the dashboardCarouselList where route contains
        defaultDashboardCarouselFiltering("route.contains=" + DEFAULT_ROUTE, "route.contains=" + UPDATED_ROUTE);
    }

    @Test
    @Transactional
    void getAllDashboardCarouselsByRouteNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        // Get all the dashboardCarouselList where route does not contain
        defaultDashboardCarouselFiltering("route.doesNotContain=" + UPDATED_ROUTE, "route.doesNotContain=" + DEFAULT_ROUTE);
    }

    @Test
    @Transactional
    void getAllDashboardCarouselsByCronExpressionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        // Get all the dashboardCarouselList where cronExpression equals to
        defaultDashboardCarouselFiltering(
            "cronExpression.equals=" + DEFAULT_CRON_EXPRESSION,
            "cronExpression.equals=" + UPDATED_CRON_EXPRESSION
        );
    }

    @Test
    @Transactional
    void getAllDashboardCarouselsByCronExpressionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        // Get all the dashboardCarouselList where cronExpression in
        defaultDashboardCarouselFiltering(
            "cronExpression.in=" + DEFAULT_CRON_EXPRESSION + "," + UPDATED_CRON_EXPRESSION,
            "cronExpression.in=" + UPDATED_CRON_EXPRESSION
        );
    }

    @Test
    @Transactional
    void getAllDashboardCarouselsByCronExpressionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        // Get all the dashboardCarouselList where cronExpression is not null
        defaultDashboardCarouselFiltering("cronExpression.specified=true", "cronExpression.specified=false");
    }

    @Test
    @Transactional
    void getAllDashboardCarouselsByCronExpressionContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        // Get all the dashboardCarouselList where cronExpression contains
        defaultDashboardCarouselFiltering(
            "cronExpression.contains=" + DEFAULT_CRON_EXPRESSION,
            "cronExpression.contains=" + UPDATED_CRON_EXPRESSION
        );
    }

    @Test
    @Transactional
    void getAllDashboardCarouselsByCronExpressionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        // Get all the dashboardCarouselList where cronExpression does not contain
        defaultDashboardCarouselFiltering(
            "cronExpression.doesNotContain=" + UPDATED_CRON_EXPRESSION,
            "cronExpression.doesNotContain=" + DEFAULT_CRON_EXPRESSION
        );
    }

    private void defaultDashboardCarouselFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultDashboardCarouselShouldBeFound(shouldBeFound);
        defaultDashboardCarouselShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultDashboardCarouselShouldBeFound(String filter) throws Exception {
        restDashboardCarouselMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(dashboardCarousel.getId().intValue())))
            .andExpect(jsonPath("$.[*].intervalSeconds").value(hasItem(DEFAULT_INTERVAL_SECONDS)))
            .andExpect(jsonPath("$.[*].itemOrder").value(hasItem(DEFAULT_ITEM_ORDER)))
            .andExpect(jsonPath("$.[*].route").value(hasItem(DEFAULT_ROUTE)))
            .andExpect(jsonPath("$.[*].cronExpression").value(hasItem(DEFAULT_CRON_EXPRESSION)));

        // Check, that the count call also returns 1
        restDashboardCarouselMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultDashboardCarouselShouldNotBeFound(String filter) throws Exception {
        restDashboardCarouselMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restDashboardCarouselMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingDashboardCarousel() throws Exception {
        // Get the dashboardCarousel
        restDashboardCarouselMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingDashboardCarousel() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the dashboardCarousel
        DashboardCarousel updatedDashboardCarousel = dashboardCarouselRepository.findById(dashboardCarousel.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedDashboardCarousel are not directly saved in db
        em.detach(updatedDashboardCarousel);
        updatedDashboardCarousel
            .intervalSeconds(UPDATED_INTERVAL_SECONDS)
            .itemOrder(UPDATED_ITEM_ORDER)
            .route(UPDATED_ROUTE)
            .cronExpression(UPDATED_CRON_EXPRESSION);
        DashboardCarouselDTO dashboardCarouselDTO = dashboardCarouselMapper.toDto(updatedDashboardCarousel);

        restDashboardCarouselMockMvc
            .perform(
                put(ENTITY_API_URL_ID, dashboardCarouselDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(dashboardCarouselDTO))
            )
            .andExpect(status().isOk());

        // Validate the DashboardCarousel in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedDashboardCarouselToMatchAllProperties(updatedDashboardCarousel);
    }

    @Test
    @Transactional
    void putNonExistingDashboardCarousel() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardCarousel.setId(longCount.incrementAndGet());

        // Create the DashboardCarousel
        DashboardCarouselDTO dashboardCarouselDTO = dashboardCarouselMapper.toDto(dashboardCarousel);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDashboardCarouselMockMvc
            .perform(
                put(ENTITY_API_URL_ID, dashboardCarouselDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(dashboardCarouselDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DashboardCarousel in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchDashboardCarousel() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardCarousel.setId(longCount.incrementAndGet());

        // Create the DashboardCarousel
        DashboardCarouselDTO dashboardCarouselDTO = dashboardCarouselMapper.toDto(dashboardCarousel);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDashboardCarouselMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(dashboardCarouselDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DashboardCarousel in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamDashboardCarousel() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardCarousel.setId(longCount.incrementAndGet());

        // Create the DashboardCarousel
        DashboardCarouselDTO dashboardCarouselDTO = dashboardCarouselMapper.toDto(dashboardCarousel);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDashboardCarouselMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(dashboardCarouselDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DashboardCarousel in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateDashboardCarouselWithPatch() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the dashboardCarousel using partial update
        DashboardCarousel partialUpdatedDashboardCarousel = new DashboardCarousel();
        partialUpdatedDashboardCarousel.setId(dashboardCarousel.getId());

        partialUpdatedDashboardCarousel.cronExpression(UPDATED_CRON_EXPRESSION);

        restDashboardCarouselMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDashboardCarousel.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDashboardCarousel))
            )
            .andExpect(status().isOk());

        // Validate the DashboardCarousel in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDashboardCarouselUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedDashboardCarousel, dashboardCarousel),
            getPersistedDashboardCarousel(dashboardCarousel)
        );
    }

    @Test
    @Transactional
    void fullUpdateDashboardCarouselWithPatch() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the dashboardCarousel using partial update
        DashboardCarousel partialUpdatedDashboardCarousel = new DashboardCarousel();
        partialUpdatedDashboardCarousel.setId(dashboardCarousel.getId());

        partialUpdatedDashboardCarousel
            .intervalSeconds(UPDATED_INTERVAL_SECONDS)
            .itemOrder(UPDATED_ITEM_ORDER)
            .route(UPDATED_ROUTE)
            .cronExpression(UPDATED_CRON_EXPRESSION);

        restDashboardCarouselMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDashboardCarousel.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDashboardCarousel))
            )
            .andExpect(status().isOk());

        // Validate the DashboardCarousel in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDashboardCarouselUpdatableFieldsEquals(
            partialUpdatedDashboardCarousel,
            getPersistedDashboardCarousel(partialUpdatedDashboardCarousel)
        );
    }

    @Test
    @Transactional
    void patchNonExistingDashboardCarousel() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardCarousel.setId(longCount.incrementAndGet());

        // Create the DashboardCarousel
        DashboardCarouselDTO dashboardCarouselDTO = dashboardCarouselMapper.toDto(dashboardCarousel);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDashboardCarouselMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, dashboardCarouselDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(dashboardCarouselDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DashboardCarousel in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchDashboardCarousel() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardCarousel.setId(longCount.incrementAndGet());

        // Create the DashboardCarousel
        DashboardCarouselDTO dashboardCarouselDTO = dashboardCarouselMapper.toDto(dashboardCarousel);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDashboardCarouselMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(dashboardCarouselDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DashboardCarousel in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamDashboardCarousel() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        dashboardCarousel.setId(longCount.incrementAndGet());

        // Create the DashboardCarousel
        DashboardCarouselDTO dashboardCarouselDTO = dashboardCarouselMapper.toDto(dashboardCarousel);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDashboardCarouselMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(dashboardCarouselDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DashboardCarousel in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteDashboardCarousel() throws Exception {
        // Initialize the database
        insertedDashboardCarousel = dashboardCarouselRepository.saveAndFlush(dashboardCarousel);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the dashboardCarousel
        restDashboardCarouselMockMvc
            .perform(delete(ENTITY_API_URL_ID, dashboardCarousel.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return dashboardCarouselRepository.count();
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

    protected DashboardCarousel getPersistedDashboardCarousel(DashboardCarousel dashboardCarousel) {
        return dashboardCarouselRepository.findById(dashboardCarousel.getId()).orElseThrow();
    }

    protected void assertPersistedDashboardCarouselToMatchAllProperties(DashboardCarousel expectedDashboardCarousel) {
        assertDashboardCarouselAllPropertiesEquals(expectedDashboardCarousel, getPersistedDashboardCarousel(expectedDashboardCarousel));
    }

    protected void assertPersistedDashboardCarouselToMatchUpdatableProperties(DashboardCarousel expectedDashboardCarousel) {
        assertDashboardCarouselAllUpdatablePropertiesEquals(
            expectedDashboardCarousel,
            getPersistedDashboardCarousel(expectedDashboardCarousel)
        );
    }
}
