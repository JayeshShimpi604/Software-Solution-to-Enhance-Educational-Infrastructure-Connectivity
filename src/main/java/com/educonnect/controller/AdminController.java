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
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/admin/dashboard")
    public String dashboard(Model model, HttpSession session) {

        User loggedUser = (User) session.getAttribute("loggedUser");
        if (loggedUser == null) {
            return "redirect:/";
        }

        model.addAttribute("users", userRepository.findAll());
        return "admin/users";
    }

    @PostMapping("/admin/users")
    public String addUser(@RequestParam String username,
                          @RequestParam String password,
                          @RequestParam String role,
                          @RequestParam String fullName,
                          @RequestParam(required = false) String email,
                          @RequestParam(required = false) String class_name,
                          Model model) {

        if (userRepository.findByUsername(username) != null) {
            model.addAttribute("error", "Username already exists!");
            model.addAttribute("users", userRepository.findAll());
            return "admin/users";  // ✅ show notification not error page
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole(role);
        user.setFullName(fullName);
        user.setEmail(email);
        user.setClassName(class_name);

        userRepository.save(user);

        model.addAttribute("success", "User added successfully ✅");
        model.addAttribute("users", userRepository.findAll());

        return "admin/users";  // ✅ refresh page without redirect error
    }

    @PostMapping("/admin/users/delete")
    public String deleteUser(@RequestParam Long id) {
        userRepository.deleteById(id);
        return "redirect:/admin/dashboard";
    }
}
