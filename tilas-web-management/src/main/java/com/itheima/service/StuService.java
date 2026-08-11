package com.itheima.service;

import com.itheima.pojo.ClazzOption;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.StuQueryParam;
import com.itheima.pojo.Student;

import java.util.List;

public interface StuService {
    PageResult<Student> page(StuQueryParam stuQueryParam);

    void delete(List<Integer> ids);

    void save(Student stu);

    Student findById(Integer id);

    void update(Student stu);

    void violation(Integer id, Integer score);

}
