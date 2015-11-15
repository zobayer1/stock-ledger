package com.zobayer.stock.core.services;

import com.zobayer.stock.core.entities.User;

/**
 * Author: Zobayer
 * Date: 11/15/2015
 * Time: 9:24 PM
 */
public interface UserService {
    User findByUsernameAndPassword(String username, String password);
}
