package com.employee.giraffe.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeRequest {

    @Min(value=1,message= "Id cant be blank you fish!")
    private int id;

    @NotBlank(message = "Are you nameless or wot??")
    private String name;

    @NotBlank(message = "Domain name cannot be blank")
    private String domain;


    @Past(message = "Date of birth must be a date in the past")
    @NotNull(message = "Employee dob cannot be blank")
    private LocalDateTime dob;

    @NotNull(message = "Joined date cannot be blank")
    @PastOrPresent(message = "You ain't a time traveller lad!")
    private LocalDateTime joined;


}
