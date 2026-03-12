package br.com.vgbtech.api_cursos.modules.courses.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Dados necessários para criar um novo curso")
public class CreateCourseRequestDTO {

    @NotBlank
    @Schema(description = "Nome do curso", example = "Java com Spring Boot", requiredMode = Schema.RequiredMode.REQUIRED)
    private String name;

    @NotBlank
    @Schema(description = "Nome do professor responsável", example = "João Silva", requiredMode = Schema.RequiredMode.REQUIRED)
    private String professor;

    @NotBlank
    @Schema(description = "Categoria do curso", example = "Backend", requiredMode = Schema.RequiredMode.REQUIRED)
    private String category;
}
