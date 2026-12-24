package com.power.inspection.model;

/**
 * 事件 3：工单关闭。
 *
 * @param orderId 工单号
 * @param result  处理结果
 */
public record OrderClosed(String orderId, String result) implements OrderEvent {
}
