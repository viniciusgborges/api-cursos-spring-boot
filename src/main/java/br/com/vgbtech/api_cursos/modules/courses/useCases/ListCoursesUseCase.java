package br.com.vgbtech.api_cursos.modules.courses.useCases;

import br.com.vgbtech.api_cursos.modules.courses.dto.CourseResponseDTO;
import br.com.vgbtech.api_cursos.modules.courses.entities.CoursesRepository;
import br.com.vgbtech.api_cursos.modules.courses.entities.CoursesSpecification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListCoursesUseCase {
    private final CoursesRepository coursesRepository;

    public ListCoursesUseCase(CoursesRepository coursesRepository) {
        this.coursesRepository = coursesRepository;
    }

    public List<CourseResponseDTO> execute(String name, String category) {
        return this.coursesRepository.findAll(CoursesSpecification.withFilters(name, category))
                .stream()
                .map(course -> CourseResponseDTO.builder()
                        .id(course.getId())
                        .name(course.getName())
                        .professor(course.getProfessor())
                        .category(course.getCategory())
                        .active(course.getActive())
                        .build())
                .toList();
    }
}
