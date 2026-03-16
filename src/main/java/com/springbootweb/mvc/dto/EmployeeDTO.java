package com.springbootweb.mvc.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.springbootweb.mvc.annotations.RoleValidation;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class EmployeeDTO {
//@NotNull(message = "Required field in Emloyee:name")
@NotBlank(message = "there should give some name")
  private String name;
@Email(message="Email should be valid")
  private String email;
@NotNull(message = "can not be null")
@Max(value=13,message = "value should be less than 13")
@Min(value = 10,message = "value should be more than 10")
  private Integer age;

  private Long id;

  @PastOrPresent(message = "should be less than or equal to current date")
  private LocalDate dateOfJoining;

  @AssertTrue(message = "employee should be active")
    @JsonProperty("isActive")
  private Boolean isActive;

   // @Pattern(regexp = "^(ADMIN|USER)$",message = "role should be admin or user")
    @RoleValidation
    private String user;

//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public String getEmail() {
//        return email;
//    }
//
//    public void setEmail(String email) {
//        this.email = email;
//    }
//
//    public Integer getAge() {
//        return age;
//    }
//
//    public void setAge(Integer age) {
//        this.age = age;
//    }
//
//    public LocalDate getDateOfJoining() {
//        return dateOfJoining;
//    }
//
//    public void setDateOfJoining(LocalDate dateOfJoining) {
//        this.dateOfJoining = dateOfJoining;
//    }
//
//    public Boolean getActive() {
//        return isActive;
//    }
//
//    public void setActive(Boolean active) {
//        isActive = active;
//    }


}
