package edu.isgb.school.repositories;

import edu.isgb.school.entities.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for Course entity.
 * Provides standard CRUD operations via JpaRepository.
 */
@Repository
public interface CourseRepository extends JpaRepository<Course, Integer> {
    // Standard CRUD is sufficient for Course.
}
