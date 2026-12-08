package com.practice.java;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.concurrent.*;
import org.junit.jupiter.api.Test;

class HitCounterTest {

    @Test
    void countsEveryHitFromManyThreads() throws Exception {
        HitCounter counter = new HitCounter();
        int threads = 8;
        int hitsPerThread = 500_000;
        ExecutorService pool = Executors.newFixedThreadPool(threads);
        CountDownLatch start = new CountDownLatch(1);
        for (int t = 0; t < threads; t++) {
            pool.submit(() -> {
                try { start.await(); } catch (InterruptedException e) { return; }
                for (int i = 0; i < hitsPerThread; i++) counter.hit();
            });
        }
        start.countDown();
        pool.shutdown();
        assertEquals(true, pool.awaitTermination(30, TimeUnit.SECONDS));
        assertEquals(threads * hitsPerThread, counter.get());
    }
}
