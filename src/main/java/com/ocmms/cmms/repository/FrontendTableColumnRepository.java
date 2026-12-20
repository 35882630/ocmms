package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.FrontendTableColumn;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FrontendTableColumnRepository extends JpaRepository<FrontendTableColumn, Long> {
    List<FrontendTableColumn> findByEntityRouteOrderByDisplayOrderAscIdAsc(String entityRoute);
}
