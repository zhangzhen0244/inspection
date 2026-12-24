package com.power.inspection.model;

/**
 * 设备台账模型（Java 16+ 的 record：不可变数据载体）。
 *
 * record 自动替我们生成 5 样东西，可以用 javap -p 看字节码验证：
 *   1. 类是 final，不能被继承
 *   2. 字段全是 private final，创建后不可改
 *   3. 全参构造器 Device(String, String, String, String)
 *   4. 访问器 code() / name() / type() / station()（不是 getCode()）
 *   5. equals() / hashCode() / toString()
 *
 * 括号里的 4 个参数叫「组件」，每个组件 = 1 个字段 + 1 个访问器。
 */
public record Device(String code, String name, String type, String station) {

    /**
     * 紧凑构造器：不写参数列表、不写 this.xxx = xxx，
     * 编译器会自动把参数赋给字段，我们只在前面插入校验逻辑。
     * 非法设备编号在创建对象时就被拦住，避免脏数据往外流。
     */
    public Device {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("设备编号不能为空");
        }
    }
}
