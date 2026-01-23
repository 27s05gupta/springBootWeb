package com.springbootweb.mvc.controllers;

import com.springbootweb.mvc.dto.EmployeeDTO;
import com.springbootweb.mvc.entities.EmployeeEntity;
import com.springbootweb.mvc.repositories.EmployeeRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/employees")

public class EmployeeController {

//@GetMapping
//    public EmployeeDTO  getHi(){
//    return new EmployeeDTO(23453L,"lal","kmlfkl",23, LocalDate.of(2025,05,03),true);
//}

    private final EmployeeRepository employeeRepository;

    public EmployeeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }


    @GetMapping("/{employeeId}")
    public String getDetails(@PathVariable(name = "employeeId") Long Id){
    return "hi"+Id;
}

@GetMapping
    public List<EmployeeEntity> getAllEmployees(@RequestParam(required=false,name="inputage") Integer age, @RequestParam(required = false) String sortBy){
    return employeeRepository.findAll();
}
//@PostMapping
// public String create(){
//    return "hello hello";
//}

@PostMapping
public void createEmployee(@RequestBody EmployeeEntity employeeEntity){
        employeeRepository.save(employeeEntity);
}







}
