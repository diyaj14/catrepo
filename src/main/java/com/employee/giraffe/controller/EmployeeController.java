package com.employee.giraffe.controller;

import com.employee.giraffe.service.AuthService;
import com.employee.giraffe.service.EmpService;
import com.employee.giraffe.dto.ApiResponse;
import com.employee.giraffe.dto.AuthRequest;
import com.employee.giraffe.dto.EmployeeRequest;
import com.employee.giraffe.dto.EmployeeResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class EmployeeController {
    private final EmpService empService;
    private final AuthService authService;

    @PostMapping("/insert")
    public ApiResponse<EmployeeResponse> insert(@Valid @RequestBody EmployeeRequest request) {
        return empService.insert(request);
    }

    @GetMapping("/read/{id}")
    public ApiResponse<EmployeeResponse> readEmpById(@PathVariable Integer id, @AuthenticationPrincipal OAuth2User user) {
        System.out.println(user.getAttributes());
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

    @PostMapping("/auth/signup")
    public ResponseEntity<String> signup(@RequestBody AuthRequest authRequest){
        return authService.register(authRequest);
    }

    @GetMapping("/search")
    public ApiResponse<List<EmployeeResponse>> search(@RequestParam(required = false) Integer id,
                                                      @RequestParam(required = false) String domain,
                                                      @RequestParam(required = false) String name) {
        return empService.search(id,name,domain);
    }

}
