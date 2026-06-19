package com.employee.giraffe.mapper;

import com.employee.giraffe.dto.EmployeeRequest;
import com.employee.giraffe.dto.EmployeeResponse;
import com.employee.giraffe.model.EmployeeModel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;

@Mapper(componentModel="spring")
public interface UserMapper {
    EmployeeModel toEntity(EmployeeRequest request);
    @Mapping(source = "department.id", target = "department_id")
    @Mapping(source = "department.department", target = "department_name")
    EmployeeResponse toResponse(EmployeeModel entity);
    List<EmployeeResponse> toResponseList(List<EmployeeModel> entities);
}
