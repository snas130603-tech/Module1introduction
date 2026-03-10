package com.SpringIntroduction.module1introduction.controllers;

import com.SpringIntroduction.module1introduction.DTO.employeeDTO;
import com.SpringIntroduction.module1introduction.exceptions.resourceNotFoundException;
import com.SpringIntroduction.module1introduction.service.employeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.Option;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

@RestController
@RequestMapping("/employeeDetails")
public class EmployeeController {

    private final employeeService service;

    public EmployeeController(employeeService service){
        this.service = service;
    }

//    @GetMapping(path = "/getDetails")
//    public String getEmployeeDetails(){
//        return "Hello Spring";
//    }

//    @GetMapping("/{employeeId}")
//    public employeeDTO getEmployeeDetails(@PathVariable(name = "employeeId") Long id){
//        return service.getEmployeeByID(id);
//    }

    @GetMapping("/{employeeId}")
    public ResponseEntity<employeeDTO> getEmployeeDetailsByID(@PathVariable(name = "employeeId") Long id){
        Optional<employeeDTO> employee  = service.getEmployeeDetailsByID(id);

        return employee
                .map(employeeDTO1 -> ResponseEntity.ok(employeeDTO1))
                .orElseThrow(() -> new resourceNotFoundException("Employee Not found with id " + id));
    }

//    @GetMapping("/{employeeId}")
//    public employeeDTO getEmployeeDetails(@PathVariable Long employeeId){
//        return new employeeDTO(employeeId, "Sahil", "sahil@gmail.com", 22, Date.valueOf(LocalDate.now()), true);
//    }

    @GetMapping("")
    public String details(@RequestParam(required = false) Integer age,
                           @RequestParam(required = false) String sortBy){
        return "age " + age + " Sort By " + sortBy;
    }

    @GetMapping("/getAllEmployees")
    public ResponseEntity<List<employeeDTO>> getAllEmployee(){
        return ResponseEntity.ok(service.getAllEmployees());
    }

    @PostMapping("")
    public ResponseEntity<employeeDTO> addEmployee(@RequestBody(required = false)  employeeDTO inputEmployee){
//        inputEmployee.setEmployeeId(101L);
//        return inputEmployee;

        employeeDTO saveEmployee = service.createNewEmployee(inputEmployee);

        return new ResponseEntity<>(saveEmployee, HttpStatus.CREATED);
    }

    @PostMapping("/addNewEmployee")
    public employeeDTO saveEmployee(@RequestBody @Valid employeeDTO newEmployee){
        return service.createNewEmployee(newEmployee);
    }

    @PostMapping("/addBulkEmployees")
    public List<employeeDTO> saveEmployee(@RequestBody List<employeeDTO> newEmployee){
        return service.saveAll(newEmployee);
    }

    @PutMapping("/{employeeId}")
    public ResponseEntity<employeeDTO> updateEmployee(@RequestBody employeeDTO employeeData, @PathVariable Long employeeId){

        return ResponseEntity.ok(service.updateEmployee(employeeId, employeeData));
    }

    @DeleteMapping("/{employeeId}")
    public ResponseEntity<Boolean> deleteEmployee(@PathVariable Long employeeId){
        boolean employeeFound = service.deleteEmployee(employeeId);
        if (employeeFound) return ResponseEntity.ok(true);

        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{employeeId}")
    public ResponseEntity<employeeDTO>  updatePartialEmployeeById(@RequestBody Map<String, Object> updates, @PathVariable Long employeeId){
        employeeDTO employee = service.updatePartialEmployeeById(employeeId,updates);

        if(employee == null) return ResponseEntity.notFound().build();

        return ResponseEntity.ok(employee);
    }
}
