package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.DocumentChangeTestSamples.*;
import static com.ocmms.cmms.domain.DocumentTestSamples.*;
import static com.ocmms.cmms.domain.DocumentVersionTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DocumentChangeTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(DocumentChange.class);
        DocumentChange documentChange1 = getDocumentChangeSample1();
        DocumentChange documentChange2 = new DocumentChange();
        assertThat(documentChange1).isNotEqualTo(documentChange2);

        documentChange2.setId(documentChange1.getId());
        assertThat(documentChange1).isEqualTo(documentChange2);

        documentChange2 = getDocumentChangeSample2();
        assertThat(documentChange1).isNotEqualTo(documentChange2);
    }

    @Test
    void documentTest() {
        DocumentChange documentChange = getDocumentChangeRandomSampleGenerator();
        Document documentBack = getDocumentRandomSampleGenerator();

        documentChange.setDocument(documentBack);
        assertThat(documentChange.getDocument()).isEqualTo(documentBack);

        documentChange.document(null);
        assertThat(documentChange.getDocument()).isNull();
    }

    @Test
    void documentVersionTest() {
        DocumentChange documentChange = getDocumentChangeRandomSampleGenerator();
        DocumentVersion documentVersionBack = getDocumentVersionRandomSampleGenerator();

        documentChange.setDocumentVersion(documentVersionBack);
        assertThat(documentChange.getDocumentVersion()).isEqualTo(documentVersionBack);

        documentChange.documentVersion(null);
        assertThat(documentChange.getDocumentVersion()).isNull();
    }

    @Test
    void changedByTest() {
        DocumentChange documentChange = getDocumentChangeRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        documentChange.setChangedBy(organizationMemberBack);
        assertThat(documentChange.getChangedBy()).isEqualTo(organizationMemberBack);

        documentChange.changedBy(null);
        assertThat(documentChange.getChangedBy()).isNull();
    }
}
