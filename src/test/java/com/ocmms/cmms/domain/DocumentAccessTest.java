package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.DocumentAccessTestSamples.*;
import static com.ocmms.cmms.domain.DocumentTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DocumentAccessTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(DocumentAccess.class);
        DocumentAccess documentAccess1 = getDocumentAccessSample1();
        DocumentAccess documentAccess2 = new DocumentAccess();
        assertThat(documentAccess1).isNotEqualTo(documentAccess2);

        documentAccess2.setId(documentAccess1.getId());
        assertThat(documentAccess1).isEqualTo(documentAccess2);

        documentAccess2 = getDocumentAccessSample2();
        assertThat(documentAccess1).isNotEqualTo(documentAccess2);
    }

    @Test
    void documentTest() {
        DocumentAccess documentAccess = getDocumentAccessRandomSampleGenerator();
        Document documentBack = getDocumentRandomSampleGenerator();

        documentAccess.setDocument(documentBack);
        assertThat(documentAccess.getDocument()).isEqualTo(documentBack);

        documentAccess.document(null);
        assertThat(documentAccess.getDocument()).isNull();
    }

    @Test
    void memberTest() {
        DocumentAccess documentAccess = getDocumentAccessRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        documentAccess.setMember(organizationMemberBack);
        assertThat(documentAccess.getMember()).isEqualTo(organizationMemberBack);

        documentAccess.member(null);
        assertThat(documentAccess.getMember()).isNull();
    }

    @Test
    void grantedByTest() {
        DocumentAccess documentAccess = getDocumentAccessRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        documentAccess.setGrantedBy(organizationMemberBack);
        assertThat(documentAccess.getGrantedBy()).isEqualTo(organizationMemberBack);

        documentAccess.grantedBy(null);
        assertThat(documentAccess.getGrantedBy()).isNull();
    }
}
