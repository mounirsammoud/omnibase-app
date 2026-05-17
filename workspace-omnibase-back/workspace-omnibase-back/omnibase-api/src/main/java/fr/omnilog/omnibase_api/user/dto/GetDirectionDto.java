package fr.omnilog.omnibase_api.user.dto;

import fr.omnilog.omnibase_api.client.entity.Client;
import fr.omnilog.omnibase_api.user.entity.User;
import lombok.Builder;

import java.util.List;

@Builder
public record GetDirectionDto(Long id, String nom, String prenoms, FunctionDto function, String email, String image, List<ConsultantSuiviDto> consultantsSuivis, List<Client> clients, String createdAt, Boolean isDeleted) { }


