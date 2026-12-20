package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class MailTemplateCriteriaTest {

    @Test
    void newMailTemplateCriteriaHasAllFiltersNullTest() {
        var mailTemplateCriteria = new MailTemplateCriteria();
        assertThat(mailTemplateCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void mailTemplateCriteriaFluentMethodsCreatesFiltersTest() {
        var mailTemplateCriteria = new MailTemplateCriteria();

        setAllFilters(mailTemplateCriteria);

        assertThat(mailTemplateCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void mailTemplateCriteriaCopyCreatesNullFilterTest() {
        var mailTemplateCriteria = new MailTemplateCriteria();
        var copy = mailTemplateCriteria.copy();

        assertThat(mailTemplateCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(mailTemplateCriteria)
        );
    }

    @Test
    void mailTemplateCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var mailTemplateCriteria = new MailTemplateCriteria();
        setAllFilters(mailTemplateCriteria);

        var copy = mailTemplateCriteria.copy();

        assertThat(mailTemplateCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(mailTemplateCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var mailTemplateCriteria = new MailTemplateCriteria();

        assertThat(mailTemplateCriteria).hasToString("MailTemplateCriteria{}");
    }

    private static void setAllFilters(MailTemplateCriteria mailTemplateCriteria) {
        mailTemplateCriteria.id();
        mailTemplateCriteria.content();
        mailTemplateCriteria.title();
        mailTemplateCriteria.template();
        mailTemplateCriteria.name();
        mailTemplateCriteria.recepientAddress();
        mailTemplateCriteria.copyAddress();
        mailTemplateCriteria.createdBy();
        mailTemplateCriteria.createdDate();
        mailTemplateCriteria.lastModifiedBy();
        mailTemplateCriteria.lastModifiedDate();
        mailTemplateCriteria.reportTemplateId();
        mailTemplateCriteria.distinct();
    }

    private static Condition<MailTemplateCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getContent()) &&
                condition.apply(criteria.getTitle()) &&
                condition.apply(criteria.getTemplate()) &&
                condition.apply(criteria.getName()) &&
                condition.apply(criteria.getRecepientAddress()) &&
                condition.apply(criteria.getCopyAddress()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getReportTemplateId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<MailTemplateCriteria> copyFiltersAre(
        MailTemplateCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getContent(), copy.getContent()) &&
                condition.apply(criteria.getTitle(), copy.getTitle()) &&
                condition.apply(criteria.getTemplate(), copy.getTemplate()) &&
                condition.apply(criteria.getName(), copy.getName()) &&
                condition.apply(criteria.getRecepientAddress(), copy.getRecepientAddress()) &&
                condition.apply(criteria.getCopyAddress(), copy.getCopyAddress()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getReportTemplateId(), copy.getReportTemplateId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
