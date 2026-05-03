package edu.isgb.school.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Entity representing an Instructor.
 *
 * Relationships:
 *   - Instructor <--> Course  : BIDIRECTIONAL Many-to-Many (Instructor is the OWNING side)
 *   - Instructor <--> School  : BIDIRECTIONAL Many-to-One  (Instructor owns FK school_PK_school)
 *
 * Table: t_instructor
 */
@Entity
@Table(name = "t_instructor")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Instructor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pk_Instructor")
    private Integer idInstructor;

    @Column(name = "name_Instructor")
    private String name;

    // ------------------------------------------------------------------
    // BIDIRECTIONAL Many-to-Many: Instructor <--> Course
    // Instructor is the OWNING side → it manages the join table
    // Join table: t_instructor_t_course
    //   - instructors_pk_Instructor : FK to t_instructor
    //   - courses_pk_course         : FK to t_course
    // CascadeType.ALL: saving Instructor also saves/deletes its Courses
    // ------------------------------------------------------------------
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.LAZY)
    @JoinTable(
        name = "t_instructor_t_course",
        joinColumns = @JoinColumn(name = "instructors_pk_Instructor"),
        inverseJoinColumns = @JoinColumn(name = "courses_pk_course")
    )
    @Builder.Default
    private List<Course> courses = new ArrayList<>();

    // ------------------------------------------------------------------
    // BIDIRECTIONAL Many-to-One: Instructor --> School
    // FK column "school_PK_school" stored in t_instructor
    // ------------------------------------------------------------------
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "school_PK_school")
    @JsonIgnore
    private School school;

    // ------------------------------------------------------------------
    // Helper: adds a course and keeps the inverse side in sync
    // ------------------------------------------------------------------
    public void addCourse(Course course) {
        courses.add(course);
        course.getInstructors().add(this);
    }
}
