package com.rudranonline.rudran.user.repo;

import com.rudranonline.rudran.user.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Long> {
}
