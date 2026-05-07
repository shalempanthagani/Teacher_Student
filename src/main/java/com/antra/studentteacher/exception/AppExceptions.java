package com.antra.studentteacher.exception;

public class AppExceptions {

    public static class ResourceNotFoundException extends RuntimeException {
        public ResourceNotFoundException(String resource, Long id) {
            super(resource + " not found with ID: " + id);
        }
    }

    public static class DuplicateEmailException extends RuntimeException {
        public DuplicateEmailException(String email) {
            super("Email already exists: " + email);
        }
    }

    public static class RelationshipAlreadyExistsException extends RuntimeException {
        public RelationshipAlreadyExistsException(Long studentId, Long teacherId) {
            super("Student " + studentId +
                  " is already assigned to Teacher " + teacherId);
        }
    }
}
