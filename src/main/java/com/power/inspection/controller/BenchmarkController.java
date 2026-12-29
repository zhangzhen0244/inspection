package com.power.inspection.controller;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/benchmark")
public class BenchmarkController {
    @GetMapping("/sleep")
    public Map<String, Object> sleep() throws InterruptedException {
        long t0 = System.nanoTime();
        Thread.sleep(100);   // 模拟 I/O 阻塞
        return Map.of(
                "thread", Thread.currentThread().toString(),
                "virtual", Thread.currentThread().isVirtual(),
                "costMs", (System.nanoTime() - t0) / 1_000_000
        );
    }
}
