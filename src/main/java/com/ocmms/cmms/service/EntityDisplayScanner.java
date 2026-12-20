package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.ColumnDisplay;
import com.ocmms.cmms.domain.EntityDisplay;
import jakarta.persistence.EntityManagerFactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EntityDisplayScanner {

    private final EntityManagerFactory entityManagerFactory;
    private final JdbcTemplate jdbc;

    public EntityDisplayScanner(EntityManagerFactory entityManagerFactory, JdbcTemplate jdbc) {
        this.entityManagerFactory = entityManagerFactory;
        this.jdbc = jdbc;
    }

    @Transactional
    public void synchronize() {
        List<Object[]> translations = new ArrayList<>();
        List<Object[]> columns = new ArrayList<>();
        entityManagerFactory
            .getMetamodel()
            .getEntities()
            .stream()
            .sorted(Comparator.comparing(entity -> entity.getJavaType().getName()))
            .forEach(entity -> {
                EntityDisplay display = entity.getJavaType().getAnnotation(EntityDisplay.class);
                if (display == null) return;
                translations.add(new Object[] { display.labelKey(), display.zh(), display.en() });
                for (ColumnDisplay column : display.columns()) {
                    translations.add(new Object[] { column.labelKey(), column.zh(), column.en() });
                    columns.add(new Object[] {
                        display.route(),
                        display.table(),
                        column.field(),
                        column.displayField(),
                        column.sortField(),
                        column.labelKey(),
                        column.sortable(),
                        column.sortable(),
                        column.defaultVisible(),
                        column.width(),
                        column.order(),
                    });
                }
            });
        jdbc.batchUpdate(
            "INSERT INTO translation_configuration (translation_key, zh, en) VALUES (?, ?, ?) ON DUPLICATE KEY UPDATE translation_key = translation_key",
            translations
        );
        jdbc.batchUpdate(
            "INSERT INTO frontend_table_column (entity_route, table_name, field_name, display_field, sort_field, label_key, can_sort, sortable, default_visible, width, display_order) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ON DUPLICATE KEY UPDATE id = id",
            columns
        );
    }
}
