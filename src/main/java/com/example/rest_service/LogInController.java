package com.example.rest_service;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LogInController {

    @GetMapping("/")
    public String home(){
        return "home";
    }

    @GetMapping("/unauthenticated")
    public String unauthenticated() {
        return "unauthenticated";
    }

    @GetMapping("/hello")
    public String hello(@AuthenticationPrincipal OAuth2User user, Model model) {
        model.addAttribute("username", user.getAttribute("login"));
        return "hello";
    }

}
