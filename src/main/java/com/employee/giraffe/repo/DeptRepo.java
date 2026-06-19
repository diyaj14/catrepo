package com.employee.giraffe.repo;

import com.employee.giraffe.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;


public interface DeptRepo extends JpaRepository<Department,Integer> {
}
