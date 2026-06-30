package com.educonnect.controller;

import com.educonnect.model.Assignment;
import com.educonnect.model.User;
import com.educonnect.repository.AssignmentRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

@Controller
public class StudentController {

    @Autowired
    private AssignmentRepository assignmentRepository;

    @Value("${file.upload-dir}")
    private String uploadFolder;

    @GetMapping("/student/dashboard")
    public String studentDashboard(HttpSession session, Model model) {

        User loggedUser = (User) session.getAttribute("loggedUser");
        if (loggedUser == null)
            return "redirect:/";

        List<Assignment> assignments = assignmentRepository.findByClassName(loggedUser.getClassName());

        model.addAttribute("student", loggedUser);
        model.addAttribute("assignments", assignments);

        return "student/dashboard";
    }

    @PostMapping("/student/submit")
    public String submitAssignment(@RequestParam("file") MultipartFile file,
                                   @RequestParam("assignmentId") Long assignmentId) {

        try {
            String filePath = uploadFolder + file.getOriginalFilename();
            Files.write(Paths.get(filePath), file.getBytes());

        } catch (Exception e) {
            System.out.println("Upload failed: " + e.getMessage());
        }

        return "redirect:/student/dashboard";
    }
}
