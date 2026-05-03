package edu.isgb.school.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Entity representing a Course.
 *
 * Relationship with Instructor: BIDIRECTIONAL Many-to-Many
 *   - Many Courses can be taught by many Instructors
 *   - The join table is managed from the Instructor side (Instructor is the owner)
 *   - Course uses mappedBy = "courses" (inverse side)
 *
 * Table: t_course
 */
@Entity
@Table(name = "t_course")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pk_course")
    private Integer idCourse;

    @Column(name = "name_course")
    private String name;

    // ------------------------------------------------------------------
    // BIDIRECTIONAL Many-to-Many: Course <--> Instructor (inverse side)
    // mappedBy = "courses" means Instructor is the owning side
    // @JsonIgnore avoids infinite recursion during JSON serialization
    // ------------------------------------------------------------------
    @ManyToMany(mappedBy = "courses", fetch = FetchType.LAZY)
    @JsonIgnore
    @Builder.Default
    private List<Instructor> instructors = new ArrayList<>();
}
