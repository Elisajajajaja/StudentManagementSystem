package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.EmpExprMapper;
import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.*;
import com.itheima.service.EmpLogService;
import com.itheima.service.EmpService;
import com.itheima.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;
    @Autowired
    private EmpLogService empLogService;

    @Override
    public PageResult<Emp> page(EmpQueryParam empQueryParam) {
        PageHelper.startPage(empQueryParam.getPage(),empQueryParam.getPageSize());
        Page<Emp> p = (Page<Emp>)empMapper.list(empQueryParam);
        return new PageResult<>(p.getTotal(),p.getResult());
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void save(Emp emp) {
        try {
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(LocalDateTime.now());
            empMapper.insert(emp);
            //保存员工工作经历
            List<EmpExpr> expList = emp.getExprList();
            if(!CollectionUtils.isEmpty(expList)){
                expList.forEach(exp->{
                    exp.setEmpId(emp.getId());
                });
                empExprMapper.insertBatch(expList);
            }
        } finally {
            //往数据库存储操作日志
            EmpLog empLog = new EmpLog(null,LocalDateTime.now(),"新增员工信息:"+emp);
            empLogService.insertLog(empLog);
        }


    }

    @Transactional(rollbackFor = Exception.class) //有两个sql语句就要添加出现异常就要回滚
    @Override
    public void delete(List<Integer> ids) {
        //批量删除员工基本信息
        empMapper.deleteByIds(ids);
        //批量删除工作信息
        empExprMapper.deleteByEmpIds(ids);
    }

    @Override
    public Emp getInfo(Integer id) {
        return empMapper.getById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(Emp emp) {
        empMapper.updateById(emp);
        List<Integer> id = Arrays.asList(emp.getId());
        empExprMapper.deleteByEmpIds(id);
        List<EmpExpr> expList = emp.getExprList();
        if(!CollectionUtils.isEmpty(expList)){
            expList.forEach(exp->{
                exp.setEmpId(emp.getId());
            });
            empExprMapper.insertBatch(expList);
        }

    }

    @Override
    public List<Emp> findAllEmps() {
        return empMapper.findAllEmps();
    }

    @Override
    public LoginInfo login(Emp emp) {
        Emp e = empMapper.selectByUsernameAndPassword(emp);
        if(e!=null){
            Map<String,Object> claims = new HashMap<>();
            claims.put("id",e.getId());
            claims.put("username",e.getUsername());
            String jwt = JwtUtils.generateJwt(claims);
            LoginInfo loginInfo = new LoginInfo(e.getId(),e.getUsername(),e.getName(),jwt);
            return loginInfo;
        }
        return null;
    }

}