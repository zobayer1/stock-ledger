package com.zobayer.stock.core.security;

import com.zobayer.stock.core.entities.User;
import com.zobayer.stock.core.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

/**
 * Author: Zobayer
 * Date: 1/3/2016
 * Time: 1:46 AM
 */
@Component
public class UserDetailServiceImpl implements UserDetailsService {

    @Autowired
    private UserRepository userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepo.findByUsername(username);

        if(user == null) {
            throw new UsernameNotFoundException(String.format("username %s does not exist", username));
        }

        return new AccountUserDetails(user);
    }
}
