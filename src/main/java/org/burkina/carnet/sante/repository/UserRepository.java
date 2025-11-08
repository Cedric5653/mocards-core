package org.burkina.carnet.sante.repository;

import org.burkina.carnet.sante.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByUsername(String username);
    Optional<User> findByUuid(String uuid);
    Boolean existsByUsername(String username);
}

