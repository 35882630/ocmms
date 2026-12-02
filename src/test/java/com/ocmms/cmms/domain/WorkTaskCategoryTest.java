package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.WorkTaskCategoryTestSamples.*;
import static com.ocmms.cmms.domain.WorkTaskTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class WorkTaskCategoryTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(WorkTaskCategory.class);
        WorkTaskCategory workTaskCategory1 = getWorkTaskCategorySample1();
        WorkTaskCategory workTaskCategory2 = new WorkTaskCategory();
        assertThat(workTaskCategory1).isNotEqualTo(workTaskCategory2);

        workTaskCategory2.setId(workTaskCategory1.getId());
        assertThat(workTaskCategory1).isEqualTo(workTaskCategory2);

        workTaskCategory2 = getWorkTaskCategorySample2();
        assertThat(workTaskCategory1).isNotEqualTo(workTaskCategory2);
    }

    @Test
    void workTaskTest() {
        WorkTaskCategory workTaskCategory = getWorkTaskCategoryRandomSampleGenerator();
        WorkTask workTaskBack = getWorkTaskRandomSampleGenerator();

        workTaskCategory.addWorkTask(workTaskBack);
        assertThat(workTaskCategory.getWorkTasks()).containsOnly(workTaskBack);
        assertThat(workTaskBack.getWorkTaskCategorieses()).containsOnly(workTaskCategory);

        workTaskCategory.removeWorkTask(workTaskBack);
        assertThat(workTaskCategory.getWorkTasks()).doesNotContain(workTaskBack);
        assertThat(workTaskBack.getWorkTaskCategorieses()).doesNotContain(workTaskCategory);

        workTaskCategory.workTasks(new HashSet<>(Set.of(workTaskBack)));
        assertThat(workTaskCategory.getWorkTasks()).containsOnly(workTaskBack);
        assertThat(workTaskBack.getWorkTaskCategorieses()).containsOnly(workTaskCategory);

        workTaskCategory.setWorkTasks(new HashSet<>());
        assertThat(workTaskCategory.getWorkTasks()).doesNotContain(workTaskBack);
        assertThat(workTaskBack.getWorkTaskCategorieses()).doesNotContain(workTaskCategory);
    }
}
