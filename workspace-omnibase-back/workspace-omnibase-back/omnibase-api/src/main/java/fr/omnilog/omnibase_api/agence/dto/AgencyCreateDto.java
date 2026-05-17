package fr.omnilog.omnibase_api.agence.dto;

import jakarta.validation.constraints.NotBlank;

public record AgencyCreateDto (Long id, @NotBlank(message = "Le nom de l'agence est obligatoire") String name, @NotBlank(message = "Le numéro de l'agence est obligatoire") String portable, @NotBlank(message = "L'adresse de l'agence est obligatoire") String address)  {
}
