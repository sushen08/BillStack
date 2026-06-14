package com.sushen.billstack.controller;

import com.sushen.billstack.entity.User;
import com.sushen.billstack.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/{tenantId}")
    public User createUser(@PathVariable Long tenantId,
                           @RequestBody User user) {

        return userService.createUser(tenantId, user);
    }

    @GetMapping("/{tenantId}")
    public List<User> getUsersByTenant(@PathVariable Long tenantId) {

        return userService.getUsersByTenant(tenantId);
    }
}