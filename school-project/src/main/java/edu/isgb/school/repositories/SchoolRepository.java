package edu.isgb.school.repositories;

import edu.isgb.school.entities.School;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for School entity.
 *
 * Extends JpaRepository which provides out-of-the-box:
 *   - save(), findById(), findAll(), deleteById(), count(), etc.
 *
 * Spring Data JPA generates the implementation at runtime — no need to write SQL.
 */
@Repository
public interface SchoolRepository extends JpaRepository<School, Integer> {
    // No custom queries needed for School at this stage.
    // Spring Data handles all CRUD via inherited methods.
}
