package com.im.image.controllers;

import com.im.image.entities.User;
import com.im.image.repositories.UserRepository;
import com.im.image.service.PhotoService;
import com.im.image.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final PhotoService photoService;

    @PostMapping
    public ResponseEntity<?> createUser(@RequestParam String name, @RequestParam  String email, @RequestParam MultipartFile file) throws IOException {

        String pathPhoto = photoService.uploadPhoto(file);
        return ResponseEntity.ok(userService.saveUser(name, email, pathPhoto));
    }
}
