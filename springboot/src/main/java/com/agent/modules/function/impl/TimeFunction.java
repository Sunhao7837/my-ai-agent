package com.agent.modules.function.impl;
import cn.hutool.core.date.DateUtil;
import com.agent.modules.function.annotation.Function;
import org.springframework.stereotype.Service;
@Service
public class TimeFunction {
    @Function(name = "get_time", desc = "获取当前时间")
    public String now() {
        return DateUtil.now();
    }
}
