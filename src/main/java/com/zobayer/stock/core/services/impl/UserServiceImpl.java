package com.zobayer.stock.core.services.impl;

import com.zobayer.stock.core.entities.User;
import com.zobayer.stock.core.repositories.UserRepository;
import com.zobayer.stock.core.services.UserService;
import com.zobayer.stock.util.exceptions.EmailAlreadyExistsException;
import com.zobayer.stock.util.exceptions.UserAlreadyExistsException;
import com.zobayer.stock.web.dto.UserLightDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Author: Zobayer
 * Date: 11/15/2015
 * Time: 9:28 PM
 */
@Service
@Transactional
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepo;

    private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    @Override
    public User createNewUser(UserLightDto userDto) {
        logger.debug("create new user request with username {}", userDto.getUsername());

        Optional<User> userOpt = userRepo.findByUsername(userDto.getUsername());

        if(userOpt.isPresent()) {
            logger.debug("Username {} already exists", userDto.getUsername());
            throw new UserAlreadyExistsException();
        }

        userOpt = userRepo.findByEmail(userDto.getEmail());

        if(userOpt.isPresent()) {
            logger.debug("Email address {} already exists", userDto.getEmail());
            throw new EmailAlreadyExistsException();
        }

        User user = new User();
        user.setUsername(userDto.getUsername());
        user.setFullName(userDto.getFirstName() + " " + userDto.getLastName());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());

        return userRepo.save(user);
    }

    @Override
    public User findByUsernameAndPassword(String username, String password) {
        logger.debug("finding user by username {}", username);

        Optional<User> userOpt = userRepo.findByUsernameAndPassword(username, password);

        User user = null;
        if(userOpt.isPresent()) {
            user = userOpt.get();
            logger.debug("user found with id {}", user.getId());
        } else {
            logger.debug("user was not found");
        }

        return user;
    }
}
