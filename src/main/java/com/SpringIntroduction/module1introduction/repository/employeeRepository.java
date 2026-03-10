package com.SpringIntroduction.module1introduction.repository;

import com.SpringIntroduction.module1introduction.DTO.employeeDTO;
import com.SpringIntroduction.module1introduction.entities.employeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface employeeRepository extends JpaRepository<employeeEntity, Long> {


}
