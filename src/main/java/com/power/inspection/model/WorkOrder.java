package com.power.inspection.model;

/**
 * 工单模型：同样是 record，一行顶替传统 POJO 的「字段 + getter/setter + equals/hashCode/toString」。
 *
 * 注意你这里把 priority 写成了 String（清单里是 int），
 * 两种都能用：String 便于表示「高/中/低」，int 便于排序比较，D2 阶段不强制统一。
 */
public record WorkOrder(String id, String deviceId, String title, String priority, String status) {
}
