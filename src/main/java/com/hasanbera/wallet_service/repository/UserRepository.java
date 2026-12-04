package com.hasanbera.wallet_service.repository;

import com.hasanbera.wallet_service.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);
}
