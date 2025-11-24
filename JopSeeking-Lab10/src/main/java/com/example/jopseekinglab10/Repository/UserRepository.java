package com.example.jopseekinglab10.Repository;

import com.example.jopseekinglab10.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
}
