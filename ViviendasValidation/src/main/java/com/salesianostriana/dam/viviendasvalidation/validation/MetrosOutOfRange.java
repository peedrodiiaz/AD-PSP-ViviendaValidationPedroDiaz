package com.salesianostriana.dam.viviendasvalidation.validation;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target({ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = MetrosOutOfRangeValidator.class)
@Documented
public @interface MetrosOutOfRange {

    String message() default "Metros cuadrados fuera de rango";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
