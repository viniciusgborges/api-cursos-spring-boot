package br.com.vgbtech.api_cursos.modules.courses.useCases;

import br.com.vgbtech.api_cursos.modules.courses.dto.CourseResponseDTO;
import br.com.vgbtech.api_cursos.modules.courses.dto.CreateCourseRequestDTO;
import br.com.vgbtech.api_cursos.modules.courses.entities.CoursesEntity;
import br.com.vgbtech.api_cursos.modules.courses.entities.CoursesRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateCourseUseCase {
    private final CoursesRepository coursesRepository;

    public CreateCourseUseCase(CoursesRepository coursesRepository) {
        this.coursesRepository = coursesRepository;
    }

    public CourseResponseDTO execute(CreateCourseRequestDTO dto) {
        var entity = CoursesEntity.builder()
                .name(dto.getName())
                .professor(dto.getProfessor())
                .category(dto.getCategory())
                .build();

        var course = this.coursesRepository.save(entity);

        return CourseResponseDTO.builder()
                .id(course.getId())
                .name(course.getName())
                .professor(course.getProfessor())
                .category(course.getCategory())
                .active(course.getActive())
                .build();
    }
}
