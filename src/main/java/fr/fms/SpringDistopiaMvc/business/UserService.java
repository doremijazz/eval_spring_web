package fr.fms.SpringDistopiaMvc.business;

import java.util.List;

import org.springframework.stereotype.Service;

import fr.fms.SpringDistopiaMvc.dao.UserRepository;
import fr.fms.SpringDistopiaMvc.entities.User;
import fr.fms.SpringDistopiaMvc.entities.Role;
import jakarta.transaction.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository accountRepository) {
        this.userRepository = accountRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }

    @Transactional
    public boolean deleteIfExists(String username) {
        if (userRepository.existsByUsername(username)) {
            userRepository.deleteByUsername(username);
            return true;
        }
        return false;
    }

    public List<User> getUsersByRole(Role role) {
        return userRepository.findByRole(role);
    }

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    public User updateUser(
        String username,
        String newPassword,
        Role newRole) {

        User user = userRepository
            .findByUsername(username)
            .orElseThrow();

        user.setPassword(newPassword);
        user.setRole(newRole);

        return userRepository.save(user);
    }

}
