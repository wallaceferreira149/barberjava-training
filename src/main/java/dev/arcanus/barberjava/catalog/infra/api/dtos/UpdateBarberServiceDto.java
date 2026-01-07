package dev.arcanus.barberjava.catalog.infra.api.dtos;

import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.URL;

import java.math.BigDecimal;

public record UpdateBarberServiceDto(
        @NotNull
        @Positive
        Long id,
        @NotBlank(message = "campo nome não pode ser vazio")
        String name,
        @NotNull(message = "campo preço não pode ser vazio")
        @DecimalMin(value = "0.01", message = "campo preço deve ser positivo")
        @Digits(integer = 3, fraction = 2, message = "campo preço deve ter no máximo 3 dígitos inteiros e 2 casas decimais")
        BigDecimal price,
        @Size(max = 1000, message = "A descrição não pode exceder 1000 caracteres")
        String description,
        @URL(message = "A URL deve ser válida")
        String image_url,
        @Positive
        @Min(value = 5, message = "A duração mínima é de 5 minutos")
        Long durationInMinutes
) {
}
