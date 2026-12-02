package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.WorkPermit;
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
public class WorkPermitRepositoryWithBagRelationshipsImpl implements WorkPermitRepositoryWithBagRelationships {

    private static final String ID_PARAMETER = "id";
    private static final String WORKPERMITS_PARAMETER = "workPermits";

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Optional<WorkPermit> fetchBagRelationships(Optional<WorkPermit> workPermit) {
        return workPermit.map(this::fetchSupportingDocumentses);
    }

    @Override
    public Page<WorkPermit> fetchBagRelationships(Page<WorkPermit> workPermits) {
        return new PageImpl<>(fetchBagRelationships(workPermits.getContent()), workPermits.getPageable(), workPermits.getTotalElements());
    }

    @Override
    public List<WorkPermit> fetchBagRelationships(List<WorkPermit> workPermits) {
        return Optional.of(workPermits).map(this::fetchSupportingDocumentses).orElse(List.of());
    }

    WorkPermit fetchSupportingDocumentses(WorkPermit result) {
        return entityManager
            .createQuery(
                "select workPermit from WorkPermit workPermit left join fetch workPermit.supportingDocumentses where workPermit.id = :id",
                WorkPermit.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<WorkPermit> fetchSupportingDocumentses(List<WorkPermit> workPermits) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, workPermits.size()).forEach(index -> order.put(workPermits.get(index).getId(), index));
        List<WorkPermit> result = entityManager
            .createQuery(
                "select workPermit from WorkPermit workPermit left join fetch workPermit.supportingDocumentses where workPermit in :workPermits",
                WorkPermit.class
            )
            .setParameter(WORKPERMITS_PARAMETER, workPermits)
            .getResultList();
        result.sort((o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }
}
