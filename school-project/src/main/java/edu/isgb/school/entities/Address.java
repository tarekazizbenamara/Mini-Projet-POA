package edu.isgb.school.entities;

import jakarta.persistence.*;
import lombok.*;

/**
 * Entity representing a Student's Address.
 *
 * Relationship: UNIDIRECTIONAL Student --> Address
 *   - Address does NOT know about Student
 *   - The FK is stored in t_student (address_PK_ADDRESS) as per the final schema
 *
 * Table: t_address
 */
@Entity
@Table(name = "t_address")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PK_ADDRESS")
    private Integer idAddress;

    @Column(name = "cl_street")
    private String street;

    @Column(name = "cl_city")
    private String city;

    @Column(name = "cl_postal_Code")
    private String postalCode;
}
