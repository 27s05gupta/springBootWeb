package com.springbootweb.mvc.services;

import com.springbootweb.mvc.configs.MapperConfig;
import com.springbootweb.mvc.dto.EmployeeDTO;
import com.springbootweb.mvc.entities.EmployeeEntity;
import com.springbootweb.mvc.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.data.util.ReflectionUtils;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final ModelMapper mapper;

    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper mapper) {
        this.employeeRepository = employeeRepository;
        this.mapper = mapper;
    }


    public EmployeeDTO getEmployeeById(Long id) {
        EmployeeEntity employeeEntity= employeeRepository.findById(id).orElse(null);
        //instead of .orElse(null);.. we can handle it in controller with ResponseEntity
  return mapper.map(employeeEntity,EmployeeDTO.class);
       // EmployeeEntity employeeEntity= employeeRepository.findById(id).orElse(null);
       // return employeeRepository.findById(id).orElseThrow();
       //return new EmployeeDTO(employeeEntity.getId(),employeeEntity.getName(),employeeEntity.getEmail(),employeeEntity.getAge(),employeeEntity.getDateOfJoining(),employeeEntity.getIsActive());
    }

    public List<EmployeeDTO> findAll(){
        List<EmployeeEntity> employeeEntities=employeeRepository.findAll();
        return employeeEntities.stream()
                .map(employeeEntity -> mapper.map(employeeEntity,EmployeeDTO.class))
                .collect(Collectors.toList());
    }

    public boolean isExistByEmployeeId(Long employeeId){
        return employeeRepository.existsById(employeeId);
    }

    public void createEmployee(EmployeeEntity employeeDTO) {
        EmployeeEntity employeeEntity=mapper.map(employeeDTO,EmployeeEntity.class);
        employeeRepository.save(employeeEntity);
    }

    public EmployeeDTO updateEmployeeId( EmployeeDTO employeeDTO, Long employeeId) {


        boolean exists=employeeRepository.existsById(employeeId);
        if(exists){
            EmployeeEntity employeeEntity=mapper.map(employeeDTO,EmployeeEntity.class);
            employeeEntity.setId(employeeId);
            EmployeeEntity saved=  employeeRepository.save(employeeEntity);
            return mapper.map(saved,EmployeeDTO.class);
        }
        else{
            EmployeeEntity employeeEntity=mapper.map(employeeDTO,EmployeeEntity.class);
            EmployeeEntity saved=  employeeRepository.save(employeeEntity);
            return mapper.map(saved,EmployeeDTO.class);
        }
       }

    public EmployeeDTO deleteEmployeeById(Long id) {

            EmployeeEntity employeeEntity = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("not found"));
            EmployeeDTO employeeDTO = mapper.map(employeeEntity, EmployeeDTO.class);

            employeeRepository.deleteById(id);
            return employeeDTO;


    }

//    public EmployeeDTO updatePartialData(Map<String, Object> updates, Long employeeId) {
//        boolean exist=isExistByEmployeeId(employeeId);
//        if(!exist) return null;
//        EmployeeEntity employeeEntity =employeeRepository.findById(employeeId).get();
//        updates.forEach((field,value)-> {
//            Field fieldToBeUpdated = ReflectionUtils.findRequiredField(EmployeeEntity.class, field);
//            fieldToBeUpdated.setAccessible(true);
//            ReflectionUtils.setField(fieldToBeUpdated, employeeEntity, value);
//        });
//        employeeRepository.save(employeeEntity);
//        return  mapper.map(employeeEntity,EmployeeDTO.class);
//    }

    public EmployeeDTO updatePartialData(Map<String, Object> updates, Long employeeId) {
        boolean exist=isExistByEmployeeId(employeeId);
        if(!exist) return null;
        EmployeeEntity employeeEntity=employeeRepository.findById(employeeId).get();
        updates.forEach((key,value)->{
            Field fieldTOBeUpdated=ReflectionUtils.findRequiredField(EmployeeEntity.class,key);
fieldTOBeUpdated.setAccessible(true);
ReflectionUtils.setField(fieldTOBeUpdated,employeeEntity,value);});
return mapper.map(employeeRepository.save(employeeEntity),EmployeeDTO.class);

        }
    }


