package fr.omnilog.omnibase_api.user.dto;

import lombok.Builder;

@Builder
public record ConsultantSuiviDto(String firstName,String lastName, String email, String portable) {
}
