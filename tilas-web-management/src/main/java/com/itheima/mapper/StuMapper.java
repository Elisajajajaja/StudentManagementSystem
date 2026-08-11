package com.itheima.mapper;

import com.github.pagehelper.Page;
import com.itheima.pojo.ClazzOption;
import com.itheima.pojo.Student;
import com.itheima.pojo.StuQueryParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface StuMapper {
    Page<Student> list(StuQueryParam stuQueryParam);

    void delete(List<Integer> ids);

    void insert(Student stu);

    Student findById(Integer id);

    void update(Student stu);

    void violation(Integer id, Integer score);

    List<Map<String, Object>> getStuDegreeData();

    List<Map<String, Object>> getStudentCountData();
}
