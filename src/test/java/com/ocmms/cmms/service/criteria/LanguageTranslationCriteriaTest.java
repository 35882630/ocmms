package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class LanguageTranslationCriteriaTest {

    @Test
    void newLanguageTranslationCriteriaHasAllFiltersNullTest() {
        var languageTranslationCriteria = new LanguageTranslationCriteria();
        assertThat(languageTranslationCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void languageTranslationCriteriaFluentMethodsCreatesFiltersTest() {
        var languageTranslationCriteria = new LanguageTranslationCriteria();

        setAllFilters(languageTranslationCriteria);

        assertThat(languageTranslationCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void languageTranslationCriteriaCopyCreatesNullFilterTest() {
        var languageTranslationCriteria = new LanguageTranslationCriteria();
        var copy = languageTranslationCriteria.copy();

        assertThat(languageTranslationCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(languageTranslationCriteria)
        );
    }

    @Test
    void languageTranslationCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var languageTranslationCriteria = new LanguageTranslationCriteria();
        setAllFilters(languageTranslationCriteria);

        var copy = languageTranslationCriteria.copy();

        assertThat(languageTranslationCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(languageTranslationCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var languageTranslationCriteria = new LanguageTranslationCriteria();

        assertThat(languageTranslationCriteria).hasToString("LanguageTranslationCriteria{}");
    }

    private static void setAllFilters(LanguageTranslationCriteria languageTranslationCriteria) {
        languageTranslationCriteria.id();
        languageTranslationCriteria.ket();
        languageTranslationCriteria.key();
        languageTranslationCriteria.zh();
        languageTranslationCriteria.en();
        languageTranslationCriteria.createdBy();
        languageTranslationCriteria.createdDate();
        languageTranslationCriteria.lastModifiedBy();
        languageTranslationCriteria.lastModifiedDate();
        languageTranslationCriteria.distinct();
    }

    private static Condition<LanguageTranslationCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getKet()) &&
                condition.apply(criteria.getKey()) &&
                condition.apply(criteria.getZh()) &&
                condition.apply(criteria.getEn()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<LanguageTranslationCriteria> copyFiltersAre(
        LanguageTranslationCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getKet(), copy.getKet()) &&
                condition.apply(criteria.getKey(), copy.getKey()) &&
                condition.apply(criteria.getZh(), copy.getZh()) &&
                condition.apply(criteria.getEn(), copy.getEn()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
