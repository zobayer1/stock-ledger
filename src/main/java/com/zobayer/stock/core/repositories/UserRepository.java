package com.zobayer.stock.core.repositories;

import com.zobayer.stock.core.entities.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Author: Zobayer
 * Date: 11/15/2015
 * Time: 8:49 PM
 */
@Repository
public interface UserRepository extends PagingAndSortingRepository<User, Long> {
    @Query("SELECT o FROM User o WHERE o.username = :username AND o.password = :password")
    Optional<User> findByUsernameAndPassword(@Param("username") String username, @Param("password") String password);

    @Query("SELECT o FROM User o WHERE o.username = :username")
    Optional<User> findByUsername(@Param("username") String username);

    @Query("SELECT o FROM User o WHERE o.email = :email")
    Optional<User> findByEmail(@Param("email") String email);
}
