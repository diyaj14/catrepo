package com.employee.giraffe.Service;

import com.employee.giraffe.dto.EmployeeRequest;
import com.employee.giraffe.dto.EmployeeResponse;
import com.employee.giraffe.mapper.Usermapper;
import com.employee.giraffe.model.employeemodel;
import com.employee.giraffe.repo.employerepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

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
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }

        emp.setJoined(LocalDateTime.now());
        emp.setSalary(calcSalary(emp.getExperience()));
        emp = employerepo.save(emp);
        return new ResponseEntity<>(usermapper.toResponse(emp), HttpStatus.OK);
    }

    public ResponseEntity<List<EmployeeResponse>> readAll() {
        List<employeemodel> models = employerepo.findAll();
        List<EmployeeResponse> responses = usermapper.toResponseList(models);
        return new ResponseEntity<>(responses, HttpStatus.OK);
    }

    public String delete(int id) {
        try {
            Optional<employeemodel> employee = employerepo.findById(id);
            if (employee.isEmpty()) {
                throw new RuntimeException("Employee with ID " + id + " not found");
            }

            employerepo.deleteById(id);
            return "Employee with ID " + id + " was successfully deleted.";

        } catch (RuntimeException e) {
            System.out.println("exception pidcheee,illatha id delete cheyan patullaa!!");
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage(), e);
        }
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
