package edu.isgb.school.entities;

import jakarta.persistence.*;
import lombok.*;

/**
 * Entity representing a Department.
 *
 * Relationship with School: BIDIRECTIONAL Many-to-One
 *   - Many Departments belong to one School
 *   - Department owns the foreign key: school_PK_school
 *
 * Table: t_department
 */
@Entity
@Table(name = "t_department")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pk_department")
    private Integer idDepartment;

    @Column(name = "cl_name")
    private String name;

    // ------------------------------------------------------------------
    // BIDIRECTIONAL Many-to-One: Department --> School
    // This side OWNS the FK column "school_PK_school" in t_department
    // @JoinColumn specifies the actual column name in the DB
    // ------------------------------------------------------------------
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "school_PK_school")
    private School school;
}
