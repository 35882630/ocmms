package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.EntityMenuSubgroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EntityMenuSubgroupRepository extends JpaRepository<EntityMenuSubgroup, Long> {
    boolean existsByCode(String code);

    boolean existsByCodeAndIdNot(String code, Long id);

    boolean existsByGroup_Id(Long groupId);
}
