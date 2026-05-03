package edu.isgb.school.services;

import edu.isgb.school.dto.SchoolDtos.*;
import edu.isgb.school.entities.*;

import java.util.List;

/**
 * Service interface for School business logic.
 *
 * Following the Interface Segregation Principle:
 *   - The controller depends on this interface, not the implementation
 *   - Allows easy mocking in tests
 *   - Implementation can be swapped without changing the controller
 */
public interface SchoolService {

    // -------------------------------------------------------
    // a. Create a new School with Departments, Students, Instructors
    // -------------------------------------------------------
    School createSchool(CreateSchoolRequest request);

    // -------------------------------------------------------
    // b. Get a School by ID
    // -------------------------------------------------------
    School getSchoolById(Integer id);

    // -------------------------------------------------------
    // c. Create a Student with Address and link to a School
    // -------------------------------------------------------
    Student createStudent(StudentRequest request);

    // -------------------------------------------------------
    // d. List all Students
    // -------------------------------------------------------
    List<Student> getAllStudents();

    // -------------------------------------------------------
    // e. Create an Instructor with a list of Courses
    // -------------------------------------------------------
    Instructor createInstructor(InstructorRequest request);

    // -------------------------------------------------------
    // f. Find Instructors by name
    // -------------------------------------------------------
    List<Instructor> getInstructorsByName(String name);

    // -------------------------------------------------------
    // g. Get an Instructor by ID
    // -------------------------------------------------------
    Instructor getInstructorById(Integer id);

    // -------------------------------------------------------
    // h. Get a Course by ID
    // -------------------------------------------------------
    Course getCourseById(Integer id);

    // -------------------------------------------------------
    // i. List all Courses of a given Instructor
    // -------------------------------------------------------
    List<Course> getCoursesByInstructor(Integer instructorId);

    // -------------------------------------------------------
    // j. Add a new Course to an existing Instructor
    // -------------------------------------------------------
    Instructor addCourseToInstructor(Integer instructorId, AddCourseRequest request);
}
