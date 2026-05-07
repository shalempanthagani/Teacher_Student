package com.antra.studentteacher.controller;

import com.antra.studentteacher.model.Teacher;
import com.antra.studentteacher.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/teachers")
@CrossOrigin(origins = "*")
public class TeacherController {

    @Autowired
    private TeacherService teacherService;

    // POST /api/teachers
    // Body: { "name": "Mr. Adams", "subject": "Math", "email": "adams@school.com" }
    @PostMapping
    public ResponseEntity<Map<String, Object>> createTeacher(
            @RequestBody Map<String, String> body) {
        String name    = body.get("name");
        String subject = body.get("subject");
        String email   = body.get("email");
        if (name == null || subject == null || email == null) {
            return ResponseEntity.badRequest()
                    .body(error("Name, subject and email are required"));
        }
        Teacher teacher = teacherService.createTeacher(name, subject, email);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(success("Teacher created", teacher));
    }

    // GET /api/teachers
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllTeachers() {
        List<Teacher> teachers = teacherService.getAllTeachers();
        return ResponseEntity.ok(
                success("Found " + teachers.size() + " teachers", teachers));
    }

    // GET /api/teachers/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getTeacherById(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                success("Teacher found", teacherService.getTeacherById(id)));
    }

    // PUT /api/teachers/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateTeacher(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {
        Teacher teacher = teacherService.updateTeacher(
                id, body.get("name"), body.get("subject"), body.get("email"));
        return ResponseEntity.ok(success("Teacher updated", teacher));
    }

    // DELETE /api/teachers/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteTeacher(
            @PathVariable Long id) {
        teacherService.deleteTeacher(id);
        return ResponseEntity.ok(
                success("Teacher " + id + " deleted", null));
    }

    private Map<String, Object> success(String message, Object data) {
        Map<String, Object> res = new LinkedHashMap<>();
        res.put("success", true);
        res.put("message", message);
        res.put("data",    data);
        return res;
    }

    private Map<String, Object> error(String message) {
        Map<String, Object> res = new LinkedHashMap<>();
        res.put("success", false);
        res.put("message", message);
        return res;
    }
}
