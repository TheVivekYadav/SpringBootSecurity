package com.rudranonline.rudran.repository;

import com.rudranonline.rudran.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
