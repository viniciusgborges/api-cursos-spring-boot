package br.com.vgbtech.api_cursos.modules.courses.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ModifyCourseRequestDTO {
    private String name;
    private String professor;
    private String category;
}
