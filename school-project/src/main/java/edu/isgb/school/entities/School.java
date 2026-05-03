package edu.isgb.school.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Entity representing a School.
 *
 * Relationships (all BIDIRECTIONAL as required by spec):
 *   - School <--> Department  : One School has many Departments
 *   - School <--> Student     : One School has many Students
 *   - School <--> Instructor  : One School has many Instructors
 *
 * Table: t_school
 */
@Entity
@Table(name = "t_school")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class School {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PK_school")
    private Integer idSchool;

    @Column(name = "cl_name_school")
    private String name;

    // phone stored as String to handle leading zeros safely
    private Integer phone;

    // ------------------------------------------------------------------
    // BIDIRECTIONAL One-to-Many: School <--> Department
    // mappedBy = "school" means Department owns the FK (school_PK_school)
    // CascadeType.ALL: saving/deleting a School cascades to its Departments
    // FetchType.LAZY: departments are loaded on demand (performance best practice)
    // ------------------------------------------------------------------
    @OneToMany(mappedBy = "school", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore // avoids infinite recursion in JSON serialization
    @Builder.Default
    private List<Department> departments = new ArrayList<>();

    // ------------------------------------------------------------------
    // BIDIRECTIONAL One-to-Many: School <--> Student
    // ------------------------------------------------------------------
    @OneToMany(mappedBy = "school", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    @Builder.Default
    private List<Student> students = new ArrayList<>();

    // ------------------------------------------------------------------
    // BIDIRECTIONAL One-to-Many: School <--> Instructor
    // ------------------------------------------------------------------
    @OneToMany(mappedBy = "school", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    @Builder.Default
    private List<Instructor> instructors = new ArrayList<>();

    // ------------------------------------------------------------------
    // Helper methods to keep both sides of the relationship in sync
    // Always use these instead of directly calling list.add()
    // ------------------------------------------------------------------

    public void addDepartment(Department department) {
        departments.add(department);
        department.setSchool(this);
    }

    public void addStudent(Student student) {
        students.add(student);
        student.setSchool(this);
    }

    public void addInstructor(Instructor instructor) {
        instructors.add(instructor);
        instructor.setSchool(this);
    }
}
