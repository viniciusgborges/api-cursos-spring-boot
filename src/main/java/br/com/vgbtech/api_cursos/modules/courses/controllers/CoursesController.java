package br.com.vgbtech.api_cursos.modules.courses.controllers;

import br.com.vgbtech.api_cursos.exceptions.CourseNotFoundException;
import br.com.vgbtech.api_cursos.modules.courses.dto.CreateCourseRequestDTO;
import br.com.vgbtech.api_cursos.modules.courses.dto.ModifyCourseRequestDTO;
import br.com.vgbtech.api_cursos.modules.courses.useCases.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/cursos")
public class CoursesController {
    private final CreateCourseUseCase createCourseUseCase;
    private final ListCoursesUseCase listCoursesUseCase;
    private final GetCourseUseCase getCourseUseCase;
    private final ModifyCoursesUseCase modifyCoursesUseCase;
    private final DeleteCourseUseCase deleteCourseUseCase;
    private final ToggleCourseActiveUseCase toggleCourseActiveUseCase;

    public CoursesController(
            CreateCourseUseCase createCourseUseCase,
            ListCoursesUseCase listCoursesUseCase,
            GetCourseUseCase getCourseUseCase,
            ModifyCoursesUseCase modifyCoursesUseCase,
            DeleteCourseUseCase deleteCourseUseCase,
            ToggleCourseActiveUseCase toggleCourseActiveUseCase
    ) {
        this.createCourseUseCase = createCourseUseCase;
        this.listCoursesUseCase = listCoursesUseCase;
        this.getCourseUseCase = getCourseUseCase;
        this.modifyCoursesUseCase = modifyCoursesUseCase;
        this.deleteCourseUseCase = deleteCourseUseCase;
        this.toggleCourseActiveUseCase = toggleCourseActiveUseCase;
    }

    @PostMapping("/")
    public ResponseEntity<Object> create(@Valid @RequestBody CreateCourseRequestDTO createCourseRequestDTO) {
        try {
            var course = this.createCourseUseCase.execute(createCourseRequestDTO);
            return ResponseEntity.ok(course);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/")
    public ResponseEntity<Object> get(@RequestParam(required = false) String name, @RequestParam(required = false) String category) {
        try {
            var courses = this.listCoursesUseCase.execute(name, category);
            return ResponseEntity.ok(courses);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> put(@PathVariable UUID id, @RequestBody ModifyCourseRequestDTO modifyCourseRequestDTO) {
        try {
            this.modifyCoursesUseCase.execute(id, modifyCourseRequestDTO);
            var course = this.getCourseUseCase.execute(id);
            return ResponseEntity.ok(course);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id) {
        try {
            this.deleteCourseUseCase.execute(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/active")
    public ResponseEntity<Void> toggleActive(@PathVariable UUID id) {
        try {
            this.toggleCourseActiveUseCase.execute(id);
            return ResponseEntity.noContent().build();
        } catch (CourseNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

}
