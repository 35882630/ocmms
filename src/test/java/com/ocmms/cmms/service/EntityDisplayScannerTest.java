package com.ocmms.cmms.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import com.ocmms.cmms.domain.AssetStatus;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.Metamodel;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.jdbc.core.JdbcTemplate;

class EntityDisplayScannerTest {

    @Test
    @SuppressWarnings({ "unchecked", "rawtypes" })
    void insertsAnnotationDefaultsWithoutReplacingExistingRows() {
        EntityManagerFactory factory = mock(EntityManagerFactory.class);
        Metamodel metamodel = mock(Metamodel.class);
        EntityType type = mock(EntityType.class);
        JdbcTemplate jdbc = mock(JdbcTemplate.class);
        when(factory.getMetamodel()).thenReturn(metamodel);
        when(metamodel.getEntities()).thenReturn(Set.of(type));
        when(type.getJavaType()).thenReturn(AssetStatus.class);

        new EntityDisplayScanner(factory, jdbc).synchronize();

        ArgumentCaptor<String> sql = ArgumentCaptor.forClass(String.class);
        ArgumentCaptor<List<Object[]>> values = ArgumentCaptor.forClass(List.class);
        verify(jdbc, times(2)).batchUpdate(sql.capture(), values.capture());
        assertThat(sql.getAllValues()).allMatch(statement -> statement.contains("ON DUPLICATE KEY UPDATE"));
        assertThat(values.getAllValues().get(0)).anyMatch(row -> row[0].equals("ocmmsApp.assetStatus.home.title"));
        assertThat(values.getAllValues().get(1)).anyMatch(row -> row[0].equals("asset-status") && row[2].equals("code"));
    }
}
