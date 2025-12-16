package ru.kata.spring.boot_security.demo.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.kata.spring.boot_security.demo.model.Role;
import ru.kata.spring.boot_security.demo.model.User;
import ru.kata.spring.boot_security.demo.repository.RoleRepository;
import ru.kata.spring.boot_security.demo.service.AdminService;
import ru.kata.spring.boot_security.demo.service.CustomUserDetails;
import ru.kata.spring.boot_security.demo.service.SharedService;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {


    private final SharedService sharedService;
    private final AdminService adminService;

    public AdminController(SharedService sharedService,
                           AdminService adminService) {

        this.sharedService = sharedService;
        this.adminService = adminService;
    }

    @GetMapping("")
    public String getAllUsers(@AuthenticationPrincipal CustomUserDetails user, Model model) {
        List<User> users = adminService.getAllUsers();
        List<Role> roles = sharedService.findAllRoles();
        User us = sharedService.findUserById(user.getId());
        model.addAttribute("user", us);
        model.addAttribute("users", users);
        model.addAttribute("roles", roles);
        return "index_bootstrap";
    }

    @PostMapping("/add")
    public String addUser(@ModelAttribute("user") User user,
                          @RequestParam(value = "roles", required = false) List<Long> roleIds,
                          @RequestParam(value = "password", required = false) String password) {
        adminService.saveUser(user, roleIds, password);
        return "redirect:/admin";
    }

    @PostMapping("/delete")
    public String deleteUser(@RequestParam(value = "id") Long id) {
        adminService.deleteUserById(id);
        return "redirect:/admin";
    }
}
