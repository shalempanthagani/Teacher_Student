package com.antra.studentteacher.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

/**
 * StudentTeacher — junction table entity.
 * Implements Many-to-Many WITHOUT @ManyToMany.
 *
 * CONCEPT: Why avoid @ManyToMany?
 * @ManyToMany hides the junction table from you. You can't add
 * extra fields to it (like created_at, grade, notes) and it's
 * harder to query. By mapping it explicitly with @OneToMany +
 * @ManyToOne, you have full control over the junction table.
 *
 * PANEL Q: "Explain @ManyToOne here."
 * ANSWER: Many StudentTeacher records belong to ONE Student.
 * Many StudentTeacher records belong to ONE Teacher.
 * @JoinColumn specifies the FK column in this table.
 *
 * LAZY LOADING:
 * @ManyToOne defaults to EAGER — we override to LAZY here.
 * This means when you load a StudentTeacher record, it does NOT
 * automatically load the full Student and Teacher objects.
 * They are only loaded when you call .getStudent() or .getTeacher().
 */
@Entity
@Table(name = "student_teacher")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentTeacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "teacher_id", nullable = false)
    private Teacher teacher;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
}
