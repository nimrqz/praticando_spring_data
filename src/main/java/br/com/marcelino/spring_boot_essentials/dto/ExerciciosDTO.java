package br.com.marcelino.spring_boot_essentials.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class ExerciciosDTO {

    @NotBlank
    private String nome;
    @NotBlank
    private String grupoMuscular;
}
