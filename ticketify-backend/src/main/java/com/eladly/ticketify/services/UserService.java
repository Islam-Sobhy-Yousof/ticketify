package com.eladly.ticketify.services;

import com.eladly.ticketify.domain.entities.User;

import java.util.UUID;

public interface UserService {

    User save(User user);
    User findById(UUID userId);
    boolean existsById(UUID userId);
}
