package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.AbcIndicatorTestSamples.*;
import static com.ocmms.cmms.domain.FunctionalLocationTestSamples.*;
import static com.ocmms.cmms.domain.FunctionalLocationTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationTestSamples.*;
import static com.ocmms.cmms.domain.PlantLocationTestSamples.*;
import static com.ocmms.cmms.domain.PlantSectionTestSamples.*;
import static com.ocmms.cmms.domain.WorkTaskTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class FunctionalLocationTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(FunctionalLocation.class);
        FunctionalLocation functionalLocation1 = getFunctionalLocationSample1();
        FunctionalLocation functionalLocation2 = new FunctionalLocation();
        assertThat(functionalLocation1).isNotEqualTo(functionalLocation2);

        functionalLocation2.setId(functionalLocation1.getId());
        assertThat(functionalLocation1).isEqualTo(functionalLocation2);

        functionalLocation2 = getFunctionalLocationSample2();
        assertThat(functionalLocation1).isNotEqualTo(functionalLocation2);
    }

    @Test
    void abcIndicatorTest() {
        FunctionalLocation functionalLocation = getFunctionalLocationRandomSampleGenerator();
        AbcIndicator abcIndicatorBack = getAbcIndicatorRandomSampleGenerator();

        functionalLocation.setAbcIndicator(abcIndicatorBack);
        assertThat(functionalLocation.getAbcIndicator()).isEqualTo(abcIndicatorBack);

        functionalLocation.abcIndicator(null);
        assertThat(functionalLocation.getAbcIndicator()).isNull();
    }

    @Test
    void organizationTest() {
        FunctionalLocation functionalLocation = getFunctionalLocationRandomSampleGenerator();
        Organization organizationBack = getOrganizationRandomSampleGenerator();

        functionalLocation.setOrganization(organizationBack);
        assertThat(functionalLocation.getOrganization()).isEqualTo(organizationBack);

        functionalLocation.organization(null);
        assertThat(functionalLocation.getOrganization()).isNull();
    }

    @Test
    void plantSectionTest() {
        FunctionalLocation functionalLocation = getFunctionalLocationRandomSampleGenerator();
        PlantSection plantSectionBack = getPlantSectionRandomSampleGenerator();

        functionalLocation.setPlantSection(plantSectionBack);
        assertThat(functionalLocation.getPlantSection()).isEqualTo(plantSectionBack);

        functionalLocation.plantSection(null);
        assertThat(functionalLocation.getPlantSection()).isNull();
    }

    @Test
    void plantLocationTest() {
        FunctionalLocation functionalLocation = getFunctionalLocationRandomSampleGenerator();
        PlantLocation plantLocationBack = getPlantLocationRandomSampleGenerator();

        functionalLocation.setPlantLocation(plantLocationBack);
        assertThat(functionalLocation.getPlantLocation()).isEqualTo(plantLocationBack);

        functionalLocation.plantLocation(null);
        assertThat(functionalLocation.getPlantLocation()).isNull();
    }

    @Test
    void ownerTest() {
        FunctionalLocation functionalLocation = getFunctionalLocationRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        functionalLocation.setOwner(organizationMemberBack);
        assertThat(functionalLocation.getOwner()).isEqualTo(organizationMemberBack);

        functionalLocation.owner(null);
        assertThat(functionalLocation.getOwner()).isNull();
    }

    @Test
    void parentLocationTest() {
        FunctionalLocation functionalLocation = getFunctionalLocationRandomSampleGenerator();
        FunctionalLocation functionalLocationBack = getFunctionalLocationRandomSampleGenerator();

        functionalLocation.setParentLocation(functionalLocationBack);
        assertThat(functionalLocation.getParentLocation()).isEqualTo(functionalLocationBack);

        functionalLocation.parentLocation(null);
        assertThat(functionalLocation.getParentLocation()).isNull();
    }

    @Test
    void workTaskTest() {
        FunctionalLocation functionalLocation = getFunctionalLocationRandomSampleGenerator();
        WorkTask workTaskBack = getWorkTaskRandomSampleGenerator();

        functionalLocation.addWorkTask(workTaskBack);
        assertThat(functionalLocation.getWorkTasks()).containsOnly(workTaskBack);
        assertThat(workTaskBack.getFunctionalLocations()).containsOnly(functionalLocation);

        functionalLocation.removeWorkTask(workTaskBack);
        assertThat(functionalLocation.getWorkTasks()).doesNotContain(workTaskBack);
        assertThat(workTaskBack.getFunctionalLocations()).doesNotContain(functionalLocation);

        functionalLocation.workTasks(new HashSet<>(Set.of(workTaskBack)));
        assertThat(functionalLocation.getWorkTasks()).containsOnly(workTaskBack);
        assertThat(workTaskBack.getFunctionalLocations()).containsOnly(functionalLocation);

        functionalLocation.setWorkTasks(new HashSet<>());
        assertThat(functionalLocation.getWorkTasks()).doesNotContain(workTaskBack);
        assertThat(workTaskBack.getFunctionalLocations()).doesNotContain(functionalLocation);
    }
}
