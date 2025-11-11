package com.vegi.cachdemo.service;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class UserService {

    // Simulate DB call
    private static final Map<Long, String> USER_DB = Map.of(
            1L, "Alice", 2L, "Bob", 3L, "Charlie");

    @Cacheable(value = "users", key = "#userId")
    public String getUserById(Long userId) {
        simulateSlowService();
        System.out.println("Fetching from DB for userId: " + userId);
        return USER_DB.get(userId);
    }

    @CachePut(value = "users", key = "#userId")
    public String updateUser(Long userId, String name) {
        System.out.println("Updating user in DB and cache: " + userId);
        return name;
    }

    @CacheEvict(value = "users", key = "#userId")
    public void deleteUser(Long userId) {
        System.out.println("Evicting cache entry for userId: " + userId);
    }

    private void simulateSlowService() {
        try { Thread.sleep(2000); } catch (InterruptedException e) { e.printStackTrace(); }
    }
}

