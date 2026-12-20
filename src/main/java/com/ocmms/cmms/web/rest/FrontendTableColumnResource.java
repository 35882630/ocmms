package com.ocmms.cmms.web.rest;

import com.ocmms.cmms.domain.FrontendTableColumn;
import com.ocmms.cmms.repository.FrontendTableColumnRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class FrontendTableColumnResource {

    public record Update(
        @NotNull Boolean sortable,
        @NotNull Boolean defaultVisible,
        @NotNull @Min(0) @Max(2000) Integer width,
        @NotNull @Min(0) Integer displayOrder
    ) {}

    private final FrontendTableColumnRepository repository;

    public FrontendTableColumnResource(FrontendTableColumnRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/api/frontend-table-columns")
    public List<FrontendTableColumn> getColumns(@RequestParam String route) {
        return repository.findByEntityRouteOrderByDisplayOrderAscIdAsc(route);
    }

    @GetMapping("/api/admin/frontend-table-columns")
    public List<FrontendTableColumn> getAllColumns() {
        return repository.findAll();
    }

    @PutMapping("/api/admin/frontend-table-columns/{id}")
    @Transactional
    public FrontendTableColumn update(@PathVariable Long id, @Valid @RequestBody Update update) {
        FrontendTableColumn column = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        if (update.sortable() && !column.isCanSort()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "This column does not support sorting");
        }
        column.setSortable(update.sortable());
        column.setDefaultVisible(update.defaultVisible());
        column.setWidth(update.width());
        column.setDisplayOrder(update.displayOrder());
        return repository.save(column);
    }
}
