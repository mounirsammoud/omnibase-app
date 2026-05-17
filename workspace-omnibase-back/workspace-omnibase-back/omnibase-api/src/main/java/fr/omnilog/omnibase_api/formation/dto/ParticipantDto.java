package fr.omnilog.omnibase_api.formation.dto;

import lombok.Data;

@Data
public class ParticipantDto {
    private Long id;
    private String fullName;
    private String email;
}
