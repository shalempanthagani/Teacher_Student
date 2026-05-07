package com.antra.studentteacher.controller;

import com.antra.studentteacher.model.Student;
import com.antra.studentteacher.model.StudentTeacher;
import com.antra.studentteacher.model.Teacher;
import com.antra.studentteacher.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // POST /api/students
    // Body: { "name": "Alice", "email": "alice@school.com" }
    @PostMapping
    public ResponseEntity<Map<String, Object>> createStudent(
            @RequestBody Map<String, String> body) {
        String name  = body.get("name");
        String email = body.get("email");
        if (name == null || name.isBlank() || email == null || email.isBlank()) {
            return ResponseEntity.badRequest()
                    .body(error("Name and email are required"));
        }
        Student student = studentService.createStudent(name, email);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(success("Student created", student));
    }

    // GET /api/students
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        return ResponseEntity.ok(
                success("Found " + students.size() + " students", students));
    }

    // GET /api/students/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getStudentById(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                success("Student found", studentService.getStudentById(id)));
    }

    // PUT /api/students/{id}
    // Body: { "name": "Alice Updated", "email": "new@school.com" }
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateStudent(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {
        Student student = studentService.updateStudent(
                id, body.get("name"), body.get("email"));
        return ResponseEntity.ok(success("Student updated!!", student));
    }

    // DELETE /api/students/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteStudent(
            @PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok(
                success("Student " + id + " deleted", null));
    }

    // POST /api/students/{studentId}/teachers/{teacherId}
    // Teacher to a student.
    @PostMapping("/{studentId}/teachers/{teacherId}")
    public ResponseEntity<Map<String, Object>> assignTeacher(
            @PathVariable Long studentId,
            @PathVariable Long teacherId) {
        StudentTeacher st = studentService.assignTeacher(studentId, teacherId);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(success("Teacher assigned to student", st));
    }

    // GET /api/students/{studentId}/teachers
    // Display all teachers for a student
    @GetMapping("/{studentId}/teachers")
    public ResponseEntity<Map<String, Object>> getTeachersByStudent(
            @PathVariable Long studentId) {
        List<Teacher> teachers =
                studentService.getTeachersByStudentId(studentId);
        return ResponseEntity.ok(
                success("Found " + teachers.size() +
                        " teachers for student " + studentId, teachers));
    }

    // DELETE /api/students/{studentId}/teachers/{teacherId}
    // Remove a teacher from a student
    @DeleteMapping("/{studentId}/teachers/{teacherId}")
    public ResponseEntity<Map<String, Object>> removeTeacher(
            @PathVariable Long studentId,
            @PathVariable Long teacherId) {
        studentService.removeTeacher(studentId, teacherId);
        return ResponseEntity.ok(
                success("Teacher " + teacherId +
                        " removed from student " + studentId, null));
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
