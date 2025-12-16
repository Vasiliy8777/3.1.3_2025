package ru.kata.spring.boot_security.demo.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import ru.kata.spring.boot_security.demo.model.User;
import ru.kata.spring.boot_security.demo.service.CustomUserDetails;
import ru.kata.spring.boot_security.demo.service.SharedService;


@org.springframework.stereotype.Controller
public class UserController {

    private final SharedService sharedService;

    public UserController(SharedService sharedService) {


        this.sharedService = sharedService;
    }

    @GetMapping("/user")
    public String showUserPage(@AuthenticationPrincipal CustomUserDetails user, Model model) {
        User us = sharedService.findUserById(user.getId());
        model.addAttribute("msg", "Страница для USER / ADMIN");
        model.addAttribute("user", us);
        model.addAttribute("allRoles", sharedService.findAllRoles());
        return "index_bootstrap";
    }
}

