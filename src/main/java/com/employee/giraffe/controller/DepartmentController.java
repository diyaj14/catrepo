package com.employee.giraffe.controller;

import com.employee.giraffe.service.DepartmentService;
import com.employee.giraffe.dto.ApiResponse;
import com.employee.giraffe.model.Department;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequiredArgsConstructor

public class DepartmentController {

    private final DepartmentService departmentService;

    @PostMapping("/insertdept")
    public ApiResponse<Department> insertDept(@Valid @RequestBody Department request) {
        return departmentService.insert(request);
    }

    @GetMapping("/readdept/{id}")
    public ApiResponse<Department> readDeptById(@PathVariable Integer id) {
        return departmentService.readDeptId(id);
    }

    @GetMapping("/readdept")
    public ResponseEntity<ApiResponse<List<Department>>>
    readDept(@RequestParam(defaultValue = "0") int Page, @RequestParam(defaultValue = "3") int Size,
         @RequestParam(defaultValue="id") String Sortby, @RequestParam(defaultValue="asc") String SortDir) {
        return departmentService.readAll(Page, Size,Sortby,SortDir);
    }

    @DeleteMapping("/deletedept/{id}")
    public ApiResponse<Department> deleteDept(@PathVariable Integer id) {
        return departmentService.delete(id);
    }

    @PutMapping("/updatedept/{id}")
    public ApiResponse<Department> updateDept(@Valid @RequestBody Department request, @PathVariable Integer id) {
        System.out.println("inside update");
        return departmentService.update(request, id);
    }
}
