package com.pavan.levels.Service;

import com.pavan.levels.entity.Role;
import com.pavan.levels.entity.User;
import com.pavan.levels.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User createUser(String userName, String password, String role){
        if(userRepository.existsByUserName(userName)){
            throw new RuntimeException("User already exists");
        }

        User user = User.builder()
                .userName(userName)
                .password(passwordEncoder.encode(password))
                .role(Role.valueOf(role))
                .build();
        return userRepository.save(user);
    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }
}
