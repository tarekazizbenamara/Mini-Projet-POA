package edu.isgb.school.exceptions;

/**
 * Thrown when a requested resource (School, Student, Instructor, Course) is not found.
 * Maps to HTTP 404 Not Found in the REST controller.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
