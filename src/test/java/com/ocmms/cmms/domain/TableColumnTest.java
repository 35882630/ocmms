package com.ocmms.cmms.domain;

import static com.ocmms.cmms.domain.TableColumnTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TableColumnTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TableColumn.class);
        TableColumn tableColumn1 = getTableColumnSample1();
        TableColumn tableColumn2 = new TableColumn();
        assertThat(tableColumn1).isNotEqualTo(tableColumn2);

        tableColumn2.setId(tableColumn1.getId());
        assertThat(tableColumn1).isEqualTo(tableColumn2);

        tableColumn2 = getTableColumnSample2();
        assertThat(tableColumn1).isNotEqualTo(tableColumn2);
    }
}
