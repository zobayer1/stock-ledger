package com.zobayer.stock.util.validations;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.*;

/**
 * @author zobayer
 * @version 1.0
 * @since 12/7/15
 */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.ANNOTATION_TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = EmailValidator.class)
@Documented
public @interface ValidEmail {
    String message() default "register.regform.errors.invalidEmail";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
