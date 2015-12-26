package com.zobayer.stock.core.services.impl;

import com.zobayer.stock.core.entities.User;
import com.zobayer.stock.core.repositories.UserRepository;
import com.zobayer.stock.core.services.UserService;
import com.zobayer.stock.util.exceptions.EmailAlreadyExistsException;
import com.zobayer.stock.util.exceptions.UserAlreadyExistsException;
import com.zobayer.stock.util.globals.UserPrivilege;
import com.zobayer.stock.util.globals.UserStatus;
import com.zobayer.stock.web.dto.UserLightDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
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

    @Autowired
    private PasswordEncoder passwordEncoder;

    private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    @Override
    public UserLightDto createNewUser(UserLightDto userDto) {
        logger.debug("create new user request with username {}", userDto.getUsername());

        Optional<User> userOpt = userRepo.findByUsername(userDto.getUsername());

        if(userOpt.isPresent()) {
            logger.debug("username {} already exists", userDto.getUsername());
            throw new UserAlreadyExistsException();
        }

        userOpt = userRepo.findByEmail(userDto.getEmail());

        if(userOpt.isPresent()) {
            logger.debug("email {} already exists", userDto.getEmail());
            throw new EmailAlreadyExistsException();
        }

        User user = userDto.toUser();
        user.setStatus(UserStatus.ACTIVE);
        user.setPrivilege(UserPrivilege.USER);
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        user.setJoinDate(new Date());

        user = userRepo.save(user);

        if(user != null) {
            logger.debug("new user created with id {}", user.getId());
            return new UserLightDto(user);
        } else {
            logger.debug("new user could not be created");
        }

        return null;
    }

    @Override
    public UserLightDto findByUsernameAndPassword(String username, String password) {
        logger.debug("finding user by username {}", username);

        Optional<User> userOpt = userRepo.findByUsernameAndPassword(username, password);

        if(userOpt.isPresent()) {
            User user = userOpt.get();
            logger.debug("user found with id {}", user.getId());
            return new UserLightDto(user);
        } else {
            logger.debug("user was not found");
        }

        return null;
    }

}
