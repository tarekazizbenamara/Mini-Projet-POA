package edu.isgb.school.dto;

import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * Data Transfer Objects (DTOs) for inbound REST requests.
 *
 * Why DTOs?
 *   - Decouple the API contract from the JPA entity model
 *   - Prevent accidental exposure of JPA annotations or lazy-loaded proxies
 *   - Allow validation annotations (@NotBlank, @Size, etc.) independently
 *
 * These are simple record-like classes using Lombok @Data.
 */
public class SchoolDtos {

    // -------------------------------------------------------
    // School
    // -------------------------------------------------------

    @Data
    public static class SchoolRequest {
        private String name;
        private Integer phone;
    }

    // -------------------------------------------------------
    // Department
    // -------------------------------------------------------

    @Data
    public static class DepartmentRequest {
        private String name;
    }

    // -------------------------------------------------------
    // Address
    // -------------------------------------------------------

    @Data
    public static class AddressRequest {
        private String street;
        private String city;
        private String postalCode;
    }

    // -------------------------------------------------------
    // Student
    // -------------------------------------------------------

    @Data
    public static class StudentRequest {
        private String name;
        private Date birthDate;
        private AddressRequest address; // nested address object
        private Integer schoolId;       // reference to existing school
    }

    // -------------------------------------------------------
    // Course
    // -------------------------------------------------------

    @Data
    public static class CourseRequest {
        private String name;
    }

    // -------------------------------------------------------
    // Instructor
    // -------------------------------------------------------

    @Data
    public static class InstructorRequest {
        private String name;
        private Integer schoolId;                   // reference to existing school
        private List<CourseRequest> courses;        // list of new courses to create
    }

    // -------------------------------------------------------
    // Add Course to existing Instructor
    // -------------------------------------------------------

    @Data
    public static class AddCourseRequest {
        private String courseName;
    }

    // -------------------------------------------------------
    // Create School with full associations
    // -------------------------------------------------------

    @Data
    public static class CreateSchoolRequest {
        private String name;
        private Integer phone;
        private List<DepartmentRequest> departments;
        private List<StudentRequest> students;
        private List<InstructorRequest> instructors;
    }
}
