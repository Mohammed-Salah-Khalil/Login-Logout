package org.lucifer.springmvcjpasecurity.controller;

import org.lucifer.springmvcjpasecurity.entity.User;
import org.lucifer.springmvcjpasecurity.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {

    private UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public String login(){
        return "login";
    }

    @GetMapping("/register")
    public String register(Model model){
        User user = new User();
        model.addAttribute("user", user);
        return "register";
    }


    @PostMapping("/register")
    public String register(@ModelAttribute("user")User user, Model model){
        model.addAttribute("user", user);
        userService.save(user);
        return "redirect:/login";
    }

    @GetMapping("/home")
    public String home(){
        return "home";
    }

}
