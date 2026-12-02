package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ReportTemplate;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

/**
 * Utility repository to load bag relationships based on https://vladmihalcea.com/hibernate-multiplebagfetchexception/
 */
public class ReportTemplateRepositoryWithBagRelationshipsImpl implements ReportTemplateRepositoryWithBagRelationships {

    private static final String ID_PARAMETER = "id";
    private static final String REPORTTEMPLATES_PARAMETER = "reportTemplates";

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Optional<ReportTemplate> fetchBagRelationships(Optional<ReportTemplate> reportTemplate) {
        return reportTemplate.map(this::fetchMailTemplates).map(this::fetchReportDefines);
    }

    @Override
    public Page<ReportTemplate> fetchBagRelationships(Page<ReportTemplate> reportTemplates) {
        return new PageImpl<>(
            fetchBagRelationships(reportTemplates.getContent()),
            reportTemplates.getPageable(),
            reportTemplates.getTotalElements()
        );
    }

    @Override
    public List<ReportTemplate> fetchBagRelationships(List<ReportTemplate> reportTemplates) {
        return Optional.of(reportTemplates).map(this::fetchMailTemplates).map(this::fetchReportDefines).orElse(List.of());
    }

    ReportTemplate fetchMailTemplates(ReportTemplate result) {
        return entityManager
            .createQuery(
                "select reportTemplate from ReportTemplate reportTemplate left join fetch reportTemplate.mailTemplates where reportTemplate.id = :id",
                ReportTemplate.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<ReportTemplate> fetchMailTemplates(List<ReportTemplate> reportTemplates) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, reportTemplates.size()).forEach(index -> order.put(reportTemplates.get(index).getId(), index));
        List<ReportTemplate> result = entityManager
            .createQuery(
                "select reportTemplate from ReportTemplate reportTemplate left join fetch reportTemplate.mailTemplates where reportTemplate in :reportTemplates",
                ReportTemplate.class
            )
            .setParameter(REPORTTEMPLATES_PARAMETER, reportTemplates)
            .getResultList();
        result.sort((o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }

    ReportTemplate fetchReportDefines(ReportTemplate result) {
        return entityManager
            .createQuery(
                "select reportTemplate from ReportTemplate reportTemplate left join fetch reportTemplate.reportDefines where reportTemplate.id = :id",
                ReportTemplate.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<ReportTemplate> fetchReportDefines(List<ReportTemplate> reportTemplates) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, reportTemplates.size()).forEach(index -> order.put(reportTemplates.get(index).getId(), index));
        List<ReportTemplate> result = entityManager
            .createQuery(
                "select reportTemplate from ReportTemplate reportTemplate left join fetch reportTemplate.reportDefines where reportTemplate in :reportTemplates",
                ReportTemplate.class
            )
            .setParameter(REPORTTEMPLATES_PARAMETER, reportTemplates)
            .getResultList();
        result.sort((o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }
}
