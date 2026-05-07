package com.antra.studentteacher.repository;

import com.antra.studentteacher.model.StudentTeacher;
import com.antra.studentteacher.model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentTeacherRepository
        extends JpaRepository<StudentTeacher, Long> {

    // Find all junction records for a student
    List<StudentTeacher> findByStudentId(Long studentId);

    // Find all junction records for a teacher
    List<StudentTeacher> findByTeacherId(Long teacherId);

    // Check if relationship already exists
    boolean existsByStudentIdAndTeacherId(Long studentId, Long teacherId);

    // Find specific relationship
    Optional<StudentTeacher> findByStudentIdAndTeacherId(
            Long studentId, Long teacherId);

    @Query("SELECT st.teacher FROM StudentTeacher st " +
           "WHERE st.student.id = :studentId")
    List<Teacher> findTeachersByStudentId(@Param("studentId") Long studentId);
}
