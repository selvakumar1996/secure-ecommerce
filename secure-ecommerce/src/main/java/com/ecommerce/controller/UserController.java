
package com.ecommerce.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/api/users/profile")
    public String userProfile() {
        return "This is a secured user profile endpoint";
    }
}