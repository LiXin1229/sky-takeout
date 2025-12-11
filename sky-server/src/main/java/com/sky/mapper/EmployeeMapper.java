package com.sky.mapper;

import com.sky.annotation.AutoFill;
import com.sky.dto.EmployeePageDTO;
import com.sky.entity.Employee;
import com.sky.enums.OperationType;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface EmployeeMapper {
    // 根据用户名查询员工
    @Select("select * from employee where username = #{username}")
    Employee getByUsername(String username);

    // 新增员工
    @AutoFill(OperationType.INSERT)
    void addEmployee(Employee employee);

    // 分页查询员工
    List<Employee> getEmployees(EmployeePageDTO employeePageDTO);

    // 修改员工状态
    @AutoFill(OperationType.UPDATE)
    void updateEmployee(Employee employee);

    // 根据ID查询员工
    @Select("select * from employee where id = #{id}")
    Employee getEmployeeDetail(long id);
}
