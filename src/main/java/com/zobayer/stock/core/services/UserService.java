package com.zobayer.stock.core.services;

import com.zobayer.stock.core.entities.User;
import com.zobayer.stock.web.dto.UserLightDto;

/**
 * Author: Zobayer
 * Date: 11/15/2015
 * Time: 9:24 PM
 */
public interface UserService {
    UserLightDto createNewUser(UserLightDto userDto);
    UserLightDto findByUsernameAndPassword(String username, String password);
}
