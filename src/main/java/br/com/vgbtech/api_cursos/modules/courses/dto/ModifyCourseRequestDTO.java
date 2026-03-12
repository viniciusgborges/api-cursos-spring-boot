package br.com.vgbtech.api_cursos.modules.courses.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Dados para atualização parcial de um curso (apenas os campos informados serão alterados)")
public class ModifyCourseRequestDTO {

    @Schema(description = "Novo nome do curso", example = "Java Avançado com Spring Boot")
    private String name;

    @Schema(description = "Novo professor do curso", example = "Maria Oliveira")
    private String professor;

    @Schema(description = "Nova categoria do curso", example = "Backend")
    private String category;
}
