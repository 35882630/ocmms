package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.LotoHazardousPoint;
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
public class LotoHazardousPointRepositoryWithBagRelationshipsImpl implements LotoHazardousPointRepositoryWithBagRelationships {

    private static final String ID_PARAMETER = "id";
    private static final String LOTOHAZARDOUSPOINTS_PARAMETER = "lotoHazardousPoints";

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Optional<LotoHazardousPoint> fetchBagRelationships(Optional<LotoHazardousPoint> lotoHazardousPoint) {
        return lotoHazardousPoint.map(this::fetchLotoLabelInformations);
    }

    @Override
    public Page<LotoHazardousPoint> fetchBagRelationships(Page<LotoHazardousPoint> lotoHazardousPoints) {
        return new PageImpl<>(
            fetchBagRelationships(lotoHazardousPoints.getContent()),
            lotoHazardousPoints.getPageable(),
            lotoHazardousPoints.getTotalElements()
        );
    }

    @Override
    public List<LotoHazardousPoint> fetchBagRelationships(List<LotoHazardousPoint> lotoHazardousPoints) {
        return Optional.of(lotoHazardousPoints).map(this::fetchLotoLabelInformations).orElse(List.of());
    }

    LotoHazardousPoint fetchLotoLabelInformations(LotoHazardousPoint result) {
        return entityManager
            .createQuery(
                "select lotoHazardousPoint from LotoHazardousPoint lotoHazardousPoint left join fetch lotoHazardousPoint.lotoLabelInformations where lotoHazardousPoint.id = :id",
                LotoHazardousPoint.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<LotoHazardousPoint> fetchLotoLabelInformations(List<LotoHazardousPoint> lotoHazardousPoints) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, lotoHazardousPoints.size()).forEach(index -> order.put(lotoHazardousPoints.get(index).getId(), index));
        List<LotoHazardousPoint> result = entityManager
            .createQuery(
                "select lotoHazardousPoint from LotoHazardousPoint lotoHazardousPoint left join fetch lotoHazardousPoint.lotoLabelInformations where lotoHazardousPoint in :lotoHazardousPoints",
                LotoHazardousPoint.class
            )
            .setParameter(LOTOHAZARDOUSPOINTS_PARAMETER, lotoHazardousPoints)
            .getResultList();
        result.sort((o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }
}
