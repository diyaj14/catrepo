package com.employee.giraffe.repo;



import com.employee.giraffe.model.employeemodel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepo extends JpaRepository<employeemodel,Integer> {

}


