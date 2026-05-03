package edu.isgb.school.repositories;

import edu.isgb.school.entities.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for Instructor entity.
 *
 * Custom query method: findByName
 * Spring Data JPA generates: SELECT i FROM Instructor i WHERE i.name = :name
 */
@Repository
public interface InstructorRepository extends JpaRepository<Instructor, Integer> {

    /**
     * Find instructors by their name (case-sensitive exact match).
     * For case-insensitive: use findByNameIgnoreCase
     */
    List<Instructor> findByName(String name);
}
