package com.rudranonline.rudran.admin.controller;

import com.rudranonline.rudran.user.repository.UserRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@AllArgsConstructor
public class AdminViewController {

    private final UserRepo userRepo;


    @GetMapping("admin/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("users", userRepo.findAll());

        return "admin/dashboard";
    }

    @GetMapping("admin/users")
    public String users(Model model) {
        model.addAttribute("users", userRepo.findAll());

        return "admin/users";
    }
}
