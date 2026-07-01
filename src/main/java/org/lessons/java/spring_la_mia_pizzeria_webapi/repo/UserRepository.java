package org.lessons.java.spring_la_mia_pizzeria_webapi.repo;

import java.util.Optional;

import org.lessons.java.spring_la_mia_pizzeria_webapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<User, Integer> {

    Optional<User> findByUsername(String username);
}
