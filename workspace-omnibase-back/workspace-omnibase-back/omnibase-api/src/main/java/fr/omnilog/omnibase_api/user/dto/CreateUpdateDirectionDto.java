package fr.omnilog.omnibase_api.user.dto;

import fr.omnilog.omnibase_api.user.dto.FileDto;

public record CreateUpdateDirectionDto(String nom, String prenoms, String email, Long functionId,
                                       FileDto photo) {}
