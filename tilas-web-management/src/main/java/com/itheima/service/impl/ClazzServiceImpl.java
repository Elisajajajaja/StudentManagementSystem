package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.ClazzMapper;
import com.itheima.pojo.Clazz;
import com.itheima.pojo.ClazzQueryParam;
import com.itheima.pojo.Emp;
import com.itheima.pojo.PageResult;
import com.itheima.service.ClazzService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {
    @Autowired
    private ClazzMapper clazzMapper;
    public PageResult<Clazz> Page(ClazzQueryParam param){
        PageHelper.startPage(param.getPage(),param.getPageSize());
        Page<Clazz> p = clazzMapper.list(param);
        List<Clazz> list = p.getResult();
        if(list!= null||list.size()!=0){
            list.forEach(this::calStatus);
        }
        return new PageResult<>(p.getTotal(),list);
    }

    @Override
    public void delete(Integer id) {
        clazzMapper.delete(id);
    }

    @Override
    public void save(Clazz clazz) {
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.save(clazz);
    }

    @Override
    public Clazz getInfo(Integer id) {
        return clazzMapper.getInfo(id);
    }

    @Override
    public void update(Clazz clazz) {
        clazz.setUpdateTime(LocalDateTime.now());
        Clazz clazz1 = clazzMapper.getInfo(clazz.getId());
        if(clazz1.getName().equals(clazz.getName())){
            clazz.setName(null);
        }
        clazzMapper.update(clazz);
    }

    @Override
    public List<Clazz> findAllClazzs() {
        return clazzMapper.findAllClazzs();
    }

    public void calStatus(Clazz clazz){
        LocalDate now = LocalDate.now();
        LocalDate beginDate = clazz.getBeginDate();
        LocalDate endDate = clazz.getEndDate();
        if (now.isBefore(beginDate)) {
            clazz.setStatus("未开班");
        } else if (now.isAfter(endDate)) {
            clazz.setStatus("已结课");
        } else {
            clazz.setStatus("在读");
        }
    }

}
