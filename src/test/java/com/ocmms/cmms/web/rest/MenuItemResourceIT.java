package com.ocmms.cmms.web.rest;

import static com.ocmms.cmms.domain.MenuItemAsserts.*;
import static com.ocmms.cmms.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.ocmms.cmms.IntegrationTest;
import com.ocmms.cmms.domain.MenuItem;
import com.ocmms.cmms.domain.MenuItem;
import com.ocmms.cmms.repository.MenuItemRepository;
import com.ocmms.cmms.service.MenuItemService;
import com.ocmms.cmms.service.dto.MenuItemDTO;
import com.ocmms.cmms.service.mapper.MenuItemMapper;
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
 * Integration tests for the {@link MenuItemResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class MenuItemResourceIT {

    private static final String DEFAULT_PATH = "AAAAAAAAAA";
    private static final String UPDATED_PATH = "BBBBBBBBBB";

    private static final String DEFAULT_LABEL_KEY = "AAAAAAAAAA";
    private static final String UPDATED_LABEL_KEY = "BBBBBBBBBB";

    private static final String DEFAULT_AUTHORITIES = "AAAAAAAAAA";
    private static final String UPDATED_AUTHORITIES = "BBBBBBBBBB";

    private static final Integer DEFAULT_DISPLAY_ORDER = 1;
    private static final Integer UPDATED_DISPLAY_ORDER = 2;
    private static final Integer SMALLER_DISPLAY_ORDER = 1 - 1;

    private static final Boolean DEFAULT_NEW_WINDOW = false;
    private static final Boolean UPDATED_NEW_WINDOW = true;

    private static final Boolean DEFAULT_ACTIVE = false;
    private static final Boolean UPDATED_ACTIVE = true;

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/menu-items";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MenuItemRepository menuItemRepository;

    @Mock
    private MenuItemRepository menuItemRepositoryMock;

    @Autowired
    private MenuItemMapper menuItemMapper;

    @Mock
    private MenuItemService menuItemServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMenuItemMockMvc;

    private MenuItem menuItem;

    private MenuItem insertedMenuItem;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MenuItem createEntity() {
        return new MenuItem()
            .path(DEFAULT_PATH)
            .labelKey(DEFAULT_LABEL_KEY)
            .authorities(DEFAULT_AUTHORITIES)
            .displayOrder(DEFAULT_DISPLAY_ORDER)
            .newWindow(DEFAULT_NEW_WINDOW)
            .active(DEFAULT_ACTIVE)
            .code(DEFAULT_CODE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MenuItem createUpdatedEntity() {
        return new MenuItem()
            .path(UPDATED_PATH)
            .labelKey(UPDATED_LABEL_KEY)
            .authorities(UPDATED_AUTHORITIES)
            .displayOrder(UPDATED_DISPLAY_ORDER)
            .newWindow(UPDATED_NEW_WINDOW)
            .active(UPDATED_ACTIVE)
            .code(UPDATED_CODE);
    }

    @BeforeEach
    void initTest() {
        menuItem = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMenuItem != null) {
            menuItemRepository.delete(insertedMenuItem);
            insertedMenuItem = null;
        }
    }

    @Test
    @Transactional
    void createMenuItem() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MenuItem
        MenuItemDTO menuItemDTO = menuItemMapper.toDto(menuItem);
        var returnedMenuItemDTO = om.readValue(
            restMenuItemMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(menuItemDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MenuItemDTO.class
        );

        // Validate the MenuItem in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMenuItem = menuItemMapper.toEntity(returnedMenuItemDTO);
        assertMenuItemUpdatableFieldsEquals(returnedMenuItem, getPersistedMenuItem(returnedMenuItem));

        insertedMenuItem = returnedMenuItem;
    }

    @Test
    @Transactional
    void createMenuItemWithExistingId() throws Exception {
        // Create the MenuItem with an existing ID
        menuItem.setId(1L);
        MenuItemDTO menuItemDTO = menuItemMapper.toDto(menuItem);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMenuItemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(menuItemDTO)))
            .andExpect(status().isBadRequest());

        // Validate the MenuItem in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllMenuItems() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList
        restMenuItemMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(menuItem.getId().intValue())))
            .andExpect(jsonPath("$.[*].path").value(hasItem(DEFAULT_PATH)))
            .andExpect(jsonPath("$.[*].labelKey").value(hasItem(DEFAULT_LABEL_KEY)))
            .andExpect(jsonPath("$.[*].authorities").value(hasItem(DEFAULT_AUTHORITIES)))
            .andExpect(jsonPath("$.[*].displayOrder").value(hasItem(DEFAULT_DISPLAY_ORDER)))
            .andExpect(jsonPath("$.[*].newWindow").value(hasItem(DEFAULT_NEW_WINDOW)))
            .andExpect(jsonPath("$.[*].active").value(hasItem(DEFAULT_ACTIVE)))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMenuItemsWithEagerRelationshipsIsEnabled() throws Exception {
        when(menuItemServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restMenuItemMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(menuItemServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMenuItemsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(menuItemServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restMenuItemMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(menuItemRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getMenuItem() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get the menuItem
        restMenuItemMockMvc
            .perform(get(ENTITY_API_URL_ID, menuItem.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(menuItem.getId().intValue()))
            .andExpect(jsonPath("$.path").value(DEFAULT_PATH))
            .andExpect(jsonPath("$.labelKey").value(DEFAULT_LABEL_KEY))
            .andExpect(jsonPath("$.authorities").value(DEFAULT_AUTHORITIES))
            .andExpect(jsonPath("$.displayOrder").value(DEFAULT_DISPLAY_ORDER))
            .andExpect(jsonPath("$.newWindow").value(DEFAULT_NEW_WINDOW))
            .andExpect(jsonPath("$.active").value(DEFAULT_ACTIVE))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE));
    }

    @Test
    @Transactional
    void getMenuItemsByIdFiltering() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        Long id = menuItem.getId();

        defaultMenuItemFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultMenuItemFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultMenuItemFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllMenuItemsByPathIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where path equals to
        defaultMenuItemFiltering("path.equals=" + DEFAULT_PATH, "path.equals=" + UPDATED_PATH);
    }

    @Test
    @Transactional
    void getAllMenuItemsByPathIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where path in
        defaultMenuItemFiltering("path.in=" + DEFAULT_PATH + "," + UPDATED_PATH, "path.in=" + UPDATED_PATH);
    }

    @Test
    @Transactional
    void getAllMenuItemsByPathIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where path is not null
        defaultMenuItemFiltering("path.specified=true", "path.specified=false");
    }

    @Test
    @Transactional
    void getAllMenuItemsByPathContainsSomething() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where path contains
        defaultMenuItemFiltering("path.contains=" + DEFAULT_PATH, "path.contains=" + UPDATED_PATH);
    }

    @Test
    @Transactional
    void getAllMenuItemsByPathNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where path does not contain
        defaultMenuItemFiltering("path.doesNotContain=" + UPDATED_PATH, "path.doesNotContain=" + DEFAULT_PATH);
    }

    @Test
    @Transactional
    void getAllMenuItemsByLabelKeyIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where labelKey equals to
        defaultMenuItemFiltering("labelKey.equals=" + DEFAULT_LABEL_KEY, "labelKey.equals=" + UPDATED_LABEL_KEY);
    }

    @Test
    @Transactional
    void getAllMenuItemsByLabelKeyIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where labelKey in
        defaultMenuItemFiltering("labelKey.in=" + DEFAULT_LABEL_KEY + "," + UPDATED_LABEL_KEY, "labelKey.in=" + UPDATED_LABEL_KEY);
    }

    @Test
    @Transactional
    void getAllMenuItemsByLabelKeyIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where labelKey is not null
        defaultMenuItemFiltering("labelKey.specified=true", "labelKey.specified=false");
    }

    @Test
    @Transactional
    void getAllMenuItemsByLabelKeyContainsSomething() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where labelKey contains
        defaultMenuItemFiltering("labelKey.contains=" + DEFAULT_LABEL_KEY, "labelKey.contains=" + UPDATED_LABEL_KEY);
    }

    @Test
    @Transactional
    void getAllMenuItemsByLabelKeyNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where labelKey does not contain
        defaultMenuItemFiltering("labelKey.doesNotContain=" + UPDATED_LABEL_KEY, "labelKey.doesNotContain=" + DEFAULT_LABEL_KEY);
    }

    @Test
    @Transactional
    void getAllMenuItemsByAuthoritiesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where authorities equals to
        defaultMenuItemFiltering("authorities.equals=" + DEFAULT_AUTHORITIES, "authorities.equals=" + UPDATED_AUTHORITIES);
    }

    @Test
    @Transactional
    void getAllMenuItemsByAuthoritiesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where authorities in
        defaultMenuItemFiltering(
            "authorities.in=" + DEFAULT_AUTHORITIES + "," + UPDATED_AUTHORITIES,
            "authorities.in=" + UPDATED_AUTHORITIES
        );
    }

    @Test
    @Transactional
    void getAllMenuItemsByAuthoritiesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where authorities is not null
        defaultMenuItemFiltering("authorities.specified=true", "authorities.specified=false");
    }

    @Test
    @Transactional
    void getAllMenuItemsByAuthoritiesContainsSomething() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where authorities contains
        defaultMenuItemFiltering("authorities.contains=" + DEFAULT_AUTHORITIES, "authorities.contains=" + UPDATED_AUTHORITIES);
    }

    @Test
    @Transactional
    void getAllMenuItemsByAuthoritiesNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where authorities does not contain
        defaultMenuItemFiltering("authorities.doesNotContain=" + UPDATED_AUTHORITIES, "authorities.doesNotContain=" + DEFAULT_AUTHORITIES);
    }

    @Test
    @Transactional
    void getAllMenuItemsByDisplayOrderIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where displayOrder equals to
        defaultMenuItemFiltering("displayOrder.equals=" + DEFAULT_DISPLAY_ORDER, "displayOrder.equals=" + UPDATED_DISPLAY_ORDER);
    }

    @Test
    @Transactional
    void getAllMenuItemsByDisplayOrderIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where displayOrder in
        defaultMenuItemFiltering(
            "displayOrder.in=" + DEFAULT_DISPLAY_ORDER + "," + UPDATED_DISPLAY_ORDER,
            "displayOrder.in=" + UPDATED_DISPLAY_ORDER
        );
    }

    @Test
    @Transactional
    void getAllMenuItemsByDisplayOrderIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where displayOrder is not null
        defaultMenuItemFiltering("displayOrder.specified=true", "displayOrder.specified=false");
    }

    @Test
    @Transactional
    void getAllMenuItemsByDisplayOrderIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where displayOrder is greater than or equal to
        defaultMenuItemFiltering(
            "displayOrder.greaterThanOrEqual=" + DEFAULT_DISPLAY_ORDER,
            "displayOrder.greaterThanOrEqual=" + UPDATED_DISPLAY_ORDER
        );
    }

    @Test
    @Transactional
    void getAllMenuItemsByDisplayOrderIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where displayOrder is less than or equal to
        defaultMenuItemFiltering(
            "displayOrder.lessThanOrEqual=" + DEFAULT_DISPLAY_ORDER,
            "displayOrder.lessThanOrEqual=" + SMALLER_DISPLAY_ORDER
        );
    }

    @Test
    @Transactional
    void getAllMenuItemsByDisplayOrderIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where displayOrder is less than
        defaultMenuItemFiltering("displayOrder.lessThan=" + UPDATED_DISPLAY_ORDER, "displayOrder.lessThan=" + DEFAULT_DISPLAY_ORDER);
    }

    @Test
    @Transactional
    void getAllMenuItemsByDisplayOrderIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where displayOrder is greater than
        defaultMenuItemFiltering("displayOrder.greaterThan=" + SMALLER_DISPLAY_ORDER, "displayOrder.greaterThan=" + DEFAULT_DISPLAY_ORDER);
    }

    @Test
    @Transactional
    void getAllMenuItemsByNewWindowIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where newWindow equals to
        defaultMenuItemFiltering("newWindow.equals=" + DEFAULT_NEW_WINDOW, "newWindow.equals=" + UPDATED_NEW_WINDOW);
    }

    @Test
    @Transactional
    void getAllMenuItemsByNewWindowIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where newWindow in
        defaultMenuItemFiltering("newWindow.in=" + DEFAULT_NEW_WINDOW + "," + UPDATED_NEW_WINDOW, "newWindow.in=" + UPDATED_NEW_WINDOW);
    }

    @Test
    @Transactional
    void getAllMenuItemsByNewWindowIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where newWindow is not null
        defaultMenuItemFiltering("newWindow.specified=true", "newWindow.specified=false");
    }

    @Test
    @Transactional
    void getAllMenuItemsByActiveIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where active equals to
        defaultMenuItemFiltering("active.equals=" + DEFAULT_ACTIVE, "active.equals=" + UPDATED_ACTIVE);
    }

    @Test
    @Transactional
    void getAllMenuItemsByActiveIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where active in
        defaultMenuItemFiltering("active.in=" + DEFAULT_ACTIVE + "," + UPDATED_ACTIVE, "active.in=" + UPDATED_ACTIVE);
    }

    @Test
    @Transactional
    void getAllMenuItemsByActiveIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where active is not null
        defaultMenuItemFiltering("active.specified=true", "active.specified=false");
    }

    @Test
    @Transactional
    void getAllMenuItemsByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where code equals to
        defaultMenuItemFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllMenuItemsByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where code in
        defaultMenuItemFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllMenuItemsByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where code is not null
        defaultMenuItemFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllMenuItemsByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where code contains
        defaultMenuItemFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllMenuItemsByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        // Get all the menuItemList where code does not contain
        defaultMenuItemFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllMenuItemsByMenuItemIsEqualToSomething() throws Exception {
        MenuItem menuItem;
        if (TestUtil.findAll(em, MenuItem.class).isEmpty()) {
            menuItemRepository.saveAndFlush(menuItem);
            menuItem = MenuItemResourceIT.createEntity();
        } else {
            menuItem = TestUtil.findAll(em, MenuItem.class).getFirst();
        }
        em.persist(menuItem);
        em.flush();
        menuItem.setMenuItem(menuItem);
        menuItemRepository.saveAndFlush(menuItem);
        Long menuItemId = menuItem.getId();
        // Get all the menuItemList where menuItem equals to menuItemId
        defaultMenuItemShouldBeFound("menuItemId.equals=" + menuItemId);

        // Get all the menuItemList where menuItem equals to (menuItemId + 1)
        defaultMenuItemShouldNotBeFound("menuItemId.equals=" + (menuItemId + 1));
    }

    private void defaultMenuItemFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultMenuItemShouldBeFound(shouldBeFound);
        defaultMenuItemShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultMenuItemShouldBeFound(String filter) throws Exception {
        restMenuItemMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(menuItem.getId().intValue())))
            .andExpect(jsonPath("$.[*].path").value(hasItem(DEFAULT_PATH)))
            .andExpect(jsonPath("$.[*].labelKey").value(hasItem(DEFAULT_LABEL_KEY)))
            .andExpect(jsonPath("$.[*].authorities").value(hasItem(DEFAULT_AUTHORITIES)))
            .andExpect(jsonPath("$.[*].displayOrder").value(hasItem(DEFAULT_DISPLAY_ORDER)))
            .andExpect(jsonPath("$.[*].newWindow").value(hasItem(DEFAULT_NEW_WINDOW)))
            .andExpect(jsonPath("$.[*].active").value(hasItem(DEFAULT_ACTIVE)))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)));

        // Check, that the count call also returns 1
        restMenuItemMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultMenuItemShouldNotBeFound(String filter) throws Exception {
        restMenuItemMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restMenuItemMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingMenuItem() throws Exception {
        // Get the menuItem
        restMenuItemMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMenuItem() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the menuItem
        MenuItem updatedMenuItem = menuItemRepository.findById(menuItem.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedMenuItem are not directly saved in db
        em.detach(updatedMenuItem);
        updatedMenuItem
            .path(UPDATED_PATH)
            .labelKey(UPDATED_LABEL_KEY)
            .authorities(UPDATED_AUTHORITIES)
            .displayOrder(UPDATED_DISPLAY_ORDER)
            .newWindow(UPDATED_NEW_WINDOW)
            .active(UPDATED_ACTIVE)
            .code(UPDATED_CODE);
        MenuItemDTO menuItemDTO = menuItemMapper.toDto(updatedMenuItem);

        restMenuItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, menuItemDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(menuItemDTO))
            )
            .andExpect(status().isOk());

        // Validate the MenuItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMenuItemToMatchAllProperties(updatedMenuItem);
    }

    @Test
    @Transactional
    void putNonExistingMenuItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        menuItem.setId(longCount.incrementAndGet());

        // Create the MenuItem
        MenuItemDTO menuItemDTO = menuItemMapper.toDto(menuItem);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMenuItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, menuItemDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(menuItemDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MenuItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMenuItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        menuItem.setId(longCount.incrementAndGet());

        // Create the MenuItem
        MenuItemDTO menuItemDTO = menuItemMapper.toDto(menuItem);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMenuItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(menuItemDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MenuItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMenuItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        menuItem.setId(longCount.incrementAndGet());

        // Create the MenuItem
        MenuItemDTO menuItemDTO = menuItemMapper.toDto(menuItem);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMenuItemMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(menuItemDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MenuItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMenuItemWithPatch() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the menuItem using partial update
        MenuItem partialUpdatedMenuItem = new MenuItem();
        partialUpdatedMenuItem.setId(menuItem.getId());

        partialUpdatedMenuItem
            .path(UPDATED_PATH)
            .authorities(UPDATED_AUTHORITIES)
            .displayOrder(UPDATED_DISPLAY_ORDER)
            .active(UPDATED_ACTIVE);

        restMenuItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMenuItem.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMenuItem))
            )
            .andExpect(status().isOk());

        // Validate the MenuItem in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMenuItemUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedMenuItem, menuItem), getPersistedMenuItem(menuItem));
    }

    @Test
    @Transactional
    void fullUpdateMenuItemWithPatch() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the menuItem using partial update
        MenuItem partialUpdatedMenuItem = new MenuItem();
        partialUpdatedMenuItem.setId(menuItem.getId());

        partialUpdatedMenuItem
            .path(UPDATED_PATH)
            .labelKey(UPDATED_LABEL_KEY)
            .authorities(UPDATED_AUTHORITIES)
            .displayOrder(UPDATED_DISPLAY_ORDER)
            .newWindow(UPDATED_NEW_WINDOW)
            .active(UPDATED_ACTIVE)
            .code(UPDATED_CODE);

        restMenuItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMenuItem.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMenuItem))
            )
            .andExpect(status().isOk());

        // Validate the MenuItem in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMenuItemUpdatableFieldsEquals(partialUpdatedMenuItem, getPersistedMenuItem(partialUpdatedMenuItem));
    }

    @Test
    @Transactional
    void patchNonExistingMenuItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        menuItem.setId(longCount.incrementAndGet());

        // Create the MenuItem
        MenuItemDTO menuItemDTO = menuItemMapper.toDto(menuItem);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMenuItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, menuItemDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(menuItemDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MenuItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMenuItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        menuItem.setId(longCount.incrementAndGet());

        // Create the MenuItem
        MenuItemDTO menuItemDTO = menuItemMapper.toDto(menuItem);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMenuItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(menuItemDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MenuItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMenuItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        menuItem.setId(longCount.incrementAndGet());

        // Create the MenuItem
        MenuItemDTO menuItemDTO = menuItemMapper.toDto(menuItem);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMenuItemMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(menuItemDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MenuItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMenuItem() throws Exception {
        // Initialize the database
        insertedMenuItem = menuItemRepository.saveAndFlush(menuItem);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the menuItem
        restMenuItemMockMvc
            .perform(delete(ENTITY_API_URL_ID, menuItem.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return menuItemRepository.count();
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

    protected MenuItem getPersistedMenuItem(MenuItem menuItem) {
        return menuItemRepository.findById(menuItem.getId()).orElseThrow();
    }

    protected void assertPersistedMenuItemToMatchAllProperties(MenuItem expectedMenuItem) {
        assertMenuItemAllPropertiesEquals(expectedMenuItem, getPersistedMenuItem(expectedMenuItem));
    }

    protected void assertPersistedMenuItemToMatchUpdatableProperties(MenuItem expectedMenuItem) {
        assertMenuItemAllUpdatablePropertiesEquals(expectedMenuItem, getPersistedMenuItem(expectedMenuItem));
    }
}
