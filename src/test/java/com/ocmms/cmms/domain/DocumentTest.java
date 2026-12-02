package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.DocumentTestSamples.*;
import static com.ocmms.cmms.domain.DocumentTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.WorkPermitTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class DocumentTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Document.class);
        Document document1 = getDocumentSample1();
        Document document2 = new Document();
        assertThat(document1).isNotEqualTo(document2);

        document2.setId(document1.getId());
        assertThat(document1).isEqualTo(document2);

        document2 = getDocumentSample2();
        assertThat(document1).isNotEqualTo(document2);
    }

    @Test
    void parentTest() {
        Document document = getDocumentRandomSampleGenerator();
        Document documentBack = getDocumentRandomSampleGenerator();

        document.setParent(documentBack);
        assertThat(document.getParent()).isEqualTo(documentBack);

        document.parent(null);
        assertThat(document.getParent()).isNull();
    }

    @Test
    void ownerTest() {
        Document document = getDocumentRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        document.setOwner(organizationMemberBack);
        assertThat(document.getOwner()).isEqualTo(organizationMemberBack);

        document.owner(null);
        assertThat(document.getOwner()).isNull();
    }

    @Test
    void childrenTest() {
        Document document = getDocumentRandomSampleGenerator();
        Document documentBack = getDocumentRandomSampleGenerator();

        document.addChildren(documentBack);
        assertThat(document.getChildrens()).containsOnly(documentBack);
        assertThat(documentBack.getParent()).isEqualTo(document);

        document.removeChildren(documentBack);
        assertThat(document.getChildrens()).doesNotContain(documentBack);
        assertThat(documentBack.getParent()).isNull();

        document.childrens(new HashSet<>(Set.of(documentBack)));
        assertThat(document.getChildrens()).containsOnly(documentBack);
        assertThat(documentBack.getParent()).isEqualTo(document);

        document.setChildrens(new HashSet<>());
        assertThat(document.getChildrens()).doesNotContain(documentBack);
        assertThat(documentBack.getParent()).isNull();
    }

    @Test
    void workPermitTest() {
        Document document = getDocumentRandomSampleGenerator();
        WorkPermit workPermitBack = getWorkPermitRandomSampleGenerator();

        document.addWorkPermit(workPermitBack);
        assertThat(document.getWorkPermits()).containsOnly(workPermitBack);
        assertThat(workPermitBack.getSupportingDocumentses()).containsOnly(document);

        document.removeWorkPermit(workPermitBack);
        assertThat(document.getWorkPermits()).doesNotContain(workPermitBack);
        assertThat(workPermitBack.getSupportingDocumentses()).doesNotContain(document);

        document.workPermits(new HashSet<>(Set.of(workPermitBack)));
        assertThat(document.getWorkPermits()).containsOnly(workPermitBack);
        assertThat(workPermitBack.getSupportingDocumentses()).containsOnly(document);

        document.setWorkPermits(new HashSet<>());
        assertThat(document.getWorkPermits()).doesNotContain(workPermitBack);
        assertThat(workPermitBack.getSupportingDocumentses()).doesNotContain(document);
    }
}
