package com.ocmms.cmms.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.ocmms.cmms.service.MaterialStockService.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

class MaterialStockJsonTest {

    private final JsonMapper mapper = JsonMapper.builder().build();

    @Test
    void largeAndFractionalQuantitiesSerializeAsExactStrings() {
        BigDecimal large = new BigDecimal("9999999999999999999.99");
        Balance balance = new Balance(1L, 2L, large);
        Line line = new Line(1L, 2L, large, null, new BigDecimal("0.01"), 3L, new BigDecimal("-0.01"));
        var balanceJson = mapper.readTree(mapper.writeValueAsString(balance));
        var lineJson = mapper
            .readTree(mapper.writeValueAsString(new Document(1L, "COUNT", "POSTED", List.of(line))))
            .get("lines")
            .get(0);
        assertThat(balanceJson.get("quantity").isString()).isTrue();
        assertThat(balanceJson.get("quantity").asString()).isEqualTo("9999999999999999999.99");
        assertThat(lineJson.get("quantity").asString()).isEqualTo("9999999999999999999.99");
        assertThat(lineJson.get("quantity").isString()).isTrue();
        assertThat(lineJson.get("snapshotQuantity").isString()).isTrue();
        assertThat(lineJson.get("postedDelta").isString()).isTrue();
        assertThat(lineJson.get("snapshotQuantity").asString()).isEqualTo("0.01");
        assertThat(lineJson.get("postedDelta").asString()).isEqualTo("-0.01");
        var audit = mapper.readTree(mapper.writeValueAsString(new Reconciliation(1L, "MATERIAL", 1L, large, "user", Instant.now())));
        assertThat(audit.get("quantity").isString()).isTrue();
        assertThat(audit.get("quantity").asString()).isEqualTo("9999999999999999999.99");
    }

    @Test
    void decimalStringsDeserializeWithoutRounding() {
        var request = mapper.readValue("{\"quantity\":\"9999999999999999999.99\"}", ReconciliationRequest.class);
        var document = mapper.readValue(
            "{\"kind\":\"RECEIPT\",\"lines\":[{\"materialId\":1,\"locationId\":2,\"quantity\":\"0.01\"}]}",
            Document.class
        );
        assertThat(request.quantity()).isEqualByComparingTo("9999999999999999999.99");
        assertThat(document.lines().get(0).quantity()).isEqualByComparingTo("0.01");
        assertThat(mapper.readValue("{\"quantity\":1.25}", ReconciliationRequest.class).quantity()).isEqualByComparingTo("1.25");
    }
}
