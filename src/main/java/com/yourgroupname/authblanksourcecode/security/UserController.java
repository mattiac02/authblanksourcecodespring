package com.yourgroupname.authblanksourcecode.security;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UserController {
    @GetMapping("/login")
    public String login(
            @RequestParam(value = "error", required = false) String error,
            @RequestParam(value = "logout", required = false) String logout,
            Model model) {

        if ("usernotfound".equals(error)) {
            model.addAttribute("errorMsg", "Username not found");
        } else if ("badcredentials".equals(error)) {
            model.addAttribute("errorMsg", "Wrong password");
        } else if (error != null) {
            model.addAttribute("errorMsg", "Authentication error");
        }

        if (logout != null) {
            model.addAttribute("logoutMsg", "You have been correctly logout");
        }

        return "login"; // login.html in /templates
    }

    @GetMapping("/admin")
    public String admin() {
        return "admin";
    }

    @GetMapping("/loginsuccess")
    public String loginsuccess() {
        return "loginsuccess";
    }

    @GetMapping("/moderator")
    public String moderator() {
        return "moderator";
    }
    

}
