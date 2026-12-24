package com.power.inspection.model;

/**
 * 事件 1：工单创建。
 * record 默认就是 final，天然满足 sealed 子类「必须是 final / sealed / non-sealed 之一」的要求。
 * 因为 OrderPolicy 在另一个包（service）里要访问它，所以必须声明为 public。
 *
 * @param orderId    工单号
 * @param deviceCode 设备编号
 */
public record OrderCreated(String orderId, String deviceCode) implements OrderEvent {
}
