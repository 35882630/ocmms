package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class TableColumnCriteriaTest {

    @Test
    void newTableColumnCriteriaHasAllFiltersNullTest() {
        var tableColumnCriteria = new TableColumnCriteria();
        assertThat(tableColumnCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void tableColumnCriteriaFluentMethodsCreatesFiltersTest() {
        var tableColumnCriteria = new TableColumnCriteria();

        setAllFilters(tableColumnCriteria);

        assertThat(tableColumnCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void tableColumnCriteriaCopyCreatesNullFilterTest() {
        var tableColumnCriteria = new TableColumnCriteria();
        var copy = tableColumnCriteria.copy();

        assertThat(tableColumnCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(tableColumnCriteria)
        );
    }

    @Test
    void tableColumnCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var tableColumnCriteria = new TableColumnCriteria();
        setAllFilters(tableColumnCriteria);

        var copy = tableColumnCriteria.copy();

        assertThat(tableColumnCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(tableColumnCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var tableColumnCriteria = new TableColumnCriteria();

        assertThat(tableColumnCriteria).hasToString("TableColumnCriteria{}");
    }

    private static void setAllFilters(TableColumnCriteria tableColumnCriteria) {
        tableColumnCriteria.id();
        tableColumnCriteria.entityRoute();
        tableColumnCriteria.tableName();
        tableColumnCriteria.fieldName();
        tableColumnCriteria.displayField();
        tableColumnCriteria.sortField();
        tableColumnCriteria.labelKey();
        tableColumnCriteria.sortable();
        tableColumnCriteria.defaultVisible();
        tableColumnCriteria.width();
        tableColumnCriteria.displayOrder();
        tableColumnCriteria.createdBy();
        tableColumnCriteria.createdDate();
        tableColumnCriteria.lastModifiedBy();
        tableColumnCriteria.lastModifiedDate();
        tableColumnCriteria.distinct();
    }

    private static Condition<TableColumnCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getEntityRoute()) &&
                condition.apply(criteria.getTableName()) &&
                condition.apply(criteria.getFieldName()) &&
                condition.apply(criteria.getDisplayField()) &&
                condition.apply(criteria.getSortField()) &&
                condition.apply(criteria.getLabelKey()) &&
                condition.apply(criteria.getSortable()) &&
                condition.apply(criteria.getDefaultVisible()) &&
                condition.apply(criteria.getWidth()) &&
                condition.apply(criteria.getDisplayOrder()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<TableColumnCriteria> copyFiltersAre(TableColumnCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getEntityRoute(), copy.getEntityRoute()) &&
                condition.apply(criteria.getTableName(), copy.getTableName()) &&
                condition.apply(criteria.getFieldName(), copy.getFieldName()) &&
                condition.apply(criteria.getDisplayField(), copy.getDisplayField()) &&
                condition.apply(criteria.getSortField(), copy.getSortField()) &&
                condition.apply(criteria.getLabelKey(), copy.getLabelKey()) &&
                condition.apply(criteria.getSortable(), copy.getSortable()) &&
                condition.apply(criteria.getDefaultVisible(), copy.getDefaultVisible()) &&
                condition.apply(criteria.getWidth(), copy.getWidth()) &&
                condition.apply(criteria.getDisplayOrder(), copy.getDisplayOrder()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
