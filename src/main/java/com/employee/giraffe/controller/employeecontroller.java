package com.employee.giraffe.controller;


import com.employee.giraffe.Service.empService;
import com.employee.giraffe.dto.EmployeeRequest;
import com.employee.giraffe.dto.EmployeeResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;




@RestController
public class employeecontroller {

    @Autowired
    private empService empService;

    @PostMapping("/insert")
    public ResponseEntity<EmployeeResponse> insert(@Valid @RequestBody EmployeeRequest request) {
        return empService.insert(request);
    }

    @GetMapping("/read/{id}")
    public ResponseEntity<EmployeeResponse> readEmpById(@PathVariable Integer id) {
        EmployeeResponse response = empService.readEmpId(id);
        return response != null ? ResponseEntity.ok(response) : ResponseEntity.notFound().build();
    }

    @GetMapping("/read")
    public ResponseEntity<Page<EmployeeResponse>>
    read(@RequestParam(defaultValue = "0") int Page, @RequestParam(defaultValue = "3") int Size,
         @RequestParam(defaultValue="id") String Sortby,@RequestParam(defaultValue="asc") String SortDir) {
        return ResponseEntity.ok(empService.readAll(Page, Size,Sortby,SortDir));
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        return empService.delete(id);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<EmployeeResponse> update(@Valid @RequestBody EmployeeRequest request, @PathVariable Integer id) {
        return empService.updateEmployee(request, id);
    }

}

