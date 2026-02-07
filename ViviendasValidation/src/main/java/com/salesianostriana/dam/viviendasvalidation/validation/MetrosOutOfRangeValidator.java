package com.salesianostriana.dam.viviendasvalidation.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MetrosOutOfRangeValidator implements ConstraintValidator<MetrosOutOfRange, Integer> {



    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }
        return value < 1000;
    }
}
