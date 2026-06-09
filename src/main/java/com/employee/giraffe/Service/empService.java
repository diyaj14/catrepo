package com.employee.giraffe.Service;

import com.employee.giraffe.dto.EmployeeRequest;
import com.employee.giraffe.dto.EmployeeResponse;
import com.employee.giraffe.mapper.Usermapper;
import com.employee.giraffe.model.employeemodel;
import com.employee.giraffe.repo.employerepo;
import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import org.springframework.data.domain.Pageable;
import java.time.LocalDateTime;

@Service
public class empService {
    @Autowired
    private employerepo employerepo;
    @Autowired
    private Usermapper usermapper;

    public EmployeeResponse readEmpId(int id) {
        return employerepo.findById(id)
                .map(usermapper::toResponse)
                .orElse(null);
    }

    public ResponseEntity<EmployeeResponse> insert(EmployeeRequest request) {
        employeemodel emp = usermapper.toEntity(request);
        if (employerepo.existsById(emp.getId())) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
//            throw new ResponseStatusException(HttpStatus.CONFLICT,"An employee already exists.");
        }

        emp.setJoined(LocalDateTime.now());
        emp.setSalary(calcSalary(emp.getExperience()));
        emp = employerepo.save(emp);
        return new ResponseEntity<>(usermapper.toResponse(emp), HttpStatus.OK);
    }

    public Page<EmployeeResponse> readAll(int page, int size, String sortBy, String sortDir) {

        Sort sort = null;
        if( sortDir.equalsIgnoreCase(Sort.Direction.DESC.name())) {
                   sort = Sort.by(sortBy).descending();
        }else {
                   sort = Sort.by(sortBy).ascending();
        }


        Pageable pageable = PageRequest.of(page,size,sort);
        Page<employeemodel> models = employerepo.findAll(pageable);
        Page<EmployeeResponse> responses = models.map(usermapper::toResponse);
        return responses;
    }

    public String delete(int id) {
        employeemodel employee = employerepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Employee with ID not found"
                ));

        employerepo.delete(employee);
        return "Employee with ID " + id + " was successfully deleted.";
    }

    public ResponseEntity<EmployeeResponse> updateEmployee(EmployeeRequest request, Integer id) {
        employeemodel emp = employerepo.findById(id).orElse(null);

            if (emp == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }

                emp.setDomain(request.getDomain());


                emp.setName(request.getName());


                emp.setExperience(request.getExperience());
                emp.setSalary(calcSalary(request.getExperience()));

        employerepo.save(emp);
        return new ResponseEntity<>(usermapper.toResponse(emp), HttpStatus.OK);
    }

    private int calcSalary(int experience) {
        return experience == 0 ? 10000 : experience * 10000;
    }
}
