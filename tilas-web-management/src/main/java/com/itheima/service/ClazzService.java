package com.itheima.service;

import java.util.List;

import com.itheima.pojo.Clazz;
import com.itheima.pojo.ClazzQueryParam;
import com.itheima.pojo.PageResult;

public interface ClazzService {
    PageResult<Clazz> Page(ClazzQueryParam param);

    void delete(Integer id);

    void save(Clazz clazz);

    Clazz getInfo(Integer id);

    void update(Clazz clazz);

    List<Clazz> findAllClazzs();
}
