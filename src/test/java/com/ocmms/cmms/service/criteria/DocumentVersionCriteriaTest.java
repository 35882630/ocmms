package com.ocmms.cmms.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class DocumentVersionCriteriaTest {

    @Test
    void newDocumentVersionCriteriaHasAllFiltersNullTest() {
        var documentVersionCriteria = new DocumentVersionCriteria();
        assertThat(documentVersionCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void documentVersionCriteriaFluentMethodsCreatesFiltersTest() {
        var documentVersionCriteria = new DocumentVersionCriteria();

        setAllFilters(documentVersionCriteria);

        assertThat(documentVersionCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void documentVersionCriteriaCopyCreatesNullFilterTest() {
        var documentVersionCriteria = new DocumentVersionCriteria();
        var copy = documentVersionCriteria.copy();

        assertThat(documentVersionCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(documentVersionCriteria)
        );
    }

    @Test
    void documentVersionCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var documentVersionCriteria = new DocumentVersionCriteria();
        setAllFilters(documentVersionCriteria);

        var copy = documentVersionCriteria.copy();

        assertThat(documentVersionCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(documentVersionCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var documentVersionCriteria = new DocumentVersionCriteria();

        assertThat(documentVersionCriteria).hasToString("DocumentVersionCriteria{}");
    }

    private static void setAllFilters(DocumentVersionCriteria documentVersionCriteria) {
        documentVersionCriteria.id();
        documentVersionCriteria.versionNumber();
        documentVersionCriteria.versionLabel();
        documentVersionCriteria.changeType();
        documentVersionCriteria.previousVersionNumber();
        documentVersionCriteria.originalFileName();
        documentVersionCriteria.storageKey();
        documentVersionCriteria.contentType();
        documentVersionCriteria.sizeBytes();
        documentVersionCriteria.sha256();
        documentVersionCriteria.changeSummary();
        documentVersionCriteria.createdAt();
        documentVersionCriteria.createdBy();
        documentVersionCriteria.createdDate();
        documentVersionCriteria.lastModifiedBy();
        documentVersionCriteria.lastModifiedDate();
        documentVersionCriteria.documentId();
        documentVersionCriteria.uploadedById();
        documentVersionCriteria.distinct();
    }

    private static Condition<DocumentVersionCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getVersionNumber()) &&
                condition.apply(criteria.getVersionLabel()) &&
                condition.apply(criteria.getChangeType()) &&
                condition.apply(criteria.getPreviousVersionNumber()) &&
                condition.apply(criteria.getOriginalFileName()) &&
                condition.apply(criteria.getStorageKey()) &&
                condition.apply(criteria.getContentType()) &&
                condition.apply(criteria.getSizeBytes()) &&
                condition.apply(criteria.getSha256()) &&
                condition.apply(criteria.getChangeSummary()) &&
                condition.apply(criteria.getCreatedAt()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getDocumentId()) &&
                condition.apply(criteria.getUploadedById()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<DocumentVersionCriteria> copyFiltersAre(
        DocumentVersionCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getVersionNumber(), copy.getVersionNumber()) &&
                condition.apply(criteria.getVersionLabel(), copy.getVersionLabel()) &&
                condition.apply(criteria.getChangeType(), copy.getChangeType()) &&
                condition.apply(criteria.getPreviousVersionNumber(), copy.getPreviousVersionNumber()) &&
                condition.apply(criteria.getOriginalFileName(), copy.getOriginalFileName()) &&
                condition.apply(criteria.getStorageKey(), copy.getStorageKey()) &&
                condition.apply(criteria.getContentType(), copy.getContentType()) &&
                condition.apply(criteria.getSizeBytes(), copy.getSizeBytes()) &&
                condition.apply(criteria.getSha256(), copy.getSha256()) &&
                condition.apply(criteria.getChangeSummary(), copy.getChangeSummary()) &&
                condition.apply(criteria.getCreatedAt(), copy.getCreatedAt()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getDocumentId(), copy.getDocumentId()) &&
                condition.apply(criteria.getUploadedById(), copy.getUploadedById()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
