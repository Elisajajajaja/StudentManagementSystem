package com.itheima.service;

import com.itheima.pojo.ClazzOption;
import com.itheima.pojo.JobOption;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;


public interface ReportService {
    JobOption getEmpJobData();

    List<Map<String, Integer>> getGenderData();

    List<Map<String, Object>> getStuDegreeData();

    ClazzOption getStudentCountData();
}
