package com.zobayer.stock.util.validations;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.*;

/**
 * @author zobayer
 * @version 1.0
 * @since 12/7/15
 */
@Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = PasswordMatchValidator.class)
@Documented
public @interface PasswordMatches {
    String message() default "register.regform.errors.passwordMismatch";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
