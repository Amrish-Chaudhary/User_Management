package com.assignment.userManagement.service;

import com.assignment.userManagement.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import java.util.List;

@Service
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    private final String USERS_API = "users";

    private final WebClient webClient;

    @Autowired
    public UserService(WebClient webClient) {
        this.webClient = webClient;
    }

    public Mono<List<User>> getAllUsers() {
        logger.info("Fetching all users from API");
        return webClient.get()
                .uri(USERS_API)
                .retrieve()
                .bodyToFlux(User.class)
                .collectList();
    }

    public Mono<User> getUserById(int id) {
        return webClient.get()
                .uri(USERS_API + "/" + id)
                .retrieve()
                .bodyToMono(User.class);
    }

public Mono<User> createUser(User user) {
    logger.info("Creating user: {}", user);
    return webClient.post()
            .uri(USERS_API)
            .bodyValue(user)
            .retrieve()
            .bodyToMono(User.class);
}

    public Mono<Void> updateUser(int id, User user) {
        logger.info("Updating user with ID: {}", id);
        return webClient.put()
                .uri(USERS_API + "/" + id)
                .bodyValue(user)
                .retrieve()
                .bodyToMono(Void.class);
    }

    public Mono<Void> deleteUser(int id) {
        logger.info("Deleting user with ID: {}", id);
        return webClient.delete()
                .uri(USERS_API + "/" + id)
                .retrieve()
                .bodyToMono(Void.class);
    }

    public Mono<List<User>> searchUserByName(String name) {
        logger.info("Searching user by name: {}", name);
        return webClient.get()
                .uri(USERS_API)
                .retrieve()
                .bodyToFlux(User.class)
                .filter(user -> (user!= null && user.name().equalsIgnoreCase(name)))
                .collectList();
    }

}
