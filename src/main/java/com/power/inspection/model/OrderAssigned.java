package com.power.inspection.model;

/**
 * 事件 2：工单指派给某人。
 *
 * @param orderId  工单号
 * @param assignee 指派人
 */
public record OrderAssigned(String orderId, String assignee) implements OrderEvent {
}
