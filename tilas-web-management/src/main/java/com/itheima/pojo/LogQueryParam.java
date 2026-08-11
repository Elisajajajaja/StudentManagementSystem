package com.itheima.pojo;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * 日志查询参数
 */
@Data
public class LogQueryParam {
    Integer page = 1;
    Integer pageSize = 10;

    private Integer operateEmpId;
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;
    private String className;
    private String methodName;
    // 操作人姓名（联表查询）
    private String operateEmpName;
}
