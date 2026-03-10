package br.com.vgbtech.api_cursos.modules.courses.useCases;

import br.com.vgbtech.api_cursos.exceptions.CourseNotFoundException;
import br.com.vgbtech.api_cursos.modules.courses.entities.CoursesRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ToggleCourseActiveUseCase {
    private final CoursesRepository coursesRepository;

    public ToggleCourseActiveUseCase(CoursesRepository coursesRepository) {
        this.coursesRepository = coursesRepository;
    }

    public void execute(UUID id) {
        var course = this.coursesRepository.findById(id)
                .orElseThrow(CourseNotFoundException::new);

        course.setActive(course.getActive() == null || !course.getActive());

        this.coursesRepository.save(course);
    }
}
