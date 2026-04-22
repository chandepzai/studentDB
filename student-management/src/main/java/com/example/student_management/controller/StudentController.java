package com.example.student_management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.student_management.entity.Student;
import com.example.student_management.service.StudentService;

import jakarta.validation.Valid;

@Controller
@CrossOrigin(origins = "*") 
public class StudentController {

    @Autowired
    private StudentService service;

    // ======================================================
    // 🌐 PHẦN 1: GIAO DIỆN WEB (Trả về HTML)
    // ======================================================

    @GetMapping("/students")
    public String list(Model model) {
        model.addAttribute("list", service.getAll());
        return "student-list";
    }

    @GetMapping("/students/add")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        return "student-form";
    }

    @GetMapping("/students/edit/{id}")
    public String showEditForm(@PathVariable("id") String id, Model model) {
        model.addAttribute("student", service.getById(id));
        return "student-form";
    }

    @PostMapping("/students/save")
    public String save(@Valid @ModelAttribute("student") Student s, 
                       BindingResult result, 
                       RedirectAttributes ra, 
                       Model model) {
        
        boolean isNew = (s.getId() == null || s.getId().trim().isEmpty());
        if (isNew) s.setId(null);

        if (result.hasErrors()) return "student-form"; 

        try {
            service.save(s);
            String successMsg = isNew ? "🎉 Thêm mới thành công!" : "✅ Cập nhật thành công!";
            ra.addFlashAttribute("message", successMsg);
            return "redirect:/students";
        } catch (Exception e) {
            model.addAttribute("error", "Lỗi: " + e.getMessage());
            return "student-form";
        }
    }

    // --- HÀM XÓA DÀNH CHO WEB (QUAN TRỌNG) ---
    @PostMapping("/students/delete/{id}")
    public String delete(@PathVariable("id") String id, RedirectAttributes ra) {
        try {
            service.delete(id);
            ra.addFlashAttribute("message", "🗑️ Đã xóa sinh viên thành công!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Không thể xóa: " + e.getMessage());
        }
        return "redirect:/students";
    }

    // --- HÀM TÌM KIẾM DÀNH CHO WEB ---
    @GetMapping("/students/search")
    public String search(@RequestParam("name") String name, Model model) {
        model.addAttribute("list", service.findByName(name));
        return "student-list";
    }

    // ======================================================
    // ⚡ PHẦN 2: API/STUDENTS (Trả về JSON cho Postman)
    // ======================================================

    @GetMapping("/api/students")
    @ResponseBody 
    public List<Student> apiAll() {
        return service.getAll(); 
    }

    @GetMapping("/api/students/{id}")
    @ResponseBody
    public Student apiOne(@PathVariable String id) {
        return service.getById(id);
    }

    @PostMapping("/api/students/save")
    @ResponseBody
    public Student apiPostSave(@RequestBody Student s) {
        if (s.getId() != null && s.getId().trim().isEmpty()) s.setId(null);
        return service.save(s);
    }

    // --- HÀM XÓA DÀNH CHO API (POSTMAN) ---
    @DeleteMapping("/api/students/{id}")
    @ResponseBody
    public String apiDelete(@PathVariable String id) {
        service.delete(id);
        return "🚀 API: Đã xóa thành công sinh viên ID: " + id;
    }
}