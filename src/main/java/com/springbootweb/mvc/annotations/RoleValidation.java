package com.springbootweb.mvc.annotations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD})
@Constraint(validatedBy = {RoleValidator.class})
public @interface RoleValidation {
    String message() default "Role of employee can only be ADMIN";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
