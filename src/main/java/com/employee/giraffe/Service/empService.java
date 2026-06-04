package com.employee.giraffe.Service;

import com.employee.giraffe.model.employeemodel;
import com.employee.giraffe.repo.employerepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class empService {
    @Autowired
    private employerepo employerepo;

    public employeemodel readEmpId(int id) {
        return employerepo.findById(id).orElse(null);
    }

    public ResponseEntity<?> insert(employeemodel employee) {
        List<employeemodel> employees =employerepo.findAll();
        for(employeemodel emp: employees){
            if (emp.getId()==employee.getId()){
                return new ResponseEntity<>("Employee with this ID already exists.", HttpStatus.BAD_REQUEST);
            }
        }

        employeemodel savedEmployee = employerepo.save(employee);
        return new ResponseEntity<>(savedEmployee,HttpStatus.CREATED);
    }

    public List<employeemodel> readAll() {
        return employerepo.findAll();
    }

    public String delete(int id) {
        employerepo.deleteById(id);
        return "Employee with ID " + id + " was successfully deleted.";
    }

    public ResponseEntity<?> updateEmployee(employeemodel employee, Integer id) {
        employeemodel emp = employerepo.findById(id).orElse(null);
        if(emp==null){
            return new ResponseEntity<> (HttpStatus.NOT_FOUND);
        }
        employee.setId(id);
        if (employee.getName()!=null) {
            emp.setName(employee.getName());
        }
        if(employee.getSalary()!=0) {
            emp.setSalary(employee.getSalary());
        }
        if(employee.getDomain()!=null) {
            emp.setDomain(employee.getDomain());
        }

        employerepo.save(emp);
        return new ResponseEntity<> (emp,HttpStatus.ACCEPTED);
    }
}
