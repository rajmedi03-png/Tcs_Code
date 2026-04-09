package com.quickcart.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.quickcart.demo.entity.User;

public interface UserRepository extends JpaRepository<User, String> {

}
