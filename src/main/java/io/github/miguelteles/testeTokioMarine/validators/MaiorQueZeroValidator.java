package io.github.miguelteles.testeTokioMarine.validators;

import io.github.miguelteles.testeTokioMarine.domain.dto.annotations.MaiorQueZero;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.math.BigDecimal;

public class MaiorQueZeroValidator implements ConstraintValidator<MaiorQueZero, BigDecimal> {
    @Override
    public void initialize(MaiorQueZero constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }

    @Override
    public boolean isValid(BigDecimal bigDecimal, ConstraintValidatorContext constraintValidatorContext) {
        return bigDecimal.compareTo(BigDecimal.ZERO) > 0;
    }
}
