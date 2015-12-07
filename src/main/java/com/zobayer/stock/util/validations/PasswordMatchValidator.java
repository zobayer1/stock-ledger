package com.zobayer.stock.util.validations;

import com.zobayer.stock.web.dto.UserLightDto;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

/**
 * @author zobayer
 * @version 1.0
 * @since 12/7/15
 */
public class PasswordMatchValidator implements ConstraintValidator<PasswordMatches, Object> {
    @Override
    public void initialize(PasswordMatches passwordMatches) {
    }

    @Override
    public boolean isValid(Object o, ConstraintValidatorContext constraintValidatorContext) {
        UserLightDto userDto = (UserLightDto)o;
        return userDto.getPassword().equals(userDto.getMatchingPassword());
    }
}
