package com.educonnect.controller;

import com.educonnect.model.Assignment;
import com.educonnect.model.User;
import com.educonnect.repository.AssignmentRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/teacher")
public class TeacherController {

    @Autowired
    private AssignmentRepository assignmentRepository;

    // ✅ Teacher Dashboard
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        User teacher = (User) session.getAttribute("loggedUser");

        if (teacher == null) {
            return "redirect:/";
        }

        model.addAttribute("teacher", teacher);
        return "teacher/dashboard";
    }

    // ✅ Open Attendance Page
    @GetMapping("/attendance")
    public String attendancePage() {
        return "teacher/attendance";
    }

    // ✅ Open Assignment Create Page
    @GetMapping("/assignments")
    public String assignmentPage() {
        return "teacher/assignments";
    }

    // ✅ Save Created Assignment
    @PostMapping("/assignments/create")
    public String createAssignment(@RequestParam String title,
                                   @RequestParam String description,
                                   @RequestParam String className,
                                   Model model) {

        Assignment assignment = new Assignment();
        assignment.setTitle(title);
        assignment.setDescription(description);
        assignment.setClassName(className);

        assignmentRepository.save(assignment);
        model.addAttribute("success", "Assignment Created Successfully!");

        return "redirect:/teacher/assignments";
    }
}
