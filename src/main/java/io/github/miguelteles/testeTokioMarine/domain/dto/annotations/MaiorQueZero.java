package io.github.miguelteles.testeTokioMarine.domain.dto.annotations;

import io.github.miguelteles.testeTokioMarine.validators.MaiorQueZeroValidator;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = MaiorQueZeroValidator.class)
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface MaiorQueZero {
    String message() default "Valor deve ser maior que zero";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
