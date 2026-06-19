package com.employee.giraffe.repo;

import com.employee.giraffe.model.EmployeeModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EmployeeRepo extends JpaRepository<EmployeeModel,Integer> {
    List<EmployeeModel> findByDomain(String domain);
    List<EmployeeModel> findByName(String name);
    @Query(value = "SELECT e FROM EmployeeModel e JOIN FETCH e.department",
           countQuery = "SELECT COUNT(e) FROM EmployeeModel e")
    Page<EmployeeModel> findAllWithDepartment(Pageable pageable);
}


