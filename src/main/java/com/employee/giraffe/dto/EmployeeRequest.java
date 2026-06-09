package com.employee.giraffe.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class EmployeeRequest {

    @Min(value=1,message= "Id cant be blank you fish!")
    private int id;

    @NotBlank(message = "Are you nameless or wot??")
    private String name;

    @NotBlank(message = "Domain name cannot be blank")
    private String domain;

    @NotNull(message = "U have entered a null value")
    @PositiveOrZero(message = "How in the fish are u even in the industry!")
    private Integer experience;

    @Past(message = "Date of birth must be a date in the past")
    @NotNull(message = "Employee dob cannot be blank")
    private LocalDateTime dob;

    @NotNull(message = "Joined date cannot be blank")
    @PastOrPresent(message = "You ain't a time traveller lad!")
    private LocalDateTime joined;


}
