package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class MenuItemCriteriaTest {

    @Test
    void newMenuItemCriteriaHasAllFiltersNullTest() {
        var menuItemCriteria = new MenuItemCriteria();
        assertThat(menuItemCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void menuItemCriteriaFluentMethodsCreatesFiltersTest() {
        var menuItemCriteria = new MenuItemCriteria();

        setAllFilters(menuItemCriteria);

        assertThat(menuItemCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void menuItemCriteriaCopyCreatesNullFilterTest() {
        var menuItemCriteria = new MenuItemCriteria();
        var copy = menuItemCriteria.copy();

        assertThat(menuItemCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(menuItemCriteria)
        );
    }

    @Test
    void menuItemCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var menuItemCriteria = new MenuItemCriteria();
        setAllFilters(menuItemCriteria);

        var copy = menuItemCriteria.copy();

        assertThat(menuItemCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(menuItemCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var menuItemCriteria = new MenuItemCriteria();

        assertThat(menuItemCriteria).hasToString("MenuItemCriteria{}");
    }

    private static void setAllFilters(MenuItemCriteria menuItemCriteria) {
        menuItemCriteria.id();
        menuItemCriteria.path();
        menuItemCriteria.labelKey();
        menuItemCriteria.authorities();
        menuItemCriteria.displayOrder();
        menuItemCriteria.newWindow();
        menuItemCriteria.active();
        menuItemCriteria.code();
        menuItemCriteria.createdBy();
        menuItemCriteria.createdDate();
        menuItemCriteria.lastModifiedBy();
        menuItemCriteria.lastModifiedDate();
        menuItemCriteria.menuItemId();
        menuItemCriteria.menuItemsId();
        menuItemCriteria.distinct();
    }

    private static Condition<MenuItemCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getPath()) &&
                condition.apply(criteria.getLabelKey()) &&
                condition.apply(criteria.getAuthorities()) &&
                condition.apply(criteria.getDisplayOrder()) &&
                condition.apply(criteria.getNewWindow()) &&
                condition.apply(criteria.getActive()) &&
                condition.apply(criteria.getCode()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getMenuItemId()) &&
                condition.apply(criteria.getMenuItemsId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<MenuItemCriteria> copyFiltersAre(MenuItemCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getPath(), copy.getPath()) &&
                condition.apply(criteria.getLabelKey(), copy.getLabelKey()) &&
                condition.apply(criteria.getAuthorities(), copy.getAuthorities()) &&
                condition.apply(criteria.getDisplayOrder(), copy.getDisplayOrder()) &&
                condition.apply(criteria.getNewWindow(), copy.getNewWindow()) &&
                condition.apply(criteria.getActive(), copy.getActive()) &&
                condition.apply(criteria.getCode(), copy.getCode()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getMenuItemId(), copy.getMenuItemId()) &&
                condition.apply(criteria.getMenuItemsId(), copy.getMenuItemsId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
