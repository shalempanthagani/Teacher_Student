package com.antra.studentteacher.service;

import com.antra.studentteacher.exception.AppExceptions;
import com.antra.studentteacher.model.Teacher;
import com.antra.studentteacher.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherService {

    @Autowired
    private TeacherRepository teacherRepository;

    public Teacher createTeacher(String name, String subject, String email) {
        if (teacherRepository.existsByEmail(email)) {
            throw new AppExceptions.DuplicateEmailException(email);
        }
        Teacher teacher = Teacher.builder()
                .name(name)
                .subject(subject)
                .email(email)
                .build();
        return teacherRepository.save(teacher);
    }

    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    public Teacher getTeacherById(Long id) {
        return teacherRepository.findById(id)
                .orElseThrow(() ->
                    new AppExceptions.ResourceNotFoundException("Teacher", id));
    }

    public Teacher updateTeacher(Long id, String name,
                                  String subject, String email) {
        Teacher teacher = getTeacherById(id);
        if (name    != null && !name.isBlank())    teacher.setName(name);
        if (subject != null && !subject.isBlank()) teacher.setSubject(subject);
        if (email   != null && !email.isBlank()) {
            if (!email.equals(teacher.getEmail()) &&
                    teacherRepository.existsByEmail(email)) {
                throw new AppExceptions.DuplicateEmailException(email);
            }
            teacher.setEmail(email);
        }
        return teacherRepository.save(teacher);
    }

    public void deleteTeacher(Long id) {
        Teacher teacher = getTeacherById(id);
        teacherRepository.delete(teacher);
    }
}
