package com.itheima.controller;

import com.itheima.mapper.StuMapper;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Result;
import com.itheima.pojo.StuQueryParam;
import com.itheima.pojo.Student;
import com.itheima.service.StuService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Delete;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/students")
public class StuController {
    @Autowired
    private StuService stuService;
    @Autowired
    private StuMapper stuMapper;

    @GetMapping
    public Result page(StuQueryParam stuQueryParam){
        log.info("查询学生信息列表");
        PageResult<Student> pageResult = stuService.page(stuQueryParam);
        return Result.success(pageResult);
    }

    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable List<Integer> ids){
        log.info("删除学生信息：{}",ids);
        stuService.delete(ids);
        return Result.success();
    }

    @PostMapping
    public Result save(@RequestBody Student stu){
        stuService.save(stu);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result findById(@PathVariable Integer id){
        Student stu = stuService.findById(id);
        return Result.success(stu);
    }

    @PutMapping
    public Result update(@RequestBody Student stu){
        stuService.update(stu);
        return Result.success();
    }

    @PutMapping("/violation/{id}/{score}")
    public Result violation(@PathVariable Integer id, @PathVariable Integer score){
        stuService.violation(id,score);
        return Result.success();
    }
}
