package com.springbootweb.mvc.controllers;

import com.springbootweb.mvc.dto.EmployeeDTO;
import com.springbootweb.mvc.entities.EmployeeEntity;
import com.springbootweb.mvc.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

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

//    @GetMapping("/{employeeId}")
//    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable(name = "employeeId") Long Id){
//   Optional<EmployeeDTO> dto=employeeService.getEmployeeById(Id);
//   return dto.map(emp->ResponseEntity.ok(emp)).orElse(ResponseEntity.notFound().build());
//return dto.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
//          if(dto==null) return ResponseEntity.notFound().build();
//return ResponseEntity.ok(dto);
    //}

    @GetMapping("/{employeeId}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable(name = "employeeId") Long Id) {
        Optional<EmployeeDTO> dto = employeeService.getEmployeeById(Id);
        return dto.map(emp -> ResponseEntity.ok(emp)).orElseThrow(()-> new NoSuchElementException("employee not found"));
        //  return dto.map(emp -> ResponseEntity.ok(emp)).orElseThrow(NoSuchElementException::new);
    }
    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<String> handleEmployeeNotFoundException(NoSuchElementException exception){
        return new ResponseEntity<>("Employee not found",HttpStatus.NOT_FOUND);
    }

//@GetMapping
//    public List<EmployeeDTO> getAllEmployees(@RequestParam(required=false,name="inputage") Integer age, @RequestParam(required = false) String sortBy){
//    return employeeService.findAll();
//}

    @GetMapping
    public ResponseEntity<List<EmployeeDTO>> getAllEmployees(@RequestParam(required = false) Integer age,@RequestParam(required = false) String sortBy){
        return
        ResponseEntity.ok(employeeService.findAll());
    }



//@PostMapping
// public String create(){
//    return "hello hello";
//}
//
//@PostMapping
//public EmployeeDTO createEmployee(@RequestBody EmployeeDTO employeeDTO){
//      return  employeeService.createEmployee(employeeDTO);
//}

    @PostMapping
    public ResponseEntity<EmployeeDTO> createEmployee(@RequestBody @Valid EmployeeDTO employeeDTO){
        return  new ResponseEntity<>(employeeService.createEmployee(employeeDTO), HttpStatus.CREATED);
    }

//@PutMapping("/{employeeId}")
//    public EmployeeDTO updateEmployeeById(@RequestBody EmployeeDTO employeeDTO, @PathVariable Long employeeId){
//      return employeeService.updateEmployeeId(employeeDTO,employeeId);
//}

    @PutMapping("/{employeeId}")
    public ResponseEntity<EmployeeDTO> updateEmployeeById(@RequestBody EmployeeDTO employeeDTO, @PathVariable Long employeeId){
        return ResponseEntity.ok(employeeService.updateEmployeeId(employeeDTO,employeeId));
    }

//@DeleteMapping("/{employeeId}")
////we can also use boolean or void
//// u can use exist method also
//    public ResponseEntity<EmployeeDTO> deleteEmployeeById(@PathVariable(name = "employeeId") Long id){
//        return ResponseEntity.ok(employeeService.deleteEmployeeById(id));
//}

@DeleteMapping("/{employeeId}")
public ResponseEntity<Boolean>  deleteEmployeeById(@PathVariable(name = "employeeId") Long id){
    boolean got=employeeService.deleteEmployeeById(id);
    if(got) return ResponseEntity.ok(true);
    return ResponseEntity.notFound().build();
}


@PatchMapping("/{employeeId}")
    public ResponseEntity<EmployeeDTO> updatePartialData(@RequestBody Map<String,Object> updates,@PathVariable Long employeeId){
        return ResponseEntity.ok(employeeService.updatePartialData(updates,employeeId));
}

}
