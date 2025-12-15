
package com.example.blog.config;

import com.example.blog.entity.User;
import com.example.blog.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner init(UserRepository repo, PasswordEncoder encoder) {
        return args -> {
            if (repo.findByUsername("prateek") == null) {
                User u = new User();
                u.setUsername("prateek");
                u.setPassword(encoder.encode("1234"));
                repo.save(u);
                System.out.println("Default user created: prateek / 1234");
            }
        };
    }
}
