package edu.isgb.school.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

/**
 * Entity representing a Student.
 *
 * Relationships:
 *   - Student --> Address   : UNIDIRECTIONAL One-to-One (Student owns FK address_PK_ADDRESS)
 *   - Student <--> School   : BIDIRECTIONAL Many-to-One (Student owns FK school_PK_school)
 *
 * Table: t_student
 */
@Entity
@Table(name = "t_student")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PK_Student")
    private Integer idStudent;

    @Column(name = "cl_name_school") // as shown in Figure 5 schema
    private String name;

    @Column(name = "cl_birthdate")
    @Temporal(TemporalType.DATE)
    private Date birthDate;

    // ------------------------------------------------------------------
    // UNIDIRECTIONAL One-to-One: Student --> Address
    // Address has NO reference back to Student
    // CascadeType.ALL: saving/deleting Student cascades to Address
    // FK column "address_PK_ADDRESS" stored in t_student
    // ------------------------------------------------------------------
    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "address_PK_ADDRESS")
    private Address address;

    // ------------------------------------------------------------------
    // BIDIRECTIONAL Many-to-One: Student --> School
    // FK column "school_PK_school" stored in t_student
    // School.students is the inverse side (mappedBy = "school")
    // ------------------------------------------------------------------
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "school_PK_school")
    private School school;
}
