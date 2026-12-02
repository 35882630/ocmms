package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.EquipmentTestSamples.*;
import static com.ocmms.cmms.domain.FunctionalLocationTestSamples.*;
import static com.ocmms.cmms.domain.ObservationHazardousTestSamples.*;
import static com.ocmms.cmms.domain.ObservationStatusTestSamples.*;
import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.WorkTaskCategoryTestSamples.*;
import static com.ocmms.cmms.domain.WorkTaskPriorityTestSamples.*;
import static com.ocmms.cmms.domain.WorkTaskTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class WorkTaskTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(WorkTask.class);
        WorkTask workTask1 = getWorkTaskSample1();
        WorkTask workTask2 = new WorkTask();
        assertThat(workTask1).isNotEqualTo(workTask2);

        workTask2.setId(workTask1.getId());
        assertThat(workTask1).isEqualTo(workTask2);

        workTask2 = getWorkTaskSample2();
        assertThat(workTask1).isNotEqualTo(workTask2);
    }

    @Test
    void observationHazardousTest() {
        WorkTask workTask = getWorkTaskRandomSampleGenerator();
        ObservationHazardous observationHazardousBack = getObservationHazardousRandomSampleGenerator();

        workTask.setObservationHazardous(observationHazardousBack);
        assertThat(workTask.getObservationHazardous()).isEqualTo(observationHazardousBack);

        workTask.observationHazardous(null);
        assertThat(workTask.getObservationHazardous()).isNull();
    }

    @Test
    void functionalLocationTest() {
        WorkTask workTask = getWorkTaskRandomSampleGenerator();
        FunctionalLocation functionalLocationBack = getFunctionalLocationRandomSampleGenerator();

        workTask.setFunctionalLocation(functionalLocationBack);
        assertThat(workTask.getFunctionalLocation()).isEqualTo(functionalLocationBack);

        workTask.functionalLocation(null);
        assertThat(workTask.getFunctionalLocation()).isNull();
    }

    @Test
    void equipmentTest() {
        WorkTask workTask = getWorkTaskRandomSampleGenerator();
        Equipment equipmentBack = getEquipmentRandomSampleGenerator();

        workTask.setEquipment(equipmentBack);
        assertThat(workTask.getEquipment()).isEqualTo(equipmentBack);

        workTask.equipment(null);
        assertThat(workTask.getEquipment()).isNull();
    }

    @Test
    void workTaskPriorityTest() {
        WorkTask workTask = getWorkTaskRandomSampleGenerator();
        WorkTaskPriority workTaskPriorityBack = getWorkTaskPriorityRandomSampleGenerator();

        workTask.setWorkTaskPriority(workTaskPriorityBack);
        assertThat(workTask.getWorkTaskPriority()).isEqualTo(workTaskPriorityBack);

        workTask.workTaskPriority(null);
        assertThat(workTask.getWorkTaskPriority()).isNull();
    }

    @Test
    void ownerTest() {
        WorkTask workTask = getWorkTaskRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        workTask.setOwner(organizationMemberBack);
        assertThat(workTask.getOwner()).isEqualTo(organizationMemberBack);

        workTask.owner(null);
        assertThat(workTask.getOwner()).isNull();
    }

    @Test
    void observationStatusTest() {
        WorkTask workTask = getWorkTaskRandomSampleGenerator();
        ObservationStatus observationStatusBack = getObservationStatusRandomSampleGenerator();

        workTask.setObservationStatus(observationStatusBack);
        assertThat(workTask.getObservationStatus()).isEqualTo(observationStatusBack);

        workTask.observationStatus(null);
        assertThat(workTask.getObservationStatus()).isNull();
    }

    @Test
    void approverTest() {
        WorkTask workTask = getWorkTaskRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        workTask.setApprover(organizationMemberBack);
        assertThat(workTask.getApprover()).isEqualTo(organizationMemberBack);

        workTask.approver(null);
        assertThat(workTask.getApprover()).isNull();
    }

    @Test
    void workTaskCategoriesTest() {
        WorkTask workTask = getWorkTaskRandomSampleGenerator();
        WorkTaskCategory workTaskCategoryBack = getWorkTaskCategoryRandomSampleGenerator();

        workTask.addWorkTaskCategories(workTaskCategoryBack);
        assertThat(workTask.getWorkTaskCategorieses()).containsOnly(workTaskCategoryBack);

        workTask.removeWorkTaskCategories(workTaskCategoryBack);
        assertThat(workTask.getWorkTaskCategorieses()).doesNotContain(workTaskCategoryBack);

        workTask.workTaskCategorieses(new HashSet<>(Set.of(workTaskCategoryBack)));
        assertThat(workTask.getWorkTaskCategorieses()).containsOnly(workTaskCategoryBack);

        workTask.setWorkTaskCategorieses(new HashSet<>());
        assertThat(workTask.getWorkTaskCategorieses()).doesNotContain(workTaskCategoryBack);
    }
}
