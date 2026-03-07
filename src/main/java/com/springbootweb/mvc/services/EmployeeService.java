package com.springbootweb.mvc.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.springbootweb.mvc.configs.MapperConfig;
import com.springbootweb.mvc.dto.EmployeeDTO;
import com.springbootweb.mvc.entities.EmployeeEntity;
import com.springbootweb.mvc.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;
import org.springframework.web.server.ResponseStatusException;

import java.lang.reflect.Field;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final ModelMapper mapper;

    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper mapper) {
        this.employeeRepository = employeeRepository;
        this.mapper = mapper;
    }


    public Optional<EmployeeDTO> getEmployeeById(Long id) {
//       Optional<EmployeeEntity> employeeEntity= employeeRepository.findById(id);
//        return employeeEntity.map(emp-> mapper.map(emp,EmployeeDTO.class));

        return employeeRepository.findById(id).map(emp-> mapper.map(emp,EmployeeDTO.class));
    }


//
//    public Optional<EmployeeDTO> getEmployeeById(Long id) {
//
//        return employeeRepository.findById(id).map(employeeEntity1 -> mapper.map(employeeEntity1,EmployeeDTO.class));


//        Optional<EmployeeEntity> employeeEntity= employeeRepository.findById(id)
//               // .orElse(null)
//                ;
//        //instead of .orElse(null);.. we can handle it in controller with ResponseEntity
//  return employeeEntity.map(employeeEntity1->mapper.map(employeeEntity1,EmployeeDTO.class));

       // return employeeRepository.findById(id).orElseThrow();
       //return new EmployeeDTO(employeeEntity.getId(),employeeEntity.getName(),employeeEntity.getEmail(),employeeEntity.getAge(),employeeEntity.getDateOfJoining(),employeeEntity.getIsActive());
    //}

    public List<EmployeeDTO> findAll(){
        List<EmployeeEntity> employeeEntities=employeeRepository.findAll();
        return employeeEntities.stream()
                .map(employeeEntity -> mapper.map(employeeEntity,EmployeeDTO.class))
                .collect(Collectors.toList());
    }

    public boolean isExistByEmployeeId(Long employeeId){
        return employeeRepository.existsById(employeeId);
    }

    public EmployeeDTO createEmployee(EmployeeDTO employeeDTO) {
        EmployeeEntity employeeEntity=mapper.map(employeeDTO,EmployeeEntity.class);
       return mapper.map(employeeRepository.save(employeeEntity),EmployeeDTO.class);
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

//    public EmployeeDTO deleteEmployeeById(Long id) {
//
//            EmployeeEntity employeeEntity = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("not found"));
//            EmployeeDTO employeeDTO = mapper.map(employeeEntity, EmployeeDTO.class);
//
//            employeeRepository.deleteById(id);
//            return employeeDTO;
//
//
//    }

    public boolean deleteEmployeeById(Long id) {

        isExistByEmployeeId(id);
        employeeRepository.deleteById(id);
        return true;

    }



//    public EmployeeDTO updatePartialData(Map<String, Object> updates, Long employeeId) {
//        boolean exist=isExistByEmployeeId(employeeId);
//        if(!exist) return null;9
//        EmployeeEntity employeeEntity =employeeRepository.findById(employeeId).get();
//        updates.forEach((field,value)-> {
//            Field fieldToBeUpdated = ReflectionUtils.findRequiredField(EmployeeEntity.class, field);
//            fieldToBeUpdated.setAccessible(true);
//            ReflectionUtils.setField(fieldToBeUpdated, employeeEntity, value);
//        });
//        employeeRepository.save(employeeEntity);
//        return  mapper.map(employeeEntity,EmployeeDTO.class);
//    }

//    public EmployeeDTO updatePartialData(Map<String, Object> updates, Long employeeId) {
//        boolean exist=isExistByEmployeeId(employeeId);
//        if(!exist) return null;
//        EmployeeEntity employeeEntity=employeeRepository.findById(employeeId).get();
//        updates.forEach((key,value)->{
//            Field fieldTOBeUpdated=ReflectionUtils.findRequiredField(EmployeeEntity.class,key);
//fieldTOBeUpdated.setAccessible(true);
//ReflectionUtis.setField(fieldTOBeUpdated,employeeEntity,value);});
//return mapper.map(employeeRepository.save(employeeEntity),EmployeeDTO.class);
//
//        }


    public EmployeeDTO updatePartialData(Map<String, Object> updates, Long employeeId) {

        EmployeeEntity employeeEntity=   employeeRepository.findById(employeeId).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"employee not found")) ;
        Set<String> allowed=Set.of("name","email","age","dateOfJoining","isActive");
        ObjectMapper mappperLocal =new ObjectMapper();
        updates.forEach((key,value)->{

                if(!allowed.contains(key)){
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"field not updatable"+key);
                }
                Field field= ReflectionUtils.findField(EmployeeEntity.class,key);
                if(field==null){
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unknown field: " + key);
                }
                ReflectionUtils.makeAccessible(field);
                ReflectionUtils.setField(field,EmployeeEntity.class,value);

        });

        return mapper.map(employeeRepository.save(employeeEntity),EmployeeDTO.class);


    }
    }