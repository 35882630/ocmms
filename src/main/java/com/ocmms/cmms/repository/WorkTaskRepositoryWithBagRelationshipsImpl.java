package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.WorkTask;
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
public class WorkTaskRepositoryWithBagRelationshipsImpl implements WorkTaskRepositoryWithBagRelationships {

    private static final String ID_PARAMETER = "id";
    private static final String WORKTASKS_PARAMETER = "workTasks";

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Optional<WorkTask> fetchBagRelationships(Optional<WorkTask> workTask) {
        return workTask.map(this::fetchFunctionalLocations).map(this::fetchEquipments).map(this::fetchWorkTaskCategorieses);
    }

    @Override
    public Page<WorkTask> fetchBagRelationships(Page<WorkTask> workTasks) {
        return new PageImpl<>(fetchBagRelationships(workTasks.getContent()), workTasks.getPageable(), workTasks.getTotalElements());
    }

    @Override
    public List<WorkTask> fetchBagRelationships(List<WorkTask> workTasks) {
        return Optional.of(workTasks)
            .map(this::fetchFunctionalLocations)
            .map(this::fetchEquipments)
            .map(this::fetchWorkTaskCategorieses)
            .orElse(List.of());
    }

    WorkTask fetchFunctionalLocations(WorkTask result) {
        return entityManager
            .createQuery(
                "select workTask from WorkTask workTask left join fetch workTask.functionalLocations where workTask.id = :id",
                WorkTask.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<WorkTask> fetchFunctionalLocations(List<WorkTask> workTasks) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, workTasks.size()).forEach(index -> order.put(workTasks.get(index).getId(), index));
        List<WorkTask> result = entityManager
            .createQuery(
                "select workTask from WorkTask workTask left join fetch workTask.functionalLocations where workTask in :workTasks",
                WorkTask.class
            )
            .setParameter(WORKTASKS_PARAMETER, workTasks)
            .getResultList();
        result.sort((o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }

    WorkTask fetchEquipments(WorkTask result) {
        return entityManager
            .createQuery(
                "select workTask from WorkTask workTask left join fetch workTask.equipments where workTask.id = :id",
                WorkTask.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<WorkTask> fetchEquipments(List<WorkTask> workTasks) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, workTasks.size()).forEach(index -> order.put(workTasks.get(index).getId(), index));
        List<WorkTask> result = entityManager
            .createQuery(
                "select workTask from WorkTask workTask left join fetch workTask.equipments where workTask in :workTasks",
                WorkTask.class
            )
            .setParameter(WORKTASKS_PARAMETER, workTasks)
            .getResultList();
        result.sort((o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }

    WorkTask fetchWorkTaskCategorieses(WorkTask result) {
        return entityManager
            .createQuery(
                "select workTask from WorkTask workTask left join fetch workTask.workTaskCategorieses where workTask.id = :id",
                WorkTask.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<WorkTask> fetchWorkTaskCategorieses(List<WorkTask> workTasks) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, workTasks.size()).forEach(index -> order.put(workTasks.get(index).getId(), index));
        List<WorkTask> result = entityManager
            .createQuery(
                "select workTask from WorkTask workTask left join fetch workTask.workTaskCategorieses where workTask in :workTasks",
                WorkTask.class
            )
            .setParameter(WORKTASKS_PARAMETER, workTasks)
            .getResultList();
        result.sort((o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }
}
