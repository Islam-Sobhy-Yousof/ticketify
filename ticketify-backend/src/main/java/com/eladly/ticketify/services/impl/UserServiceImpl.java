package com.eladly.ticketify.services.impl;

import com.eladly.ticketify.domain.entities.User;
import com.eladly.ticketify.exceptions.user.UserNotFoundException;
import com.eladly.ticketify.repositories.UserRepository;
import com.eladly.ticketify.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;


@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    @Override
    public User save(User user) {
        return userRepository.save(user);
    }

    @Override
    public User findById(UUID userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(String.format("user with id %s wasn't found",userId)));
    }

    @Override
    public boolean existsById(UUID userId) {
        return userRepository.existsById(userId);
    }
}
