package com.asif.studentmanagement.controller;

import com.asif.studentmanagement.model.Student;
import com.asif.studentmanagement.repository.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class StudentController {
    private final StudentRepository repo;

    public StudentController(StudentRepository repo) {
        this.repo = repo;
    }

    @GetMapping({"/", "/students"})
    public String home(@RequestParam(required = false) String keyword, Model model) {
        List<Student> students = (keyword == null || keyword.isBlank())
                ? repo.findAll()
                : repo.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCaseOrCourseContainingIgnoreCase(
                        keyword.trim(), keyword.trim(), keyword.trim());

        model.addAttribute("students", students);
        model.addAttribute("keyword", keyword == null ? "" : keyword);
        model.addAttribute("totalStudents", repo.count());
        return "students";
    }

    @GetMapping("/students/new")
    public String create(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("pageTitle", "Add Student");
        return "student-form";
    }

    @PostMapping("/students/save")
    public String save(@Valid @ModelAttribute Student student, BindingResult result,
                       Model model, RedirectAttributes flash) {
        String email = student.getEmail() == null ? "" : student.getEmail().trim();
        boolean duplicate = student.getId() == null
                ? repo.existsByEmailIgnoreCase(email)
                : repo.existsByEmailIgnoreCaseAndIdNot(email, student.getId());

        if (duplicate) {
            result.rejectValue("email", "duplicate", "This email is already registered");
        }

        if (result.hasErrors()) {
            model.addAttribute("pageTitle", student.getId() == null ? "Add Student" : "Edit Student");
            return "student-form";
        }

        student.setName(student.getName().trim());
        student.setEmail(email.toLowerCase());
        student.setCourse(student.getCourse().trim());

        try {
            repo.save(student);
        } catch (DataIntegrityViolationException ex) {
            result.rejectValue("email", "duplicate", "This email is already registered");
            model.addAttribute("pageTitle", student.getId() == null ? "Add Student" : "Edit Student");
            return "student-form";
        }

        flash.addFlashAttribute("successMessage", "Student saved successfully.");
        return "redirect:/";
    }

    @GetMapping("/students/edit/{id}")
    public String edit(@PathVariable Long id, Model model, RedirectAttributes flash) {
        return repo.findById(id).map(student -> {
            model.addAttribute("student", student);
            model.addAttribute("pageTitle", "Edit Student");
            return "student-form";
        }).orElseGet(() -> {
            flash.addFlashAttribute("errorMessage", "Student not found.");
            return "redirect:/";
        });
    }

    @PostMapping("/students/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes flash) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            flash.addFlashAttribute("successMessage", "Student deleted.");
        } else {
            flash.addFlashAttribute("errorMessage", "Student not found.");
        }
        return "redirect:/";
    }
}
