package com.rudranonline.rudran.user.repository;

import com.rudranonline.rudran.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Long> {
}
