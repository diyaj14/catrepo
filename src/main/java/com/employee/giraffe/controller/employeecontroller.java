package com.employee.giraffe.controller;


import com.employee.giraffe.Service.empService;
import com.employee.giraffe.model.employeemodel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class employeecontroller {

    @Autowired
    private empService empService;

    //take data from user
    @PostMapping("/insert")
    public employeemodel insert(@RequestBody employeemodel employee){
        return empService.insert(employee);

    }

    //search for data as given by the id from user
    @GetMapping("/read/{id}")
    public employeemodel readEmpById(@PathVariable("id") Integer id){
        return empService.readEmpId(id);
    }

    //get all data
    @GetMapping("/read")
    public List<employeemodel> read(){
        return empService.readAll();
    }

    //deletedata
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id){
        return empService.delete(id);
    }

    //update data
//    @PutMapping("/departments/{id}")
//    public DepartmenupdateDepartment(@RequestBody Department department,
//                     @PathVariable("id") Long departmentId)
//    {
//        return departmentService.updateDepartment(
//                department, departmentId);
//    }
    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@RequestBody employeemodel employee, @PathVariable("id") Integer id){
        return empService.updateEmployee(employee,id);


    }
}

