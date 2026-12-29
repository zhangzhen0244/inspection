// D3 压测脚本（Java 21 单文件源码启动，无需 javac 编译）
// 用法：java scripts/Bench.java http://localhost:8080/api/v1/benchmark/sleep
// 含义：客户端开 300 个线程，共发 1000 次请求，统计 total / qps / p95
// 注意：客户端故意用固定 300 线程而不是虚拟线程，是为了不引入额外变量，
//       被测对象是服务端（8080 平台线程 vs 8081 虚拟线程）
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Bench {
    static final int CONCURRENCY = 300;   // 同时发请求的上限，高于 Tomcat 平台线程默认 200
    static final int REQUESTS = 1000;     // 总请求数

    public static void main(String[] args) throws Exception {
        String url = args[0];

        // Java 11+ 标准库 HttpClient，默认复用连接（keep-alive）
        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .version(HttpClient.Version.HTTP_1_1)
                .build();
        HttpRequest request = HttpRequest.newBuilder(URI.create(url))
                .timeout(Duration.ofSeconds(20))
                .GET()
                .build();

        ExecutorService pool = Executors.newFixedThreadPool(CONCURRENCY);
        long t0 = System.nanoTime();

        // 一次性提交 1000 个请求，由 300 个线程轮流执行，先把「Future 句柄」收起来
        List<Future<Double>> futures = new ArrayList<>(REQUESTS);
        for (int i = 0; i < REQUESTS; i++) {
            futures.add(pool.submit(() -> {
                long s = System.nanoTime();
                client.send(request, HttpResponse.BodyHandlers.discarding());
                // 返回这一次请求花了多少秒
                return (System.nanoTime() - s) / 1_000_000_000.0;
            }));
        }

        // 逐个等待结果，拿到 1000 个耗时并排序
        List<Double> costs = new ArrayList<>(REQUESTS);
        for (Future<Double> f : futures) {
            costs.add(f.get());
        }
        double total = (System.nanoTime() - t0) / 1_000_000_000.0;
        pool.shutdown();

        costs.sort(Double::compare);
        // qps = 每秒处理多少请求；p95 = 95% 的请求耗时都不超过这个值（排序后第 950 个）
        double p95 = costs.get((int) Math.ceil(costs.size() * 0.95) - 1);
        System.out.printf("url=%s total=%.2fs qps=%.1f p95=%.3fs%n",
                url, total, costs.size() / total, p95);
    }
}
