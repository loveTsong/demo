package com.example.time;

import modelengine.fel.tool.annotation.Group;
import modelengine.fel.tool.annotation.ToolMethod;
import modelengine.fitframework.annotation.Genericable;
import modelengine.fitframework.annotation.Property;

@Group(name = "TimeService")
public interface TimeService {
    @ToolMethod(namespace = "time", name = "get_current_time", description = "获取当前时间")
    @Genericable("genericable_get_current_time")
    String getCurrentTime(@Property(description = "时区信息", required = false) String zone);
}