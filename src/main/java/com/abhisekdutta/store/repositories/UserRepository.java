package com.abhisekdutta.store.repositories;

import com.abhisekdutta.store.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
