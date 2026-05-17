package fr.omnilog.omnibase_api.user.mapper;

import fr.omnilog.omnibase_api.client.entity.Client;
import fr.omnilog.omnibase_api.user.dto.ConsultantSuiviDto;
import fr.omnilog.omnibase_api.user.dto.CreateUpdateDirectionDto;
import fr.omnilog.omnibase_api.user.dto.GetDirectionDto;
import fr.omnilog.omnibase_api.user.dto.PermissionDto;
import fr.omnilog.omnibase_api.user.entity.Function;
import fr.omnilog.omnibase_api.user.entity.Permission;
import fr.omnilog.omnibase_api.user.entity.User;
import fr.omnilog.omnibase_api.utils.DateUtils;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class DirectionMapper {
    public User createToDirection(CreateUpdateDirectionDto createDirectionDto, Function function) {
        User user = new User();
        user.setFirstName(createDirectionDto.prenoms());
        user.setLastName(createDirectionDto.nom());
        user.setEmail(createDirectionDto.email());
        user.setFunction(function);

        return user;
    }

    public GetDirectionDto toGetDirection(User user, List<ConsultantSuiviDto> consultantsSuivis, List<Client> clients){
        return GetDirectionDto.builder()
                .id(user.getId())
                .nom(user.getFirstName())
                .prenoms(user.getLastName())
                .clients(clients != null && !clients.isEmpty() ? clients : Collections.emptyList())
                .consultantsSuivis(consultantsSuivis != null && !consultantsSuivis.isEmpty() ? consultantsSuivis : Collections.emptyList())
                .function(UserMapper.functionToDto(user.getFunction()))
                .email(DateUtils.isNotBlank(user.getEmail()) ? user.getEmail() : null)
                .image(DateUtils.isNotBlank(user.getAvatar()) ? user.getAvatar() : null)
                .createdAt(user.getCreatedAt() != null ? DateUtils.parseLocalDateToString(user.getCreatedAt()) : "")
                .isDeleted(user.isDeleted())
                .build();
    }


    public static ConsultantSuiviDto toConsultantSuivi(User consultantsSuivis){
        return ConsultantSuiviDto
                .builder()
                .firstName(!ObjectUtils.isEmpty(consultantsSuivis.getFirstName()) ? consultantsSuivis.getFirstName() : "")
                .lastName(!ObjectUtils.isEmpty(consultantsSuivis.getLastName()) ? consultantsSuivis.getLastName() : "")
                .portable(!ObjectUtils.isEmpty(consultantsSuivis.getPortable()) ? consultantsSuivis.getPortable() : "")
                .email(!ObjectUtils.isEmpty(consultantsSuivis.getEmail()) ? consultantsSuivis.getEmail() : "")
                .build();
    }

    public static List<ConsultantSuiviDto> toConsultantSuivis(List<User> consultantsSuivis) {
        if (ObjectUtils.isEmpty(consultantsSuivis)) {
            return null;
        }
        return consultantsSuivis.stream().map(DirectionMapper::toConsultantSuivi).collect(Collectors.toList());
    }


}
