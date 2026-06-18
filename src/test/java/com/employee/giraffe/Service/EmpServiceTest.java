package com.employee.giraffe.Service;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.junit.jupiter.api.Assertions.assertEquals;

import com.employee.giraffe.mapper.UserMapper;
import com.employee.giraffe.repo.EmployeeRepo;
import org.mockito.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import com.employee.giraffe.model.employeemodel;
import com.employee.giraffe.dto.EmployeeRequest;
import com.employee.giraffe.dto.EmployeeResponse;
import com.employee.giraffe.dto.ApiResponse;
import com.employee.giraffe.mapper.UserMapper;
import com.employee.giraffe.repo.EmployeeRepo;
//import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import java.time.Clock;
import java.time.Instant;
import static org.mockito.Mockito.when;
import java.time.LocalDateTime;
import java.time.ZoneId;

import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class EmpServiceTest {
    @Mock
    private EmployeeRepo employeeRepo;
    @Mock
    private UserMapper usermapper;
    @Mock
    private Clock clock;
    @InjectMocks
    private EmpService empService;
    //give time(by freezing time)
    private void setFixedClock(String fixedDateTime){
        LocalDateTime fixed=LocalDateTime.parse(fixedDateTime);
        Instant instant= fixed.atZone(ZoneId.systemDefault()).toInstant();
        when(clock.instant()).thenReturn(instant);
        when(clock.getZone()).thenReturn(ZoneId.systemDefault());

    }
    @ParameterizedTest
    @CsvSource({
            "2026-06-10T00:00:00, 0",
            "2025-06-10T00:00:00,365000",
            "2024-06-10T00:00:00, 730000"
    })


    public void TestClacSalary(String joinedDate,long expectedSalary){
        //ARRANGE
        //1.Request from employee
        EmployeeRequest request = new EmployeeRequest();
        request.setId(1);
        request.setName("Test");
        request.setDomain("IT");
        request.setDob(LocalDateTime.of(1990,1,1,0,0));
        request.setJoined(LocalDateTime.parse(joinedDate));
        //2.set clock value
        setFixedClock("2026-06-10T12:00:00");
        //3.create an employee model
        employeemodel fakeEntity = new employeemodel();
        fakeEntity.setId(1);
        fakeEntity.setJoined(request.getJoined());
        //4.Setting things up to drive test
        when(usermapper.toEntity(request)).thenReturn(fakeEntity);
        when(employeeRepo.existsById(1)).thenReturn(false);
        when(employeeRepo.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        when(usermapper.toResponse(any())).thenReturn(new EmployeeResponse());
        ArgumentCaptor<employeemodel> captor = ArgumentCaptor.forClass(employeemodel.class);
        //ACT
        ApiResponse<EmployeeResponse> result = empService.insert(request);
        verify(employeeRepo).save(captor.capture());
        employeemodel savedEntity = captor.getValue();
        //ASSERT
        assertEquals(expectedSalary, savedEntity.getSalary());
    }












    }
