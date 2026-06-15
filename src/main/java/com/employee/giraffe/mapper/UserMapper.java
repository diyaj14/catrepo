package com.employee.giraffe.mapper;

import com.employee.giraffe.dto.EmployeeRequest;
import com.employee.giraffe.dto.EmployeeResponse;
import com.employee.giraffe.model.employeemodel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel="spring")
public interface UserMapper {


    employeemodel toEntity(EmployeeRequest request);

    EmployeeResponse toResponse(employeemodel entity);

    List<EmployeeResponse> toResponseList(List<employeemodel> entities);

}
