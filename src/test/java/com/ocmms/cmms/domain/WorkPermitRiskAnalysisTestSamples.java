package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class WorkPermitRiskAnalysisTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static WorkPermitRiskAnalysis getWorkPermitRiskAnalysisSample1() {
        return new WorkPermitRiskAnalysis()
            .id(1L)
            .riskNumber(1)
            .hazard("hazard1")
            .potentialConsequence("potentialConsequence1")
            .controlMeasures("controlMeasures1")
            .responsiblePerson("responsiblePerson1")
            .createdBy("createdBy1")
            .lastModifiedBy("lastModifiedBy1");
    }

    public static WorkPermitRiskAnalysis getWorkPermitRiskAnalysisSample2() {
        return new WorkPermitRiskAnalysis()
            .id(2L)
            .riskNumber(2)
            .hazard("hazard2")
            .potentialConsequence("potentialConsequence2")
            .controlMeasures("controlMeasures2")
            .responsiblePerson("responsiblePerson2")
            .createdBy("createdBy2")
            .lastModifiedBy("lastModifiedBy2");
    }

    public static WorkPermitRiskAnalysis getWorkPermitRiskAnalysisRandomSampleGenerator() {
        return new WorkPermitRiskAnalysis()
            .id(longCount.incrementAndGet())
            .riskNumber(intCount.incrementAndGet())
            .hazard(UUID.randomUUID().toString())
            .potentialConsequence(UUID.randomUUID().toString())
            .controlMeasures(UUID.randomUUID().toString())
            .responsiblePerson(UUID.randomUUID().toString())
            .createdBy(UUID.randomUUID().toString())
            .lastModifiedBy(UUID.randomUUID().toString());
    }
}
