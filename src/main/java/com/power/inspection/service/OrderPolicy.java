package com.power.inspection.service;

import com.power.inspection.model.*;

/**
 * 工单事件分派器：演示 Java 21 正式版 switch 模式匹配 + sealed 穷尽性检查。
 */
public class OrderPolicy {

    /**
     * 根据事件类型生成一句描述。
     *
     * 逐行拆解：
     *   - switch (event)：选择器是 sealed 接口 OrderEvent，编译器知道它只有 3 种实现
     *   - case OrderCreated e -> ...：「如果 event 是 OrderCreated 类型，就把它自动转型并绑定到变量 e」
     *     （旧写法要先 if (event instanceof OrderCreated) 再强转，这里一步完成）
     *   - e.orderId()：record 的访问器，取组件值
     *   - 没有 default：因为 3 个 permitted 子类全部覆盖，编译器确认「穷尽」，不写 default 也合法
     *     如果以后给 OrderEvent 加第 4 个 permits 子类，这里会立刻编译报错提醒补分支
     */
    public static String describe(OrderEvent event) {
        return switch (event) {
            case OrderCreated e -> "创建工单 [" + e.orderId() + "]，设备：" + e.deviceCode();
            case OrderAssigned e -> "工单 [" + e.orderId() + "] 指派给：" + e.assignee();
            case OrderClosed e -> "工单 [" + e.orderId() + "] 关闭，结果：" + e.result();
        };
    }
}
