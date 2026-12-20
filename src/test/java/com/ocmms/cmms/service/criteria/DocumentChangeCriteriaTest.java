package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class DocumentChangeCriteriaTest {

    @Test
    void newDocumentChangeCriteriaHasAllFiltersNullTest() {
        var documentChangeCriteria = new DocumentChangeCriteria();
        assertThat(documentChangeCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void documentChangeCriteriaFluentMethodsCreatesFiltersTest() {
        var documentChangeCriteria = new DocumentChangeCriteria();

        setAllFilters(documentChangeCriteria);

        assertThat(documentChangeCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void documentChangeCriteriaCopyCreatesNullFilterTest() {
        var documentChangeCriteria = new DocumentChangeCriteria();
        var copy = documentChangeCriteria.copy();

        assertThat(documentChangeCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(documentChangeCriteria)
        );
    }

    @Test
    void documentChangeCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var documentChangeCriteria = new DocumentChangeCriteria();
        setAllFilters(documentChangeCriteria);

        var copy = documentChangeCriteria.copy();

        assertThat(documentChangeCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(documentChangeCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var documentChangeCriteria = new DocumentChangeCriteria();

        assertThat(documentChangeCriteria).hasToString("DocumentChangeCriteria{}");
    }

    private static void setAllFilters(DocumentChangeCriteria documentChangeCriteria) {
        documentChangeCriteria.id();
        documentChangeCriteria.changeType();
        documentChangeCriteria.changedAt();
        documentChangeCriteria.summary();
        documentChangeCriteria.changedFields();
        documentChangeCriteria.previousTitle();
        documentChangeCriteria.currentTitle();
        documentChangeCriteria.previousParentCode();
        documentChangeCriteria.currentParentCode();
        documentChangeCriteria.previousVersionNumber();
        documentChangeCriteria.currentVersionNumber();
        documentChangeCriteria.previousContentHash();
        documentChangeCriteria.currentContentHash();
        documentChangeCriteria.createdBy();
        documentChangeCriteria.createdDate();
        documentChangeCriteria.lastModifiedBy();
        documentChangeCriteria.lastModifiedDate();
        documentChangeCriteria.documentId();
        documentChangeCriteria.documentVersionId();
        documentChangeCriteria.changedById();
        documentChangeCriteria.distinct();
    }

    private static Condition<DocumentChangeCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getChangeType()) &&
                condition.apply(criteria.getChangedAt()) &&
                condition.apply(criteria.getSummary()) &&
                condition.apply(criteria.getChangedFields()) &&
                condition.apply(criteria.getPreviousTitle()) &&
                condition.apply(criteria.getCurrentTitle()) &&
                condition.apply(criteria.getPreviousParentCode()) &&
                condition.apply(criteria.getCurrentParentCode()) &&
                condition.apply(criteria.getPreviousVersionNumber()) &&
                condition.apply(criteria.getCurrentVersionNumber()) &&
                condition.apply(criteria.getPreviousContentHash()) &&
                condition.apply(criteria.getCurrentContentHash()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDocumentId()) &&
                condition.apply(criteria.getDocumentVersionId()) &&
                condition.apply(criteria.getChangedById()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<DocumentChangeCriteria> copyFiltersAre(
        DocumentChangeCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getChangeType(), copy.getChangeType()) &&
                condition.apply(criteria.getChangedAt(), copy.getChangedAt()) &&
                condition.apply(criteria.getSummary(), copy.getSummary()) &&
                condition.apply(criteria.getChangedFields(), copy.getChangedFields()) &&
                condition.apply(criteria.getPreviousTitle(), copy.getPreviousTitle()) &&
                condition.apply(criteria.getCurrentTitle(), copy.getCurrentTitle()) &&
                condition.apply(criteria.getPreviousParentCode(), copy.getPreviousParentCode()) &&
                condition.apply(criteria.getCurrentParentCode(), copy.getCurrentParentCode()) &&
                condition.apply(criteria.getPreviousVersionNumber(), copy.getPreviousVersionNumber()) &&
                condition.apply(criteria.getCurrentVersionNumber(), copy.getCurrentVersionNumber()) &&
                condition.apply(criteria.getPreviousContentHash(), copy.getPreviousContentHash()) &&
                condition.apply(criteria.getCurrentContentHash(), copy.getCurrentContentHash()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getDocumentId(), copy.getDocumentId()) &&
                condition.apply(criteria.getDocumentVersionId(), copy.getDocumentVersionId()) &&
                condition.apply(criteria.getChangedById(), copy.getChangedById()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
