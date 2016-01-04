package com.zobayer.stock.core.repositories;

import com.zobayer.stock.core.entities.User;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

/**
 * Author: Zobayer
 * Date: 11/15/2015
 * Time: 8:49 PM
 */
@Repository
public interface UserRepository extends PagingAndSortingRepository<User, Long> {

    User findByUsername(String username);

    User findByEmail(String email);
}
