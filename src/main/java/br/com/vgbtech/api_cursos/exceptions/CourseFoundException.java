package br.com.vgbtech.api_cursos.exceptions;

public class CourseFoundException extends RuntimeException {
    public CourseFoundException() {
        super("Course already exists");
    }
}
