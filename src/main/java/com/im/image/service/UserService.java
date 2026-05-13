package com.im.image.service;

import com.im.image.entities.User;
import com.im.image.repositories.UserRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User saveUser(String name, String email, String path) {
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPhoto(path);
        return userRepository.save(user);
    }

}
