package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.StuMapper;
import com.itheima.pojo.*;
import com.itheima.service.StuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StuServiceImpl implements StuService {
    @Autowired
    private StuMapper stuMapper;
    @Override
    public PageResult<Student> page(StuQueryParam stuQueryParam) {
        PageHelper.startPage(stuQueryParam.getPage(),stuQueryParam.getPageSize());
        Page<Student> p = stuMapper.list(stuQueryParam);
        return new PageResult<>(p.getTotal(),p.getResult());
    }

    @Override
    public void delete(List<Integer> ids) {
        stuMapper.delete(ids);
    }

    @Override
    public void save(Student stu) {
        stu.setCreateTime(LocalDateTime.now());
        stu.setUpdateTime(LocalDateTime.now());
        stuMapper.insert(stu);
    }

    @Override
    public Student findById(Integer id) {
        return stuMapper.findById(id);
    }

    @Override
    public void update(Student stu) {
        String name1 = findById(stu.getId()).getName();
        if(name1.equals(stu.getName())){
            stu.setName(null);
        }
        stuMapper.update(stu);
    }

    @Override
    public void violation(Integer id, Integer score) {
        stuMapper.violation(id,score);
    }

}
