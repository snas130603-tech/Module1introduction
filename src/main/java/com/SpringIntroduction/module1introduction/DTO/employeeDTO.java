package com.SpringIntroduction.module1introduction.DTO;

import com.SpringIntroduction.module1introduction.annotations.employeeRoleValidation;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class employeeDTO {

    private Long employeeId;

    @NotEmpty(message = "Name of employee cannot be empty")
    @Size(min = 3, max = 10, message = "Number of characters cannot exceed the given length")
    private String name;

    @Email(message = "email should be the valid email")
    private String email;

    @NotBlank(message = "Age of employee cannot be blank")
    private int age;;

    @PastOrPresent(message = "DateofJoining field in employee cannot be in the future")
    private Date dateOfJoining;

    @NotBlank(message = "Role of employee cannot be blank")
//    @Pattern(regexp = "^(ADMIN|USER)$", message = "Role of employee can be USER or ADMIN")
    @employeeRoleValidation
    private String role;

    @NotNull() @Positive(message = "salary of employee should be positive")
    @Digits(integer = 6, fraction = 2, message = "The salary can be in form XXXXXX.YY")
    private Integer salary;

    @AssertTrue(message = "Employee Should be active")
    @JsonProperty("isActive")
    private boolean isActive;

}
