package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.AbcIndicatorTestSamples.*;
import static com.ocmms.cmms.domain.EquipmentTestSamples.*;
import static com.ocmms.cmms.domain.FunctionalLocationTestSamples.*;
import static com.ocmms.cmms.domain.ObservationHazardousTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ObservationHazardousTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ObservationHazardous.class);
        ObservationHazardous observationHazardous1 = getObservationHazardousSample1();
        ObservationHazardous observationHazardous2 = new ObservationHazardous();
        assertThat(observationHazardous1).isNotEqualTo(observationHazardous2);

        observationHazardous2.setId(observationHazardous1.getId());
        assertThat(observationHazardous1).isEqualTo(observationHazardous2);

        observationHazardous2 = getObservationHazardousSample2();
        assertThat(observationHazardous1).isNotEqualTo(observationHazardous2);
    }

    @Test
    void submitterTest() {
        ObservationHazardous observationHazardous = getObservationHazardousRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        observationHazardous.setSubmitter(organizationMemberBack);
        assertThat(observationHazardous.getSubmitter()).isEqualTo(organizationMemberBack);

        observationHazardous.submitter(null);
        assertThat(observationHazardous.getSubmitter()).isNull();
    }

    @Test
    void ownerTest() {
        ObservationHazardous observationHazardous = getObservationHazardousRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        observationHazardous.setOwner(organizationMemberBack);
        assertThat(observationHazardous.getOwner()).isEqualTo(organizationMemberBack);

        observationHazardous.owner(null);
        assertThat(observationHazardous.getOwner()).isNull();
    }

    @Test
    void functionalLocationTest() {
        ObservationHazardous observationHazardous = getObservationHazardousRandomSampleGenerator();
        FunctionalLocation functionalLocationBack = getFunctionalLocationRandomSampleGenerator();

        observationHazardous.setFunctionalLocation(functionalLocationBack);
        assertThat(observationHazardous.getFunctionalLocation()).isEqualTo(functionalLocationBack);

        observationHazardous.functionalLocation(null);
        assertThat(observationHazardous.getFunctionalLocation()).isNull();
    }

    @Test
    void equipmentTest() {
        ObservationHazardous observationHazardous = getObservationHazardousRandomSampleGenerator();
        Equipment equipmentBack = getEquipmentRandomSampleGenerator();

        observationHazardous.setEquipment(equipmentBack);
        assertThat(observationHazardous.getEquipment()).isEqualTo(equipmentBack);

        observationHazardous.equipment(null);
        assertThat(observationHazardous.getEquipment()).isNull();
    }

    @Test
    void abcIndicatorTest() {
        ObservationHazardous observationHazardous = getObservationHazardousRandomSampleGenerator();
        AbcIndicator abcIndicatorBack = getAbcIndicatorRandomSampleGenerator();

        observationHazardous.setAbcIndicator(abcIndicatorBack);
        assertThat(observationHazardous.getAbcIndicator()).isEqualTo(abcIndicatorBack);

        observationHazardous.abcIndicator(null);
        assertThat(observationHazardous.getAbcIndicator()).isNull();
    }
}
