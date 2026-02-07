package com.salesianostriana.dam.viviendasvalidation.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target({ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = PriceOutOfRangeValidator.class)
@Documented
public @interface PriceOutOfRange {

    String message() default "Precio fuera de rango";
    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
