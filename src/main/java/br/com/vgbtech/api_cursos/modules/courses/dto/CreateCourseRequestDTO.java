package br.com.vgbtech.api_cursos.modules.courses.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateCourseRequestDTO {
    @NotBlank
    private String name;
    @NotBlank
    private String professor;
    @NotBlank
    private String category;
}
