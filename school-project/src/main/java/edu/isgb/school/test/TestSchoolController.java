package edu.isgb.school.test;

import edu.isgb.school.dto.SchoolDtos.*;
import edu.isgb.school.entities.*;
import edu.isgb.school.services.SchoolService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller exposing all SchoolService operations as HTTP endpoints.
 *
 * Package: edu.isgb.school.test (as specified in the project requirements)
 * Base URL: /api/schools
 *
 * HTTP Method conventions used:
 *   POST   → Create a resource
 *   GET    → Read a resource (never modifies data)
 *   PUT    → Update/add to an existing resource
 *   DELETE → Remove a resource (not implemented here, add if needed)
 *
 * @RestController = @Controller + @ResponseBody (auto-serializes return values to JSON)
 * @RequestMapping sets the base path for all endpoints in this controller
 * @RequiredArgsConstructor injects SchoolService via constructor
 */
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class TestSchoolController {

    private final SchoolService schoolService;

    // =================================================================
    //  SCHOOL ENDPOINTS
    // =================================================================

    /**
     * POST /api/schools
     * Create a new School (with optional departments, students, instructors).
     *
     * Example JSON body:
     * {
     *   "name": "ISG Bizerte",
     *   "phone": 12345678,
     *   "departments": [{ "name": "Informatique" }],
     *   "students": [],
     *   "instructors": []
     * }
     */
    @PostMapping("/schools")
    public ResponseEntity<School> createSchool(@RequestBody CreateSchoolRequest request) {
        School created = schoolService.createSchool(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * GET /api/schools/{id}
     * Get a School by its ID.
     * Returns 404 if not found (handled by GlobalExceptionHandler).
     */
    @GetMapping("/schools/{id}")
    public ResponseEntity<School> getSchoolById(@PathVariable Integer id) {
        return ResponseEntity.ok(schoolService.getSchoolById(id));
    }

    // =================================================================
    //  STUDENT ENDPOINTS
    // =================================================================

    /**
     * POST /api/students
     * Create a new Student with an Address, linked to an existing School.
     *
     * Example JSON body:
     * {
     *   "name": "Ali Ben Salem",
     *   "birthDate": "2002-05-14",
     *   "schoolId": 1,
     *   "address": {
     *     "street": "Rue de la République",
     *     "city": "Bizerte",
     *     "postalCode": "7000"
     *   }
     * }
     */
    @PostMapping("/students")
    public ResponseEntity<Student> createStudent(@RequestBody StudentRequest request) {
        Student created = schoolService.createStudent(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * GET /api/students
     * List all Students.
     */
    @GetMapping("/students")
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(schoolService.getAllStudents());
    }

    // =================================================================
    //  INSTRUCTOR ENDPOINTS
    // =================================================================

    /**
     * POST /api/instructors
     * Create an Instructor with a list of Courses, linked to a School.
     *
     * Example JSON body:
     * {
     *   "name": "Dr. Neji",
     *   "schoolId": 1,
     *   "courses": [
     *     { "name": "Java Avancé" },
     *     { "name": "Architecture Logicielle" }
     *   ]
     * }
     */
    @PostMapping("/instructors")
    public ResponseEntity<Instructor> createInstructor(@RequestBody InstructorRequest request) {
        Instructor created = schoolService.createInstructor(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * GET /api/instructors?name=...
     * Find Instructors by name (query parameter).
     *
     * Example: GET /api/instructors?name=Dr. Neji
     */
    @GetMapping("/instructors")
    public ResponseEntity<List<Instructor>> getInstructorsByName(@RequestParam String name) {
        return ResponseEntity.ok(schoolService.getInstructorsByName(name));
    }

    /**
     * GET /api/instructors/{id}
     * Get an Instructor by ID.
     */
    @GetMapping("/instructors/{id}")
    public ResponseEntity<Instructor> getInstructorById(@PathVariable Integer id) {
        return ResponseEntity.ok(schoolService.getInstructorById(id));
    }

    /**
     * GET /api/instructors/{id}/courses
     * Get all Courses taught by a given Instructor.
     */
    @GetMapping("/instructors/{id}/courses")
    public ResponseEntity<List<Course>> getCoursesByInstructor(@PathVariable Integer id) {
        return ResponseEntity.ok(schoolService.getCoursesByInstructor(id));
    }

    /**
     * PUT /api/instructors/{id}/courses
     * Add a new Course to an existing Instructor.
     *
     * Example JSON body:
     * { "courseName": "Spring Boot" }
     */
    @PutMapping("/instructors/{id}/courses")
    public ResponseEntity<Instructor> addCourseToInstructor(
            @PathVariable Integer id,
            @RequestBody AddCourseRequest request) {
        return ResponseEntity.ok(schoolService.addCourseToInstructor(id, request));
    }

    // =================================================================
    //  COURSE ENDPOINTS
    // =================================================================

    /**
     * GET /api/courses/{id}
     * Get a Course by ID.
     */
    @GetMapping("/courses/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable Integer id) {
        return ResponseEntity.ok(schoolService.getCourseById(id));
    }
}
