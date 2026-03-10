package br.com.vgbtech.api_cursos.modules.courses.useCases;

import br.com.vgbtech.api_cursos.exceptions.CourseNotFoundException;
import br.com.vgbtech.api_cursos.modules.courses.entities.CoursesRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class DeleteCourseUseCase {
    private final CoursesRepository coursesRepository;

    public DeleteCourseUseCase(CoursesRepository coursesRepository) {
        this.coursesRepository = coursesRepository;
    }

    public void execute(UUID id) {
        this.coursesRepository.findById(id).orElseThrow(CourseNotFoundException::new);
        this.coursesRepository.deleteById(id);
    }
}
