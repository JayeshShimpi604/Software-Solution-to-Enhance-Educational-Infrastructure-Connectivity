package com.educonnect.controller;

import com.educonnect.model.User;
import com.educonnect.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {

        User user = userRepository.findByUsername(username);

        if (user == null || !user.getPassword().equals(password)) {
            model.addAttribute("error", "Invalid Credentials!");
            return "login";
        }

        session.setAttribute("loggedUser", user);

        if (user.getRole().equalsIgnoreCase("ADMIN"))
            return "redirect:/admin/dashboard";

        if (user.getRole().equalsIgnoreCase("TEACHER"))
            return "redirect:/teacher/dashboard";

        if (user.getRole().equalsIgnoreCase("STUDENT"))
            return "redirect:/student/dashboard";

        model.addAttribute("error", "Role not allowed!");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
