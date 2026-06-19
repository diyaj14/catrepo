package com.employee.giraffe.repo;

import com.employee.giraffe.model.Department;
import com.employee.giraffe.model.EmployeeModel;
import com.employee.giraffe.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface DeptRepo extends JpaRepository<Department,Integer> {
}
