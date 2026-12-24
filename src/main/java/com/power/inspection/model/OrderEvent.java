package com.power.inspection.model;

/**
 * 工单事件（Java 17+ 的 sealed 接口：密封类型）。
 *
 * sealed + permits 的意思是：「只有下面列出的这 3 个类可以实现我，别的类不许实现」。
 * 为什么有用？编译器一旦知道全部子类型，就能在 switch 里做「穷尽性检查」：
 * 少写一个分支直接编译报错；以后新增一种事件，所有相关 switch 都会逼你回头补分支，
 * 不会像旧式 if-else 链那样静默漏掉新状态。
 *
 * 注意：Java 规定「一个 .java 文件只能有一个 public 顶层类型」，
 * 所以 3 个 public record 子类各自独立成文件（OrderCreated.java / OrderAssigned.java / OrderClosed.java），
 * 它们都在同一个 model 包下，sealed 允许跨文件。
 */
public sealed interface OrderEvent permits OrderCreated, OrderAssigned, OrderClosed {
}
