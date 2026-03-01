package com.pavan.levels.Controller;

import com.pavan.levels.Service.UserService;
import com.pavan.levels.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping
    public User createUser(@RequestParam String userName,
                           @RequestParam String password,
                           @RequestParam String role){
        return userService.createUser(userName, password, role);
    }

    @GetMapping()
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }
}
