package com.ocmms.cmms.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class TotalFinishedGoodsTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static TotalFinishedGoods getTotalFinishedGoodsSample1() {
        return new TotalFinishedGoods().id(1L).memo("memo1");
    }

    public static TotalFinishedGoods getTotalFinishedGoodsSample2() {
        return new TotalFinishedGoods().id(2L).memo("memo2");
    }

    public static TotalFinishedGoods getTotalFinishedGoodsRandomSampleGenerator() {
        return new TotalFinishedGoods().id(longCount.incrementAndGet()).memo(UUID.randomUUID().toString());
    }
}
