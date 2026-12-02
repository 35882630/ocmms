package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.ConfinedSpacePermitTestSamples.*;
import static com.ocmms.cmms.domain.DocumentTestSamples.*;
import static com.ocmms.cmms.domain.ElectricalWorkPermitTestSamples.*;
import static com.ocmms.cmms.domain.EquipmentTestSamples.*;
import static com.ocmms.cmms.domain.ExcavationPermitTestSamples.*;
import static com.ocmms.cmms.domain.FunctionalLocationTestSamples.*;
import static com.ocmms.cmms.domain.HotWorkPermitTestSamples.*;
import static com.ocmms.cmms.domain.LiftingWorkPermitTestSamples.*;
import static com.ocmms.cmms.domain.LowTemperatureWorkPermitTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.RadiationWorkPermitTestSamples.*;
import static com.ocmms.cmms.domain.WorkAtHeightPermitTestSamples.*;
import static com.ocmms.cmms.domain.WorkPermitTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class WorkPermitTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(WorkPermit.class);
        WorkPermit workPermit1 = getWorkPermitSample1();
        WorkPermit workPermit2 = new WorkPermit();
        assertThat(workPermit1).isNotEqualTo(workPermit2);

        workPermit2.setId(workPermit1.getId());
        assertThat(workPermit1).isEqualTo(workPermit2);

        workPermit2 = getWorkPermitSample2();
        assertThat(workPermit1).isNotEqualTo(workPermit2);
    }

    @Test
    void requesterTest() {
        WorkPermit workPermit = getWorkPermitRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        workPermit.setRequester(organizationMemberBack);
        assertThat(workPermit.getRequester()).isEqualTo(organizationMemberBack);

        workPermit.requester(null);
        assertThat(workPermit.getRequester()).isNull();
    }

    @Test
    void functionalLocationTest() {
        WorkPermit workPermit = getWorkPermitRandomSampleGenerator();
        FunctionalLocation functionalLocationBack = getFunctionalLocationRandomSampleGenerator();

        workPermit.setFunctionalLocation(functionalLocationBack);
        assertThat(workPermit.getFunctionalLocation()).isEqualTo(functionalLocationBack);

        workPermit.functionalLocation(null);
        assertThat(workPermit.getFunctionalLocation()).isNull();
    }

    @Test
    void equipmentTest() {
        WorkPermit workPermit = getWorkPermitRandomSampleGenerator();
        Equipment equipmentBack = getEquipmentRandomSampleGenerator();

        workPermit.setEquipment(equipmentBack);
        assertThat(workPermit.getEquipment()).isEqualTo(equipmentBack);

        workPermit.equipment(null);
        assertThat(workPermit.getEquipment()).isNull();
    }

    @Test
    void supportingDocumentsTest() {
        WorkPermit workPermit = getWorkPermitRandomSampleGenerator();
        Document documentBack = getDocumentRandomSampleGenerator();

        workPermit.addSupportingDocuments(documentBack);
        assertThat(workPermit.getSupportingDocumentses()).containsOnly(documentBack);

        workPermit.removeSupportingDocuments(documentBack);
        assertThat(workPermit.getSupportingDocumentses()).doesNotContain(documentBack);

        workPermit.supportingDocumentses(new HashSet<>(Set.of(documentBack)));
        assertThat(workPermit.getSupportingDocumentses()).containsOnly(documentBack);

        workPermit.setSupportingDocumentses(new HashSet<>());
        assertThat(workPermit.getSupportingDocumentses()).doesNotContain(documentBack);
    }

    @Test
    void hotWorkPermitTest() {
        WorkPermit workPermit = getWorkPermitRandomSampleGenerator();
        HotWorkPermit hotWorkPermitBack = getHotWorkPermitRandomSampleGenerator();

        workPermit.setHotWorkPermit(hotWorkPermitBack);
        assertThat(workPermit.getHotWorkPermit()).isEqualTo(hotWorkPermitBack);
        assertThat(hotWorkPermitBack.getWorkPermit()).isEqualTo(workPermit);

        workPermit.hotWorkPermit(null);
        assertThat(workPermit.getHotWorkPermit()).isNull();
        assertThat(hotWorkPermitBack.getWorkPermit()).isNull();
    }

    @Test
    void confinedSpacePermitTest() {
        WorkPermit workPermit = getWorkPermitRandomSampleGenerator();
        ConfinedSpacePermit confinedSpacePermitBack = getConfinedSpacePermitRandomSampleGenerator();

        workPermit.setConfinedSpacePermit(confinedSpacePermitBack);
        assertThat(workPermit.getConfinedSpacePermit()).isEqualTo(confinedSpacePermitBack);
        assertThat(confinedSpacePermitBack.getWorkPermit()).isEqualTo(workPermit);

        workPermit.confinedSpacePermit(null);
        assertThat(workPermit.getConfinedSpacePermit()).isNull();
        assertThat(confinedSpacePermitBack.getWorkPermit()).isNull();
    }

    @Test
    void workAtHeightPermitTest() {
        WorkPermit workPermit = getWorkPermitRandomSampleGenerator();
        WorkAtHeightPermit workAtHeightPermitBack = getWorkAtHeightPermitRandomSampleGenerator();

        workPermit.setWorkAtHeightPermit(workAtHeightPermitBack);
        assertThat(workPermit.getWorkAtHeightPermit()).isEqualTo(workAtHeightPermitBack);
        assertThat(workAtHeightPermitBack.getWorkPermit()).isEqualTo(workPermit);

        workPermit.workAtHeightPermit(null);
        assertThat(workPermit.getWorkAtHeightPermit()).isNull();
        assertThat(workAtHeightPermitBack.getWorkPermit()).isNull();
    }

    @Test
    void electricalWorkPermitTest() {
        WorkPermit workPermit = getWorkPermitRandomSampleGenerator();
        ElectricalWorkPermit electricalWorkPermitBack = getElectricalWorkPermitRandomSampleGenerator();

        workPermit.setElectricalWorkPermit(electricalWorkPermitBack);
        assertThat(workPermit.getElectricalWorkPermit()).isEqualTo(electricalWorkPermitBack);
        assertThat(electricalWorkPermitBack.getWorkPermit()).isEqualTo(workPermit);

        workPermit.electricalWorkPermit(null);
        assertThat(workPermit.getElectricalWorkPermit()).isNull();
        assertThat(electricalWorkPermitBack.getWorkPermit()).isNull();
    }

    @Test
    void excavationPermitTest() {
        WorkPermit workPermit = getWorkPermitRandomSampleGenerator();
        ExcavationPermit excavationPermitBack = getExcavationPermitRandomSampleGenerator();

        workPermit.setExcavationPermit(excavationPermitBack);
        assertThat(workPermit.getExcavationPermit()).isEqualTo(excavationPermitBack);
        assertThat(excavationPermitBack.getWorkPermit()).isEqualTo(workPermit);

        workPermit.excavationPermit(null);
        assertThat(workPermit.getExcavationPermit()).isNull();
        assertThat(excavationPermitBack.getWorkPermit()).isNull();
    }

    @Test
    void lowTemperatureWorkPermitTest() {
        WorkPermit workPermit = getWorkPermitRandomSampleGenerator();
        LowTemperatureWorkPermit lowTemperatureWorkPermitBack = getLowTemperatureWorkPermitRandomSampleGenerator();

        workPermit.setLowTemperatureWorkPermit(lowTemperatureWorkPermitBack);
        assertThat(workPermit.getLowTemperatureWorkPermit()).isEqualTo(lowTemperatureWorkPermitBack);
        assertThat(lowTemperatureWorkPermitBack.getWorkPermit()).isEqualTo(workPermit);

        workPermit.lowTemperatureWorkPermit(null);
        assertThat(workPermit.getLowTemperatureWorkPermit()).isNull();
        assertThat(lowTemperatureWorkPermitBack.getWorkPermit()).isNull();
    }

    @Test
    void radiationWorkPermitTest() {
        WorkPermit workPermit = getWorkPermitRandomSampleGenerator();
        RadiationWorkPermit radiationWorkPermitBack = getRadiationWorkPermitRandomSampleGenerator();

        workPermit.setRadiationWorkPermit(radiationWorkPermitBack);
        assertThat(workPermit.getRadiationWorkPermit()).isEqualTo(radiationWorkPermitBack);
        assertThat(radiationWorkPermitBack.getWorkPermit()).isEqualTo(workPermit);

        workPermit.radiationWorkPermit(null);
        assertThat(workPermit.getRadiationWorkPermit()).isNull();
        assertThat(radiationWorkPermitBack.getWorkPermit()).isNull();
    }

    @Test
    void liftingWorkPermitTest() {
        WorkPermit workPermit = getWorkPermitRandomSampleGenerator();
        LiftingWorkPermit liftingWorkPermitBack = getLiftingWorkPermitRandomSampleGenerator();

        workPermit.setLiftingWorkPermit(liftingWorkPermitBack);
        assertThat(workPermit.getLiftingWorkPermit()).isEqualTo(liftingWorkPermitBack);
        assertThat(liftingWorkPermitBack.getWorkPermit()).isEqualTo(workPermit);

        workPermit.liftingWorkPermit(null);
        assertThat(workPermit.getLiftingWorkPermit()).isNull();
        assertThat(liftingWorkPermitBack.getWorkPermit()).isNull();
    }
}
