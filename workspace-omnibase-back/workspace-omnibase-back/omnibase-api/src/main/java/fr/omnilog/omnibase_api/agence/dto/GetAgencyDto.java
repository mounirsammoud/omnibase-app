package fr.omnilog.omnibase_api.agence.dto;


import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Builder
public record GetAgencyDto(Long id, String name, String portable, String address, LocalDate createdAt, LocalDate updatedAt, Integer createdBy, Integer updatedBy, Boolean isDeleted) { }
