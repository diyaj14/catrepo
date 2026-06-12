package com.employee.giraffe.controller;


import com.employee.giraffe.Service.empService;
import com.employee.giraffe.dto.ApiResponse;
import com.employee.giraffe.dto.EmployeeRequest;
import com.employee.giraffe.dto.EmployeeResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class employeecontroller {

    @Autowired
    private empService empService;

    @PostMapping("/insert")
    public ApiResponse<EmployeeResponse> insert(@Valid @RequestBody EmployeeRequest request) {
        return empService.insert(request);
    }

    @GetMapping("/read/{id}")
    public ApiResponse<EmployeeResponse> readEmpById(@PathVariable Integer id) {
        return empService.readEmpId(id);
    }

    @GetMapping("/read")
    public ResponseEntity<ApiResponse<List<EmployeeResponse>>>
    read(@RequestParam(defaultValue = "0") int Page, @RequestParam(defaultValue = "3") int Size,
         @RequestParam(defaultValue="id") String Sortby,@RequestParam(defaultValue="asc") String SortDir) {
        return empService.readAll(Page, Size,Sortby,SortDir);
    }

    @DeleteMapping("/delete/{id}")
    public ApiResponse<EmployeeResponse> delete(@PathVariable Integer id) {
        return empService.delete(id);
    }

    @PutMapping("/update/{id}")
    public ApiResponse<EmployeeResponse> update(@Valid @RequestBody EmployeeRequest request, @PathVariable Integer id) {
        return empService.updateEmployee(request, id);
    }
    @GetMapping("/welcome/{name}")
    public ApiResponse<?> welcome(@PathVariable String name){
        return empService.welcome(name);
    }
}

