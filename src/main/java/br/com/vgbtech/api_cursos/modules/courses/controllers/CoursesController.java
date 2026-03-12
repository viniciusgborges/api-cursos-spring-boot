package br.com.vgbtech.api_cursos.modules.courses.controllers;

import br.com.vgbtech.api_cursos.exceptions.CourseNotFoundException;
import br.com.vgbtech.api_cursos.exceptions.ErrorMessageDTO;
import br.com.vgbtech.api_cursos.modules.courses.dto.CourseResponseDTO;
import br.com.vgbtech.api_cursos.modules.courses.dto.CreateCourseRequestDTO;
import br.com.vgbtech.api_cursos.modules.courses.dto.ModifyCourseRequestDTO;
import br.com.vgbtech.api_cursos.modules.courses.useCases.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/cursos")
@Tag(name = "Cursos", description = "Gerenciamento de cursos — criação, consulta, atualização, exclusão e controle de status")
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

    @Operation(
            summary = "Criar curso",
            description = "Cria um novo curso com nome, professor e categoria. O campo `name` deve ser único."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Curso criado com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = CourseResponseDTO.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Dados inválidos ou curso já existente",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = ErrorMessageDTO.class)),
                            examples = {
                                    @ExampleObject(
                                            name = "Campos obrigatórios ausentes",
                                            value = """
                                                    [
                                                      { "field": "name",     "message": "não deve estar em branco" },
                                                      { "field": "category", "message": "não deve estar em branco" }
                                                    ]
                                                    """
                                    ),
                                    @ExampleObject(
                                            name = "Curso já cadastrado",
                                            value = "\"Course already exists\""
                                    )
                            }
                    )
            )
    })
    @PostMapping("/")
    public ResponseEntity<Object> create(@Valid @RequestBody CreateCourseRequestDTO createCourseRequestDTO) {
        try {
            var course = this.createCourseUseCase.execute(createCourseRequestDTO);
            return ResponseEntity.ok(course);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    @Operation(
            summary = "Listar cursos",
            description = "Retorna todos os cursos cadastrados. Os parâmetros `name` e `category` realizam busca parcial (case-insensitive) e podem ser combinados."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Lista de cursos retornada com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = CourseResponseDTO.class)),
                            examples = @ExampleObject(
                                    name = "Lista de cursos",
                                    value = """
                                            [
                                              {
                                                "id": "d290f1ee-6c54-4b01-90e6-d701748f0851",
                                                "name": "Java com Spring Boot",
                                                "professor": "João Silva",
                                                "category": "Backend",
                                                "active": true
                                              },
                                              {
                                                "id": "a1b2c3d4-1234-5678-abcd-ef0123456789",
                                                "name": "React do Zero ao Avançado",
                                                "professor": "Maria Oliveira",
                                                "category": "Frontend",
                                                "active": false
                                              }
                                            ]
                                            """
                            )
                    )
            )
    })
    @GetMapping("/")
    public ResponseEntity<Object> get(
            @Parameter(description = "Filtra cursos cujo nome contenha o valor informado (busca parcial)", example = "Spring")
            @RequestParam(required = false) String name,

            @Parameter(description = "Filtra cursos pela categoria (busca parcial)", example = "Backend")
            @RequestParam(required = false) String category
    ) {
        try {
            var courses = this.listCoursesUseCase.execute(name, category);
            return ResponseEntity.ok(courses);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @Operation(
            summary = "Atualizar curso",
            description = "Atualiza os dados de um curso existente. Apenas os campos informados no body serão alterados."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Curso atualizado com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = CourseResponseDTO.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Curso não encontrado",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "Não encontrado",
                                    value = "\"Course not found\""
                            )
                    )
            )
    })
    @PutMapping("/{id}")
    public ResponseEntity<Object> put(
            @Parameter(description = "UUID do curso a ser atualizado", example = "d290f1ee-6c54-4b01-90e6-d701748f0851")
            @PathVariable UUID id,
            @RequestBody ModifyCourseRequestDTO modifyCourseRequestDTO
    ) {
        try {
            this.modifyCoursesUseCase.execute(id, modifyCourseRequestDTO);
            var course = this.getCourseUseCase.execute(id);
            return ResponseEntity.ok(course);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @Operation(
            summary = "Excluir curso",
            description = "Remove permanentemente um curso pelo seu ID."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Curso excluído com sucesso"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Curso não encontrado"
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(
            @Parameter(description = "UUID do curso a ser excluído", example = "d290f1ee-6c54-4b01-90e6-d701748f0851")
            @PathVariable UUID id
    ) {
        try {
            this.deleteCourseUseCase.execute(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(
            summary = "Alternar status ativo/inativo",
            description = "Inverte o status `active` de um curso: se estiver ativo passa a inativo, e vice-versa."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Status alterado com sucesso"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Curso não encontrado"
            )
    })
    @PatchMapping("/{id}/active")
    public ResponseEntity<Void> toggleActive(
            @Parameter(description = "UUID do curso a ter o status alternado", example = "d290f1ee-6c54-4b01-90e6-d701748f0851")
            @PathVariable UUID id
    ) {
        try {
            this.toggleCourseActiveUseCase.execute(id);
            return ResponseEntity.noContent().build();
        } catch (CourseNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
