# D3 压测脚本：用 Python 标准库模拟 300 个并发客户端，共发 1000 次请求
# 用法：python scripts/bench.py http://localhost:8080/api/v1/benchmark/sleep
import concurrent.futures
import urllib.request
import time
import sys

# 从命令行第 1 个参数拿到要压测的接口地址
url = sys.argv[1]


# 发一次请求：记下开始时间 -> 请求接口并读完响应 -> 返回这次请求耗时（秒）
# 参数 _ 只是占位，因为 ex.map 需要把 0~999 传给函数，但这里用不到序号
def call(_):
    t = time.perf_counter()
    with urllib.request.urlopen(url, timeout=20) as r:
        r.read()
    return time.perf_counter() - t


# 开始整体计时
t0 = time.perf_counter()
# 开 300 个线程同时发请求，一共发 1000 次，收集每次请求的耗时并排序
with concurrent.futures.ThreadPoolExecutor(max_workers=300) as ex:
    costs = sorted(ex.map(call, range(1000)))
total = time.perf_counter() - t0

# qps = 每秒处理多少个请求；p95 = 95% 的请求耗时不超过这个值（排序后第 950 个，下标 949）
print("url=%s total=%.2fs qps=%.1f p95=%.3fs" % (url, total, 1000 / total, costs[949]))
