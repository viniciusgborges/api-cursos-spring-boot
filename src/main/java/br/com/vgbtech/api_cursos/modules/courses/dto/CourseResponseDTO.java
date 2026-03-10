package br.com.vgbtech.api_cursos.modules.courses.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseResponseDTO {
    private UUID id;
    private String name;
    private String professor;
    private String category;
    private Boolean active;
}
