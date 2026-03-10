package br.com.vgbtech.api_cursos.modules.courses.useCases;

import br.com.vgbtech.api_cursos.exceptions.CourseNotFoundException;
import br.com.vgbtech.api_cursos.modules.courses.dto.CourseResponseDTO;
import br.com.vgbtech.api_cursos.modules.courses.entities.CoursesRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class GetCourseUseCase {
    private final CoursesRepository coursesRepository;

    public GetCourseUseCase(CoursesRepository coursesRepository) {
        this.coursesRepository = coursesRepository;
    }

    public CourseResponseDTO execute(UUID id) {
        var course = this.coursesRepository.findById(id).orElseThrow(CourseNotFoundException::new);

        return CourseResponseDTO.builder()
                .id(course.getId())
                .name(course.getName())
                .professor(course.getProfessor())
                .category(course.getCategory())
                .active(course.getActive())
                .build();
    }
}
