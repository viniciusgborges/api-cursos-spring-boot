package br.com.vgbtech.api_cursos.exceptions;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema(description = "Detalhes de um erro de validação")
public class ErrorMessageDTO {

    @Schema(description = "Mensagem descritiva do erro", example = "não deve estar em branco")
    private String message;

    @Schema(description = "Campo que originou o erro", example = "name")
    private String field;
}
