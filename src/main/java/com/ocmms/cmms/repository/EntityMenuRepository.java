package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.EntityMenu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EntityMenuRepository extends JpaRepository<EntityMenu, Long> {
    boolean existsByPath(String path);

    boolean existsByPathAndIdNot(String path, Long id);

    boolean existsBySubgroup_Id(Long subgroupId);
}
