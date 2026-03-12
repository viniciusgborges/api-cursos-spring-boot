package br.com.vgbtech.api_cursos.modules.courses.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Dados de retorno de um curso")
public class CourseResponseDTO {

    @Schema(description = "Identificador único do curso", example = "d290f1ee-6c54-4b01-90e6-d701748f0851")
    private UUID id;

    @Schema(description = "Nome do curso", example = "Java com Spring Boot")
    private String name;

    @Schema(description = "Professor responsável pelo curso", example = "João Silva")
    private String professor;

    @Schema(description = "Categoria do curso", example = "Backend")
    private String category;

    @Schema(description = "Indica se o curso está ativo", example = "true")
    private Boolean active;
}
