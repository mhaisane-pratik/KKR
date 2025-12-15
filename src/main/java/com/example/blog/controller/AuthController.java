package com.example.blog.controller;

import com.example.blog.entity.User;
import com.example.blog.repository.UserRepository;
import com.example.blog.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    private final UserRepository repo;
    private final PasswordEncoder encoder;

    public AuthController(UserRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    // ================= LOGIN =================

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    @ResponseBody
    public String login(@RequestParam String username,
                        @RequestParam String password) {

        User user = repo.findByUsername(username);

        if (user != null && encoder.matches(password, user.getPassword())) {
            return JwtUtil.generateToken(username);
        }
        return "Invalid Credentials";
    }

    // ================= SIGN UP =================

    @GetMapping("/signup")
    public String signupPage() {
        return "signup";
    }

    @PostMapping("/signup")
    @ResponseBody
    public String signup(@RequestParam String username,
                         @RequestParam String password) {

        // check if user already exists
        if (repo.findByUsername(username) != null) {
            return "User already exists";
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(encoder.encode(password)); // BCrypt hash

        repo.save(user);
        return "SUCCESS";
    }
}
