package com.employee.giraffe.service;

import java.time.Clock;
import com.employee.giraffe.dto.ApiResponse;
import com.employee.giraffe.dto.EmployeeRequest;
import com.employee.giraffe.dto.EmployeeResponse;
import com.employee.giraffe.dto.PaginationMetadata;
import com.employee.giraffe.mapper.UserMapper;
import com.employee.giraffe.model.EmployeeModel;
import com.employee.giraffe.repo.EmployeeRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.domain.Pageable;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmpService {

    private final EmployeeRepo employeeRepo;
    private final UserMapper usermapper;
    private Clock clock;

    public ApiResponse<EmployeeResponse> readEmpId(int id) {
        EmployeeResponse employee= employeeRepo.findById(id)
                .map(usermapper::toResponse)
                .orElse(null);
        if (employee==null){
              return new ApiResponse<>("failed","No employee found",null,null);
        }
        return new ApiResponse<>("success","Employee retrieved",employee,null);
    }

    public ApiResponse<EmployeeResponse> insert(EmployeeRequest request) {
        EmployeeModel emp = usermapper.toEntity(request);
        if (employeeRepo.existsById(emp.getId())) {
            return new ApiResponse<>("failed", "employee with this id already exsists", null, null);
        }
        emp.setExperience(calcSalary(request.getJoined()).get("experience"));
        emp.setSalary(calcSalary(request.getJoined()).get("salary"));
        emp = employeeRepo.save(emp);
        EmployeeResponse dto=usermapper.toResponse(emp);
        return new ApiResponse<>("sucess","inserted employee sucessfully",dto,null);
    }

    public ResponseEntity<ApiResponse<List<EmployeeResponse>>> readAll(int page, int size, String sortBy, String sortDir) {
        Sort sort = null;
        if(sortDir.equalsIgnoreCase(Sort.Direction.DESC.name())) {
                   sort = Sort.by(sortBy).descending();
        }else {
                   sort = Sort.by(sortBy).ascending();
        }
        Pageable pageable = PageRequest.of(page,size,sort);
        Page<EmployeeModel> models = employeeRepo.findAllWithDepartment(pageable);
        List<EmployeeResponse> dto=models.map(usermapper::toResponse).getContent();
        PaginationMetadata metadata = new PaginationMetadata(
                models.getNumber(),
                models.getSize(),
                models.getTotalElements(),
                models.getTotalPages(),
                models.isFirst(),
                models.isLast()
        );
        ApiResponse<List<EmployeeResponse>> responses = new ApiResponse<>("success","User retieved",dto,metadata);
        return ResponseEntity.ok(responses);
    }

    public ApiResponse<EmployeeResponse> delete(int id) {
        EmployeeModel employee = employeeRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Employee with ID not found"
                ));
        EmployeeResponse emp=usermapper.toResponse(employee);
        employeeRepo.delete(employee);
        return new ApiResponse<>("success","Emplpoyee deleted succesfully",emp, null);
    }

    public ApiResponse<EmployeeResponse> updateEmployee(EmployeeRequest request, Integer id) {
        EmployeeModel emp = employeeRepo.findById(id).orElse(null);
        EmployeeResponse employee=usermapper.toResponse(emp);
        if (emp == null) {
                return new ApiResponse<>("failed","no emplopyee exsists",employee,null);
            }

        emp.setDomain(request.getDomain());
                emp.setName(request.getName());
                emp.setExperience(calcSalary(request.getJoined()).get("experience"));
                emp.setSalary(calcSalary(request.getJoined()).get("salary"));
        employeeRepo.save(emp);
        EmployeeResponse empy=usermapper.toResponse(emp);

        return new ApiResponse<>("sucess","Updated",empy,null);
    }
        HashMap<String,Long> calcSalary(LocalDateTime joinTime) {
        Duration totalTime = Duration.between(joinTime, LocalDateTime.now(clock));
        long days = totalTime.toDays();
            HashMap<String,Long> hash=new HashMap<>();
            hash.put("salary",days*1000);
            hash.put("experience",days/365);
        return hash;
    }

    public static ApiResponse<?> welcome(String name){
        return new ApiResponse<>("success","Wishing you a great journey ", "Welcome " + name,null);
    }

    public ApiResponse<List<EmployeeResponse>> search(Integer id, String name, String domain) {
        List<EmployeeModel> employees;
/* A switch expression wouldn't improve readability or performance for this case. If you really wanted to use switch, you'd need to
     precompute a discriminator:
     var discriminator = id != null ? "id" :
                        name != null && !name.isBlank() ? "name" :
                        domain != null && !domain.isBlank() ? "domain" : "none";
     switch (discriminator) { ... }
      But that's objectively worse — more code, no performance gain. Keep the if-else.
*/
        if (id != null) {
            EmployeeModel emp = employeeRepo.findById(id).orElse(null);
            employees = emp != null ? List.of(emp) : List.of();
        } else if (name != null && !name.isBlank()) {
            employees = employeeRepo.findByName(name);
        } else if (domain != null && !domain.isBlank()) {
            employees = employeeRepo.findByDomain(domain);
        } else {
            employees = List.of();
        }
        if (employees.isEmpty()) {
            return new ApiResponse<>("failed", "No employee found", null, null);
        }
        List<EmployeeResponse> result = employees.stream()
                .map(usermapper::toResponse)
                .toList();
        return new ApiResponse<>("success", "Retrieved", result, null);
    }
}
