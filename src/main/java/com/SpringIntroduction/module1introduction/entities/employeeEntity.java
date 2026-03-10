package com.SpringIntroduction.module1introduction.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

@Table(name = "employees")
public class employeeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long employeeId;

    private String name;

    private String email;

    private int age;;

    private Date dateOfJoining;

    @JsonProperty("isActive")
    private boolean isActive;

    private String role;

    private Double salary;

}
