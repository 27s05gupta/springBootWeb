package com.springbootweb.mvc.controllers;

import com.springbootweb.mvc.dto.EmployeeDTO;
import com.springbootweb.mvc.entities.EmployeeEntity;
import com.springbootweb.mvc.services.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/employees")

public class   EmployeeController {

//@GetMapping
//    public EmployeeDTO  getHi(){
//    return new EmployeeDTO(23453L,"lal","kmlfkl",23, LocalDate.of(2025,05,23),true);
//}

  private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/{employeeId}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable(name = "employeeId") Long Id){
     EmployeeDTO dto=employeeService.getEmployeeById(Id);
     if(dto==null) return ResponseEntity.notFound().build();
return ResponseEntity.ok(dto);
    }

@GetMapping
    public List<EmployeeDTO> getAllEmployees(@RequestParam(required=false,name="inputage") Integer age, @RequestParam(required = false) String sortBy){
    return employeeService.findAll();
}
//@PostMapping
// public String create(){
//    return "hello hello";
//}

@PostMapping
public void createEmployee(@RequestBody EmployeeEntity employeeEntity){
        employeeService.createEmployee(employeeEntity);
}

@PutMapping("/{employeeId}")
    public EmployeeDTO updateEmployeeById(@RequestBody EmployeeDTO employeeDTO, @PathVariable Long employeeId){
      return employeeService.updateEmployeeId(employeeDTO,employeeId);
}

@DeleteMapping("/{employeeId}")
//we can also use boolean or void
// u can use exist method also
    public EmployeeDTO deleteEmployeeById(@PathVariable(name = "employeeId") Long id){
        return employeeService.deleteEmployeeById(id);
}

@PatchMapping("/{employeeId}")
    public EmployeeDTO updatePartialData(@RequestBody Map<String,Object> updates,@PathVariable Long employeeId){
        return employeeService.updatePartialData(updates,employeeId);
}

}
