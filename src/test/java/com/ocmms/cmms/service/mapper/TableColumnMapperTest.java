package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.TableColumnAsserts.*;
import static com.ocmms.cmms.domain.TableColumnTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TableColumnMapperTest {

    private TableColumnMapper tableColumnMapper;

    @BeforeEach
    void setUp() {
        tableColumnMapper = new TableColumnMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getTableColumnSample1();
        var actual = tableColumnMapper.toEntity(tableColumnMapper.toDto(expected));
        assertTableColumnAllPropertiesEquals(expected, actual);
    }
}
