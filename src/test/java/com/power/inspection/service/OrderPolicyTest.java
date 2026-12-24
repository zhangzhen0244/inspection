package com.power.inspection.service;

import com.power.inspection.model.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * D2 验收单测：验证 switch 模式匹配分派、紧凑构造器校验。
 * JUnit 6 常用断言：
 *   assertEquals(期望, 实际)       —— 判断相等
 *   assertTrue(条件)              —— 判断为真
 *   assertThrows(异常类, lambda)   —— 判断这段代码会抛指定异常
 */
class OrderPolicyTest {

    @Test
    void describeAllEvents() {
        // OrderCreated 走第一个 case，返回完整描述字符串
        assertEquals("创建工单 [W1]，设备：D-01",
                OrderPolicy.describe(new OrderCreated("W1", "D-01")));

        // OrderAssigned 走第二个 case，用 contains 只校验关键内容
        assertTrue(OrderPolicy.describe(new OrderAssigned("W1", "张三")).contains("张三"));

        // OrderClosed 走第三个 case
        assertTrue(OrderPolicy.describe(new OrderClosed("W1", "已修复")).contains("已修复"));

        // 紧凑构造器校验：设备编号传空串，必须抛 IllegalArgumentException
        assertThrows(IllegalArgumentException.class,
                () -> new Device("", "变压器", "油浸", "A站"));
    }
}
