package com.springbootweb.mvc.controllers;

import com.springbootweb.mvc.dto.EmployeeDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
public class EmployeeController {

@GetMapping
    public EmployeeDTO  getHi(){
    return new EmployeeDTO(23453L,"lal","kmlfkl",23, LocalDate.of(2025,05,03),true);
}

@GetMapping("/employees/{employeeId}")
    public String getDetails(@PathVariable(name = "employeeId") Long Id){
    return "hi"+Id;
}

@GetMapping("/employees")
    public String getAllEmployees(@RequestParam Integer age){
    return "hi age"+age;
}







}
