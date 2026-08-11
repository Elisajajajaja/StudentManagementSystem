package com.itheima.controller;

import com.itheima.pojo.Dept;
import com.itheima.pojo.Result;
import com.itheima.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/depts")
@RestController
public class DeptController {
    @Autowired
    private DeptService deptService;
    @GetMapping
    public Result list(){
        log.info("查询全部部门数据");
        List<Dept> deptList = deptService.findAll();
        return Result.success(deptList);
    }
    @DeleteMapping
    public Result delete(Integer id){  //前端参数名与方法形参名一致可省略@RequestParam注解
        log.info("根据id删除部门: "+ id);
        deptService.deleteById(id);
        return Result.success();
    }
    @PostMapping
    public Result add(@RequestBody Dept dept){  //讲json格式的数据封装到dept类中需要Requesbody注解
        log.info("新增部门：" +  dept);
        deptService.add(dept);
        return Result.success();
    }
    @GetMapping("/{id}")  //{id}占位符
    public Result get(@PathVariable("id") Integer id){ //加上@PathVariable获取路径参数,如果形参和占位符一致可省略("id")
        Dept dept = deptService.findById(id);
        log.info("根据ID查询部门" + dept);
        return Result.success(dept);
    }
    @PutMapping
    public Result update(@RequestBody Dept dept){
    log.info("修改部门"  + dept);
    deptService.update(dept);
    return Result.success();
    }
}

