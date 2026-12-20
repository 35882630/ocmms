package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.MenuItemTestSamples.*;
import static com.ocmms.cmms.domain.MenuItemTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class MenuItemTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MenuItem.class);
        MenuItem menuItem1 = getMenuItemSample1();
        MenuItem menuItem2 = new MenuItem();
        assertThat(menuItem1).isNotEqualTo(menuItem2);

        menuItem2.setId(menuItem1.getId());
        assertThat(menuItem1).isEqualTo(menuItem2);

        menuItem2 = getMenuItemSample2();
        assertThat(menuItem1).isNotEqualTo(menuItem2);
    }

    @Test
    void menuItemTest() {
        MenuItem menuItem = getMenuItemRandomSampleGenerator();
        MenuItem menuItemBack = getMenuItemRandomSampleGenerator();

        menuItem.setMenuItem(menuItemBack);
        assertThat(menuItem.getMenuItem()).isEqualTo(menuItemBack);

        menuItem.menuItem(null);
        assertThat(menuItem.getMenuItem()).isNull();
    }

    @Test
    void menuItemsTest() {
        MenuItem menuItem = getMenuItemRandomSampleGenerator();
        MenuItem menuItemBack = getMenuItemRandomSampleGenerator();

        menuItem.addMenuItems(menuItemBack);
        assertThat(menuItem.getMenuItemses()).containsOnly(menuItemBack);
        assertThat(menuItemBack.getMenuItem()).isEqualTo(menuItem);

        menuItem.removeMenuItems(menuItemBack);
        assertThat(menuItem.getMenuItemses()).doesNotContain(menuItemBack);
        assertThat(menuItemBack.getMenuItem()).isNull();

        menuItem.menuItemses(new HashSet<>(Set.of(menuItemBack)));
        assertThat(menuItem.getMenuItemses()).containsOnly(menuItemBack);
        assertThat(menuItemBack.getMenuItem()).isEqualTo(menuItem);

        menuItem.setMenuItemses(new HashSet<>());
        assertThat(menuItem.getMenuItemses()).doesNotContain(menuItemBack);
        assertThat(menuItemBack.getMenuItem()).isNull();
    }
}
