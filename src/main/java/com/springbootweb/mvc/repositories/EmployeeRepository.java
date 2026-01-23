package com.springbootweb.mvc.repositories;

import com.springbootweb.mvc.entities.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public abstract interface EmployeeRepository extends JpaRepository<EmployeeEntity,Long> {

 //   List<EmployeeEntity> findByName(String name);
}
