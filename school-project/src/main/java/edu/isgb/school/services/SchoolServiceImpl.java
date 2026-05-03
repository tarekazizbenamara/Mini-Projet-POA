package edu.isgb.school.services;

import edu.isgb.school.dto.SchoolDtos.*;
import edu.isgb.school.entities.*;
import edu.isgb.school.exceptions.ResourceNotFoundException;
import edu.isgb.school.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of SchoolService.
 *
 * @Service marks this as a Spring-managed bean (business layer).
 * @Transactional ensures each method runs in a DB transaction:
 *   - On success → data is committed
 *   - On exception → data is rolled back automatically
 * @RequiredArgsConstructor (Lombok) injects all final fields via constructor.
 */
@Service
@RequiredArgsConstructor
@Transactional
public class SchoolServiceImpl implements SchoolService {

    // Repositories injected via constructor (best practice over @Autowired field injection)
    private final SchoolRepository schoolRepository;
    private final StudentRepository studentRepository;
    private final InstructorRepository instructorRepository;
    private final CourseRepository courseRepository;
    private final DepartmentRepository departmentRepository;

    // -------------------------------------------------------
    // a. Create a new School with Departments, Students, Instructors
    // -------------------------------------------------------
    @Override
    public School createSchool(CreateSchoolRequest request) {

        // 1. Build the School entity from the DTO
        School school = School.builder()
                .name(request.getName())
                .phone(request.getPhone())
                .build();

        // 2. Add Departments (if any)
        if (request.getDepartments() != null) {
            request.getDepartments().forEach(deptRequest -> {
                Department dept = Department.builder()
                        .name(deptRequest.getName())
                        .build();
                school.addDepartment(dept); // keeps both sides in sync
            });
        }

        // 3. Add Students (if any)
        if (request.getStudents() != null) {
            request.getStudents().forEach(studentRequest -> {
                Student student = buildStudentFromRequest(studentRequest);
                school.addStudent(student); // sets student.school = school
            });
        }

        // 4. Add Instructors (if any)
        if (request.getInstructors() != null) {
            request.getInstructors().forEach(instRequest -> {
                Instructor instructor = buildInstructorFromRequest(instRequest);
                school.addInstructor(instructor); // sets instructor.school = school
            });
        }

        // 5. Save the School — CascadeType.ALL propagates to all children
        return schoolRepository.save(school);
    }

    // -------------------------------------------------------
    // b. Get a School by ID
    // -------------------------------------------------------
    @Override
    @Transactional(readOnly = true)
    public School getSchoolById(Integer id) {
        return schoolRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "School not found with id: " + id));
    }

    // -------------------------------------------------------
    // c. Create a Student with Address and link to a School
    // -------------------------------------------------------
    @Override
    public Student createStudent(StudentRequest request) {

        // Find the school first (it must already exist)
        School school = schoolRepository.findById(request.getSchoolId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "School not found with id: " + request.getSchoolId()));

        Student student = buildStudentFromRequest(request);
        school.addStudent(student); // links student to school bidirectionally

        // Saving the school propagates to student via CascadeType.ALL
        // Alternatively: studentRepository.save(student) works too
        schoolRepository.save(school);
        return student;
    }

    // -------------------------------------------------------
    // d. List all Students
    // -------------------------------------------------------
    @Override
    @Transactional(readOnly = true)
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // -------------------------------------------------------
    // e. Create an Instructor with a list of Courses
    // -------------------------------------------------------
    @Override
    public Instructor createInstructor(InstructorRequest request) {

        // Find school (must exist)
        School school = schoolRepository.findById(request.getSchoolId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "School not found with id: " + request.getSchoolId()));

        Instructor instructor = buildInstructorFromRequest(request);
        school.addInstructor(instructor);

        schoolRepository.save(school);
        return instructor;
    }

    // -------------------------------------------------------
    // f. Find Instructors by name
    // -------------------------------------------------------
    @Override
    @Transactional(readOnly = true)
    public List<Instructor> getInstructorsByName(String name) {
        return instructorRepository.findByName(name);
    }

    // -------------------------------------------------------
    // g. Get an Instructor by ID
    // -------------------------------------------------------
    @Override
    @Transactional(readOnly = true)
    public Instructor getInstructorById(Integer id) {
        return instructorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Instructor not found with id: " + id));
    }

    // -------------------------------------------------------
    // h. Get a Course by ID
    // -------------------------------------------------------
    @Override
    @Transactional(readOnly = true)
    public Course getCourseById(Integer id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Course not found with id: " + id));
    }

    // -------------------------------------------------------
    // i. List all Courses of a given Instructor
    // -------------------------------------------------------
    @Override
    @Transactional(readOnly = true)
    public List<Course> getCoursesByInstructor(Integer instructorId) {
        Instructor instructor = getInstructorById(instructorId);
        return instructor.getCourses(); // LAZY list loaded within the transaction
    }

    // -------------------------------------------------------
    // j. Add a new Course to an existing Instructor
    // -------------------------------------------------------
    @Override
    public Instructor addCourseToInstructor(Integer instructorId, AddCourseRequest request) {

        Instructor instructor = getInstructorById(instructorId);

        Course newCourse = Course.builder()
                .name(request.getCourseName())
                .build();

        instructor.addCourse(newCourse); // helper keeps both sides in sync

        return instructorRepository.save(instructor);
    }

    // -------------------------------------------------------
    // Private helpers to reduce code duplication
    // -------------------------------------------------------

    private Student buildStudentFromRequest(StudentRequest request) {
        Address address = null;
        if (request.getAddress() != null) {
            address = Address.builder()
                    .street(request.getAddress().getStreet())
                    .city(request.getAddress().getCity())
                    .postalCode(request.getAddress().getPostalCode())
                    .build();
        }

        return Student.builder()
                .name(request.getName())
                .birthDate(request.getBirthDate())
                .address(address)
                .build();
    }

    private Instructor buildInstructorFromRequest(InstructorRequest request) {
        Instructor instructor = Instructor.builder()
                .name(request.getName())
                .build();

        if (request.getCourses() != null) {
            request.getCourses().forEach(courseRequest -> {
                Course course = Course.builder()
                        .name(courseRequest.getName())
                        .build();
                instructor.addCourse(course);
            });
        }

        return instructor;
    }
}
