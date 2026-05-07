package com.antra.studentteacher.service;

import com.antra.studentteacher.exception.AppExceptions;
import com.antra.studentteacher.model.Student;
import com.antra.studentteacher.model.Teacher;
import com.antra.studentteacher.model.StudentTeacher;
import com.antra.studentteacher.repository.StudentRepository;
import com.antra.studentteacher.repository.StudentTeacherRepository;
import com.antra.studentteacher.repository.TeacherRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired private StudentRepository     studentRepository;
    @Autowired private TeacherRepository     teacherRepository;
    @Autowired private StudentTeacherRepository studentTeacherRepository;

    public Student createStudent(String name, String email) {
        if (studentRepository.existsByEmail(email)) {
            throw new AppExceptions.DuplicateEmailException(email);
        }
        Student student = Student.builder()
                .name(name)
                .email(email)
                .build();
        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() ->
                    new AppExceptions.ResourceNotFoundException("Student", id));
    }

    public Student updateStudent(Long id, String name, String email) {
        Student student = getStudentById(id);

        if (name != null && !name.isBlank()) {
            student.setName(name);
        }
        if (email != null && !email.isBlank()) {
            // Check email not taken by another student
            if (!email.equals(student.getEmail()) &&
                    studentRepository.existsByEmail(email)) {
                throw new AppExceptions.DuplicateEmailException(email);
            }
            student.setEmail(email);
        }
        return studentRepository.save(student);
    }

    @Transactional
    public void deleteStudent(Long id) {
        Student student = getStudentById(id);

        studentRepository.delete(student);
    }

    @Transactional
    public StudentTeacher assignTeacher(Long studentId, Long teacherId) {
        Student student = getStudentById(studentId);

        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(() ->
                    new AppExceptions.ResourceNotFoundException("Teacher", teacherId));

        // Prevent duplicate relationships
        if (studentTeacherRepository.existsByStudentIdAndTeacherId(
                studentId, teacherId)) {
            throw new AppExceptions.RelationshipAlreadyExistsException(
                    studentId, teacherId);
        }

        StudentTeacher st = StudentTeacher.builder()
                .student(student)
                .teacher(teacher)
                .build();

        return studentTeacherRepository.save(st);
    }

    public List<Teacher> getTeachersByStudentId(Long studentId) {
        // Validate student exists first
        getStudentById(studentId);
        return studentTeacherRepository.findTeachersByStudentId(studentId);
    }

    @Transactional
    public void removeTeacher(Long studentId, Long teacherId) {
        StudentTeacher st = studentTeacherRepository
                .findByStudentIdAndTeacherId(studentId, teacherId)
                .orElseThrow(() -> new RuntimeException(
                        "Relationship between Student " + studentId +
                        " and Teacher " + teacherId + " not found"));

        studentTeacherRepository.delete(st);
    }
}
