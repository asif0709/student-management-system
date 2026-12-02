package com.asif.studentmanagement.controller;

import com.asif.studentmanagement.model.Student;
import com.asif.studentmanagement.repository.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class StudentController {

    private final StudentRepository repository;

    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/")
    public String list(@RequestParam(required = false) String search, Model model) {
        List<Student> students;
        if (search == null || search.isBlank()) {
            students = repository.findAll();
        } else {
            String query = search.trim();
            students = repository
                    .findByNameContainingIgnoreCaseOrEmailContainingIgnoreCaseOrCourseContainingIgnoreCase(
                            query, query, query);
        }

        model.addAttribute("students", students);
        model.addAttribute("search", search == null ? "" : search);
        model.addAttribute("totalStudents", repository.count());
        return "students";
    }

    @GetMapping("/students/new")
    public String newStudent(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("formTitle", "Add Student");
        return "student-form";
    }

    @PostMapping("/students/save")
    public String save(@Valid @ModelAttribute("student") Student student,
                       BindingResult result,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        if (student.getId() == null) {
            if (student.getEmail() != null && repository.existsByEmailIgnoreCase(student.getEmail())) {
                result.rejectValue("email", "duplicate", "This email is already registered");
            }
        } else if (student.getEmail() != null
                && repository.existsByEmailIgnoreCaseAndIdNot(student.getEmail(), student.getId())) {
            result.rejectValue("email", "duplicate", "This email is already registered");
        }

        if (result.hasErrors()) {
            model.addAttribute("formTitle", student.getId() == null ? "Add Student" : "Edit Student");
            return "student-form";
        }

        boolean isNewStudent = student.getId() == null;
        try {
            repository.save(student);
        } catch (DataIntegrityViolationException ex) {
            result.rejectValue("email", "duplicate", "This email is already registered");
            model.addAttribute("formTitle", student.getId() == null ? "Add Student" : "Edit Student");
            return "student-form";
        }

        redirectAttributes.addFlashAttribute("successMessage",
                isNewStudent ? "Student added successfully." : "Student updated successfully.");
        return "redirect:/";
    }

    @GetMapping("/students/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found: " + id));
        model.addAttribute("student", student);
        model.addAttribute("formTitle", "Edit Student");
        return "student-form";
    }

    @PostMapping("/students/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        if (!repository.existsById(id)) {
            redirectAttributes.addFlashAttribute("errorMessage", "Student was not found.");
            return "redirect:/";
        }

        repository.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Student deleted successfully.");
        return "redirect:/";
    }
}
