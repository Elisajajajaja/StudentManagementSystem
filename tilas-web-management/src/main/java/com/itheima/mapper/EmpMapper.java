package com.itheima.mapper;

import com.itheima.pojo.Dept;
import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Mapper
public interface EmpMapper {

//    @Select("select e.*,d.name deptName from emp e left join dept d on e.dept_id = d.id" +
//            "where  " +
//            "order by e.update_time desc")
    List<Emp> list(EmpQueryParam empQueryParam);

    @Options(useGeneratedKeys = true,keyProperty = "id") //获取到生成的主键--主键返回功能
    @Insert("insert into emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time)" +
            "values (#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime});")
    void insert(Emp emp); //拿到主键赋值给emp.id

    void deleteByIds(List<Integer> ids);

    Emp getById(Integer id);


    void updateById(Emp emp);
//每个map有两个键值对，（pos：教研主管）（num:1)
    List<Map<String,Object>> countEmpJobData();


    List<Map<String, Integer>> getEmpGenderData();

    @Select("select id, name from emp order by id")
    List<Emp> findAllEmps();

    Emp selectByUsernameAndPassword(Emp emp);
}
