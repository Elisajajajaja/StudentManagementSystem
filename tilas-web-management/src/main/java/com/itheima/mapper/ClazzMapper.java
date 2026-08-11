package com.itheima.mapper;

import com.github.pagehelper.Page;
import com.itheima.pojo.Clazz;
import com.itheima.pojo.ClazzQueryParam;
import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ClazzMapper {
    Page<Clazz> list(ClazzQueryParam param);

    @Delete("delete from clazz where id = #{id}")
    void delete(Integer id);

    @Insert("insert into clazz(name,room,begin_date,end_date,master_id,subject,create_time,update_time) " +
            "value (#{name}, #{room}, #{beginDate}, #{endDate}, #{masterId}, #{subject},#{createTime},#{updateTime})")
    void save(Clazz clazz);

    @Select("select id,name,room,begin_date,end_date,master_id,subject,create_time,update_time from clazz where id = #{id}")
    Clazz getInfo(Integer id);

    void update(Clazz clazz);

    @Select("select id, name from clazz order by id")
    List<Clazz> findAllClazzs();
}
