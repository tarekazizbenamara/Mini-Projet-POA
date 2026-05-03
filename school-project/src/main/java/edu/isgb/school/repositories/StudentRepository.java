package edu.isgb.school.repositories;

import edu.isgb.school.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for Student entity.
 *
 * Spring Data JPA auto-implements methods based on naming conventions.
 * Example: findByName → generates "SELECT * FROM t_student WHERE cl_name_school = ?"
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

    /**
     * Find all students belonging to a given school.
     * Spring generates: SELECT s FROM Student s WHERE s.school.idSchool = :schoolId
     */
    List<Student> findBySchool_IdSchool(Integer schoolId);
}
