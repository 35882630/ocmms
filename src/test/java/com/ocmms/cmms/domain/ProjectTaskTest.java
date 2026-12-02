package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.OrganizationMemberTestSamples.*;
import static com.ocmms.cmms.domain.ProjectPlanTestSamples.*;
import static com.ocmms.cmms.domain.ProjectTaskTestSamples.*;
import static com.ocmms.cmms.domain.ProjectTaskTestSamples.*;
import static com.ocmms.cmms.domain.ProjectTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ProjectTaskTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ProjectTask.class);
        ProjectTask projectTask1 = getProjectTaskSample1();
        ProjectTask projectTask2 = new ProjectTask();
        assertThat(projectTask1).isNotEqualTo(projectTask2);

        projectTask2.setId(projectTask1.getId());
        assertThat(projectTask1).isEqualTo(projectTask2);

        projectTask2 = getProjectTaskSample2();
        assertThat(projectTask1).isNotEqualTo(projectTask2);
    }

    @Test
    void projectTest() {
        ProjectTask projectTask = getProjectTaskRandomSampleGenerator();
        Project projectBack = getProjectRandomSampleGenerator();

        projectTask.setProject(projectBack);
        assertThat(projectTask.getProject()).isEqualTo(projectBack);

        projectTask.project(null);
        assertThat(projectTask.getProject()).isNull();
    }

    @Test
    void planTest() {
        ProjectTask projectTask = getProjectTaskRandomSampleGenerator();
        ProjectPlan projectPlanBack = getProjectPlanRandomSampleGenerator();

        projectTask.setPlan(projectPlanBack);
        assertThat(projectTask.getPlan()).isEqualTo(projectPlanBack);

        projectTask.plan(null);
        assertThat(projectTask.getPlan()).isNull();
    }

    @Test
    void parentTest() {
        ProjectTask projectTask = getProjectTaskRandomSampleGenerator();
        ProjectTask projectTaskBack = getProjectTaskRandomSampleGenerator();

        projectTask.setParent(projectTaskBack);
        assertThat(projectTask.getParent()).isEqualTo(projectTaskBack);

        projectTask.parent(null);
        assertThat(projectTask.getParent()).isNull();
    }

    @Test
    void assigneeTest() {
        ProjectTask projectTask = getProjectTaskRandomSampleGenerator();
        OrganizationMember organizationMemberBack = getOrganizationMemberRandomSampleGenerator();

        projectTask.setAssignee(organizationMemberBack);
        assertThat(projectTask.getAssignee()).isEqualTo(organizationMemberBack);

        projectTask.assignee(null);
        assertThat(projectTask.getAssignee()).isNull();
    }

    @Test
    void childrenTest() {
        ProjectTask projectTask = getProjectTaskRandomSampleGenerator();
        ProjectTask projectTaskBack = getProjectTaskRandomSampleGenerator();

        projectTask.addChildren(projectTaskBack);
        assertThat(projectTask.getChildrens()).containsOnly(projectTaskBack);
        assertThat(projectTaskBack.getParent()).isEqualTo(projectTask);

        projectTask.removeChildren(projectTaskBack);
        assertThat(projectTask.getChildrens()).doesNotContain(projectTaskBack);
        assertThat(projectTaskBack.getParent()).isNull();

        projectTask.childrens(new HashSet<>(Set.of(projectTaskBack)));
        assertThat(projectTask.getChildrens()).containsOnly(projectTaskBack);
        assertThat(projectTaskBack.getParent()).isEqualTo(projectTask);

        projectTask.setChildrens(new HashSet<>());
        assertThat(projectTask.getChildrens()).doesNotContain(projectTaskBack);
        assertThat(projectTaskBack.getParent()).isNull();
    }
}
