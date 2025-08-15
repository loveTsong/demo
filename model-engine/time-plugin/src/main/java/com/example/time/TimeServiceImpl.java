package com.example.time;

import modelengine.fel.tool.annotation.Attribute;
import modelengine.fel.tool.annotation.Group;
import modelengine.fel.tool.annotation.ToolMethod;
import modelengine.fitframework.annotation.Component;
import modelengine.fitframework.annotation.Fitable;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

@Component
@Group(name = "implGroup_time_service")
public class TimeServiceImpl implements TimeService {
    @Override
    @ToolMethod(name = "get_current_time_impl", description = "获取当前时间的实现", extensions = {
            @Attribute(key = "tags", value = "FIT"), @Attribute(key = "tags", value = "TIME")
    })
    @Fitable("fitable_get_current_time")
    public String getCurrentTime(String zone) {
        ZonedDateTime now = ZonedDateTime.now(ZoneId.of(zone));
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return now.format(formatter);
    }
}