package com.springbootweb.mvc.controllers;

import com.springbootweb.mvc.dto.EmployeeDTO;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

//@GetMapping
//    public EmployeeDTO  getHi(){
//    return new EmployeeDTO(23453L,"lal","kmlfkl",23, LocalDate.of(2025,05,03),true);
//}

@GetMapping("/{employeeId}")
    public String getDetails(@PathVariable(name = "employeeId") Long Id){
    return "hi"+Id;
}

@GetMapping()
    public String getAllEmployees(@RequestParam(required=false) Integer age){
    return "hi age"+age;
}







}
