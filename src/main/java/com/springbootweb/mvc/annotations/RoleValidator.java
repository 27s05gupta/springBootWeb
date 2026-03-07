package com.springbootweb.mvc.annotations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.List;
import java.util.Set;

public class RoleValidator implements ConstraintValidator<RoleValidation,String> {
    @Override
    public boolean isValid(String s, ConstraintValidatorContext constraintValidatorContext) {
        if(s==null) return false;
        List<String> list= List.of("USER","ADMIN");
        return list.contains(s.toUpperCase());
    }
}


//public class RoleValidator implements ConstraintValidator<RoleValidation, String> {
//    private static final Set<String> ALLOWED = Set.of("ADMIN", "USER");
//
//    @Override
//    public boolean isValid(String value, ConstraintValidatorContext context) {
//        // Convention: let @NotNull/@NotBlank enforce presence if you want it mandatory
//        if (value == null) return true;
//
//        String v = value.trim();
//        if (v.isEmpty()) return false; // or rely on @NotBlank on the field
//
//        return ALLOWED.contains(v.toUpperCase());
//    }

