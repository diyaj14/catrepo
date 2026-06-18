package com.employee.giraffe.Controller;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.employee.giraffe.Service.EmpService;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.employee.giraffe.dto.EmployeeRequest;
import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import com.employee.giraffe.controller.EmployeeController;
import com.employee.giraffe.dto.EmployeeResponse;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.junit.jupiter.api.Test;
import com.employee.giraffe.exception.Global;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.junit.jupiter.api.extension.ExtendWith;

import com.employee.giraffe.Service.EmpService;
import com.employee.giraffe.dto.ApiResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.MediaType;
import java.time.LocalDateTime;
import java.util.List;



@ExtendWith(MockitoExtension.class)
public class EmployeeControllerTest {

   @Mock
   private EmpService empService;
   @InjectMocks
   private EmployeeController controller;

   private MockMvc mockMvc;

   private ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule());;

    @BeforeEach
    void setup() {
            mockMvc = MockMvcBuilders
            .standaloneSetup(controller)
            .setControllerAdvice(new Global())
            .build();
    }
    @Test
    void readById_FOUND() throws Exception{
        //ARRANGE
        EmployeeResponse alice = new EmployeeResponse(1,"Alice","IT",2,730000,null,null);
        ApiResponse<EmployeeResponse> apiResp = new ApiResponse<>("success","Employee retirved",alice,null);
        when(empService.readEmpId(1)).thenReturn(apiResp);
        //ACT and ASEERT
        mockMvc.perform(get("/read/{id}",1))
                .andExpect(status().isOk())
                    .andExpect(jsonPath("$.status").value("success"))
                .andExpect(jsonPath("$.data.name").value("Alice"))
                .andExpect(jsonPath("$.data.domain").value("IT"));

    }


    @Test
    void readById_whenNotFound() throws Exception {
        ApiResponse<EmployeeResponse> apiResp = new ApiResponse<>("failed", "No employee found", null, null);
        when(empService.readEmpId(99)).thenReturn(apiResp);
        mockMvc.perform(get("/read/{id}", 99))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("failed"))
                .andExpect(jsonPath("$.message").value("No employee found"));
    }

    @Test
    void insert_testSuccess() throws Exception{
        EmployeeRequest employeeRequest = new EmployeeRequest(30,"uyfdbc7yehsj", "dogs",LocalDateTime.parse("1991-07-29T00:00:00"),LocalDateTime.parse("2020-07-29T00:00:00"));
        EmployeeResponse employeeResponse = new EmployeeResponse(30, "uyfdbc7yehsj", "dogs", 5, 2143000, LocalDateTime.parse("1991-07-29T00:00:00"), LocalDateTime.parse("2020-07-29T00:00:00"));
        ApiResponse<EmployeeResponse> apiresp = new ApiResponse<>("success","inserted employee sucessfully",employeeResponse,null);
        when(empService.insert(employeeRequest)).thenReturn(apiresp);
        mockMvc.perform(post("/insert")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(employeeRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("success"))
                .andExpect(jsonPath("$.message").value("inserted employee sucessfully"));
    }

    @Test
    void insert_testFailure() throws Exception{
        EmployeeRequest emp=new EmployeeRequest(30,"uyfdbc7yehsj", "dogs",LocalDateTime.parse("1991-07-29T00:00:00"),LocalDateTime.parse("2020-07-29T00:00:00"));
        ApiResponse<EmployeeResponse> apiresp= new ApiResponse<>("fail","employee with this id already exsists",null,null);
        when(empService.insert(emp)).thenReturn(apiresp);
                mockMvc.perform(post("/insert").contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(emp)))
                .andExpect(status().isOk()).andExpect(jsonPath("$.status").value("fail")).andExpect(jsonPath("$.message").value("employee with this id already exsists"));
    }

    @Test
    void delete_testSuccess() throws Exception{
        EmployeeResponse emp=new EmployeeResponse(30,"uyfdbc7yehsj", "dogs",5,214300,LocalDateTime.parse("1991-07-29T00:00:00"), LocalDateTime.parse("2020-07-29T00:00:00"));
        ApiResponse<EmployeeResponse> apiresp= new ApiResponse<>("success", "Emplpoyee deleted succesfully", emp, null);
        when(empService.delete(30)).thenReturn(apiresp);
        mockMvc.perform(delete("/delete/{id}",30))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("success"))
                .andExpect(jsonPath("$.message").value("Emplpoyee deleted succesfully"));


    }

    @Test
    void read_testSuccess() throws Exception {
        List<EmployeeResponse> emp = Arrays.asList(
                new EmployeeResponse(1, "Alice Smith", "Engineering", 5, 50000, LocalDateTime.parse("1995-04-12T00:00:00"), LocalDateTime.parse("2021-03-15T09:30:00")),
                new EmployeeResponse(2, "Bob Jones", "Marketing", 3, 38000, LocalDateTime.parse("1998-08-23T00:00:00"), LocalDateTime.parse("2023-06-01T14:15:00")),
                new EmployeeResponse(3, "Charlie Brown", "Finance", 8, 80000, LocalDateTime.parse("1990-11-05T00:00:00"), LocalDateTime.parse("2019-11-12T08:00:00"))
        );
        ApiResponse<List<EmployeeResponse>> Apiresp = new ApiResponse<>("success", "User retieved", emp, null);
        when(empService.readAll(0, 3, "id", "asc"))
                .thenReturn(ResponseEntity.ok(Apiresp));
        mockMvc.perform(get("/read?page=0&size=3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("success"))
                .andExpect(jsonPath("$.message").value("User retieved"));

    }

    @Test
    void welcome_shouldReturnMockedResponse() {
        try (MockedStatic<EmpService> mockedService = Mockito.mockStatic(EmpService.class)) {
            ApiResponse<?> mockResponse = new ApiResponse<>("success", "Mocked message", "Mocked Welcome!", null);
            mockedService.when(() -> EmpService.welcome("Bob")).thenReturn(mockResponse);
            ApiResponse<?> result = EmpService.welcome("Bob");

            assertEquals("Mocked message", result.getMessage());
            assertEquals("Mocked Welcome!", result.getData());
        }
    }

    }







