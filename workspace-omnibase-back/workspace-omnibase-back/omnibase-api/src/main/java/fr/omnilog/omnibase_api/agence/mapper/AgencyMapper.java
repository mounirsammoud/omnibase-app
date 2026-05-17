package fr.omnilog.omnibase_api.agence.mapper;

import fr.omnilog.omnibase_api.agence.dto.AgencyCreateDto;
import fr.omnilog.omnibase_api.agence.dto.GetAgencyDto;
import fr.omnilog.omnibase_api.agence.entity.Agency;

public class AgencyMapper {

    public static Agency dtoToAgency(AgencyCreateDto agencyCreateDto) {
        Agency agency = new Agency();
        agency.setId(agencyCreateDto.id());
        agency.setName(agencyCreateDto.name());
        agency.setAddress(agencyCreateDto.address());
        agency.setPortable(agencyCreateDto.portable());
        return agency;
    }
    public static GetAgencyDto agencyToDto(Agency agency) {
        return GetAgencyDto.builder()
                .id(agency.getId())
                .name(agency.getName())
                .address(agency.getAddress())
                .portable(agency.getPortable())
                .createdAt(agency.getCreatedAt())
                .createdBy(agency.getCreatedBy())
                .updatedAt(agency.getCreatedAt())
                .updatedBy(agency.getUpdatedBy())
                .build();
    }
}
