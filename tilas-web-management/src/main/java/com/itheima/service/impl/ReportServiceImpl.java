package com.itheima.service.impl;

import com.itheima.mapper.EmpMapper;
import com.itheima.mapper.StuMapper;
import com.itheima.pojo.ClazzOption;
import com.itheima.pojo.JobOption;
import com.itheima.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ReportServiceImpl implements ReportService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private StuMapper stuMapper;
    @Override
    public JobOption getEmpJobData() {
        List<Map<String,Object>> list = empMapper.countEmpJobData();
        List<Object> list1 = list.stream().map(dataMap-> dataMap.get("pos")).toList();
        List<Object> list2 = list.stream().map(dataMap-> dataMap.get("num")).toList();
        return new JobOption(list1,list2);

    }

    @Override
    public List<Map<String, Integer>> getGenderData() {
        List<Map<String,Integer>> GenderList = empMapper.getEmpGenderData();
        return GenderList;
    }

    @Override
    public List<Map<String, Object>> getStuDegreeData() {
        return stuMapper.getStuDegreeData();
    }

    @Override
    public ClazzOption getStudentCountData() {
        List<Map<String,Object>> list = stuMapper.getStudentCountData();
        List<String> list1 = list.stream()
                .map(datamap -> Optional.ofNullable(datamap.get("name"))
                        .map(Object::toString)
                        .orElse("未分配班级"))
                .collect(Collectors.toList());
        List<Object> list2 = list.stream()
                .map(datamap -> datamap.get("num"))
                .collect(Collectors.toList());
        return new ClazzOption(list1, list2);
    }
}
