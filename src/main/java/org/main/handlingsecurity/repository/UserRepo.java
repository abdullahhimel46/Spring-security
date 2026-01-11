package org.main.handlingsecurity.repository;


import org.main.handlingsecurity.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface UserRepo extends JpaRepository<User, UUID> {

    // find the user by non-primary field
    User findByUsername(String username);
}
