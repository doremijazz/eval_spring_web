package fr.fms.SpringDistopiaMvc.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.fms.SpringDistopiaMvc.entities.User;
import fr.fms.SpringDistopiaMvc.entities.Role;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findById(Long id);
    Optional<User> findByUsername(String username);

    List<User> findByRole(Role role);

    boolean existsByUsername(String username);

    void deleteByUsername(String username);
}
