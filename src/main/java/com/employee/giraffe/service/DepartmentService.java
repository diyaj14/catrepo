package com.employee.giraffe.service;

import com.employee.giraffe.dto.ApiResponse;
import com.employee.giraffe.dto.PaginationMetadata;
import com.employee.giraffe.model.Department;
import com.employee.giraffe.repo.DeptRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentService {
    private final DeptRepo DeptRepo;

    //read by id
    public ApiResponse<Department> readDeptId(Integer id) {
        Department dept= DeptRepo.findById(id).orElse(null);
        if (dept==null){
            return new ApiResponse<>("failed","No employee found",null,null);
        }
        return new ApiResponse<>("success","Employee retrieved",dept,null);
    }
    //insert a department
    public ApiResponse<Department> insert(Department dept) {
        if (DeptRepo.existsById(dept.getId())) {
            return new ApiResponse<>("failed", "this dept id already exsists", null, null);
        }
        Department department = new Department();
        department.setId(dept.getId());
        department.setDepartment(dept.getDepartment());
        DeptRepo.save(department);
        return new ApiResponse<>("sucess","inserted employee sucessfully",department,null);
    }

    public ResponseEntity<ApiResponse<List<Department>>>readAll(int page, int size, String sortBy, String sortDir) {
        Sort sort = null;
        if(sortDir.equalsIgnoreCase(Sort.Direction.DESC.name())) {
            sort = Sort.by(sortBy).descending();
        }else {
            sort = Sort.by(sortBy).ascending();
        }
        Pageable pageable = PageRequest.of(page,size,sort);
        Page<Department> models = DeptRepo.findAll(pageable);
        PaginationMetadata metadata = new PaginationMetadata(
                models.getNumber(),
                models.getSize(),
                models.getTotalElements(),
                models.getTotalPages(),
                models.isFirst(),
                models.isLast()
        );
        ApiResponse<List<Department>> responses = new ApiResponse<>("success","User retieved",models.getContent(),metadata);
        return ResponseEntity.ok(responses);
    }

    //delete dept by id
    public ApiResponse<Department> delete(int id) {
        Department department = DeptRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Employee with ID not found"
                ));
        DeptRepo.delete(department);
        return new ApiResponse<>("success","Emplpoyee deleted succesfully",department, null);
    }

    //update dept by id
    public ApiResponse<Department> update(Department request, Integer id) {
        Department dept = DeptRepo.findById(id).orElse(null);
        if (dept == null) {
            return new ApiResponse<>("failed","no emplopyee exsists",dept,null);
        }
        dept.setDepartment(request.getDepartment());
        DeptRepo.save(dept);
        return new ApiResponse<>("sucess","Updated",dept,null);
    }
}
