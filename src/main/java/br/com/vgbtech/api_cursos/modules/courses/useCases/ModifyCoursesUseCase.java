package br.com.vgbtech.api_cursos.modules.courses.useCases;

import br.com.vgbtech.api_cursos.exceptions.CourseNotFoundException;
import br.com.vgbtech.api_cursos.modules.courses.dto.ModifyCourseRequestDTO;
import br.com.vgbtech.api_cursos.modules.courses.entities.CoursesRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ModifyCoursesUseCase {
    private final CoursesRepository coursesRepository;

    public ModifyCoursesUseCase(CoursesRepository coursesRepository) {
        this.coursesRepository = coursesRepository;
    }

    public void execute(UUID id, ModifyCourseRequestDTO modifyCourseRequestDTO) {
        var course = this.coursesRepository.findById(id).orElseThrow(CourseNotFoundException::new);

        if (modifyCourseRequestDTO.getName() != null) {
            course.setName(modifyCourseRequestDTO.getName());
        }
        if (modifyCourseRequestDTO.getCategory() != null) {
            course.setCategory(modifyCourseRequestDTO.getCategory());
        }
        if (modifyCourseRequestDTO.getProfessor() != null) {
            course.setProfessor(modifyCourseRequestDTO.getProfessor());
        }
        this.coursesRepository.save(course);
    }
}
