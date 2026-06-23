package com.example.crud.service;

import com.example.crud.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

/**
 * In-memory User CRUD service.
 * Uses ArrayList to store users locally.
 */
@Service
public class UserService {
    
    private final List<User> users = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public UserService() {
        // Initialize with sample data
        users.add(new User(idGenerator.getAndIncrement(), "John Doe", "john@example.com", "ADMIN"));
        users.add(new User(idGenerator.getAndIncrement(), "Jane Smith", "jane@example.com", "USER"));
    }

    public List<User> findAll() {
        return new ArrayList<>(users);
    }

    public Optional<User> findById(Long id) {
        return users.stream().filter(u -> u.getId().equals(id)).findFirst();
    }

    public User save(User user) {
        if (user.getId() == null) {
            user.setId(idGenerator.getAndIncrement());
        }
        users.removeIf(u -> u.getId().equals(user.getId()));
        users.add(user);
        return user;
    }

    public boolean deleteById(Long id) {
        return users.removeIf(u -> u.getId().equals(id));
    }

    public boolean existsById(Long id) {
        return users.stream().anyMatch(u -> u.getId().equals(id));
    }

    public long count() {
        return users.size();
    }
}
